package com.timaimee.vpdemo.activity;

import static com.veepoo.protocol.util.VpBleByteUtil.isBeyondVp;
import static com.veepoo.protocol.util.VpBleByteUtil.isBrandDevice;

import android.Manifest;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.gyf.immersionbar.ImmersionBar;
import com.inuker.bluetooth.library.Code;
import com.inuker.bluetooth.library.Constants;
import com.inuker.bluetooth.library.log.VPLocalLogger;
import com.inuker.bluetooth.library.search.SearchResult;
import com.inuker.bluetooth.library.search.response.SearchResponse;
import com.inuker.bluetooth.library.utils.BluetoothUtils;
import com.jieli.jl_bt_ota.util.JL_Log;
import com.orhanobut.logger.LogLevel;
import com.orhanobut.logger.Logger;
import com.timaimee.vpdemo.DeviceCompare;
import com.timaimee.vpdemo.R;
import com.timaimee.vpdemo.adapter.BleScanViewAdapter;
import com.timaimee.vpdemo.adapter.CustomLogAdapter;
import com.timaimee.vpdemo.adapter.OnRecycleViewClickCallback;
import com.veepoo.protocol.VPOperateManager;
import com.veepoo.protocol.listener.base.IABleConnectStatusListener;
import com.veepoo.protocol.listener.base.IABluetoothStateListener;
import com.veepoo.protocol.util.VPLogger;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import no.nordicsemi.android.support.v18.scanner.BluetoothLeScannerCompat;
import tech.gujin.toast.ToastUtil;

public class MainActivity extends Activity implements SwipeRefreshLayout.OnRefreshListener, OnRecycleViewClickCallback {
    private final static String TAG = MainActivity.class.getSimpleName();
    private final static String YOUR_APPLICATION = "timaimee";
    /**
     * 连接超时时间，超时后关闭 Loading 弹框，避免一直停留在连接中
     */
    private final static long CONNECT_TIMEOUT = 25 * 1000L;

    Context mContext = MainActivity.this;
    private final int REQUEST_CODE = 1;
    List<SearchResult> mListData = new ArrayList<>();
    List<String> mListAddress = new ArrayList<>();
    SwipeRefreshLayout mSwipeRefreshLayout;
    BleScanViewAdapter bleConnectAdatpter;
    Handler mHandler = new Handler(Looper.getMainLooper());
    private BluetoothManager mBManager;
    private BluetoothAdapter mBAdapter;
    private BluetoothLeScanner mBScanner;
    final static int MY_PERMISSIONS_REQUEST_BLUETOOTH = 0x55;
    RecyclerView mRecyclerView;
    TextView mTitleTextView;
    TextView tvScanStatus;
    View tvTips;
    ImageView ivScan;
    private boolean mIsOadModel;
    BluetoothLeScannerCompat mScanner;

    /**
     * 是否正在扫描设备
     */
    private boolean mIsScanning;
    /**
     * 是否正在连接设备
     */
    private boolean mIsConnecting;
    private String mConnectingMac;
    private ConnectStatusDialog mConnectDialog;
    private ObjectAnimator mScanAnimator;
    /**
     * 权限/蓝牙开启提示弹框
     */
    private TipsDialog mTipsDialog;
    /**
     * 是否已经发起过权限申请，用于识别"不再询问"的永久拒绝
     */
    private boolean mPermissionRequested;

