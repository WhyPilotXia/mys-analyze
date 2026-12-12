package com.mihoyo.platform.account.sdk.config;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteBoxConfigManager$fetch$1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>, Ky.N0> {
    public static final com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager$fetch$1 INSTANCE = new com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager$fetch$1();

    public PorteBoxConfigManager$fetch$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>) obj);
        return Ky.N0.a;
    }

    public final void invoke(com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object> commonResponse) {
        java.lang.String strOptString;
        try {
            strOptString = new org.json.JSONObject(java.lang.String.valueOf(commonResponse.getData())).optString("vals");
            kotlin.jvm.internal.K.o(strOptString, "JSONObject(it.data.toString()).optString(\"vals\")");
        } catch (java.lang.Exception e) {
            e.printStackTrace();
            strOptString = "";
        }
        if (strOptString.length() > 0) {
            com.mihoyo.platform.utilities.JsonHelper jsonHelper = com.mihoyo.platform.utilities.JsonHelper.INSTANCE;
            com.mihoyo.platform.account.sdk.config.PorteBoxConfig porteBoxConfig = (com.mihoyo.platform.account.sdk.config.PorteBoxConfig) jsonHelper.fromJSON(strOptString, com.mihoyo.platform.account.sdk.config.PorteBoxConfig.class);
            if (porteBoxConfig != null) {
                com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager porteBoxConfigManager = com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager.INSTANCE;
                com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager.porteBoxConfig = porteBoxConfig;
                android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
                if (applicationContext != null) {
                    com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.saveString(applicationContext, "porte_box_config", "configs", jsonHelper.toJSONString(com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager.porteBoxConfig));
                }
            }
        }
        com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager porteBoxConfigManager2 = com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager.INSTANCE;
        com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager.configReady = true;
    }
}
