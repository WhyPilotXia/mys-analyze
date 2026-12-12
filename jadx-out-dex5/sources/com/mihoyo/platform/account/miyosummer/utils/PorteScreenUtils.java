package com.mihoyo.platform.account.miyosummer.utils;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteScreenUtils {
    private static final int DESIGN_HEIGHT_FULL_MYS = 812;
    private static final int DESIGN_WIDTH_FULL_MYS = 375;

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.utils.PorteScreenUtils INSTANCE = new com.mihoyo.platform.account.miyosummer.utils.PorteScreenUtils();

    private PorteScreenUtils() {
    }

    public final float dp2px(@D60.l android.content.Context context, float f) {
        kotlin.jvm.internal.K.p(context, "context");
        return f * context.getResources().getDisplayMetrics().density;
    }

    public final int getDesignHeight(@D60.l android.content.Context context, int i) {
        kotlin.jvm.internal.K.p(context, "context");
        return (getScreenHeight(context) * i) / DESIGN_HEIGHT_FULL_MYS;
    }

    public final int getDesignWidth(@D60.l android.content.Context context, int i) {
        kotlin.jvm.internal.K.p(context, "context");
        return (getScreenWidth(context) * i) / DESIGN_WIDTH_FULL_MYS;
    }

    public final int getMinScreenPx(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        return java.lang.Math.min(getScreenWidth(context), getScreenHeight(context));
    }

    public final int getScreenHeight(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    public final int getScreenWidth(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public final int getSoftBoardHeight(@D60.l android.app.Activity activity) {
        kotlin.jvm.internal.K.p(activity, "activity");
        android.graphics.Rect rect = new android.graphics.Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int iHeight = rect.height();
        if (getScreenHeight(activity) - iHeight > 200) {
            return getScreenHeight(activity) - iHeight;
        }
        return 0;
    }

    public final float px2dp(@D60.l android.content.Context context, float f) {
        kotlin.jvm.internal.K.p(context, "context");
        return f / context.getResources().getDisplayMetrics().density;
    }

    public final float px2sp(@D60.l android.content.Context context, float f) {
        kotlin.jvm.internal.K.p(context, "context");
        return f / context.getResources().getDisplayMetrics().scaledDensity;
    }

    public final float sp2px(@D60.l android.content.Context context, float f) {
        kotlin.jvm.internal.K.p(context, "context");
        return f * context.getResources().getDisplayMetrics().scaledDensity;
    }
}
