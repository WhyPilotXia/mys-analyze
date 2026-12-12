package o40;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class q implements a40.q {
    public final a40.InterfaceC0495c a;
    public final a40.InterfaceC0497e b;
    public volatile o40.C1242l c;
    public volatile boolean d;
    public volatile long e;

    public q(a40.InterfaceC0495c interfaceC0495c, a40.InterfaceC0497e interfaceC0497e, o40.C1242l c1242l) {
        if (interfaceC0495c == null) {
            throw new java.lang.IllegalArgumentException("Connection manager may not be null");
        }
        if (interfaceC0497e == null) {
            throw new java.lang.IllegalArgumentException("Connection operator may not be null");
        }
        if (c1242l == null) {
            throw new java.lang.IllegalArgumentException("HTTP pool entry may not be null");
        }
        this.a = interfaceC0495c;
        this.b = interfaceC0497e;
        this.c = c1242l;
        this.d = false;
        this.e = Long.MAX_VALUE;
    }

    @Override // a40.q
    public void B0(P30.q qVar, boolean z, w40.i iVar) throws java.io.IOException {
        a40.s sVarB;
        if (qVar == null) {
            throw new java.lang.IllegalArgumentException("Next proxy amy not be null");
        }
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        synchronized (this) {
            if (this.c == null) {
                throw new o40.C1235e();
            }
            if (!this.c.p().k()) {
                throw new java.lang.IllegalStateException("Connection not open");
            }
            sVarB = this.c.b();
        }
        sVarB.G1(null, qVar, z, iVar);
        synchronized (this) {
            try {
                if (this.c == null) {
                    throw new java.io.InterruptedIOException();
                }
                this.c.p().o(qVar, z);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // P30.InterfaceC0311k
    public int D0() {
        return b().D0();
    }

    @Override // P30.InterfaceC0311k
    public void E(int i) {
        b().E(i);
    }

    @Override // a40.q
    public void E0(y40.InterfaceC1890f interfaceC1890f, w40.i iVar) throws java.io.IOException {
        P30.q qVarT;
        a40.s sVarB;
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        synchronized (this) {
            if (this.c == null) {
                throw new o40.C1235e();
            }
            c40.C0551f c0551fP = this.c.p();
            if (!c0551fP.k()) {
                throw new java.lang.IllegalStateException("Connection not open");
            }
            if (!c0551fP.a()) {
                throw new java.lang.IllegalStateException("Protocol layering without a tunnel not supported");
            }
            if (c0551fP.g()) {
                throw new java.lang.IllegalStateException("Multiple protocol layering not supported");
            }
            qVarT = c0551fP.t();
            sVarB = this.c.b();
        }
        this.b.c(sVarB, qVarT, interfaceC1890f, iVar);
        synchronized (this) {
            try {
                if (this.c == null) {
                    throw new java.io.InterruptedIOException();
                }
                this.c.p().l(sVarB.h());
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // a40.q
    public void G(c40.C0547b c0547b, y40.InterfaceC1890f interfaceC1890f, w40.i iVar) throws java.io.IOException {
        a40.s sVarB;
        if (c0547b == null) {
            throw new java.lang.IllegalArgumentException("Route may not be null");
        }
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        synchronized (this) {
            if (this.c == null) {
                throw new o40.C1235e();
            }
            if (this.c.p().k()) {
                throw new java.lang.IllegalStateException("Connection already open");
            }
            sVarB = this.c.b();
        }
        P30.q qVarB = c0547b.b();
        this.b.b(sVarB, qVarB != null ? qVarB : c0547b.t(), c0547b.getLocalAddress(), interfaceC1890f, iVar);
        synchronized (this) {
            try {
                if (this.c == null) {
                    throw new java.io.InterruptedIOException();
                }
                c40.C0551f c0551fP = this.c.p();
                if (qVarB == null) {
                    c0551fP.j(sVarB.h());
                } else {
                    c0551fP.i(qVarB, sVarB.h());
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // P30.InterfaceC0310j
    public void J1(P30.w wVar) throws P30.C0315o, java.io.IOException {
        b().J1(wVar);
    }

    @Override // a40.q
    public boolean L1() {
        return this.d;
    }

    @Override // P30.InterfaceC0310j
    public P30.w N0() throws P30.C0315o, java.io.IOException {
        return b().N0();
    }

    @Override // a40.q
    public void V1(java.lang.Object obj) {
        c().l(obj);
    }

    public o40.C1242l a() {
        o40.C1242l c1242l = this.c;
        this.c = null;
        return c1242l;
    }

    public final a40.s b() {
        o40.C1242l c1242l = this.c;
        if (c1242l != null) {
            return c1242l.b();
        }
        throw new o40.C1235e();
    }

    @Override // P30.InterfaceC0311k
    public boolean b0() {
        a40.s sVarF = f();
        if (sVarF != null) {
            return sVarF.b0();
        }
        return true;
    }

    public final o40.C1242l c() {
        o40.C1242l c1242l = this.c;
        if (c1242l != null) {
            return c1242l;
        }
        throw new o40.C1235e();
    }

    @Override // P30.InterfaceC0311k, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        o40.C1242l c1242l = this.c;
        if (c1242l != null) {
            a40.s sVarB = c1242l.b();
            c1242l.p().m();
            sVarB.close();
        }
    }

    @Override // a40.InterfaceC0502j
    public void d() {
        synchronized (this) {
            try {
                if (this.c == null) {
                    return;
                }
                this.d = false;
                try {
                    this.c.b().shutdown();
                } catch (java.io.IOException unused) {
                }
                this.a.j(this, this.e, java.util.concurrent.TimeUnit.MILLISECONDS);
                this.c = null;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // P30.InterfaceC0310j
    public void d2(P30.t tVar) throws P30.C0315o, java.io.IOException {
        b().d2(tVar);
    }

    public java.lang.Object e(java.lang.String str) {
        a40.s sVarB = b();
        if (sVarB instanceof y40.InterfaceC1890f) {
            return ((y40.InterfaceC1890f) sVarB).b(str);
        }
        return null;
    }

    public final a40.s f() {
        o40.C1242l c1242l = this.c;
        if (c1242l == null) {
            return null;
        }
        return c1242l.b();
    }

    @Override // a40.q
    public void f1(long j, java.util.concurrent.TimeUnit timeUnit) {
        if (j > 0) {
            this.e = timeUnit.toMillis(j);
        } else {
            this.e = -1L;
        }
    }

    @Override // P30.InterfaceC0310j
    public void flush() throws java.io.IOException {
        b().flush();
    }

    public a40.InterfaceC0495c g() {
        return this.a;
    }

    @Override // P30.r
    public java.net.InetAddress getLocalAddress() {
        return b().getLocalAddress();
    }

    @Override // P30.r
    public int getLocalPort() {
        return b().getLocalPort();
    }

    @Override // P30.InterfaceC0311k
    public P30.InterfaceC0312l getMetrics() {
        return b().getMetrics();
    }

    @Override // a40.q
    public java.lang.Object getState() {
        return c().g();
    }

    @Override // a40.q, a40.p
    public boolean h() {
        return b().h();
    }

    @Override // a40.q
    public void i1(boolean z, w40.i iVar) throws java.io.IOException {
        P30.q qVarT;
        a40.s sVarB;
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        synchronized (this) {
            if (this.c == null) {
                throw new o40.C1235e();
            }
            c40.C0551f c0551fP = this.c.p();
            if (!c0551fP.k()) {
                throw new java.lang.IllegalStateException("Connection not open");
            }
            if (c0551fP.a()) {
                throw new java.lang.IllegalStateException("Connection is already tunnelled");
            }
            qVarT = c0551fP.t();
            sVarB = this.c.b();
        }
        sVarB.G1(null, qVarT, z, iVar);
        synchronized (this) {
            try {
                if (this.c == null) {
                    throw new java.io.InterruptedIOException();
                }
                this.c.p().p(z);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // P30.InterfaceC0311k
    public boolean isOpen() {
        a40.s sVarF = f();
        if (sVarF != null) {
            return sVarF.isOpen();
        }
        return false;
    }

    public o40.C1242l j() {
        return this.c;
    }

    @Override // P30.r
    public java.net.InetAddress k() {
        return b().k();
    }

    @Override // a40.q, a40.p
    public c40.C0547b n() {
        return c().n();
    }

    @Override // P30.InterfaceC0310j
    public void n0(P30.InterfaceC0314n interfaceC0314n) throws P30.C0315o, java.io.IOException {
        b().n0(interfaceC0314n);
    }

    @Override // a40.InterfaceC0502j
    public void o() {
        synchronized (this) {
            try {
                if (this.c == null) {
                    return;
                }
                this.a.j(this, this.e, java.util.concurrent.TimeUnit.MILLISECONDS);
                this.c = null;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // P30.r
    public int p() {
        return b().p();
    }

    @Override // a40.q, a40.p
    public javax.net.ssl.SSLSession q() {
        java.net.Socket socketH0 = b().H0();
        if (socketH0 instanceof javax.net.ssl.SSLSocket) {
            return ((javax.net.ssl.SSLSocket) socketH0).getSession();
        }
        return null;
    }

    public java.lang.Object r(java.lang.String str) {
        a40.s sVarB = b();
        if (sVarB instanceof y40.InterfaceC1890f) {
            return ((y40.InterfaceC1890f) sVarB).c(str);
        }
        return null;
    }

    public void s(java.lang.String str, java.lang.Object obj) {
        a40.s sVarB = b();
        if (sVarB instanceof y40.InterfaceC1890f) {
            ((y40.InterfaceC1890f) sVarB).a(str, obj);
        }
    }

    @Override // P30.InterfaceC0311k
    public void shutdown() throws java.io.IOException {
        o40.C1242l c1242l = this.c;
        if (c1242l != null) {
            a40.s sVarB = c1242l.b();
            c1242l.p().m();
            sVarB.shutdown();
        }
    }

    @Override // P30.InterfaceC0310j
    public boolean t1(int i) throws java.io.IOException {
        return b().t1(i);
    }

    @Override // a40.q
    public void x1() {
        this.d = true;
    }

    @Override // a40.q
    public void z0() {
        this.d = false;
    }
}
