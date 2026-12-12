package com.mihoyo.metrics.bean;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class VideoPlayMetricsData {

    @D60.m
    private final java.lang.Integer errorCode;

    @D60.m
    private final java.lang.String errorMessage;
    private final long firstFrameTime;
    private final boolean hasJank;
    private final boolean isSuccess;

    @D60.m
    private final java.lang.String page;

    @D60.l
    private final java.lang.String platform;
    private final long playStartTime;

    @D60.m
    private final java.lang.Long videoDuration;

    @D60.m
    private final java.lang.String videoFormat;

    @D60.m
    private final java.lang.String videoResolution;

    public VideoPlayMetricsData(long j, long j2, boolean z, @D60.m java.lang.String str, boolean z2, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.Long l, @D60.m java.lang.Integer num, @D60.m java.lang.String str4, @D60.l java.lang.String str5) {
        kotlin.jvm.internal.K.p(str5, "platform");
        this.playStartTime = j;
        this.firstFrameTime = j2;
        this.isSuccess = z;
        this.page = str;
        this.hasJank = z2;
        this.videoFormat = str2;
        this.videoResolution = str3;
        this.videoDuration = l;
        this.errorCode = num;
        this.errorMessage = str4;
        this.platform = str5;
    }

    public final long component1() {
        return this.playStartTime;
    }

    @D60.m
    public final java.lang.String component10() {
        return this.errorMessage;
    }

    @D60.l
    public final java.lang.String component11() {
        return this.platform;
    }

    public final long component2() {
        return this.firstFrameTime;
    }

    public final boolean component3() {
        return this.isSuccess;
    }

    @D60.m
    public final java.lang.String component4() {
        return this.page;
    }

    public final boolean component5() {
        return this.hasJank;
    }

    @D60.m
    public final java.lang.String component6() {
        return this.videoFormat;
    }

    @D60.m
    public final java.lang.String component7() {
        return this.videoResolution;
    }

    @D60.m
    public final java.lang.Long component8() {
        return this.videoDuration;
    }

    @D60.m
    public final java.lang.Integer component9() {
        return this.errorCode;
    }

    @D60.l
    public final com.mihoyo.metrics.bean.VideoPlayMetricsData copy(long j, long j2, boolean z, @D60.m java.lang.String str, boolean z2, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.Long l, @D60.m java.lang.Integer num, @D60.m java.lang.String str4, @D60.l java.lang.String str5) {
        kotlin.jvm.internal.K.p(str5, "platform");
        return new com.mihoyo.metrics.bean.VideoPlayMetricsData(j, j2, z, str, z2, str2, str3, l, num, str4, str5);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.metrics.bean.VideoPlayMetricsData)) {
            return false;
        }
        com.mihoyo.metrics.bean.VideoPlayMetricsData videoPlayMetricsData = (com.mihoyo.metrics.bean.VideoPlayMetricsData) obj;
        return this.playStartTime == videoPlayMetricsData.playStartTime && this.firstFrameTime == videoPlayMetricsData.firstFrameTime && this.isSuccess == videoPlayMetricsData.isSuccess && kotlin.jvm.internal.K.g(this.page, videoPlayMetricsData.page) && this.hasJank == videoPlayMetricsData.hasJank && kotlin.jvm.internal.K.g(this.videoFormat, videoPlayMetricsData.videoFormat) && kotlin.jvm.internal.K.g(this.videoResolution, videoPlayMetricsData.videoResolution) && kotlin.jvm.internal.K.g(this.videoDuration, videoPlayMetricsData.videoDuration) && kotlin.jvm.internal.K.g(this.errorCode, videoPlayMetricsData.errorCode) && kotlin.jvm.internal.K.g(this.errorMessage, videoPlayMetricsData.errorMessage) && kotlin.jvm.internal.K.g(this.platform, videoPlayMetricsData.platform);
    }

    @D60.m
    public final java.lang.Integer getErrorCode() {
        return this.errorCode;
    }

    @D60.m
    public final java.lang.String getErrorMessage() {
        return this.errorMessage;
    }

    public final long getFirstFrameTime() {
        return this.firstFrameTime;
    }

    public final boolean getHasJank() {
        return this.hasJank;
    }

    @D60.m
    public final java.lang.String getPage() {
        return this.page;
    }

    @D60.l
    public final java.lang.String getPlatform() {
        return this.platform;
    }

    public final long getPlayStartTime() {
        return this.playStartTime;
    }

    @D60.m
    public final java.lang.Long getVideoDuration() {
        return this.videoDuration;
    }

    @D60.m
    public final java.lang.String getVideoFormat() {
        return this.videoFormat;
    }

    @D60.m
    public final java.lang.String getVideoResolution() {
        return this.videoResolution;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((java.lang.Long.hashCode(this.playStartTime) * 31) + java.lang.Long.hashCode(this.firstFrameTime)) * 31;
        boolean z = this.isSuccess;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        java.lang.String str = this.page;
        int iHashCode2 = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        boolean z2 = this.hasJank;
        int i3 = (iHashCode2 + (z2 ? 1 : z2 ? 1 : 0)) * 31;
        java.lang.String str2 = this.videoFormat;
        int iHashCode3 = (i3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        java.lang.String str3 = this.videoResolution;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        java.lang.Long l = this.videoDuration;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        java.lang.Integer num = this.errorCode;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        java.lang.String str4 = this.errorMessage;
        return ((iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.platform.hashCode();
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    @D60.l
    public java.lang.String toString() {
        return "VideoPlayMetricsData(playStartTime=" + this.playStartTime + ", firstFrameTime=" + this.firstFrameTime + ", isSuccess=" + this.isSuccess + ", page=" + this.page + ", hasJank=" + this.hasJank + ", videoFormat=" + this.videoFormat + ", videoResolution=" + this.videoResolution + ", videoDuration=" + this.videoDuration + ", errorCode=" + this.errorCode + ", errorMessage=" + this.errorMessage + ", platform=" + this.platform + ')';
    }

    public /* synthetic */ VideoPlayMetricsData(long j, long j2, boolean z, java.lang.String str, boolean z2, java.lang.String str2, java.lang.String str3, java.lang.Long l, java.lang.Integer num, java.lang.String str4, java.lang.String str5, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, z, (i & 8) != 0 ? "" : str, z2, (i & 32) != 0 ? "" : str2, (i & 64) != 0 ? "" : str3, (i & 128) != 0 ? null : l, (i & 256) != 0 ? null : num, (i & 512) != 0 ? null : str4, (i & 1024) != 0 ? com.mihoyo.metrics.bean.PlatformConstant.NATIVE : str5);
    }
}
