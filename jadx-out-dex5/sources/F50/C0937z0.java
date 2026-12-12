package f50;

@Mw.b("crbug.com/993421")
@Nw.a
/* renamed from: f50.z0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0937z0 implements f50.AbstractC0935y0.a {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static f50.AbstractC0935y0.a b() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new f50.C0937z0() : (f50.AbstractC0935y0.a) obj;
    }

    public static void c(f50.AbstractC0935y0.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // f50.AbstractC0935y0.a
    public void a(int what, java.lang.String path) {
        Mw.c.b0(what, path);
    }
}
