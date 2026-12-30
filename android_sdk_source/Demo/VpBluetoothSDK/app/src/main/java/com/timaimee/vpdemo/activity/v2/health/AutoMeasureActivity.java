package com.timaimee.vpdemo.activity.v2.health;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.inuker.bluetooth.library.Code;
import com.orhanobut.logger.Logger;
import com.timaimee.vpdemo.R;
import com.timaimee.vpdemo.activity.AutoMeasureEditActivity;
import com.timaimee.vpdemo.activity.v2.BaseVPBLETestActivity;
import com.timaimee.vpdemo.activity.v2.DeviceMenu;
import com.timaimee.vpdemo.adapter.AutoMeasureAdapter;
import com.timaimee.vpdemo.adapter.AutoMeasureSwitchAdapter;
import com.timaimee.vpdemo.bean.AutoMeasureSwitchItem;
import com.veepoo.protocol.VPOperateManager;
import com.veepoo.protocol.listener.base.IBleWriteResponse;
import com.veepoo.protocol.listener.data.IAllSetDataListener;
import com.veepoo.protocol.listener.data.IAutoMeasureSettingDataListener;
import com.veepoo.protocol.listener.data.ICustomSettingDataListener;
import com.veepoo.protocol.model.datas.AllSetData;
import com.veepoo.protocol.model.datas.AutoMeasureData;
import com.veepoo.protocol.model.enums.EAllSetType;
import com.veepoo.protocol.model.enums.EAutoMeasureType;
import com.veepoo.protocol.model.enums.EFunctionStatus;
import com.veepoo.protocol.model.settings.AllSetSetting;
import com.veepoo.protocol.model.settings.CustomSetting;
import com.veepoo.protocol.model.settings.CustomSettingData;
import com.veepoo.protocol.shareprence.VpSpGetUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * 自动测量页面。
 * 动态区分设备协议：
 * B3 —— 走 readAutoMeasureSettingData/setAutoMeasureSettingData，支持时间段、间隔、灵敏度等编辑；
 * B8 —— 走个性化设置(readCustomSetting/changeCustomSetting)+血氧自动监测(readSpo2hAutoDetect/settingSpo2hAutoDetect)，只有开关。
 */
