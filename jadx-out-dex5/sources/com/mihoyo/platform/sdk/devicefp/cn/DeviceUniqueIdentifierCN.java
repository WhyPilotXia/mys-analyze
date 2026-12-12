package com.mihoyo.platform.sdk.devicefp.cn;

@kotlin.jvm.internal.r0({"SMAP\nDeviceUniqueIdentifierCN.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceUniqueIdentifierCN.kt\ncom/mihoyo/platform/sdk/devicefp/cn/DeviceUniqueIdentifierCN\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,89:1\n1#2:90\n*E\n"})
@android.annotation.SuppressLint({"StaticFieldLeak"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class DeviceUniqueIdentifierCN extends com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier {

    @D60.m
    private static com.mihoyo.platform.oaidkit.interf.IOAIDInitListener oaidListener;

    @D60.l
    public static final com.mihoyo.platform.sdk.devicefp.cn.DeviceUniqueIdentifierCN INSTANCE = new com.mihoyo.platform.sdk.devicefp.cn.DeviceUniqueIdentifierCN();

    @D60.l
    private static final com.mihoyo.platform.sdk.devicefp.cn.CnRequiredParams requiredParams = com.mihoyo.platform.sdk.devicefp.cn.CnRequiredParams.INSTANCE;

    @D60.l
    private static final com.mihoyo.platform.sdk.devicefp.IHostProvider hostProvider = com.mihoyo.platform.sdk.devicefp.cn.CnNetHost.INSTANCE;

    @D60.l
    private static final java.lang.String uniqueIdentifierType = com.mihoyo.platform.sdk.devicefp.SDKConstant.CN;

    @D60.l
    private static java.util.concurrent.atomic.AtomicBoolean startFpTask = new java.util.concurrent.atomic.AtomicBoolean(false);

    private DeviceUniqueIdentifierCN() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void generateWithConfig$lambda$2(com.mihoyo.platform.sdk.devicefp.Config config) {
        kotlin.jvm.internal.K.p(config, "$config");
        if (startFpTask.compareAndSet(false, true)) {
            INSTANCE.generateFingerprint(config);
        }
    }

    private final boolean isCloudClient(java.lang.String str) {
        return kotlin.jvm.internal.K.g(str, "27") || kotlin.jvm.internal.K.g(str, "28");
    }

    public final void clearSharePreference(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        com.mihoyo.platform.oaidkit.OAIDInitializer.clear();
        com.mihoyo.platform.sdk.devicefp.DeviceFingerprintSharedPreferences.INSTANCE.clear(context);
    }

    @Override // com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier, com.mihoyo.platform.sdk.devicefp.IDeviceUniqueIdentifier
    public void generateWithConfig(@D60.l final com.mihoyo.platform.sdk.devicefp.Config config) {
        java.lang.String deviceId;
        kotlin.jvm.internal.K.p(config, "config");
        setConfig(config);
        if (isCloudClient(config.getPlatform())) {
            com.mihoyo.platform.sdk.devicefp.Config config2 = getConfig();
            if (config2 == null || (deviceId = config2.getDeviceId()) == null) {
                return;
            }
            INSTANCE.onFingerprintChanged(deviceId);
            return;
        }
        startFpTask = new java.util.concurrent.atomic.AtomicBoolean(false);
        getHostProvider().setEnv(config.getEnv());
        com.mihoyo.platform.sdk.devicefp.NetEngine.INSTANCE.setEnv(config.getEnv());
        oaidListener = new com.mihoyo.platform.oaidkit.interf.IOAIDInitListener() { // from class: com.mihoyo.platform.sdk.devicefp.cn.DeviceUniqueIdentifierCN.generateWithConfig.2
            @Override // com.mihoyo.platform.oaidkit.interf.IOAIDInitListener
            public void onEvent(@D60.l com.mihoyo.platform.oaidkit.OAIDInitEvent oAIDInitEvent, @D60.l java.lang.String str, @D60.l java.lang.String str2) {
                kotlin.jvm.internal.K.p(oAIDInitEvent, "event");
                kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT);
                kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                com.mihoyo.platform.sdk.devicefp.IDeviceFingerLogger logger = com.mihoyo.platform.sdk.devicefp.EventReport.INSTANCE.getLogger();
                if (logger != null) {
                    logger.log("OAIDKIT_" + oAIDInitEvent, str, str2);
                }
                if (oAIDInitEvent == com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_INIT_FINISH && com.mihoyo.platform.sdk.devicefp.cn.DeviceUniqueIdentifierCN.startFpTask.compareAndSet(false, true)) {
                    com.mihoyo.platform.sdk.devicefp.cn.DeviceUniqueIdentifierCN.INSTANCE.generateFingerprint(config);
                }
            }
        };
        if (!config.getInitOAID()) {
            generateFingerprint(config);
            return;
        }
        android.content.Context context = getContext();
        if (context != null) {
            com.mihoyo.platform.oaidkit.OAIDInitializer.initOAID$default(context, oaidListener, null, null, null, com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.SpeedWidget.i, 28, null);
        }
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new java.lang.Runnable() { // from class: com.mihoyo.platform.sdk.devicefp.cn.a
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.sdk.devicefp.cn.DeviceUniqueIdentifierCN.generateWithConfig$lambda$2(config);
            }
        }, 200L);
    }

    @Override // com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier
    @D60.l
    public com.mihoyo.platform.sdk.devicefp.IHostProvider getHostProvider() {
        return hostProvider;
    }

    @Override // com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier
    @D60.l
    public java.lang.String getUniqueIdentifierType() {
        return uniqueIdentifierType;
    }

    @Override // com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier, com.mihoyo.platform.sdk.devicefp.IDeviceUniqueIdentifier
    @D60.l
    public java.lang.String obtain() {
        java.lang.String deviceId;
        com.mihoyo.platform.sdk.devicefp.Config config = getConfig();
        if (isCloudClient(config != null ? config.getPlatform() : null)) {
            if (getContext() == null) {
                return "";
            }
            com.mihoyo.platform.sdk.devicefp.Config config2 = getConfig();
            if (config2 != null && (deviceId = config2.getDeviceId()) != null) {
                return deviceId;
            }
        }
        return super.obtain();
    }

    @Override // com.mihoyo.platform.sdk.devicefp.AbstractDeviceUniqueIdentifier
    @D60.l
    public com.mihoyo.platform.sdk.devicefp.cn.CnRequiredParams getRequiredParams() {
        return requiredParams;
    }
}
