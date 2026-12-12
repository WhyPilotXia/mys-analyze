package com.mihoyo.platform.sdk.devicefp;

@kotlin.jvm.internal.r0({"SMAP\nAbstractDeviceUniqueIdentifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractDeviceUniqueIdentifier.kt\ncom/mihoyo/platform/sdk/devicefp/AbstractDeviceUniqueIdentifier\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,191:1\n1855#2,2:192\n*S KotlinDebug\n*F\n+ 1 AbstractDeviceUniqueIdentifier.kt\ncom/mihoyo/platform/sdk/devicefp/AbstractDeviceUniqueIdentifier\n*L\n71#1:192,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractDeviceUniqueIdentifier implements com.mihoyo.platform.sdk.devicefp.IDeviceUniqueIdentifier {

    @D60.m
    private com.mihoyo.platform.sdk.devicefp.Config config;

    @D60.m
    private android.content.Context context;

    @D60.l
    private final java.util.ArrayList<com.mihoyo.platform.sdk.devicefp.IFingerprintChangedListener> fingerprintChangedListeners = new java.util.ArrayList<>();

    @D60.l
    private java.lang.String deviceFingerprint = "";

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchFingerprint(final android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.util.ArrayList<java.lang.String> arrayList, java.lang.String str7) {
        com.mihoyo.platform.sdk.devicefp.FingerprintService.INSTANCE.fetchFingerprint(context, getHostProvider().getHost(), str, str2, obtain(), str3, str4, str5, str6, arrayList, getRequiredParams(), str7, new com.mihoyo.platform.sdk.devicefp.NetEngine.DefaultCommonCallback<java.lang.String>() { // from class: com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier.fetchFingerprint.1
            @Override // com.mihoyo.platform.sdk.devicefp.NetEngine.DefaultCommonCallback, com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback
            public void onFailure(@D60.l java.lang.Exception exc) {
                kotlin.jvm.internal.K.p(exc, "exception");
                super.onFailure(exc);
                com.mihoyo.platform.sdk.devicefp.IDeviceFingerLogger logger = com.mihoyo.platform.sdk.devicefp.EventReport.INSTANCE.getLogger();
                if (logger != null) {
                    java.lang.String message = exc.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    logger.log("get_fp_result", Mt.f.c, message);
                }
                com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier.this.requestError();
            }

            @Override // com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback
            public void onSuccess(@D60.l java.lang.String str8) {
                kotlin.jvm.internal.K.p(str8, "response");
                if (kotlin.jvm.internal.K.g(str8, "")) {
                    com.mihoyo.platform.sdk.devicefp.IDeviceFingerLogger logger = com.mihoyo.platform.sdk.devicefp.EventReport.INSTANCE.getLogger();
                    if (logger != null) {
                        logger.log("get_fp_result", Mt.f.c, "response fp empty");
                        return;
                    }
                    return;
                }
                com.mihoyo.platform.sdk.devicefp.IDeviceFingerLogger logger2 = com.mihoyo.platform.sdk.devicefp.EventReport.INSTANCE.getLogger();
                if (logger2 != null) {
                    logger2.log("get_fp_result", Mt.f.b, str8);
                }
                com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier.this.updateDeviceId(context, str8);
                com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier abstractDeviceUniqueIdentifier = com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier.this;
                abstractDeviceUniqueIdentifier.onFingerprintChanged(abstractDeviceUniqueIdentifier.deviceFingerprint);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFingerprintChanged$lambda$1(com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier abstractDeviceUniqueIdentifier, java.lang.String str) {
        kotlin.jvm.internal.K.p(abstractDeviceUniqueIdentifier, "this$0");
        kotlin.jvm.internal.K.p(str, "$deviceFp");
        java.util.Iterator<T> it = abstractDeviceUniqueIdentifier.fingerprintChangedListeners.iterator();
        while (it.hasNext()) {
            ((com.mihoyo.platform.sdk.devicefp.IFingerprintChangedListener) it.next()).onDeviceFingerprintChange(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestError() {
        android.content.Context context = this.context;
        if (context == null) {
            throw new java.lang.RuntimeException("please call DeviceUniqueIdentifier#init first.");
        }
        com.mihoyo.platform.sdk.devicefp.DeviceFingerprintSharedPreferences deviceFingerprintSharedPreferences = com.mihoyo.platform.sdk.devicefp.DeviceFingerprintSharedPreferences.INSTANCE;
        java.lang.String deviceFingerprint = deviceFingerprintSharedPreferences.getDeviceFingerprint(context);
        if (deviceFingerprint == null) {
            deviceFingerprint = "";
        }
        if (deviceFingerprint.length() < 11) {
            updateDeviceId(context, deviceFingerprintSharedPreferences.newErrorDeviceId());
            onFingerprintChanged(this.deviceFingerprint);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.String requireSeedId(android.content.Context context, com.mihoyo.platform.sdk.devicefp.bean.ConfigInfo configInfo) throws org.json.JSONException {
        com.mihoyo.platform.sdk.devicefp.DeviceFingerprintSharedPreferences deviceFingerprintSharedPreferences = com.mihoyo.platform.sdk.devicefp.DeviceFingerprintSharedPreferences.INSTANCE;
        java.lang.String seedId = deviceFingerprintSharedPreferences.getSeedId(context);
        if (seedId != null && !kotlin.jvm.internal.K.g(seedId, "")) {
            return seedId;
        }
        java.lang.String strNewSeedId = deviceFingerprintSharedPreferences.newSeedId();
        deviceFingerprintSharedPreferences.saveSeedId(context, strNewSeedId);
        return strNewSeedId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateDeviceId(android.content.Context context, java.lang.String str) {
        this.deviceFingerprint = str;
        com.mihoyo.platform.sdk.devicefp.DeviceFingerprintSharedPreferences.INSTANCE.saveDeviceFingerprint(context, str);
    }

    public final void generateFingerprint(@D60.l final com.mihoyo.platform.sdk.devicefp.Config config) {
        kotlin.jvm.internal.K.p(config, "config");
        com.mihoyo.platform.sdk.devicefp.FingerprintService fingerprintService = com.mihoyo.platform.sdk.devicefp.FingerprintService.INSTANCE;
        java.lang.String sdkVersion = config.getSdkVersion();
        if (sdkVersion == null) {
            sdkVersion = "";
        }
        fingerprintService.setPACKAGE_SDK_VERSION(sdkVersion);
        com.mihoyo.platform.sdk.devicefp.IDeviceFingerLogger logger = com.mihoyo.platform.sdk.devicefp.EventReport.INSTANCE.getLogger();
        if (logger != null) {
            logger.log("get_ext_start", "", "");
        }
        fingerprintService.loadPropertiesList(getHostProvider().getHost(), config.getPlatform(), config.getAppName(), new com.mihoyo.platform.sdk.devicefp.NetEngine.DefaultCommonCallback<com.mihoyo.platform.sdk.devicefp.bean.ConfigInfo>() { // from class: com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier.generateFingerprint.1
            @Override // com.mihoyo.platform.sdk.devicefp.NetEngine.DefaultCommonCallback, com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback
            public void onFailure(@D60.l java.lang.Exception exc) {
                kotlin.jvm.internal.K.p(exc, "exception");
                super.onFailure(exc);
                com.mihoyo.platform.sdk.devicefp.IDeviceFingerLogger logger2 = com.mihoyo.platform.sdk.devicefp.EventReport.INSTANCE.getLogger();
                if (logger2 != null) {
                    java.lang.String message = exc.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    logger2.log("get_ext_result", Mt.f.c, message);
                }
                com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier.this.requestError();
            }

            @Override // com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback
            public void onSuccess(@D60.l com.mihoyo.platform.sdk.devicefp.bean.ConfigInfo configInfo) {
                kotlin.jvm.internal.K.p(configInfo, "response");
                com.mihoyo.platform.sdk.devicefp.IDeviceFingerLogger logger2 = com.mihoyo.platform.sdk.devicefp.EventReport.INSTANCE.getLogger();
                if (logger2 != null) {
                    java.lang.String string = configInfo.getPropertiesList().toString();
                    kotlin.jvm.internal.K.o(string, "response.propertiesList.toString()");
                    logger2.log("get_ext_result", Mt.f.b, string);
                }
                android.content.Context context = com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier.this.getContext();
                if (context == null) {
                    throw new java.lang.RuntimeException("please call DeviceUniqueIdentifier#init first.");
                }
                org.json.JSONObject jSONObject = new org.json.JSONObject(com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier.this.requireSeedId(context, configInfo));
                java.lang.String strOptString = jSONObject.optString("seedId");
                java.lang.String strOptString2 = jSONObject.optString("seedTime");
                com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier abstractDeviceUniqueIdentifier = com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier.this;
                java.lang.String deviceId = config.getDeviceId();
                java.lang.String sourceDeviceId = config.getSourceDeviceId();
                kotlin.jvm.internal.K.o(strOptString, "seedId");
                kotlin.jvm.internal.K.o(strOptString2, "seedTime");
                abstractDeviceUniqueIdentifier.fetchFingerprint(context, deviceId, sourceDeviceId, strOptString, strOptString2, config.getPlatform(), config.getAppName(), configInfo.getPropertiesList(), com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier.this.getUniqueIdentifierType());
            }
        });
    }

    @Override // com.mihoyo.platform.sdk.devicefp.IDeviceUniqueIdentifier
    public void generateWithConfig(@D60.l com.mihoyo.platform.sdk.devicefp.Config config) {
        kotlin.jvm.internal.K.p(config, "config");
        this.config = config;
        getHostProvider().setEnv(config.getEnv());
        com.mihoyo.platform.sdk.devicefp.NetEngine.INSTANCE.setEnv(config.getEnv());
        generateFingerprint(config);
    }

    @D60.m
    public final com.mihoyo.platform.sdk.devicefp.Config getConfig() {
        return this.config;
    }

    @D60.m
    public final android.content.Context getContext() {
        return this.context;
    }

    @D60.l
    public abstract com.mihoyo.platform.sdk.devicefp.IHostProvider getHostProvider();

    @D60.l
    public abstract com.mihoyo.platform.sdk.devicefp.CommonRequiredParams getRequiredParams();

    @D60.l
    public abstract java.lang.String getUniqueIdentifierType();

    @Override // com.mihoyo.platform.sdk.devicefp.IDeviceUniqueIdentifier
    public void init(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        this.context = context;
    }

    @Override // com.mihoyo.platform.sdk.devicefp.IDeviceUniqueIdentifier
    @D60.l
    public java.lang.String obtain() {
        android.content.Context context = this.context;
        if (context == null) {
            return "";
        }
        if (!kotlin.jvm.internal.K.g(this.deviceFingerprint, "")) {
            return this.deviceFingerprint;
        }
        com.mihoyo.platform.sdk.devicefp.DeviceFingerprintSharedPreferences deviceFingerprintSharedPreferences = com.mihoyo.platform.sdk.devicefp.DeviceFingerprintSharedPreferences.INSTANCE;
        java.lang.String deviceFingerprint = deviceFingerprintSharedPreferences.getDeviceFingerprint(context);
        if (deviceFingerprint == null || kotlin.jvm.internal.K.g(deviceFingerprint, "")) {
            updateDeviceId(context, deviceFingerprintSharedPreferences.newDefaultDeviceId());
        } else {
            this.deviceFingerprint = deviceFingerprint;
        }
        return this.deviceFingerprint;
    }

    public final void onFingerprintChanged(@D60.l final java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "deviceFp");
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new java.lang.Runnable() { // from class: com.mihoyo.platform.sdk.devicefp.a
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier.onFingerprintChanged$lambda$1(this.a, str);
            }
        });
    }

    @Override // com.mihoyo.platform.sdk.devicefp.IDeviceUniqueIdentifier
    public void registerFingerprintChangeListener(@D60.l com.mihoyo.platform.sdk.devicefp.IFingerprintChangedListener iFingerprintChangedListener) {
        kotlin.jvm.internal.K.p(iFingerprintChangedListener, "listener");
        this.fingerprintChangedListeners.add(iFingerprintChangedListener);
    }

    public final void setConfig(@D60.m com.mihoyo.platform.sdk.devicefp.Config config) {
        this.config = config;
    }

    @Override // com.mihoyo.platform.sdk.devicefp.IDeviceUniqueIdentifier
    public void setLogger(@D60.m com.mihoyo.platform.sdk.devicefp.IDeviceFingerLogger iDeviceFingerLogger) {
        com.mihoyo.platform.sdk.devicefp.EventReport.INSTANCE.setLogger(iDeviceFingerLogger);
    }

    @Override // com.mihoyo.platform.sdk.devicefp.IDeviceUniqueIdentifier
    public void unregisterFingerprintChangeListener(@D60.m com.mihoyo.platform.sdk.devicefp.IFingerprintChangedListener iFingerprintChangedListener) {
        kotlin.jvm.internal.u0.a(this.fingerprintChangedListeners).remove(iFingerprintChangedListener);
    }
}