public class AutoMeasureActivity extends BaseVPBLETestActivity implements IAutoMeasureSettingDataListener,
        AutoMeasureAdapter.OnAutoMeasureOptListener, AutoMeasureSwitchAdapter.OnAutoMeasureSwitchListener,
        ICustomSettingDataListener, IAllSetDataListener {

    private static final String TAG = "AutoMeasureActivity";

    private Button btnRefreshList;
    private RecyclerView rvAutoMeasure;
    private TextView tvEmptyHint;

    private AutoMeasureAdapter adapter;
    private AutoMeasureSwitchAdapter switchAdapter;
    private final List<AutoMeasureData> data = new ArrayList<>();
    private final List<AutoMeasureSwitchItem> switchItems = new ArrayList<>();

    /**当前设备是否为B8协议(个性化设置)的自动测量*/
    private boolean isB8Model;
    /**B8模式下个性化设置数据*/
    private CustomSettingData customSettingData;
    /**B8模式下血氧自动监测数据*/
    private AllSetData spo2hAutoDetectData;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide(); // 隐藏ActionBar
        }
        super.onCreate(savedInstanceState);
    }

    @Override
    public int getLayoutID() {
        return R.layout.activity_auto_measure;
    }

    @Override
    public String pageTitle() {
        return DeviceMenu.Health.AUTO_MEASURE;
    }

    @Override
    public void initView() {
        btnRefreshList = findViewById(R.id.btnRefreshList);
        rvAutoMeasure = findViewById(R.id.rvAutoMeasure);
        tvEmptyHint = findViewById(R.id.tvEmptyHint);
        rvAutoMeasure.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AutoMeasureAdapter(data, this);
        switchAdapter = new AutoMeasureSwitchAdapter(switchItems, this);
        rvAutoMeasure.setAdapter(adapter);
        btnRefreshList.setOnClickListener(v -> readSetting());
    }

    @Override
    public void initData() {

    }

    @Override
    public void initEvent() {

    }

    @Override
    protected void onResume() {
        super.onResume();
        readSetting();
    }

    /**
     * 读取自动测量设置：按设备能力动态选择B3或B8协议
     */
    private void readSetting() {
        data.clear();
        switchItems.clear();
        adapter.notifyDataSetChanged();
        switchAdapter.notifyDataSetChanged();
        customSettingData = null;
        spo2hAutoDetectData = null;

        VpSpGetUtil util = VpSpGetUtil.getVpSpVariInstance(this);
        if (util.isSupportAutoMeasure()) {
            //B3协议
            isB8Model = false;
            rvAutoMeasure.setAdapter(adapter);
            showLoadingHint();
            VPOperateManager.getInstance().readAutoMeasureSettingData(defaultResponse, this);
            Logger.t(TAG).e("-自动测量-: | B3");
            return;
        }
        if (util.isSupportFivemiuteHeart() || util.isSupportFivemiuteBp() || util.isSupportSpo2hDetectionSwitch()) {
            //B8协议
            isB8Model = true;
            rvAutoMeasure.setAdapter(switchAdapter);
            readB8Setting();
            Logger.t(TAG).e("-自动测量-: | B8");
            return;
        }
        isB8Model = false;
        rvAutoMeasure.setAdapter(adapter);
        showEmptyHint("当前设备不支持自动测量");
    }

    /**
     * B8协议：个性化设置 + 血氧自动监测(如果设备支持)
     */
    private void readB8Setting() {
        showLoadingHint();
        boolean supportSpo2h = VpSpGetUtil.getVpSpVariInstance(this).isSupportSpo2hDetectionSwitch();
        VPOperateManager.getInstance().readCustomSetting(b8WriteResponse, this);
        if (supportSpo2h) {
            VPOperateManager.getInstance().readSpo2hAutoDetect(b8WriteResponse, this);
        }
    }

    private final IBleWriteResponse b8WriteResponse = code -> {
        if (code != Code.REQUEST_SUCCESS) {
            showMsg("指令写入失败，请重试");
            //写入失败时重新读取设备状态，回滚页面上的开关
            readB8Setting();
        }
    };

    private void buildB8Items() {
        switchItems.clear();
        CustomSettingData setting = customSettingData;
        if (setting != null) {
            addB8Item(setting.getAutoHeartDetect(), EAutoMeasureType.PULSE_RATE, "心率自动监测", "设备定时自动测量心率，数据自动记录");
            addB8Item(setting.getAutoBpDetect(), EAutoMeasureType.BLOOD_PRESSURE, "血压自动监测", "设备定时自动测量血压，数据自动记录");
        }
        if (spo2hAutoDetectData != null) {
            switchItems.add(new AutoMeasureSwitchItem(EAutoMeasureType.BLOOD_OXYGEN, "血氧自动监测",
                    getSpo2hDesc(), spo2hAutoDetectData.getIsOpen() == 1));
        }
        if (setting != null) {
            addB8Item(setting.getAutoHrv(), EAutoMeasureType.HRV, "HRV自动监测", "设备定时自动测量心率变异性");
            addB8Item(setting.getAutoTemperatureDetect(), EAutoMeasureType.BODY_TEMPERATURE, "体温自动监测", "设备定时自动测量体温");
            addB8Item(setting.getBloodGlucoseDetection(), EAutoMeasureType.BLOOD_GLUCOSE, "血糖自动监测", "设备定时自动测量血糖");
            addB8Item(setting.getStressDetect(), EAutoMeasureType.STRESS, "压力自动监测", "设备定时自动测量压力");
            addB8Item(setting.getBloodComponentDetect(), EAutoMeasureType.BLOOD_COMPOSITION, "血液成分自动监测", "设备定时自动测量血液成分");
            addB8Item(setting.getFallDetection(), EAutoMeasureType.FALL_DETECTION, "跌倒检测", "检测到跌倒时提醒");
        }
        switchAdapter.notifyDataSetChanged();
        if (switchItems.isEmpty()) {
            showEmptyHint("当前设备不支持自动测量");
        } else {
            hideEmptyHint();
        }
    }

    private void addB8Item(EFunctionStatus status, EAutoMeasureType type, String name, String desc) {
        if (status == null || !status.isHaveFunction()) {
            return;
        }
        switchItems.add(new AutoMeasureSwitchItem(type, name, desc, status.isOpen()));
    }

    private String getSpo2hDesc() {
        int startMinute = spo2hAutoDetectData.getStartHour() * 60 + spo2hAutoDetectData.getStartMinute();
        int endMinute = spo2hAutoDetectData.getEndHour() * 60 + spo2hAutoDetectData.getEndMinute();
        if (startMinute == 0 && endMinute == 0) {
            return "开启后设备定时自动监测血氧";
        }
        return String.format(Locale.CHINA, "监测时段 %02d:%02d-%02d:%02d",
                startMinute / 60, startMinute % 60, endMinute / 60, endMinute % 60);
    }

    private void showLoadingHint() {
        showEmptyHint("正在读取自动测量设置...");
    }

    private void showEmptyHint(String msg) {
        tvEmptyHint.setText(msg);
        tvEmptyHint.setVisibility(View.VISIBLE);
    }

    private void hideEmptyHint() {
        tvEmptyHint.setVisibility(View.GONE);
    }

    //================ B3协议回调 ================

    @Override
    public void onSettingDataChange(List<AutoMeasureData> autoMeasureDataList) {
        if (isB8Model) {
            return;
        }
        data.clear();
        data.addAll(autoMeasureDataList);
        adapter.notifyDataSetChanged();
        if (data.isEmpty()) {
            showEmptyHint("当前设备不支持自动测量");
        } else {
            hideEmptyHint();
        }
    }

    @Override
    public void onSettingDataChangeFail() {
        showMsg("设置失败");
    }

    @Override
    public void onSettingDataChangeSuccess() {
        showMsg("设置成功");
        adapter.notifyDataSetChanged();
    }

    @Override
    public void onToggleChanged(AutoMeasureData data) {
        VPOperateManager.getInstance().setAutoMeasureSettingData(defaultResponse, data, this);
    }

    @Override
    public void onItemClick(AutoMeasureData data) {
        selectData = data;
        startActivity(new Intent(this, AutoMeasureEditActivity.class));
    }

    //================ B8协议回调 ================

    @Override
    public void OnSettingDataChange(CustomSettingData customSettingData) {
        if (!isB8Model) {
            return;
        }
        this.customSettingData = customSettingData;
        buildB8Items();
    }

    @Override
    public void onAllSetDataChangeListener(AllSetData allSetData) {
        spo2hAutoDetectData = allSetData;
        if (!isB8Model) {
            return;
        }
        buildB8Items();
    }

    @Override
    public void onToggleChanged(AutoMeasureSwitchItem item, boolean isOpen) {
        if (item.type == EAutoMeasureType.BLOOD_OXYGEN) {
            //血氧自动监测走多设置协议
            if (spo2hAutoDetectData == null) {
                return;
            }
            AllSetSetting setting = new AllSetSetting(EAllSetType.SPO2H_NIGHT_AUTO_DETECT,
                    spo2hAutoDetectData.getStartHour(), spo2hAutoDetectData.getStartMinute(),
                    spo2hAutoDetectData.getEndHour(), spo2hAutoDetectData.getEndMinute(),
                    0, isOpen ? 1 : 0);
            VPOperateManager.getInstance().settingSpo2hAutoDetect(b8WriteResponse, this, setting);
            return;
        }
        if (customSettingData == null) {
            return;
        }
        EFunctionStatus status = isOpen ? EFunctionStatus.SUPPORT_OPEN : EFunctionStatus.SUPPORT_CLOSE;
        switch (item.type) {
            case PULSE_RATE:
                customSettingData.setAutoHeartDetect(status);
                break;
            case BLOOD_PRESSURE:
                customSettingData.setAutoBpDetect(status);
                break;
            case HRV:
                customSettingData.setAutoHrv(status);
                break;
            case BODY_TEMPERATURE:
                customSettingData.setAutoTemperatureDetect(status);
                break;
            case BLOOD_GLUCOSE:
                customSettingData.setBloodGlucoseDetection(status);
                break;
            case STRESS:
                customSettingData.setStressDetect(status);
                break;
            case BLOOD_COMPOSITION:
                customSettingData.setBloodComponentDetect(status);
                break;
            case FALL_DETECTION:
                customSettingData.setFallDetection(status);
                break;
            default:
                break;
        }
        VPOperateManager.getInstance().changeCustomSetting(b8WriteResponse, this, new CustomSetting(customSettingData));
    }

    public static AutoMeasureData selectData = null;

    private void showMsg(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }

}
