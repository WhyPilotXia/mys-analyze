package n40;

@Q30.d
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class q extends n40.AbstractC1194c {
    public q(a40.InterfaceC0495c interfaceC0495c, w40.i iVar) {
        super(interfaceC0495c, iVar);
    }

    public static void setDefaultHttpParams(w40.i iVar) throws java.io.IOException {
        w40.l.m(iVar, P30.B.i);
        w40.l.g(iVar, y40.C1889e.t.name());
        w40.h.p(iVar, true);
        w40.h.n(iVar, 8192);
        z40.g gVarG = z40.g.g("org.apache.http.client", n40.q.class.getClassLoader());
        w40.l.l(iVar, "Apache-HttpClient/" + (gVarG != null ? gVarG.e() : z40.g.f) + " (java 1.5)");
    }

    @Override // n40.AbstractC1194c
    public w40.i createHttpParams() throws java.io.IOException {
        w40.m mVar = new w40.m();
        setDefaultHttpParams(mVar);
        return mVar;
    }

    @Override // n40.AbstractC1194c
    public y40.C1886b createHttpProcessor() {
        y40.C1886b c1886b = new y40.C1886b();
        c1886b.o(new X30.h());
        c1886b.o(new y40.s());
        c1886b.o(new y40.v());
        c1886b.o(new X30.g());
        c1886b.o(new y40.w());
        c1886b.o(new y40.u());
        c1886b.o(new X30.d());
        c1886b.q(new X30.m());
        c1886b.o(new X30.e());
        c1886b.o(new X30.j());
        c1886b.o(new X30.i());
        return c1886b;
    }

    public q(a40.InterfaceC0495c interfaceC0495c) {
        super(interfaceC0495c, null);
    }

    public q(w40.i iVar) {
        super(null, iVar);
    }

    public q() {
        super(null, null);
    }
}
