package m40;

@Q30.c
/* renamed from: m40.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1126b extends m40.q {
    public boolean c;

    public C1126b(R30.k kVar) {
        super(kVar);
        this.c = false;
    }

    public static P30.InterfaceC0306f m(R30.m mVar, java.lang.String str, boolean z) {
        if (mVar == null) {
            throw new java.lang.IllegalArgumentException("Credentials may not be null");
        }
        if (str == null) {
            throw new java.lang.IllegalArgumentException("charset may not be null");
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(mVar.b().getName());
        sb.append(":");
        sb.append(mVar.a() == null ? "null" : mVar.a());
        byte[] bArrX = n20.C1169d.x(z40.C1929c.d(sb.toString(), str), false);
        z40.C1928b c1928b = new z40.C1928b(32);
        if (z) {
            c1928b.c("Proxy-Authorization");
        } else {
            c1928b.c("Authorization");
        }
        c1928b.c(": Basic ");
        c1928b.g(bArrX, 0, bArrX.length);
        return new v40.C1669r(c1928b);
    }

    @Override // R30.d
    public boolean b() {
        return this.c;
    }

    @Override // m40.AbstractC1125a, R30.d
    public void c(P30.InterfaceC0306f interfaceC0306f) throws R30.o {
        super.c(interfaceC0306f);
        this.c = true;
    }

    @Override // R30.d
    public java.lang.String d() {
        return "basic";
    }

    @Override // R30.d
    @java.lang.Deprecated
    public P30.InterfaceC0306f e(R30.m mVar, P30.t tVar) throws R30.i {
        return f(mVar, tVar, new y40.C1885a());
    }

    @Override // m40.AbstractC1125a, R30.l
    public P30.InterfaceC0306f f(R30.m mVar, P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws R30.i {
        if (mVar == null) {
            throw new java.lang.IllegalArgumentException("Credentials may not be null");
        }
        if (tVar != null) {
            return m(mVar, S30.c.a(tVar.getParams()), j());
        }
        throw new java.lang.IllegalArgumentException("HTTP request may not be null");
    }

    @Override // R30.d
    public boolean g() {
        return false;
    }

    public C1126b() {
        this(null);
    }
}
