package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LoginEntity {

    @com.google.gson.annotations.SerializedName("login_ticket")
    @D60.m
    private java.lang.String loginTicket;

    @com.google.gson.annotations.SerializedName("need_realperson")
    @D60.m
    private final java.lang.Boolean needRealPerson;

    @com.google.gson.annotations.SerializedName("reactivate_info")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.ReactivateInfoEntity reactivateInfoEntity;

    @com.google.gson.annotations.SerializedName("realname_info")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity;

    @com.google.gson.annotations.SerializedName("token")
    @D60.m
    private com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity;

    @com.google.gson.annotations.SerializedName("user_info")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity;

    public LoginEntity(@D60.m com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity, @D60.m com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, @D60.m java.lang.String str, @D60.m com.mihoyo.platform.account.sdk.entity.ReactivateInfoEntity reactivateInfoEntity, @D60.m com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity, @D60.m java.lang.Boolean bool) {
        this.tokenEntity = tokenEntity;
        this.userInfoEntity = userInfoEntity;
        this.loginTicket = str;
        this.reactivateInfoEntity = reactivateInfoEntity;
        this.realNameInfoEntity = realNameInfoEntity;
        this.needRealPerson = bool;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.LoginEntity copy$default(com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity, com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity, com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, java.lang.String str, com.mihoyo.platform.account.sdk.entity.ReactivateInfoEntity reactivateInfoEntity, com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity, java.lang.Boolean bool, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            tokenEntity = loginEntity.tokenEntity;
        }
        if ((i & 2) != 0) {
            userInfoEntity = loginEntity.userInfoEntity;
        }
        com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity2 = userInfoEntity;
        if ((i & 4) != 0) {
            str = loginEntity.loginTicket;
        }
        java.lang.String str2 = str;
        if ((i & 8) != 0) {
            reactivateInfoEntity = loginEntity.reactivateInfoEntity;
        }
        com.mihoyo.platform.account.sdk.entity.ReactivateInfoEntity reactivateInfoEntity2 = reactivateInfoEntity;
        if ((i & 16) != 0) {
            realNameInfoEntity = loginEntity.realNameInfoEntity;
        }
        com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity2 = realNameInfoEntity;
        if ((i & 32) != 0) {
            bool = loginEntity.needRealPerson;
        }
        return loginEntity.copy(tokenEntity, userInfoEntity2, str2, reactivateInfoEntity2, realNameInfoEntity2, bool);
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
    public final com.mihoyo.platform.account.sdk.entity.ReactivateInfoEntity component4() {
        return this.reactivateInfoEntity;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity component5() {
        return this.realNameInfoEntity;
    }

    @D60.m
    public final java.lang.Boolean component6() {
        return this.needRealPerson;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.LoginEntity copy(@D60.m com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity, @D60.m com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, @D60.m java.lang.String str, @D60.m com.mihoyo.platform.account.sdk.entity.ReactivateInfoEntity reactivateInfoEntity, @D60.m com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity, @D60.m java.lang.Boolean bool) {
        return new com.mihoyo.platform.account.sdk.entity.LoginEntity(tokenEntity, userInfoEntity, str, reactivateInfoEntity, realNameInfoEntity, bool);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.LoginEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity = (com.mihoyo.platform.account.sdk.entity.LoginEntity) obj;
        return kotlin.jvm.internal.K.g(this.tokenEntity, loginEntity.tokenEntity) && kotlin.jvm.internal.K.g(this.userInfoEntity, loginEntity.userInfoEntity) && kotlin.jvm.internal.K.g(this.loginTicket, loginEntity.loginTicket) && kotlin.jvm.internal.K.g(this.reactivateInfoEntity, loginEntity.reactivateInfoEntity) && kotlin.jvm.internal.K.g(this.realNameInfoEntity, loginEntity.realNameInfoEntity) && kotlin.jvm.internal.K.g(this.needRealPerson, loginEntity.needRealPerson);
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
    public final com.mihoyo.platform.account.sdk.entity.ReactivateInfoEntity getReactivateInfoEntity() {
        return this.reactivateInfoEntity;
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
        java.lang.String str = this.loginTicket;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        com.mihoyo.platform.account.sdk.entity.ReactivateInfoEntity reactivateInfoEntity = this.reactivateInfoEntity;
        int iHashCode4 = (iHashCode3 + (reactivateInfoEntity == null ? 0 : reactivateInfoEntity.hashCode())) * 31;
        com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity = this.realNameInfoEntity;
        int iHashCode5 = (iHashCode4 + (realNameInfoEntity == null ? 0 : realNameInfoEntity.hashCode())) * 31;
        java.lang.Boolean bool = this.needRealPerson;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public final void setLoginTicket(@D60.m java.lang.String str) {
        this.loginTicket = str;
    }

    public final void setTokenEntity(@D60.m com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity) {
        this.tokenEntity = tokenEntity;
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
        java.lang.String str = this.loginTicket;
        com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity10 = this.userInfoEntity;
        java.lang.String realname = userInfoEntity10 != null ? userInfoEntity10.getRealname() : null;
        com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity11 = this.userInfoEntity;
        java.lang.String identityCode = userInfoEntity11 != null ? userInfoEntity11.getIdentityCode() : null;
        java.lang.Boolean bool = this.needRealPerson;
        return new com.mihoyo.platform.account.sdk.bean.Account(string, mid, accountName, areaCode, mobile, safeAreaCode, safeMobile, email, z, tokenStr, tokenType, str, null, 0, 0, 0L, realname, identityCode, bool != null ? bool.booleanValue() : false, false, null, 1634304, null);
    }

    @D60.l
    public java.lang.String toString() {
        return "LoginEntity(tokenEntity=" + this.tokenEntity + ", userInfoEntity=" + this.userInfoEntity + ", loginTicket=" + this.loginTicket + ", reactivateInfoEntity=" + this.reactivateInfoEntity + ", realNameInfoEntity=" + this.realNameInfoEntity + ", needRealPerson=" + this.needRealPerson + ')';
    }
}
