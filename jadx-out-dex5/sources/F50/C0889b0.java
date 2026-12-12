package f50;

@Mw.b("crbug.com/993421")
@Nw.a
/* renamed from: f50.b0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0889b0 implements f50.C0887a0.a {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static f50.C0887a0.a b() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new f50.C0889b0() : (f50.C0887a0.a) obj;
    }

    public static void c(f50.C0887a0.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // f50.C0887a0.a
    public boolean a(java.lang.String fileName, byte[] data) {
        return Mw.c.K(fileName, data);
    }
}
