package o40;

@Q30.c
@java.lang.Deprecated
/* renamed from: o40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1231a implements a40.q, y40.InterfaceC1890f {
    public final a40.InterfaceC0495c a;
    public volatile a40.s b;
    public volatile boolean c = false;
    public volatile boolean d = false;
    public volatile long e = Long.MAX_VALUE;

    public AbstractC1231a(a40.InterfaceC0495c interfaceC0495c, a40.s sVar) {
        this.a = interfaceC0495c;
        this.b = sVar;
    }

    @Override // P30.InterfaceC0311k
    public int D0() throws o40.C1235e {
        a40.s sVarR = r();
        f(sVarR);
        return sVarR.D0();
    }

    @Override // P30.InterfaceC0311k
    public void E(int i) throws o40.C1235e {
        a40.s sVarR = r();
        f(sVarR);
        sVarR.E(i);
    }

    @Override // P30.InterfaceC0310j
    public void J1(P30.w wVar) throws P30.C0315o, o40.C1235e, java.io.IOException {
        a40.s sVarR = r();
        f(sVarR);
        z0();
        sVarR.J1(wVar);
    }

    @Override // a40.q
    public boolean L1() {
        return this.c;
    }

    @Override // P30.InterfaceC0310j
    public P30.w N0() throws P30.C0315o, o40.C1235e, java.io.IOException {
        a40.s sVarR = r();
        f(sVarR);
        z0();
        return sVarR.N0();
    }

    @Override // y40.InterfaceC1890f
    public void a(java.lang.String str, java.lang.Object obj) throws o40.C1235e {
        a40.s sVarR = r();
        f(sVarR);
        if (sVarR instanceof y40.InterfaceC1890f) {
            ((y40.InterfaceC1890f) sVarR).a(str, obj);
        }
    }

    @Override // y40.InterfaceC1890f
    public java.lang.Object b(java.lang.String str) throws o40.C1235e {
        a40.s sVarR = r();
        f(sVarR);
        if (sVarR instanceof y40.InterfaceC1890f) {
            return ((y40.InterfaceC1890f) sVarR).b(str);
        }
        return null;
    }

    @Override // P30.InterfaceC0311k
    public boolean b0() {
        a40.s sVarR;
        if (s() || (sVarR = r()) == null) {
            return true;
        }
        return sVarR.b0();
    }

    @Override // y40.InterfaceC1890f
    public java.lang.Object c(java.lang.String str) throws o40.C1235e {
        a40.s sVarR = r();
        f(sVarR);
        if (sVarR instanceof y40.InterfaceC1890f) {
            return ((y40.InterfaceC1890f) sVarR).c(str);
        }
        return null;
    }

    @Override // a40.InterfaceC0502j
    public synchronized void d() {
        if (this.d) {
            return;
        }
        this.d = true;
        z0();
        try {
            shutdown();
        } catch (java.io.IOException unused) {
        }
        this.a.j(this, this.e, java.util.concurrent.TimeUnit.MILLISECONDS);
    }

    @Override // P30.InterfaceC0310j
    public void d2(P30.t tVar) throws P30.C0315o, o40.C1235e, java.io.IOException {
        a40.s sVarR = r();
        f(sVarR);
        z0();
        sVarR.d2(tVar);
    }

    public final void e() throws java.io.InterruptedIOException {
        if (s()) {
            throw new java.io.InterruptedIOException("Connection has been shut down");
        }
    }

    public final void f(a40.s sVar) throws o40.C1235e {
        if (s() || sVar == null) {
            throw new o40.C1235e();
        }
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
    public void flush() throws o40.C1235e, java.io.IOException {
        a40.s sVarR = r();
        f(sVarR);
        sVarR.flush();
    }

    public synchronized void g() {
        this.b = null;
        this.e = Long.MAX_VALUE;
    }

    @Override // P30.r
    public java.net.InetAddress getLocalAddress() throws o40.C1235e {
        a40.s sVarR = r();
        f(sVarR);
        return sVarR.getLocalAddress();
    }

    @Override // P30.r
    public int getLocalPort() throws o40.C1235e {
        a40.s sVarR = r();
        f(sVarR);
        return sVarR.getLocalPort();
    }

    @Override // P30.InterfaceC0311k
    public P30.InterfaceC0312l getMetrics() throws o40.C1235e {
        a40.s sVarR = r();
        f(sVarR);
        return sVarR.getMetrics();
    }

    @Override // a40.q, a40.p
    public boolean h() throws o40.C1235e {
        a40.s sVarR = r();
        f(sVarR);
        return sVarR.h();
    }

    @Override // P30.InterfaceC0311k
    public boolean isOpen() {
        a40.s sVarR = r();
        if (sVarR == null) {
            return false;
        }
        return sVarR.isOpen();
    }

    public a40.InterfaceC0495c j() {
        return this.a;
    }

    @Override // P30.r
    public java.net.InetAddress k() throws o40.C1235e {
        a40.s sVarR = r();
        f(sVarR);
        return sVarR.k();
    }

    @Override // P30.InterfaceC0310j
    public void n0(P30.InterfaceC0314n interfaceC0314n) throws P30.C0315o, o40.C1235e, java.io.IOException {
        a40.s sVarR = r();
        f(sVarR);
        z0();
        sVarR.n0(interfaceC0314n);
    }

    @Override // a40.InterfaceC0502j
    public synchronized void o() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.j(this, this.e, java.util.concurrent.TimeUnit.MILLISECONDS);
    }

    @Override // P30.r
    public int p() throws o40.C1235e {
        a40.s sVarR = r();
        f(sVarR);
        return sVarR.p();
    }

    @Override // a40.q, a40.p
    public javax.net.ssl.SSLSession q() throws o40.C1235e {
        a40.s sVarR = r();
        f(sVarR);
        if (!isOpen()) {
            return null;
        }
        java.net.Socket socketH0 = sVarR.H0();
        if (socketH0 instanceof javax.net.ssl.SSLSocket) {
            return ((javax.net.ssl.SSLSocket) socketH0).getSession();
        }
        return null;
    }

    public a40.s r() {
        return this.b;
    }

    public boolean s() {
        return this.d;
    }

    @Override // P30.InterfaceC0310j
    public boolean t1(int i) throws o40.C1235e, java.io.IOException {
        a40.s sVarR = r();
        f(sVarR);
        return sVarR.t1(i);
    }

    @Override // a40.q
    public void x1() {
        this.c = true;
    }

    @Override // a40.q
    public void z0() {
        this.c = false;
    }
}
