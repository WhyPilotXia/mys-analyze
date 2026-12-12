package com.mihoyo.platform.h5log.sdk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class BaseParams {

    @D60.l
    private final java.lang.String appId;

    @D60.l
    private final java.lang.String appVersion;

    @D60.l
    private final java.lang.String clientType;

    @D60.l
    private java.lang.String deviceFp;

    @D60.l
    private final java.lang.String deviceId;

    @D60.l
    private final java.lang.String deviceModel;

    @D60.l
    private final java.lang.String deviceName;

    @D60.l
    private final java.lang.String gameBiz;

    @D60.l
    private final java.lang.String packageName;

    @D60.l
    private final java.lang.String sdkEnv;

    @D60.l
    private final java.lang.String sdkVersion;

    @D60.l
    private final java.lang.String sysVersion;

    public BaseParams(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, @D60.l java.lang.String str7, @D60.l java.lang.String str8, @D60.l java.lang.String str9, @D60.l java.lang.String str10, @D60.l java.lang.String str11, @D60.l java.lang.String str12) {
        kotlin.jvm.internal.K.p(str, "clientType");
        kotlin.jvm.internal.K.p(str2, "sdkEnv");
        kotlin.jvm.internal.K.p(str3, "sdkVersion");
        kotlin.jvm.internal.K.p(str4, "appId");
        kotlin.jvm.internal.K.p(str5, "appVersion");
        kotlin.jvm.internal.K.p(str6, "gameBiz");
        kotlin.jvm.internal.K.p(str7, "packageName");
        kotlin.jvm.internal.K.p(str8, "deviceFp");
        kotlin.jvm.internal.K.p(str9, "deviceId");
        kotlin.jvm.internal.K.p(str10, "deviceName");
        kotlin.jvm.internal.K.p(str11, "deviceModel");
        kotlin.jvm.internal.K.p(str12, "sysVersion");
        this.clientType = str;
        this.sdkEnv = str2;
        this.sdkVersion = str3;
        this.appId = str4;
        this.appVersion = str5;
        this.gameBiz = str6;
        this.packageName = str7;
        this.deviceFp = str8;
        this.deviceId = str9;
        this.deviceName = str10;
        this.deviceModel = str11;
        this.sysVersion = str12;
    }

    @D60.l
    public final java.lang.String component1() {
        return this.clientType;
    }

    @D60.l
    public final java.lang.String component10() {
        return this.deviceName;
    }

    @D60.l
    public final java.lang.String component11() {
        return this.deviceModel;
    }

    @D60.l
    public final java.lang.String component12() {
        return this.sysVersion;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.sdkEnv;
    }

    @D60.l
    public final java.lang.String component3() {
        return this.sdkVersion;
    }

    @D60.l
    public final java.lang.String component4() {
        return this.appId;
    }

    @D60.l
    public final java.lang.String component5() {
        return this.appVersion;
    }

    @D60.l
    public final java.lang.String component6() {
        return this.gameBiz;
    }

    @D60.l
    public final java.lang.String component7() {
        return this.packageName;
    }

    @D60.l
    public final java.lang.String component8() {
        return this.deviceFp;
    }

    @D60.l
    public final java.lang.String component9() {
        return this.deviceId;
    }

    @D60.l
    public final com.mihoyo.platform.h5log.sdk.BaseParams copy(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, @D60.l java.lang.String str7, @D60.l java.lang.String str8, @D60.l java.lang.String str9, @D60.l java.lang.String str10, @D60.l java.lang.String str11, @D60.l java.lang.String str12) {
        kotlin.jvm.internal.K.p(str, "clientType");
        kotlin.jvm.internal.K.p(str2, "sdkEnv");
        kotlin.jvm.internal.K.p(str3, "sdkVersion");
        kotlin.jvm.internal.K.p(str4, "appId");
        kotlin.jvm.internal.K.p(str5, "appVersion");
        kotlin.jvm.internal.K.p(str6, "gameBiz");
        kotlin.jvm.internal.K.p(str7, "packageName");
        kotlin.jvm.internal.K.p(str8, "deviceFp");
        kotlin.jvm.internal.K.p(str9, "deviceId");
        kotlin.jvm.internal.K.p(str10, "deviceName");
        kotlin.jvm.internal.K.p(str11, "deviceModel");
        kotlin.jvm.internal.K.p(str12, "sysVersion");
        return new com.mihoyo.platform.h5log.sdk.BaseParams(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.h5log.sdk.BaseParams)) {
            return false;
        }
        com.mihoyo.platform.h5log.sdk.BaseParams baseParams = (com.mihoyo.platform.h5log.sdk.BaseParams) obj;
        return kotlin.jvm.internal.K.g(this.clientType, baseParams.clientType) && kotlin.jvm.internal.K.g(this.sdkEnv, baseParams.sdkEnv) && kotlin.jvm.internal.K.g(this.sdkVersion, baseParams.sdkVersion) && kotlin.jvm.internal.K.g(this.appId, baseParams.appId) && kotlin.jvm.internal.K.g(this.appVersion, baseParams.appVersion) && kotlin.jvm.internal.K.g(this.gameBiz, baseParams.gameBiz) && kotlin.jvm.internal.K.g(this.packageName, baseParams.packageName) && kotlin.jvm.internal.K.g(this.deviceFp, baseParams.deviceFp) && kotlin.jvm.internal.K.g(this.deviceId, baseParams.deviceId) && kotlin.jvm.internal.K.g(this.deviceName, baseParams.deviceName) && kotlin.jvm.internal.K.g(this.deviceModel, baseParams.deviceModel) && kotlin.jvm.internal.K.g(this.sysVersion, baseParams.sysVersion);
    }

    @D60.l
    public final java.lang.String getAppId() {
        return this.appId;
    }

    @D60.l
    public final java.lang.String getAppVersion() {
        return this.appVersion;
    }

    @D60.l
    public final java.lang.String getClientType() {
        return this.clientType;
    }

    @D60.l
    public final java.lang.String getDeviceFp() {
        return this.deviceFp;
    }

    @D60.l
    public final java.lang.String getDeviceId() {
        return this.deviceId;
    }

    @D60.l
    public final java.lang.String getDeviceModel() {
        return this.deviceModel;
    }

    @D60.l
    public final java.lang.String getDeviceName() {
        return this.deviceName;
    }

    @D60.l
    public final java.lang.String getGameBiz() {
        return this.gameBiz;
    }

    @D60.l
    public final java.lang.String getPackageName() {
        return this.packageName;
    }

    @D60.l
    public final java.lang.String getSdkEnv() {
        return this.sdkEnv;
    }

    @D60.l
    public final java.lang.String getSdkVersion() {
        return this.sdkVersion;
    }

    @D60.l
    public final java.lang.String getSysVersion() {
        return this.sysVersion;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.clientType.hashCode() * 31) + this.sdkEnv.hashCode()) * 31) + this.sdkVersion.hashCode()) * 31) + this.appId.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + this.gameBiz.hashCode()) * 31) + this.packageName.hashCode()) * 31) + this.deviceFp.hashCode()) * 31) + this.deviceId.hashCode()) * 31) + this.deviceName.hashCode()) * 31) + this.deviceModel.hashCode()) * 31) + this.sysVersion.hashCode();
    }

    public final void setDeviceFp(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.deviceFp = str;
    }

    @D60.l
    public java.lang.String toString() {
        return "BaseParams(clientType=" + this.clientType + ", sdkEnv=" + this.sdkEnv + ", sdkVersion=" + this.sdkVersion + ", appId=" + this.appId + ", appVersion=" + this.appVersion + ", gameBiz=" + this.gameBiz + ", packageName=" + this.packageName + ", deviceFp=" + this.deviceFp + ", deviceId=" + this.deviceId + ", deviceName=" + this.deviceName + ", deviceModel=" + this.deviceModel + ", sysVersion=" + this.sysVersion + ')';
    }
}
