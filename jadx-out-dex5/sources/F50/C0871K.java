package f50;

@Mw.b("crbug.com/993421")
@Nw.a
/* renamed from: f50.K, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0871K implements f50.AbstractC0870J.a {
    public static Mw.f a;

    public static f50.AbstractC0870J.a c() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new f50.C0871K() : (f50.AbstractC0870J.a) obj;
    }

    public static void d(f50.AbstractC0870J.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // f50.AbstractC0870J.a
    public int a() {
        return Mw.c.l();
    }

    @Override // f50.AbstractC0870J.a
    public long b() {
        return Mw.c.m();
    }
}
