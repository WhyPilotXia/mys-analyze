package com.mihoyo.platform.account.sdk.login.tap.web;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class TapLoginReport {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.tap.web.TapLoginReport INSTANCE = new com.mihoyo.platform.account.sdk.login.tap.web.TapLoginReport();
    private static final int TAP_LOGIN_EVENT_ID = 1107;
    private static final int STAGE_INVOKE = 1;
    private static final int STAGE_OPEN_BIND_WEB = 2;
    private static final int STAGE_CLOSE_BIND_WEB = 3;
    private static final int STAGE_BIND_FINISH = 4;
    private static final int STAGE_LOGIN_FINISH = 5;
    private static final int STAGE_TAPTAP_FAILED = 6;
    private static final int RESULT_SUCCEED = 1;
    private static final int RESULT_FAILED = 2;

    private TapLoginReport() {
    }

    private final void reportTapLogin(int i, java.lang.Integer num) {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportMessage$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, TAP_LOGIN_EVENT_ID, "otherLogin", 1, i, num, null, null, null, 224, null);
    }

    public static /* synthetic */ void reportTapLogin$default(com.mihoyo.platform.account.sdk.login.tap.web.TapLoginReport tapLoginReport, int i, java.lang.Integer num, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        tapLoginReport.reportTapLogin(i, num);
    }

    public final void reportTapLoginBindFailed() {
        reportTapLogin(STAGE_BIND_FINISH, java.lang.Integer.valueOf(RESULT_FAILED));
    }

    public final void reportTapLoginBindSucceed() {
        reportTapLogin(STAGE_BIND_FINISH, java.lang.Integer.valueOf(RESULT_SUCCEED));
    }

    public final void reportTapLoginCloseBindWeb() {
        reportTapLogin$default(this, STAGE_CLOSE_BIND_WEB, null, 2, null);
    }

    public final void reportTapLoginFailed() {
        reportTapLogin(STAGE_LOGIN_FINISH, java.lang.Integer.valueOf(RESULT_FAILED));
    }

    public final void reportTapLoginInvoke() {
        reportTapLogin$default(this, STAGE_INVOKE, null, 2, null);
    }

    public final void reportTapLoginOpenBindWeb() {
        reportTapLogin$default(this, STAGE_OPEN_BIND_WEB, null, 2, null);
    }

    public final void reportTapLoginSucceed() {
        reportTapLogin(STAGE_LOGIN_FINISH, java.lang.Integer.valueOf(RESULT_SUCCEED));
    }

    public final void reportTapTapFailed() {
        reportTapLogin$default(this, STAGE_TAPTAP_FAILED, null, 2, null);
    }
}
