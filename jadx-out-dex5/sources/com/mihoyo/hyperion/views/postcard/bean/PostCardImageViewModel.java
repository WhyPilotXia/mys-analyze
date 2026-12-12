package com.mihoyo.hyperion.views.postcard.bean;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PostCardImageViewModel {
    public static final int $stable = 8;
    private final int height;

    @D60.l
    private final com.mihoyo.hyperion.model.bean.common.ImageBean image;

    @D60.l
    private kotlin.jvm.functions.Function0<Ky.N0> imageClickCallback;
    private final int imageCount;

    @D60.l
    private final kotlin.jvm.functions.Function1<java.lang.String, Ky.N0> imageLoadFinishCallback;
    private final boolean isDynamicImage;
    private final int leftBottomRadius;
    private final int leftTopRadius;

    @D60.l
    private final java.lang.String metricsId;
    private final int rightBottomRadius;
    private final int rightTopRadius;

    @D60.l
    private final android.widget.ImageView.ScaleType scaleType;

    @D60.l
    private final java.lang.String trackPageName;

    @D60.l
    private final java.lang.String trackPageTag;
    private final int width;

    /* JADX WARN: Multi-variable type inference failed */
    public PostCardImageViewModel(@D60.l com.mihoyo.hyperion.model.bean.common.ImageBean imageBean, boolean z, int i, int i2, @D60.l android.widget.ImageView.ScaleType scaleType, int i3, int i4, int i5, int i6, int i7, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l kotlin.jvm.functions.Function0<Ky.N0> function0, @D60.l kotlin.jvm.functions.Function1<? super java.lang.String, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(imageBean, "image");
        kotlin.jvm.internal.K.p(scaleType, "scaleType");
        kotlin.jvm.internal.K.p(str, "trackPageName");
        kotlin.jvm.internal.K.p(str2, "trackPageTag");
        kotlin.jvm.internal.K.p(str3, "metricsId");
        kotlin.jvm.internal.K.p(function0, "imageClickCallback");
        kotlin.jvm.internal.K.p(function1, "imageLoadFinishCallback");
        this.image = imageBean;
        this.isDynamicImage = z;
        this.height = i;
        this.width = i2;
        this.scaleType = scaleType;
        this.leftTopRadius = i3;
        this.rightTopRadius = i4;
        this.leftBottomRadius = i5;
        this.rightBottomRadius = i6;
        this.imageCount = i7;
        this.trackPageName = str;
        this.trackPageTag = str2;
        this.metricsId = str3;
        this.imageClickCallback = function0;
        this.imageLoadFinishCallback = function1;
    }

    public final int getHeight() {
        return this.height;
    }

    @D60.l
    public final com.mihoyo.hyperion.model.bean.common.ImageBean getImage() {
        return this.image;
    }

    @D60.l
    public final kotlin.jvm.functions.Function0<Ky.N0> getImageClickCallback() {
        return this.imageClickCallback;
    }

    public final int getImageCount() {
        return this.imageCount;
    }

    @D60.l
    public final kotlin.jvm.functions.Function1<java.lang.String, Ky.N0> getImageLoadFinishCallback() {
        return this.imageLoadFinishCallback;
    }

    public final int getLeftBottomRadius() {
        return this.leftBottomRadius;
    }

    public final int getLeftTopRadius() {
        return this.leftTopRadius;
    }

    @D60.l
    public final java.lang.String getMetricsId() {
        return this.metricsId;
    }

    public final int getRightBottomRadius() {
        return this.rightBottomRadius;
    }

    public final int getRightTopRadius() {
        return this.rightTopRadius;
    }

    @D60.l
    public final android.widget.ImageView.ScaleType getScaleType() {
        return this.scaleType;
    }

    @D60.l
    public final java.lang.String getTrackPageName() {
        return this.trackPageName;
    }

    @D60.l
    public final java.lang.String getTrackPageTag() {
        return this.trackPageTag;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isDynamicImage() {
        return this.isDynamicImage;
    }

    public final void setImageClickCallback(@D60.l kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(function0, "<set-?>");
        this.imageClickCallback = function0;
    }
}
