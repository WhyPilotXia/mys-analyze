package com.mihoyo.platform.account.sdk.bean;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class GameAuthInfo {

    @D60.m
    private java.lang.String appName;

    @D60.m
    private final java.lang.String authKey;

    @D60.m
    private final java.lang.String packageName;

    @D60.m
    private final java.lang.String signature;

    public GameAuthInfo() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.bean.GameAuthInfo copy$default(com.mihoyo.platform.account.sdk.bean.GameAuthInfo gameAuthInfo, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = gameAuthInfo.appName;
        }
        if ((i & 2) != 0) {
            str2 = gameAuthInfo.packageName;
        }
        if ((i & 4) != 0) {
            str3 = gameAuthInfo.signature;
        }
        if ((i & 8) != 0) {
            str4 = gameAuthInfo.authKey;
        }
        return gameAuthInfo.copy(str, str2, str3, str4);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.appName;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.packageName;
    }

    @D60.m
    public final java.lang.String component3() {
        return this.signature;
    }

    @D60.m
    public final java.lang.String component4() {
        return this.authKey;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.bean.GameAuthInfo copy(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4) {
        return new com.mihoyo.platform.account.sdk.bean.GameAuthInfo(str, str2, str3, str4);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.bean.GameAuthInfo)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.bean.GameAuthInfo gameAuthInfo = (com.mihoyo.platform.account.sdk.bean.GameAuthInfo) obj;
        return kotlin.jvm.internal.K.g(this.appName, gameAuthInfo.appName) && kotlin.jvm.internal.K.g(this.packageName, gameAuthInfo.packageName) && kotlin.jvm.internal.K.g(this.signature, gameAuthInfo.signature) && kotlin.jvm.internal.K.g(this.authKey, gameAuthInfo.authKey);
    }

    @D60.m
    public final java.lang.String getAppName() {
        return this.appName;
    }

    @D60.m
    public final java.lang.String getAuthKey() {
        return this.authKey;
    }

    @D60.m
    public final java.lang.String getPackageName() {
        return this.packageName;
    }

    @D60.m
    public final java.lang.String getSignature() {
        return this.signature;
    }

    public int hashCode() {
        java.lang.String str = this.appName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        java.lang.String str2 = this.packageName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        java.lang.String str3 = this.signature;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        java.lang.String str4 = this.authKey;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setAppName(@D60.m java.lang.String str) {
        this.appName = str;
    }

    @D60.l
    public java.lang.String toString() {
        return "GameAuthInfo(appName=" + this.appName + ", packageName=" + this.packageName + ", signature=" + this.signature + ", authKey=" + this.authKey + ')';
    }

    public GameAuthInfo(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4) {
        this.appName = str;
        this.packageName = str2;
        this.signature = str3;
        this.authKey = str4;
    }

    public /* synthetic */ GameAuthInfo(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }
}
