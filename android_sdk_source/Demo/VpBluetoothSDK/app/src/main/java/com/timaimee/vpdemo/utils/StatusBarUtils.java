package com.timaimee.vpdemo.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;

/**
 * 状态栏颜色处理
 * <p>
 * 1、常规方式：强制窗口状态栏 / 导航栏为黑色、图标为白色（覆盖 ImmersionBar 在 onCreate 里的设置）；
 * <p>
 * 2、兜底：若系统仍然强制了沉浸式（Android 15 上即使关闭了 edge-to-edge 强制也可能被某些 ROM 忽略），
 * 状态栏区域透出的是页面背景色，此时才在状态栏高度的位置铺一层黑色遮罩。
 * 遮罩是否显示由运行时判断（内容是否真的顶到屏幕最顶部），且不会改变页面自身的背景与布局。
 */
public final class StatusBarUtils {

    private static final String SCRIM_TAG = "vp_status_bar_scrim";

    private StatusBarUtils() {
    }

    public static void applyBlackStatusBar(final Activity activity) {
        if (activity == null) {
            return;
        }
        final Window window = activity.getWindow();
        if (window == null) {
            return;
        }

        // 1.常规方式：黑色状态栏 + 白色图标
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
        window.setStatusBarColor(Color.BLACK);
        window.setNavigationBarColor(Color.BLACK);
        View decor = window.getDecorView();
        decor.setSystemUiVisibility(
                decor.getSystemUiVisibility() & ~View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);

        // 2.兜底遮罩：只在内容确实延伸到状态栏下方时才显示
        final ViewGroup content = activity.findViewById(android.R.id.content);
        if (content == null || content.findViewWithTag(SCRIM_TAG) != null) {
            return;
        }
        final View scrim = new View(activity);
        scrim.setTag(SCRIM_TAG);
        scrim.setBackgroundColor(Color.BLACK);
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0);
        params.gravity = Gravity.TOP;
        content.addView(scrim, params);

        content.addOnLayoutChangeListener((v, left, top, right, bottom,
                                           oldLeft, oldTop, oldRight, oldBottom) ->
                updateScrim(activity, content, scrim));
        content.post(() -> updateScrim(activity, content, scrim));
    }

    private static void updateScrim(Activity activity, ViewGroup content, View scrim) {
        int statusBarHeight = getStatusBarHeight(activity, content);
        int[] location = new int[2];
        content.getLocationOnScreen(location);
        boolean visible = statusBarHeight > 0
                && location[1] == 0
                && !isFullScreen(activity);
        if (!visible) {
            scrim.setVisibility(View.GONE);
            return;
        }
        FrameLayout.LayoutParams params = (FrameLayout.LayoutParams) scrim.getLayoutParams();
        params.height = statusBarHeight;
        // 内容容器带顶部内边距时，遮罩要上移到状态栏区域
        params.topMargin = -content.getPaddingTop();
        scrim.setLayoutParams(params);
        scrim.setVisibility(View.VISIBLE);
    }

    private static boolean isFullScreen(Activity activity) {
        Window window = activity.getWindow();
        if (window == null) {
            return false;
        }
        int flags = window.getAttributes().flags;
        if ((flags & WindowManager.LayoutParams.FLAG_FULLSCREEN) != 0) {
            return true;
        }
        return (window.getDecorView().getSystemUiVisibility() & View.SYSTEM_UI_FLAG_FULLSCREEN) != 0;
    }

    private static int getStatusBarHeight(Context context, View content) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && content.getRootWindowInsets() != null) {
            int inset = content.getRootWindowInsets().getSystemWindowInsetTop();
            if (inset > 0) {
                return inset;
            }
        }
        int resId = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (resId > 0) {
            return context.getResources().getDimensionPixelSize(resId);
        }
        return (int) (24 * context.getResources().getDisplayMetrics().density + 0.5f);
    }
}
