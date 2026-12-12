package com.mihoyo.metrics.bean;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class FrameJankMetricsData {
    private int continuousConfigVersion;
    private final int continuousJankCount;
    private final int droppedFrames;
    private final int extremeJankFrames;
    private final int heavyJankFrames;
    private final boolean isScrolling;
    private int jankConfigVersion;
    private final int lightJankFrames;
    private final int mediumJankFrames;

    @D60.l
    private final java.lang.String page;

    @D60.l
    private final java.lang.String platform;
    private final long sessionEndTime;
    private final long sessionStartTime;
    private final int totalFrames;

    public FrameJankMetricsData(long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, @D60.l java.lang.String str, @D60.l java.lang.String str2, int i8, int i9) {
        kotlin.jvm.internal.K.p(str, "page");
        kotlin.jvm.internal.K.p(str2, "platform");
        this.sessionStartTime = j;
        this.sessionEndTime = j2;
        this.totalFrames = i;
        this.droppedFrames = i2;
        this.lightJankFrames = i3;
        this.mediumJankFrames = i4;
        this.heavyJankFrames = i5;
        this.extremeJankFrames = i6;
        this.continuousJankCount = i7;
        this.isScrolling = z;
        this.page = str;
        this.platform = str2;
        this.jankConfigVersion = i8;
        this.continuousConfigVersion = i9;
    }

    public final long component1() {
        return this.sessionStartTime;
    }

    public final boolean component10() {
        return this.isScrolling;
    }

    @D60.l
    public final java.lang.String component11() {
        return this.page;
    }

    @D60.l
    public final java.lang.String component12() {
        return this.platform;
    }

    public final int component13() {
        return this.jankConfigVersion;
    }

    public final int component14() {
        return this.continuousConfigVersion;
    }

    public final long component2() {
        return this.sessionEndTime;
    }

    public final int component3() {
        return this.totalFrames;
    }

    public final int component4() {
        return this.droppedFrames;
    }

    public final int component5() {
        return this.lightJankFrames;
    }

    public final int component6() {
        return this.mediumJankFrames;
    }

    public final int component7() {
        return this.heavyJankFrames;
    }

    public final int component8() {
        return this.extremeJankFrames;
    }

    public final int component9() {
        return this.continuousJankCount;
    }

    @D60.l
    public final com.mihoyo.metrics.bean.FrameJankMetricsData copy(long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, @D60.l java.lang.String str, @D60.l java.lang.String str2, int i8, int i9) {
        kotlin.jvm.internal.K.p(str, "page");
        kotlin.jvm.internal.K.p(str2, "platform");
        return new com.mihoyo.metrics.bean.FrameJankMetricsData(j, j2, i, i2, i3, i4, i5, i6, i7, z, str, str2, i8, i9);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.metrics.bean.FrameJankMetricsData)) {
            return false;
        }
        com.mihoyo.metrics.bean.FrameJankMetricsData frameJankMetricsData = (com.mihoyo.metrics.bean.FrameJankMetricsData) obj;
        return this.sessionStartTime == frameJankMetricsData.sessionStartTime && this.sessionEndTime == frameJankMetricsData.sessionEndTime && this.totalFrames == frameJankMetricsData.totalFrames && this.droppedFrames == frameJankMetricsData.droppedFrames && this.lightJankFrames == frameJankMetricsData.lightJankFrames && this.mediumJankFrames == frameJankMetricsData.mediumJankFrames && this.heavyJankFrames == frameJankMetricsData.heavyJankFrames && this.extremeJankFrames == frameJankMetricsData.extremeJankFrames && this.continuousJankCount == frameJankMetricsData.continuousJankCount && this.isScrolling == frameJankMetricsData.isScrolling && kotlin.jvm.internal.K.g(this.page, frameJankMetricsData.page) && kotlin.jvm.internal.K.g(this.platform, frameJankMetricsData.platform) && this.jankConfigVersion == frameJankMetricsData.jankConfigVersion && this.continuousConfigVersion == frameJankMetricsData.continuousConfigVersion;
    }

    public final int getContinuousConfigVersion() {
        return this.continuousConfigVersion;
    }

    public final int getContinuousJankCount() {
        return this.continuousJankCount;
    }

    public final int getDroppedFrames() {
        return this.droppedFrames;
    }

    public final int getExtremeJankFrames() {
        return this.extremeJankFrames;
    }

    public final int getHeavyJankFrames() {
        return this.heavyJankFrames;
    }

    public final int getJankConfigVersion() {
        return this.jankConfigVersion;
    }

    public final int getLightJankFrames() {
        return this.lightJankFrames;
    }

    public final int getMediumJankFrames() {
        return this.mediumJankFrames;
    }

    @D60.l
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

    public final int getTotalFrames() {
        return this.totalFrames;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((((((((((((((java.lang.Long.hashCode(this.sessionStartTime) * 31) + java.lang.Long.hashCode(this.sessionEndTime)) * 31) + java.lang.Integer.hashCode(this.totalFrames)) * 31) + java.lang.Integer.hashCode(this.droppedFrames)) * 31) + java.lang.Integer.hashCode(this.lightJankFrames)) * 31) + java.lang.Integer.hashCode(this.mediumJankFrames)) * 31) + java.lang.Integer.hashCode(this.heavyJankFrames)) * 31) + java.lang.Integer.hashCode(this.extremeJankFrames)) * 31) + java.lang.Integer.hashCode(this.continuousJankCount)) * 31;
        boolean z = this.isScrolling;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((((((((iHashCode + i) * 31) + this.page.hashCode()) * 31) + this.platform.hashCode()) * 31) + java.lang.Integer.hashCode(this.jankConfigVersion)) * 31) + java.lang.Integer.hashCode(this.continuousConfigVersion);
    }

    public final boolean isScrolling() {
        return this.isScrolling;
    }

    public final void setContinuousConfigVersion(int i) {
        this.continuousConfigVersion = i;
    }

    public final void setJankConfigVersion(int i) {
        this.jankConfigVersion = i;
    }

    @D60.l
    public java.lang.String toString() {
        return "FrameJankMetricsData(sessionStartTime=" + this.sessionStartTime + ", sessionEndTime=" + this.sessionEndTime + ", totalFrames=" + this.totalFrames + ", droppedFrames=" + this.droppedFrames + ", lightJankFrames=" + this.lightJankFrames + ", mediumJankFrames=" + this.mediumJankFrames + ", heavyJankFrames=" + this.heavyJankFrames + ", extremeJankFrames=" + this.extremeJankFrames + ", continuousJankCount=" + this.continuousJankCount + ", isScrolling=" + this.isScrolling + ", page=" + this.page + ", platform=" + this.platform + ", jankConfigVersion=" + this.jankConfigVersion + ", continuousConfigVersion=" + this.continuousConfigVersion + ')';
    }
}
