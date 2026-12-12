package i50;

@Mw.b("crbug.com/993421")
@Nw.a
/* renamed from: i50.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1032k implements i50.C1031j.a {
    public static Mw.f a;

    public static i50.C1031j.a b() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new i50.C1032k() : (i50.C1031j.a) obj;
    }

    public static void c(i50.C1031j.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // i50.C1031j.a
    public java.lang.String a(int verbosityLevel) {
        return (java.lang.String) Mw.c.T0(verbosityLevel);
    }
}
