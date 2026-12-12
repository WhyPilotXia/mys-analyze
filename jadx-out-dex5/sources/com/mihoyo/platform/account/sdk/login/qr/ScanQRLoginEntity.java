package com.mihoyo.platform.account.sdk.login.qr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ScanQRLoginEntity {

    @com.google.gson.annotations.SerializedName("account_disp_name")
    @D60.m
    private final java.lang.String accountName;

    @com.google.gson.annotations.SerializedName("app_id")
    @D60.m
    private final java.lang.String appId;

    @com.google.gson.annotations.SerializedName("app_name")
    @D60.m
    private final java.lang.String appName;

    @com.google.gson.annotations.SerializedName("client_type")
    @D60.m
    private final java.lang.Integer clientType;

    @com.google.gson.annotations.SerializedName("created_at")
    private final long createTime;

    @com.google.gson.annotations.SerializedName("app_icon")
    @D60.m
    private final java.lang.String iconUrl;

    @com.google.gson.annotations.SerializedName("risk_note")
    @D60.m
    private final java.lang.String riskNote;

    public ScanQRLoginEntity(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.Integer num, long j, @D60.m java.lang.String str3, @D60.m java.lang.String str4, @D60.m java.lang.String str5) {
        this.appId = str;
        this.appName = str2;
        this.clientType = num;
        this.createTime = j;
        this.accountName = str3;
        this.iconUrl = str4;
        this.riskNote = str5;
    }

    @D60.m
    public final java.lang.String component1() {
        return this.appId;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.appName;
    }

    @D60.m
    public final java.lang.Integer component3() {
        return this.clientType;
    }

    public final long component4() {
        return this.createTime;
    }

    @D60.m
    public final java.lang.String component5() {
        return this.accountName;
    }

    @D60.m
    public final java.lang.String component6() {
        return this.iconUrl;
    }

    @D60.m
    public final java.lang.String component7() {
        return this.riskNote;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity copy(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.Integer num, long j, @D60.m java.lang.String str3, @D60.m java.lang.String str4, @D60.m java.lang.String str5) {
        return new com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity(str, str2, num, j, str3, str4, str5);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity scanQRLoginEntity = (com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity) obj;
        return kotlin.jvm.internal.K.g(this.appId, scanQRLoginEntity.appId) && kotlin.jvm.internal.K.g(this.appName, scanQRLoginEntity.appName) && kotlin.jvm.internal.K.g(this.clientType, scanQRLoginEntity.clientType) && this.createTime == scanQRLoginEntity.createTime && kotlin.jvm.internal.K.g(this.accountName, scanQRLoginEntity.accountName) && kotlin.jvm.internal.K.g(this.iconUrl, scanQRLoginEntity.iconUrl) && kotlin.jvm.internal.K.g(this.riskNote, scanQRLoginEntity.riskNote);
    }

    @D60.m
    public final java.lang.String getAccountName() {
        return this.accountName;
    }

    @D60.m
    public final java.lang.String getAppId() {
        return this.appId;
    }

    @D60.m
    public final java.lang.String getAppName() {
        return this.appName;
    }

    @D60.m
    public final java.lang.Integer getClientType() {
        return this.clientType;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    @D60.m
    public final java.lang.String getIconUrl() {
        return this.iconUrl;
    }

    @D60.m
    public final java.lang.String getRiskNote() {
        return this.riskNote;
    }

    public int hashCode() {
        java.lang.String str = this.appId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        java.lang.String str2 = this.appName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        java.lang.Integer num = this.clientType;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + java.lang.Long.hashCode(this.createTime)) * 31;
        java.lang.String str3 = this.accountName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        java.lang.String str4 = this.iconUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        java.lang.String str5 = this.riskNote;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "ScanQRLoginEntity(appId=" + this.appId + ", appName=" + this.appName + ", clientType=" + this.clientType + ", createTime=" + this.createTime + ", accountName=" + this.accountName + ", iconUrl=" + this.iconUrl + ", riskNote=" + this.riskNote + ')';
    }
}
