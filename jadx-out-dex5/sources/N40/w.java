package n40;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class w implements T30.q {
    public final N30.a a;
    public final a40.InterfaceC0495c b;
    public final c40.InterfaceC0549d c;
    public final P30.InterfaceC0302b d;
    public final a40.InterfaceC0500h e;
    public final y40.C1894j f;
    public final y40.InterfaceC1893i g;
    public final T30.k h;

    @java.lang.Deprecated
    public final T30.o i;
    public final T30.p j;

    @java.lang.Deprecated
    public final T30.b k;
    public final T30.c l;

    @java.lang.Deprecated
    public final T30.b m;
    public final T30.c n;
    public final T30.t o;
    public final w40.i p;
    public a40.q q;
    public final R30.h r;
    public final R30.h s;
    public final n40.C1185B t;
    public int u;
    public int v;
    public int w;
    public P30.q x;

    @java.lang.Deprecated
    public w(y40.C1894j c1894j, a40.InterfaceC0495c interfaceC0495c, P30.InterfaceC0302b interfaceC0302b, a40.InterfaceC0500h interfaceC0500h, c40.InterfaceC0549d interfaceC0549d, y40.InterfaceC1893i interfaceC1893i, T30.k kVar, T30.o oVar, T30.b bVar, T30.b bVar2, T30.t tVar, w40.i iVar) {
        this(N30.i.q(n40.w.class), c1894j, interfaceC0495c, interfaceC0302b, interfaceC0500h, interfaceC0549d, interfaceC1893i, kVar, new n40.v(oVar), new n40.C1195d(bVar), new n40.C1195d(bVar2), tVar, iVar);
    }

    public final void a() {
        a40.q qVar = this.q;
        if (qVar != null) {
            this.q = null;
            try {
                qVar.d();
            } catch (java.io.IOException e) {
                if (this.a.f()) {
                    this.a.k(e.getMessage(), e);
                }
            }
            try {
                qVar.o();
            } catch (java.io.IOException e2) {
                this.a.k("Error releasing connection", e2);
            }
        }
    }

    public P30.t b(c40.C0547b c0547b, y40.InterfaceC1890f interfaceC1890f) {
        P30.q qVarT = c0547b.t();
        java.lang.String strA = qVarT.a();
        int iB = qVarT.b();
        if (iB < 0) {
            iB = this.b.m().c(qVarT.c()).a();
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(strA.length() + 6);
        sb.append(strA);
        sb.append(f40.C0860a.d);
        sb.append(java.lang.Integer.toString(iB));
        return new v40.C1660i("CONNECT", sb.toString(), w40.l.f(this.p));
    }

    public boolean c(c40.C0547b c0547b, int i, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        throw new P30.C0315o("Proxy chains are not supported.");
    }

    public boolean d(c40.C0547b c0547b, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        P30.w wVarE;
        P30.q qVarB = c0547b.b();
        P30.q qVarT = c0547b.t();
        while (true) {
            if (!this.q.isOpen()) {
                this.q.G(c0547b, interfaceC1890f, this.p);
            }
            P30.t tVarB = b(c0547b, interfaceC1890f);
            tVarB.u(this.p);
            interfaceC1890f.a(y40.InterfaceC1888d.d, qVarT);
            interfaceC1890f.a(y40.InterfaceC1888d.e, qVarB);
            interfaceC1890f.a(y40.InterfaceC1888d.a, this.q);
            interfaceC1890f.a(y40.InterfaceC1888d.b, tVarB);
            this.f.g(tVarB, this.g, interfaceC1890f);
            wVarE = this.f.e(tVarB, this.q, interfaceC1890f);
            wVarE.u(this.p);
            this.f.f(wVarE, this.g, interfaceC1890f);
            if (wVarE.r().getStatusCode() < 200) {
                throw new P30.C0315o("Unexpected response to CONNECT request: " + wVarE.r());
            }
            if (W30.f.c(this.p)) {
                if (!this.t.b(qVarB, wVarE, this.n, this.s, interfaceC1890f) || !this.t.a(qVarB, wVarE, this.n, this.s, interfaceC1890f)) {
                    break;
                }
                if (this.d.a(wVarE, interfaceC1890f)) {
                    this.a.o("Connection kept alive");
                    z40.d.a(wVarE.c());
                } else {
                    this.q.close();
                }
            }
        }
        if (wVarE.r().getStatusCode() <= 299) {
            this.q.x1();
            return false;
        }
        P30.InterfaceC0313m interfaceC0313mC = wVarE.c();
        if (interfaceC0313mC != null) {
            wVarE.b(new i40.C1015c(interfaceC0313mC));
        }
        this.q.close();
        throw new n40.N("CONNECT refused by proxy: " + wVarE.r(), wVarE);
    }

    public c40.C0547b e(P30.q qVar, P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o {
        if (qVar == null) {
            qVar = (P30.q) tVar.getParams().a(W30.c.m);
        }
        if (qVar != null) {
            return this.c.a(qVar, tVar, interfaceC1890f);
        }
        throw new java.lang.IllegalStateException("Target host must not be null, or set in parameters.");
    }

    @Override // T30.q
    public P30.w execute(P30.q qVar, P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        java.lang.String str;
        interfaceC1890f.a(X30.a.i, this.r);
        interfaceC1890f.a(X30.a.j, this.s);
        n40.C1191H c1191hL = l(tVar);
        c1191hL.u(this.p);
        c40.C0547b c0547bE = e(qVar, c1191hL, interfaceC1890f);
        P30.q qVar2 = (P30.q) c1191hL.getParams().a(W30.c.k);
        this.x = qVar2;
        if (qVar2 != null && qVar2.b() == -1) {
            int iB = (qVar != null ? qVar : c0547bE.t()).b();
            if (iB != -1) {
                this.x = new P30.q(this.x.a(), iB, this.x.c());
            }
        }
        n40.I i = new n40.I(c1191hL, c0547bE);
        boolean z = false;
        n40.I i2 = i;
        P30.w wVarA = null;
        boolean zA = false;
        while (!z) {
            try {
                n40.C1191H c1191hA = i2.a();
                c40.C0547b c0547bB = i2.b();
                java.lang.Object objB = interfaceC1890f.b(X30.a.l);
                if (this.q == null) {
                    a40.InterfaceC0498f interfaceC0498fC = this.b.c(c0547bB, objB);
                    if (tVar instanceof V30.a) {
                        ((V30.a) tVar).v(interfaceC0498fC);
                    }
                    try {
                        this.q = interfaceC0498fC.b(W30.f.a(this.p), java.util.concurrent.TimeUnit.MILLISECONDS);
                        if (w40.h.h(this.p) && this.q.isOpen()) {
                            this.a.o("Stale connection check");
                            if (this.q.b0()) {
                                this.a.o("Stale connection detected");
                                this.q.close();
                            }
                        }
                    } catch (java.lang.InterruptedException unused) {
                        java.lang.Thread.currentThread().interrupt();
                        throw new java.io.InterruptedIOException();
                    }
                }
                if (tVar instanceof V30.a) {
                    ((V30.a) tVar).h(this.q);
                }
                try {
                    j(i2, interfaceC1890f);
                    java.lang.String userInfo = c1191hA.k().getUserInfo();
                    if (userInfo != null) {
                        this.r.n(new m40.C1126b(), new R30.r(userInfo));
                    }
                    P30.q qVarB = c0547bB.b();
                    P30.q qVar3 = this.x;
                    if (qVar3 != null) {
                        qVar = qVar3;
                    } else {
                        java.net.URI uriK = c1191hA.k();
                        if (uriK.isAbsolute()) {
                            qVar = Y30.h.b(uriK);
                        }
                    }
                    if (qVar == null) {
                        qVar = c0547bB.t();
                    }
                    c1191hA.H();
                    i(c1191hA, c0547bB);
                    interfaceC1890f.a(y40.InterfaceC1888d.d, qVar);
                    interfaceC1890f.a(y40.InterfaceC1888d.e, qVarB);
                    interfaceC1890f.a(y40.InterfaceC1888d.a, this.q);
                    this.f.g(c1191hA, this.g, interfaceC1890f);
                    wVarA = k(i2, interfaceC1890f);
                    if (wVarA != null) {
                        wVarA.u(this.p);
                        this.f.f(wVarA, this.g, interfaceC1890f);
                        zA = this.d.a(wVarA, interfaceC1890f);
                        if (zA) {
                            long keepAliveDuration = this.e.getKeepAliveDuration(wVarA, interfaceC1890f);
                            if (this.a.f()) {
                                if (keepAliveDuration > 0) {
                                    str = "for " + keepAliveDuration + org.eclipse.jgit.transport.M.c + java.util.concurrent.TimeUnit.MILLISECONDS;
                                } else {
                                    str = "indefinitely";
                                }
                                this.a.o("Connection can be kept alive " + str);
                            }
                            this.q.f1(keepAliveDuration, java.util.concurrent.TimeUnit.MILLISECONDS);
                        }
                        n40.I iG = g(i2, wVarA, interfaceC1890f);
                        if (iG == null) {
                            z = true;
                        } else {
                            if (zA) {
                                z40.d.a(wVarA.c());
                                this.q.x1();
                            } else {
                                this.q.close();
                                R30.c cVarE = this.s.e();
                                R30.c cVar = R30.c.CHALLENGED;
                                if (cVarE.compareTo(cVar) > 0 && this.s.b() != null && this.s.b().g()) {
                                    this.a.o("Resetting proxy auth state");
                                    this.s.i();
                                }
                                if (this.r.e().compareTo(cVar) > 0 && this.r.b() != null && this.r.b().g()) {
                                    this.a.o("Resetting target auth state");
                                    this.r.i();
                                }
                            }
                            if (!iG.b().equals(i2.b())) {
                                h();
                            }
                            i2 = iG;
                        }
                        if (this.q != null) {
                            if (objB == null) {
                                objB = this.o.a(interfaceC1890f);
                                interfaceC1890f.a(X30.a.l, objB);
                            }
                            if (objB != null) {
                                this.q.V1(objB);
                            }
                        }
                    }
                } catch (n40.N e) {
                    if (this.a.f()) {
                        this.a.o(e.getMessage());
                    }
                    wVarA = e.a();
                }
            } catch (P30.C0315o e2) {
                a();
                throw e2;
            } catch (java.io.IOException e3) {
                a();
                throw e3;
            } catch (o40.C1235e e4) {
                java.io.InterruptedIOException interruptedIOException = new java.io.InterruptedIOException("Connection has been shut down");
                interruptedIOException.initCause(e4);
                throw interruptedIOException;
            } catch (java.lang.RuntimeException e5) {
                a();
                throw e5;
            }
        }
        if (wVarA == null || wVarA.c() == null || !wVarA.c().e()) {
            if (zA) {
                this.q.x1();
            }
            h();
        } else {
            wVarA.b(new a40.C0494b(wVarA.c(), this.q, zA));
        }
        return wVarA;
    }

    public void f(c40.C0547b c0547b, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        int iA;
        c40.C0546a c0546a = new c40.C0546a();
        do {
            c40.C0547b c0547bN = this.q.n();
            iA = c0546a.a(c0547b, c0547bN);
            switch (iA) {
                case -1:
                    throw new P30.C0315o("Unable to establish route: planned = " + c0547b + "; current = " + c0547bN);
                case 0:
                    break;
                case 1:
                case 2:
                    this.q.G(c0547b, interfaceC1890f, this.p);
                    break;
                case 3:
                    boolean zD = d(c0547b, interfaceC1890f);
                    this.a.o("Tunnel to target created.");
                    this.q.i1(zD, this.p);
                    break;
                case 4:
                    int iC = c0547bN.c() - 1;
                    boolean zC = c(c0547b, iC, interfaceC1890f);
                    this.a.o("Tunnel to proxy created.");
                    this.q.B0(c0547b.d(iC), zC, this.p);
                    break;
                case 5:
                    this.q.E0(interfaceC1890f, this.p);
                    break;
                default:
                    throw new java.lang.IllegalStateException("Unknown step indicator " + iA + " from RouteDirector.");
            }
        } while (iA > 0);
    }

    public n40.I g(n40.I i, P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.lang.NumberFormatException, java.io.IOException {
        c40.C0547b c0547bB = i.b();
        n40.C1191H c1191hA = i.a();
        w40.i params = c1191hA.getParams();
        if (W30.f.c(params)) {
            P30.q qVarT = (P30.q) interfaceC1890f.b(y40.InterfaceC1888d.d);
            if (qVarT == null) {
                qVarT = c0547bB.t();
            }
            P30.q qVar = qVarT.b() < 0 ? new P30.q(qVarT.a(), this.b.m().b(qVarT).a(), qVarT.c()) : qVarT;
            if (this.t.b(qVar, wVar, this.l, this.r, interfaceC1890f)) {
                if (this.t.a(qVar, wVar, this.l, this.r, interfaceC1890f)) {
                    return i;
                }
            }
            P30.q qVarB = c0547bB.b();
            if (this.t.b(qVarB, wVar, this.n, this.s, interfaceC1890f)) {
                if (this.t.a(qVarB == null ? c0547bB.t() : qVarB, wVar, this.n, this.s, interfaceC1890f)) {
                    return i;
                }
            }
        }
        if (!W30.f.d(params) || !this.j.a(c1191hA, wVar, interfaceC1890f)) {
            return null;
        }
        int i2 = this.v;
        if (i2 >= this.w) {
            throw new T30.n("Maximum redirects (" + this.w + ") exceeded");
        }
        this.v = i2 + 1;
        this.x = null;
        V30.l lVarB = this.j.b(c1191hA, wVar, interfaceC1890f);
        lVarB.f(c1191hA.E().C());
        java.net.URI uriK = lVarB.k();
        P30.q qVarB2 = Y30.h.b(uriK);
        if (qVarB2 == null) {
            throw new P30.H("Redirect URI does not specify a valid host name: " + uriK);
        }
        if (!c0547bB.t().equals(qVarB2)) {
            this.a.o("Resetting target auth state");
            this.r.i();
            R30.d dVarB = this.s.b();
            if (dVarB != null && dVarB.g()) {
                this.a.o("Resetting proxy auth state");
                this.s.i();
            }
        }
        n40.C1191H c1191hL = l(lVarB);
        c1191hL.u(params);
        c40.C0547b c0547bE = e(qVarB2, c1191hL, interfaceC1890f);
        n40.I i3 = new n40.I(c1191hL, c0547bE);
        if (this.a.f()) {
            this.a.o("Redirecting to '" + uriK + "' via " + c0547bE);
        }
        return i3;
    }

    public void h() {
        try {
            this.q.o();
        } catch (java.io.IOException e) {
            this.a.k("IOException releasing connection", e);
        }
        this.q = null;
    }

    public void i(n40.C1191H c1191h, c40.C0547b c0547b) throws P30.H {
        try {
            java.net.URI uriK = c1191h.k();
            c1191h.K((c0547b.b() == null || c0547b.a()) ? uriK.isAbsolute() ? Y30.h.i(uriK, null, true) : Y30.h.g(uriK) : !uriK.isAbsolute() ? Y30.h.i(uriK, c0547b.t(), true) : Y30.h.g(uriK));
        } catch (java.net.URISyntaxException e) {
            throw new P30.H("Invalid URI: " + c1191h.z().getUri(), e);
        }
    }

    public final void j(n40.I i, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        c40.C0547b c0547bB = i.b();
        n40.C1191H c1191hA = i.a();
        int i2 = 0;
        while (true) {
            interfaceC1890f.a(y40.InterfaceC1888d.b, c1191hA);
            i2++;
            try {
                if (this.q.isOpen()) {
                    this.q.E(w40.h.e(this.p));
                } else {
                    this.q.G(c0547bB, interfaceC1890f, this.p);
                }
                f(c0547bB, interfaceC1890f);
                return;
            } catch (java.io.IOException e) {
                try {
                    this.q.close();
                } catch (java.io.IOException unused) {
                }
                if (!this.h.retryRequest(e, i2, interfaceC1890f)) {
                    throw e;
                }
                if (this.a.a()) {
                    this.a.p("I/O exception (" + e.getClass().getName() + ") caught when connecting to the target host: " + e.getMessage());
                    if (this.a.f()) {
                        this.a.k(e.getMessage(), e);
                    }
                    this.a.p("Retrying connect");
                }
            }
        }
    }

    public final P30.w k(n40.I i, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        n40.C1191H c1191hA = i.a();
        c40.C0547b c0547bB = i.b();
        java.io.IOException e = null;
        while (true) {
            this.u++;
            c1191hA.F();
            if (!c1191hA.G()) {
                this.a.o("Cannot retry non-repeatable request");
                if (e != null) {
                    throw new T30.m("Cannot retry request with a non-repeatable request entity.  The cause lists the reason the original request failed.", e);
                }
                throw new T30.m("Cannot retry request with a non-repeatable request entity.");
            }
            try {
                if (!this.q.isOpen()) {
                    if (c0547bB.a()) {
                        this.a.o("Proxied connection. Need to start over.");
                        return null;
                    }
                    this.a.o("Reopening the direct connection.");
                    this.q.G(c0547bB, interfaceC1890f, this.p);
                }
                if (this.a.f()) {
                    this.a.o("Attempt " + this.u + " to execute request");
                }
                return this.f.e(c1191hA, this.q, interfaceC1890f);
            } catch (java.io.IOException e2) {
                e = e2;
                this.a.o("Closing the connection.");
                try {
                    this.q.close();
                } catch (java.io.IOException unused) {
                }
                if (!this.h.retryRequest(e, c1191hA.D(), interfaceC1890f)) {
                    throw e;
                }
                if (this.a.a()) {
                    this.a.p("I/O exception (" + e.getClass().getName() + ") caught when processing request: " + e.getMessage());
                }
                if (this.a.f()) {
                    this.a.k(e.getMessage(), e);
                }
                this.a.p("Retrying request");
            }
        }
    }

    public final n40.C1191H l(P30.t tVar) throws P30.H {
        return tVar instanceof P30.InterfaceC0314n ? new n40.C1184A((P30.InterfaceC0314n) tVar) : new n40.C1191H(tVar);
    }

    @java.lang.Deprecated
    public w(N30.a aVar, y40.C1894j c1894j, a40.InterfaceC0495c interfaceC0495c, P30.InterfaceC0302b interfaceC0302b, a40.InterfaceC0500h interfaceC0500h, c40.InterfaceC0549d interfaceC0549d, y40.InterfaceC1893i interfaceC1893i, T30.k kVar, T30.p pVar, T30.b bVar, T30.b bVar2, T30.t tVar, w40.i iVar) {
        this(N30.i.q(n40.w.class), c1894j, interfaceC0495c, interfaceC0302b, interfaceC0500h, interfaceC0549d, interfaceC1893i, kVar, pVar, new n40.C1195d(bVar), new n40.C1195d(bVar2), tVar, iVar);
    }

    public w(N30.a aVar, y40.C1894j c1894j, a40.InterfaceC0495c interfaceC0495c, P30.InterfaceC0302b interfaceC0302b, a40.InterfaceC0500h interfaceC0500h, c40.InterfaceC0549d interfaceC0549d, y40.InterfaceC1893i interfaceC1893i, T30.k kVar, T30.p pVar, T30.c cVar, T30.c cVar2, T30.t tVar, w40.i iVar) {
        if (aVar == null) {
            throw new java.lang.IllegalArgumentException("Log may not be null.");
        }
        if (c1894j == null) {
            throw new java.lang.IllegalArgumentException("Request executor may not be null.");
        }
        if (interfaceC0495c == null) {
            throw new java.lang.IllegalArgumentException("Client connection manager may not be null.");
        }
        if (interfaceC0302b == null) {
            throw new java.lang.IllegalArgumentException("Connection reuse strategy may not be null.");
        }
        if (interfaceC0500h == null) {
            throw new java.lang.IllegalArgumentException("Connection keep alive strategy may not be null.");
        }
        if (interfaceC0549d == null) {
            throw new java.lang.IllegalArgumentException("Route planner may not be null.");
        }
        if (interfaceC1893i == null) {
            throw new java.lang.IllegalArgumentException("HTTP protocol processor may not be null.");
        }
        if (kVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request retry handler may not be null.");
        }
        if (pVar == null) {
            throw new java.lang.IllegalArgumentException("Redirect strategy may not be null.");
        }
        if (cVar == null) {
            throw new java.lang.IllegalArgumentException("Target authentication strategy may not be null.");
        }
        if (cVar2 == null) {
            throw new java.lang.IllegalArgumentException("Proxy authentication strategy may not be null.");
        }
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("User token handler may not be null.");
        }
        if (iVar != null) {
            this.a = aVar;
            this.t = new n40.C1185B(aVar);
            this.f = c1894j;
            this.b = interfaceC0495c;
            this.d = interfaceC0302b;
            this.e = interfaceC0500h;
            this.c = interfaceC0549d;
            this.g = interfaceC1893i;
            this.h = kVar;
            this.j = pVar;
            this.l = cVar;
            this.n = cVar2;
            this.o = tVar;
            this.p = iVar;
            if (pVar instanceof n40.v) {
                this.i = ((n40.v) pVar).c();
            } else {
                this.i = null;
            }
            if (cVar instanceof n40.C1195d) {
                this.k = ((n40.C1195d) cVar).f();
            } else {
                this.k = null;
            }
            if (cVar2 instanceof n40.C1195d) {
                this.m = ((n40.C1195d) cVar2).f();
            } else {
                this.m = null;
            }
            this.q = null;
            this.u = 0;
            this.v = 0;
            this.r = new R30.h();
            this.s = new R30.h();
            this.w = iVar.k(W30.c.g, 100);
            return;
        }
        throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
    }
}
