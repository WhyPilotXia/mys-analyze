package org.chromium.base;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c implements org.chromium.base.ApplicationStatus.g {
    public static Mw.f a;

    public static org.chromium.base.ApplicationStatus.g b() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.base.c() : (org.chromium.base.ApplicationStatus.g) obj;
    }

    public static void c(org.chromium.base.ApplicationStatus.g impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.base.ApplicationStatus.g
    public void a(int newState) {
        Mw.c.c(newState);
    }
}
