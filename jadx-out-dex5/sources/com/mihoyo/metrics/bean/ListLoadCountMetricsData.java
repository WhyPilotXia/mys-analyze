package com.mihoyo.metrics.bean;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ListLoadCountMetricsData {
    private final int dataCount;
    private final boolean isSuccess;

    @D60.m
    private final java.lang.String page;

    public ListLoadCountMetricsData(int i, boolean z, @D60.m java.lang.String str) {
        this.dataCount = i;
        this.isSuccess = z;
        this.page = str;
    }

    public static /* synthetic */ com.mihoyo.metrics.bean.ListLoadCountMetricsData copy$default(com.mihoyo.metrics.bean.ListLoadCountMetricsData listLoadCountMetricsData, int i, boolean z, java.lang.String str, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = listLoadCountMetricsData.dataCount;
        }
        if ((i2 & 2) != 0) {
            z = listLoadCountMetricsData.isSuccess;
        }
        if ((i2 & 4) != 0) {
            str = listLoadCountMetricsData.page;
        }
        return listLoadCountMetricsData.copy(i, z, str);
    }

    public final int component1() {
        return this.dataCount;
    }

    public final boolean component2() {
        return this.isSuccess;
    }

    @D60.m
    public final java.lang.String component3() {
        return this.page;
    }

    @D60.l
    public final com.mihoyo.metrics.bean.ListLoadCountMetricsData copy(int i, boolean z, @D60.m java.lang.String str) {
        return new com.mihoyo.metrics.bean.ListLoadCountMetricsData(i, z, str);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.metrics.bean.ListLoadCountMetricsData)) {
            return false;
        }
        com.mihoyo.metrics.bean.ListLoadCountMetricsData listLoadCountMetricsData = (com.mihoyo.metrics.bean.ListLoadCountMetricsData) obj;
        return this.dataCount == listLoadCountMetricsData.dataCount && this.isSuccess == listLoadCountMetricsData.isSuccess && kotlin.jvm.internal.K.g(this.page, listLoadCountMetricsData.page);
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
        boolean z = this.isSuccess;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        java.lang.String str = this.page;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    @D60.l
    public java.lang.String toString() {
        return "ListLoadCountMetricsData(dataCount=" + this.dataCount + ", isSuccess=" + this.isSuccess + ", page=" + this.page + ')';
    }

    public /* synthetic */ ListLoadCountMetricsData(int i, boolean z, java.lang.String str, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i, z, (i2 & 4) != 0 ? "" : str);
    }
}
