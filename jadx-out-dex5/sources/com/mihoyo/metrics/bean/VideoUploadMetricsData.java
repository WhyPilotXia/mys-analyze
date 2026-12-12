package com.mihoyo.metrics.bean;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class VideoUploadMetricsData {
    private final long duration;

    @D60.m
    private final java.lang.Integer errorCode;

    @D60.m
    private final java.lang.String errorMessage;

    @D60.l
    private final java.lang.String fileExt;
    private final long fileSize;
    private final int height;
    private final boolean isSuccess;

    @D60.m
    private final java.lang.String page;
    private final int width;

    public VideoUploadMetricsData(int i, int i2, long j, @D60.m java.lang.String str, boolean z, @D60.l java.lang.String str2, @D60.m java.lang.Integer num, @D60.m java.lang.String str3, long j2) {
        kotlin.jvm.internal.K.p(str2, "fileExt");
        this.width = i;
        this.height = i2;
        this.duration = j;
        this.page = str;
        this.isSuccess = z;
        this.fileExt = str2;
        this.errorCode = num;
        this.errorMessage = str3;
        this.fileSize = j2;
    }

    public final int component1() {
        return this.width;
    }

    public final int component2() {
        return this.height;
    }

    public final long component3() {
        return this.duration;
    }

    @D60.m
    public final java.lang.String component4() {
        return this.page;
    }

    public final boolean component5() {
        return this.isSuccess;
    }

    @D60.l
    public final java.lang.String component6() {
        return this.fileExt;
    }

    @D60.m
    public final java.lang.Integer component7() {
        return this.errorCode;
    }

    @D60.m
    public final java.lang.String component8() {
        return this.errorMessage;
    }

    public final long component9() {
        return this.fileSize;
    }

    @D60.l
    public final com.mihoyo.metrics.bean.VideoUploadMetricsData copy(int i, int i2, long j, @D60.m java.lang.String str, boolean z, @D60.l java.lang.String str2, @D60.m java.lang.Integer num, @D60.m java.lang.String str3, long j2) {
        kotlin.jvm.internal.K.p(str2, "fileExt");
        return new com.mihoyo.metrics.bean.VideoUploadMetricsData(i, i2, j, str, z, str2, num, str3, j2);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.metrics.bean.VideoUploadMetricsData)) {
            return false;
        }
        com.mihoyo.metrics.bean.VideoUploadMetricsData videoUploadMetricsData = (com.mihoyo.metrics.bean.VideoUploadMetricsData) obj;
        return this.width == videoUploadMetricsData.width && this.height == videoUploadMetricsData.height && this.duration == videoUploadMetricsData.duration && kotlin.jvm.internal.K.g(this.page, videoUploadMetricsData.page) && this.isSuccess == videoUploadMetricsData.isSuccess && kotlin.jvm.internal.K.g(this.fileExt, videoUploadMetricsData.fileExt) && kotlin.jvm.internal.K.g(this.errorCode, videoUploadMetricsData.errorCode) && kotlin.jvm.internal.K.g(this.errorMessage, videoUploadMetricsData.errorMessage) && this.fileSize == videoUploadMetricsData.fileSize;
    }

    public final long getDuration() {
        return this.duration;
    }

    @D60.m
    public final java.lang.Integer getErrorCode() {
        return this.errorCode;
    }

    @D60.m
    public final java.lang.String getErrorMessage() {
        return this.errorMessage;
    }

    @D60.l
    public final java.lang.String getFileExt() {
        return this.fileExt;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    public final int getHeight() {
        return this.height;
    }

    @D60.m
    public final java.lang.String getPage() {
        return this.page;
    }

    public final int getWidth() {
        return this.width;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((java.lang.Integer.hashCode(this.width) * 31) + java.lang.Integer.hashCode(this.height)) * 31) + java.lang.Long.hashCode(this.duration)) * 31;
        java.lang.String str = this.page;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z = this.isSuccess;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iHashCode3 = (((iHashCode2 + i) * 31) + this.fileExt.hashCode()) * 31;
        java.lang.Integer num = this.errorCode;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        java.lang.String str2 = this.errorMessage;
        return ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + java.lang.Long.hashCode(this.fileSize);
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    @D60.l
    public java.lang.String toString() {
        return "VideoUploadMetricsData(width=" + this.width + ", height=" + this.height + ", duration=" + this.duration + ", page=" + this.page + ", isSuccess=" + this.isSuccess + ", fileExt=" + this.fileExt + ", errorCode=" + this.errorCode + ", errorMessage=" + this.errorMessage + ", fileSize=" + this.fileSize + ')';
    }

    public /* synthetic */ VideoUploadMetricsData(int i, int i2, long j, java.lang.String str, boolean z, java.lang.String str2, java.lang.Integer num, java.lang.String str3, long j2, int i3, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, j, (i3 & 8) != 0 ? "" : str, z, str2, (i3 & 64) != 0 ? null : num, (i3 & 128) != 0 ? null : str3, j2);
    }
}
