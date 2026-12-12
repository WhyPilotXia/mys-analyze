package f50;

@Mw.b("crbug.com/993421")
@Nw.a
/* renamed from: f50.F, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0866F implements f50.C0864D.a {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static f50.C0864D.a h() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new f50.C0866F() : (f50.C0864D.a) obj;
    }

    public static void i(f50.C0864D.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // f50.C0864D.a
    public void a(java.lang.String switchString, java.lang.String value) {
        Mw.c.e(switchString, value);
    }

    @Override // f50.C0864D.a
    public void b(java.util.List args) {
        Mw.c.j(args);
    }

    @Override // f50.C0864D.a
    public void c(java.lang.String[] array) {
        Mw.c.f(array);
    }

    @Override // f50.C0864D.a
    public java.util.Map d() {
        return (java.util.Map) Mw.c.h();
    }

    @Override // f50.C0864D.a
    public void e(java.lang.String switchString) {
        Mw.c.k(switchString);
    }

    @Override // f50.C0864D.a
    public java.lang.String f(java.lang.String switchString) {
        return (java.lang.String) Mw.c.g(switchString);
    }

    @Override // f50.C0864D.a
    public boolean g(java.lang.String switchString) {
        return Mw.c.i(switchString);
    }
}
