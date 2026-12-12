package com.mihoyo.platform.account.miyosummer.utils;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class DrawableUtils {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.utils.DrawableUtils INSTANCE = new com.mihoyo.platform.account.miyosummer.utils.DrawableUtils();

    private DrawableUtils() {
    }

    @D60.l
    public final android.graphics.drawable.StateListDrawable newSelectedDrawable(@D60.m android.graphics.drawable.Drawable drawable, @D60.m android.graphics.drawable.Drawable drawable2) {
        android.graphics.drawable.StateListDrawable stateListDrawable = new android.graphics.drawable.StateListDrawable();
        if (drawable2 != null) {
            stateListDrawable.addState(new int[]{android.R.attr.state_selected}, drawable2);
        }
        if (drawable != null) {
            stateListDrawable.addState(new int[0], drawable);
            stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, drawable);
        }
        return stateListDrawable;
    }
}
