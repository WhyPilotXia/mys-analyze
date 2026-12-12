package com.mihoyo.platform.account.sdk.config;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class H5logConfig {

    @D60.m
    private final java.util.List<java.lang.Integer> disableStatusCode;
    private final boolean disabled;

    @D60.m
    private final java.util.List<java.lang.String> disabledModules;

    @D60.m
    private final java.util.List<java.lang.String> disabledUrlPaths;

    public H5logConfig(@D60.m java.util.List<java.lang.String> list, @D60.m java.util.List<java.lang.Integer> list2, boolean z, @D60.m java.util.List<java.lang.String> list3) {
        this.disabledUrlPaths = list;
        this.disableStatusCode = list2;
        this.disabled = z;
        this.disabledModules = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.mihoyo.platform.account.sdk.config.H5logConfig copy$default(com.mihoyo.platform.account.sdk.config.H5logConfig h5logConfig, java.util.List list, java.util.List list2, boolean z, java.util.List list3, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            list = h5logConfig.disabledUrlPaths;
        }
        if ((i & 2) != 0) {
            list2 = h5logConfig.disableStatusCode;
        }
        if ((i & 4) != 0) {
            z = h5logConfig.disabled;
        }
        if ((i & 8) != 0) {
            list3 = h5logConfig.disabledModules;
        }
        return h5logConfig.copy(list, list2, z, list3);
    }

    @D60.m
    public final java.util.List<java.lang.String> component1() {
        return this.disabledUrlPaths;
    }

    @D60.m
    public final java.util.List<java.lang.Integer> component2() {
        return this.disableStatusCode;
    }

    public final boolean component3() {
        return this.disabled;
    }

    @D60.m
    public final java.util.List<java.lang.String> component4() {
        return this.disabledModules;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.config.H5logConfig copy(@D60.m java.util.List<java.lang.String> list, @D60.m java.util.List<java.lang.Integer> list2, boolean z, @D60.m java.util.List<java.lang.String> list3) {
        return new com.mihoyo.platform.account.sdk.config.H5logConfig(list, list2, z, list3);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.config.H5logConfig)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.config.H5logConfig h5logConfig = (com.mihoyo.platform.account.sdk.config.H5logConfig) obj;
        return kotlin.jvm.internal.K.g(this.disabledUrlPaths, h5logConfig.disabledUrlPaths) && kotlin.jvm.internal.K.g(this.disableStatusCode, h5logConfig.disableStatusCode) && this.disabled == h5logConfig.disabled && kotlin.jvm.internal.K.g(this.disabledModules, h5logConfig.disabledModules);
    }

    @D60.m
    public final java.util.List<java.lang.Integer> getDisableStatusCode() {
        return this.disableStatusCode;
    }

    public final boolean getDisabled() {
        return this.disabled;
    }

    @D60.m
    public final java.util.List<java.lang.String> getDisabledModules() {
        return this.disabledModules;
    }

    @D60.m
    public final java.util.List<java.lang.String> getDisabledUrlPaths() {
        return this.disabledUrlPaths;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        java.util.List<java.lang.String> list = this.disabledUrlPaths;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        java.util.List<java.lang.Integer> list2 = this.disableStatusCode;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        boolean z = this.disabled;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode2 + i) * 31;
        java.util.List<java.lang.String> list3 = this.disabledModules;
        return i2 + (list3 != null ? list3.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "H5logConfig(disabledUrlPaths=" + this.disabledUrlPaths + ", disableStatusCode=" + this.disableStatusCode + ", disabled=" + this.disabled + ", disabledModules=" + this.disabledModules + ')';
    }
}
