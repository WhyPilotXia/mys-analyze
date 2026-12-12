package com.mihoyo.hyperion.video.bean;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ResolutionBean {
    public static final int $stable = 8;

    @com.google.gson.annotations.SerializedName("bitrate")
    private int bitRate;

    @com.google.gson.annotations.SerializedName("definition")
    @D60.l
    private java.lang.String definition;

    @com.google.gson.annotations.SerializedName(e60.C0802s.t)
    @D60.l
    private java.lang.String format;

    @com.google.gson.annotations.SerializedName("height")
    private int height;

    @com.google.gson.annotations.SerializedName("label")
    @D60.l
    private java.lang.String label;

    @com.google.gson.annotations.SerializedName("size")
    private long size;

    @com.google.gson.annotations.SerializedName("url")
    @D60.l
    private java.lang.String url;

    @com.google.gson.annotations.SerializedName("width")
    private int width;

    public ResolutionBean() {
        this(0, null, null, 0, null, 0L, null, 0, 255, null);
    }

    public final int component1() {
        return this.bitRate;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.definition;
    }

    @D60.l
    public final java.lang.String component3() {
        return this.format;
    }

    public final int component4() {
        return this.height;
    }

    @D60.l
    public final java.lang.String component5() {
        return this.label;
    }

    public final long component6() {
        return this.size;
    }

    @D60.l
    public final java.lang.String component7() {
        return this.url;
    }

    public final int component8() {
        return this.width;
    }

    @D60.l
    public final com.mihoyo.hyperion.video.bean.ResolutionBean copy(int i, @D60.l java.lang.String str, @D60.l java.lang.String str2, int i2, @D60.l java.lang.String str3, long j, @D60.l java.lang.String str4, int i3) {
        kotlin.jvm.internal.K.p(str, "definition");
        kotlin.jvm.internal.K.p(str2, e60.C0802s.t);
        kotlin.jvm.internal.K.p(str3, "label");
        kotlin.jvm.internal.K.p(str4, "url");
        return new com.mihoyo.hyperion.video.bean.ResolutionBean(i, str, str2, i2, str3, j, str4, i3);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.hyperion.video.bean.ResolutionBean)) {
            return false;
        }
        com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean = (com.mihoyo.hyperion.video.bean.ResolutionBean) obj;
        return this.bitRate == resolutionBean.bitRate && kotlin.jvm.internal.K.g(this.definition, resolutionBean.definition) && kotlin.jvm.internal.K.g(this.format, resolutionBean.format) && this.height == resolutionBean.height && kotlin.jvm.internal.K.g(this.label, resolutionBean.label) && this.size == resolutionBean.size && kotlin.jvm.internal.K.g(this.url, resolutionBean.url) && this.width == resolutionBean.width;
    }

    public final int getBitRate() {
        return this.bitRate;
    }

    @D60.l
    public final java.lang.String getDefinition() {
        return this.definition;
    }

    @D60.l
    public final java.lang.String getFormat() {
        return this.format;
    }

    public final int getHeight() {
        return this.height;
    }

    @D60.l
    public final java.lang.String getLabel() {
        return this.label;
    }

    public final long getSize() {
        return this.size;
    }

    @D60.l
    public final java.lang.String getUrl() {
        return this.url;
    }

    public final float getVideoWHRadio() {
        return this.width / this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (((((((((((((java.lang.Integer.hashCode(this.bitRate) * 31) + this.definition.hashCode()) * 31) + this.format.hashCode()) * 31) + java.lang.Integer.hashCode(this.height)) * 31) + this.label.hashCode()) * 31) + java.lang.Long.hashCode(this.size)) * 31) + this.url.hashCode()) * 31) + java.lang.Integer.hashCode(this.width);
    }

    public final void setBitRate(int i) {
        this.bitRate = i;
    }

    public final void setDefinition(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.definition = str;
    }

    public final void setFormat(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.format = str;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setLabel(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.label = str;
    }

    public final void setSize(long j) {
        this.size = j;
    }

    public final void setUrl(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.url = str;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    @D60.l
    public java.lang.String toString() {
        return "ResolutionBean(bitRate=" + this.bitRate + ", definition=" + this.definition + ", format=" + this.format + ", height=" + this.height + ", label=" + this.label + ", size=" + this.size + ", url=" + this.url + ", width=" + this.width + ")";
    }

    public ResolutionBean(int i, @D60.l java.lang.String str, @D60.l java.lang.String str2, int i2, @D60.l java.lang.String str3, long j, @D60.l java.lang.String str4, int i3) {
        kotlin.jvm.internal.K.p(str, "definition");
        kotlin.jvm.internal.K.p(str2, e60.C0802s.t);
        kotlin.jvm.internal.K.p(str3, "label");
        kotlin.jvm.internal.K.p(str4, "url");
        this.bitRate = i;
        this.definition = str;
        this.format = str2;
        this.height = i2;
        this.label = str3;
        this.size = j;
        this.url = str4;
        this.width = i3;
    }

    public /* synthetic */ ResolutionBean(int i, java.lang.String str, java.lang.String str2, int i2, java.lang.String str3, long j, java.lang.String str4, int i3, int i4, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? "" : str2, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? "" : str3, (i4 & 32) != 0 ? 0L : j, (i4 & 64) == 0 ? str4 : "", (i4 & 128) == 0 ? i3 : 0);
    }
}
