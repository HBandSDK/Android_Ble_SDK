package com.timaimee.vpdemo.activity;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.timaimee.vpdemo.R;

/**
 * 设备连接中的 Loading 弹框，展示当前连接状态，并支持取消连接
 */
public class ConnectStatusDialog extends Dialog {

    private final ImageView ivLoading;
    private final TextView tvTitle;
    private final TextView tvDevice;
    private final TextView tvStatus;
    private final TextView tvCancel;
    /**
     * 是否处于等待连接状态，只有该状态下点击按钮才算取消连接
     */
    private boolean mWaitingCancel = true;

    public ConnectStatusDialog(Context context, final Runnable onCancel) {
        super(context, R.style.loading_dialog);
        setContentView(R.layout.dialog_connecting);
        ivLoading = findViewById(R.id.ivConnectLoading);
        tvTitle = findViewById(R.id.tvConnectTitle);
        tvDevice = findViewById(R.id.tvConnectDevice);
        tvStatus = findViewById(R.id.tvConnectStatus);
        tvCancel = findViewById(R.id.tvConnectCancel);

        setCancelable(false);
        setCanceledOnTouchOutside(false);
        tvCancel.setOnClickListener(v -> {
            boolean isCancelConnect = mWaitingCancel;
            dismiss();
            if (isCancelConnect && onCancel != null) {
                onCancel.run();
            }
        });

        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            window.addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
            WindowManager.LayoutParams lp = window.getAttributes();
            lp.dimAmount = 0.45f;
            window.setAttributes(lp);
        }
    }

    @Override
    public void dismiss() {
        stopLoadingAnimation();
        super.dismiss();
    }

    /**
     * 启动 loading 动画
     */
    private void startLoadingAnimation() {
        ivLoading.setVisibility(View.VISIBLE);
        Drawable drawable = ivLoading.getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }

    /**
     * 停止 loading 动画
     */
    private void stopLoadingAnimation() {
        Drawable drawable = ivLoading.getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        ivLoading.setVisibility(View.GONE);
    }

    /**
     * 展示"正在连接"状态
     */
    public void showConnecting(String deviceName, String address) {
        mWaitingCancel = true;
        startLoadingAnimation();
        tvTitle.setText("正在连接设备");
        tvTitle.setTextColor(ContextCompat.getColor(getContext(), R.color.text_primary));

        String name = TextUtils.isEmpty(deviceName) ? "未知设备" : deviceName;
        tvDevice.setText(name + "\n" + address);
        tvDevice.setVisibility(View.VISIBLE);

        tvStatus.setText("正在建立蓝牙连接，请稍候…");
        tvStatus.setTextColor(ContextCompat.getColor(getContext(), R.color.device_icon_color));
        tvCancel.setVisibility(View.VISIBLE);
        if (!isShowing()) {
            show();
        }
    }

    /**
     * 更新连接过程中的状态提示
     */
    public void updateStatus(String status) {
        if (isShowing()) {
            tvStatus.setText(status);
        }
    }

    /**
     * 展示连接失败状态
     */
    public void showFailed(String status) {
        if (!isShowing()) {
            return;
        }
        mWaitingCancel = false;
        stopLoadingAnimation();
        tvTitle.setText("连接失败");
        tvTitle.setTextColor(ContextCompat.getColor(getContext(), R.color.text_primary));
        tvStatus.setText(status);
        tvStatus.setTextColor(ContextCompat.getColor(getContext(), R.color.signal_weak));
        tvCancel.setText("关闭");
    }
}
