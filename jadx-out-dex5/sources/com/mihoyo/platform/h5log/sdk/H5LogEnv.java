package com.mihoyo.platform.h5log.sdk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum H5LogEnv {
    PRODUCT_CN(0),
    DEV_CN(1),
    PRODUCT_OS(2),
    DEV_OS(3);

    private final int value;

    H5LogEnv(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
