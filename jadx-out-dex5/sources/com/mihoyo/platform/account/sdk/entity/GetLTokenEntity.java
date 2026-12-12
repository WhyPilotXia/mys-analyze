package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class GetLTokenEntity {

    @com.google.gson.annotations.SerializedName("ltoken")
    @D60.m
    private final java.lang.String lToken;

    public GetLTokenEntity(@D60.m java.lang.String str) {
        this.lToken = str;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.GetLTokenEntity copy$default(com.mihoyo.platform.account.sdk.entity.GetLTokenEntity getLTokenEntity, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = getLTokenEntity.lToken;
        }
        return getLTokenEntity.copy(str);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.lToken;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.GetLTokenEntity copy(@D60.m java.lang.String str) {
        return new com.mihoyo.platform.account.sdk.entity.GetLTokenEntity(str);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof com.mihoyo.platform.account.sdk.entity.GetLTokenEntity) && kotlin.jvm.internal.K.g(this.lToken, ((com.mihoyo.platform.account.sdk.entity.GetLTokenEntity) obj).lToken);
    }

    @D60.m
    public final java.lang.String getLToken() {
        return this.lToken;
    }

    public int hashCode() {
        java.lang.String str = this.lToken;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "GetLTokenEntity(lToken=" + this.lToken + ')';
    }
}
