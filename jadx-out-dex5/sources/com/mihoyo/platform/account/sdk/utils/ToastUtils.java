package com.mihoyo.platform.account.sdk.utils;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ToastUtils {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.utils.ToastUtils INSTANCE = new com.mihoyo.platform.account.sdk.utils.ToastUtils();

    private ToastUtils() {
    }

    public final void show(@D60.l java.lang.String str) {
        kotlin.jvm.functions.Function2<android.content.Context, java.lang.String, Ky.N0> toastHandler$passport_sdk_release;
        kotlin.jvm.internal.K.p(str, "text");
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null || str.length() == 0 || (toastHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getToastHandler$passport_sdk_release()) == null) {
            return;
        }
        toastHandler$passport_sdk_release.invoke(applicationContext, str);
    }
}
