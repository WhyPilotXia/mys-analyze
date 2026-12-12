package org.chromium.net;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class H implements org.chromium.net.G.a {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.net.G.a b() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.net.H() : (org.chromium.net.G.a) obj;
    }

    public static void c(org.chromium.net.G.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.net.G.a
    public boolean a(java.lang.String headerName, java.lang.String headerValue) {
        return Mw.c.a1(headerName, headerValue);
    }
}
