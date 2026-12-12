package com.mihoyo.platform.account.sdk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteConfig {

    @D60.l
    private final java.lang.String appId;

    @D60.l
    private final java.lang.String appVersion;

    @D60.m
    private final java.lang.String clientType;

    @D60.m
    private final java.lang.String deviceId;

    @D60.l
    private final com.mihoyo.platform.account.sdk.PorteEnv env;

    @D60.l
    private final java.lang.String gameBiz;
    private final boolean initDeviceFP;

    @D60.m
    private final java.lang.String shanyanId;

    @D60.m
    private final java.lang.String taptapId;

    @D60.m
    private final java.lang.String taptapToken;

    public PorteConfig(@D60.l java.lang.String str, @D60.l com.mihoyo.platform.account.sdk.PorteEnv porteEnv, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.m java.lang.String str4, @D60.m java.lang.String str5, @D60.m java.lang.String str6, @D60.m java.lang.String str7, @D60.m java.lang.String str8, boolean z) {
        kotlin.jvm.internal.K.p(str, "appId");
        kotlin.jvm.internal.K.p(porteEnv, "env");
        kotlin.jvm.internal.K.p(str2, "gameBiz");
        kotlin.jvm.internal.K.p(str3, "appVersion");
        this.appId = str;
        this.env = porteEnv;
        this.gameBiz = str2;
        this.appVersion = str3;
        this.shanyanId = str4;
        this.taptapId = str5;
        this.taptapToken = str6;
        this.deviceId = str7;
        this.clientType = str8;
        this.initDeviceFP = z;
    }

    @D60.l
    public final java.lang.String component1() {
        return this.appId;
    }

    public final boolean component10() {
        return this.initDeviceFP;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.PorteEnv component2() {
        return this.env;
    }

    @D60.l
    public final java.lang.String component3() {
        return this.gameBiz;
    }

    @D60.l
    public final java.lang.String component4() {
        return this.appVersion;
    }

    @D60.m
    public final java.lang.String component5() {
        return this.shanyanId;
    }

    @D60.m
    public final java.lang.String component6() {
        return this.taptapId;
    }

    @D60.m
    public final java.lang.String component7() {
        return this.taptapToken;
    }

    @D60.m
    public final java.lang.String component8() {
        return this.deviceId;
    }

    @D60.m
    public final java.lang.String component9() {
        return this.clientType;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.PorteConfig copy(@D60.l java.lang.String str, @D60.l com.mihoyo.platform.account.sdk.PorteEnv porteEnv, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.m java.lang.String str4, @D60.m java.lang.String str5, @D60.m java.lang.String str6, @D60.m java.lang.String str7, @D60.m java.lang.String str8, boolean z) {
        kotlin.jvm.internal.K.p(str, "appId");
        kotlin.jvm.internal.K.p(porteEnv, "env");
        kotlin.jvm.internal.K.p(str2, "gameBiz");
        kotlin.jvm.internal.K.p(str3, "appVersion");
        return new com.mihoyo.platform.account.sdk.PorteConfig(str, porteEnv, str2, str3, str4, str5, str6, str7, str8, z);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.PorteConfig)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.PorteConfig porteConfig = (com.mihoyo.platform.account.sdk.PorteConfig) obj;
        return kotlin.jvm.internal.K.g(this.appId, porteConfig.appId) && this.env == porteConfig.env && kotlin.jvm.internal.K.g(this.gameBiz, porteConfig.gameBiz) && kotlin.jvm.internal.K.g(this.appVersion, porteConfig.appVersion) && kotlin.jvm.internal.K.g(this.shanyanId, porteConfig.shanyanId) && kotlin.jvm.internal.K.g(this.taptapId, porteConfig.taptapId) && kotlin.jvm.internal.K.g(this.taptapToken, porteConfig.taptapToken) && kotlin.jvm.internal.K.g(this.deviceId, porteConfig.deviceId) && kotlin.jvm.internal.K.g(this.clientType, porteConfig.clientType) && this.initDeviceFP == porteConfig.initDeviceFP;
    }

    @D60.l
    public final java.lang.String getAppId() {
        return this.appId;
    }

    @D60.l
    public final java.lang.String getAppVersion() {
        return this.appVersion;
    }

    @D60.m
    public final java.lang.String getClientType() {
        return this.clientType;
    }

    @D60.m
    public final java.lang.String getDeviceId() {
        return this.deviceId;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.PorteEnv getEnv() {
        return this.env;
    }

    @D60.l
    public final java.lang.String getGameBiz() {
        return this.gameBiz;
    }

    public final boolean getInitDeviceFP() {
        return this.initDeviceFP;
    }

    @D60.m
    public final java.lang.String getShanyanId() {
        return this.shanyanId;
    }

    @D60.m
    public final java.lang.String getTaptapId() {
        return this.taptapId;
    }

    @D60.m
    public final java.lang.String getTaptapToken() {
        return this.taptapToken;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((((this.appId.hashCode() * 31) + this.env.hashCode()) * 31) + this.gameBiz.hashCode()) * 31) + this.appVersion.hashCode()) * 31;
        java.lang.String str = this.shanyanId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        java.lang.String str2 = this.taptapId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        java.lang.String str3 = this.taptapToken;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        java.lang.String str4 = this.deviceId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        java.lang.String str5 = this.clientType;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        boolean z = this.initDeviceFP;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode6 + i;
    }

    @D60.l
    public java.lang.String toString() {
        return "PorteConfig(appId=" + this.appId + ", env=" + this.env + ", gameBiz=" + this.gameBiz + ", appVersion=" + this.appVersion + ", shanyanId=" + this.shanyanId + ", taptapId=" + this.taptapId + ", taptapToken=" + this.taptapToken + ", deviceId=" + this.deviceId + ", clientType=" + this.clientType + ", initDeviceFP=" + this.initDeviceFP + ')';
    }

    public /* synthetic */ PorteConfig(java.lang.String str, com.mihoyo.platform.account.sdk.PorteEnv porteEnv, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7, java.lang.String str8, boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, porteEnv, str2, str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? "" : str6, (i & 128) != 0 ? "" : str7, (i & 256) != 0 ? "" : str8, (i & 512) != 0 ? true : z);
    }
}
