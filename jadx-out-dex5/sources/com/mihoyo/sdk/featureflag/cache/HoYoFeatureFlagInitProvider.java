package com.mihoyo.sdk.featureflag.cache;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HoYoFeatureFlagInitProvider extends android.content.ContentProvider {
    @Override // android.content.ContentProvider
    public int delete(@D60.l android.net.Uri uri, @D60.m java.lang.String str, @D60.m java.lang.String[] strArr) {
        kotlin.jvm.internal.K.p(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    @D60.m
    public java.lang.String getType(@D60.l android.net.Uri uri) {
        kotlin.jvm.internal.K.p(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    @D60.m
    public android.net.Uri insert(@D60.l android.net.Uri uri, @D60.m android.content.ContentValues contentValues) {
        kotlin.jvm.internal.K.p(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        android.content.Context context = getContext();
        android.content.Context applicationContext = context != null ? context.getApplicationContext() : null;
        Ct.b.b = applicationContext;
        Ct.b.a = applicationContext;
        return true;
    }

    @Override // android.content.ContentProvider
    @D60.m
    public android.database.Cursor query(@D60.l android.net.Uri uri, @D60.m java.lang.String[] strArr, @D60.m java.lang.String str, @D60.m java.lang.String[] strArr2, @D60.m java.lang.String str2) {
        kotlin.jvm.internal.K.p(uri, "u");
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@D60.l android.net.Uri uri, @D60.m android.content.ContentValues contentValues, @D60.m java.lang.String str, @D60.m java.lang.String[] strArr) {
        kotlin.jvm.internal.K.p(uri, "uri");
        return 0;
    }
}
