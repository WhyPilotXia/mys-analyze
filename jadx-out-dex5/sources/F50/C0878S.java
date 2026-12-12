package f50;

@Mw.b("crbug.com/993421")
@Nw.a
/* renamed from: f50.S, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0878S implements f50.C0877Q.a {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static f50.C0877Q.a f() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new f50.C0878S() : (f50.C0877Q.a) obj;
    }

    public static void g(f50.C0877Q.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // f50.C0877Q.a
    public java.lang.String a(java.lang.String trialName) {
        return (java.lang.String) Mw.c.F(trialName);
    }

    @Override // f50.C0877Q.a
    public boolean b(java.lang.String trialName) {
        return Mw.c.I(trialName);
    }

    @Override // f50.C0877Q.a
    public java.lang.String c(java.lang.String trialName, java.lang.String parameterKey) {
        return (java.lang.String) Mw.c.G(trialName, parameterKey);
    }

    @Override // f50.C0877Q.a
    public void d() {
        Mw.c.H();
    }

    @Override // f50.C0877Q.a
    public boolean e(java.lang.String trialName, java.lang.String groupName) {
        return Mw.c.E(trialName, groupName);
    }
}
