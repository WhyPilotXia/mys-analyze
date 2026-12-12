package com.mihoyo.platform.account.sdk.login.douyin;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class DouYinLoginReport {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginReport INSTANCE = new com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginReport();
    private static final int STAGE_GET_PHONE_START = 1;
    private static final int STAGE_GET_PHONE_SUCCESS = 2;
    private static final int STAGE_GET_PHONE_FAILED = 3;
    private static final int STAGE_PHONE_LOGIN_START = 4;
    private static final int STAGE_PHONE_LOGIN_SUCCESS = 5;
    private static final int STAGE_PHONE_LOGIN_FAILED = 6;

    private DouYinLoginReport() {
    }

    private final void reportDouYinLogin(int i, java.lang.Integer num) {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportMessage$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, com.mihoyo.platform.account.sdk.constant.PorteActionType.DOUYIN_PHONE_LOGIN.getActionId(), "douyinMobileLogin", null, i, num, null, null, null, 224, null);
    }

    public static /* synthetic */ void reportDouYinLogin$default(com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginReport douYinLoginReport, int i, java.lang.Integer num, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        douYinLoginReport.reportDouYinLogin(i, num);
    }

    public final void reportGetPhoneFailed() {
        reportDouYinLogin$default(this, STAGE_GET_PHONE_FAILED, null, 2, null);
    }

    public final void reportGetPhoneStart() {
        reportDouYinLogin$default(this, STAGE_GET_PHONE_START, null, 2, null);
    }

    public final void reportGetPhoneSuccess() {
        reportDouYinLogin$default(this, STAGE_GET_PHONE_SUCCESS, null, 2, null);
    }

    public final void reportPhoneLoginFailed() {
        reportDouYinLogin$default(this, STAGE_PHONE_LOGIN_FAILED, null, 2, null);
    }

    public final void reportPhoneLoginStart() {
        reportDouYinLogin$default(this, STAGE_PHONE_LOGIN_START, null, 2, null);
    }

    public final void reportPhoneLoginSuccess() {
        reportDouYinLogin$default(this, STAGE_PHONE_LOGIN_SUCCESS, null, 2, null);
    }
}
