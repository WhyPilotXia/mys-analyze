package com.mihoyo.reactlibrary.bean;

@androidx.annotation.Keep
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MHYNetWorkRequestInfo {

    @D60.l
    private final java.util.Map<java.lang.String, java.lang.Object> body;

    @D60.l
    private final java.util.Map<java.lang.String, java.lang.String> header;

    @D60.l
    private com.mihoyo.reactlibrary.bean.RequestMethod method;

    @D60.l
    private java.lang.String preRequestKey;

    @D60.l
    private java.lang.String url;

    public MHYNetWorkRequestInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ com.mihoyo.reactlibrary.bean.MHYNetWorkRequestInfo copy$default(com.mihoyo.reactlibrary.bean.MHYNetWorkRequestInfo mHYNetWorkRequestInfo, java.lang.String str, java.util.Map map, java.util.Map map2, java.lang.String str2, com.mihoyo.reactlibrary.bean.RequestMethod requestMethod, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = mHYNetWorkRequestInfo.url;
        }
        if ((i & 2) != 0) {
            map = mHYNetWorkRequestInfo.body;
        }
        java.util.Map map3 = map;
        if ((i & 4) != 0) {
            map2 = mHYNetWorkRequestInfo.header;
        }
        java.util.Map map4 = map2;
        if ((i & 8) != 0) {
            str2 = mHYNetWorkRequestInfo.preRequestKey;
        }
        java.lang.String str3 = str2;
        if ((i & 16) != 0) {
            requestMethod = mHYNetWorkRequestInfo.method;
        }
        return mHYNetWorkRequestInfo.copy(str, map3, map4, str3, requestMethod);
    }

    @D60.l
    public final java.lang.String component1() {
        return this.url;
    }

    @D60.l
    public final java.util.Map<java.lang.String, java.lang.Object> component2() {
        return this.body;
    }

    @D60.l
    public final java.util.Map<java.lang.String, java.lang.String> component3() {
        return this.header;
    }

    @D60.l
    public final java.lang.String component4() {
        return this.preRequestKey;
    }

    @D60.l
    public final com.mihoyo.reactlibrary.bean.RequestMethod component5() {
        return this.method;
    }

    @D60.l
    public final com.mihoyo.reactlibrary.bean.MHYNetWorkRequestInfo copy(@D60.l java.lang.String str, @D60.l java.util.Map<java.lang.String, ? extends java.lang.Object> map, @D60.l java.util.Map<java.lang.String, java.lang.String> map2, @D60.l java.lang.String str2, @D60.l com.mihoyo.reactlibrary.bean.RequestMethod requestMethod) {
        kotlin.jvm.internal.K.p(str, "url");
        kotlin.jvm.internal.K.p(map, "body");
        kotlin.jvm.internal.K.p(map2, "header");
        kotlin.jvm.internal.K.p(str2, ht.c.c);
        kotlin.jvm.internal.K.p(requestMethod, "method");
        return new com.mihoyo.reactlibrary.bean.MHYNetWorkRequestInfo(str, map, map2, str2, requestMethod);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.reactlibrary.bean.MHYNetWorkRequestInfo)) {
            return false;
        }
        com.mihoyo.reactlibrary.bean.MHYNetWorkRequestInfo mHYNetWorkRequestInfo = (com.mihoyo.reactlibrary.bean.MHYNetWorkRequestInfo) obj;
        return kotlin.jvm.internal.K.g(this.url, mHYNetWorkRequestInfo.url) && kotlin.jvm.internal.K.g(this.body, mHYNetWorkRequestInfo.body) && kotlin.jvm.internal.K.g(this.header, mHYNetWorkRequestInfo.header) && kotlin.jvm.internal.K.g(this.preRequestKey, mHYNetWorkRequestInfo.preRequestKey) && this.method == mHYNetWorkRequestInfo.method;
    }

    @D60.l
    public final java.util.Map<java.lang.String, java.lang.Object> getBody() {
        return this.body;
    }

    @D60.l
    public final java.util.Map<java.lang.String, java.lang.String> getHeader() {
        return this.header;
    }

    @D60.l
    public final com.mihoyo.reactlibrary.bean.RequestMethod getMethod() {
        return this.method;
    }

    @D60.l
    public final java.lang.String getPreRequestKey() {
        return this.preRequestKey;
    }

    @D60.l
    public final java.lang.String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((((this.url.hashCode() * 31) + this.body.hashCode()) * 31) + this.header.hashCode()) * 31) + this.preRequestKey.hashCode()) * 31) + this.method.hashCode();
    }

    public final boolean isValid() {
        return this.url.length() > 0;
    }

    public final void setMethod(@D60.l com.mihoyo.reactlibrary.bean.RequestMethod requestMethod) {
        kotlin.jvm.internal.K.p(requestMethod, "<set-?>");
        this.method = requestMethod;
    }

    public final void setPreRequestKey(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.preRequestKey = str;
    }

    public final void setUrl(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.url = str;
    }

    @D60.l
    public java.lang.String toString() {
        return "MHYNetWorkRequestInfo(url=" + this.url + ", body=" + this.body + ", header=" + this.header + ", preRequestKey=" + this.preRequestKey + ", method=" + this.method + ")";
    }

    public MHYNetWorkRequestInfo(@D60.l java.lang.String str, @D60.l java.util.Map<java.lang.String, ? extends java.lang.Object> map, @D60.l java.util.Map<java.lang.String, java.lang.String> map2, @D60.l java.lang.String str2, @D60.l com.mihoyo.reactlibrary.bean.RequestMethod requestMethod) {
        kotlin.jvm.internal.K.p(str, "url");
        kotlin.jvm.internal.K.p(map, "body");
        kotlin.jvm.internal.K.p(map2, "header");
        kotlin.jvm.internal.K.p(str2, ht.c.c);
        kotlin.jvm.internal.K.p(requestMethod, "method");
        this.url = str;
        this.body = map;
        this.header = map2;
        this.preRequestKey = str2;
        this.method = requestMethod;
    }

    public /* synthetic */ MHYNetWorkRequestInfo(java.lang.String str, java.util.Map map, java.util.Map map2, java.lang.String str2, com.mihoyo.reactlibrary.bean.RequestMethod requestMethod, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? Ny.o0.z() : map, (i & 4) != 0 ? Ny.o0.z() : map2, (i & 8) == 0 ? str2 : "", (i & 16) != 0 ? com.mihoyo.reactlibrary.bean.RequestMethod.GET : requestMethod);
    }
}
