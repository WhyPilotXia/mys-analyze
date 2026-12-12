package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class TokenExchangeEntity {

    @com.google.gson.annotations.SerializedName("expire_in_seconds")
    @D60.m
    private final java.lang.Long expireTime;

    @com.google.gson.annotations.SerializedName("token")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity;

    @com.google.gson.annotations.SerializedName("user_info")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity;

    public TokenExchangeEntity(@D60.m com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity, @D60.m com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, @D60.m java.lang.Long l) {
        this.tokenEntity = tokenEntity;
        this.userInfoEntity = userInfoEntity;
        this.expireTime = l;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity copy$default(com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity tokenExchangeEntity, com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity, com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, java.lang.Long l, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            tokenEntity = tokenExchangeEntity.tokenEntity;
        }
        if ((i & 2) != 0) {
            userInfoEntity = tokenExchangeEntity.userInfoEntity;
        }
        if ((i & 4) != 0) {
            l = tokenExchangeEntity.expireTime;
        }
        return tokenExchangeEntity.copy(tokenEntity, userInfoEntity, l);
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.TokenEntity component1() {
        return this.tokenEntity;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.UserInfoEntity component2() {
        return this.userInfoEntity;
    }

    @D60.m
    public final java.lang.Long component3() {
        return this.expireTime;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity copy(@D60.m com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity, @D60.m com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, @D60.m java.lang.Long l) {
        return new com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity(tokenEntity, userInfoEntity, l);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity tokenExchangeEntity = (com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity) obj;
        return kotlin.jvm.internal.K.g(this.tokenEntity, tokenExchangeEntity.tokenEntity) && kotlin.jvm.internal.K.g(this.userInfoEntity, tokenExchangeEntity.userInfoEntity) && kotlin.jvm.internal.K.g(this.expireTime, tokenExchangeEntity.expireTime);
    }

    @D60.m
    public final java.lang.Long getExpireTime() {
        return this.expireTime;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.TokenEntity getTokenEntity() {
        return this.tokenEntity;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.UserInfoEntity getUserInfoEntity() {
        return this.userInfoEntity;
    }

    public int hashCode() {
        com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity = this.tokenEntity;
        int iHashCode = (tokenEntity == null ? 0 : tokenEntity.hashCode()) * 31;
        com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity = this.userInfoEntity;
        int iHashCode2 = (iHashCode + (userInfoEntity == null ? 0 : userInfoEntity.hashCode())) * 31;
        java.lang.Long l = this.expireTime;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    @D60.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final com.mihoyo.platform.account.sdk.bean.Account toAccount() {
        boolean z;
        java.lang.Integer aid;
        com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity = this.userInfoEntity;
        java.lang.String string = (userInfoEntity == null || (aid = userInfoEntity.getAid()) == null) ? null : aid.toString();
        com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity2 = this.userInfoEntity;
        java.lang.String mid = userInfoEntity2 != null ? userInfoEntity2.getMid() : null;
        com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity3 = this.userInfoEntity;
        java.lang.String accountName = userInfoEntity3 != null ? userInfoEntity3.getAccountName() : null;
        com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity4 = this.userInfoEntity;
        java.lang.String areaCode = userInfoEntity4 != null ? userInfoEntity4.getAreaCode() : null;
        com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity5 = this.userInfoEntity;
        java.lang.String mobile = userInfoEntity5 != null ? userInfoEntity5.getMobile() : null;
        com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity6 = this.userInfoEntity;
        java.lang.String safeAreaCode = userInfoEntity6 != null ? userInfoEntity6.getSafeAreaCode() : null;
        com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity7 = this.userInfoEntity;
        java.lang.String safeMobile = userInfoEntity7 != null ? userInfoEntity7.getSafeMobile() : null;
        com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity8 = this.userInfoEntity;
        java.lang.String email = userInfoEntity8 != null ? userInfoEntity8.getEmail() : null;
        com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity9 = this.userInfoEntity;
        if (userInfoEntity9 != null) {
            z = userInfoEntity9.isEmailVerify() == 1;
        }
        com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity = this.tokenEntity;
        java.lang.String tokenStr = tokenEntity != null ? tokenEntity.getTokenStr() : null;
        com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity2 = this.tokenEntity;
        int tokenType = tokenEntity2 != null ? tokenEntity2.getTokenType() : 0;
        com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity10 = this.userInfoEntity;
        java.lang.String realname = userInfoEntity10 != null ? userInfoEntity10.getRealname() : null;
        com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity11 = this.userInfoEntity;
        return new com.mihoyo.platform.account.sdk.bean.Account(string, mid, accountName, areaCode, mobile, safeAreaCode, safeMobile, email, z, tokenStr, tokenType, null, null, 0, 0, 0L, realname, userInfoEntity11 != null ? userInfoEntity11.getIdentityCode() : null, false, false, null, 1898496, null);
    }

    @D60.l
    public java.lang.String toString() {
        return "TokenExchangeEntity(tokenEntity=" + this.tokenEntity + ", userInfoEntity=" + this.userInfoEntity + ", expireTime=" + this.expireTime + ')';
    }
}
