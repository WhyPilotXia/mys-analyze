package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum PorteActionType {
    MYS_SMS_LOGIN(1001),
    MYS_PWD_LOGIN(1002),
    MYS_ONEKEY_LOGIN(1003),
    MYS_ONEKEY_LOGIN_GET_PHONE(n30.C1175b.f),
    RISK_VERIFY(1004),
    MYS_QR_LOGIN(n30.C1175b.g),
    AUTH_LOGIN(n30.C1175b.h),
    MYS_ACCOUNT_LIST(n30.C1175b.i),
    MYS_ACCOUNT_LOCK(n30.C1175b.l),
    LOGIN(102),
    LOGOUT(1103),
    REACTIVATE(1102),
    FIND_PWD(1101),
    ONEKEY_LOGIN(1104),
    TAP_LOGIN(1004),
    PORTE_QR_LOGIN(1106),
    PORTE_REALNAME(1110),
    PORTE_AUTH_LOGIN(1111),
    PORTE_REAL_PERSON(1112),
    ACCOUNT_CENTER(1113),
    DOUYIN_PHONE_LOGIN(1115);

    private final int actionId;

    PorteActionType(int i) {
        this.actionId = i;
    }

    public final int getActionId() {
        return this.actionId;
    }
}
