package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum PreGetPhoneStage {
    START(1),
    FAILED(2),
    SUCCESS(3);

    private final int stage;

    PreGetPhoneStage(int i) {
        this.stage = i;
    }

    public final int getStage() {
        return this.stage;
    }
}
