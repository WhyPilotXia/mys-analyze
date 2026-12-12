package com.mihoyo.metrics.bean;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ListLoadMoreMetricsData {
    private final int dataCount;
    private final boolean isSuccess;

    @D60.m
    private final java.lang.String page;

    public ListLoadMoreMetricsData() {
        this(0, null, false, 7, null);
    }

    public static /* synthetic */ com.mihoyo.metrics.bean.ListLoadMoreMetricsData copy$default(com.mihoyo.metrics.bean.ListLoadMoreMetricsData listLoadMoreMetricsData, int i, java.lang.String str, boolean z, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = listLoadMoreMetricsData.dataCount;
        }
        if ((i2 & 2) != 0) {
            str = listLoadMoreMetricsData.page;
        }
        if ((i2 & 4) != 0) {
            z = listLoadMoreMetricsData.isSuccess;
        }
        return listLoadMoreMetricsData.copy(i, str, z);
    }

    public final int component1() {
        return this.dataCount;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.page;
    }

    public final boolean component3() {
        return this.isSuccess;
    }

    @D60.l
    public final com.mihoyo.metrics.bean.ListLoadMoreMetricsData copy(int i, @D60.m java.lang.String str, boolean z) {
        return new com.mihoyo.metrics.bean.ListLoadMoreMetricsData(i, str, z);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.metrics.bean.ListLoadMoreMetricsData)) {
            return false;
        }
        com.mihoyo.metrics.bean.ListLoadMoreMetricsData listLoadMoreMetricsData = (com.mihoyo.metrics.bean.ListLoadMoreMetricsData) obj;
        return this.dataCount == listLoadMoreMetricsData.dataCount && kotlin.jvm.internal.K.g(this.page, listLoadMoreMetricsData.page) && this.isSuccess == listLoadMoreMetricsData.isSuccess;
    }

    public final int getDataCount() {
        return this.dataCount;
    }

    @D60.m
    public final java.lang.String getPage() {
        return this.page;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = java.lang.Integer.hashCode(this.dataCount) * 31;
        java.lang.String str = this.page;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z = this.isSuccess;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode2 + i;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    @D60.l
    public java.lang.String toString() {
        return "ListLoadMoreMetricsData(dataCount=" + this.dataCount + ", page=" + this.page + ", isSuccess=" + this.isSuccess + ')';
    }

    public ListLoadMoreMetricsData(int i, @D60.m java.lang.String str, boolean z) {
        this.dataCount = i;
        this.page = str;
        this.isSuccess = z;
    }

    public /* synthetic */ ListLoadMoreMetricsData(int i, java.lang.String str, boolean z, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? false : z);
    }
}
