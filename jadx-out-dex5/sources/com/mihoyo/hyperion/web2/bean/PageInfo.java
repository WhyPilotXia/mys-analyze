package com.mihoyo.hyperion.web2.bean;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PageInfo {
    public static final int $stable = 8;

    @com.google.gson.annotations.SerializedName("extra_info")
    @D60.l
    private java.util.Map<java.lang.String, java.lang.String> extraInfo;

    @D60.l
    private java.lang.String page_id;

    @D60.l
    private java.lang.String page_name;

    @D60.l
    private java.lang.String page_path;

    @D60.l
    private java.lang.String page_type;

    @D60.l
    private java.lang.String source_id;

    @D60.l
    private java.lang.String source_name;

    @D60.l
    private java.lang.String source_path;

    @D60.l
    private java.lang.String sub_page_name;

    @D60.l
    private java.lang.String sub_page_path;

    public PageInfo() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    @D60.l
    public final java.lang.String component1() {
        return this.page_id;
    }

    @D60.l
    public final java.util.Map<java.lang.String, java.lang.String> component10() {
        return this.extraInfo;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.page_name;
    }

    @D60.l
    public final java.lang.String component3() {
        return this.page_path;
    }

    @D60.l
    public final java.lang.String component4() {
        return this.page_type;
    }

    @D60.l
    public final java.lang.String component5() {
        return this.source_id;
    }

    @D60.l
    public final java.lang.String component6() {
        return this.source_name;
    }

    @D60.l
    public final java.lang.String component7() {
        return this.source_path;
    }

    @D60.l
    public final java.lang.String component8() {
        return this.sub_page_name;
    }

    @D60.l
    public final java.lang.String component9() {
        return this.sub_page_path;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.PageInfo copy(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, @D60.l java.lang.String str7, @D60.l java.lang.String str8, @D60.l java.lang.String str9, @D60.l java.util.Map<java.lang.String, java.lang.String> map) {
        kotlin.jvm.internal.K.p(str, "page_id");
        kotlin.jvm.internal.K.p(str2, "page_name");
        kotlin.jvm.internal.K.p(str3, "page_path");
        kotlin.jvm.internal.K.p(str4, "page_type");
        kotlin.jvm.internal.K.p(str5, "source_id");
        kotlin.jvm.internal.K.p(str6, "source_name");
        kotlin.jvm.internal.K.p(str7, "source_path");
        kotlin.jvm.internal.K.p(str8, "sub_page_name");
        kotlin.jvm.internal.K.p(str9, "sub_page_path");
        kotlin.jvm.internal.K.p(map, "extraInfo");
        return new com.mihoyo.hyperion.web2.bean.PageInfo(str, str2, str3, str4, str5, str6, str7, str8, str9, map);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.hyperion.web2.bean.PageInfo)) {
            return false;
        }
        com.mihoyo.hyperion.web2.bean.PageInfo pageInfo = (com.mihoyo.hyperion.web2.bean.PageInfo) obj;
        return kotlin.jvm.internal.K.g(this.page_id, pageInfo.page_id) && kotlin.jvm.internal.K.g(this.page_name, pageInfo.page_name) && kotlin.jvm.internal.K.g(this.page_path, pageInfo.page_path) && kotlin.jvm.internal.K.g(this.page_type, pageInfo.page_type) && kotlin.jvm.internal.K.g(this.source_id, pageInfo.source_id) && kotlin.jvm.internal.K.g(this.source_name, pageInfo.source_name) && kotlin.jvm.internal.K.g(this.source_path, pageInfo.source_path) && kotlin.jvm.internal.K.g(this.sub_page_name, pageInfo.sub_page_name) && kotlin.jvm.internal.K.g(this.sub_page_path, pageInfo.sub_page_path) && kotlin.jvm.internal.K.g(this.extraInfo, pageInfo.extraInfo);
    }

    @D60.l
    public final java.util.Map<java.lang.String, java.lang.String> getExtraInfo() {
        return this.extraInfo;
    }

    @D60.l
    public final java.lang.String getPage_id() {
        return this.page_id;
    }

    @D60.l
    public final java.lang.String getPage_name() {
        return this.page_name;
    }

    @D60.l
    public final java.lang.String getPage_path() {
        return this.page_path;
    }

    @D60.l
    public final java.lang.String getPage_type() {
        return this.page_type;
    }

    @D60.l
    public final java.lang.String getSource_id() {
        return this.source_id;
    }

    @D60.l
    public final java.lang.String getSource_name() {
        return this.source_name;
    }

    @D60.l
    public final java.lang.String getSource_path() {
        return this.source_path;
    }

    @D60.l
    public final java.lang.String getSub_page_name() {
        return this.sub_page_name;
    }

    @D60.l
    public final java.lang.String getSub_page_path() {
        return this.sub_page_path;
    }

    public int hashCode() {
        return (((((((((((((((((this.page_id.hashCode() * 31) + this.page_name.hashCode()) * 31) + this.page_path.hashCode()) * 31) + this.page_type.hashCode()) * 31) + this.source_id.hashCode()) * 31) + this.source_name.hashCode()) * 31) + this.source_path.hashCode()) * 31) + this.sub_page_name.hashCode()) * 31) + this.sub_page_path.hashCode()) * 31) + this.extraInfo.hashCode();
    }

    public final void setExtraInfo(@D60.l java.util.Map<java.lang.String, java.lang.String> map) {
        kotlin.jvm.internal.K.p(map, "<set-?>");
        this.extraInfo = map;
    }

    public final void setPage_id(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.page_id = str;
    }

    public final void setPage_name(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.page_name = str;
    }

    public final void setPage_path(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.page_path = str;
    }

    public final void setPage_type(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.page_type = str;
    }

    public final void setSource_id(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.source_id = str;
    }

    public final void setSource_name(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.source_name = str;
    }

    public final void setSource_path(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.source_path = str;
    }

    public final void setSub_page_name(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.sub_page_name = str;
    }

    public final void setSub_page_path(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.sub_page_path = str;
    }

    @D60.l
    public java.lang.String toString() {
        return "PageInfo(page_id=" + this.page_id + ", page_name=" + this.page_name + ", page_path=" + this.page_path + ", page_type=" + this.page_type + ", source_id=" + this.source_id + ", source_name=" + this.source_name + ", source_path=" + this.source_path + ", sub_page_name=" + this.sub_page_name + ", sub_page_path=" + this.sub_page_path + ", extraInfo=" + this.extraInfo + ")";
    }

    public PageInfo(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, @D60.l java.lang.String str7, @D60.l java.lang.String str8, @D60.l java.lang.String str9, @D60.l java.util.Map<java.lang.String, java.lang.String> map) {
        kotlin.jvm.internal.K.p(str, "page_id");
        kotlin.jvm.internal.K.p(str2, "page_name");
        kotlin.jvm.internal.K.p(str3, "page_path");
        kotlin.jvm.internal.K.p(str4, "page_type");
        kotlin.jvm.internal.K.p(str5, "source_id");
        kotlin.jvm.internal.K.p(str6, "source_name");
        kotlin.jvm.internal.K.p(str7, "source_path");
        kotlin.jvm.internal.K.p(str8, "sub_page_name");
        kotlin.jvm.internal.K.p(str9, "sub_page_path");
        kotlin.jvm.internal.K.p(map, "extraInfo");
        this.page_id = str;
        this.page_name = str2;
        this.page_path = str3;
        this.page_type = str4;
        this.source_id = str5;
        this.source_name = str6;
        this.source_path = str7;
        this.sub_page_name = str8;
        this.sub_page_path = str9;
        this.extraInfo = map;
    }

    public /* synthetic */ PageInfo(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7, java.lang.String str8, java.lang.String str9, java.util.Map map, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8, (i & 256) == 0 ? str9 : "", (i & 512) != 0 ? new java.util.HashMap() : map);
    }
}
