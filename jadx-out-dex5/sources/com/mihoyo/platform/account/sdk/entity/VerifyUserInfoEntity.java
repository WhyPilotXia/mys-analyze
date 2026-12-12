package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class VerifyUserInfoEntity {

    @com.google.gson.annotations.SerializedName("need_realperson")
    @D60.m
    private final java.lang.Boolean needRealPerson;

    @com.google.gson.annotations.SerializedName("realname_info")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity;

    @com.google.gson.annotations.SerializedName("user_info")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity;

    public VerifyUserInfoEntity(@D60.m com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, @D60.m com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity, @D60.m java.lang.Boolean bool) {
        this.userInfoEntity = userInfoEntity;
        this.realNameInfoEntity = realNameInfoEntity;
        this.needRealPerson = bool;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.VerifyUserInfoEntity copy$default(com.mihoyo.platform.account.sdk.entity.VerifyUserInfoEntity verifyUserInfoEntity, com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity, java.lang.Boolean bool, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            userInfoEntity = verifyUserInfoEntity.userInfoEntity;
        }
        if ((i & 2) != 0) {
            realNameInfoEntity = verifyUserInfoEntity.realNameInfoEntity;
        }
        if ((i & 4) != 0) {
            bool = verifyUserInfoEntity.needRealPerson;
        }
        return verifyUserInfoEntity.copy(userInfoEntity, realNameInfoEntity, bool);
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

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.VerifyUserInfoEntity copy(@D60.m com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, @D60.m com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity, @D60.m java.lang.Boolean bool) {
        return new com.mihoyo.platform.account.sdk.entity.VerifyUserInfoEntity(userInfoEntity, realNameInfoEntity, bool);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.VerifyUserInfoEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.VerifyUserInfoEntity verifyUserInfoEntity = (com.mihoyo.platform.account.sdk.entity.VerifyUserInfoEntity) obj;
        return kotlin.jvm.internal.K.g(this.userInfoEntity, verifyUserInfoEntity.userInfoEntity) && kotlin.jvm.internal.K.g(this.realNameInfoEntity, verifyUserInfoEntity.realNameInfoEntity) && kotlin.jvm.internal.K.g(this.needRealPerson, verifyUserInfoEntity.needRealPerson);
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
    public final com.mihoyo.platform.account.sdk.entity.UserInfoEntity getUserInfoEntity() {
        return this.userInfoEntity;
    }

    public int hashCode() {
        com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity = this.userInfoEntity;
        int iHashCode = (userInfoEntity == null ? 0 : userInfoEntity.hashCode()) * 31;
        com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity = this.realNameInfoEntity;
        int iHashCode2 = (iHashCode + (realNameInfoEntity == null ? 0 : realNameInfoEntity.hashCode())) * 31;
        java.lang.Boolean bool = this.needRealPerson;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "VerifyUserInfoEntity(userInfoEntity=" + this.userInfoEntity + ", realNameInfoEntity=" + this.realNameInfoEntity + ", needRealPerson=" + this.needRealPerson + ')';
    }
}
