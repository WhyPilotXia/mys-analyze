package f50;

@Mw.b("crbug.com/993421")
@Nw.a
/* renamed from: f50.d0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0893d0 implements f50.C0891c0.a {
    public static Mw.f a;

    public static f50.C0891c0.a h() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new f50.C0893d0() : (f50.C0891c0.a) obj;
    }

    public static void i(f50.C0891c0.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // f50.C0891c0.a
    public boolean a() {
        return Mw.c.N();
    }

    @Override // f50.C0891c0.a
    public boolean b() {
        return Mw.c.M();
    }

    @Override // f50.C0891c0.a
    public boolean c() {
        return Mw.c.O();
    }

    @Override // f50.C0891c0.a
    public void d(boolean after) {
        Mw.c.Q(after);
    }

    @Override // f50.C0891c0.a
    public void e() {
        Mw.c.P();
    }

    @Override // f50.C0891c0.a
    public boolean f() {
        return Mw.c.L();
    }

    @Override // f50.C0891c0.a
    public void g(java.lang.Object view) {
        Mw.c.R(view);
    }
}
