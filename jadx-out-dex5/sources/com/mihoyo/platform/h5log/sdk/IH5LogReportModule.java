package com.mihoyo.platform.h5log.sdk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface IH5LogReportModule extends com.mihoyo.platform.h5log.sdk.IReportModule {
    void alarm(int i, @D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.util.Map<java.lang.String, ? extends java.lang.Object> map);

    void setDeviceFp(@D60.l java.lang.String str);

    void setUp(@D60.l android.content.Context context, @D60.l com.mihoyo.platform.h5log.sdk.ReportConfig reportConfig, @D60.l com.mihoyo.platform.h5log.sdk.BaseParams baseParams);
}
