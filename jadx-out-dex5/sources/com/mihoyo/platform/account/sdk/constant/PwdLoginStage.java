package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum PwdLoginStage {
    OPEN_PWD_LOGIN_VIEW(1),
    CLICK_ACCOUNT_EDIT(2),
    CLICK_PWD_EDIT(3),
    CLICK_LOGIN_BTN(4),
    CLICK_PHONE_LOGIN_TAB(5),
    CLICK_QUESTION_TAB(6),
    CLICK_FIND_PWD_TAB(7),
    CLICK_APPEAL_TAB(8),
    OPEN_REACTIVATE_VIEW(9),
    CLICK_REACTIVATE_CANCEL(10),
    CLICK_REACTIVATE_CONFIRM(11),
    PWD_LOGIN_SUCCEED(12),
    PWD_LOGIN_FAILED(13),
    CLICK_COMMON_PROBLEM_TAB(14),
    CLOSE_PWD_LOGIN_VIEW(15),
    OPEN_RISK_VERIFY_DIALOG(16),
    CLICK_RISK_VERIFY_CANCEL(17),
    CLICK_RISK_VERIFY_CONFIRM(18),
    OPEN_RISK_VERIFY_VIEW(19),
    CLOSE_RISK_VERIFY_VIEW(20),
    RISK_VERIFY_FAILED(21),
    RISK_VERIFY_SUCCEED(22);

    private final int stage;

    PwdLoginStage(int i) {
        this.stage = i;
    }

    public final int getStage() {
        return this.stage;
    }
}
