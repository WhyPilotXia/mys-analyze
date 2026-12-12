package org.chromium.net.impl;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j implements org.chromium.net.impl.CronetLibraryLoader.a {
    public static Mw.f a;

    public static org.chromium.net.impl.CronetLibraryLoader.a f() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.net.impl.j() : (org.chromium.net.impl.CronetLibraryLoader.a) obj;
    }

    public static void g(org.chromium.net.impl.CronetLibraryLoader.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.net.impl.CronetLibraryLoader.a
    public void a(int traceNetLogCaptureMode) {
        Mw.c.u1(traceNetLogCaptureMode);
    }

    @Override // org.chromium.net.impl.CronetLibraryLoader.a
    public int b() {
        return Mw.c.w1();
    }

    @Override // org.chromium.net.impl.CronetLibraryLoader.a
    public void c(boolean initializePerfetto) {
        Mw.c.x1(initializePerfetto);
    }

    @Override // org.chromium.net.impl.CronetLibraryLoader.a
    public java.lang.String d() {
        return (java.lang.String) Mw.c.v1();
    }

    @Override // org.chromium.net.impl.CronetLibraryLoader.a
    public void e(int loggingLevel) {
        Mw.c.y1(loggingLevel);
    }
}
