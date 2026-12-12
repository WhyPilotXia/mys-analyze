package org.chromium.base;

@Lw.m
@Mw.d("base::android::android_info")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class AndroidInfo {
    public static final java.lang.String a = "AndroidInfo";

    public interface a {
        void a(java.lang.String brand, java.lang.String device, java.lang.String buildId, java.lang.String manufacturer, java.lang.String model, java.lang.String type, java.lang.String board, java.lang.String androidBuildFingerprint, java.lang.String versionIncremental, java.lang.String hardware, java.lang.String codename, java.lang.String socManufacturer, java.lang.String supportedAbis, int sdkInt, boolean isDebugAndroid, java.lang.String securityPatch);
    }

    public static org.chromium.base.IAndroidInfo a() {
        org.chromium.base.IAndroidInfo iAndroidInfo = new org.chromium.base.IAndroidInfo();
        iAndroidInfo.a = c();
        iAndroidInfo.b = b();
        iAndroidInfo.c = android.os.Build.ID;
        iAndroidInfo.d = android.os.Build.BOARD;
        iAndroidInfo.e = android.os.Build.BRAND;
        iAndroidInfo.f = android.os.Build.TYPE;
        iAndroidInfo.g = android.os.Build.VERSION.CODENAME;
        iAndroidInfo.h = android.os.Build.DEVICE;
        iAndroidInfo.i = android.os.Build.HARDWARE;
        iAndroidInfo.j = d();
        iAndroidInfo.k = android.os.Build.MANUFACTURER;
        iAndroidInfo.l = android.os.Build.MODEL;
        int i = android.os.Build.VERSION.SDK_INT;
        iAndroidInfo.m = i;
        iAndroidInfo.n = android.os.Build.VERSION.SECURITY_PATCH;
        iAndroidInfo.o = i >= 31 ? android.os.Build.SOC_MANUFACTURER : "";
        iAndroidInfo.p = android.os.Build.VERSION.INCREMENTAL;
        return iAndroidInfo;
    }

    public static java.lang.String b() {
        java.lang.String str = android.os.Build.FINGERPRINT;
        return str.substring(0, java.lang.Math.min(str.length(), 128));
    }

    public static java.lang.String c() {
        return android.text.TextUtils.join(org.slf4j.helpers.c.f, android.os.Build.SUPPORTED_ABIS);
    }

    public static boolean d() {
        java.lang.String str = android.os.Build.TYPE;
        return "eng".equals(str) || "userdebug".equals(str);
    }

    public static void e(org.chromium.base.IAndroidInfo info) {
        org.chromium.base.a.b().a(info.e, info.h, info.c, info.k, info.l, info.f, info.d, info.b, info.p, info.i, info.g, info.o, info.a, info.m, info.j, info.n);
    }

    @internal.org.jni_zero.CalledByNative
    public static void nativeReadyForFields() {
        e(a());
    }
}
