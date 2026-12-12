package com.mihoyo.hyperion.web2.bean;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ImageListItemBean {
    public static final int $stable = 8;

    @D60.l
    private java.lang.String format;
    private int height;

    @D60.l
    private java.lang.String size;

    @D60.l
    private java.lang.String url;
    private int width;

    public ImageListItemBean() {
        this(null, 0, 0, null, null, 31, null);
    }

    public static /* synthetic */ com.mihoyo.hyperion.web2.bean.ImageListItemBean copy$default(com.mihoyo.hyperion.web2.bean.ImageListItemBean imageListItemBean, java.lang.String str, int i, int i2, java.lang.String str2, java.lang.String str3, int i3, java.lang.Object obj) {
        if ((i3 & 1) != 0) {
            str = imageListItemBean.url;
        }
        if ((i3 & 2) != 0) {
            i = imageListItemBean.height;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            i2 = imageListItemBean.width;
        }
        int i5 = i2;
        if ((i3 & 8) != 0) {
            str2 = imageListItemBean.format;
        }
        java.lang.String str4 = str2;
        if ((i3 & 16) != 0) {
            str3 = imageListItemBean.size;
        }
        return imageListItemBean.copy(str, i4, i5, str4, str3);
    }

    @D60.l
    public final java.lang.String component1() {
        return this.url;
    }

    public final int component2() {
        return this.height;
    }

    public final int component3() {
        return this.width;
    }

    @D60.l
    public final java.lang.String component4() {
        return this.format;
    }

    @D60.l
    public final java.lang.String component5() {
        return this.size;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.ImageListItemBean copy(@D60.l java.lang.String str, int i, int i2, @D60.l java.lang.String str2, @D60.l java.lang.String str3) {
        kotlin.jvm.internal.K.p(str, "url");
        kotlin.jvm.internal.K.p(str2, e60.C0802s.t);
        kotlin.jvm.internal.K.p(str3, "size");
        return new com.mihoyo.hyperion.web2.bean.ImageListItemBean(str, i, i2, str2, str3);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.hyperion.web2.bean.ImageListItemBean)) {
            return false;
        }
        com.mihoyo.hyperion.web2.bean.ImageListItemBean imageListItemBean = (com.mihoyo.hyperion.web2.bean.ImageListItemBean) obj;
        return kotlin.jvm.internal.K.g(this.url, imageListItemBean.url) && this.height == imageListItemBean.height && this.width == imageListItemBean.width && kotlin.jvm.internal.K.g(this.format, imageListItemBean.format) && kotlin.jvm.internal.K.g(this.size, imageListItemBean.size);
    }

    @D60.l
    public final java.lang.String getFormat() {
        return this.format;
    }

    public final int getHeight() {
        return this.height;
    }

    @D60.l
    public final java.lang.String getSize() {
        return this.size;
    }

    @D60.l
    public final java.lang.String getUrl() {
        return this.url;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (((((((this.url.hashCode() * 31) + java.lang.Integer.hashCode(this.height)) * 31) + java.lang.Integer.hashCode(this.width)) * 31) + this.format.hashCode()) * 31) + this.size.hashCode();
    }

    public final void setFormat(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.format = str;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setSize(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.size = str;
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
        return "ImageListItemBean(url=" + this.url + ", height=" + this.height + ", width=" + this.width + ", format=" + this.format + ", size=" + this.size + ")";
    }

    public ImageListItemBean(@D60.l java.lang.String str, int i, int i2, @D60.l java.lang.String str2, @D60.l java.lang.String str3) {
        kotlin.jvm.internal.K.p(str, "url");
        kotlin.jvm.internal.K.p(str2, e60.C0802s.t);
        kotlin.jvm.internal.K.p(str3, "size");
        this.url = str;
        this.height = i;
        this.width = i2;
        this.format = str2;
        this.size = str3;
    }

    public /* synthetic */ ImageListItemBean(java.lang.String str, int i, int i2, java.lang.String str2, java.lang.String str3, int i3, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) == 0 ? i2 : 0, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? "" : str3);
    }
}
