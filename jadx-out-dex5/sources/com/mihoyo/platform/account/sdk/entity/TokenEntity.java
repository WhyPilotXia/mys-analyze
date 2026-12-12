package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class TokenEntity {

    @com.google.gson.annotations.SerializedName("token")
    @D60.m
    private final java.lang.String tokenStr;

    @com.google.gson.annotations.SerializedName("token_type")
    private final int tokenType;

    public TokenEntity(@D60.m java.lang.String str, int i) {
        this.tokenStr = str;
        this.tokenType = i;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.TokenEntity copy$default(com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity, java.lang.String str, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            str = tokenEntity.tokenStr;
        }
        if ((i2 & 2) != 0) {
            i = tokenEntity.tokenType;
        }
        return tokenEntity.copy(str, i);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.tokenStr;
    }

    public final int component2() {
        return this.tokenType;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.TokenEntity copy(@D60.m java.lang.String str, int i) {
        return new com.mihoyo.platform.account.sdk.entity.TokenEntity(str, i);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.TokenEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity = (com.mihoyo.platform.account.sdk.entity.TokenEntity) obj;
        return kotlin.jvm.internal.K.g(this.tokenStr, tokenEntity.tokenStr) && this.tokenType == tokenEntity.tokenType;
    }

    @D60.m
    public final java.lang.String getTokenStr() {
        return this.tokenStr;
    }

    public final int getTokenType() {
        return this.tokenType;
    }

    public int hashCode() {
        java.lang.String str = this.tokenStr;
        return ((str == null ? 0 : str.hashCode()) * 31) + java.lang.Integer.hashCode(this.tokenType);
    }

    @D60.l
    public java.lang.String toString() {
        return "TokenEntity(tokenStr=" + this.tokenStr + ", tokenType=" + this.tokenType + ')';
    }
}
