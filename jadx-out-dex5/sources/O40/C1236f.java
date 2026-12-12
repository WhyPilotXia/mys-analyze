package o40;

@Q30.c
/* renamed from: o40.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1236f extends l40.k implements a40.s, y40.InterfaceC1890f {
    public volatile java.net.Socket n;
    public P30.q o;
    public boolean p;
    public volatile boolean q;
    public final N30.a k = N30.i.q(getClass());
    public final N30.a l = N30.i.r("org.apache.http.headers");
    public final N30.a m = N30.i.r("org.apache.http.wire");
    public final java.util.Map<java.lang.String, java.lang.Object> r = new java.util.HashMap();

    @Override // a40.s
    public void G1(java.net.Socket socket, P30.q qVar, boolean z, w40.i iVar) throws java.io.IOException {
        d();
        if (qVar == null) {
            throw new java.lang.IllegalArgumentException("Target host must not be null.");
        }
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("Parameters must not be null.");
        }
        if (socket != null) {
            this.n = socket;
            B(socket, iVar);
        }
        this.o = qVar;
        this.p = z;
    }

    @Override // l40.k
    public final java.net.Socket H0() {
        return this.n;
    }

    @Override // a40.s
    public void K0(boolean z, w40.i iVar) throws java.io.IOException {
        z();
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("Parameters must not be null.");
        }
        this.p = z;
        B(this.n, iVar);
    }

    @Override // l40.AbstractC1102a, P30.InterfaceC0310j
    public P30.w N0() throws java.lang.IllegalStateException, P30.C0315o, java.io.IOException {
        P30.w wVarN0 = super.N0();
        if (this.k.f()) {
            this.k.o("Receiving response: " + wVarN0.r());
        }
        if (this.l.f()) {
            this.l.o("<< " + wVarN0.r().toString());
            for (P30.InterfaceC0306f interfaceC0306f : wVarN0.C()) {
                this.l.o("<< " + interfaceC0306f.toString());
            }
        }
        return wVarN0;
    }

    @Override // l40.k
    public u40.f P(java.net.Socket socket, int i, w40.i iVar) throws java.io.IOException {
        if (i == -1) {
            i = 8192;
        }
        u40.f fVarP = super.P(socket, i, iVar);
        return this.m.f() ? new o40.o(fVarP, new o40.w(this.m), w40.l.b(iVar)) : fVarP;
    }

    @Override // l40.k
    public u40.g Q(java.net.Socket socket, int i, w40.i iVar) throws java.io.IOException {
        if (i == -1) {
            i = 8192;
        }
        u40.g gVarQ = super.Q(socket, i, iVar);
        return this.m.f() ? new o40.p(gVarQ, new o40.w(this.m), w40.l.b(iVar)) : gVarQ;
    }

    @Override // a40.s
    public void V0(java.net.Socket socket, P30.q qVar) throws java.io.IOException {
        z();
        this.n = socket;
        this.o = qVar;
        if (this.q) {
            socket.close();
            throw new java.io.InterruptedIOException("Connection already shutdown");
        }
    }

    @Override // y40.InterfaceC1890f
    public void a(java.lang.String str, java.lang.Object obj) {
        this.r.put(str, obj);
    }

    @Override // y40.InterfaceC1890f
    public java.lang.Object b(java.lang.String str) {
        return this.r.get(str);
    }

    @Override // y40.InterfaceC1890f
    public java.lang.Object c(java.lang.String str) {
        return this.r.remove(str);
    }

    @Override // l40.k, P30.InterfaceC0311k, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            super.close();
            if (this.k.f()) {
                this.k.o("Connection " + this + " closed");
            }
        } catch (java.io.IOException e) {
            this.k.k("I/O error closing connection", e);
        }
    }

    @Override // l40.AbstractC1102a, P30.InterfaceC0310j
    public void d2(P30.t tVar) throws java.lang.IllegalStateException, P30.C0315o, java.io.IOException {
        if (this.k.f()) {
            this.k.o("Sending request: " + tVar.z());
        }
        super.d2(tVar);
        if (this.l.f()) {
            this.l.o(">> " + tVar.z().toString());
            for (P30.InterfaceC0306f interfaceC0306f : tVar.C()) {
                this.l.o(">> " + interfaceC0306f.toString());
            }
        }
    }

    @Override // a40.s
    public final boolean h() {
        return this.p;
    }

    @Override // l40.AbstractC1102a
    public u40.InterfaceC1618c<P30.w> r(u40.f fVar, P30.x xVar, w40.i iVar) {
        return new o40.C1238h(fVar, null, xVar, iVar);
    }

    @Override // l40.k, P30.InterfaceC0311k
    public void shutdown() throws java.io.IOException {
        this.q = true;
        try {
            super.shutdown();
            if (this.k.f()) {
                this.k.o("Connection " + this + " shut down");
            }
            java.net.Socket socket = this.n;
            if (socket != null) {
                socket.close();
            }
        } catch (java.io.IOException e) {
            this.k.k("I/O error shutting down connection", e);
        }
    }

    @Override // a40.s
    public final P30.q t() {
        return this.o;
    }
}
