package com.mihoyo.hyperion.web2.bean;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CommonInfo {
    public static final int $stable = 8;

    @com.google.gson.annotations.SerializedName("extra_info")
    @D60.l
    private java.util.Map<java.lang.String, java.lang.String> extraInfo;

    /* JADX WARN: Illegal instructions before constructor call */
    public CommonInfo() {
        java.util.Map map = null;
        this(map, 1, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.mihoyo.hyperion.web2.bean.CommonInfo copy$default(com.mihoyo.hyperion.web2.bean.CommonInfo commonInfo, java.util.Map map, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            map = commonInfo.extraInfo;
        }
        return commonInfo.copy(map);
    }

    @D60.l
    public final java.util.Map<java.lang.String, java.lang.String> component1() {
        return this.extraInfo;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.CommonInfo copy(@D60.l java.util.Map<java.lang.String, java.lang.String> map) {
        kotlin.jvm.internal.K.p(map, "extraInfo");
        return new com.mihoyo.hyperion.web2.bean.CommonInfo(map);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof com.mihoyo.hyperion.web2.bean.CommonInfo) && kotlin.jvm.internal.K.g(this.extraInfo, ((com.mihoyo.hyperion.web2.bean.CommonInfo) obj).extraInfo);
    }

    @D60.l
    public final java.util.Map<java.lang.String, java.lang.String> getExtraInfo() {
        return this.extraInfo;
    }

    public int hashCode() {
        return this.extraInfo.hashCode();
    }

    public final void setExtraInfo(@D60.l java.util.Map<java.lang.String, java.lang.String> map) {
        kotlin.jvm.internal.K.p(map, "<set-?>");
        this.extraInfo = map;
    }

    @D60.l
    public java.lang.String toString() {
        return "CommonInfo(extraInfo=" + this.extraInfo + ")";
    }

    public CommonInfo(@D60.l java.util.Map<java.lang.String, java.lang.String> map) {
        kotlin.jvm.internal.K.p(map, "extraInfo");
        this.extraInfo = map;
    }

    public /* synthetic */ CommonInfo(java.util.Map map, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new java.util.HashMap() : map);
    }
}
