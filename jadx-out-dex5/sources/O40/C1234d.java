package o40;

@Q30.d
/* renamed from: o40.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1234d implements a40.InterfaceC0495c {
    public static final java.util.concurrent.atomic.AtomicLong g = new java.util.concurrent.atomic.AtomicLong();
    public static final java.lang.String h = "Invalid use of BasicClientConnManager: connection still allocated.\nMake sure to release the connection before allocating another one.";
    public final N30.a a;
    public final d40.j b;
    public final a40.InterfaceC0497e c;

    @Q30.a("this")
    public o40.C1242l d;

    @Q30.a("this")
    public o40.q e;

    @Q30.a("this")
    public volatile boolean f;

    /* renamed from: o40.d$a */
    public class a implements a40.InterfaceC0498f {
        public final /* synthetic */ c40.C0547b a;
        public final /* synthetic */ java.lang.Object b;

        public a(c40.C0547b c0547b, java.lang.Object obj) {
            this.a = c0547b;
            this.b = obj;
        }

        @Override // a40.InterfaceC0498f
        public void a() {
        }

        @Override // a40.InterfaceC0498f
        public a40.q b(long j, java.util.concurrent.TimeUnit timeUnit) {
            return o40.C1234d.this.e(this.a, this.b);
        }
    }

    public C1234d(d40.j jVar) {
        this.a = N30.i.q(getClass());
        if (jVar == null) {
            throw new java.lang.IllegalArgumentException("Scheme registry may not be null");
        }
        this.b = jVar;
        this.c = d(jVar);
    }

    @Override // a40.InterfaceC0495c
    public void a() {
        synchronized (this) {
            try {
                b();
                long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
                o40.C1242l c1242l = this.d;
                if (c1242l != null && c1242l.k(jCurrentTimeMillis)) {
                    this.d.a();
                    this.d.p().m();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        if (this.f) {
            throw new java.lang.IllegalStateException("Connection manager has been shut down");
        }
    }

    @Override // a40.InterfaceC0495c
    public final a40.InterfaceC0498f c(c40.C0547b c0547b, java.lang.Object obj) {
        return new o40.C1234d.a(c0547b, obj);
    }

    public a40.InterfaceC0497e d(d40.j jVar) {
        return new o40.C1237g(jVar);
    }

    public a40.q e(c40.C0547b c0547b, java.lang.Object obj) {
        o40.q qVar;
        if (c0547b == null) {
            throw new java.lang.IllegalArgumentException("Route may not be null.");
        }
        synchronized (this) {
            try {
                b();
                if (this.a.f()) {
                    this.a.o("Get connection for route " + c0547b);
                }
                if (this.e != null) {
                    throw new java.lang.IllegalStateException(h);
                }
                o40.C1242l c1242l = this.d;
                if (c1242l != null && !c1242l.o().equals(c0547b)) {
                    this.d.a();
                    this.d = null;
                }
                if (this.d == null) {
                    this.d = new o40.C1242l(this.a, java.lang.Long.toString(g.getAndIncrement()), c0547b, this.c.a(), 0L, java.util.concurrent.TimeUnit.MILLISECONDS);
                }
                if (this.d.k(java.lang.System.currentTimeMillis())) {
                    this.d.a();
                    this.d.p().m();
                }
                qVar = new o40.q(this, this.c, this.d);
                this.e = qVar;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return qVar;
    }

    public final void f(P30.InterfaceC0310j interfaceC0310j) {
        try {
            interfaceC0310j.shutdown();
        } catch (java.io.IOException e) {
            if (this.a.f()) {
                this.a.k("I/O exception shutting down connection", e);
            }
        }
    }

    public void finalize() throws java.lang.Throwable {
        try {
            shutdown();
        } finally {
            super.finalize();
        }
    }

    @Override // a40.InterfaceC0495c
    public void h(long j, java.util.concurrent.TimeUnit timeUnit) {
        if (timeUnit == null) {
            throw new java.lang.IllegalArgumentException("Time unit must not be null.");
        }
        synchronized (this) {
            try {
                b();
                long millis = timeUnit.toMillis(j);
                if (millis < 0) {
                    millis = 0;
                }
                long jCurrentTimeMillis = java.lang.System.currentTimeMillis() - millis;
                o40.C1242l c1242l = this.d;
                if (c1242l != null && c1242l.h() <= jCurrentTimeMillis) {
                    this.d.a();
                    this.d.p().m();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // a40.InterfaceC0495c
    public void j(a40.q qVar, long j, java.util.concurrent.TimeUnit timeUnit) {
        java.lang.String str;
        if (!(qVar instanceof o40.q)) {
            throw new java.lang.IllegalArgumentException("Connection class mismatch, connection not obtained from this manager");
        }
        o40.q qVar2 = (o40.q) qVar;
        synchronized (qVar2) {
            try {
                if (this.a.f()) {
                    this.a.o("Releasing connection " + qVar);
                }
                if (qVar2.j() == null) {
                    return;
                }
                a40.InterfaceC0495c interfaceC0495cG = qVar2.g();
                if (interfaceC0495cG != null && interfaceC0495cG != this) {
                    throw new java.lang.IllegalStateException("Connection not obtained from this manager");
                }
                synchronized (this) {
                    if (this.f) {
                        f(qVar2);
                        return;
                    }
                    try {
                        if (qVar2.isOpen() && !qVar2.L1()) {
                            f(qVar2);
                        }
                        if (qVar2.L1()) {
                            this.d.m(j, timeUnit != null ? timeUnit : java.util.concurrent.TimeUnit.MILLISECONDS);
                            if (this.a.f()) {
                                if (j > 0) {
                                    str = "for " + j + org.eclipse.jgit.transport.M.c + timeUnit;
                                } else {
                                    str = "indefinitely";
                                }
                                this.a.o("Connection can be kept alive " + str);
                            }
                        }
                        qVar2.a();
                        this.e = null;
                        if (this.d.j()) {
                            this.d = null;
                        }
                    } catch (java.lang.Throwable th) {
                        qVar2.a();
                        this.e = null;
                        if (this.d.j()) {
                            this.d = null;
                        }
                        throw th;
                    }
                }
            } finally {
            }
        }
    }

    @Override // a40.InterfaceC0495c
    public d40.j m() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a40.InterfaceC0495c
    public void shutdown() {
        synchronized (this) {
            try {
                this.f = true;
                try {
                    o40.C1242l c1242l = this.d;
                    if (c1242l != null) {
                        c1242l.a();
                    }
                } finally {
                    this.d = null;
                    this.e = null;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public C1234d() {
        this(o40.t.a());
    }
}
