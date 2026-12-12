package com.mihoyo.platform.utilities.ui;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ScreenTools {

    @D60.l
    public static final com.mihoyo.platform.utilities.ui.ScreenTools INSTANCE = new com.mihoyo.platform.utilities.ui.ScreenTools();

    private ScreenTools() {
    }

    public final int getDp2px(@D60.l java.lang.Number number) {
        kotlin.jvm.internal.K.p(number, "<this>");
        return (int) android.util.TypedValue.applyDimension(1, number.floatValue(), android.content.res.Resources.getSystem().getDisplayMetrics());
    }

    @D60.m
    public final android.graphics.Rect getLiuHaiRect(@D60.l android.app.Activity activity) {
        kotlin.jvm.internal.K.p(activity, "activity");
        return com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils.INSTANCE.getNotchRect(activity);
    }

    public final int getScreenHeight(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        java.lang.Object systemService = context.getSystemService(e60.C0802s.x1);
        kotlin.jvm.internal.K.n(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        android.util.DisplayMetrics displayMetrics = new android.util.DisplayMetrics();
        ((android.view.WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public final int getScreenWidth(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        java.lang.Object systemService = context.getSystemService(e60.C0802s.x1);
        kotlin.jvm.internal.K.n(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        android.util.DisplayMetrics displayMetrics = new android.util.DisplayMetrics();
        ((android.view.WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }
}
