package com.mihoyo.platform.account.sdk.webview.js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class WebNotifyData {

    @D60.m
    private final java.lang.String actionTicket;

    @D60.m
    private final java.lang.String actionType;
    private final int code;

    @D60.m
    private final java.lang.String message;

    @D60.m
    private final java.lang.String responseData;

    @D60.m
    private final java.lang.String scene;

    @D60.m
    private final java.lang.String type;

    public WebNotifyData(@D60.m java.lang.String str, int i, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4, @D60.m java.lang.String str5, @D60.m java.lang.String str6) {
        this.type = str;
        this.code = i;
        this.message = str2;
        this.scene = str3;
        this.actionType = str4;
        this.actionTicket = str5;
        this.responseData = str6;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.webview.js.WebNotifyData copy$default(com.mihoyo.platform.account.sdk.webview.js.WebNotifyData webNotifyData, java.lang.String str, int i, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            str = webNotifyData.type;
        }
        if ((i2 & 2) != 0) {
            i = webNotifyData.code;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str2 = webNotifyData.message;
        }
        java.lang.String str7 = str2;
        if ((i2 & 8) != 0) {
            str3 = webNotifyData.scene;
        }
        java.lang.String str8 = str3;
        if ((i2 & 16) != 0) {
            str4 = webNotifyData.actionType;
        }
        java.lang.String str9 = str4;
        if ((i2 & 32) != 0) {
            str5 = webNotifyData.actionTicket;
        }
        java.lang.String str10 = str5;
        if ((i2 & 64) != 0) {
            str6 = webNotifyData.responseData;
        }
        return webNotifyData.copy(str, i3, str7, str8, str9, str10, str6);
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
        return this.message;
    }

    @D60.m
    public final java.lang.String component4() {
        return this.scene;
    }

    @D60.m
    public final java.lang.String component5() {
        return this.actionType;
    }

    @D60.m
    public final java.lang.String component6() {
        return this.actionTicket;
    }

    @D60.m
    public final java.lang.String component7() {
        return this.responseData;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.webview.js.WebNotifyData copy(@D60.m java.lang.String str, int i, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4, @D60.m java.lang.String str5, @D60.m java.lang.String str6) {
        return new com.mihoyo.platform.account.sdk.webview.js.WebNotifyData(str, i, str2, str3, str4, str5, str6);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.webview.js.WebNotifyData)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.webview.js.WebNotifyData webNotifyData = (com.mihoyo.platform.account.sdk.webview.js.WebNotifyData) obj;
        return kotlin.jvm.internal.K.g(this.type, webNotifyData.type) && this.code == webNotifyData.code && kotlin.jvm.internal.K.g(this.message, webNotifyData.message) && kotlin.jvm.internal.K.g(this.scene, webNotifyData.scene) && kotlin.jvm.internal.K.g(this.actionType, webNotifyData.actionType) && kotlin.jvm.internal.K.g(this.actionTicket, webNotifyData.actionTicket) && kotlin.jvm.internal.K.g(this.responseData, webNotifyData.responseData);
    }

    @D60.m
    public final java.lang.String getActionTicket() {
        return this.actionTicket;
    }

    @D60.m
    public final java.lang.String getActionType() {
        return this.actionType;
    }

    public final int getCode() {
        return this.code;
    }

    @D60.m
    public final java.lang.String getMessage() {
        return this.message;
    }

    @D60.m
    public final java.lang.String getResponseData() {
        return this.responseData;
    }

    @D60.m
    public final java.lang.String getScene() {
        return this.scene;
    }

    @D60.m
    public final java.lang.String getType() {
        return this.type;
    }

    public int hashCode() {
        java.lang.String str = this.type;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + java.lang.Integer.hashCode(this.code)) * 31;
        java.lang.String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        java.lang.String str3 = this.scene;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        java.lang.String str4 = this.actionType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        java.lang.String str5 = this.actionTicket;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        java.lang.String str6 = this.responseData;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "WebNotifyData(type=" + this.type + ", code=" + this.code + ", message=" + this.message + ", scene=" + this.scene + ", actionType=" + this.actionType + ", actionTicket=" + this.actionTicket + ", responseData=" + this.responseData + ')';
    }
}
