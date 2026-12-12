package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum LoginType {
    UN_KNOWN(0),
    SMS_LOGIN(1),
    PWD_LOGIN(2),
    GUEST_LOGIN(3),
    TAP_LOGIN(4),
    MYS_AUTH(5),
    ONEKEY_LOGIN(6),
    QR_LOGIN(7),
    DOUYIN_LOGIN(8);

    private final int type;

    LoginType(int i) {
        this.type = i;
    }

    public final int getType() {
        return this.type;
    }
}
