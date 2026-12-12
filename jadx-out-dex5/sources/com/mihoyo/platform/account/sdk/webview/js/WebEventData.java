package com.mihoyo.platform.account.sdk.webview.js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class WebEventData {
    private final int code;

    @D60.m
    private final java.lang.String responseData;

    @D60.m
    private final java.lang.String type;

    public WebEventData(@D60.m java.lang.String str, int i, @D60.m java.lang.String str2) {
        this.type = str;
        this.code = i;
        this.responseData = str2;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.webview.js.WebEventData copy$default(com.mihoyo.platform.account.sdk.webview.js.WebEventData webEventData, java.lang.String str, int i, java.lang.String str2, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            str = webEventData.type;
        }
        if ((i2 & 2) != 0) {
            i = webEventData.code;
        }
        if ((i2 & 4) != 0) {
            str2 = webEventData.responseData;
        }
        return webEventData.copy(str, i, str2);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.type;
    }

    public final int component2() {
        return this.code;
    }

    @D60.m
    public final java.lang.String component3() {
        return this.responseData;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.webview.js.WebEventData copy(@D60.m java.lang.String str, int i, @D60.m java.lang.String str2) {
        return new com.mihoyo.platform.account.sdk.webview.js.WebEventData(str, i, str2);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.webview.js.WebEventData)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.webview.js.WebEventData webEventData = (com.mihoyo.platform.account.sdk.webview.js.WebEventData) obj;
        return kotlin.jvm.internal.K.g(this.type, webEventData.type) && this.code == webEventData.code && kotlin.jvm.internal.K.g(this.responseData, webEventData.responseData);
    }

    public final int getCode() {
        return this.code;
    }

    @D60.m
    public final java.lang.String getResponseData() {
        return this.responseData;
    }

    @D60.m
    public final java.lang.String getType() {
        return this.type;
    }

    public int hashCode() {
        java.lang.String str = this.type;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + java.lang.Integer.hashCode(this.code)) * 31;
        java.lang.String str2 = this.responseData;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "WebEventData(type=" + this.type + ", code=" + this.code + ", responseData=" + this.responseData + ')';
    }
}
