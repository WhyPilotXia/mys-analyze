package com.mihoyo.platform.account.sdk.network;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum RequestStage {
    LOGIN(0),
    VERIFY(1);

    private final int value;

    RequestStage(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
