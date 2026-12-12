package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum OneKeyLoginStage {
    OPEN_ONEKEY_LOGIN_VIEW(1),
    CLICK_LOGIN_BTN(2),
    CLICK_OTHER_TAB(3),
    OPEN_REACTIVATE_VIEW(4),
    CLICK_REACTIVATE_CANCEL(5),
    CLICK_REACTIVATE_CONFIRM(6),
    ONEKEY_LOGIN_SUCCEED(7),
    ONEKEY_LOGIN_FAILED(8),
    CLOSE_ONEKEY_LOGIN_VIEW(9),
    OPEN_RISK_VERIFY_DIALOG(10),
    CLICK_RISK_VERIFY_CANCEL(11),
    CLICK_RISK_VERIFY_CONFIRM(12),
    OPEN_RISK_VERIFY_VIEW(13),
    CLOSE_RISK_VERIFY_VIEW(14),
    RISK_VERIFY_FAILED(15),
    RISK_VERIFY_SUCCEED(16);

    private final int stage;

    OneKeyLoginStage(int i) {
        this.stage = i;
    }

    public final int getStage() {
        return this.stage;
    }
}
