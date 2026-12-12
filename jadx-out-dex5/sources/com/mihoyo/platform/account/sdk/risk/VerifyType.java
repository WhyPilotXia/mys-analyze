package com.mihoyo.platform.account.sdk.risk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum VerifyType {
    UNKNOWN("0"),
    GEETEST("1"),
    AUTH_ENTICATION("2"),
    BIND_PHONE("3");


    @D60.l
    private final java.lang.String type;

    VerifyType(java.lang.String str) {
        this.type = str;
    }

    @D60.l
    public final java.lang.String getType() {
        return this.type;
    }
}
