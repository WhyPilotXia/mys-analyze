package com.mihoyo.platform.sdk.devicefp;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ConfigBuilder {

    @D60.l
    private final java.lang.String appName;

    @D60.l
    private java.lang.String deviceId;

    @D60.l
    private com.mihoyo.platform.sdk.devicefp.Env env;
    private boolean initOAID;

    @D60.l
    private java.lang.String platform;

    @D60.m
    private java.lang.String sdkVersion;

    @D60.m
    private java.lang.String sourceDeviceId;

    public ConfigBuilder(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "appName");
        this.appName = str;
        this.deviceId = "";
        this.sourceDeviceId = "";
        this.sdkVersion = "";
        this.platform = "2";
        this.env = com.mihoyo.platform.sdk.devicefp.Env.RELEASE;
        this.initOAID = true;
    }

    @D60.l
    public final com.mihoyo.platform.sdk.devicefp.Config build() {
        return new com.mihoyo.platform.sdk.devicefp.Config(this.appName, this.deviceId, this.platform, this.env, this.sourceDeviceId, this.sdkVersion, this.initOAID);
    }

    @D60.l
    public final com.mihoyo.platform.sdk.devicefp.ConfigBuilder deviceId(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "deviceId");
        this.deviceId = str;
        return this;
    }

    @D60.l
    public final com.mihoyo.platform.sdk.devicefp.ConfigBuilder env(@D60.l com.mihoyo.platform.sdk.devicefp.Env env) {
        kotlin.jvm.internal.K.p(env, "env");
        this.env = env;
        return this;
    }

    @D60.l
    public final java.lang.String getDeviceId() {
        return this.deviceId;
    }

    @D60.l
    public final com.mihoyo.platform.sdk.devicefp.Env getEnv() {
        return this.env;
    }

    public final boolean getInitOAID() {
        return this.initOAID;
    }

    @D60.l
    public final java.lang.String getPlatform() {
        return this.platform;
    }

    @D60.m
    public final java.lang.String getSdkVersion() {
        return this.sdkVersion;
    }

    @D60.m
    public final java.lang.String getSourceDeviceId() {
        return this.sourceDeviceId;
    }

    @D60.l
    public final com.mihoyo.platform.sdk.devicefp.ConfigBuilder initOAID(boolean z) {
        this.initOAID = z;
        return this;
    }

    @D60.l
    public final com.mihoyo.platform.sdk.devicefp.ConfigBuilder platform(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "platform");
        this.platform = str;
        return this;
    }

    @D60.l
    public final com.mihoyo.platform.sdk.devicefp.ConfigBuilder sdkVersion(@D60.m java.lang.String str) {
        this.sdkVersion = str;
        return this;
    }

    @D60.l
    public final com.mihoyo.platform.sdk.devicefp.ConfigBuilder sourceDeviceId(@D60.m java.lang.String str) {
        this.sourceDeviceId = str;
        return this;
    }
}
