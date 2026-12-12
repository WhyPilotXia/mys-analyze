package com.mihoyo.platform.sdk.devicefp;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class Config {

    @D60.l
    private final java.lang.String appName;

    @D60.l
    private final java.lang.String deviceId;

    @D60.l
    private final com.mihoyo.platform.sdk.devicefp.Env env;
    private final boolean initOAID;

    @D60.l
    private final java.lang.String platform;

    @D60.m
    private final java.lang.String sdkVersion;

    @D60.m
    private final java.lang.String sourceDeviceId;

    public Config(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l com.mihoyo.platform.sdk.devicefp.Env env, @D60.m java.lang.String str4, @D60.m java.lang.String str5, boolean z) {
        kotlin.jvm.internal.K.p(str, "appName");
        kotlin.jvm.internal.K.p(str2, "deviceId");
        kotlin.jvm.internal.K.p(str3, "platform");
        kotlin.jvm.internal.K.p(env, "env");
        this.appName = str;
        this.deviceId = str2;
        this.platform = str3;
        this.env = env;
        this.sourceDeviceId = str4;
        this.sdkVersion = str5;
        this.initOAID = z;
    }

    public static /* synthetic */ com.mihoyo.platform.sdk.devicefp.Config copy$default(com.mihoyo.platform.sdk.devicefp.Config config, java.lang.String str, java.lang.String str2, java.lang.String str3, com.mihoyo.platform.sdk.devicefp.Env env, java.lang.String str4, java.lang.String str5, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = config.appName;
        }
        if ((i & 2) != 0) {
            str2 = config.deviceId;
        }
        java.lang.String str6 = str2;
        if ((i & 4) != 0) {
            str3 = config.platform;
        }
        java.lang.String str7 = str3;
        if ((i & 8) != 0) {
            env = config.env;
        }
        com.mihoyo.platform.sdk.devicefp.Env env2 = env;
        if ((i & 16) != 0) {
            str4 = config.sourceDeviceId;
        }
        java.lang.String str8 = str4;
        if ((i & 32) != 0) {
            str5 = config.sdkVersion;
        }
        java.lang.String str9 = str5;
        if ((i & 64) != 0) {
            z = config.initOAID;
        }
        return config.copy(str, str6, str7, env2, str8, str9, z);
    }

    @D60.l
    public final java.lang.String component1() {
        return this.appName;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.deviceId;
    }

    @D60.l
    public final java.lang.String component3() {
        return this.platform;
    }

    @D60.l
    public final com.mihoyo.platform.sdk.devicefp.Env component4() {
        return this.env;
    }

    @D60.m
    public final java.lang.String component5() {
        return this.sourceDeviceId;
    }

    @D60.m
    public final java.lang.String component6() {
        return this.sdkVersion;
    }

    public final boolean component7() {
        return this.initOAID;
    }

    @D60.l
    public final com.mihoyo.platform.sdk.devicefp.Config copy(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l com.mihoyo.platform.sdk.devicefp.Env env, @D60.m java.lang.String str4, @D60.m java.lang.String str5, boolean z) {
        kotlin.jvm.internal.K.p(str, "appName");
        kotlin.jvm.internal.K.p(str2, "deviceId");
        kotlin.jvm.internal.K.p(str3, "platform");
        kotlin.jvm.internal.K.p(env, "env");
        return new com.mihoyo.platform.sdk.devicefp.Config(str, str2, str3, env, str4, str5, z);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.sdk.devicefp.Config)) {
            return false;
        }
        com.mihoyo.platform.sdk.devicefp.Config config = (com.mihoyo.platform.sdk.devicefp.Config) obj;
        return kotlin.jvm.internal.K.g(this.appName, config.appName) && kotlin.jvm.internal.K.g(this.deviceId, config.deviceId) && kotlin.jvm.internal.K.g(this.platform, config.platform) && this.env == config.env && kotlin.jvm.internal.K.g(this.sourceDeviceId, config.sourceDeviceId) && kotlin.jvm.internal.K.g(this.sdkVersion, config.sdkVersion) && this.initOAID == config.initOAID;
    }

    @D60.l
    public final java.lang.String getAppName() {
        return this.appName;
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

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((((this.appName.hashCode() * 31) + this.deviceId.hashCode()) * 31) + this.platform.hashCode()) * 31) + this.env.hashCode()) * 31;
        java.lang.String str = this.sourceDeviceId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        java.lang.String str2 = this.sdkVersion;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z = this.initOAID;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode3 + i;
    }

    @D60.l
    public java.lang.String toString() {
        return "Config(appName=" + this.appName + ", deviceId=" + this.deviceId + ", platform=" + this.platform + ", env=" + this.env + ", sourceDeviceId=" + this.sourceDeviceId + ", sdkVersion=" + this.sdkVersion + ", initOAID=" + this.initOAID + ')';
    }

    public /* synthetic */ Config(java.lang.String str, java.lang.String str2, java.lang.String str3, com.mihoyo.platform.sdk.devicefp.Env env, java.lang.String str4, java.lang.String str5, boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, env, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? true : z);
    }
}
