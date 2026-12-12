package com.mihoyo.platform.account.sdk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum PorteEnv {
    PRODUCT(0),
    PRE(1),
    UE(2),
    DEV(3),
    SANDBOX(4),
    PTS(5);

    private final int type;

    PorteEnv(int i) {
        this.type = i;
    }

    public final int getType() {
        return this.type;
    }
}
