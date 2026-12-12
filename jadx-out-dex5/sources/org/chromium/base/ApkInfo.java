package org.chromium.base;

@Lw.m
@Mw.d("base::android::apk_info")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ApkInfo {
    public static final java.lang.String c = "ApkInfo";
    public static boolean d;
    public static android.content.pm.PackageInfo e;
    public static volatile org.chromium.base.ApkInfo f;
    public static final java.lang.Object g = new java.lang.Object();
    public static java.lang.String h;
    public static final /* synthetic */ boolean i = false;
    public final android.content.pm.ApplicationInfo a;
    public final org.chromium.base.IApkInfo b;

    public interface a {
        void a(java.lang.String hostPackageName, java.lang.String hostVersionCode, java.lang.String hostPackageLabel, java.lang.String packageVersionCode, java.lang.String packageVersionName, java.lang.String packageName, java.lang.String resourcesVersion, java.lang.String installerPackageName, boolean isDebugApp, int targetSdkVersion);
    }

    public ApkInfo() {
        java.lang.Long lValueOf;
        java.lang.String strH;
        java.lang.String strH2;
        java.lang.String strH3;
        java.lang.String strH4;
        java.lang.String str;
        java.lang.String str2;
        java.lang.String[] packagesForUid;
        java.lang.String string;
        d = true;
        org.chromium.base.IApkInfo iApkInfo = new org.chromium.base.IApkInfo();
        this.b = iApkInfo;
        android.content.Context contextF = f50.C0869I.f();
        java.lang.String packageName = contextF.getPackageName();
        android.content.pm.PackageManager packageManager = contextF.getPackageManager();
        iApkInfo.g = java.lang.String.valueOf(Kw.a.f);
        if (f50.C0864D.p()) {
            f50.C0864D c0864dF = f50.C0864D.f();
            strH = c0864dF.h(f50.C0914o.G);
            strH2 = c0864dF.h(f50.C0914o.H);
            strH3 = c0864dF.h(f50.C0914o.J);
            strH4 = c0864dF.h(f50.C0914o.K);
            java.lang.String strH5 = c0864dF.h(f50.C0914o.I);
            lValueOf = strH5 != null ? java.lang.Long.valueOf(java.lang.Long.parseLong(strH5)) : null;
        } else {
            lValueOf = null;
            strH = null;
            strH2 = null;
            strH3 = null;
            strH4 = null;
        }
        boolean z = (strH == null || strH2 == null || lValueOf == null || strH3 == null || strH4 == null) ? false : true;
        android.content.pm.ApplicationInfo applicationInfo = contextF.getApplicationInfo();
        iApkInfo.e = (applicationInfo.flags & 2) != 0;
        if (z) {
            iApkInfo.b = (java.lang.String) Kw.b.b(strH);
            iApkInfo.a = (java.lang.String) Kw.b.b(strH2);
            iApkInfo.c = java.lang.String.valueOf(Kw.b.b(lValueOf));
            iApkInfo.h = (java.lang.String) Kw.b.b(strH4);
            iApkInfo.f = (java.lang.String) Kw.b.b(strH3);
        } else {
            if (!f50.C0869I.m() || (packagesForUid = packageManager.getPackagesForUid(android.os.Process.myUid() - 10000)) == null || packagesForUid.length <= 0) {
                str = packageName;
                str2 = str;
            } else {
                str = packagesForUid[0];
                str2 = packageName + ":" + str;
            }
            iApkInfo.b = str2;
            iApkInfo.a = o(packageManager.getApplicationLabel(applicationInfo));
            if (e != null) {
                iApkInfo.c = java.lang.String.valueOf(f50.C0933x0.j((android.content.pm.PackageInfo) Kw.b.b(f50.C0933x0.f(str, 0))));
                android.content.pm.PackageInfo packageInfo = e;
                iApkInfo.f = packageInfo.packageName;
                iApkInfo.h = o(packageInfo.versionName);
                applicationInfo = e.applicationInfo;
                e = null;
            } else {
                iApkInfo.f = packageName;
                iApkInfo.c = java.lang.String.valueOf(Kw.a.f);
                iApkInfo.h = n50.C1208c.d();
            }
            packageName = str;
        }
        this.a = applicationInfo;
        iApkInfo.d = o(packageManager.getInstallerPackageName(packageName));
        if (Kw.a.d != 0) {
            try {
                string = f50.C0869I.f().getString(Kw.a.d);
            } catch (java.lang.Exception unused) {
                string = "Not found";
            }
        } else {
            string = "Not Enabled";
        }
        org.chromium.base.IApkInfo iApkInfo2 = this.b;
        iApkInfo2.i = string;
        iApkInfo2.j = applicationInfo.targetSdkVersion;
    }

    public static org.chromium.base.IApkInfo a() {
        return g().b;
    }

    public static java.lang.String c() {
        return g().b.a;
    }

    public static java.lang.String d() {
        return g().b.b;
    }

    public static java.lang.String e() {
        return g().b.c;
    }

    public static java.lang.String f() {
        return g().b.d;
    }

    public static org.chromium.base.ApkInfo g() {
        if (Kw.a.h) {
            return new org.chromium.base.ApkInfo();
        }
        if (f == null) {
            synchronized (g) {
                try {
                    if (f == null) {
                        f = new org.chromium.base.ApkInfo();
                    }
                } finally {
                }
            }
        }
        return f;
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String getHostSigningCertSha256() {
        java.lang.String strB;
        synchronized (g) {
            try {
                strB = h;
                if (strB == null) {
                    strB = f50.C0933x0.b(d());
                    if (strB == null) {
                        strB = "";
                    }
                    h = strB;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return strB;
    }

    public static java.lang.String h() {
        return g().b.f;
    }

    public static java.lang.String i() {
        return g().b.g;
    }

    public static java.lang.String j() {
        return g().b.h;
    }

    public static java.lang.String k() {
        return g().b.i;
    }

    public static boolean l() {
        return org.chromium.base.AndroidInfo.d() || m();
    }

    public static boolean m() {
        return g().b.e;
    }

    public static boolean n() {
        return d;
    }

    @internal.org.jni_zero.CalledByNative
    public static void nativeReadyForFields() {
        p(g().b);
    }

    public static java.lang.String o(java.lang.CharSequence seq) {
        return seq == null ? "" : seq.toString();
    }

    public static void p(org.chromium.base.IApkInfo info) {
        org.chromium.base.b.b().a(info.b, info.c, info.a, info.g, info.h, info.f, info.i, info.d, info.e, info.j);
    }

    public static void q(android.content.pm.PackageInfo packageInfo) {
        e = packageInfo;
    }

    public static boolean r() {
        return f50.C0869I.f().getApplicationInfo().targetSdkVersion >= 36;
    }

    public android.content.pm.ApplicationInfo b() {
        return this.a;
    }
}
