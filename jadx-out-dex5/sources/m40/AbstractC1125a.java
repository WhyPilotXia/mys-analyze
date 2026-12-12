package m40;

@Q30.c
/* renamed from: m40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1125a implements R30.l {
    public R30.k a;

    public AbstractC1125a(R30.k kVar) {
        this.a = kVar;
    }

    @Override // R30.d
    public void c(P30.InterfaceC0306f interfaceC0306f) throws R30.o {
        z40.C1928b c1928b;
        int iB;
        if (interfaceC0306f == null) {
            throw new java.lang.IllegalArgumentException("Header may not be null");
        }
        java.lang.String name = interfaceC0306f.getName();
        if (name.equalsIgnoreCase("WWW-Authenticate")) {
            this.a = R30.k.TARGET;
        } else {
            if (!name.equalsIgnoreCase("Proxy-Authenticate")) {
                throw new R30.o("Unexpected header name: " + name);
            }
            this.a = R30.k.PROXY;
        }
        if (interfaceC0306f instanceof P30.InterfaceC0305e) {
            P30.InterfaceC0305e interfaceC0305e = (P30.InterfaceC0305e) interfaceC0306f;
            c1928b = interfaceC0305e.getBuffer();
            iB = interfaceC0305e.b();
        } else {
            java.lang.String value = interfaceC0306f.getValue();
            if (value == null) {
                throw new R30.o("Header value is null");
            }
            c1928b = new z40.C1928b(value.length());
            c1928b.c(value);
            iB = 0;
        }
        while (iB < c1928b.s() && y40.C1889e.a(c1928b.k(iB))) {
            iB++;
        }
        int i = iB;
        while (i < c1928b.s() && !y40.C1889e.a(c1928b.k(i))) {
            i++;
        }
        java.lang.String strU = c1928b.u(iB, i);
        if (strU.equalsIgnoreCase(d())) {
            k(c1928b, i, c1928b.s());
            return;
        }
        throw new R30.o("Invalid scheme identifier: " + strU);
    }

    @Override // R30.l
    public P30.InterfaceC0306f f(R30.m mVar, P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws R30.i {
        return e(mVar, tVar);
    }

    public R30.k i() {
        return this.a;
    }

    public boolean j() {
        R30.k kVar = this.a;
        return kVar != null && kVar == R30.k.PROXY;
    }

    public abstract void k(z40.C1928b c1928b, int i, int i2) throws R30.o;

    public java.lang.String toString() {
        java.lang.String strD = d();
        return strD != null ? strD.toUpperCase(java.util.Locale.US) : super.toString();
    }

    public AbstractC1125a() {
        this(null);
    }
}
