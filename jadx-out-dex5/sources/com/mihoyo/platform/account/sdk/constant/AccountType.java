package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum AccountType {
    UN_KNOWN(0),
    PHONE_ACCOUNT(1),
    EMAIL_ACCOUNT(2),
    GUEST_ACCOUNT(3),
    TAP_ACCOUNT(4),
    MYS_ACCOUNT(5),
    USERNAME_ACCOUNT(6);

    private final int type;

    AccountType(int i) {
        this.type = i;
    }

    public final int getType() {
        return this.type;
    }
}
