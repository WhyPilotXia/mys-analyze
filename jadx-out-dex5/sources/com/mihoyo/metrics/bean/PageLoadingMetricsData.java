package com.mihoyo.metrics.bean;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PageLoadingMetricsData {
    private final boolean isSuccess;

    @D60.m
    private final java.lang.String page;

    @D60.l
    private final java.lang.String platform;
    private final boolean preloadOnly;

    public PageLoadingMetricsData() {
        this(null, false, null, false, 15, null);
    }

    public static /* synthetic */ com.mihoyo.metrics.bean.PageLoadingMetricsData copy$default(com.mihoyo.metrics.bean.PageLoadingMetricsData pageLoadingMetricsData, java.lang.String str, boolean z, java.lang.String str2, boolean z2, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = pageLoadingMetricsData.page;
        }
        if ((i & 2) != 0) {
            z = pageLoadingMetricsData.isSuccess;
        }
        if ((i & 4) != 0) {
            str2 = pageLoadingMetricsData.platform;
        }
        if ((i & 8) != 0) {
            z2 = pageLoadingMetricsData.preloadOnly;
        }
        return pageLoadingMetricsData.copy(str, z, str2, z2);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.page;
    }

    public final boolean component2() {
        return this.isSuccess;
    }

    @D60.l
    public final java.lang.String component3() {
        return this.platform;
    }

    public final boolean component4() {
        return this.preloadOnly;
    }

    @D60.l
    public final com.mihoyo.metrics.bean.PageLoadingMetricsData copy(@D60.m java.lang.String str, boolean z, @D60.l java.lang.String str2, boolean z2) {
        kotlin.jvm.internal.K.p(str2, "platform");
        return new com.mihoyo.metrics.bean.PageLoadingMetricsData(str, z, str2, z2);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.metrics.bean.PageLoadingMetricsData)) {
            return false;
        }
        com.mihoyo.metrics.bean.PageLoadingMetricsData pageLoadingMetricsData = (com.mihoyo.metrics.bean.PageLoadingMetricsData) obj;
        return kotlin.jvm.internal.K.g(this.page, pageLoadingMetricsData.page) && this.isSuccess == pageLoadingMetricsData.isSuccess && kotlin.jvm.internal.K.g(this.platform, pageLoadingMetricsData.platform) && this.preloadOnly == pageLoadingMetricsData.preloadOnly;
    }

    @D60.m
    public final java.lang.String getPage() {
        return this.page;
    }

    @D60.l
    public final java.lang.String getPlatform() {
        return this.platform;
    }

    public final boolean getPreloadOnly() {
        return this.preloadOnly;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        java.lang.String str = this.page;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z = this.isSuccess;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iHashCode2 = (((iHashCode + i) * 31) + this.platform.hashCode()) * 31;
        boolean z2 = this.preloadOnly;
        return iHashCode2 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    @D60.l
    public java.lang.String toString() {
        return "PageLoadingMetricsData(page=" + this.page + ", isSuccess=" + this.isSuccess + ", platform=" + this.platform + ", preloadOnly=" + this.preloadOnly + ')';
    }

    public PageLoadingMetricsData(@D60.m java.lang.String str, boolean z, @D60.l java.lang.String str2, boolean z2) {
        kotlin.jvm.internal.K.p(str2, "platform");
        this.page = str;
        this.isSuccess = z;
        this.platform = str2;
        this.preloadOnly = z2;
    }

    public /* synthetic */ PageLoadingMetricsData(java.lang.String str, boolean z, java.lang.String str2, boolean z2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? com.mihoyo.metrics.bean.PlatformConstant.NATIVE : str2, (i & 8) != 0 ? false : z2);
    }
}
