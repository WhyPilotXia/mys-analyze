package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum OneKeyLoginType {
    CMCC(1),
    CTCC(2),
    CUCC(3);

    private final int type;

    OneKeyLoginType(int i) {
        this.type = i;
    }

    public final int getType() {
        return this.type;
    }
}
