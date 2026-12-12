package com.mihoyo.platform.utilities;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PreferenceUtils {

    @D60.l
    public static final com.mihoyo.platform.utilities.PreferenceUtils INSTANCE = new com.mihoyo.platform.utilities.PreferenceUtils();

    private PreferenceUtils() {
    }

    public final void clear(@D60.l android.content.Context context, @D60.l java.lang.String str) {
        android.content.SharedPreferences.Editor editorEdit;
        android.content.SharedPreferences.Editor editorClear;
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "spName");
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorClear = editorEdit.clear()) == null) {
            return;
        }
        editorClear.apply();
    }

    public final boolean containsKey(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "spName");
        kotlin.jvm.internal.K.p(str2, "key");
        return context.getSharedPreferences(str, 0).contains(str2);
    }

    public final boolean getBoolean(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "spName");
        kotlin.jvm.internal.K.p(str2, "key");
        return context.getSharedPreferences(str, 0).getBoolean(str2, false);
    }

    public final int getInt(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "spName");
        kotlin.jvm.internal.K.p(str2, "key");
        return context.getSharedPreferences(str, 0).getInt(str2, -1);
    }

    public final long getLong(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "spName");
        kotlin.jvm.internal.K.p(str2, "key");
        return context.getSharedPreferences(str, 0).getLong(str2, -1L);
    }

    @D60.m
    public final java.lang.String getString(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "spName");
        kotlin.jvm.internal.K.p(str2, "key");
        return context.getSharedPreferences(str, 0).getString(str2, "");
    }

    public final void remove(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "spName");
        kotlin.jvm.internal.K.p(str2, "key");
        context.getSharedPreferences(str, 0).edit().remove(str2).apply();
    }

    public final boolean removeString(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "spName");
        kotlin.jvm.internal.K.p(str2, "key");
        return context.getSharedPreferences(str, 0).edit().remove(str2).commit();
    }

    public final boolean saveBoolean(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2, boolean z) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "spName");
        kotlin.jvm.internal.K.p(str2, "key");
        return context.getSharedPreferences(str, 0).edit().putBoolean(str2, z).commit();
    }

    public final boolean saveInt(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2, int i) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "spName");
        kotlin.jvm.internal.K.p(str2, "key");
        return context.getSharedPreferences(str, 0).edit().putInt(str2, i).commit();
    }

    public final boolean saveLong(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2, long j) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "spName");
        kotlin.jvm.internal.K.p(str2, "key");
        return context.getSharedPreferences(str, 0).edit().putLong(str2, j).commit();
    }

    public final boolean saveString(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "spName");
        kotlin.jvm.internal.K.p(str2, "key");
        kotlin.jvm.internal.K.p(str3, "value");
        return context.getSharedPreferences(str, 0).edit().putString(str2, str3).commit();
    }
}
