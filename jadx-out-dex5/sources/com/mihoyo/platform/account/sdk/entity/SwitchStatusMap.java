package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class SwitchStatusMap {

    @com.google.gson.annotations.SerializedName("account_appeal_entry")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.EnableConfig accountAppealConfig;

    @com.google.gson.annotations.SerializedName("one_click_login")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.EnableConfig oneKeyLoginConfig;

    @com.google.gson.annotations.SerializedName("password_reset_entry")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.EnableConfig passwordResetConfig;

    @com.google.gson.annotations.SerializedName("pwd_login_tab")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.EnableConfig pwdLoginConfig;

    @com.google.gson.annotations.SerializedName("sms_login_tab")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.EnableConfig smsLoginConfig;

    public SwitchStatusMap(@D60.m com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig, @D60.m com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig2, @D60.m com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig3, @D60.m com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig4, @D60.m com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig5) {
        this.accountAppealConfig = enableConfig;
        this.oneKeyLoginConfig = enableConfig2;
        this.smsLoginConfig = enableConfig3;
        this.pwdLoginConfig = enableConfig4;
        this.passwordResetConfig = enableConfig5;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.SwitchStatusMap copy$default(com.mihoyo.platform.account.sdk.entity.SwitchStatusMap switchStatusMap, com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig, com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig2, com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig3, com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig4, com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig5, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            enableConfig = switchStatusMap.accountAppealConfig;
        }
        if ((i & 2) != 0) {
            enableConfig2 = switchStatusMap.oneKeyLoginConfig;
        }
        com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig6 = enableConfig2;
        if ((i & 4) != 0) {
            enableConfig3 = switchStatusMap.smsLoginConfig;
        }
        com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig7 = enableConfig3;
        if ((i & 8) != 0) {
            enableConfig4 = switchStatusMap.pwdLoginConfig;
        }
        com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig8 = enableConfig4;
        if ((i & 16) != 0) {
            enableConfig5 = switchStatusMap.passwordResetConfig;
        }
        return switchStatusMap.copy(enableConfig, enableConfig6, enableConfig7, enableConfig8, enableConfig5);
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.EnableConfig component1() {
        return this.accountAppealConfig;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.EnableConfig component2() {
        return this.oneKeyLoginConfig;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.EnableConfig component3() {
        return this.smsLoginConfig;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.EnableConfig component4() {
        return this.pwdLoginConfig;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.EnableConfig component5() {
        return this.passwordResetConfig;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.SwitchStatusMap copy(@D60.m com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig, @D60.m com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig2, @D60.m com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig3, @D60.m com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig4, @D60.m com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig5) {
        return new com.mihoyo.platform.account.sdk.entity.SwitchStatusMap(enableConfig, enableConfig2, enableConfig3, enableConfig4, enableConfig5);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.SwitchStatusMap)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.SwitchStatusMap switchStatusMap = (com.mihoyo.platform.account.sdk.entity.SwitchStatusMap) obj;
        return kotlin.jvm.internal.K.g(this.accountAppealConfig, switchStatusMap.accountAppealConfig) && kotlin.jvm.internal.K.g(this.oneKeyLoginConfig, switchStatusMap.oneKeyLoginConfig) && kotlin.jvm.internal.K.g(this.smsLoginConfig, switchStatusMap.smsLoginConfig) && kotlin.jvm.internal.K.g(this.pwdLoginConfig, switchStatusMap.pwdLoginConfig) && kotlin.jvm.internal.K.g(this.passwordResetConfig, switchStatusMap.passwordResetConfig);
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.EnableConfig getAccountAppealConfig() {
        return this.accountAppealConfig;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.EnableConfig getOneKeyLoginConfig() {
        return this.oneKeyLoginConfig;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.EnableConfig getPasswordResetConfig() {
        return this.passwordResetConfig;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.EnableConfig getPwdLoginConfig() {
        return this.pwdLoginConfig;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.EnableConfig getSmsLoginConfig() {
        return this.smsLoginConfig;
    }

    public int hashCode() {
        com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig = this.accountAppealConfig;
        int iHashCode = (enableConfig == null ? 0 : enableConfig.hashCode()) * 31;
        com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig2 = this.oneKeyLoginConfig;
        int iHashCode2 = (iHashCode + (enableConfig2 == null ? 0 : enableConfig2.hashCode())) * 31;
        com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig3 = this.smsLoginConfig;
        int iHashCode3 = (iHashCode2 + (enableConfig3 == null ? 0 : enableConfig3.hashCode())) * 31;
        com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig4 = this.pwdLoginConfig;
        int iHashCode4 = (iHashCode3 + (enableConfig4 == null ? 0 : enableConfig4.hashCode())) * 31;
        com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig5 = this.passwordResetConfig;
        return iHashCode4 + (enableConfig5 != null ? enableConfig5.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "SwitchStatusMap(accountAppealConfig=" + this.accountAppealConfig + ", oneKeyLoginConfig=" + this.oneKeyLoginConfig + ", smsLoginConfig=" + this.smsLoginConfig + ", pwdLoginConfig=" + this.pwdLoginConfig + ", passwordResetConfig=" + this.passwordResetConfig + ')';
    }
}
