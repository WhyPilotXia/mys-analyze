package y40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class p {
    public volatile w40.i a;
    public volatile y40.InterfaceC1893i b;
    public volatile y40.InterfaceC1897m c;
    public volatile P30.InterfaceC0302b d;
    public volatile P30.x e;
    public volatile y40.InterfaceC1892h f;

    public p(y40.InterfaceC1893i interfaceC1893i, P30.InterfaceC0302b interfaceC0302b, P30.x xVar, y40.InterfaceC1897m interfaceC1897m, y40.InterfaceC1892h interfaceC1892h, w40.i iVar) {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        if (interfaceC1893i == null) {
            throw new java.lang.IllegalArgumentException("HTTP processor may not be null");
        }
        if (interfaceC0302b == null) {
            throw new java.lang.IllegalArgumentException("Connection reuse strategy may not be null");
        }
        if (xVar == null) {
            throw new java.lang.IllegalArgumentException("Response factory may not be null");
        }
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        this.b = interfaceC1893i;
        this.d = interfaceC0302b;
        this.e = xVar;
        this.c = interfaceC1897m;
        this.f = interfaceC1892h;
        this.a = iVar;
    }

    public void a(P30.t tVar, P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.lang.IllegalStateException, java.io.IOException {
        y40.InterfaceC1895k interfaceC1895kLookup;
        if (this.c != null) {
            interfaceC1895kLookup = this.c.lookup(tVar.z().getUri());
        } else {
            interfaceC1895kLookup = null;
        }
        if (interfaceC1895kLookup != null) {
            interfaceC1895kLookup.a(tVar, wVar, interfaceC1890f);
        } else {
            wVar.i(P30.A.Q);
        }
    }

    public w40.i b() {
        return this.a;
    }

    public void c(P30.C0315o c0315o, P30.w wVar) throws java.lang.IllegalStateException {
        if (c0315o instanceof P30.D) {
            wVar.i(P30.A.Q);
        } else if (c0315o instanceof P30.O) {
            wVar.i(P30.A.U);
        } else if (c0315o instanceof P30.H) {
            wVar.i(P30.A.s);
        } else {
            wVar.i(500);
        }
        java.lang.String message = c0315o.getMessage();
        if (message == null) {
            message = c0315o.toString();
        }
        i40.C1016d c1016d = new i40.C1016d(z40.C1929c.a(message));
        c1016d.j("text/plain; charset=US-ASCII");
        wVar.b(c1016d);
    }

    public void d(P30.z zVar, y40.InterfaceC1890f interfaceC1890f) throws java.lang.IllegalStateException, P30.C0315o, java.io.IOException {
        P30.w wVarA;
        interfaceC1890f.a(y40.InterfaceC1888d.a, zVar);
        try {
            P30.t tVarR2 = zVar.r2();
            tVarR2.u(new w40.C1780e(tVarR2.getParams(), this.a));
            wVarA = null;
            if (tVarR2 instanceof P30.InterfaceC0314n) {
                if (((P30.InterfaceC0314n) tVarR2).e()) {
                    P30.w wVarA2 = this.e.a(P30.B.i, 100, interfaceC1890f);
                    wVarA2.u(new w40.C1780e(wVarA2.getParams(), this.a));
                    if (this.f != null) {
                        try {
                            this.f.a(tVarR2, wVarA2, interfaceC1890f);
                        } catch (P30.C0315o e) {
                            P30.w wVarA3 = this.e.a(P30.B.h, 500, interfaceC1890f);
                            wVarA3.u(new w40.C1780e(wVarA3.getParams(), this.a));
                            c(e, wVarA3);
                            wVarA2 = wVarA3;
                        }
                    }
                    if (wVarA2.r().getStatusCode() < 200) {
                        zVar.D1(wVarA2);
                        zVar.flush();
                        zVar.W((P30.InterfaceC0314n) tVarR2);
                    } else {
                        wVarA = wVarA2;
                    }
                } else {
                    zVar.W((P30.InterfaceC0314n) tVarR2);
                }
            }
            interfaceC1890f.a(y40.InterfaceC1888d.b, tVarR2);
            if (wVarA == null) {
                wVarA = this.e.a(P30.B.i, 200, interfaceC1890f);
                wVarA.u(new w40.C1780e(wVarA.getParams(), this.a));
                this.b.process(tVarR2, interfaceC1890f);
                a(tVarR2, wVarA, interfaceC1890f);
            }
            if (tVarR2 instanceof P30.InterfaceC0314n) {
                z40.d.a(((P30.InterfaceC0314n) tVarR2).c());
            }
        } catch (P30.C0315o e2) {
            wVarA = this.e.a(P30.B.h, 500, interfaceC1890f);
            wVarA.u(new w40.C1780e(wVarA.getParams(), this.a));
            c(e2, wVarA);
        }
        interfaceC1890f.a(y40.InterfaceC1888d.c, wVarA);
        this.b.g(wVarA, interfaceC1890f);
        zVar.D1(wVarA);
        zVar.j0(wVarA);
        zVar.flush();
        if (this.d.a(wVarA, interfaceC1890f)) {
            return;
        }
        zVar.close();
    }

    @java.lang.Deprecated
    public void e(P30.InterfaceC0302b interfaceC0302b) {
        if (interfaceC0302b == null) {
            throw new java.lang.IllegalArgumentException("Connection reuse strategy may not be null");
        }
        this.d = interfaceC0302b;
    }

    @java.lang.Deprecated
    public void f(y40.InterfaceC1892h interfaceC1892h) {
        this.f = interfaceC1892h;
    }

    @java.lang.Deprecated
    public void g(y40.InterfaceC1897m interfaceC1897m) {
        this.c = interfaceC1897m;
    }

    @java.lang.Deprecated
    public void h(y40.InterfaceC1893i interfaceC1893i) {
        if (interfaceC1893i == null) {
            throw new java.lang.IllegalArgumentException("HTTP processor may not be null");
        }
        this.b = interfaceC1893i;
    }

    @java.lang.Deprecated
    public void i(w40.i iVar) {
        this.a = iVar;
    }

    @java.lang.Deprecated
    public void j(P30.x xVar) {
        if (xVar == null) {
            throw new java.lang.IllegalArgumentException("Response factory may not be null");
        }
        this.e = xVar;
    }

    public p(y40.InterfaceC1893i interfaceC1893i, P30.InterfaceC0302b interfaceC0302b, P30.x xVar, y40.InterfaceC1897m interfaceC1897m, w40.i iVar) {
        this(interfaceC1893i, interfaceC0302b, xVar, interfaceC1897m, null, iVar);
    }

    @java.lang.Deprecated
    public p(y40.InterfaceC1893i interfaceC1893i, P30.InterfaceC0302b interfaceC0302b, P30.x xVar) {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        h(interfaceC1893i);
        e(interfaceC0302b);
        j(xVar);
    }
}
