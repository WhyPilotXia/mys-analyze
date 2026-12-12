package com.mihoyo.metrics.bean;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ImageUploadMetricsData {

    @D60.m
    private final java.lang.Integer errorCode;

    @D60.m
    private final java.lang.String errorMessage;

    @D60.l
    private final java.lang.String fileExt;
    private final long fileSize;
    private final boolean isSuccess;

    @D60.m
    private final java.lang.String page;
    private final long uploadEndTime;
    private final long uploadStartTime;

    public ImageUploadMetricsData(long j, long j2, @D60.m java.lang.String str, boolean z, @D60.l java.lang.String str2, long j3, @D60.m java.lang.String str3, @D60.m java.lang.Integer num) {
        kotlin.jvm.internal.K.p(str2, "fileExt");
        this.uploadStartTime = j;
        this.uploadEndTime = j2;
        this.page = str;
        this.isSuccess = z;
        this.fileExt = str2;
        this.fileSize = j3;
        this.errorMessage = str3;
        this.errorCode = num;
    }

    public final long component1() {
        return this.uploadStartTime;
    }

    public final long component2() {
        return this.uploadEndTime;
    }

    @D60.m
    public final java.lang.String component3() {
        return this.page;
    }

    public final boolean component4() {
        return this.isSuccess;
    }

    @D60.l
    public final java.lang.String component5() {
        return this.fileExt;
    }

    public final long component6() {
        return this.fileSize;
    }

    @D60.m
    public final java.lang.String component7() {
        return this.errorMessage;
    }

    @D60.m
    public final java.lang.Integer component8() {
        return this.errorCode;
    }

    @D60.l
    public final com.mihoyo.metrics.bean.ImageUploadMetricsData copy(long j, long j2, @D60.m java.lang.String str, boolean z, @D60.l java.lang.String str2, long j3, @D60.m java.lang.String str3, @D60.m java.lang.Integer num) {
        kotlin.jvm.internal.K.p(str2, "fileExt");
        return new com.mihoyo.metrics.bean.ImageUploadMetricsData(j, j2, str, z, str2, j3, str3, num);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.metrics.bean.ImageUploadMetricsData)) {
            return false;
        }
        com.mihoyo.metrics.bean.ImageUploadMetricsData imageUploadMetricsData = (com.mihoyo.metrics.bean.ImageUploadMetricsData) obj;
        return this.uploadStartTime == imageUploadMetricsData.uploadStartTime && this.uploadEndTime == imageUploadMetricsData.uploadEndTime && kotlin.jvm.internal.K.g(this.page, imageUploadMetricsData.page) && this.isSuccess == imageUploadMetricsData.isSuccess && kotlin.jvm.internal.K.g(this.fileExt, imageUploadMetricsData.fileExt) && this.fileSize == imageUploadMetricsData.fileSize && kotlin.jvm.internal.K.g(this.errorMessage, imageUploadMetricsData.errorMessage) && kotlin.jvm.internal.K.g(this.errorCode, imageUploadMetricsData.errorCode);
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

    @D60.m
    public final java.lang.String getPage() {
        return this.page;
    }

    public final long getUploadEndTime() {
        return this.uploadEndTime;
    }

    public final long getUploadStartTime() {
        return this.uploadStartTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((java.lang.Long.hashCode(this.uploadStartTime) * 31) + java.lang.Long.hashCode(this.uploadEndTime)) * 31;
        java.lang.String str = this.page;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z = this.isSuccess;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iHashCode3 = (((((iHashCode2 + i) * 31) + this.fileExt.hashCode()) * 31) + java.lang.Long.hashCode(this.fileSize)) * 31;
        java.lang.String str2 = this.errorMessage;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        java.lang.Integer num = this.errorCode;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    @D60.l
    public java.lang.String toString() {
        return "ImageUploadMetricsData(uploadStartTime=" + this.uploadStartTime + ", uploadEndTime=" + this.uploadEndTime + ", page=" + this.page + ", isSuccess=" + this.isSuccess + ", fileExt=" + this.fileExt + ", fileSize=" + this.fileSize + ", errorMessage=" + this.errorMessage + ", errorCode=" + this.errorCode + ')';
    }

    public /* synthetic */ ImageUploadMetricsData(long j, long j2, java.lang.String str, boolean z, java.lang.String str2, long j3, java.lang.String str3, java.lang.Integer num, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, (i & 4) != 0 ? "" : str, z, str2, j3, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : num);
    }
}
