package com.mihoyo.platform.account.sdk.login.realname;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RealNameEntity {

    @com.google.gson.annotations.SerializedName("login_ticket")
    @D60.m
    private final java.lang.String loginTicket;

    @com.google.gson.annotations.SerializedName("need_realperson")
    @D60.m
    private final java.lang.Boolean needRealPerson;

    @com.google.gson.annotations.SerializedName("token")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity;

    @com.google.gson.annotations.SerializedName("user_info")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity;

    public RealNameEntity(@D60.m com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity, @D60.m com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, @D60.m java.lang.String str, @D60.m java.lang.Boolean bool) {
        this.tokenEntity = tokenEntity;
        this.userInfoEntity = userInfoEntity;
        this.loginTicket = str;
        this.needRealPerson = bool;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.login.realname.RealNameEntity copy$default(com.mihoyo.platform.account.sdk.login.realname.RealNameEntity realNameEntity, com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity, com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, java.lang.String str, java.lang.Boolean bool, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            tokenEntity = realNameEntity.tokenEntity;
        }
        if ((i & 2) != 0) {
            userInfoEntity = realNameEntity.userInfoEntity;
        }
        if ((i & 4) != 0) {
            str = realNameEntity.loginTicket;
        }
        if ((i & 8) != 0) {
            bool = realNameEntity.needRealPerson;
        }
        return realNameEntity.copy(tokenEntity, userInfoEntity, str, bool);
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
    public final java.lang.String component3() {
        return this.loginTicket;
    }

    @D60.m
    public final java.lang.Boolean component4() {
        return this.needRealPerson;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.login.realname.RealNameEntity copy(@D60.m com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity, @D60.m com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, @D60.m java.lang.String str, @D60.m java.lang.Boolean bool) {
        return new com.mihoyo.platform.account.sdk.login.realname.RealNameEntity(tokenEntity, userInfoEntity, str, bool);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.login.realname.RealNameEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.login.realname.RealNameEntity realNameEntity = (com.mihoyo.platform.account.sdk.login.realname.RealNameEntity) obj;
        return kotlin.jvm.internal.K.g(this.tokenEntity, realNameEntity.tokenEntity) && kotlin.jvm.internal.K.g(this.userInfoEntity, realNameEntity.userInfoEntity) && kotlin.jvm.internal.K.g(this.loginTicket, realNameEntity.loginTicket) && kotlin.jvm.internal.K.g(this.needRealPerson, realNameEntity.needRealPerson);
    }

    @D60.m
    public final java.lang.String getLoginTicket() {
        return this.loginTicket;
    }

    @D60.m
    public final java.lang.Boolean getNeedRealPerson() {
        return this.needRealPerson;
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
        java.lang.String str = this.loginTicket;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        java.lang.Boolean bool = this.needRealPerson;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "RealNameEntity(tokenEntity=" + this.tokenEntity + ", userInfoEntity=" + this.userInfoEntity + ", loginTicket=" + this.loginTicket + ", needRealPerson=" + this.needRealPerson + ')';
    }
}
