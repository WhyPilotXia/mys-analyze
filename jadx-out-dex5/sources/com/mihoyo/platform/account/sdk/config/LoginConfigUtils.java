package com.mihoyo.platform.account.sdk.config;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LoginConfigUtils {

    @D60.l
    private static final java.lang.String SWITCH_CONFIG_KEY = "switch_config";

    @D60.l
    public static final com.mihoyo.platform.account.sdk.config.LoginConfigUtils INSTANCE = new com.mihoyo.platform.account.sdk.config.LoginConfigUtils();

    @D60.l
    private static java.lang.String spName = "porte_sdk_config";

    private LoginConfigUtils() {
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.SwitchConfig obtain() {
        java.lang.String string;
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext != null && (string = com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.getString(applicationContext, spName, SWITCH_CONFIG_KEY)) != null && string.length() != 0) {
            try {
                return (com.mihoyo.platform.account.sdk.entity.SwitchConfig) new com.google.gson.Gson().fromJson(string, com.mihoyo.platform.account.sdk.entity.SwitchConfig.class);
            } catch (java.lang.Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public final void saveOrUpdate(@D60.m com.mihoyo.platform.account.sdk.entity.SwitchConfig switchConfig) {
        android.content.Context applicationContext;
        if (switchConfig == null) {
            return;
        }
        if ((switchConfig.getHasPwdLogin() || switchConfig.getHasSmsLogin()) && (applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext()) != null) {
            com.mihoyo.platform.utilities.PreferenceUtils preferenceUtils = com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE;
            java.lang.String str = spName;
            java.lang.String json = new com.google.gson.Gson().toJson(switchConfig);
            kotlin.jvm.internal.K.o(json, "Gson().toJson(config)");
            preferenceUtils.saveString(applicationContext, str, SWITCH_CONFIG_KEY, json);
        }
    }

    public final void setEnv(@D60.l com.mihoyo.platform.account.sdk.PorteEnv porteEnv) {
        kotlin.jvm.internal.K.p(porteEnv, "env");
        spName = "porte_sdk_config_" + porteEnv;
    }
}
