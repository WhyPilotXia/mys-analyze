package com.mihoyo.reactlibrary.bean;

@androidx.annotation.Keep
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MHYDownLoadCostInfo {
    private long downloadCost;
    private long extractCost;
    private long totalCost;

    public MHYDownLoadCostInfo() {
        this(0L, 0L, 0L, 7, null);
    }

    public static /* synthetic */ com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo copy$default(com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo mHYDownLoadCostInfo, long j, long j2, long j3, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            j = mHYDownLoadCostInfo.downloadCost;
        }
        long j4 = j;
        if ((i & 2) != 0) {
            j2 = mHYDownLoadCostInfo.extractCost;
        }
        long j5 = j2;
        if ((i & 4) != 0) {
            j3 = mHYDownLoadCostInfo.totalCost;
        }
        return mHYDownLoadCostInfo.copy(j4, j5, j3);
    }

    public final long component1() {
        return this.downloadCost;
    }

    public final long component2() {
        return this.extractCost;
    }

    public final long component3() {
        return this.totalCost;
    }

    @D60.l
    public final com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo copy(long j, long j2, long j3) {
        return new com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo(j, j2, j3);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo)) {
            return false;
        }
        com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo mHYDownLoadCostInfo = (com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo) obj;
        return this.downloadCost == mHYDownLoadCostInfo.downloadCost && this.extractCost == mHYDownLoadCostInfo.extractCost && this.totalCost == mHYDownLoadCostInfo.totalCost;
    }

    public final long getDownloadCost() {
        return this.downloadCost;
    }

    public final long getExtractCost() {
        return this.extractCost;
    }

    public final long getTotalCost() {
        return this.totalCost;
    }

    public int hashCode() {
        return (((java.lang.Long.hashCode(this.downloadCost) * 31) + java.lang.Long.hashCode(this.extractCost)) * 31) + java.lang.Long.hashCode(this.totalCost);
    }

    public final void setDownloadCost(long j) {
        this.downloadCost = j;
    }

    public final void setExtractCost(long j) {
        this.extractCost = j;
    }

    public final void setTotalCost(long j) {
        this.totalCost = j;
    }

    @D60.l
    public java.lang.String toString() {
        return "MHYDownLoadCostInfo(downloadCost=" + this.downloadCost + ", extractCost=" + this.extractCost + ", totalCost=" + this.totalCost + ")";
    }

    public MHYDownLoadCostInfo(long j, long j2, long j3) {
        this.downloadCost = j;
        this.extractCost = j2;
        this.totalCost = j3;
    }

    public /* synthetic */ MHYDownLoadCostInfo(long j, long j2, long j3, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? -1L : j, (i & 2) != 0 ? -1L : j2, (i & 4) != 0 ? -1L : j3);
    }
}
