package com.mihoyo.platform.oaidkit.util;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class SPUtil {

    @D60.l
    private static final java.lang.String AAID_KEY = "aaid_key";

    @D60.l
    public static final com.mihoyo.platform.oaidkit.util.SPUtil INSTANCE = new com.mihoyo.platform.oaidkit.util.SPUtil();

    @D60.l
    private static final java.lang.String OAID_KEY = "oaid_key";

    @D60.l
    private static final java.lang.String VAID_KEY = "vaid_key";
    private static android.content.SharedPreferences sp;

    private SPUtil() {
    }

    public final void clear() {
        android.content.SharedPreferences sharedPreferences = sp;
        if (sharedPreferences == null) {
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.d("sputil is not init");
            return;
        }
        if (sharedPreferences == null) {
            kotlin.jvm.internal.K.S("sp");
            sharedPreferences = null;
        }
        sharedPreferences.edit().clear().apply();
    }

    @D60.l
    public final java.lang.String getAAID() {
        android.content.SharedPreferences sharedPreferences = sp;
        if (sharedPreferences == null) {
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.d("sputil is not init");
            return "";
        }
        if (sharedPreferences == null) {
            kotlin.jvm.internal.K.S("sp");
            sharedPreferences = null;
        }
        java.lang.String string = sharedPreferences.getString(AAID_KEY, "");
        return string == null ? "" : string;
    }

    @D60.l
    public final java.lang.String getOAID() {
        android.content.SharedPreferences sharedPreferences = sp;
        if (sharedPreferences == null) {
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.d("sputil is not init");
            return "";
        }
        if (sharedPreferences == null) {
            kotlin.jvm.internal.K.S("sp");
            sharedPreferences = null;
        }
        java.lang.String string = sharedPreferences.getString(OAID_KEY, "");
        return string == null ? "" : string;
    }

    @D60.l
    public final java.lang.String getVAID() {
        android.content.SharedPreferences sharedPreferences = sp;
        if (sharedPreferences == null) {
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.d("sputil is not init");
            return "";
        }
        if (sharedPreferences == null) {
            kotlin.jvm.internal.K.S("sp");
            sharedPreferences = null;
        }
        java.lang.String string = sharedPreferences.getString(VAID_KEY, "");
        return string == null ? "" : string;
    }

    public final void init(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences("SDK_OAIDKIT", 0);
        kotlin.jvm.internal.K.o(sharedPreferences, "context.getSharedPrefere…T\", Context.MODE_PRIVATE)");
        sp = sharedPreferences;
    }

    public final void saveAAID(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "value");
        android.content.SharedPreferences sharedPreferences = sp;
        if (sharedPreferences == null) {
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.d("sputil is not init");
            return;
        }
        if (sharedPreferences == null) {
            kotlin.jvm.internal.K.S("sp");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putString(AAID_KEY, str).apply();
    }

    public final void saveOAID(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "value");
        android.content.SharedPreferences sharedPreferences = sp;
        if (sharedPreferences == null) {
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.d("sputil is not init");
            return;
        }
        if (sharedPreferences == null) {
            kotlin.jvm.internal.K.S("sp");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putString(OAID_KEY, str).apply();
    }

    public final void saveVAID(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "value");
        android.content.SharedPreferences sharedPreferences = sp;
        if (sharedPreferences == null) {
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.d("sputil is not init");
            return;
        }
        if (sharedPreferences == null) {
            kotlin.jvm.internal.K.S("sp");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putString(VAID_KEY, str).apply();
    }
}
