package com.mihoyo.platform.sdk.devicefp;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class FingerprintService {

    @D60.l
    public static final com.mihoyo.platform.sdk.devicefp.FingerprintService INSTANCE = new com.mihoyo.platform.sdk.devicefp.FingerprintService();

    @D60.l
    private static java.lang.String PACKAGE_SDK_VERSION = "";

    private FingerprintService() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchFingerprint$lambda$1(com.mihoyo.platform.sdk.devicefp.CommonRequiredParams commonRequiredParams, android.content.Context context, java.util.ArrayList arrayList, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7, java.lang.String str8, java.lang.String str9, android.os.Handler handler, com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback commonCallback) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(commonRequiredParams, "$requireParams");
        kotlin.jvm.internal.K.p(context, "$context");
        kotlin.jvm.internal.K.p(arrayList, "$extProperties");
        kotlin.jvm.internal.K.p(str2, "$uniqueIdentifierType");
        kotlin.jvm.internal.K.p(str3, "$host");
        kotlin.jvm.internal.K.p(str4, "$deviceId");
        kotlin.jvm.internal.K.p(str5, "$seedId");
        kotlin.jvm.internal.K.p(str6, "$seedTime");
        kotlin.jvm.internal.K.p(str7, "$platform");
        kotlin.jvm.internal.K.p(str8, "$devicefp");
        kotlin.jvm.internal.K.p(str9, "$appName");
        kotlin.jvm.internal.K.p(handler, "$handler");
        kotlin.jvm.internal.K.p(commonCallback, "$callback");
        java.util.HashMap<java.lang.String, java.lang.Object> mapProcessExtensionParams = commonRequiredParams.processExtensionParams(context, arrayList);
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        jSONObject.put(com.mihoyo.platform.account.sdk.utils.DeviceUtils.DEVICE_ID_KEY, str4);
        jSONObject.put("seed_id", str5);
        jSONObject.put("seed_time", str6);
        jSONObject.put("platform", str7);
        jSONObject.put("device_fp", str8);
        jSONObject.put("app_name", str9);
        kotlin.jvm.internal.K.n(mapProcessExtensionParams, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        jSONObject.put("ext_fields", new org.json.JSONObject(mapProcessExtensionParams).toString());
        if (str != null && str.length() != 0) {
            if (kotlin.jvm.internal.K.g(str2, com.mihoyo.platform.sdk.devicefp.SDKConstant.OS)) {
                jSONObject.put("hoyolab_device_id", str);
            } else if (kotlin.jvm.internal.K.g(str2, com.mihoyo.platform.sdk.devicefp.SDKConstant.CN)) {
                jSONObject.put("bbs_device_id", str);
            }
        }
        com.mihoyo.platform.sdk.devicefp.IDeviceFingerLogger logger = com.mihoyo.platform.sdk.devicefp.EventReport.INSTANCE.getLogger();
        if (logger != null) {
            java.lang.String string = jSONObject.toString();
            kotlin.jvm.internal.K.o(string, "params.toString()");
            logger.log("get_fp_start", "", string);
        }
        com.mihoyo.platform.sdk.devicefp.NetEngine.INSTANCE.syncPostRequest(str3 + "/device-fp/api/getFp", jSONObject, new com.mihoyo.platform.sdk.devicefp.FingerprintService$fetchFingerprint$1$2(handler, commonCallback), new com.mihoyo.platform.sdk.devicefp.NetEngine.IConverter<org.json.JSONObject, java.lang.String>() { // from class: com.mihoyo.platform.sdk.devicefp.FingerprintService$fetchFingerprint$1$3
            @Override // com.mihoyo.platform.sdk.devicefp.NetEngine.IConverter
            @D60.l
            public java.lang.String requestToString(@D60.l org.json.JSONObject jSONObject2) {
                kotlin.jvm.internal.K.p(jSONObject2, "request");
                java.lang.String string2 = jSONObject2.toString();
                kotlin.jvm.internal.K.o(string2, "request.toString()");
                return string2;
            }

            @Override // com.mihoyo.platform.sdk.devicefp.NetEngine.IConverter
            @D60.l
            public java.lang.String stringToResponse(@D60.l java.lang.String str10) {
                kotlin.jvm.internal.K.p(str10, "response");
                java.lang.String strOptString = new org.json.JSONObject(str10).optString("device_fp");
                kotlin.jvm.internal.K.o(strOptString, "JSONObject(response).optString(\"device_fp\")");
                return strOptString;
            }
        });
    }

    public final void fetchFingerprint(@D60.l final android.content.Context context, @D60.l final java.lang.String str, @D60.l final java.lang.String str2, @D60.m final java.lang.String str3, @D60.l final java.lang.String str4, @D60.l final java.lang.String str5, @D60.l final java.lang.String str6, @D60.l final java.lang.String str7, @D60.l final java.lang.String str8, @D60.l final java.util.ArrayList<java.lang.String> arrayList, @D60.l final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams commonRequiredParams, @D60.l final java.lang.String str9, @D60.l final com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback<java.lang.String> commonCallback) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "host");
        kotlin.jvm.internal.K.p(str2, "deviceId");
        kotlin.jvm.internal.K.p(str4, "devicefp");
        kotlin.jvm.internal.K.p(str5, "seedId");
        kotlin.jvm.internal.K.p(str6, "seedTime");
        kotlin.jvm.internal.K.p(str7, "platform");
        kotlin.jvm.internal.K.p(str8, "appName");
        kotlin.jvm.internal.K.p(arrayList, "extProperties");
        kotlin.jvm.internal.K.p(commonRequiredParams, "requireParams");
        kotlin.jvm.internal.K.p(str9, "uniqueIdentifierType");
        kotlin.jvm.internal.K.p(commonCallback, Mt.a.b);
        final android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper());
        new java.lang.Thread(new java.lang.Runnable() { // from class: com.mihoyo.platform.sdk.devicefp.b
            @Override // java.lang.Runnable
            public final void run() throws org.json.JSONException {
                com.mihoyo.platform.sdk.devicefp.FingerprintService.fetchFingerprint$lambda$1(commonRequiredParams, context, arrayList, str3, str9, str, str2, str5, str6, str7, str4, str8, handler, commonCallback);
            }
        }).start();
    }

    @D60.l
    public final java.lang.String getPACKAGE_SDK_VERSION() {
        return PACKAGE_SDK_VERSION;
    }

    public final void loadPropertiesList(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback<com.mihoyo.platform.sdk.devicefp.bean.ConfigInfo> commonCallback) {
        kotlin.jvm.internal.K.p(str, "host");
        kotlin.jvm.internal.K.p(str2, "platform");
        kotlin.jvm.internal.K.p(str3, "appName");
        kotlin.jvm.internal.K.p(commonCallback, Mt.a.b);
        com.mihoyo.platform.sdk.devicefp.NetEngine.INSTANCE.beginGetRequest(str + "/device-fp/api/getExtList?platform=" + str2 + "&app_name=" + str3, "", commonCallback, new com.mihoyo.platform.sdk.devicefp.NetEngine.IConverter<java.lang.String, com.mihoyo.platform.sdk.devicefp.bean.ConfigInfo>() { // from class: com.mihoyo.platform.sdk.devicefp.FingerprintService.loadPropertiesList.1
            @Override // com.mihoyo.platform.sdk.devicefp.NetEngine.IConverter
            @D60.l
            public java.lang.String requestToString(@D60.l java.lang.String str4) {
                kotlin.jvm.internal.K.p(str4, "request");
                return "";
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.mihoyo.platform.sdk.devicefp.NetEngine.IConverter
            @D60.l
            public com.mihoyo.platform.sdk.devicefp.bean.ConfigInfo stringToResponse(@D60.l java.lang.String str4) {
                kotlin.jvm.internal.K.p(str4, "response");
                com.mihoyo.platform.sdk.devicefp.bean.ConfigInfo configInfo = new com.mihoyo.platform.sdk.devicefp.bean.ConfigInfo();
                org.json.JSONArray jSONArrayOptJSONArray = new org.json.JSONObject(str4).optJSONArray("ext_list");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        configInfo.getPropertiesList().add(jSONArrayOptJSONArray.getString(i));
                    }
                }
                return configInfo;
            }
        });
    }

    public final void setPACKAGE_SDK_VERSION(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        PACKAGE_SDK_VERSION = str;
    }
}
