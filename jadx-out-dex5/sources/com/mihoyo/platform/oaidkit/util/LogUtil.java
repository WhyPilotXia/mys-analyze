package com.mihoyo.platform.oaidkit.util;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LogUtil {

    @D60.l
    public static final com.mihoyo.platform.oaidkit.util.LogUtil INSTANCE = new com.mihoyo.platform.oaidkit.util.LogUtil();

    @D60.l
    private static final java.lang.String TAG = "OAID-KIT";

    private LogUtil() {
    }

    public final int d(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        return android.util.Log.d(TAG, str);
    }

    public final int e(@D60.l java.lang.String str, @D60.l java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        kotlin.jvm.internal.K.p(th, "tr");
        return android.util.Log.e(TAG, str, th);
    }

    public final int i(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        return android.util.Log.i(TAG, str);
    }

    public final int w(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        return android.util.Log.w(TAG, str);
    }

    public final int w(@D60.l java.lang.String str, @D60.l java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        kotlin.jvm.internal.K.p(th, "tr");
        return android.util.Log.w(TAG, str, th);
    }
}
