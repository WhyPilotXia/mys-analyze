package com.mihoyo.platform.account.sdk.config;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class BlackListConfig {

    @D60.m
    private final java.util.List<com.mihoyo.platform.account.sdk.config.ManufacturerConfig> disabledManufacturer;

    public BlackListConfig(@D60.m java.util.List<com.mihoyo.platform.account.sdk.config.ManufacturerConfig> list) {
        this.disabledManufacturer = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.mihoyo.platform.account.sdk.config.BlackListConfig copy$default(com.mihoyo.platform.account.sdk.config.BlackListConfig blackListConfig, java.util.List list, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            list = blackListConfig.disabledManufacturer;
        }
        return blackListConfig.copy(list);
    }

    @D60.m
    public final java.util.List<com.mihoyo.platform.account.sdk.config.ManufacturerConfig> component1() {
        return this.disabledManufacturer;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.config.BlackListConfig copy(@D60.m java.util.List<com.mihoyo.platform.account.sdk.config.ManufacturerConfig> list) {
        return new com.mihoyo.platform.account.sdk.config.BlackListConfig(list);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof com.mihoyo.platform.account.sdk.config.BlackListConfig) && kotlin.jvm.internal.K.g(this.disabledManufacturer, ((com.mihoyo.platform.account.sdk.config.BlackListConfig) obj).disabledManufacturer);
    }

    @D60.m
    public final java.util.List<com.mihoyo.platform.account.sdk.config.ManufacturerConfig> getDisabledManufacturer() {
        return this.disabledManufacturer;
    }

    public int hashCode() {
        java.util.List<com.mihoyo.platform.account.sdk.config.ManufacturerConfig> list = this.disabledManufacturer;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "BlackListConfig(disabledManufacturer=" + this.disabledManufacturer + ')';
    }
}
