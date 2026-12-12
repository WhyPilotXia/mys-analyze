package org.chromium.net;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class H0 implements org.chromium.net.F0.a {
    public static Mw.f a;

    public static org.chromium.net.F0.a c() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.net.H0() : (org.chromium.net.F0.a) obj;
    }

    public static void d(org.chromium.net.F0.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.net.F0.a
    public void a() {
        Mw.c.l1();
    }

    @Override // org.chromium.net.F0.a
    public void b() {
        Mw.c.m1();
    }
}
