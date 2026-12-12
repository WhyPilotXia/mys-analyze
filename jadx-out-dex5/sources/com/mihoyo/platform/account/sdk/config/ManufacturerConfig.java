package com.mihoyo.platform.account.sdk.config;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ManufacturerConfig {

    @D60.m
    private final java.util.List<java.lang.String> disabledVersions;

    @D60.l
    private final java.lang.String manufacturer;
    private final int timeout;

    public ManufacturerConfig(@D60.l java.lang.String str, int i, @D60.m java.util.List<java.lang.String> list) {
        kotlin.jvm.internal.K.p(str, "manufacturer");
        this.manufacturer = str;
        this.timeout = i;
        this.disabledVersions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.mihoyo.platform.account.sdk.config.ManufacturerConfig copy$default(com.mihoyo.platform.account.sdk.config.ManufacturerConfig manufacturerConfig, java.lang.String str, int i, java.util.List list, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            str = manufacturerConfig.manufacturer;
        }
        if ((i2 & 2) != 0) {
            i = manufacturerConfig.timeout;
        }
        if ((i2 & 4) != 0) {
            list = manufacturerConfig.disabledVersions;
        }
        return manufacturerConfig.copy(str, i, list);
    }

    @D60.l
    public final java.lang.String component1() {
        return this.manufacturer;
    }

    public final int component2() {
        return this.timeout;
    }

    @D60.m
    public final java.util.List<java.lang.String> component3() {
        return this.disabledVersions;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.config.ManufacturerConfig copy(@D60.l java.lang.String str, int i, @D60.m java.util.List<java.lang.String> list) {
        kotlin.jvm.internal.K.p(str, "manufacturer");
        return new com.mihoyo.platform.account.sdk.config.ManufacturerConfig(str, i, list);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.config.ManufacturerConfig)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.config.ManufacturerConfig manufacturerConfig = (com.mihoyo.platform.account.sdk.config.ManufacturerConfig) obj;
        return kotlin.jvm.internal.K.g(this.manufacturer, manufacturerConfig.manufacturer) && this.timeout == manufacturerConfig.timeout && kotlin.jvm.internal.K.g(this.disabledVersions, manufacturerConfig.disabledVersions);
    }

    @D60.m
    public final java.util.List<java.lang.String> getDisabledVersions() {
        return this.disabledVersions;
    }

    @D60.l
    public final java.lang.String getManufacturer() {
        return this.manufacturer;
    }

    public final int getTimeout() {
        return this.timeout;
    }

    public int hashCode() {
        int iHashCode = ((this.manufacturer.hashCode() * 31) + java.lang.Integer.hashCode(this.timeout)) * 31;
        java.util.List<java.lang.String> list = this.disabledVersions;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @D60.l
    public java.lang.String toString() {
        return "ManufacturerConfig(manufacturer=" + this.manufacturer + ", timeout=" + this.timeout + ", disabledVersions=" + this.disabledVersions + ')';
    }
}
