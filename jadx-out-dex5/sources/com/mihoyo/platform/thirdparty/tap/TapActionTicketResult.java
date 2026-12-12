package com.mihoyo.platform.thirdparty.tap;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum TapActionTicketResult {
    SUCCESS(0),
    FAILED(1);

    private final int code;

    TapActionTicketResult(int i) {
        this.code = i;
    }

    public final int getCode() {
        return this.code;
    }
}
