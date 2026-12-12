package f50;

@Mw.b("crbug.com/993421")
@Nw.a
/* renamed from: f50.X, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0883X implements f50.C0882W.a {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static f50.C0882W.a b() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new f50.C0883X() : (f50.C0882W.a) obj;
    }

    public static void c(f50.C0882W.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // f50.C0882W.a
    public java.lang.String a(java.lang.String filePath) {
        return (java.lang.String) Mw.c.J(filePath);
    }
}
