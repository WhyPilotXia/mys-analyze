package com.mihoyo.platform.h5log.sdk;

@kotlin.jvm.internal.r0({"SMAP\nEntities.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Entities.kt\ncom/mihoyo/platform/h5log/sdk/EntitiesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,125:1\n1#2:126\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class EntitiesKt {

    @D60.l
    private static final java.text.SimpleDateFormat mRecordLogTimeDataFormat;

    static {
        java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", java.util.Locale.CHINA);
        simpleDateFormat.setTimeZone(java.util.TimeZone.getTimeZone("GMT+8:00"));
        mRecordLogTimeDataFormat = simpleDateFormat;
    }
}
