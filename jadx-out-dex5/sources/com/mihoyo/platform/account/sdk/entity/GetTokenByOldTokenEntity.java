package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class GetTokenByOldTokenEntity {

    @com.google.gson.annotations.SerializedName("need_realperson")
    @D60.m
    private final java.lang.Boolean needRealPerson;

    @com.google.gson.annotations.SerializedName("realname_info")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity;

    @com.google.gson.annotations.SerializedName("token")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity;

    @com.google.gson.annotations.SerializedName("user_info")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity;

    public GetTokenByOldTokenEntity(@D60.m com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity, @D60.m com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, @D60.m com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity, @D60.m java.lang.Boolean bool) {
        this.tokenEntity = tokenEntity;
        this.userInfoEntity = userInfoEntity;
        this.realNameInfoEntity = realNameInfoEntity;
        this.needRealPerson = bool;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.GetTokenByOldTokenEntity copy$default(com.mihoyo.platform.account.sdk.entity.GetTokenByOldTokenEntity getTokenByOldTokenEntity, com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity, com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity, java.lang.Boolean bool, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            tokenEntity = getTokenByOldTokenEntity.tokenEntity;
        }
        if ((i & 2) != 0) {
            userInfoEntity = getTokenByOldTokenEntity.userInfoEntity;
        }
        if ((i & 4) != 0) {
            realNameInfoEntity = getTokenByOldTokenEntity.realNameInfoEntity;
        }
        if ((i & 8) != 0) {
            bool = getTokenByOldTokenEntity.needRealPerson;
        }
        return getTokenByOldTokenEntity.copy(tokenEntity, userInfoEntity, realNameInfoEntity, bool);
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
    public final com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity component3() {
        return this.realNameInfoEntity;
    }

    @D60.m
    public final java.lang.Boolean component4() {
        return this.needRealPerson;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.GetTokenByOldTokenEntity copy(@D60.m com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity, @D60.m com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, @D60.m com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity, @D60.m java.lang.Boolean bool) {
        return new com.mihoyo.platform.account.sdk.entity.GetTokenByOldTokenEntity(tokenEntity, userInfoEntity, realNameInfoEntity, bool);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.GetTokenByOldTokenEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.GetTokenByOldTokenEntity getTokenByOldTokenEntity = (com.mihoyo.platform.account.sdk.entity.GetTokenByOldTokenEntity) obj;
        return kotlin.jvm.internal.K.g(this.tokenEntity, getTokenByOldTokenEntity.tokenEntity) && kotlin.jvm.internal.K.g(this.userInfoEntity, getTokenByOldTokenEntity.userInfoEntity) && kotlin.jvm.internal.K.g(this.realNameInfoEntity, getTokenByOldTokenEntity.realNameInfoEntity) && kotlin.jvm.internal.K.g(this.needRealPerson, getTokenByOldTokenEntity.needRealPerson);
    }

    @D60.m
    public final java.lang.Boolean getNeedRealPerson() {
        return this.needRealPerson;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity getRealNameInfoEntity() {
        return this.realNameInfoEntity;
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
        com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity = this.realNameInfoEntity;
        int iHashCode3 = (iHashCode2 + (realNameInfoEntity == null ? 0 : realNameInfoEntity.hashCode())) * 31;
        java.lang.Boolean bool = this.needRealPerson;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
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
        java.lang.String identityCode = userInfoEntity11 != null ? userInfoEntity11.getIdentityCode() : null;
        java.lang.Boolean bool = this.needRealPerson;
        return new com.mihoyo.platform.account.sdk.bean.Account(string, mid, accountName, areaCode, mobile, safeAreaCode, safeMobile, email, z, tokenStr, tokenType, null, null, 0, 0, 0L, realname, identityCode, bool != null ? bool.booleanValue() : false, false, null, 1636352, null);
    }

    @D60.l
    public java.lang.String toString() {
        return "GetTokenByOldTokenEntity(tokenEntity=" + this.tokenEntity + ", userInfoEntity=" + this.userInfoEntity + ", realNameInfoEntity=" + this.realNameInfoEntity + ", needRealPerson=" + this.needRealPerson + ')';
    }
}
