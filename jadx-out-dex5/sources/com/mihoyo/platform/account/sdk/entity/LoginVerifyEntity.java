package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LoginVerifyEntity {

    @com.google.gson.annotations.SerializedName("need_realperson")
    @D60.m
    private final java.lang.Boolean needRealPerson;

    @com.google.gson.annotations.SerializedName("new_token")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.TokenEntity newToken;

    @com.google.gson.annotations.SerializedName("realname_info")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity;

    @com.google.gson.annotations.SerializedName("user_info")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity;

    public LoginVerifyEntity(@D60.m com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, @D60.m com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity, @D60.m java.lang.Boolean bool, @D60.m com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity) {
        this.userInfoEntity = userInfoEntity;
        this.realNameInfoEntity = realNameInfoEntity;
        this.needRealPerson = bool;
        this.newToken = tokenEntity;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.LoginVerifyEntity copy$default(com.mihoyo.platform.account.sdk.entity.LoginVerifyEntity loginVerifyEntity, com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity, java.lang.Boolean bool, com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            userInfoEntity = loginVerifyEntity.userInfoEntity;
        }
        if ((i & 2) != 0) {
            realNameInfoEntity = loginVerifyEntity.realNameInfoEntity;
        }
        if ((i & 4) != 0) {
            bool = loginVerifyEntity.needRealPerson;
        }
        if ((i & 8) != 0) {
            tokenEntity = loginVerifyEntity.newToken;
        }
        return loginVerifyEntity.copy(userInfoEntity, realNameInfoEntity, bool, tokenEntity);
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.UserInfoEntity component1() {
        return this.userInfoEntity;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity component2() {
        return this.realNameInfoEntity;
    }

    @D60.m
    public final java.lang.Boolean component3() {
        return this.needRealPerson;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.TokenEntity component4() {
        return this.newToken;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.LoginVerifyEntity copy(@D60.m com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, @D60.m com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity, @D60.m java.lang.Boolean bool, @D60.m com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity) {
        return new com.mihoyo.platform.account.sdk.entity.LoginVerifyEntity(userInfoEntity, realNameInfoEntity, bool, tokenEntity);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.LoginVerifyEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.LoginVerifyEntity loginVerifyEntity = (com.mihoyo.platform.account.sdk.entity.LoginVerifyEntity) obj;
        return kotlin.jvm.internal.K.g(this.userInfoEntity, loginVerifyEntity.userInfoEntity) && kotlin.jvm.internal.K.g(this.realNameInfoEntity, loginVerifyEntity.realNameInfoEntity) && kotlin.jvm.internal.K.g(this.needRealPerson, loginVerifyEntity.needRealPerson) && kotlin.jvm.internal.K.g(this.newToken, loginVerifyEntity.newToken);
    }

    @D60.m
    public final java.lang.Boolean getNeedRealPerson() {
        return this.needRealPerson;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.TokenEntity getNewToken() {
        return this.newToken;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity getRealNameInfoEntity() {
        return this.realNameInfoEntity;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.UserInfoEntity getUserInfoEntity() {
        return this.userInfoEntity;
    }

    public int hashCode() {
        com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity = this.userInfoEntity;
        int iHashCode = (userInfoEntity == null ? 0 : userInfoEntity.hashCode()) * 31;
        com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity = this.realNameInfoEntity;
        int iHashCode2 = (iHashCode + (realNameInfoEntity == null ? 0 : realNameInfoEntity.hashCode())) * 31;
        java.lang.Boolean bool = this.needRealPerson;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity = this.newToken;
        return iHashCode3 + (tokenEntity != null ? tokenEntity.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "LoginVerifyEntity(userInfoEntity=" + this.userInfoEntity + ", realNameInfoEntity=" + this.realNameInfoEntity + ", needRealPerson=" + this.needRealPerson + ", newToken=" + this.newToken + ')';
    }
}
