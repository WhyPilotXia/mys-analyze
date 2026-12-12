package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class AuthLoginEntity {

    @com.google.gson.annotations.SerializedName("app_display_name")
    @D60.m
    private final java.lang.String appDisplayName;

    @com.google.gson.annotations.SerializedName("app_icon")
    @D60.m
    private final java.lang.String appIcon;

    @com.google.gson.annotations.SerializedName("app_id")
    @D60.m
    private final java.lang.String appId;

    public AuthLoginEntity(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3) {
        this.appId = str;
        this.appDisplayName = str2;
        this.appIcon = str3;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.AuthLoginEntity copy$default(com.mihoyo.platform.account.sdk.entity.AuthLoginEntity authLoginEntity, java.lang.String str, java.lang.String str2, java.lang.String str3, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = authLoginEntity.appId;
        }
        if ((i & 2) != 0) {
            str2 = authLoginEntity.appDisplayName;
        }
        if ((i & 4) != 0) {
            str3 = authLoginEntity.appIcon;
        }
        return authLoginEntity.copy(str, str2, str3);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.appId;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.appDisplayName;
    }

    @D60.m
    public final java.lang.String component3() {
        return this.appIcon;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.AuthLoginEntity copy(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3) {
        return new com.mihoyo.platform.account.sdk.entity.AuthLoginEntity(str, str2, str3);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.AuthLoginEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.AuthLoginEntity authLoginEntity = (com.mihoyo.platform.account.sdk.entity.AuthLoginEntity) obj;
        return kotlin.jvm.internal.K.g(this.appId, authLoginEntity.appId) && kotlin.jvm.internal.K.g(this.appDisplayName, authLoginEntity.appDisplayName) && kotlin.jvm.internal.K.g(this.appIcon, authLoginEntity.appIcon);
    }

    @D60.m
    public final java.lang.String getAppDisplayName() {
        return this.appDisplayName;
    }

    @D60.m
    public final java.lang.String getAppIcon() {
        return this.appIcon;
    }

    @D60.m
    public final java.lang.String getAppId() {
        return this.appId;
    }

    public int hashCode() {
        java.lang.String str = this.appId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        java.lang.String str2 = this.appDisplayName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        java.lang.String str3 = this.appIcon;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "AuthLoginEntity(appId=" + this.appId + ", appDisplayName=" + this.appDisplayName + ", appIcon=" + this.appIcon + ')';
    }
}
