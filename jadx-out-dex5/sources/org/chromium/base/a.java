package org.chromium.base;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a implements org.chromium.base.AndroidInfo.a {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.base.AndroidInfo.a b() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.base.a() : (org.chromium.base.AndroidInfo.a) obj;
    }

    public static void c(org.chromium.base.AndroidInfo.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.base.AndroidInfo.a
    public void a(java.lang.String brand, java.lang.String device, java.lang.String buildId, java.lang.String manufacturer, java.lang.String model, java.lang.String type, java.lang.String board, java.lang.String androidBuildFingerprint, java.lang.String versionIncremental, java.lang.String hardware, java.lang.String codename, java.lang.String socManufacturer, java.lang.String supportedAbis, int sdkInt, boolean isDebugAndroid, java.lang.String securityPatch) {
        Mw.c.a(brand, device, buildId, manufacturer, model, type, board, androidBuildFingerprint, versionIncremental, hardware, codename, socManufacturer, supportedAbis, sdkInt, isDebugAndroid, securityPatch);
    }
}
