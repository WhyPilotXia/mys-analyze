package com.mihoyo.platform.account.sdk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteInfo {

    @D60.m
    private static android.content.Context applicationContext;
    private static boolean debugEnable;

    @D60.m
    private static java.lang.Integer onekeyLoginType;
    private static int sciX;
    private static int sciY;

    @D60.l
    public static final com.mihoyo.platform.account.sdk.PorteInfo INSTANCE = new com.mihoyo.platform.account.sdk.PorteInfo();

    @D60.l
    private static java.lang.String appId = "";

    @D60.l
    private static com.mihoyo.platform.account.sdk.PorteEnv env = com.mihoyo.platform.account.sdk.PorteEnv.PRODUCT;

    @D60.l
    private static java.lang.String gameBiz = "";

    @D60.l
    private static java.lang.String appVersion = "";

    @D60.l
    private static java.lang.String shanyanId = "";

    @D60.l
    private static java.lang.String taptapId = "";

    @D60.l
    private static java.lang.String taptapToken = "";

    @D60.l
    private static java.lang.String clientType = "2";

    @D60.l
    private static java.lang.String sourceDeviceID = "";

    @D60.l
    private static java.lang.String lifecycleId = "";

    @D60.l
    private static java.lang.String deviceID = "";

    @D60.l
    private static java.lang.String deviceName = "";

    @D60.l
    private static java.lang.String deviceModel = "";

    @D60.l
    private static java.lang.String deviceOs = "";

    @D60.l
    private static java.lang.String packageName = "";
    private static int loginType = com.mihoyo.platform.account.sdk.constant.LoginType.UN_KNOWN.getType();

    @D60.l
    private static java.lang.String loginBaseUrl = "";

    @D60.l
    private static java.lang.String cdnBaseUrl = "";

    @D60.l
    private static java.lang.String dataUploadUrl = "";

    @D60.l
    private static java.lang.String webPlatBaseUrl = "";

    @D60.l
    private static java.lang.String forgetPwdHost = "";

    @D60.l
    private static java.lang.String accountAppealUrl = "";

    @D60.l
    private static java.lang.String commonProblemUrl = "";
    private static boolean mysAccountSwitchEnable = true;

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
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.UE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.PRE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.PRODUCT.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.PTS.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private PorteInfo() {
    }

    private final java.lang.String defaultAppVersion() {
        android.content.Context context = applicationContext;
        if (context == null) {
            return "";
        }
        try {
            java.lang.String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            return str == null ? "" : str;
        } catch (java.lang.Exception unused) {
            return "";
        }
    }

    private final void getDeviceInfo(android.content.Context context) throws java.io.UnsupportedEncodingException {
        if (kotlin.jvm.internal.K.g(gameBiz, "bbs_cn")) {
            deviceID = com.mihoyo.platform.account.sdk.utils.DeviceUtils.INSTANCE.getDeviceID(context);
        } else {
            java.lang.String deviceID2 = sourceDeviceID;
            if (deviceID2.length() == 0) {
                deviceID2 = com.mihoyo.platform.account.sdk.utils.DeviceUtils.INSTANCE.getDeviceID(context);
            }
            deviceID = deviceID2;
            sourceDeviceID = "";
        }
        com.mihoyo.platform.utilities.XDeviceUtils xDeviceUtils = com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE;
        deviceModel = xDeviceUtils.getDeviceModel();
        deviceName = xDeviceUtils.getDeviceName(context);
        deviceOs = xDeviceUtils.getDeviceVersion();
        sciX = xDeviceUtils.getScreenResolutionX(context);
        sciY = xDeviceUtils.getScreenResolutionY(context);
    }

    @Ky.l(message = "不用了")
    private static /* synthetic */ void getForgetPwdHost$annotations() {
    }

    @D60.l
    public final java.lang.String getAccountAppealUrl$passport_sdk_release() {
        return accountAppealUrl;
    }

    @D60.l
    public final java.lang.String getAppId() {
        return appId;
    }

    @D60.l
    public final java.lang.String getAppVersion() {
        return appVersion;
    }

    @D60.m
    public final android.content.Context getApplicationContext() {
        return applicationContext;
    }

    @D60.l
    public final java.lang.String getCdnBaseUrl$passport_sdk_release() {
        return cdnBaseUrl;
    }

    @D60.l
    public final java.lang.String getClientType() {
        return clientType;
    }

    @D60.l
    public final java.lang.String getCommonProblemUrl$passport_sdk_release() {
        return commonProblemUrl;
    }

    @D60.l
    public final java.lang.String getDataUploadUrl$passport_sdk_release() {
        return dataUploadUrl;
    }

    public final boolean getDebugEnable() {
        return debugEnable;
    }

    @D60.l
    public final java.lang.String getDeviceID() {
        return deviceID;
    }

    @D60.l
    public final java.lang.String getDeviceModel() {
        return deviceModel;
    }

    @D60.l
    public final java.lang.String getDeviceName() {
        return deviceName;
    }

    @D60.l
    public final java.lang.String getDeviceOs() {
        return deviceOs;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.PorteEnv getEnv() {
        return env;
    }

    @D60.l
    public final java.lang.String getGameBiz() {
        return gameBiz;
    }

    @D60.l
    public final java.lang.String getLifecycleId() {
        return lifecycleId;
    }

    @D60.l
    public final java.lang.String getLoginBaseUrl$passport_sdk_release() {
        return loginBaseUrl;
    }

    public final boolean getMysAccountSwitchEnable() {
        return mysAccountSwitchEnable;
    }

    @D60.m
    public final java.lang.Integer getOnekeyLoginType() {
        return onekeyLoginType;
    }

    @D60.l
    public final java.lang.String getPackageName() {
        return packageName;
    }

    public final int getSciX() {
        return sciX;
    }

    public final int getSciY() {
        return sciY;
    }

    @D60.l
    public final java.lang.String getShanyanId() {
        return shanyanId;
    }

    @D60.l
    public final java.lang.String getSourceDeviceID() {
        return sourceDeviceID;
    }

    @D60.l
    public final java.lang.String getTaptapId() {
        return taptapId;
    }

    @D60.l
    public final java.lang.String getTaptapToken() {
        return taptapToken;
    }

    @D60.l
    public final java.lang.String getWebPlatBaseUrl$passport_sdk_release() {
        return webPlatBaseUrl;
    }

    public final boolean isMYS() {
        return kotlin.jvm.internal.K.g(gameBiz, "bbs_cn");
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.SwitchConfig obtainLoginConfig() {
        return com.mihoyo.platform.account.sdk.config.LoginConfigUtils.INSTANCE.obtain();
    }

    public final int obtainLoginType() {
        return loginType;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo obtainOneKeyLoginInfo() {
        return com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.INSTANCE.getOneKeyLoginInfo();
    }

    public final void resetOneKeyLoginInfo() {
        com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.INSTANCE.setOneKeyLoginInfo(null);
    }

    public final void setDebugEnable(boolean z) {
        debugEnable = z;
    }

    public final void setLifecycleId(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        lifecycleId = str;
    }

    public final void setLoginType$passport_sdk_release(int i) {
        loginType = i;
    }

    public final void setMysAccountSwitchEnable(boolean z) {
        mysAccountSwitchEnable = z;
    }

    public final void setOnekeyLoginType(@D60.m java.lang.Integer num) {
        onekeyLoginType = num;
    }

    public final void setup(@D60.l android.content.Context context, @D60.l com.mihoyo.platform.account.sdk.PorteConfig porteConfig) throws java.io.UnsupportedEncodingException {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(porteConfig, "config");
        applicationContext = context.getApplicationContext();
        appId = porteConfig.getAppId();
        env = porteConfig.getEnv();
        gameBiz = porteConfig.getGameBiz();
        java.lang.String appVersion2 = porteConfig.getAppVersion();
        if (appVersion2.length() == 0) {
            appVersion2 = INSTANCE.defaultAppVersion();
        }
        appVersion = appVersion2;
        java.lang.String shanyanId2 = porteConfig.getShanyanId();
        if (shanyanId2 == null) {
            shanyanId2 = "";
        }
        shanyanId = shanyanId2;
        java.lang.String taptapId2 = porteConfig.getTaptapId();
        if (taptapId2 == null) {
            taptapId2 = "";
        }
        taptapId = taptapId2;
        java.lang.String taptapToken2 = porteConfig.getTaptapToken();
        if (taptapToken2 == null) {
            taptapToken2 = "";
        }
        taptapToken = taptapToken2;
        java.lang.String deviceId = porteConfig.getDeviceId();
        sourceDeviceID = deviceId != null ? deviceId : "";
        java.lang.String clientType2 = porteConfig.getClientType();
        clientType = (clientType2 == null || clientType2.length() == 0) ? "2" : porteConfig.getClientType();
        java.lang.String string = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.K.o(string, "randomUUID().toString()");
        lifecycleId = string;
        java.lang.String packageName2 = context.getApplicationContext().getPackageName();
        kotlin.jvm.internal.K.o(packageName2, "context.applicationContext.packageName");
        packageName = packageName2;
        com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.init("PorteSDK");
        switch (com.mihoyo.platform.account.sdk.PorteInfo.WhenMappings.$EnumSwitchMapping$0[env.ordinal()]) {
            case 1:
                loginBaseUrl = com.mihoyo.platform.account.sdk.constant.SDKHost.LOGIN_BASE_URL_DEV;
                cdnBaseUrl = com.mihoyo.platform.account.sdk.constant.SDKHost.CDN_BASE_URL_DEV;
                dataUploadUrl = com.mihoyo.platform.account.sdk.constant.SDKHost.REPORT_BASE_URL_DEV;
                webPlatBaseUrl = com.mihoyo.platform.account.sdk.webview.WebHost.WEB_PLAT_URL_DEV;
                forgetPwdHost = com.mihoyo.platform.account.sdk.webview.WebHost.FORGETPWD_URL_DEV;
                accountAppealUrl = com.mihoyo.platform.account.sdk.webview.WebHost.ACCOUNT_APPEAL_URL_DEV;
                commonProblemUrl = com.mihoyo.platform.account.sdk.webview.WebHost.COMMON_PROBLEM_URL_DEV;
                break;
            case 2:
                loginBaseUrl = com.mihoyo.platform.account.sdk.constant.SDKHost.LOGIN_BASE_URL_SANDBOX;
                cdnBaseUrl = com.mihoyo.platform.account.sdk.constant.SDKHost.CDN_BASE_URL_SANDBOX;
                dataUploadUrl = com.mihoyo.platform.account.sdk.constant.SDKHost.REPORT_BASE_URL_DEV;
                webPlatBaseUrl = com.mihoyo.platform.account.sdk.webview.WebHost.WEB_PLAT_URL_SANDBOX;
                forgetPwdHost = com.mihoyo.platform.account.sdk.webview.WebHost.FORGETPWD_URL_SANDBOX;
                accountAppealUrl = com.mihoyo.platform.account.sdk.webview.WebHost.ACCOUNT_APPEAL_URL_SANDBOX;
                commonProblemUrl = com.mihoyo.platform.account.sdk.webview.WebHost.COMMON_PROBLEM_URL_SANDBOX;
                break;
            case 3:
                loginBaseUrl = "https://ue-account.mihoyo.com";
                cdnBaseUrl = "https://ue-account.mihoyo.com";
                dataUploadUrl = com.mihoyo.platform.account.sdk.constant.SDKHost.REPORT_BASE_URL_DEV;
                webPlatBaseUrl = com.mihoyo.platform.account.sdk.webview.WebHost.WEB_PLAT_URL_UE;
                forgetPwdHost = com.mihoyo.platform.account.sdk.webview.WebHost.FORGETPWD_URL_UE;
                accountAppealUrl = com.mihoyo.platform.account.sdk.webview.WebHost.ACCOUNT_APPEAL_URL_UE;
                commonProblemUrl = com.mihoyo.platform.account.sdk.webview.WebHost.COMMON_PROBLEM_URL_UE;
                break;
            case 4:
                loginBaseUrl = "https://pre-passport-api.mihoyo.com";
                cdnBaseUrl = "https://pre-passport-api.mihoyo.com";
                dataUploadUrl = com.mihoyo.platform.account.sdk.constant.SDKHost.REPORT_BASE_URL_DEV;
                webPlatBaseUrl = com.mihoyo.platform.account.sdk.webview.WebHost.WEB_PLAT_URL_PRE;
                forgetPwdHost = com.mihoyo.platform.account.sdk.webview.WebHost.FORGETPWD_URL_PRE;
                accountAppealUrl = com.mihoyo.platform.account.sdk.webview.WebHost.ACCOUNT_APPEAL_URL_PRE;
                commonProblemUrl = com.mihoyo.platform.account.sdk.webview.WebHost.COMMON_PROBLEM_URL_PRE;
                break;
            case 5:
                loginBaseUrl = com.mihoyo.platform.account.sdk.constant.SDKHost.LOGIN_BASE_URL_PRODUCT;
                cdnBaseUrl = com.mihoyo.platform.account.sdk.constant.SDKHost.CDN_BASE_URL_PRODUCT;
                dataUploadUrl = com.mihoyo.platform.account.sdk.constant.SDKHost.REPORT_BASE_URL_PRODUCT;
                webPlatBaseUrl = com.mihoyo.platform.account.sdk.webview.WebHost.WEB_PLAT_URL_PRODUCT;
                forgetPwdHost = com.mihoyo.platform.account.sdk.webview.WebHost.FORGETPWD_URL_PRODUCT;
                accountAppealUrl = com.mihoyo.platform.account.sdk.webview.WebHost.ACCOUNT_APPEAL_URL_PRODUCT;
                commonProblemUrl = com.mihoyo.platform.account.sdk.webview.WebHost.COMMON_PROBLEM_URL_PRODUCT;
                break;
            case 6:
                loginBaseUrl = "https://ptsapi-takumi.mihoyo.com";
                cdnBaseUrl = "https://ptsapi-takumi.mihoyo.com";
                dataUploadUrl = com.mihoyo.platform.account.sdk.constant.SDKHost.REPORT_BASE_URL_DEV;
                webPlatBaseUrl = com.mihoyo.platform.account.sdk.webview.WebHost.WEB_PLAT_URL_PTS;
                forgetPwdHost = com.mihoyo.platform.account.sdk.webview.WebHost.FORGETPWD_URL_DEV;
                accountAppealUrl = com.mihoyo.platform.account.sdk.webview.WebHost.ACCOUNT_APPEAL_URL_PRODUCT;
                commonProblemUrl = com.mihoyo.platform.account.sdk.webview.WebHost.COMMON_PROBLEM_URL_PRODUCT;
                break;
        }
        android.content.Context applicationContext2 = context.getApplicationContext();
        kotlin.jvm.internal.K.o(applicationContext2, "context.applicationContext");
        getDeviceInfo(applicationContext2);
        com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.setEnv(env);
        com.mihoyo.platform.account.sdk.config.LoginConfigUtils.INSTANCE.setEnv(env);
        com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.setEnv$passport_sdk_release(env);
        com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE.setEnv$passport_sdk_release(env);
        com.mihoyo.platform.account.sdk.db.AccountDbHelper.setEnv(env);
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils porteH5logUtils = com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE;
        porteH5logUtils.init$passport_sdk_release(env);
        porteH5logUtils.report("porte", "setup", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, porteConfig.toString())}));
        com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager.INSTANCE.fetch$passport_sdk_release(env);
    }
}
