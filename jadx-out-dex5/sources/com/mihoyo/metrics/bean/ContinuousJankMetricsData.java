package com.mihoyo.metrics.bean;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ContinuousJankMetricsData {
    private final int continuousConfigVersion;
    private final long continuousJankDuration;
    private final boolean isScrolling;
    private final long jankFrameCount;
    private final long maxJankFramesDuration;

    @D60.m
    private final java.lang.String page;

    @D60.l
    private final java.lang.String platform;
    private final long sessionEndTime;
    private final long sessionStartTime;
    private final long totalFrameCount;

    public ContinuousJankMetricsData(long j, long j2, long j3, long j4, long j5, long j6, boolean z, @D60.m java.lang.String str, @D60.l java.lang.String str2, int i) {
        kotlin.jvm.internal.K.p(str2, "platform");
        this.sessionStartTime = j;
        this.sessionEndTime = j2;
        this.continuousJankDuration = j3;
        this.maxJankFramesDuration = j4;
        this.totalFrameCount = j5;
        this.jankFrameCount = j6;
        this.isScrolling = z;
        this.page = str;
        this.platform = str2;
        this.continuousConfigVersion = i;
    }

    public final long component1() {
        return this.sessionStartTime;
    }

    public final int component10() {
        return this.continuousConfigVersion;
    }

    public final long component2() {
        return this.sessionEndTime;
    }

    public final long component3() {
        return this.continuousJankDuration;
    }

    public final long component4() {
        return this.maxJankFramesDuration;
    }

    public final long component5() {
        return this.totalFrameCount;
    }

    public final long component6() {
        return this.jankFrameCount;
    }

    public final boolean component7() {
        return this.isScrolling;
    }

    @D60.m
    public final java.lang.String component8() {
        return this.page;
    }

    @D60.l
    public final java.lang.String component9() {
        return this.platform;
    }

    @D60.l
    public final com.mihoyo.metrics.bean.ContinuousJankMetricsData copy(long j, long j2, long j3, long j4, long j5, long j6, boolean z, @D60.m java.lang.String str, @D60.l java.lang.String str2, int i) {
        kotlin.jvm.internal.K.p(str2, "platform");
        return new com.mihoyo.metrics.bean.ContinuousJankMetricsData(j, j2, j3, j4, j5, j6, z, str, str2, i);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.metrics.bean.ContinuousJankMetricsData)) {
            return false;
        }
        com.mihoyo.metrics.bean.ContinuousJankMetricsData continuousJankMetricsData = (com.mihoyo.metrics.bean.ContinuousJankMetricsData) obj;
        return this.sessionStartTime == continuousJankMetricsData.sessionStartTime && this.sessionEndTime == continuousJankMetricsData.sessionEndTime && this.continuousJankDuration == continuousJankMetricsData.continuousJankDuration && this.maxJankFramesDuration == continuousJankMetricsData.maxJankFramesDuration && this.totalFrameCount == continuousJankMetricsData.totalFrameCount && this.jankFrameCount == continuousJankMetricsData.jankFrameCount && this.isScrolling == continuousJankMetricsData.isScrolling && kotlin.jvm.internal.K.g(this.page, continuousJankMetricsData.page) && kotlin.jvm.internal.K.g(this.platform, continuousJankMetricsData.platform) && this.continuousConfigVersion == continuousJankMetricsData.continuousConfigVersion;
    }

    public final int getContinuousConfigVersion() {
        return this.continuousConfigVersion;
    }

    public final long getContinuousJankDuration() {
        return this.continuousJankDuration;
    }

    public final long getJankFrameCount() {
        return this.jankFrameCount;
    }

    public final long getMaxJankFramesDuration() {
        return this.maxJankFramesDuration;
    }

    @D60.m
    public final java.lang.String getPage() {
        return this.page;
    }

    @D60.l
    public final java.lang.String getPlatform() {
        return this.platform;
    }

    public final long getSessionEndTime() {
        return this.sessionEndTime;
    }

    public final long getSessionStartTime() {
        return this.sessionStartTime;
    }

    public final long getTotalFrameCount() {
        return this.totalFrameCount;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((((((((java.lang.Long.hashCode(this.sessionStartTime) * 31) + java.lang.Long.hashCode(this.sessionEndTime)) * 31) + java.lang.Long.hashCode(this.continuousJankDuration)) * 31) + java.lang.Long.hashCode(this.maxJankFramesDuration)) * 31) + java.lang.Long.hashCode(this.totalFrameCount)) * 31) + java.lang.Long.hashCode(this.jankFrameCount)) * 31;
        boolean z = this.isScrolling;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        java.lang.String str = this.page;
        return ((((i2 + (str == null ? 0 : str.hashCode())) * 31) + this.platform.hashCode()) * 31) + java.lang.Integer.hashCode(this.continuousConfigVersion);
    }

    public final boolean isScrolling() {
        return this.isScrolling;
    }

    @D60.l
    public java.lang.String toString() {
        return "ContinuousJankMetricsData(sessionStartTime=" + this.sessionStartTime + ", sessionEndTime=" + this.sessionEndTime + ", continuousJankDuration=" + this.continuousJankDuration + ", maxJankFramesDuration=" + this.maxJankFramesDuration + ", totalFrameCount=" + this.totalFrameCount + ", jankFrameCount=" + this.jankFrameCount + ", isScrolling=" + this.isScrolling + ", page=" + this.page + ", platform=" + this.platform + ", continuousConfigVersion=" + this.continuousConfigVersion + ')';
    }

    public /* synthetic */ ContinuousJankMetricsData(long j, long j2, long j3, long j4, long j5, long j6, boolean z, java.lang.String str, java.lang.String str2, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, z, (i2 & 128) != 0 ? "" : str, str2, i);
    }
}
