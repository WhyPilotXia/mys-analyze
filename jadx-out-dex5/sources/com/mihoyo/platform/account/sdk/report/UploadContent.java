package com.mihoyo.platform.account.sdk.report;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class UploadContent {

    @com.google.gson.annotations.SerializedName("deviceinfo")
    @D60.m
    @com.google.gson.annotations.Expose
    private com.mihoyo.platform.account.sdk.report.DeviceInfo deviceInfo;

    @com.google.gson.annotations.SerializedName("loginfo")
    @D60.m
    @com.google.gson.annotations.Expose
    private com.mihoyo.platform.account.sdk.report.LogInfo logInfo;

    @com.google.gson.annotations.SerializedName("userinfo")
    @D60.m
    @com.google.gson.annotations.Expose
    private com.mihoyo.platform.account.sdk.report.UserInfo userInfo;

    @com.google.gson.annotations.SerializedName("versioninfo")
    @D60.m
    @com.google.gson.annotations.Expose
    private com.mihoyo.platform.account.sdk.report.VersionInfo versionInfo;

    @D60.m
    public final com.mihoyo.platform.account.sdk.report.DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.report.LogInfo getLogInfo() {
        return this.logInfo;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.report.UserInfo getUserInfo() {
        return this.userInfo;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.report.VersionInfo getVersionInfo() {
        return this.versionInfo;
    }

    public final void setDeviceInfo(@D60.m com.mihoyo.platform.account.sdk.report.DeviceInfo deviceInfo) {
        this.deviceInfo = deviceInfo;
    }

    public final void setLogInfo(@D60.m com.mihoyo.platform.account.sdk.report.LogInfo logInfo) {
        this.logInfo = logInfo;
    }

    public final void setUserInfo(@D60.m com.mihoyo.platform.account.sdk.report.UserInfo userInfo) {
        this.userInfo = userInfo;
    }

    public final void setVersionInfo(@D60.m com.mihoyo.platform.account.sdk.report.VersionInfo versionInfo) {
        this.versionInfo = versionInfo;
    }
}