    @Override
    protected void onDestroy() {
        mHandler.removeCallbacksAndMessages(null);
        dismissConnectDialog();
        dismissTipsDialog();
        VPOperateManager.getInstance().disconnectWatch(code -> {

        });
        VPLocalLogger.stopMonitor();
        super.onDestroy();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ImmersionBar.with(this)
                .statusBarColorInt(Color.BLACK)
                .navigationBarColorInt(Color.BLACK)
                .statusBarDarkFont(false)
                .init();
        setContentView(R.layout.activity_main);
        ToastUtil.initialize(this);
        VPOperateManager.getInstance().init(this);
        if (/*BuildConfig.IS_DEBUG ||*/ true) {
            //杰理日志
            com.jieli.jl_rcsp.util.JL_Log.setTagPrefix("HBand-JLFace");
            com.jieli.jl_rcsp.util.JL_Log.configureLog(this, true, true);
            JL_Log.setLog(true);
            JL_Log.setIsSaveLogFile(this, true);
        }
        initLog();
        Logger.t(TAG).i("onSearchStarted");
        VPOperateManager.getInstance().init(this);
        VPOperateManager.getInstance().setAutoConnectBTBySdk(false);
        mScanner = BluetoothLeScannerCompat.getScanner();
        VPLogger.setDebug(true);
        initRecyleView();
        checkPermission();
        registerBluetoothStateListener();
        createFile();

        VPLocalLogger.startMonitor(this);
        VPOperateManager.getInstance().setPwdCheckTimeoutListener(() -> Logger.t(TAG).e("-onPwdCheckTimeout-: | 密码校验超时了"));
    }

    @Override
    protected void onResume() {
        super.onResume();
        //从系统设置页返回时，如果权限已授予则补做蓝牙初始化并提示打开蓝牙
        if (mBManager == null && getMissingPermissions().length == 0) {
            initBLE();
        }
    }

