package com.mihoyo.platform.account.miyosummer.utils;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ViewUtilsKt {
    public static final void disablePorteForceDark(@D60.l android.view.View view) {
        kotlin.jvm.internal.K.p(view, "<this>");
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            androidx.compose.ui.platform.s.a(view, false);
        }
    }
}
