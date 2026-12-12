package org.chromium.base;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k implements org.chromium.base.Token.a {
    public static Mw.f a;

    public static org.chromium.base.Token.a b() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.base.k() : (org.chromium.base.Token.a) obj;
    }

    public static void c(org.chromium.base.Token.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.base.Token.a
    public org.chromium.base.Token a() {
        return (org.chromium.base.Token) Mw.c.f0();
    }
}
