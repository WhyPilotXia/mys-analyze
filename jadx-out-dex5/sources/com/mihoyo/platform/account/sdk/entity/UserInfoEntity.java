package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class UserInfoEntity {

    @com.google.gson.annotations.SerializedName("account_name")
    @D60.m
    private final java.lang.String accountName;

    @com.google.gson.annotations.SerializedName(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID)
    @D60.m
    private final java.lang.Integer aid;

    @com.google.gson.annotations.SerializedName("area_code")
    @D60.m
    private final java.lang.String areaCode;

    @com.google.gson.annotations.SerializedName(e60.C0802s.f0)
    @D60.m
    private final java.lang.String email;

    @com.google.gson.annotations.SerializedName("identity_code")
    @D60.m
    private final java.lang.String identityCode;

    @com.google.gson.annotations.SerializedName("is_email_verify")
    private final int isEmailVerify;

    @com.google.gson.annotations.SerializedName("links")
    @D60.m
    private final java.util.List<com.mihoyo.platform.account.sdk.entity.LinkEntity> linkEntities;

    @com.google.gson.annotations.SerializedName(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID)
    @D60.m
    private final java.lang.String mid;

    @com.google.gson.annotations.SerializedName("mobile")
    @D60.m
    private final java.lang.String mobile;

    @com.google.gson.annotations.SerializedName("realname")
    @D60.m
    private final java.lang.String realname;

    @com.google.gson.annotations.SerializedName("rebind_area_code")
    @D60.m
    private final java.lang.String rebindAreaCode;

    @com.google.gson.annotations.SerializedName(com.mihoyo.platform.account.sdk.constant.PorteConst.REBIND_MOBILE_ACTION)
    @D60.m
    private final java.lang.String rebindMobile;

    @com.google.gson.annotations.SerializedName("rebind_mobile_time")
    private final int rebindMobileTime;

    @com.google.gson.annotations.SerializedName("safe_area_code")
    @D60.m
    private final java.lang.String safeAreaCode;

    @com.google.gson.annotations.SerializedName("safe_mobile")
    @D60.m
    private final java.lang.String safeMobile;

    public UserInfoEntity(@D60.m java.lang.String str, @D60.m java.lang.Integer num, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4, @D60.m java.lang.String str5, int i, @D60.m java.util.List<com.mihoyo.platform.account.sdk.entity.LinkEntity> list, @D60.m java.lang.String str6, @D60.m java.lang.String str7, @D60.m java.lang.String str8, @D60.m java.lang.String str9, int i2, @D60.m java.lang.String str10, @D60.m java.lang.String str11) {
        this.accountName = str;
        this.aid = num;
        this.mid = str2;
        this.areaCode = str3;
        this.email = str4;
        this.identityCode = str5;
        this.isEmailVerify = i;
        this.linkEntities = list;
        this.mobile = str6;
        this.realname = str7;
        this.rebindAreaCode = str8;
        this.rebindMobile = str9;
        this.rebindMobileTime = i2;
        this.safeAreaCode = str10;
        this.safeMobile = str11;
    }

    @D60.m
    public final java.lang.String component1() {
        return this.accountName;
    }

    @D60.m
    public final java.lang.String component10() {
        return this.realname;
    }

    @D60.m
    public final java.lang.String component11() {
        return this.rebindAreaCode;
    }

    @D60.m
    public final java.lang.String component12() {
        return this.rebindMobile;
    }

    public final int component13() {
        return this.rebindMobileTime;
    }

    @D60.m
    public final java.lang.String component14() {
        return this.safeAreaCode;
    }

    @D60.m
    public final java.lang.String component15() {
        return this.safeMobile;
    }

    @D60.m
    public final java.lang.Integer component2() {
        return this.aid;
    }

    @D60.m
    public final java.lang.String component3() {
        return this.mid;
    }

    @D60.m
    public final java.lang.String component4() {
        return this.areaCode;
    }

    @D60.m
    public final java.lang.String component5() {
        return this.email;
    }

    @D60.m
    public final java.lang.String component6() {
        return this.identityCode;
    }

    public final int component7() {
        return this.isEmailVerify;
    }

    @D60.m
    public final java.util.List<com.mihoyo.platform.account.sdk.entity.LinkEntity> component8() {
        return this.linkEntities;
    }

    @D60.m
    public final java.lang.String component9() {
        return this.mobile;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.UserInfoEntity copy(@D60.m java.lang.String str, @D60.m java.lang.Integer num, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4, @D60.m java.lang.String str5, int i, @D60.m java.util.List<com.mihoyo.platform.account.sdk.entity.LinkEntity> list, @D60.m java.lang.String str6, @D60.m java.lang.String str7, @D60.m java.lang.String str8, @D60.m java.lang.String str9, int i2, @D60.m java.lang.String str10, @D60.m java.lang.String str11) {
        return new com.mihoyo.platform.account.sdk.entity.UserInfoEntity(str, num, str2, str3, str4, str5, i, list, str6, str7, str8, str9, i2, str10, str11);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.UserInfoEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity = (com.mihoyo.platform.account.sdk.entity.UserInfoEntity) obj;
        return kotlin.jvm.internal.K.g(this.accountName, userInfoEntity.accountName) && kotlin.jvm.internal.K.g(this.aid, userInfoEntity.aid) && kotlin.jvm.internal.K.g(this.mid, userInfoEntity.mid) && kotlin.jvm.internal.K.g(this.areaCode, userInfoEntity.areaCode) && kotlin.jvm.internal.K.g(this.email, userInfoEntity.email) && kotlin.jvm.internal.K.g(this.identityCode, userInfoEntity.identityCode) && this.isEmailVerify == userInfoEntity.isEmailVerify && kotlin.jvm.internal.K.g(this.linkEntities, userInfoEntity.linkEntities) && kotlin.jvm.internal.K.g(this.mobile, userInfoEntity.mobile) && kotlin.jvm.internal.K.g(this.realname, userInfoEntity.realname) && kotlin.jvm.internal.K.g(this.rebindAreaCode, userInfoEntity.rebindAreaCode) && kotlin.jvm.internal.K.g(this.rebindMobile, userInfoEntity.rebindMobile) && this.rebindMobileTime == userInfoEntity.rebindMobileTime && kotlin.jvm.internal.K.g(this.safeAreaCode, userInfoEntity.safeAreaCode) && kotlin.jvm.internal.K.g(this.safeMobile, userInfoEntity.safeMobile);
    }

    @D60.m
    public final java.lang.String getAccountName() {
        return this.accountName;
    }

    @D60.m
    public final java.lang.Integer getAid() {
        return this.aid;
    }

    @D60.m
    public final java.lang.String getAreaCode() {
        return this.areaCode;
    }

    @D60.m
    public final java.lang.String getEmail() {
        return this.email;
    }

    @D60.m
    public final java.lang.String getIdentityCode() {
        return this.identityCode;
    }

    @D60.m
    public final java.util.List<com.mihoyo.platform.account.sdk.entity.LinkEntity> getLinkEntities() {
        return this.linkEntities;
    }

    @D60.m
    public final java.lang.String getMid() {
        return this.mid;
    }

    @D60.m
    public final java.lang.String getMobile() {
        return this.mobile;
    }

    @D60.m
    public final java.lang.String getRealname() {
        return this.realname;
    }

    @D60.m
    public final java.lang.String getRebindAreaCode() {
        return this.rebindAreaCode;
    }

    @D60.m
    public final java.lang.String getRebindMobile() {
        return this.rebindMobile;
    }

    public final int getRebindMobileTime() {
        return this.rebindMobileTime;
    }

    @D60.m
    public final java.lang.String getSafeAreaCode() {
        return this.safeAreaCode;
    }

    @D60.m
    public final java.lang.String getSafeMobile() {
        return this.safeMobile;
    }

    public int hashCode() {
        java.lang.String str = this.accountName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        java.lang.Integer num = this.aid;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        java.lang.String str2 = this.mid;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        java.lang.String str3 = this.areaCode;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        java.lang.String str4 = this.email;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        java.lang.String str5 = this.identityCode;
        int iHashCode6 = (((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + java.lang.Integer.hashCode(this.isEmailVerify)) * 31;
        java.util.List<com.mihoyo.platform.account.sdk.entity.LinkEntity> list = this.linkEntities;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        java.lang.String str6 = this.mobile;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        java.lang.String str7 = this.realname;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        java.lang.String str8 = this.rebindAreaCode;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        java.lang.String str9 = this.rebindMobile;
        int iHashCode11 = (((iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31) + java.lang.Integer.hashCode(this.rebindMobileTime)) * 31;
        java.lang.String str10 = this.safeAreaCode;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        java.lang.String str11 = this.safeMobile;
        return iHashCode12 + (str11 != null ? str11.hashCode() : 0);
    }

    public final int isEmailVerify() {
        return this.isEmailVerify;
    }

    @D60.l
    public java.lang.String toString() {
        return "UserInfoEntity(accountName=" + this.accountName + ", aid=" + this.aid + ", mid=" + this.mid + ", areaCode=" + this.areaCode + ", email=" + this.email + ", identityCode=" + this.identityCode + ", isEmailVerify=" + this.isEmailVerify + ", linkEntities=" + this.linkEntities + ", mobile=" + this.mobile + ", realname=" + this.realname + ", rebindAreaCode=" + this.rebindAreaCode + ", rebindMobile=" + this.rebindMobile + ", rebindMobileTime=" + this.rebindMobileTime + ", safeAreaCode=" + this.safeAreaCode + ", safeMobile=" + this.safeMobile + ')';
    }
}
