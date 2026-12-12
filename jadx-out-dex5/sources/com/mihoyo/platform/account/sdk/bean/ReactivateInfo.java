package com.mihoyo.platform.account.sdk.bean;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ReactivateInfo {
    private int accountType;

    @D60.m
    private com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity;
    private int loginType;

    @D60.m
    private java.lang.String nickName;

    public ReactivateInfo(int i, int i2, @D60.m java.lang.String str, @D60.m com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity) {
        this.loginType = i;
        this.accountType = i2;
        this.nickName = str;
        this.loginEntity = loginEntity;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.bean.ReactivateInfo copy$default(com.mihoyo.platform.account.sdk.bean.ReactivateInfo reactivateInfo, int i, int i2, java.lang.String str, com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity, int i3, java.lang.Object obj) {
        if ((i3 & 1) != 0) {
            i = reactivateInfo.loginType;
        }
        if ((i3 & 2) != 0) {
            i2 = reactivateInfo.accountType;
        }
        if ((i3 & 4) != 0) {
            str = reactivateInfo.nickName;
        }
        if ((i3 & 8) != 0) {
            loginEntity = reactivateInfo.loginEntity;
        }
        return reactivateInfo.copy(i, i2, str, loginEntity);
    }

    public final int component1() {
        return this.loginType;
    }

    public final int component2() {
        return this.accountType;
    }

    @D60.m
    public final java.lang.String component3() {
        return this.nickName;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.LoginEntity component4() {
        return this.loginEntity;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.bean.ReactivateInfo copy(int i, int i2, @D60.m java.lang.String str, @D60.m com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity) {
        return new com.mihoyo.platform.account.sdk.bean.ReactivateInfo(i, i2, str, loginEntity);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.bean.ReactivateInfo)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.bean.ReactivateInfo reactivateInfo = (com.mihoyo.platform.account.sdk.bean.ReactivateInfo) obj;
        return this.loginType == reactivateInfo.loginType && this.accountType == reactivateInfo.accountType && kotlin.jvm.internal.K.g(this.nickName, reactivateInfo.nickName) && kotlin.jvm.internal.K.g(this.loginEntity, reactivateInfo.loginEntity);
    }

    public final int getAccountType() {
        return this.accountType;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.LoginEntity getLoginEntity() {
        return this.loginEntity;
    }

    public final int getLoginType() {
        return this.loginType;
    }

    @D60.m
    public final java.lang.String getNickName() {
        return this.nickName;
    }

    public int hashCode() {
        int iHashCode = ((java.lang.Integer.hashCode(this.loginType) * 31) + java.lang.Integer.hashCode(this.accountType)) * 31;
        java.lang.String str = this.nickName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity = this.loginEntity;
        return iHashCode2 + (loginEntity != null ? loginEntity.hashCode() : 0);
    }

    public final void setAccountType(int i) {
        this.accountType = i;
    }

    public final void setLoginEntity(@D60.m com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity) {
        this.loginEntity = loginEntity;
    }

    public final void setLoginType(int i) {
        this.loginType = i;
    }

    public final void setNickName(@D60.m java.lang.String str) {
        this.nickName = str;
    }

    @D60.l
    public java.lang.String toString() {
        return "ReactivateInfo(loginType=" + this.loginType + ", accountType=" + this.accountType + ", nickName=" + this.nickName + ", loginEntity=" + this.loginEntity + ')';
    }
}
