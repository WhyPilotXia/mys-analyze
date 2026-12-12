package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum OneKeyLoginErrCode {
    SHANYAN(1),
    PASSPORT(2),
    NETWORK(3),
    OTHER(4);

    private final int code;

    OneKeyLoginErrCode(int i) {
        this.code = i;
    }

    public final int getCode() {
        return this.code;
    }
}
