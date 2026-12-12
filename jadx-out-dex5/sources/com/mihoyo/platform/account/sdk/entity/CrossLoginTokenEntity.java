package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CrossLoginTokenEntity {

    @com.google.gson.annotations.SerializedName("token")
    @D60.m
    private final java.lang.String token;

    @com.google.gson.annotations.SerializedName("url")
    @D60.m
    private final java.lang.String url;

    public CrossLoginTokenEntity(@D60.m java.lang.String str, @D60.m java.lang.String str2) {
        this.token = str;
        this.url = str2;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.CrossLoginTokenEntity copy$default(com.mihoyo.platform.account.sdk.entity.CrossLoginTokenEntity crossLoginTokenEntity, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = crossLoginTokenEntity.token;
        }
        if ((i & 2) != 0) {
            str2 = crossLoginTokenEntity.url;
        }
        return crossLoginTokenEntity.copy(str, str2);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.token;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.url;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.CrossLoginTokenEntity copy(@D60.m java.lang.String str, @D60.m java.lang.String str2) {
        return new com.mihoyo.platform.account.sdk.entity.CrossLoginTokenEntity(str, str2);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.CrossLoginTokenEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.CrossLoginTokenEntity crossLoginTokenEntity = (com.mihoyo.platform.account.sdk.entity.CrossLoginTokenEntity) obj;
        return kotlin.jvm.internal.K.g(this.token, crossLoginTokenEntity.token) && kotlin.jvm.internal.K.g(this.url, crossLoginTokenEntity.url);
    }

    @D60.m
    public final java.lang.String getToken() {
        return this.token;
    }

    @D60.m
    public final java.lang.String getUrl() {
        return this.url;
    }

    public int hashCode() {
        java.lang.String str = this.token;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        java.lang.String str2 = this.url;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "CrossLoginTokenEntity(token=" + this.token + ", url=" + this.url + ')';
    }
}
