package com.mihoyo.metrics.bean;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ImageLoadVisiableData {
    private long exposureEndTime;
    private long exposureStartTime;

    public ImageLoadVisiableData() {
        this(0L, 0L, 3, null);
    }

    public static /* synthetic */ com.mihoyo.metrics.bean.ImageLoadVisiableData copy$default(com.mihoyo.metrics.bean.ImageLoadVisiableData imageLoadVisiableData, long j, long j2, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            j = imageLoadVisiableData.exposureStartTime;
        }
        if ((i & 2) != 0) {
            j2 = imageLoadVisiableData.exposureEndTime;
        }
        return imageLoadVisiableData.copy(j, j2);
    }

    public final long component1() {
        return this.exposureStartTime;
    }

    public final long component2() {
        return this.exposureEndTime;
    }

    @D60.l
    public final com.mihoyo.metrics.bean.ImageLoadVisiableData copy(long j, long j2) {
        return new com.mihoyo.metrics.bean.ImageLoadVisiableData(j, j2);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.metrics.bean.ImageLoadVisiableData)) {
            return false;
        }
        com.mihoyo.metrics.bean.ImageLoadVisiableData imageLoadVisiableData = (com.mihoyo.metrics.bean.ImageLoadVisiableData) obj;
        return this.exposureStartTime == imageLoadVisiableData.exposureStartTime && this.exposureEndTime == imageLoadVisiableData.exposureEndTime;
    }

    public final long getExposureEndTime() {
        return this.exposureEndTime;
    }

    public final long getExposureStartTime() {
        return this.exposureStartTime;
    }

    public int hashCode() {
        return (java.lang.Long.hashCode(this.exposureStartTime) * 31) + java.lang.Long.hashCode(this.exposureEndTime);
    }

    public final void setExposureEndTime(long j) {
        this.exposureEndTime = j;
    }

    public final void setExposureStartTime(long j) {
        this.exposureStartTime = j;
    }

    @D60.l
    public java.lang.String toString() {
        return "ImageLoadVisiableData(exposureStartTime=" + this.exposureStartTime + ", exposureEndTime=" + this.exposureEndTime + ')';
    }

    public ImageLoadVisiableData(long j, long j2) {
        this.exposureStartTime = j;
        this.exposureEndTime = j2;
    }

    public /* synthetic */ ImageLoadVisiableData(long j, long j2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2);
    }
}
