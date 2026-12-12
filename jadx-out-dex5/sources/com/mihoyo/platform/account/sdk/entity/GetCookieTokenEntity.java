package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class GetCookieTokenEntity {

    @com.google.gson.annotations.SerializedName("cookie_token")
    @D60.m
    private final java.lang.String cookieToken;

    @com.google.gson.annotations.SerializedName("uid")
    @D60.m
    private final java.lang.Integer uid;

    public GetCookieTokenEntity(@D60.m java.lang.String str, @D60.m java.lang.Integer num) {
        this.cookieToken = str;
        this.uid = num;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.GetCookieTokenEntity copy$default(com.mihoyo.platform.account.sdk.entity.GetCookieTokenEntity getCookieTokenEntity, java.lang.String str, java.lang.Integer num, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = getCookieTokenEntity.cookieToken;
        }
        if ((i & 2) != 0) {
            num = getCookieTokenEntity.uid;
        }
        return getCookieTokenEntity.copy(str, num);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.cookieToken;
    }

    @D60.m
    public final java.lang.Integer component2() {
        return this.uid;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.GetCookieTokenEntity copy(@D60.m java.lang.String str, @D60.m java.lang.Integer num) {
        return new com.mihoyo.platform.account.sdk.entity.GetCookieTokenEntity(str, num);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.GetCookieTokenEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.GetCookieTokenEntity getCookieTokenEntity = (com.mihoyo.platform.account.sdk.entity.GetCookieTokenEntity) obj;
        return kotlin.jvm.internal.K.g(this.cookieToken, getCookieTokenEntity.cookieToken) && kotlin.jvm.internal.K.g(this.uid, getCookieTokenEntity.uid);
    }

    @D60.m
    public final java.lang.String getCookieToken() {
        return this.cookieToken;
    }

    @D60.m
    public final java.lang.Integer getUid() {
        return this.uid;
    }

    public int hashCode() {
        java.lang.String str = this.cookieToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        java.lang.Integer num = this.uid;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "GetCookieTokenEntity(cookieToken=" + this.cookieToken + ", uid=" + this.uid + ')';
    }
}
