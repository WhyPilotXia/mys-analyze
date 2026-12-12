package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum LogoutStage {
    START(1),
    SUCCESS(2),
    FAILED(3);

    private final int stage;

    LogoutStage(int i) {
        this.stage = i;
    }

    public final int getStage() {
        return this.stage;
    }
}
