package com.mihoyo.platform.account.sdk.config;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CryptoConfig {

    @D60.m
    private final java.util.List<java.lang.String> disabledDeviceModels;
    private final int disabledVersionsBelow;
    private final boolean downgrade;

    public CryptoConfig(boolean z, int i, @D60.m java.util.List<java.lang.String> list) {
        this.downgrade = z;
        this.disabledVersionsBelow = i;
        this.disabledDeviceModels = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.mihoyo.platform.account.sdk.config.CryptoConfig copy$default(com.mihoyo.platform.account.sdk.config.CryptoConfig cryptoConfig, boolean z, int i, java.util.List list, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            z = cryptoConfig.downgrade;
        }
        if ((i2 & 2) != 0) {
            i = cryptoConfig.disabledVersionsBelow;
        }
        if ((i2 & 4) != 0) {
            list = cryptoConfig.disabledDeviceModels;
        }
        return cryptoConfig.copy(z, i, list);
    }

    public final boolean component1() {
        return this.downgrade;
    }

    public final int component2() {
        return this.disabledVersionsBelow;
    }

    @D60.m
    public final java.util.List<java.lang.String> component3() {
        return this.disabledDeviceModels;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.config.CryptoConfig copy(boolean z, int i, @D60.m java.util.List<java.lang.String> list) {
        return new com.mihoyo.platform.account.sdk.config.CryptoConfig(z, i, list);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.config.CryptoConfig)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.config.CryptoConfig cryptoConfig = (com.mihoyo.platform.account.sdk.config.CryptoConfig) obj;
        return this.downgrade == cryptoConfig.downgrade && this.disabledVersionsBelow == cryptoConfig.disabledVersionsBelow && kotlin.jvm.internal.K.g(this.disabledDeviceModels, cryptoConfig.disabledDeviceModels);
    }

    @D60.m
    public final java.util.List<java.lang.String> getDisabledDeviceModels() {
        return this.disabledDeviceModels;
    }

    public final int getDisabledVersionsBelow() {
        return this.disabledVersionsBelow;
    }

    public final boolean getDowngrade() {
        return this.downgrade;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z = this.downgrade;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iHashCode = ((r0 * 31) + java.lang.Integer.hashCode(this.disabledVersionsBelow)) * 31;
        java.util.List<java.lang.String> list = this.disabledDeviceModels;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @D60.l
    public java.lang.String toString() {
        return "CryptoConfig(downgrade=" + this.downgrade + ", disabledVersionsBelow=" + this.disabledVersionsBelow + ", disabledDeviceModels=" + this.disabledDeviceModels + ')';
    }
}
