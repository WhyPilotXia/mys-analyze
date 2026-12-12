package com.mihoyo.metrics.bean;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ImageLoadMetricsData {

    @D60.l
    private final java.lang.String cacheType;
    private final long callImageShowTime;
    private final long decodeEndTime;

    @D60.l
    private final java.lang.String fileExt;
    private final long fileSize;

    @D60.m
    private final java.lang.Integer height;

    @D60.l
    private final java.lang.String imageUrl;

    @D60.l
    private final java.lang.String isSuccess;
    private final long loadStartTime;

    @D60.m
    private final java.lang.String page;

    @D60.l
    private final java.lang.String platform;
    private final long requestEndTime;

    @D60.l
    private final java.lang.String tag;

    @D60.m
    private final java.lang.Integer width;

    public ImageLoadMetricsData(long j, long j2, long j3, long j4, @D60.m java.lang.Integer num, @D60.m java.lang.Integer num2, @D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, long j5, @D60.l java.lang.String str7) {
        kotlin.jvm.internal.K.p(str, "cacheType");
        kotlin.jvm.internal.K.p(str3, e60.C0805v.i);
        kotlin.jvm.internal.K.p(str4, "fileExt");
        kotlin.jvm.internal.K.p(str5, "isSuccess");
        kotlin.jvm.internal.K.p(str6, "platform");
        kotlin.jvm.internal.K.p(str7, "imageUrl");
        this.callImageShowTime = j;
        this.loadStartTime = j2;
        this.decodeEndTime = j3;
        this.requestEndTime = j4;
        this.width = num;
        this.height = num2;
        this.cacheType = str;
        this.page = str2;
        this.tag = str3;
        this.fileExt = str4;
        this.isSuccess = str5;
        this.platform = str6;
        this.fileSize = j5;
        this.imageUrl = str7;
    }

    public final long component1() {
        return this.callImageShowTime;
    }

    @D60.l
    public final java.lang.String component10() {
        return this.fileExt;
    }

    @D60.l
    public final java.lang.String component11() {
        return this.isSuccess;
    }

    @D60.l
    public final java.lang.String component12() {
        return this.platform;
    }

    public final long component13() {
        return this.fileSize;
    }

    @D60.l
    public final java.lang.String component14() {
        return this.imageUrl;
    }

    public final long component2() {
        return this.loadStartTime;
    }

    public final long component3() {
        return this.decodeEndTime;
    }

    public final long component4() {
        return this.requestEndTime;
    }

    @D60.m
    public final java.lang.Integer component5() {
        return this.width;
    }

    @D60.m
    public final java.lang.Integer component6() {
        return this.height;
    }

    @D60.l
    public final java.lang.String component7() {
        return this.cacheType;
    }

    @D60.m
    public final java.lang.String component8() {
        return this.page;
    }

    @D60.l
    public final java.lang.String component9() {
        return this.tag;
    }

    @D60.l
    public final com.mihoyo.metrics.bean.ImageLoadMetricsData copy(long j, long j2, long j3, long j4, @D60.m java.lang.Integer num, @D60.m java.lang.Integer num2, @D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, long j5, @D60.l java.lang.String str7) {
        kotlin.jvm.internal.K.p(str, "cacheType");
        kotlin.jvm.internal.K.p(str3, e60.C0805v.i);
        kotlin.jvm.internal.K.p(str4, "fileExt");
        kotlin.jvm.internal.K.p(str5, "isSuccess");
        kotlin.jvm.internal.K.p(str6, "platform");
        kotlin.jvm.internal.K.p(str7, "imageUrl");
        return new com.mihoyo.metrics.bean.ImageLoadMetricsData(j, j2, j3, j4, num, num2, str, str2, str3, str4, str5, str6, j5, str7);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.metrics.bean.ImageLoadMetricsData)) {
            return false;
        }
        com.mihoyo.metrics.bean.ImageLoadMetricsData imageLoadMetricsData = (com.mihoyo.metrics.bean.ImageLoadMetricsData) obj;
        return this.callImageShowTime == imageLoadMetricsData.callImageShowTime && this.loadStartTime == imageLoadMetricsData.loadStartTime && this.decodeEndTime == imageLoadMetricsData.decodeEndTime && this.requestEndTime == imageLoadMetricsData.requestEndTime && kotlin.jvm.internal.K.g(this.width, imageLoadMetricsData.width) && kotlin.jvm.internal.K.g(this.height, imageLoadMetricsData.height) && kotlin.jvm.internal.K.g(this.cacheType, imageLoadMetricsData.cacheType) && kotlin.jvm.internal.K.g(this.page, imageLoadMetricsData.page) && kotlin.jvm.internal.K.g(this.tag, imageLoadMetricsData.tag) && kotlin.jvm.internal.K.g(this.fileExt, imageLoadMetricsData.fileExt) && kotlin.jvm.internal.K.g(this.isSuccess, imageLoadMetricsData.isSuccess) && kotlin.jvm.internal.K.g(this.platform, imageLoadMetricsData.platform) && this.fileSize == imageLoadMetricsData.fileSize && kotlin.jvm.internal.K.g(this.imageUrl, imageLoadMetricsData.imageUrl);
    }

    @D60.l
    public final java.lang.String getCacheType() {
        return this.cacheType;
    }

    public final long getCallImageShowTime() {
        return this.callImageShowTime;
    }

    public final long getDecodeEndTime() {
        return this.decodeEndTime;
    }

    @D60.l
    public final java.lang.String getFileExt() {
        return this.fileExt;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    @D60.m
    public final java.lang.Integer getHeight() {
        return this.height;
    }

    @D60.l
    public final java.lang.String getImageUrl() {
        return this.imageUrl;
    }

    public final long getLoadStartTime() {
        return this.loadStartTime;
    }

    @D60.m
    public final java.lang.String getPage() {
        return this.page;
    }

    @D60.l
    public final java.lang.String getPlatform() {
        return this.platform;
    }

    public final long getRequestEndTime() {
        return this.requestEndTime;
    }

    @D60.l
    public final java.lang.String getTag() {
        return this.tag;
    }

    @D60.m
    public final java.lang.Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = ((((((java.lang.Long.hashCode(this.callImageShowTime) * 31) + java.lang.Long.hashCode(this.loadStartTime)) * 31) + java.lang.Long.hashCode(this.decodeEndTime)) * 31) + java.lang.Long.hashCode(this.requestEndTime)) * 31;
        java.lang.Integer num = this.width;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        java.lang.Integer num2 = this.height;
        int iHashCode3 = (((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.cacheType.hashCode()) * 31;
        java.lang.String str = this.page;
        return ((((((((((((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.tag.hashCode()) * 31) + this.fileExt.hashCode()) * 31) + this.isSuccess.hashCode()) * 31) + this.platform.hashCode()) * 31) + java.lang.Long.hashCode(this.fileSize)) * 31) + this.imageUrl.hashCode();
    }

    @D60.l
    public final java.lang.String isSuccess() {
        return this.isSuccess;
    }

    @D60.l
    public java.lang.String toString() {
        return "ImageLoadMetricsData(callImageShowTime=" + this.callImageShowTime + ", loadStartTime=" + this.loadStartTime + ", decodeEndTime=" + this.decodeEndTime + ", requestEndTime=" + this.requestEndTime + ", width=" + this.width + ", height=" + this.height + ", cacheType=" + this.cacheType + ", page=" + this.page + ", tag=" + this.tag + ", fileExt=" + this.fileExt + ", isSuccess=" + this.isSuccess + ", platform=" + this.platform + ", fileSize=" + this.fileSize + ", imageUrl=" + this.imageUrl + ')';
    }

    public /* synthetic */ ImageLoadMetricsData(long j, long j2, long j3, long j4, java.lang.Integer num, java.lang.Integer num2, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, long j5, java.lang.String str7, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : num2, str, (i & 128) != 0 ? "" : str2, str3, str4, str5, (i & 2048) != 0 ? com.mihoyo.metrics.bean.PlatformConstant.NATIVE : str6, j5, str7);
    }
}
