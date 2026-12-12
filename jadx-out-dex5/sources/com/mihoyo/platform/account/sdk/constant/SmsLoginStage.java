package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum SmsLoginStage {
    OPEN_PHONE_LOGIN_VIEW(1),
    CLICK_PHONE_EDIT(2),
    CLICK_CAPTCHA_BTN(3),
    CLICK_PWD_LOGIN_TAB(4),
    CLICK_QUESTION_TAB(5),
    CLICK_FIND_PWD_TAB(6),
    CLICK_APPEAL_TAB(7),
    OPEN_CAPTCHA_VIEW(8),
    CLICK_CAPTCHA_EDIT(9),
    CLICK_SEND_CAPTCHA(10),
    COMMIT_CAPTCHA(11),
    OPEN_REACTIVATE_VIEW(12),
    CLICK_REACTIVATE_CANCEL(13),
    CLICK_REACTIVATE_CONFIRM(14),
    OPEN_LOGIN_EXIT_VIEW(15),
    CLICK_LOGIN_EXIT_CANCEL(16),
    CLICK_LOGIN_EXIT_CONFIRM(17),
    PHONE_LOGIN_SUCCEED(18),
    PHONE_LOGIN_FAILED(19),
    CLICK_COMMON_PROBLEM_TAB(20),
    CLOSE_PHONE_LOGIN_VIEW(21),
    CLOSE_CAPTCHA_VIEW(22),
    OPEN_RISK_VERIFY_DIALOG(23),
    CLICK_RISK_VERIFY_CANCEL(24),
    CLICK_RISK_VERIFY_CONFIRM(25),
    OPEN_RISK_VERIFY_VIEW(26),
    CLOSE_RISK_VERIFY_VIEW(27),
    RISK_VERIFY_FAILED(28),
    RISK_VERIFY_SUCCEED(29);

    private final int stage;

    SmsLoginStage(int i) {
        this.stage = i;
    }

    public final int getStage() {
        return this.stage;
    }
}
