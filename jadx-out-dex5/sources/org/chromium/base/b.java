package org.chromium.base;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b implements org.chromium.base.ApkInfo.a {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.base.ApkInfo.a b() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.base.b() : (org.chromium.base.ApkInfo.a) obj;
    }

    public static void c(org.chromium.base.ApkInfo.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.base.ApkInfo.a
    public void a(java.lang.String hostPackageName, java.lang.String hostVersionCode, java.lang.String hostPackageLabel, java.lang.String packageVersionCode, java.lang.String packageVersionName, java.lang.String packageName, java.lang.String resourcesVersion, java.lang.String installerPackageName, boolean isDebugApp, int targetSdkVersion) {
        Mw.c.b(hostPackageName, hostVersionCode, hostPackageLabel, packageVersionCode, packageVersionName, packageName, resourcesVersion, installerPackageName, isDebugApp, targetSdkVersion);
    }
}