    private void createFile() {
        String fileSDK = getExternalFilesDir(null) + File.separator + "LTEPH_GPS_1.rtcm";
        File file = new File(fileSDK);
        if (!file.exists()) {
            try {
                file.createNewFile();
                Logger.t(TAG).i("createNewFile");
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            Logger.t(TAG).i("exist file");
        }
    }

    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.scan) {
            scanDevice();
        }
    }

    private void initRecyleView() {
        mSwipeRefreshLayout = findViewById(R.id.swRefresh);
        mRecyclerView = findViewById(R.id.rvBleDevice);
        mTitleTextView = findViewById(R.id.main_title);
        tvTips = findViewById(R.id.tvTips);
        tvScanStatus = findViewById(R.id.tvScanStatus);
        ivScan = findViewById(R.id.scan);

        mRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        bleConnectAdatpter = new BleScanViewAdapter(this, mListData);
        mRecyclerView.setAdapter(bleConnectAdatpter);
        mRecyclerView.setItemAnimator(new DefaultItemAnimator());
        bleConnectAdatpter.setBleItemOnclick(this);
        mSwipeRefreshLayout.setOnRefreshListener(this);
        mSwipeRefreshLayout.setColorSchemeColors(ContextCompat.getColor(mContext, R.color.device_icon_color));

        mTitleTextView.setText("扫描设备 V" + getAppVersion(mContext));
        updateScanStatus("点击右上角图标开始搜索附近设备");
        updateEmptyTips();
    }

    /**
     * 刷新列表上方的扫描状态提示
     */
    private void updateScanStatus(String status) {
        if (tvScanStatus != null) {
            tvScanStatus.setText(status);
        }
    }

    private void updateEmptyTips() {
        if (tvTips != null) {
            tvTips.setVisibility(mListData.isEmpty() ? View.VISIBLE : View.GONE);
        }
    }

    private void startScanAnimation() {
        if (ivScan == null || mScanAnimator != null) {
            return;
        }
        mScanAnimator = ObjectAnimator.ofFloat(ivScan, "rotation", 0f, 360f);
        mScanAnimator.setDuration(1200);
        mScanAnimator.setRepeatCount(ObjectAnimator.INFINITE);
        mScanAnimator.setInterpolator(new LinearInterpolator());
        mScanAnimator.start();
    }

    private void stopScanAnimation() {
        if (mScanAnimator != null) {
            mScanAnimator.cancel();
            mScanAnimator = null;
        }
        if (ivScan != null) {
            ivScan.setRotation(0f);
        }
    }



    private void checkPermission() {
        Logger.t(TAG).i("Build.VERSION.SDK_INT =" + Build.VERSION.SDK_INT);
        String[] missingPermissions = getMissingPermissions();
        if (missingPermissions.length == 0) {
            Logger.t(TAG).i("checkPermission,权限已全部授予");
            initBLE();
        } else {
            Logger.t(TAG).i("checkPermission,缺少权限:" + TextUtils.join(",", missingPermissions));
            updateScanStatus("需要蓝牙权限才能搜索附近设备");
            showPermissionRequestDialog(missingPermissions);
        }
    }

    /**
     * 获取当前还缺少的扫描/连接设备所需权限
     */
    private String[] getMissingPermissions() {
        List<String> permissions = new ArrayList<>();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            //Android 12及以上：扫描/连接附近设备需要"附近的设备"权限
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_SCAN) != PackageManager.PERMISSION_GRANTED) {
                permissions.add(Manifest.permission.BLUETOOTH_SCAN);
            }
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED) {
                permissions.add(Manifest.permission.BLUETOOTH_CONNECT);
            }
        } else if (Build.VERSION.SDK_INT > 22) {
            //Android 6.0~11：扫描蓝牙设备需要定位权限
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED
                    || ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                permissions.add(Manifest.permission.ACCESS_FINE_LOCATION);
                permissions.add(Manifest.permission.ACCESS_COARSE_LOCATION);
            }
        }
        return permissions.toArray(new String[0]);
    }

    /**
     * 权限申请弹框：先说明用途再申请；已被永久拒绝时引导去系统设置开启
     */
    private void showPermissionRequestDialog(final String[] missingPermissions) {
        if (isFinishing()) {
            return;
        }
        if (isPermissionPermanentlyDenied(missingPermissions)) {
            showTipsDialog("权限已被拒绝", "搜索附近设备需要蓝牙权限。\n请点击\"去设置\"，在应用权限中开启后返回即可。",
                    "暂不", "去设置", this::openAppSetting);
            return;
        }
        String message = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
                ? "为了搜索并连接附近的蓝牙设备，需要申请\"附近的设备\"权限（扫描与连接），不会用于其他用途。"
                : "为了搜索附近的蓝牙设备，需要申请定位权限，不会用于其他用途。";
        showTipsDialog("申请蓝牙权限", message, "暂不", "去申请", () -> {
            mPermissionRequested = true;
            ActivityCompat.requestPermissions(MainActivity.this, missingPermissions, MY_PERMISSIONS_REQUEST_BLUETOOTH);
        });
    }

    /**
     * 是否已被用户选择"不再询问"（永久拒绝）
     */
    private boolean isPermissionPermanentlyDenied(String[] permissions) {
        if (!mPermissionRequested) {
            return false;
        }
        for (String permission : permissions) {
            if (ActivityCompat.shouldShowRequestPermissionRationale(this, permission)) {
                return false;
            }
        }
        return true;
    }

    private void openAppSetting() {
        try {
            Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
            intent.setData(Uri.fromParts("package", getPackageName(), null));
            startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(mContext, "请到系统设置中手动开启应用权限", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * 展示提示弹框（同一时间只保留一个）
     */
    private void showTipsDialog(String title, String message, String cancelText, String confirmText, Runnable onConfirm) {
        dismissTipsDialog();
        mTipsDialog = new TipsDialog(this, title, message, cancelText, confirmText, onConfirm);
        mTipsDialog.show();
    }

    private void dismissTipsDialog() {
        if (mTipsDialog != null) {
            if (mTipsDialog.isShowing()) {
                mTipsDialog.dismiss();
            }
            mTipsDialog = null;
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String permissions[], @NonNull int[] grantResults) {
        if (requestCode != MY_PERMISSIONS_REQUEST_BLUETOOTH) {
            return;
        }
        Logger.t(TAG).i("onRequestPermissionsResult,MY_PERMISSIONS_REQUEST_BLUETOOTH ");
        if (getMissingPermissions().length == 0) {
            initBLE();
            return;
        }
        updateScanStatus("未获得蓝牙权限，点击右上角图标可重新申请");
        Toast.makeText(mContext, "未获得蓝牙权限，无法搜索设备", Toast.LENGTH_SHORT).show();
    }

    private void initLog() {
        Logger.init(YOUR_APPLICATION)
                .methodCount(0)
                .methodOffset(0)
                .hideThreadInfo()
                .logLevel(LogLevel.FULL)
                .logAdapter(new CustomLogAdapter());
    }

    private boolean scanDevice() {
        //缺少权限时先弹框申请，避免扫描直接报错
        String[] missingPermissions = getMissingPermissions();
        if (missingPermissions.length > 0) {
            showPermissionRequestDialog(missingPermissions);
            return true;
        }
        //蓝牙未开启时弹出打开蓝牙的提示弹框
        if (!checkBLE()) {
            return true;
        }

        mListAddress.clear();
        mListData.clear();
        bleConnectAdatpter.notifyDataSetChanged();
        updateEmptyTips();

        if (mIsConnecting) {
            Toast.makeText(mContext, "设备连接中，请稍候…", Toast.LENGTH_SHORT).show();
            return true;
        }
        mIsScanning = true;
        startScanAnimation();
        updateScanStatus("正在搜索附近设备…");
        VPOperateManager.getInstance().startScanDevice(8, mSearchResponse);
        return false;
    }

    long startConnectTime = 0;

    private void connectDevice(final String mac, final String deviceName) {
        startConnectTime = System.currentTimeMillis();
        VPOperateManager.getInstance().registerConnectStatusListener(mac, mBleConnectStatusListener);
        VPOperateManager.getInstance().connectDevice(mac, deviceName, (code, profile, isoadModel) -> {
            if (code == Code.REQUEST_SUCCESS) {
                //蓝牙与设备的连接状态
                mIsOadModel = isoadModel;
                Logger.t(TAG).i("连接成功，是否是固件升级模式=" + isoadModel);
                updateConnectDialogStatus("连接成功，正在同步设备信息…");
            } else {
                Logger.t(TAG).i("连接失败/链接断开");
                onConnectFailed("连接失败，请确认设备在附近后重试");
            }
        }, state -> {
            if (state == Code.REQUEST_SUCCESS) {
                //蓝牙与设备的连接状态
                Logger.t(TAG).i("监听成功-可进行其他操作");
                updateConnectDialogStatus("连接成功，正在进入设备…");
                mHandler.postDelayed(() -> {
                    finishConnecting();
                    Intent intent = new Intent(mContext, PwdConfirmActivity.class);
                    intent.putExtra("deviceName", deviceName);
                    intent.putExtra("isOADModel", mIsOadModel);
                    intent.putExtra("macAddress", mac);
                    startActivity(intent);
                }, 300);
            } else {
                Logger.t(TAG).i("监听失败，重新连接");
                mHandler.postDelayed(() -> {
                    finishConnecting();
                    Intent intent = new Intent(mContext, OperaterActivity.class);
                    intent.putExtra("isOADModel", mIsOadModel);
                    intent.putExtra("macAddress", mac);
                    startActivity(intent);
                }, 300);
            }
        });
    }

    /**
     * 连接失败：弹框内提示失败原因，稍后关闭弹框并恢复列表
     */
    private void onConnectFailed(String message) {
        runOnUiThread(() -> {
            if (mConnectDialog != null && mConnectDialog.isShowing()) {
                mConnectDialog.showFailed(message);
                mHandler.postDelayed(this::finishConnecting, 1200);
            } else {
                finishConnecting();
            }
            Toast.makeText(mContext, message, Toast.LENGTH_SHORT).show();
        });
    }

    /**
     * 结束一次连接流程，恢复页面状态
     */
    private void finishConnecting() {
        mIsConnecting = false;
        mConnectingMac = null;
        mHandler.removeCallbacks(mConnectTimeoutRunnable);
        if (bleConnectAdatpter != null) {
            bleConnectAdatpter.setConnectingAddress(null);
        }
        dismissConnectDialog();
        if (!mIsScanning) {
            updateScanStatus(mListData.isEmpty()
                    ? "点击右上角图标开始搜索附近设备"
                    : "点击列表中的设备即可连接");
        }
    }

    private void dismissConnectDialog() {
        if (mConnectDialog != null) {
            if (mConnectDialog.isShowing()) {
                mConnectDialog.dismiss();
            }
            mConnectDialog = null;
        }
    }

    private void updateConnectDialogStatus(String status) {
        runOnUiThread(() -> {
            if (mConnectDialog != null && mConnectDialog.isShowing()) {
                mConnectDialog.updateStatus(status);
            }
        });
    }

    private final Runnable mConnectTimeoutRunnable = () -> onConnectFailed("连接超时，请重新连接");

    /**
     * 蓝牙打开or关闭状态
     */
    private void registerBluetoothStateListener() {
        VPOperateManager.getInstance().registerBluetoothStateListener(mBluetoothStateListener);
    }

    /**
     * 监听系统蓝牙的打开和关闭的回调状态
     */
    private final IABleConnectStatusListener mBleConnectStatusListener = new IABleConnectStatusListener() {

        @Override
        public void onConnectStatusChanged(String mac, int status) {
            if (status == Constants.STATUS_CONNECTED) {
                long time = System.currentTimeMillis() - startConnectTime;
                Logger.t(TAG).e("-连接成功-: | 耗时：" + time / 1000 + "s" + time % 1000 + "ms");
                if (mIsConnecting && mac.equals(mConnectingMac)) {
                    updateConnectDialogStatus("蓝牙已连接，正在初始化设备…");
                }
            } else if (status == Constants.STATUS_DISCONNECTED) {
                Logger.t(TAG).i("-----STATUS_DISCONNECTED");
                if (mIsConnecting && mac.equals(mConnectingMac)) {
                    updateConnectDialogStatus("连接已断开，正在重试…");
                }
            }
        }
    };

    /**
     * 监听蓝牙与设备间的回调状态
     */
    private final IABluetoothStateListener mBluetoothStateListener = new IABluetoothStateListener() {
        @Override
        public void onBluetoothStateChanged(boolean openOrClosed) {
            Logger.t(TAG).i("open=" + openOrClosed);
        }
    };


    public static boolean isShowDevice(byte[] scanRecord) {
        if (isBeyondVp(scanRecord)) {
            if (isBrandDevice(scanRecord)) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    /**
     * 扫描的回调
     */
    private final SearchResponse mSearchResponse = new SearchResponse() {
        @Override
        public void onSearchStarted() {
            Logger.t(TAG).i("onSearchStarted");
        }

        @Override
        public void onDeviceFounded(final SearchResult device) {
            Logger.t(TAG).i(String.format("device for %s-%s-%d", device.getName(), device.getAddress(), device.rssi));

            runOnUiThread(() -> {
                if (!mListAddress.contains(device.getAddress())) {
                    mListData.add(device);
                    mListAddress.add(device.getAddress());
                }
                mListData.sort(new DeviceCompare());
                updateEmptyTips();
                bleConnectAdatpter.notifyDataSetChanged();
                if (!mIsConnecting) {
                    updateScanStatus("正在搜索附近设备… 已发现 " + mListData.size() + " 台");
                }
            });
        }

        @Override
        public void onSearchStopped() {
            refreshStop();
            Logger.t(TAG).i("onSearchStopped");
        }

        @Override
        public void onSearchCanceled() {
            refreshStop();
            Logger.t(TAG).i("onSearchCanceled");
        }
    };

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == REQUEST_CODE) {
            if (BluetoothUtils.isBluetoothEnabled()) {
                scanDevice();
            } else {
                refreshStop();
            }
        }
    }

    @Override
    public void onRefresh() {
        String[] missingPermissions = getMissingPermissions();
        if (missingPermissions.length > 0) {
            refreshStop();
            showPermissionRequestDialog(missingPermissions);
            return;
        }
        if (!checkBLE()) {
            refreshStop();
            return;
        }
        if (mIsConnecting) {
            refreshStop();
            Toast.makeText(mContext, "设备连接中，请稍候…", Toast.LENGTH_SHORT).show();
            return;
        }
        Logger.t(TAG).i("onRefresh");
        scanDevice();
    }

    private void initBLE() {
        mBManager = (BluetoothManager) getSystemService(Context.BLUETOOTH_SERVICE);
        if (null != mBManager) {
            mBAdapter = mBManager.getAdapter();
        }
        if (mBAdapter != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            mBScanner = mBAdapter.getBluetoothLeScanner();
        }
        if (!checkBLE()) {
            updateScanStatus("蓝牙未开启，开启后可搜索附近设备");
        }
    }

    /**
     * 检测蓝牙是否开启，未开启时弹出提示弹框引导用户打开
     *
     * @return 是否可以开始扫描
     */
    private boolean checkBLE() { //258025
        // 蓝牙没打开 → 先弹框提示，用户确认后再拉起系统开启蓝牙界面
        if (!BluetoothUtils.isBluetoothEnabled()) {
            showEnableBluetoothDialog();
            return false;
        }
        return true;
    }

    /**
     * 打开蓝牙的提示弹框
     */
    private void showEnableBluetoothDialog() {
        if (isFinishing()) {
            return;
        }
        updateScanStatus("蓝牙未开启，开启后可搜索附近设备");
        showTipsDialog("蓝牙未开启", "搜索附近设备需要开启蓝牙，是否立即打开蓝牙？",
                "暂不", "立即开启", this::requestEnableBluetooth);
    }

    private void requestEnableBluetooth() {
        try {
            Intent enableBtIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
            startActivityForResult(enableBtIntent, REQUEST_CODE);
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(mContext, "无法打开蓝牙，请到系统设置中手动开启", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * 结束刷新
     */
    void refreshStop() {
        Logger.t(TAG).i("refreshComlete");
        mIsScanning = false;
        stopScanAnimation();
        if (mSwipeRefreshLayout.isRefreshing()) {
            mSwipeRefreshLayout.setRefreshing(false);
        }
        if (mIsConnecting) {
            return;
        }
        updateScanStatus(mListData.isEmpty()
                ? "未搜索到设备，请确认蓝牙与权限后重试"
                : "搜索完成，共 " + mListData.size() + " 台设备，点击即可连接");
    }

    @Override
    public void OnRecycleViewClick(int position) {
        if (mIsConnecting) {
            Toast.makeText(mContext, "设备连接中，请稍候…", Toast.LENGTH_SHORT).show();
            return;
        }
        if (position < 0 || position >= mListData.size()) {
            return;
        }
        SearchResult device = mListData.get(position);
        String mac = device.getAddress();
        String deviceName = device.getName();

        // 连接前先停止扫描，避免扫描影响连接
        if (mIsScanning) {
            VPOperateManager.getInstance().stopScanDevice();
            mIsScanning = false;
            stopScanAnimation();
        }
        mSwipeRefreshLayout.setRefreshing(false);

        mIsConnecting = true;
        mConnectingMac = mac;
        bleConnectAdatpter.setConnectingAddress(mac);
        updateScanStatus("正在连接 " + (TextUtils.isEmpty(deviceName) ? mac : deviceName) + "…");

        mConnectDialog = new ConnectStatusDialog(this, this::onCancelConnect);
        mConnectDialog.showConnecting(deviceName, mac);
        mHandler.postDelayed(mConnectTimeoutRunnable, CONNECT_TIMEOUT);

        connectDevice(mac, deviceName);
    }

    /**
     * 用户在 Loading 弹框中取消连接
     */
    private void onCancelConnect() {
        mHandler.removeCallbacks(mConnectTimeoutRunnable);
        // 取消时断开可能正在建立的连接
        VPOperateManager.getInstance().disconnectWatch(code -> {
        });
        finishConnecting();
        Toast.makeText(mContext, "已取消连接", Toast.LENGTH_SHORT).show();
    }

    public String getAppVersion(Context context) {
        try {
            PackageManager manager = context.getPackageManager();
            PackageInfo info = manager.getPackageInfo(context.getPackageName(), 0);
            String version = info.versionName;
            return version;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
