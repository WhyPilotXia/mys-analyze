package com.mihoyo.platform.account.miyosummer.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class AuthGameInfo {

    @D60.m
    private final java.lang.String appDisplayName;

    @D60.m
    private final java.lang.String appId;

    @D60.m
    private final java.lang.String authKey;

    public AuthGameInfo(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3) {
        this.authKey = str;
        this.appId = str2;
        this.appDisplayName = str3;
    }

    public static /* synthetic */ com.mihoyo.platform.account.miyosummer.constant.AuthGameInfo copy$default(com.mihoyo.platform.account.miyosummer.constant.AuthGameInfo authGameInfo, java.lang.String str, java.lang.String str2, java.lang.String str3, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = authGameInfo.authKey;
        }
        if ((i & 2) != 0) {
            str2 = authGameInfo.appId;
        }
        if ((i & 4) != 0) {
            str3 = authGameInfo.appDisplayName;
        }
        return authGameInfo.copy(str, str2, str3);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.authKey;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.appId;
    }

    @D60.m
    public final java.lang.String component3() {
        return this.appDisplayName;
    }

    @D60.l
    public final com.mihoyo.platform.account.miyosummer.constant.AuthGameInfo copy(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3) {
        return new com.mihoyo.platform.account.miyosummer.constant.AuthGameInfo(str, str2, str3);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.miyosummer.constant.AuthGameInfo)) {
            return false;
        }
        com.mihoyo.platform.account.miyosummer.constant.AuthGameInfo authGameInfo = (com.mihoyo.platform.account.miyosummer.constant.AuthGameInfo) obj;
        return kotlin.jvm.internal.K.g(this.authKey, authGameInfo.authKey) && kotlin.jvm.internal.K.g(this.appId, authGameInfo.appId) && kotlin.jvm.internal.K.g(this.appDisplayName, authGameInfo.appDisplayName);
    }

    @D60.m
    public final java.lang.String getAppDisplayName() {
        return this.appDisplayName;
    }

    @D60.m
    public final java.lang.String getAppId() {
        return this.appId;
    }

    @D60.m
    public final java.lang.String getAuthKey() {
        return this.authKey;
    }

    public int hashCode() {
        java.lang.String str = this.authKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        java.lang.String str2 = this.appId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        java.lang.String str3 = this.appDisplayName;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "AuthGameInfo(authKey=" + this.authKey + ", appId=" + this.appId + ", appDisplayName=" + this.appDisplayName + ')';
    }
}
