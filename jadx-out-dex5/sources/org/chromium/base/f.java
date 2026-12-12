package org.chromium.base;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f implements org.chromium.base.JavaExceptionReporter.a {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.base.JavaExceptionReporter.a c() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.base.f() : (org.chromium.base.JavaExceptionReporter.a) obj;
    }

    public static void d(org.chromium.base.JavaExceptionReporter.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.base.JavaExceptionReporter.a
    public void a(boolean crashAfterReport, java.lang.Throwable e) {
        Mw.c.S(crashAfterReport, e);
    }

    @Override // org.chromium.base.JavaExceptionReporter.a
    public void b(java.lang.String stackTrace) {
        Mw.c.T(stackTrace);
    }
}
