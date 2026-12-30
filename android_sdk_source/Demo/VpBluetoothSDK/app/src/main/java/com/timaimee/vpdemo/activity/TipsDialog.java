package com.timaimee.vpdemo.activity;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.timaimee.vpdemo.R;

/**
 * 通用提示弹框：标题 + 说明文字 + 取消/确定按钮。
 * 仅传一个按钮文字时展示单按钮样式。
 */
public class TipsDialog extends Dialog {

    private final TextView tvTitle;
    private final TextView tvMessage;
    private final TextView tvCancel;
    private final TextView tvConfirm;
    private final View vDivider;

    public TipsDialog(Context context, String title, String message,
                      String cancelText, String confirmText, final Runnable onConfirm) {
        super(context, R.style.loading_dialog);
        setContentView(R.layout.dialog_tips);
        tvTitle = findViewById(R.id.tvTipsTitle);
        tvMessage = findViewById(R.id.tvTipsMessage);
        tvCancel = findViewById(R.id.tvTipsCancel);
        tvConfirm = findViewById(R.id.tvTipsConfirm);
        vDivider = findViewById(R.id.vTipsDivider);

        tvTitle.setText(title);
        tvMessage.setText(message);

        setCancelable(false);
        setCanceledOnTouchOutside(false);

        if (TextUtils.isEmpty(cancelText)) {
            //单按钮样式
            tvCancel.setVisibility(View.GONE);
            vDivider.setVisibility(View.GONE);
        } else {
            tvCancel.setText(cancelText);
            tvCancel.setOnClickListener(v -> dismiss());
        }
        tvConfirm.setText(confirmText);
        tvConfirm.setOnClickListener(v -> {
            dismiss();
            if (onConfirm != null) {
                onConfirm.run();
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
}
