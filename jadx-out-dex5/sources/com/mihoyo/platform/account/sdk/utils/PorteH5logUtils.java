package com.mihoyo.platform.account.sdk.utils;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteH5logUtils {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.utils.PorteH5logUtils INSTANCE = new com.mihoyo.platform.account.sdk.utils.PorteH5logUtils();

    @D60.m
    private static kotlin.jvm.functions.Function1<? super java.lang.String, Ky.N0> reportInvoke;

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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private PorteH5logUtils() {
    }

    private final boolean needReport(java.lang.String str) {
        java.util.List<java.lang.String> disabledModules;
        com.mihoyo.platform.account.sdk.config.PorteBoxConfig porteBoxConfigObtain = com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager.INSTANCE.obtain();
        if (porteBoxConfigObtain == null) {
            return true;
        }
        com.mihoyo.platform.account.sdk.config.H5logConfig h5logConfig = porteBoxConfigObtain.getH5logConfig();
        if (h5logConfig != null && h5logConfig.getDisabled()) {
            return false;
        }
        com.mihoyo.platform.account.sdk.config.H5logConfig h5logConfig2 = porteBoxConfigObtain.getH5logConfig();
        return h5logConfig2 == null || (disabledModules = h5logConfig2.getDisabledModules()) == null || !Ny.S.Y1(disabledModules, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void report$default(com.mihoyo.platform.account.sdk.utils.PorteH5logUtils porteH5logUtils, java.lang.String str, java.lang.String str2, java.util.Map map, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        porteH5logUtils.report(str, str2, map);
    }

    public final void alarm(@D60.m java.lang.String str, @D60.m java.lang.String str2, int i, @D60.l java.lang.String str3, @D60.m java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
        kotlin.jvm.internal.K.p(str3, "tkMessage");
        if (needReport(str)) {
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
            com.mihoyo.platform.account.sdk.bean.Account currentAccount = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getCurrentAccount();
            linkedHashMap.put(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID, currentAccount != null ? currentAccount.getAid() : null);
            linkedHashMap.put(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID, currentAccount != null ? currentAccount.getMid() : null);
            com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
            if (porteInfo.getSourceDeviceID().length() > 0) {
                linkedHashMap.put("sourceDeviceId", porteInfo.getSourceDeviceID());
            }
            if (map != null && !map.isEmpty()) {
                linkedHashMap.putAll(map);
            }
            com.mihoyo.platform.h5log.sdk.H5LogFactory.getInstance(com.mihoyo.platform.account.sdk.constant.PorteConst.H5LOG_ALIAS).alarm(i, str3, str, str2, linkedHashMap);
        }
    }

    public final void alarmLocalNetworkError(@D60.l java.lang.String str, @D60.m java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "url");
        android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        if (str2 == null) {
            str2 = "";
        }
        java.lang.String str3 = str2;
        Ky.V vA = Ky.r0.a("url", str);
        com.mihoyo.platform.utilities.XDeviceUtils xDeviceUtils = com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE;
        alarm("porte", "local_network_error", -1, str3, Ny.o0.M(new Ky.V[]{vA, Ky.r0.a("network_type", xDeviceUtils.getNetworkType(applicationContext)), Ky.r0.a("operate_type", xDeviceUtils.getOperatorType(applicationContext))}));
    }

    public final void init$passport_sdk_release(@D60.l com.mihoyo.platform.account.sdk.PorteEnv porteEnv) {
        kotlin.jvm.internal.K.p(porteEnv, "env");
        int i = com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.WhenMappings.$EnumSwitchMapping$0[porteEnv.ordinal()];
        com.mihoyo.platform.h5log.sdk.H5LogEnv h5LogEnv = (i == 1 || i == 2) ? com.mihoyo.platform.h5log.sdk.H5LogEnv.DEV_CN : com.mihoyo.platform.h5log.sdk.H5LogEnv.PRODUCT_CN;
        com.mihoyo.platform.h5log.sdk.BaseParamsBuilder baseParamsBuilder = new com.mihoyo.platform.h5log.sdk.BaseParamsBuilder();
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        com.mihoyo.platform.h5log.sdk.BaseParams baseParamsBuild = baseParamsBuilder.clientType(porteInfo.getClientType()).sdkEnv(porteEnv.toString()).sdkVersion("2.44.0").appId(porteInfo.getAppId()).appVersion(porteInfo.getAppVersion()).gameBiz(porteInfo.getGameBiz()).packageName(porteInfo.getPackageName()).deviceFp(com.mihoyo.platform.sdk.devicefp.cn.DeviceUniqueIdentifierCN.INSTANCE.obtain()).deviceId(porteInfo.getDeviceID()).deviceName(porteInfo.getDeviceName()).deviceModel(porteInfo.getDeviceModel()).sysVersion(porteInfo.getDeviceOs()).build();
        android.content.Context applicationContext = porteInfo.getApplicationContext();
        if (applicationContext != null) {
            com.mihoyo.platform.h5log.sdk.H5LogFactory.getInstance(com.mihoyo.platform.account.sdk.constant.PorteConst.H5LOG_ALIAS).setUp(applicationContext, new com.mihoyo.platform.h5log.sdk.ReportConfig(h5LogEnv, com.mihoyo.platform.h5log.sdk.H5LogTopic.H5LOG_ACCOUNT_SDK), baseParamsBuild);
        }
    }

    public final void registKibanaReport$passport_sdk_release(@D60.l kotlin.jvm.functions.Function1<? super java.lang.String, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(function1, "reportInvoke");
        reportInvoke = function1;
    }

    public final void report(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
        if (needReport(str)) {
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
            com.mihoyo.platform.account.sdk.bean.Account currentAccount = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getCurrentAccount();
            linkedHashMap.put(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID, currentAccount != null ? currentAccount.getAid() : null);
            linkedHashMap.put(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID, currentAccount != null ? currentAccount.getMid() : null);
            com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
            if (porteInfo.getSourceDeviceID().length() > 0) {
                linkedHashMap.put("sourceDeviceId", porteInfo.getSourceDeviceID());
            }
            if (map != null && !map.isEmpty()) {
                linkedHashMap.putAll(map);
            }
            com.mihoyo.platform.h5log.sdk.H5LogFactory.getInstance(com.mihoyo.platform.account.sdk.constant.PorteConst.H5LOG_ALIAS).report(str, str2, linkedHashMap);
        }
    }
}
