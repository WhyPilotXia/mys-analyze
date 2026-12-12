package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class SwitchConfig {

    @com.google.gson.annotations.SerializedName("account_appeal_entry")
    private final boolean hasAccountAppeal;

    @com.google.gson.annotations.SerializedName("password_reset_entry")
    private final boolean hasFindPassword;

    @com.google.gson.annotations.SerializedName("one_click_login")
    private final boolean hasOneKeyLogin;

    @com.google.gson.annotations.SerializedName("pwd_login_tab")
    private final boolean hasPwdLogin;

    @com.google.gson.annotations.SerializedName("sms_login_tab")
    private final boolean hasSmsLogin;

    public SwitchConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.hasAccountAppeal = z;
        this.hasOneKeyLogin = z2;
        this.hasSmsLogin = z3;
        this.hasPwdLogin = z4;
        this.hasFindPassword = z5;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.SwitchConfig copy$default(com.mihoyo.platform.account.sdk.entity.SwitchConfig switchConfig, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = switchConfig.hasAccountAppeal;
        }
        if ((i & 2) != 0) {
            z2 = switchConfig.hasOneKeyLogin;
        }
        boolean z6 = z2;
        if ((i & 4) != 0) {
            z3 = switchConfig.hasSmsLogin;
        }
        boolean z7 = z3;
        if ((i & 8) != 0) {
            z4 = switchConfig.hasPwdLogin;
        }
        boolean z8 = z4;
        if ((i & 16) != 0) {
            z5 = switchConfig.hasFindPassword;
        }
        return switchConfig.copy(z, z6, z7, z8, z5);
    }

    public final boolean component1() {
        return this.hasAccountAppeal;
    }

    public final boolean component2() {
        return this.hasOneKeyLogin;
    }

    public final boolean component3() {
        return this.hasSmsLogin;
    }

    public final boolean component4() {
        return this.hasPwdLogin;
    }

    public final boolean component5() {
        return this.hasFindPassword;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.SwitchConfig copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new com.mihoyo.platform.account.sdk.entity.SwitchConfig(z, z2, z3, z4, z5);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.SwitchConfig)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.SwitchConfig switchConfig = (com.mihoyo.platform.account.sdk.entity.SwitchConfig) obj;
        return this.hasAccountAppeal == switchConfig.hasAccountAppeal && this.hasOneKeyLogin == switchConfig.hasOneKeyLogin && this.hasSmsLogin == switchConfig.hasSmsLogin && this.hasPwdLogin == switchConfig.hasPwdLogin && this.hasFindPassword == switchConfig.hasFindPassword;
    }

    public final boolean getHasAccountAppeal() {
        return this.hasAccountAppeal;
    }

    public final boolean getHasFindPassword() {
        return this.hasFindPassword;
    }

    public final boolean getHasOneKeyLogin() {
        return this.hasOneKeyLogin;
    }

    public final boolean getHasPwdLogin() {
        return this.hasPwdLogin;
    }

    public final boolean getHasSmsLogin() {
        return this.hasSmsLogin;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    public int hashCode() {
        boolean z = this.hasAccountAppeal;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        ?? r2 = this.hasOneKeyLogin;
        int i2 = r2;
        if (r2 != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        ?? r22 = this.hasSmsLogin;
        int i4 = r22;
        if (r22 != 0) {
            i4 = 1;
        }
        int i5 = (i3 + i4) * 31;
        ?? r23 = this.hasPwdLogin;
        int i6 = r23;
        if (r23 != 0) {
            i6 = 1;
        }
        int i7 = (i5 + i6) * 31;
        boolean z2 = this.hasFindPassword;
        return i7 + (z2 ? 1 : z2 ? 1 : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "SwitchConfig(hasAccountAppeal=" + this.hasAccountAppeal + ", hasOneKeyLogin=" + this.hasOneKeyLogin + ", hasSmsLogin=" + this.hasSmsLogin + ", hasPwdLogin=" + this.hasPwdLogin + ", hasFindPassword=" + this.hasFindPassword + ')';
    }
}
