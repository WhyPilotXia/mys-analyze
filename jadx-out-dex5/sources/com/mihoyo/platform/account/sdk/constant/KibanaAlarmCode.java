package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum KibanaAlarmCode {
    CODE_SUCCESS(0),
    CODE_NET_4XX(-1),
    CODE_NET_5XX(-2),
    CODE_NET_OTHER(-3),
    CODE_NET_EXCEPTION(-4),
    CODE_RESPONSE_ERROR(-6);

    private final int code;

    KibanaAlarmCode(int i) {
        this.code = i;
    }

    public final int getCode() {
        return this.code;
    }
}
