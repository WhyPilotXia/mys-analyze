package com.mihoyo.hyperion.video.track;

@x0.v(parameters = 1)
@androidx.annotation.Keep
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class VideoTrackBean {
    public static final int $stable = 0;

    @com.google.gson.annotations.SerializedName("end_time")
    @D60.l
    private final java.lang.String endTime;

    @com.google.gson.annotations.SerializedName("gyroscope")
    @D60.l
    private final java.lang.String gyroscope;

    @com.google.gson.annotations.SerializedName("network_type")
    @D60.l
    private final java.lang.String networkType;

    @com.google.gson.annotations.SerializedName("op_type")
    @D60.l
    private final java.lang.String opType;

    @com.google.gson.annotations.SerializedName("percent")
    @D60.l
    private final java.lang.String percent;

    @com.google.gson.annotations.SerializedName("play_id")
    @D60.l
    private final java.lang.String playId;

    @com.google.gson.annotations.SerializedName("play_speed")
    @D60.l
    private final java.lang.String playSpeed;

    @com.google.gson.annotations.SerializedName("play_type")
    @D60.l
    private final java.lang.String playType;

    @com.google.gson.annotations.SerializedName("post_id")
    @D60.l
    private final java.lang.String postId;

    @com.google.gson.annotations.SerializedName("resolution")
    @D60.l
    private final java.lang.String resolution;

    @com.google.gson.annotations.SerializedName("screen_type")
    @D60.l
    private final java.lang.String screenType;

    @com.google.gson.annotations.SerializedName("start_time")
    @D60.l
    private final java.lang.String startTime;

    @com.google.gson.annotations.SerializedName("video_id")
    @D60.l
    private final java.lang.String videoId;

    @com.google.gson.annotations.SerializedName("voice_type")
    @D60.l
    private final java.lang.String voiceType;

    public VideoTrackBean(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, @D60.l java.lang.String str7, @D60.l java.lang.String str8, @D60.l java.lang.String str9, @D60.l java.lang.String str10, @D60.l java.lang.String str11, @D60.l java.lang.String str12, @D60.l java.lang.String str13, @D60.l java.lang.String str14) {
        kotlin.jvm.internal.K.p(str, "playId");
        kotlin.jvm.internal.K.p(str2, "videoId");
        kotlin.jvm.internal.K.p(str3, "postId");
        kotlin.jvm.internal.K.p(str4, "playType");
        kotlin.jvm.internal.K.p(str5, "percent");
        kotlin.jvm.internal.K.p(str6, "networkType");
        kotlin.jvm.internal.K.p(str7, "resolution");
        kotlin.jvm.internal.K.p(str8, "voiceType");
        kotlin.jvm.internal.K.p(str9, "screenType");
        kotlin.jvm.internal.K.p(str10, "gyroscope");
        kotlin.jvm.internal.K.p(str11, "opType");
        kotlin.jvm.internal.K.p(str12, "startTime");
        kotlin.jvm.internal.K.p(str13, "endTime");
        kotlin.jvm.internal.K.p(str14, "playSpeed");
        this.playId = str;
        this.videoId = str2;
        this.postId = str3;
        this.playType = str4;
        this.percent = str5;
        this.networkType = str6;
        this.resolution = str7;
        this.voiceType = str8;
        this.screenType = str9;
        this.gyroscope = str10;
        this.opType = str11;
        this.startTime = str12;
        this.endTime = str13;
        this.playSpeed = str14;
    }

    @D60.l
    public final java.lang.String component1() {
        return this.playId;
    }

    @D60.l
    public final java.lang.String component10() {
        return this.gyroscope;
    }

    @D60.l
    public final java.lang.String component11() {
        return this.opType;
    }

    @D60.l
    public final java.lang.String component12() {
        return this.startTime;
    }

    @D60.l
    public final java.lang.String component13() {
        return this.endTime;
    }

    @D60.l
    public final java.lang.String component14() {
        return this.playSpeed;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.videoId;
    }

    @D60.l
    public final java.lang.String component3() {
        return this.postId;
    }

    @D60.l
    public final java.lang.String component4() {
        return this.playType;
    }

    @D60.l
    public final java.lang.String component5() {
        return this.percent;
    }

    @D60.l
    public final java.lang.String component6() {
        return this.networkType;
    }

    @D60.l
    public final java.lang.String component7() {
        return this.resolution;
    }

    @D60.l
    public final java.lang.String component8() {
        return this.voiceType;
    }

    @D60.l
    public final java.lang.String component9() {
        return this.screenType;
    }

    @D60.l
    public final com.mihoyo.hyperion.video.track.VideoTrackBean copy(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, @D60.l java.lang.String str7, @D60.l java.lang.String str8, @D60.l java.lang.String str9, @D60.l java.lang.String str10, @D60.l java.lang.String str11, @D60.l java.lang.String str12, @D60.l java.lang.String str13, @D60.l java.lang.String str14) {
        kotlin.jvm.internal.K.p(str, "playId");
        kotlin.jvm.internal.K.p(str2, "videoId");
        kotlin.jvm.internal.K.p(str3, "postId");
        kotlin.jvm.internal.K.p(str4, "playType");
        kotlin.jvm.internal.K.p(str5, "percent");
        kotlin.jvm.internal.K.p(str6, "networkType");
        kotlin.jvm.internal.K.p(str7, "resolution");
        kotlin.jvm.internal.K.p(str8, "voiceType");
        kotlin.jvm.internal.K.p(str9, "screenType");
        kotlin.jvm.internal.K.p(str10, "gyroscope");
        kotlin.jvm.internal.K.p(str11, "opType");
        kotlin.jvm.internal.K.p(str12, "startTime");
        kotlin.jvm.internal.K.p(str13, "endTime");
        kotlin.jvm.internal.K.p(str14, "playSpeed");
        return new com.mihoyo.hyperion.video.track.VideoTrackBean(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.hyperion.video.track.VideoTrackBean)) {
            return false;
        }
        com.mihoyo.hyperion.video.track.VideoTrackBean videoTrackBean = (com.mihoyo.hyperion.video.track.VideoTrackBean) obj;
        return kotlin.jvm.internal.K.g(this.playId, videoTrackBean.playId) && kotlin.jvm.internal.K.g(this.videoId, videoTrackBean.videoId) && kotlin.jvm.internal.K.g(this.postId, videoTrackBean.postId) && kotlin.jvm.internal.K.g(this.playType, videoTrackBean.playType) && kotlin.jvm.internal.K.g(this.percent, videoTrackBean.percent) && kotlin.jvm.internal.K.g(this.networkType, videoTrackBean.networkType) && kotlin.jvm.internal.K.g(this.resolution, videoTrackBean.resolution) && kotlin.jvm.internal.K.g(this.voiceType, videoTrackBean.voiceType) && kotlin.jvm.internal.K.g(this.screenType, videoTrackBean.screenType) && kotlin.jvm.internal.K.g(this.gyroscope, videoTrackBean.gyroscope) && kotlin.jvm.internal.K.g(this.opType, videoTrackBean.opType) && kotlin.jvm.internal.K.g(this.startTime, videoTrackBean.startTime) && kotlin.jvm.internal.K.g(this.endTime, videoTrackBean.endTime) && kotlin.jvm.internal.K.g(this.playSpeed, videoTrackBean.playSpeed);
    }

    @D60.l
    public final java.lang.String getEndTime() {
        return this.endTime;
    }

    @D60.l
    public final java.lang.String getGyroscope() {
        return this.gyroscope;
    }

    @D60.l
    public final java.lang.String getNetworkType() {
        return this.networkType;
    }

    @D60.l
    public final java.lang.String getOpType() {
        return this.opType;
    }

    @D60.l
    public final java.lang.String getPercent() {
        return this.percent;
    }

    @D60.l
    public final java.lang.String getPlayId() {
        return this.playId;
    }

    @D60.l
    public final java.lang.String getPlaySpeed() {
        return this.playSpeed;
    }

    @D60.l
    public final java.lang.String getPlayType() {
        return this.playType;
    }

    @D60.l
    public final java.lang.String getPostId() {
        return this.postId;
    }

    @D60.l
    public final java.lang.String getResolution() {
        return this.resolution;
    }

    @D60.l
    public final java.lang.String getScreenType() {
        return this.screenType;
    }

    @D60.l
    public final java.lang.String getStartTime() {
        return this.startTime;
    }

    @D60.l
    public final java.lang.String getVideoId() {
        return this.videoId;
    }

    @D60.l
    public final java.lang.String getVoiceType() {
        return this.voiceType;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.playId.hashCode() * 31) + this.videoId.hashCode()) * 31) + this.postId.hashCode()) * 31) + this.playType.hashCode()) * 31) + this.percent.hashCode()) * 31) + this.networkType.hashCode()) * 31) + this.resolution.hashCode()) * 31) + this.voiceType.hashCode()) * 31) + this.screenType.hashCode()) * 31) + this.gyroscope.hashCode()) * 31) + this.opType.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.playSpeed.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "VideoTrackBean(playId=" + this.playId + ", videoId=" + this.videoId + ", postId=" + this.postId + ", playType=" + this.playType + ", percent=" + this.percent + ", networkType=" + this.networkType + ", resolution=" + this.resolution + ", voiceType=" + this.voiceType + ", screenType=" + this.screenType + ", gyroscope=" + this.gyroscope + ", opType=" + this.opType + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", playSpeed=" + this.playSpeed + ")";
    }

    public /* synthetic */ VideoTrackBean(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7, java.lang.String str8, java.lang.String str9, java.lang.String str10, java.lang.String str11, java.lang.String str12, java.lang.String str13, java.lang.String str14, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, (i & 8192) != 0 ? "1" : str14);
    }
}
