package com.mihoyo.platform.account.sdk.network;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum NetworkErrCode {
    NO_ERROR("0"),
    UNKONOWN_EXCEPTION("-1"),
    ROUTE_EXCEPTION("-2"),
    HOST_EXCEPTION("-3"),
    TIMEOUT_EXCEPTION("-4"),
    IO_EXCEPTION("-5"),
    REQUEST_EXCEPTION("-6");


    @D60.l
    private final java.lang.String code;

    NetworkErrCode(java.lang.String str) {
        this.code = str;
    }

    @D60.l
    public final java.lang.String getCode() {
        return this.code;
    }
}
