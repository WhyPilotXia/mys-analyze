package com.mihoyo.platform.account.sdk.bean;

@kotlin.jvm.internal.r0({"SMAP\nAccount.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Account.kt\ncom/mihoyo/platform/account/sdk/bean/Account\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,190:1\n1#2:191\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class Account {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.bean.Account.Companion Companion = new com.mihoyo.platform.account.sdk.bean.Account.Companion(null);

    @D60.m
    private java.lang.String accountName;
    private int accountType;

    @D60.m
    private java.lang.String aid;

    @D60.m
    private java.lang.String areaCode;

    @D60.m
    private java.lang.String email;
    private boolean hasMysUserInfo;

    @D60.m
    private java.lang.String identity;
    private boolean isEmailVerify;

    @D60.m
    private java.lang.String loginTicket;
    private long loginTime;
    private int loginType;

    @D60.m
    private java.lang.String mid;

    @D60.m
    private java.lang.String mobile;
    private boolean needRealPerson;

    @D60.m
    private java.lang.String nickName;

    @D60.m
    private java.lang.String realName;

    @D60.m
    private java.lang.String safeAreaCode;

    @D60.m
    private java.lang.String safeMobile;

    @D60.m
    private java.lang.String tokenStr;
    private int tokenType;

    @D60.m
    private java.lang.String userProfile;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final com.mihoyo.platform.account.sdk.constant.AccountType generateAccountType(int i, @D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4) {
            kotlin.jvm.internal.K.p(str, "loginName");
            if (i == com.mihoyo.platform.account.sdk.constant.LoginType.ONEKEY_LOGIN.getType() || i == com.mihoyo.platform.account.sdk.constant.LoginType.SMS_LOGIN.getType()) {
                return com.mihoyo.platform.account.sdk.constant.AccountType.PHONE_ACCOUNT;
            }
            if (i == com.mihoyo.platform.account.sdk.constant.LoginType.TAP_LOGIN.getType()) {
                return com.mihoyo.platform.account.sdk.constant.AccountType.TAP_ACCOUNT;
            }
            if (i == com.mihoyo.platform.account.sdk.constant.LoginType.MYS_AUTH.getType()) {
                return com.mihoyo.platform.account.sdk.constant.AccountType.MYS_ACCOUNT;
            }
            if (i == com.mihoyo.platform.account.sdk.constant.LoginType.GUEST_LOGIN.getType()) {
                return com.mihoyo.platform.account.sdk.constant.AccountType.GUEST_ACCOUNT;
            }
            if (i == com.mihoyo.platform.account.sdk.constant.LoginType.PWD_LOGIN.getType()) {
                if (com.mihoyo.platform.account.sdk.utils.PorteTools.INSTANCE.isPhone(str) && str2 != null && str2.length() != 0) {
                    return com.mihoyo.platform.account.sdk.constant.AccountType.PHONE_ACCOUNT;
                }
                if (JA.P.n3(str, "@", false, 2, (java.lang.Object) null) && str3 != null && str3.length() != 0) {
                    return com.mihoyo.platform.account.sdk.constant.AccountType.EMAIL_ACCOUNT;
                }
                if (str4 != null && str4.length() != 0) {
                    return com.mihoyo.platform.account.sdk.constant.AccountType.USERNAME_ACCOUNT;
                }
            }
            return (str2 == null || str2.length() == 0) ? (str3 == null || str3.length() == 0) ? com.mihoyo.platform.account.sdk.constant.AccountType.USERNAME_ACCOUNT : com.mihoyo.platform.account.sdk.constant.AccountType.EMAIL_ACCOUNT : com.mihoyo.platform.account.sdk.constant.AccountType.PHONE_ACCOUNT;
        }

        private Companion() {
        }
    }

    public Account() {
        this(null, null, null, null, null, null, null, null, false, null, 0, null, null, 0, 0, 0L, null, null, false, false, null, 2097151, null);
    }

    private final boolean isLogin() {
        com.mihoyo.platform.account.sdk.PorteAccountManager porteAccountManager = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE;
        boolean z = false;
        if (!porteAccountManager.getLoginStatus()) {
            return false;
        }
        com.mihoyo.platform.account.sdk.bean.Account currentAccount = porteAccountManager.getCurrentAccount();
        java.lang.String str = this.aid;
        if (str != null && str.length() != 0) {
            if (kotlin.jvm.internal.K.g(this.aid, currentAccount != null ? currentAccount.aid : null)) {
                z = true;
            }
        }
        java.lang.String str2 = this.mid;
        if (str2 != null && str2.length() != 0) {
            if (kotlin.jvm.internal.K.g(this.mid, currentAccount != null ? currentAccount.mid : null)) {
                return true;
            }
        }
        return z;
    }

    public static /* synthetic */ void update$default(com.mihoyo.platform.account.sdk.bean.Account account, java.lang.Boolean bool, java.lang.String str, com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity, com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            bool = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            tokenEntity = null;
        }
        if ((i & 8) != 0) {
            userInfoEntity = null;
        }
        account.update(bool, str, tokenEntity, userInfoEntity);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.aid;
    }

    @D60.m
    public final java.lang.String component10() {
        return this.tokenStr;
    }

    public final int component11() {
        return this.tokenType;
    }

    @D60.m
    public final java.lang.String component12() {
        return this.loginTicket;
    }

    @D60.m
    public final java.lang.String component13() {
        return this.nickName;
    }

    public final int component14() {
        return this.accountType;
    }

    public final int component15() {
        return this.loginType;
    }

    public final long component16() {
        return this.loginTime;
    }

    @D60.m
    public final java.lang.String component17() {
        return this.realName;
    }

    @D60.m
    public final java.lang.String component18() {
        return this.identity;
    }

    public final boolean component19() {
        return this.needRealPerson;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.mid;
    }

    public final boolean component20() {
        return this.hasMysUserInfo;
    }

    @D60.m
    public final java.lang.String component21() {
        return this.userProfile;
    }

    @D60.m
    public final java.lang.String component3() {
        return this.accountName;
    }

    @D60.m
    public final java.lang.String component4() {
        return this.areaCode;
    }

    @D60.m
    public final java.lang.String component5() {
        return this.mobile;
    }

    @D60.m
    public final java.lang.String component6() {
        return this.safeAreaCode;
    }

    @D60.m
    public final java.lang.String component7() {
        return this.safeMobile;
    }

    @D60.m
    public final java.lang.String component8() {
        return this.email;
    }

    public final boolean component9() {
        return this.isEmailVerify;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.bean.Account copy(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4, @D60.m java.lang.String str5, @D60.m java.lang.String str6, @D60.m java.lang.String str7, @D60.m java.lang.String str8, boolean z, @D60.m java.lang.String str9, int i, @D60.m java.lang.String str10, @D60.m java.lang.String str11, int i2, int i3, long j, @D60.m java.lang.String str12, @D60.m java.lang.String str13, boolean z2, boolean z3, @D60.m java.lang.String str14) {
        return new com.mihoyo.platform.account.sdk.bean.Account(str, str2, str3, str4, str5, str6, str7, str8, z, str9, i, str10, str11, i2, i3, j, str12, str13, z2, z3, str14);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.bean.Account)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.bean.Account account = (com.mihoyo.platform.account.sdk.bean.Account) obj;
        return kotlin.jvm.internal.K.g(this.aid, account.aid) && kotlin.jvm.internal.K.g(this.mid, account.mid) && kotlin.jvm.internal.K.g(this.accountName, account.accountName) && kotlin.jvm.internal.K.g(this.areaCode, account.areaCode) && kotlin.jvm.internal.K.g(this.mobile, account.mobile) && kotlin.jvm.internal.K.g(this.safeAreaCode, account.safeAreaCode) && kotlin.jvm.internal.K.g(this.safeMobile, account.safeMobile) && kotlin.jvm.internal.K.g(this.email, account.email) && this.isEmailVerify == account.isEmailVerify && kotlin.jvm.internal.K.g(this.tokenStr, account.tokenStr) && this.tokenType == account.tokenType && kotlin.jvm.internal.K.g(this.loginTicket, account.loginTicket) && kotlin.jvm.internal.K.g(this.nickName, account.nickName) && this.accountType == account.accountType && this.loginType == account.loginType && this.loginTime == account.loginTime && kotlin.jvm.internal.K.g(this.realName, account.realName) && kotlin.jvm.internal.K.g(this.identity, account.identity) && this.needRealPerson == account.needRealPerson && this.hasMysUserInfo == account.hasMysUserInfo && kotlin.jvm.internal.K.g(this.userProfile, account.userProfile);
    }

    @D60.m
    public final java.lang.String getAccountName() {
        return this.accountName;
    }

    public final int getAccountType() {
        return this.accountType;
    }

    @D60.m
    public final java.lang.String getAid() {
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

    public final boolean getHasMysUserInfo() {
        return this.hasMysUserInfo;
    }

    @D60.m
    public final java.lang.String getIdentity() {
        return this.identity;
    }

    @D60.m
    public final java.lang.String getLoginTicket() {
        return this.loginTicket;
    }

    public final long getLoginTime() {
        return this.loginTime;
    }

    public final int getLoginType() {
        return this.loginType;
    }

    @D60.m
    public final java.lang.String getMid() {
        return this.mid;
    }

    @D60.m
    public final java.lang.String getMobile() {
        return this.mobile;
    }

    public final boolean getNeedRealPerson() {
        return this.needRealPerson;
    }

    @D60.m
    public final java.lang.String getNickName() {
        return this.nickName;
    }

    @D60.m
    public final java.lang.String getRealName() {
        return this.realName;
    }

    @D60.m
    public final java.lang.String getSafeAreaCode() {
        return this.safeAreaCode;
    }

    @D60.m
    public final java.lang.String getSafeMobile() {
        return this.safeMobile;
    }

    @D60.m
    public final java.lang.String getShowName() {
        int i = this.accountType;
        return (i == com.mihoyo.platform.account.sdk.constant.AccountType.MYS_ACCOUNT.getType() || i == com.mihoyo.platform.account.sdk.constant.AccountType.TAP_ACCOUNT.getType()) ? this.nickName : i == com.mihoyo.platform.account.sdk.constant.AccountType.PHONE_ACCOUNT.getType() ? this.mobile : i == com.mihoyo.platform.account.sdk.constant.AccountType.EMAIL_ACCOUNT.getType() ? this.email : i == com.mihoyo.platform.account.sdk.constant.AccountType.USERNAME_ACCOUNT.getType() ? this.accountName : "";
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.TokenEntity getToken$passport_sdk_release() {
        return new com.mihoyo.platform.account.sdk.entity.TokenEntity(this.tokenStr, this.tokenType);
    }

    @D60.m
    public final java.lang.String getTokenStr() {
        return this.tokenStr;
    }

    public final int getTokenType() {
        return this.tokenType;
    }

    @D60.m
    public final java.lang.String getUserProfile() {
        return this.userProfile;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        java.lang.String str = this.aid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        java.lang.String str2 = this.mid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        java.lang.String str3 = this.accountName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        java.lang.String str4 = this.areaCode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        java.lang.String str5 = this.mobile;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        java.lang.String str6 = this.safeAreaCode;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        java.lang.String str7 = this.safeMobile;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        java.lang.String str8 = this.email;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        boolean z = this.isEmailVerify;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode8 + i) * 31;
        java.lang.String str9 = this.tokenStr;
        int iHashCode9 = (((i2 + (str9 == null ? 0 : str9.hashCode())) * 31) + java.lang.Integer.hashCode(this.tokenType)) * 31;
        java.lang.String str10 = this.loginTicket;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        java.lang.String str11 = this.nickName;
        int iHashCode11 = (((((((iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31) + java.lang.Integer.hashCode(this.accountType)) * 31) + java.lang.Integer.hashCode(this.loginType)) * 31) + java.lang.Long.hashCode(this.loginTime)) * 31;
        java.lang.String str12 = this.realName;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        java.lang.String str13 = this.identity;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        boolean z2 = this.needRealPerson;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int i4 = (iHashCode13 + i3) * 31;
        boolean z3 = this.hasMysUserInfo;
        int i5 = (i4 + (z3 ? 1 : z3 ? 1 : 0)) * 31;
        java.lang.String str14 = this.userProfile;
        return i5 + (str14 != null ? str14.hashCode() : 0);
    }

    public final boolean isEmailVerify() {
        return this.isEmailVerify;
    }

    public final boolean isTapAccount() {
        return this.loginType == com.mihoyo.platform.account.sdk.constant.LoginType.TAP_LOGIN.getType();
    }

    public final void setAccountName(@D60.m java.lang.String str) {
        this.accountName = str;
    }

    public final void setAccountType(int i) {
        this.accountType = i;
    }

    public final void setAid(@D60.m java.lang.String str) {
        this.aid = str;
    }

    public final void setAreaCode(@D60.m java.lang.String str) {
        this.areaCode = str;
    }

    public final void setEmail(@D60.m java.lang.String str) {
        this.email = str;
    }

    public final void setEmailVerify(boolean z) {
        this.isEmailVerify = z;
    }

    public final void setHasMysUserInfo(boolean z) {
        this.hasMysUserInfo = z;
    }

    public final void setIdentity(@D60.m java.lang.String str) {
        this.identity = str;
    }

    public final void setLoginTicket(@D60.m java.lang.String str) {
        this.loginTicket = str;
    }

    public final void setLoginTime(long j) {
        this.loginTime = j;
    }

    public final void setLoginType(int i) {
        this.loginType = i;
    }

    public final void setMid(@D60.m java.lang.String str) {
        this.mid = str;
    }

    public final void setMobile(@D60.m java.lang.String str) {
        this.mobile = str;
    }

    public final void setNeedRealPerson(boolean z) {
        this.needRealPerson = z;
    }

    public final void setNickName(@D60.m java.lang.String str) {
        this.nickName = str;
    }

    public final void setRealName(@D60.m java.lang.String str) {
        this.realName = str;
    }

    public final void setSafeAreaCode(@D60.m java.lang.String str) {
        this.safeAreaCode = str;
    }

    public final void setSafeMobile(@D60.m java.lang.String str) {
        this.safeMobile = str;
    }

    public final void setTokenStr(@D60.m java.lang.String str) {
        this.tokenStr = str;
    }

    public final void setTokenType(int i) {
        this.tokenType = i;
    }

    public final void setType$passport_sdk_release(@D60.m java.lang.Integer num, @D60.m java.lang.String str) {
        if (num != null) {
            if (num.intValue() != com.mihoyo.platform.account.sdk.constant.LoginType.UN_KNOWN.getType()) {
                this.loginType = num.intValue();
            }
        }
        com.mihoyo.platform.account.sdk.bean.Account.Companion companion = Companion;
        int i = this.loginType;
        if (str == null) {
            str = "";
        }
        this.accountType = companion.generateAccountType(i, str, this.mobile, this.email, this.accountName).getType();
    }

    public final void setUserProfile(@D60.m java.lang.String str) {
        this.userProfile = str;
    }

    @D60.l
    public final java.lang.String toFormatString() {
        return "aid=" + this.aid + "\nmid=" + this.mid + "\naccountName=" + this.accountName + "\nareaCode=" + this.areaCode + "\nmobile=" + this.mobile + "\nsafeAreaCode=" + this.safeAreaCode + "\nsafeMobile=" + this.safeMobile + "\nemail=" + this.email + "\nisEmailVerify=" + this.isEmailVerify + "\ntokenStr=" + this.tokenStr + "\ntokenType=" + this.tokenType + "\nloginTicket=" + this.loginTicket + "\nnickName=" + this.nickName + "\naccountType=" + this.accountType + "\nloginType=" + this.loginType + "\nloginTime=" + this.loginTime + "\nrealName=" + this.realName + "\nidentity=" + this.identity + "\nneedRealPerson=" + this.needRealPerson + "\nisLogin=" + isLogin();
    }

    @D60.l
    public java.lang.String toString() {
        return "Account(aid=" + this.aid + ", mid=" + this.mid + ", accountName=" + this.accountName + ", areaCode=" + this.areaCode + ", mobile=" + this.mobile + ", safeAreaCode=" + this.safeAreaCode + ", safeMobile=" + this.safeMobile + ", email=" + this.email + ", isEmailVerify=" + this.isEmailVerify + ", tokenStr=" + this.tokenStr + ", tokenType=" + this.tokenType + ", loginTicket=" + this.loginTicket + ", nickName=" + this.nickName + ", accountType=" + this.accountType + ", loginType=" + this.loginType + ", loginTime=" + this.loginTime + ", realName=" + this.realName + ", identity=" + this.identity + ", needRealPerson=" + this.needRealPerson + ", hasMysUserInfo=" + this.hasMysUserInfo + ", userProfile=" + this.userProfile + ')';
    }

    public final void update(@D60.m java.lang.Boolean bool, @D60.m java.lang.String str, @D60.m com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity, @D60.m com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity) {
        if (bool != null) {
            this.needRealPerson = bool.booleanValue();
        }
        if (str != null) {
            this.loginTicket = str;
        }
        if (tokenEntity != null) {
            this.tokenStr = tokenEntity.getTokenStr();
            this.tokenType = tokenEntity.getTokenType();
        }
        if (userInfoEntity != null) {
            this.aid = java.lang.String.valueOf(userInfoEntity.getAid());
            this.mid = userInfoEntity.getMid();
            this.accountName = userInfoEntity.getAccountName();
            this.areaCode = userInfoEntity.getAreaCode();
            this.mobile = userInfoEntity.getMobile();
            this.safeAreaCode = userInfoEntity.getSafeAreaCode();
            this.safeMobile = userInfoEntity.getSafeMobile();
            this.email = userInfoEntity.getEmail();
            this.isEmailVerify = userInfoEntity.isEmailVerify() == 1;
            this.realName = userInfoEntity.getRealname();
            this.identity = userInfoEntity.getIdentityCode();
            this.loginTime = java.lang.System.currentTimeMillis();
        }
    }

    public Account(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4, @D60.m java.lang.String str5, @D60.m java.lang.String str6, @D60.m java.lang.String str7, @D60.m java.lang.String str8, boolean z, @D60.m java.lang.String str9, int i, @D60.m java.lang.String str10, @D60.m java.lang.String str11, int i2, int i3, long j, @D60.m java.lang.String str12, @D60.m java.lang.String str13, boolean z2, boolean z3, @D60.m java.lang.String str14) {
        this.aid = str;
        this.mid = str2;
        this.accountName = str3;
        this.areaCode = str4;
        this.mobile = str5;
        this.safeAreaCode = str6;
        this.safeMobile = str7;
        this.email = str8;
        this.isEmailVerify = z;
        this.tokenStr = str9;
        this.tokenType = i;
        this.loginTicket = str10;
        this.nickName = str11;
        this.accountType = i2;
        this.loginType = i3;
        this.loginTime = j;
        this.realName = str12;
        this.identity = str13;
        this.needRealPerson = z2;
        this.hasMysUserInfo = z3;
        this.userProfile = str14;
    }

    public /* synthetic */ Account(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7, java.lang.String str8, boolean z, java.lang.String str9, int i, java.lang.String str10, java.lang.String str11, int i2, int i3, long j, java.lang.String str12, java.lang.String str13, boolean z2, boolean z3, java.lang.String str14, int i4, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? "" : str3, (i4 & 8) != 0 ? "" : str4, (i4 & 16) != 0 ? "" : str5, (i4 & 32) != 0 ? "" : str6, (i4 & 64) != 0 ? "" : str7, (i4 & 128) != 0 ? "" : str8, (i4 & 256) != 0 ? false : z, (i4 & 512) != 0 ? "" : str9, (i4 & 1024) != 0 ? 0 : i, (i4 & 2048) != 0 ? "" : str10, (i4 & 4096) != 0 ? "" : str11, (i4 & 8192) != 0 ? com.mihoyo.platform.account.sdk.constant.AccountType.UN_KNOWN.getType() : i2, (i4 & 16384) != 0 ? com.mihoyo.platform.account.sdk.constant.LoginType.UN_KNOWN.getType() : i3, (i4 & 32768) != 0 ? 0L : j, (i4 & 65536) != 0 ? "" : str12, (i4 & 131072) != 0 ? "" : str13, (i4 & x60.c.s) != 0 ? false : z2, (i4 & 524288) != 0 ? false : z3, (i4 & 1048576) != 0 ? null : str14);
    }
}
