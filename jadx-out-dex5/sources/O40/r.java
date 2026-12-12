package o40;

@Q30.d
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class r implements a40.InterfaceC0495c, x40.InterfaceC1864d<c40.C0547b> {
    public final N30.a a;
    public final d40.j b;
    public final o40.C1241k c;
    public final a40.InterfaceC0497e d;
    public final a40.InterfaceC0503k e;

    public class a implements a40.InterfaceC0498f {
        public final /* synthetic */ java.util.concurrent.Future a;

        public a(java.util.concurrent.Future future) {
            this.a = future;
        }

        @Override // a40.InterfaceC0498f
        public void a() {
            this.a.cancel(true);
        }

        @Override // a40.InterfaceC0498f
        public a40.q b(long j, java.util.concurrent.TimeUnit timeUnit) throws java.lang.InterruptedException, a40.C0501i {
            return o40.r.this.t(this.a, j, timeUnit);
        }
    }

    public r(d40.j jVar) {
        this(jVar, -1L, java.util.concurrent.TimeUnit.MILLISECONDS);
    }

    @Override // a40.InterfaceC0495c
    public void a() {
        this.a.o("Closing expired connections");
        this.c.j();
    }

    @Override // x40.InterfaceC1864d
    public int b() {
        return this.c.b();
    }

    @Override // a40.InterfaceC0495c
    public a40.InterfaceC0498f c(c40.C0547b c0547b, java.lang.Object obj) {
        if (c0547b == null) {
            throw new java.lang.IllegalArgumentException("HTTP route may not be null");
        }
        if (this.a.f()) {
            this.a.o("Connection request: " + o(c0547b, obj) + q(c0547b));
        }
        return new o40.r.a(this.c.s(c0547b, obj));
    }

    @Override // x40.InterfaceC1864d
    public void d(int i) {
        this.c.d(i);
    }

    @Override // x40.InterfaceC1864d
    public int e() {
        return this.c.e();
    }

    @Override // x40.InterfaceC1864d
    public x40.g f() {
        return this.c.f();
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
        if (this.a.f()) {
            this.a.o("Closing connections idle longer than " + j + org.eclipse.jgit.transport.M.c + timeUnit);
        }
        this.c.m(j, timeUnit);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a7 A[Catch: all -> 0x0015, TryCatch #0 {, blocks: (B:7:0x000d, B:9:0x0013, B:37:0x0096, B:39:0x00a7, B:40:0x00ce, B:42:0x00d0, B:43:0x00d9, B:13:0x0018, B:15:0x001e, B:17:0x0024, B:22:0x002c, B:24:0x0034, B:25:0x003b, B:30:0x0047, B:34:0x0058, B:36:0x0074, B:29:0x0045), top: B:50:0x000d, inners: #1 }] */
    @Override // a40.InterfaceC0495c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(a40.q qVar, long j, java.util.concurrent.TimeUnit timeUnit) {
        java.lang.String str;
        if (!(qVar instanceof o40.q)) {
            throw new java.lang.IllegalArgumentException("Connection class mismatch, connection not obtained from this manager.");
        }
        o40.q qVar2 = (o40.q) qVar;
        if (qVar2.g() != this) {
            throw new java.lang.IllegalStateException("Connection not obtained from this manager.");
        }
        synchronized (qVar2) {
            o40.C1242l c1242lA = qVar2.a();
            if (c1242lA == null) {
                return;
            }
            try {
                if (qVar2.isOpen() && !qVar2.L1()) {
                    try {
                        qVar2.shutdown();
                    } catch (java.io.IOException e) {
                        if (this.a.f()) {
                            this.a.k("I/O exception shutting down released connection", e);
                        }
                    }
                    if (qVar2.L1()) {
                    }
                    this.c.a(c1242lA, qVar2.L1());
                    if (this.a.f()) {
                    }
                    return;
                }
                if (qVar2.L1()) {
                    c1242lA.m(j, timeUnit != null ? timeUnit : java.util.concurrent.TimeUnit.MILLISECONDS);
                    if (this.a.f()) {
                        if (j > 0) {
                            str = "for " + j + org.eclipse.jgit.transport.M.c + timeUnit;
                        } else {
                            str = "indefinitely";
                        }
                        this.a.o("Connection " + p(c1242lA) + " can be kept alive " + str);
                    }
                }
                this.c.a(c1242lA, qVar2.L1());
                if (this.a.f()) {
                    this.a.o("Connection released: " + p(c1242lA) + q(c1242lA.f()));
                }
                return;
            } catch (java.lang.Throwable th) {
                this.c.a(c1242lA, qVar2.L1());
                throw th;
            }
        }
    }

    @Override // x40.InterfaceC1864d
    public void l(int i) {
        this.c.l(i);
    }

    @Override // a40.InterfaceC0495c
    public d40.j m() {
        return this.b;
    }

    public a40.InterfaceC0497e n(d40.j jVar) {
        return new o40.C1237g(jVar, this.e);
    }

    public final java.lang.String o(c40.C0547b c0547b, java.lang.Object obj) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("[route: ");
        sb.append(c0547b);
        sb.append("]");
        if (obj != null) {
            sb.append("[state: ");
            sb.append(obj);
            sb.append("]");
        }
        return sb.toString();
    }

    public final java.lang.String p(o40.C1242l c1242l) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("[id: ");
        sb.append(c1242l.e());
        sb.append("]");
        sb.append("[route: ");
        sb.append(c1242l.f());
        sb.append("]");
        java.lang.Object objG = c1242l.g();
        if (objG != null) {
            sb.append("[state: ");
            sb.append(objG);
            sb.append("]");
        }
        return sb.toString();
    }

    public final java.lang.String q(c40.C0547b c0547b) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        x40.g gVarF = this.c.f();
        x40.g gVarK = this.c.k(c0547b);
        sb.append("[total kept alive: ");
        sb.append(gVarF.a());
        sb.append(F60.c.b);
        sb.append("route allocated: ");
        sb.append(gVarK.b() + gVarK.a());
        sb.append(" of ");
        sb.append(gVarK.c());
        sb.append(F60.c.b);
        sb.append("total allocated: ");
        sb.append(gVarF.b() + gVarF.a());
        sb.append(" of ");
        sb.append(gVarF.c());
        sb.append("]");
        return sb.toString();
    }

    @Override // x40.InterfaceC1864d
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public int g(c40.C0547b c0547b) {
        return this.c.g(c0547b);
    }

    @Override // x40.InterfaceC1864d
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public x40.g k(c40.C0547b c0547b) {
        return this.c.k(c0547b);
    }

    @Override // a40.InterfaceC0495c
    public void shutdown() {
        this.a.o("Connection manager is shutting down");
        try {
            this.c.v();
        } catch (java.io.IOException e) {
            this.a.k("I/O exception shutting down connection manager", e);
        }
        this.a.o("Connection manager shut down");
    }

    public a40.q t(java.util.concurrent.Future<o40.C1242l> future, long j, java.util.concurrent.TimeUnit timeUnit) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, a40.C0501i, java.util.concurrent.TimeoutException {
        try {
            o40.C1242l c1242l = future.get(j, timeUnit);
            if (c1242l == null || future.isCancelled()) {
                throw new java.lang.InterruptedException();
            }
            if (c1242l.b() == null) {
                throw new java.lang.IllegalStateException("Pool entry with no connection");
            }
            if (this.a.f()) {
                this.a.o("Connection leased: " + p(c1242l) + q(c1242l.f()));
            }
            return new o40.q(this, this.d, c1242l);
        } catch (java.util.concurrent.ExecutionException e) {
            e = e;
            java.lang.Throwable cause = e.getCause();
            if (cause != null) {
                e = cause;
            }
            this.a.h("Unexpected exception leasing connection from pool", e);
            throw new java.lang.InterruptedException();
        } catch (java.util.concurrent.TimeoutException unused) {
            throw new a40.C0501i("Timeout waiting for connection from pool");
        }
    }

    @Override // x40.InterfaceC1864d
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void i(c40.C0547b c0547b, int i) {
        this.c.i(c0547b, i);
    }

    public r(d40.j jVar, a40.InterfaceC0503k interfaceC0503k) {
        this(jVar, -1L, java.util.concurrent.TimeUnit.MILLISECONDS, interfaceC0503k);
    }

    public r() {
        this(o40.t.a());
    }

    public r(d40.j jVar, long j, java.util.concurrent.TimeUnit timeUnit) {
        this(jVar, j, timeUnit, new o40.v());
    }

    public r(d40.j jVar, long j, java.util.concurrent.TimeUnit timeUnit, a40.InterfaceC0503k interfaceC0503k) throws N30.b {
        N30.a aVarQ = N30.i.q(getClass());
        this.a = aVarQ;
        if (jVar == null) {
            throw new java.lang.IllegalArgumentException("Scheme registry may not be null");
        }
        if (interfaceC0503k != null) {
            this.b = jVar;
            this.e = interfaceC0503k;
            a40.InterfaceC0497e interfaceC0497eN = n(jVar);
            this.d = interfaceC0497eN;
            this.c = new o40.C1241k(aVarQ, interfaceC0497eN, 2, 20, j, timeUnit);
            return;
        }
        throw new java.lang.IllegalArgumentException("DNS resolver may not be null");
    }
}
