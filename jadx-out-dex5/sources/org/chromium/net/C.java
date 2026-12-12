package org.chromium.net;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C implements org.chromium.net.B.a {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.net.B.a b() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.net.C() : (org.chromium.net.B.a) obj;
    }

    public static void c(org.chromium.net.B.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.net.B.a
    public java.lang.String a(java.lang.String url) {
        return (java.lang.String) Mw.c.Y0(url);
    }
}
