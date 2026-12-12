package com.mihoyo.metrics.bean;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class VideoUploadTimeDimension {
    private long uploadEndTime;
    private long uploadPauseTime;
    private long uploadResumeTime;
    private long uploadStartTime;

    public VideoUploadTimeDimension() {
        this(0L, 0L, 0L, 0L, 15, null);
    }

    public final long component1() {
        return this.uploadStartTime;
    }

    public final long component2() {
        return this.uploadResumeTime;
    }

    public final long component3() {
        return this.uploadEndTime;
    }

    public final long component4() {
        return this.uploadPauseTime;
    }

    @D60.l
    public final com.mihoyo.metrics.bean.VideoUploadTimeDimension copy(long j, long j2, long j3, long j4) {
        return new com.mihoyo.metrics.bean.VideoUploadTimeDimension(j, j2, j3, j4);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.metrics.bean.VideoUploadTimeDimension)) {
            return false;
        }
        com.mihoyo.metrics.bean.VideoUploadTimeDimension videoUploadTimeDimension = (com.mihoyo.metrics.bean.VideoUploadTimeDimension) obj;
        return this.uploadStartTime == videoUploadTimeDimension.uploadStartTime && this.uploadResumeTime == videoUploadTimeDimension.uploadResumeTime && this.uploadEndTime == videoUploadTimeDimension.uploadEndTime && this.uploadPauseTime == videoUploadTimeDimension.uploadPauseTime;
    }

    public final long getUploadEndTime() {
        return this.uploadEndTime;
    }

    public final long getUploadPauseTime() {
        return this.uploadPauseTime;
    }

    public final long getUploadResumeTime() {
        return this.uploadResumeTime;
    }

    public final long getUploadStartTime() {
        return this.uploadStartTime;
    }

    public int hashCode() {
        return (((((java.lang.Long.hashCode(this.uploadStartTime) * 31) + java.lang.Long.hashCode(this.uploadResumeTime)) * 31) + java.lang.Long.hashCode(this.uploadEndTime)) * 31) + java.lang.Long.hashCode(this.uploadPauseTime);
    }

    public final void setUploadEndTime(long j) {
        this.uploadEndTime = j;
    }

    public final void setUploadPauseTime(long j) {
        this.uploadPauseTime = j;
    }

    public final void setUploadResumeTime(long j) {
        this.uploadResumeTime = j;
    }

    public final void setUploadStartTime(long j) {
        this.uploadStartTime = j;
    }

    @D60.l
    public java.lang.String toString() {
        return "VideoUploadTimeDimension(uploadStartTime=" + this.uploadStartTime + ", uploadResumeTime=" + this.uploadResumeTime + ", uploadEndTime=" + this.uploadEndTime + ", uploadPauseTime=" + this.uploadPauseTime + ')';
    }

    public VideoUploadTimeDimension(long j, long j2, long j3, long j4) {
        this.uploadStartTime = j;
        this.uploadResumeTime = j2;
        this.uploadEndTime = j3;
        this.uploadPauseTime = j4;
    }

    public /* synthetic */ VideoUploadTimeDimension(long j, long j2, long j3, long j4, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? 0L : j3, (i & 8) == 0 ? j4 : 0L);
    }
}
