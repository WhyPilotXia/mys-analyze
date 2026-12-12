package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum CloseReason {
    LOGIN_SUCCESS(1),
    CLICK_CLOSE(2),
    CLICK_BACK(3);

    private final int reason;

    CloseReason(int i) {
        this.reason = i;
    }

    public final int getReason() {
        return this.reason;
    }
}
