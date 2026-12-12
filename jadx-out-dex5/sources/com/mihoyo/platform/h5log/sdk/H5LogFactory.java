package com.mihoyo.platform.h5log.sdk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class H5LogFactory {

    @D60.l
    public static final com.mihoyo.platform.h5log.sdk.H5LogFactory INSTANCE = new com.mihoyo.platform.h5log.sdk.H5LogFactory();

    private H5LogFactory() {
    }

    @kz.n
    @D60.l
    public static final com.mihoyo.platform.h5log.sdk.IH5LogReportModule getInstance(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "alias");
        return com.mihoyo.platform.h5log.sdk.H5LogReport.Companion.getInstance(str);
    }
}
