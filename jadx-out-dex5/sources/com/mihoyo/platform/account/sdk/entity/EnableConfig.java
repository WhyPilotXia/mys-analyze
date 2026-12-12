package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class EnableConfig {

    @com.google.gson.annotations.SerializedName("disabled_versions")
    @D60.m
    private final java.util.List<java.lang.String> disabledVersions;

    @com.google.gson.annotations.SerializedName("enabled")
    private final boolean enable;

    public EnableConfig(boolean z, @D60.m java.util.List<java.lang.String> list) {
        this.enable = z;
        this.disabledVersions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.EnableConfig copy$default(com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig, boolean z, java.util.List list, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = enableConfig.enable;
        }
        if ((i & 2) != 0) {
            list = enableConfig.disabledVersions;
        }
        return enableConfig.copy(z, list);
    }

    public final boolean component1() {
        return this.enable;
    }

    @D60.m
    public final java.util.List<java.lang.String> component2() {
        return this.disabledVersions;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.EnableConfig copy(boolean z, @D60.m java.util.List<java.lang.String> list) {
        return new com.mihoyo.platform.account.sdk.entity.EnableConfig(z, list);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.EnableConfig)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.EnableConfig enableConfig = (com.mihoyo.platform.account.sdk.entity.EnableConfig) obj;
        return this.enable == enableConfig.enable && kotlin.jvm.internal.K.g(this.disabledVersions, enableConfig.disabledVersions);
    }

    @D60.m
    public final java.util.List<java.lang.String> getDisabledVersions() {
        return this.disabledVersions;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.enable;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        java.util.List<java.lang.String> list = this.disabledVersions;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final boolean isEnable(@D60.l java.lang.String str) {
        java.util.List<java.lang.String> list;
        kotlin.jvm.internal.K.p(str, "appVersion");
        return (!this.enable || (list = this.disabledVersions) == null || list.contains(str)) ? false : true;
    }

    @D60.l
    public java.lang.String toString() {
        return "EnableConfig(enable=" + this.enable + ", disabledVersions=" + this.disabledVersions + ')';
    }
}
