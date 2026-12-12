package com.mihoyo.platform.h5log.sdk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class BaseParamsBuilder {

    @D60.l
    private java.lang.String clientType = "2";

    @D60.l
    private java.lang.String sdkEnv = "";

    @D60.l
    private java.lang.String sdkVersion = "";

    @D60.l
    private java.lang.String appId = "";

    @D60.l
    private java.lang.String appVersion = "";

    @D60.l
    private java.lang.String gameBiz = "";

    @D60.l
    private java.lang.String packageName = "";

    @D60.l
    private java.lang.String deviceFp = "";

    @D60.l
    private java.lang.String deviceId = "";

    @D60.l
    private java.lang.String deviceName = "";

    @D60.l
    private java.lang.String deviceModel = "";

    @D60.l
    private java.lang.String sysVersion = "";

    @D60.l
    public final com.mihoyo.platform.h5log.sdk.BaseParamsBuilder appId(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "appId");
        this.appId = str;
        return this;
    }

    @D60.l
    public final com.mihoyo.platform.h5log.sdk.BaseParamsBuilder appVersion(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "appVersion");
        this.appVersion = str;
        return this;
    }

    @D60.l
    public final com.mihoyo.platform.h5log.sdk.BaseParams build() {
        return new com.mihoyo.platform.h5log.sdk.BaseParams(this.clientType, this.sdkEnv, this.sdkVersion, this.appId, this.appVersion, this.gameBiz, this.packageName, this.deviceFp, this.deviceId, this.deviceName, this.deviceModel, this.sysVersion);
    }

    @D60.l
    public final com.mihoyo.platform.h5log.sdk.BaseParamsBuilder clientType(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "clientType");
        this.clientType = str;
        return this;
    }

    @D60.l
    public final com.mihoyo.platform.h5log.sdk.BaseParamsBuilder deviceFp(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "deviceFp");
        this.deviceFp = str;
        return this;
    }

    @D60.l
    public final com.mihoyo.platform.h5log.sdk.BaseParamsBuilder deviceId(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "deviceId");
        this.deviceId = str;
        return this;
    }

    @D60.l
    public final com.mihoyo.platform.h5log.sdk.BaseParamsBuilder deviceModel(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "deviceModel");
        this.deviceModel = str;
        return this;
    }

    @D60.l
    public final com.mihoyo.platform.h5log.sdk.BaseParamsBuilder deviceName(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "deviceName");
        this.deviceName = str;
        return this;
    }

    @D60.l
    public final com.mihoyo.platform.h5log.sdk.BaseParamsBuilder gameBiz(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "gameBiz");
        this.gameBiz = str;
        return this;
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

    @D60.l
    public final com.mihoyo.platform.h5log.sdk.BaseParamsBuilder packageName(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "packageName");
        this.packageName = str;
        return this;
    }

    @D60.l
    public final com.mihoyo.platform.h5log.sdk.BaseParamsBuilder sdkEnv(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "sdkEnv");
        this.sdkEnv = str;
        return this;
    }

    @D60.l
    public final com.mihoyo.platform.h5log.sdk.BaseParamsBuilder sdkVersion(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "sdkVersion");
        this.sdkVersion = str;
        return this;
    }

    @D60.l
    public final com.mihoyo.platform.h5log.sdk.BaseParamsBuilder sysVersion(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "sysVersion");
        this.sysVersion = str;
        return this;
    }
}
