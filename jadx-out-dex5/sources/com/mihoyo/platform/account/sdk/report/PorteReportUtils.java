package com.mihoyo.platform.account.sdk.report;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteReportUtils {
    public static final int RESULT_FAILED = 2;
    public static final int RESULT_SUCCEED = 1;
    private static final int STAGE_FINISH = 2;
    private static final int STAGE_START = 1;

    @D60.m
    private static lz.r<? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.String, ? super java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> mysTrackInvoke;

    @D60.m
    private static kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, Ky.N0> oneKeyLoginErrorReportInvoke;

    @D60.l
    public static final com.mihoyo.platform.account.sdk.report.PorteReportUtils INSTANCE = new com.mihoyo.platform.account.sdk.report.PorteReportUtils();

    @D60.m
    private static lz.n<? super java.lang.Integer, ? super java.lang.Integer, ? super java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> trackInvoke = com.mihoyo.platform.account.sdk.report.PorteReportUtils$trackInvoke$1.INSTANCE;

    private PorteReportUtils() {
    }

    private final void reportFindPassword(int i, java.lang.Integer num) {
        reportMessage$default(this, com.mihoyo.platform.account.sdk.constant.PorteActionType.FIND_PWD.getActionId(), "appFindpwd", null, i, num, null, null, null, 224, null);
    }

    public static /* synthetic */ void reportFindPassword$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils, int i, java.lang.Integer num, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        porteReportUtils.reportFindPassword(i, num);
    }

    private final void reportLogin(int i, int i2, java.lang.Integer num) {
        reportMessage$default(this, com.mihoyo.platform.account.sdk.constant.PorteActionType.LOGIN.getActionId(), rs.C1539a.h, java.lang.Integer.valueOf(i), i2, num, null, null, null, 224, null);
    }

    public static /* synthetic */ void reportLoginFinish$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils, boolean z, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        porteReportUtils.reportLoginFinish(z, str);
    }

    private final void reportLogout(int i, java.lang.Integer num) {
        reportMessage$default(this, com.mihoyo.platform.account.sdk.constant.PorteActionType.LOGOUT.getActionId(), "appLogout", null, i, num, null, null, null, 224, null);
        lz.n<? super java.lang.Integer, ? super java.lang.Integer, ? super java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> nVar = trackInvoke;
        if (nVar != null) {
            if (i == 1) {
                nVar.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ActionType.LOGOUT.getActionId()), java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.LogoutStage.START.getStage()), (java.lang.Object) null);
                return;
            }
            if (i != 2) {
                return;
            }
            if (num != null && num.intValue() == 1) {
                nVar.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ActionType.LOGOUT.getActionId()), java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.LogoutStage.SUCCESS.getStage()), (java.lang.Object) null);
            } else if (num != null && num.intValue() == 2) {
                nVar.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ActionType.LOGOUT.getActionId()), java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.LogoutStage.FAILED.getStage()), (java.lang.Object) null);
            }
        }
    }

    public static /* synthetic */ void reportMessage$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils, int i, java.lang.String str, java.lang.Integer num, int i2, java.lang.Integer num2, java.lang.Integer num3, java.lang.String str2, java.util.HashMap map, int i3, java.lang.Object obj) {
        porteReportUtils.reportMessage(i, str, (i3 & 4) != 0 ? null : num, i2, (i3 & 16) != 0 ? null : num2, (i3 & 32) != 0 ? null : num3, (i3 & 64) != 0 ? null : str2, (i3 & 128) != 0 ? new java.util.HashMap() : map);
    }

    private final void reportOnekeyLogin(int i, java.lang.Integer num) {
        reportMessage$default(this, com.mihoyo.platform.account.sdk.constant.PorteActionType.ONEKEY_LOGIN.getActionId(), "appOnekeyLogin", null, i, num, null, null, null, 224, null);
    }

    private final void reportPorteAuthLogin(int i, java.lang.Integer num) {
        reportMessage$default(this, com.mihoyo.platform.account.sdk.constant.PorteActionType.PORTE_AUTH_LOGIN.getActionId(), "AuthorizeLogin", null, i, num, null, null, null, 224, null);
    }

    private final void reportQRLogin(int i, java.lang.Integer num, java.lang.Integer num2) {
        java.util.HashMap map = new java.util.HashMap();
        if (num2 != null) {
            map.put("client_type", num2);
        }
        reportMessage$default(this, com.mihoyo.platform.account.sdk.constant.PorteActionType.PORTE_QR_LOGIN.getActionId(), "QRCodeLogin", null, i, num, null, null, map, 96, null);
    }

    private final void reportReactivate(int i, java.lang.Integer num) {
        reportMessage$default(this, com.mihoyo.platform.account.sdk.constant.PorteActionType.REACTIVATE.getActionId(), "appLogoff", null, i, num, null, null, null, 224, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void reportRealPerson$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils, int i, java.lang.Integer num, java.util.HashMap map, int i2, java.lang.Object obj) {
        if ((i2 & 4) != 0) {
            map = new java.util.HashMap();
        }
        porteReportUtils.reportRealPerson(i, num, map);
    }

    private final void setBaseInfo() {
        com.mihoyo.platform.account.sdk.report.ReportHandler.InfoEntity infoEntity = new com.mihoyo.platform.account.sdk.report.ReportHandler.InfoEntity();
        infoEntity.setApplicationId(900006L);
        infoEntity.setApplicationName("loginsdk");
        infoEntity.setClientVersion("2.44.0");
        com.mihoyo.platform.account.sdk.report.ReportHandler.INSTANCE.setInfo(com.mihoyo.platform.utilities.JsonHelper.INSTANCE.toJSONString(infoEntity));
    }

    @D60.m
    public final lz.r<java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String, java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> getMysTrackInvoke() {
        return mysTrackInvoke;
    }

    @D60.m
    public final kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> getOneKeyLoginErrorReportInvoke$passport_sdk_release() {
        return oneKeyLoginErrorReportInvoke;
    }

    @D60.m
    public final lz.n<java.lang.Integer, java.lang.Integer, java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> getTrackInvoke() {
        return trackInvoke;
    }

    public final void init() {
        com.mihoyo.platform.account.sdk.report.PersistenceWorker.INSTANCE.init();
        com.mihoyo.platform.account.sdk.report.ReportWorker.INSTANCE.init();
        setBaseInfo();
    }

    public final void registTracking(@D60.l lz.n<? super java.lang.Integer, ? super java.lang.Integer, ? super java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> nVar) {
        kotlin.jvm.internal.K.p(nVar, "trackInvoke");
        trackInvoke = nVar;
    }

    public final void registerMysTracing(@D60.l lz.r<? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.String, ? super java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> rVar) {
        kotlin.jvm.internal.K.p(rVar, "mysTrackInvoke");
        mysTrackInvoke = rVar;
    }

    public final void reportAccountCenter(int i, @D60.m java.lang.Integer num) {
        reportMessage$default(this, com.mihoyo.platform.account.sdk.constant.PorteActionType.ACCOUNT_CENTER.getActionId(), "accountCenter", null, i, num, null, null, null, 224, null);
    }

    public final void reportAuthLoginResult(int i) {
        reportPorteAuthLogin(2, java.lang.Integer.valueOf(i));
    }

    public final void reportCallAuth(int i) {
        reportPorteAuthLogin(1, java.lang.Integer.valueOf(i));
    }

    public final void reportConfirmQRLoginFinish(int i, @D60.m java.lang.Integer num) {
        reportQRLogin(4, java.lang.Integer.valueOf(i), num);
    }

    public final void reportConfirmQRLoginStart(@D60.m java.lang.Integer num) {
        reportQRLogin(3, null, num);
    }

    public final void reportFetchQRStatusFinish(int i, @D60.m java.lang.Integer num) {
        reportQRLogin(2, java.lang.Integer.valueOf(i), num);
    }

    public final void reportFetchQRStatusStart() {
        reportQRLogin(1, null, null);
    }

    public final void reportFindPasswordFailed() {
        reportFindPassword(com.mihoyo.platform.account.sdk.constant.FindPwdStage.FINISH.getStage(), 2);
    }

    public final void reportFindPasswordStart() {
        reportFindPassword$default(this, com.mihoyo.platform.account.sdk.constant.FindPwdStage.OPEN_VIEW.getStage(), null, 2, null);
    }

    public final void reportFindPasswordSucceed() {
        reportFindPassword(com.mihoyo.platform.account.sdk.constant.FindPwdStage.FINISH.getStage(), 1);
    }

    public final void reportLoginFinish(boolean z, @D60.m java.lang.String str) {
        int iObtainLoginType = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.obtainLoginType();
        if (z) {
            if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.SMS_LOGIN.getType() || iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.PWD_LOGIN.getType()) {
                reportLoginFinishSucceed(iObtainLoginType);
                return;
            }
            if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.ONEKEY_LOGIN.getType()) {
                reportOnekeyLoginFinishSucceed();
                return;
            }
            if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.TAP_LOGIN.getType()) {
                com.mihoyo.platform.account.sdk.login.tap.web.TapLoginReport.INSTANCE.reportTapLoginSucceed();
                return;
            } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.MYS_AUTH.getType()) {
                reportAuthLoginResult(1);
                return;
            } else {
                if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.DOUYIN_LOGIN.getType()) {
                    com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginReport.INSTANCE.reportPhoneLoginSuccess();
                    return;
                }
                return;
            }
        }
        if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.SMS_LOGIN.getType() || iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.PWD_LOGIN.getType()) {
            reportLoginFinishFailed(iObtainLoginType);
            return;
        }
        if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.ONEKEY_LOGIN.getType()) {
            reportOneKeyLoginError(com.mihoyo.platform.account.sdk.constant.OneKeyLoginErrCode.PASSPORT.getCode(), str);
            return;
        }
        if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.TAP_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.login.tap.web.TapLoginReport.INSTANCE.reportTapLoginFailed();
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.MYS_AUTH.getType()) {
            reportAuthLoginResult(2);
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.DOUYIN_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginReport.INSTANCE.reportPhoneLoginFailed();
        }
    }

    public final void reportLoginFinishFailed(int i) {
        reportLogin(i, 2, 2);
    }

    public final void reportLoginFinishSucceed(int i) {
        reportLogin(i, 2, 1);
    }

    public final void reportLoginStart(int i) {
        reportLogin(i, 1, null);
    }

    public final void reportLogoutFinishFailed() {
        reportLogout(2, 2);
    }

    public final void reportLogoutFinishSucceed() {
        reportLogout(2, 1);
    }

    public final void reportLogoutStart() {
        reportLogout(1, null);
    }

    public final void reportMessage(int i, @D60.l java.lang.String str, @D60.m java.lang.Integer num, int i2, @D60.m java.lang.Integer num2, @D60.m java.lang.Integer num3, @D60.m java.lang.String str2, @D60.m java.util.HashMap<java.lang.String, java.lang.Object> map) {
        kotlin.jvm.internal.K.p(str, "eventName");
        com.mihoyo.platform.account.sdk.report.ReportHandler.PorteReportEntity porteReportEntity = new com.mihoyo.platform.account.sdk.report.ReportHandler.PorteReportEntity();
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        java.util.Map mapJ0 = Ny.o0.j0(new Ky.V[]{Ky.r0.a("APPID", porteInfo.getAppId()), Ky.r0.a("stage", java.lang.Integer.valueOf(i2)), Ky.r0.a("lifecycle_id", porteInfo.getLifecycleId())});
        if (num != null) {
            mapJ0.put("type", num);
        }
        if (num2 != null) {
            mapJ0.put(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, num2);
        }
        if (num3 != null) {
            mapJ0.put(Mt.a.e, num3);
        }
        if (str2 != null && str2.length() != 0) {
            mapJ0.put("message", str2);
        }
        if (map != null && !map.isEmpty()) {
            mapJ0.putAll(map);
        }
        porteReportEntity.setEventId(i);
        porteReportEntity.setEventName(str);
        com.mihoyo.platform.utilities.JsonHelper jsonHelper = com.mihoyo.platform.utilities.JsonHelper.INSTANCE;
        porteReportEntity.setCBody(jsonHelper.toJSONString(mapJ0));
        com.mihoyo.platform.account.sdk.report.ReportHandler.INSTANCE.reportEvent(jsonHelper.toJSONString(porteReportEntity));
        com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.d("trace report action " + i + " stage " + i2 + " result " + num2);
    }

    public final void reportOneKeyLoginError(int i, @D60.m java.lang.String str) {
        kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, Ky.N0> function2 = oneKeyLoginErrorReportInvoke;
        if (function2 != null) {
            function2.invoke(java.lang.Integer.valueOf(i), str);
        }
        reportOnekeyLogin(2, 2);
    }

    public final void reportOnekeyLoginFinishSucceed() {
        reportOnekeyLogin(2, 1);
    }

    public final void reportOnekeyLoginStart() {
        reportOnekeyLogin(1, null);
    }

    public final void reportPreGetPhoneFailed(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        reportMessage$default(this, com.mihoyo.platform.account.sdk.constant.PorteActionType.MYS_ONEKEY_LOGIN_GET_PHONE.getActionId(), "preGetnumber", null, com.mihoyo.platform.account.sdk.constant.PreGetPhoneStage.FAILED.getStage(), null, null, str, null, 128, null);
    }

    public final void reportReactivateFinishFailed() {
        reportReactivate(2, 2);
        reportLoginFinish$default(this, false, null, 2, null);
    }

    public final void reportReactivateFinishSucceed() {
        reportReactivate(2, 1);
        reportLoginFinish$default(this, true, null, 2, null);
    }

    public final void reportReactivateStart() {
        reportReactivate(1, null);
    }

    public final void reportRealName(int i, int i2, @D60.m java.lang.Integer num) {
        reportMessage$default(this, com.mihoyo.platform.account.sdk.constant.PorteActionType.PORTE_REALNAME.getActionId(), "realName", java.lang.Integer.valueOf(i), i2, num, null, null, null, 224, null);
    }

    public final void reportRealPerson(int i, @D60.m java.lang.Integer num, @D60.m java.util.HashMap<java.lang.String, java.lang.Object> map) {
        reportMessage$default(this, com.mihoyo.platform.account.sdk.constant.PorteActionType.PORTE_REAL_PERSON.getActionId(), "RealFace", null, i, num, null, null, map, 96, null);
    }

    public final void reportRiskVerify(int i) {
        reportMessage$default(this, com.mihoyo.platform.account.sdk.constant.PorteActionType.RISK_VERIFY.getActionId(), "verify", null, i, null, null, null, null, 224, null);
    }

    public final void setOneKeyLoginErrorReportInvoke$passport_sdk_release(@D60.m kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, Ky.N0> function2) {
        oneKeyLoginErrorReportInvoke = function2;
    }
}
