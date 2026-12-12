package com.mihoyo.hyperion.web2.bean;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class JSShareInfoBean {
    public static final int $stable = 8;

    @D60.l
    private java.lang.String description;

    @D60.l
    private java.lang.String image_base64;

    @D60.l
    private java.lang.String image_url;

    @D60.l
    private java.lang.String link;
    private final boolean preview;
    private final boolean save_img;

    @D60.l
    private java.lang.String title;

    @D60.l
    private final java.lang.String url;

    public JSShareInfoBean() {
        this(null, null, null, null, null, false, false, null, 255, null);
    }

    @D60.l
    public final java.lang.String component1() {
        return this.title;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.description;
    }

    @D60.l
    public final java.lang.String component3() {
        return this.link;
    }

    @D60.l
    public final java.lang.String component4() {
        return this.image_url;
    }

    @D60.l
    public final java.lang.String component5() {
        return this.image_base64;
    }

    public final boolean component6() {
        return this.preview;
    }

    public final boolean component7() {
        return this.save_img;
    }

    @D60.l
    public final java.lang.String component8() {
        return this.url;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.JSShareInfoBean copy(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, boolean z, boolean z2, @D60.l java.lang.String str6) {
        kotlin.jvm.internal.K.p(str, "title");
        kotlin.jvm.internal.K.p(str2, "description");
        kotlin.jvm.internal.K.p(str3, "link");
        kotlin.jvm.internal.K.p(str4, "image_url");
        kotlin.jvm.internal.K.p(str5, "image_base64");
        kotlin.jvm.internal.K.p(str6, "url");
        return new com.mihoyo.hyperion.web2.bean.JSShareInfoBean(str, str2, str3, str4, str5, z, z2, str6);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.hyperion.web2.bean.JSShareInfoBean)) {
            return false;
        }
        com.mihoyo.hyperion.web2.bean.JSShareInfoBean jSShareInfoBean = (com.mihoyo.hyperion.web2.bean.JSShareInfoBean) obj;
        return kotlin.jvm.internal.K.g(this.title, jSShareInfoBean.title) && kotlin.jvm.internal.K.g(this.description, jSShareInfoBean.description) && kotlin.jvm.internal.K.g(this.link, jSShareInfoBean.link) && kotlin.jvm.internal.K.g(this.image_url, jSShareInfoBean.image_url) && kotlin.jvm.internal.K.g(this.image_base64, jSShareInfoBean.image_base64) && this.preview == jSShareInfoBean.preview && this.save_img == jSShareInfoBean.save_img && kotlin.jvm.internal.K.g(this.url, jSShareInfoBean.url);
    }

    @D60.l
    public final java.lang.String getDescription() {
        return this.description;
    }

    @D60.l
    public final java.lang.String getImage_base64() {
        return this.image_base64;
    }

    @D60.l
    public final java.lang.String getImage_url() {
        return this.image_url;
    }

    @D60.l
    public final java.lang.String getLink() {
        return this.link;
    }

    public final boolean getPreview() {
        return this.preview;
    }

    public final boolean getSave_img() {
        return this.save_img;
    }

    @D60.l
    public final java.lang.String getTitle() {
        return this.title;
    }

    @D60.l
    public final java.lang.String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((((((((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.link.hashCode()) * 31) + this.image_url.hashCode()) * 31) + this.image_base64.hashCode()) * 31) + java.lang.Boolean.hashCode(this.preview)) * 31) + java.lang.Boolean.hashCode(this.save_img)) * 31) + this.url.hashCode();
    }

    public final void setDescription(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.description = str;
    }

    public final void setImage_base64(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.image_base64 = str;
    }

    public final void setImage_url(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.image_url = str;
    }

    public final void setLink(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.link = str;
    }

    public final void setTitle(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.title = str;
    }

    @D60.l
    public java.lang.String toString() {
        return "JSShareInfoBean(title=" + this.title + ", description=" + this.description + ", link=" + this.link + ", image_url=" + this.image_url + ", image_base64=" + this.image_base64 + ", preview=" + this.preview + ", save_img=" + this.save_img + ", url=" + this.url + ")";
    }

    public JSShareInfoBean(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, boolean z, boolean z2, @D60.l java.lang.String str6) {
        kotlin.jvm.internal.K.p(str, "title");
        kotlin.jvm.internal.K.p(str2, "description");
        kotlin.jvm.internal.K.p(str3, "link");
        kotlin.jvm.internal.K.p(str4, "image_url");
        kotlin.jvm.internal.K.p(str5, "image_base64");
        kotlin.jvm.internal.K.p(str6, "url");
        this.title = str;
        this.description = str2;
        this.link = str3;
        this.image_url = str4;
        this.image_base64 = str5;
        this.preview = z;
        this.save_img = z2;
        this.url = str6;
    }

    public /* synthetic */ JSShareInfoBean(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, boolean z, boolean z2, java.lang.String str6, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? false : z, (i & 64) != 0 ? true : z2, (i & 128) == 0 ? str6 : "");
    }
}
