package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum ActionType {
    SMS_LOGIN(1),
    PWD_LOGIN(2),
    ONEKEY_LOGIN_CMCC(3),
    ONEKEY_LOGIN_CTCC(4),
    ONEKEY_LOGIN_CUCC(5),
    LOGOUT(6),
    AUTH_LOGIN(7),
    QR_LOGIN(8);

    private final int actionId;

    ActionType(int i) {
        this.actionId = i;
    }

    public final int getActionId() {
        return this.actionId;
    }
}
