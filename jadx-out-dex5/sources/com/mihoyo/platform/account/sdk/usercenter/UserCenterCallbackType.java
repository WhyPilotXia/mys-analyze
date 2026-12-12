package com.mihoyo.platform.account.sdk.usercenter;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum UserCenterCallbackType {
    CHANGE_PWD(1),
    UNREGISTER(2),
    USER_CLOSE(3),
    ACCOUNT_INVALID(4),
    FAILED(5),
    SWITCH_ACCOUNT(6);

    private final int value;

    UserCenterCallbackType(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
