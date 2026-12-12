package com.mihoyo.platform.account.sdk.config;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteBoxConfig {

    @com.google.gson.annotations.SerializedName("cryptoConfig")
    @D60.m
    private final com.mihoyo.platform.account.sdk.config.CryptoConfig cryptoConfig;

    @com.google.gson.annotations.SerializedName("disabledOperators")
    @D60.m
    private final java.util.List<java.lang.String> disabledOperators;

    @com.google.gson.annotations.SerializedName("getPhoneBlackList")
    @D60.m
    private final com.mihoyo.platform.account.sdk.config.BlackListConfig getPhoneBlackList;

    @com.google.gson.annotations.SerializedName("kibana")
    @D60.m
    private final com.mihoyo.platform.account.sdk.config.H5logConfig h5logConfig;

    @com.google.gson.annotations.SerializedName("scanGameBizs")
    @D60.m
    private final java.util.List<java.lang.String> scanGameBizs;

    public PorteBoxConfig(@D60.m com.mihoyo.platform.account.sdk.config.H5logConfig h5logConfig, @D60.m com.mihoyo.platform.account.sdk.config.BlackListConfig blackListConfig, @D60.m java.util.List<java.lang.String> list, @D60.m java.util.List<java.lang.String> list2, @D60.m com.mihoyo.platform.account.sdk.config.CryptoConfig cryptoConfig) {
        this.h5logConfig = h5logConfig;
        this.getPhoneBlackList = blackListConfig;
        this.disabledOperators = list;
        this.scanGameBizs = list2;
        this.cryptoConfig = cryptoConfig;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.config.PorteBoxConfig copy$default(com.mihoyo.platform.account.sdk.config.PorteBoxConfig porteBoxConfig, com.mihoyo.platform.account.sdk.config.H5logConfig h5logConfig, com.mihoyo.platform.account.sdk.config.BlackListConfig blackListConfig, java.util.List list, java.util.List list2, com.mihoyo.platform.account.sdk.config.CryptoConfig cryptoConfig, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            h5logConfig = porteBoxConfig.h5logConfig;
        }
        if ((i & 2) != 0) {
            blackListConfig = porteBoxConfig.getPhoneBlackList;
        }
        com.mihoyo.platform.account.sdk.config.BlackListConfig blackListConfig2 = blackListConfig;
        if ((i & 4) != 0) {
            list = porteBoxConfig.disabledOperators;
        }
        java.util.List list3 = list;
        if ((i & 8) != 0) {
            list2 = porteBoxConfig.scanGameBizs;
        }
        java.util.List list4 = list2;
        if ((i & 16) != 0) {
            cryptoConfig = porteBoxConfig.cryptoConfig;
        }
        return porteBoxConfig.copy(h5logConfig, blackListConfig2, list3, list4, cryptoConfig);
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.config.H5logConfig component1() {
        return this.h5logConfig;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.config.BlackListConfig component2() {
        return this.getPhoneBlackList;
    }

    @D60.m
    public final java.util.List<java.lang.String> component3() {
        return this.disabledOperators;
    }

    @D60.m
    public final java.util.List<java.lang.String> component4() {
        return this.scanGameBizs;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.config.CryptoConfig component5() {
        return this.cryptoConfig;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.config.PorteBoxConfig copy(@D60.m com.mihoyo.platform.account.sdk.config.H5logConfig h5logConfig, @D60.m com.mihoyo.platform.account.sdk.config.BlackListConfig blackListConfig, @D60.m java.util.List<java.lang.String> list, @D60.m java.util.List<java.lang.String> list2, @D60.m com.mihoyo.platform.account.sdk.config.CryptoConfig cryptoConfig) {
        return new com.mihoyo.platform.account.sdk.config.PorteBoxConfig(h5logConfig, blackListConfig, list, list2, cryptoConfig);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.config.PorteBoxConfig)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.config.PorteBoxConfig porteBoxConfig = (com.mihoyo.platform.account.sdk.config.PorteBoxConfig) obj;
        return kotlin.jvm.internal.K.g(this.h5logConfig, porteBoxConfig.h5logConfig) && kotlin.jvm.internal.K.g(this.getPhoneBlackList, porteBoxConfig.getPhoneBlackList) && kotlin.jvm.internal.K.g(this.disabledOperators, porteBoxConfig.disabledOperators) && kotlin.jvm.internal.K.g(this.scanGameBizs, porteBoxConfig.scanGameBizs) && kotlin.jvm.internal.K.g(this.cryptoConfig, porteBoxConfig.cryptoConfig);
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.config.CryptoConfig getCryptoConfig() {
        return this.cryptoConfig;
    }

    @D60.m
    public final java.util.List<java.lang.String> getDisabledOperators() {
        return this.disabledOperators;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.config.BlackListConfig getGetPhoneBlackList() {
        return this.getPhoneBlackList;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.config.H5logConfig getH5logConfig() {
        return this.h5logConfig;
    }

    @D60.m
    public final java.util.List<java.lang.String> getScanGameBizs() {
        return this.scanGameBizs;
    }

    public int hashCode() {
        com.mihoyo.platform.account.sdk.config.H5logConfig h5logConfig = this.h5logConfig;
        int iHashCode = (h5logConfig == null ? 0 : h5logConfig.hashCode()) * 31;
        com.mihoyo.platform.account.sdk.config.BlackListConfig blackListConfig = this.getPhoneBlackList;
        int iHashCode2 = (iHashCode + (blackListConfig == null ? 0 : blackListConfig.hashCode())) * 31;
        java.util.List<java.lang.String> list = this.disabledOperators;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        java.util.List<java.lang.String> list2 = this.scanGameBizs;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        com.mihoyo.platform.account.sdk.config.CryptoConfig cryptoConfig = this.cryptoConfig;
        return iHashCode4 + (cryptoConfig != null ? cryptoConfig.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "PorteBoxConfig(h5logConfig=" + this.h5logConfig + ", getPhoneBlackList=" + this.getPhoneBlackList + ", disabledOperators=" + this.disabledOperators + ", scanGameBizs=" + this.scanGameBizs + ", cryptoConfig=" + this.cryptoConfig + ')';
    }
}
