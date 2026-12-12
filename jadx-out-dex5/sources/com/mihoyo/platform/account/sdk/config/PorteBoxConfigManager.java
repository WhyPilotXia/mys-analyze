package com.mihoyo.platform.account.sdk.config;

@kotlin.jvm.internal.r0({"SMAP\nPorteBoxConfigManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PorteBoxConfigManager.kt\ncom/mihoyo/platform/account/sdk/config/PorteBoxConfigManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,211:1\n766#2:212\n857#2,2:213\n1#3:215\n*S KotlinDebug\n*F\n+ 1 PorteBoxConfigManager.kt\ncom/mihoyo/platform/account/sdk/config/PorteBoxConfigManager\n*L\n126#1:212\n126#1:213,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteBoxConfigManager {

    @D60.l
    private static final java.lang.String BOX_KEY = "configs";

    @D60.l
    private static final java.lang.String HOST_DEV = "https://devapi-static.mihoyo.com/takumi/";

    @D60.l
    private static final java.lang.String HOST_PRODUCT = "https://sdk-static.mihoyo.com/";

    @D60.l
    private static final java.lang.String HOST_SANDBOX = "https://sandbox-sdk-static.mihoyo.com/";

    @D60.l
    public static final com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager INSTANCE = new com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager();

    @D60.l
    private static final java.util.Set<java.lang.String> SPECIAL_MANUFACTURER = Ny.z0.u(new java.lang.String[]{"xiaomi", "blackshark"});

    @D60.l
    private static final java.lang.String SP_NAME = "porte_box_config";
    private static boolean configReady;

    @D60.m
    private static com.mihoyo.platform.account.sdk.config.PorteBoxConfig porteBoxConfig;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.mihoyo.platform.account.sdk.PorteEnv.values().length];
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.DEV.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.SANDBOX.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.PTS.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        java.lang.String string = applicationContext != null ? com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.getString(applicationContext, SP_NAME, BOX_KEY) : null;
        if (string == null || string.length() == 0) {
            return;
        }
        porteBoxConfig = (com.mihoyo.platform.account.sdk.config.PorteBoxConfig) com.mihoyo.platform.utilities.JsonHelper.INSTANCE.fromJSON(string, com.mihoyo.platform.account.sdk.config.PorteBoxConfig.class);
    }

    private PorteBoxConfigManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void whenBoxReady$lambda$2(kotlin.jvm.internal.k0.g gVar, long j, long j2, final kotlin.jvm.functions.Function0 function0) throws java.lang.InterruptedException {
        kotlin.jvm.internal.K.p(gVar, "$costTime");
        kotlin.jvm.internal.K.p(function0, "$block");
        while (gVar.a < j && !configReady) {
            java.lang.Thread.sleep(j2);
            gVar.a += j2;
        }
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.sdk.config.b
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager.whenBoxReady$lambda$2$lambda$1(function0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void whenBoxReady$lambda$2$lambda$1(kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.internal.K.p(function0, "$block");
        function0.invoke();
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.config.ManufacturerCheckResult checkManufacturer() {
        java.util.List<com.mihoyo.platform.account.sdk.config.ManufacturerConfig> disabledManufacturer;
        com.mihoyo.platform.account.sdk.config.ManufacturerCheckResult manufacturerCheckResult;
        try {
            com.mihoyo.platform.account.sdk.config.PorteBoxConfig porteBoxConfigObtain = obtain();
            com.mihoyo.platform.account.sdk.config.BlackListConfig getPhoneBlackList = porteBoxConfigObtain != null ? porteBoxConfigObtain.getGetPhoneBlackList() : null;
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("box", "check_manufacturer", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", "call"), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, getPhoneBlackList != null ? getPhoneBlackList.toString() : null)}));
            if (getPhoneBlackList == null || (disabledManufacturer = getPhoneBlackList.getDisabledManufacturer()) == null) {
                return null;
            }
            java.lang.String str = android.os.Build.MANUFACTURER;
            kotlin.jvm.internal.K.o(str, "MANUFACTURER");
            java.util.Locale locale = java.util.Locale.ROOT;
            kotlin.jvm.internal.K.o(locale, R60.c.W1);
            java.lang.String lowerCase = str.toLowerCase(locale);
            kotlin.jvm.internal.K.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.i("manufacturer: " + lowerCase);
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.lang.Object obj : disabledManufacturer) {
                if (JA.K.J1(lowerCase, ((com.mihoyo.platform.account.sdk.config.ManufacturerConfig) obj).getManufacturer(), true) == 0) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            com.mihoyo.platform.account.sdk.config.ManufacturerConfig manufacturerConfig = (com.mihoyo.platform.account.sdk.config.ManufacturerConfig) Ny.S.E2(arrayList);
            if (SPECIAL_MANUFACTURER.contains(lowerCase)) {
                java.lang.String systemProperty = com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getSystemProperty("ro.miui.ui.version.name");
                com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.i("miui version: " + systemProperty);
                com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("box", "check_manufacturer", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", "check_miui"), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, systemProperty)}));
                java.util.List<java.lang.String> disabledVersions = manufacturerConfig.getDisabledVersions();
                if (disabledVersions == null || !Ny.S.Y1(disabledVersions, systemProperty)) {
                    return null;
                }
                manufacturerCheckResult = new com.mihoyo.platform.account.sdk.config.ManufacturerCheckResult(true, manufacturerConfig.getTimeout());
            } else {
                manufacturerCheckResult = new com.mihoyo.platform.account.sdk.config.ManufacturerCheckResult(true, manufacturerConfig.getTimeout());
            }
            return manufacturerCheckResult;
        } catch (java.lang.Throwable th) {
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("box", (16 & 2) != 0 ? null : "check_manufacturer", -1, java.lang.String.valueOf(th.getMessage()), (16 & 16) != 0 ? null : null);
            th.printStackTrace();
            return null;
        }
    }

    public final void fetch$passport_sdk_release(@D60.l com.mihoyo.platform.account.sdk.PorteEnv porteEnv) {
        kotlin.jvm.internal.K.p(porteEnv, "env");
        int i = com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager.WhenMappings.$EnumSwitchMapping$0[porteEnv.ordinal()];
        java.lang.String str = "https://devapi-static.mihoyo.com/takumi/";
        if (i != 1) {
            if (i == 2) {
                str = HOST_SANDBOX;
            } else if (i != 3) {
                str = HOST_PRODUCT;
            }
        }
        com.mihoyo.platform.account.sdk.config.ConfigApiService configApiService = (com.mihoyo.platform.account.sdk.config.ConfigApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.config.ConfigApiService.class, str, 0, 4, null);
        if (configApiService == null) {
            return;
        }
        configReady = false;
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        Wx.B bF6 = com.mihoyo.platform.account.sdk.config.ConfigApiService.DefaultImpls.getBoxConfig$default(configApiService, null, porteInfo.getAppId(), (kotlin.jvm.internal.K.g(porteInfo.getClientType(), "28") || kotlin.jvm.internal.K.g(porteInfo.getClientType(), "27")) ? "2" : porteInfo.getClientType(), 1, null).F6(3L, java.util.concurrent.TimeUnit.SECONDS);
        kotlin.jvm.internal.K.o(bF6, "service.getBoxConfig(\n  …eout(3, TimeUnit.SECONDS)");
        com.mihoyo.platform.account.sdk.network.RxExtendKt.simpleSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(bF6), com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager$fetch$1.INSTANCE, com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager$fetch$2.INSTANCE);
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.config.PorteBoxConfig obtain() {
        return porteBoxConfig;
    }

    public final void whenBoxReady(@D60.l final kotlin.jvm.functions.Function0<Ky.N0> function0, final long j) {
        kotlin.jvm.internal.K.p(function0, "block");
        final kotlin.jvm.internal.k0.g gVar = new kotlin.jvm.internal.k0.g();
        final long j2 = 200;
        new java.lang.Thread(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.sdk.config.a
            @Override // java.lang.Runnable
            public final void run() throws java.lang.InterruptedException {
                com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager.whenBoxReady$lambda$2(gVar, j, j2, function0);
            }
        }).start();
    }
}
