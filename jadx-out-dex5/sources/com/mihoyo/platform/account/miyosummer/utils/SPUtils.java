package com.mihoyo.platform.account.miyosummer.utils;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class SPUtils {

    @D60.l
    private static final java.lang.String LOGIN_USERNAME_KEY = "login_username";

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.utils.SPUtils INSTANCE = new com.mihoyo.platform.account.miyosummer.utils.SPUtils();

    @D60.l
    private static java.lang.String spName = "prote_sdk_ui_mys";

    private SPUtils() {
    }

    public final void clearUserName() {
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.removeString(applicationContext, spName, LOGIN_USERNAME_KEY);
    }

    @D60.m
    public final java.lang.String getUserName() {
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return null;
        }
        return com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.getString(applicationContext, spName, LOGIN_USERNAME_KEY);
    }

    public final void saveUserName(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "userName");
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.saveString(applicationContext, spName, LOGIN_USERNAME_KEY, str);
    }

    public final void setEnv(@D60.l com.mihoyo.platform.account.sdk.PorteEnv porteEnv) {
        kotlin.jvm.internal.K.p(porteEnv, "env");
        spName = "prote_sdk_ui_mys_" + porteEnv;
    }
}
