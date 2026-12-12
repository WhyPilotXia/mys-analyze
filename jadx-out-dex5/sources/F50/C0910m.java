package f50;

@Mw.b("crbug.com/993421")
@Nw.a
/* renamed from: f50.m, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0910m implements f50.C0908l.a {
    public static Mw.f a;

    public static f50.C0908l.a b() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new f50.C0910m() : (f50.C0908l.a) obj;
    }

    public static void c(f50.C0908l.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // f50.C0908l.a
    public long a() {
        return Mw.c.d();
    }
}
