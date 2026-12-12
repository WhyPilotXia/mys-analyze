package o40;

@Q30.d
@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class u implements a40.InterfaceC0495c {
    public static final java.lang.String j = "Invalid use of SingleClientConnManager: connection still allocated.\nMake sure to release the connection before allocating another one.";
    public final N30.a a;
    public final d40.j b;
    public final a40.InterfaceC0497e c;
    public final boolean d;

    @Q30.a("this")
    public volatile o40.u.c e;

    @Q30.a("this")
    public volatile o40.u.b f;

    @Q30.a("this")
    public volatile long g;

    @Q30.a("this")
    public volatile long h;
    public volatile boolean i;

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
            return o40.u.this.e(this.a, this.b);
        }
    }

    public class b extends o40.AbstractC1233c {
        public b(o40.u.c cVar, c40.C0547b c0547b) {
            super(o40.u.this, cVar);
            x1();
            cVar.c = c0547b;
        }
    }

    public class c extends o40.AbstractC1232b {
        public c() {
            super(o40.u.this.c, null);
        }

        public void h() throws java.io.IOException {
            e();
            if (this.b.isOpen()) {
                this.b.close();
            }
        }

        public void i() throws java.io.IOException {
            e();
            if (this.b.isOpen()) {
                this.b.shutdown();
            }
        }
    }

    public u(w40.i iVar, d40.j jVar) {
        this(jVar);
    }

    @Override // a40.InterfaceC0495c
    public void a() throws java.lang.IllegalStateException {
        if (java.lang.System.currentTimeMillis() >= this.h) {
            h(0L, java.util.concurrent.TimeUnit.MILLISECONDS);
        }
    }

    public final void b() throws java.lang.IllegalStateException {
        if (this.i) {
            throw new java.lang.IllegalStateException("Manager is shut down.");
        }
    }

    @Override // a40.InterfaceC0495c
    public final a40.InterfaceC0498f c(c40.C0547b c0547b, java.lang.Object obj) {
        return new o40.u.a(c0547b, obj);
    }

    public a40.InterfaceC0497e d(d40.j jVar) {
        return new o40.C1237g(jVar);
    }

    public a40.q e(c40.C0547b c0547b, java.lang.Object obj) throws java.lang.IllegalStateException {
        boolean z;
        o40.u.b bVar;
        if (c0547b == null) {
            throw new java.lang.IllegalArgumentException("Route may not be null.");
        }
        b();
        if (this.a.f()) {
            this.a.o("Get connection for route " + c0547b);
        }
        synchronized (this) {
            if (this.f != null) {
                throw new java.lang.IllegalStateException(j);
            }
            a();
            boolean z2 = true;
            boolean z3 = false;
            if (this.e.b.isOpen()) {
                c40.C0551f c0551f = this.e.e;
                z3 = c0551f == null || !c0551f.n().equals(c0547b);
                z = false;
            } else {
                z = true;
            }
            if (z3) {
                try {
                    this.e.i();
                } catch (java.io.IOException e) {
                    this.a.k("Problem shutting down connection.", e);
                }
            } else {
                z2 = z;
            }
            if (z2) {
                this.e = new o40.u.c();
            }
            this.f = new o40.u.b(this.e, c0547b);
            bVar = this.f;
        }
        return bVar;
    }

    public void f() {
        o40.u.b bVar = this.f;
        if (bVar == null) {
            return;
        }
        bVar.g();
        synchronized (this) {
            try {
                this.e.i();
            } catch (java.io.IOException e) {
                this.a.k("Problem while shutting down connection.", e);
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033 A[Catch: all -> 0x0029, DONT_GENERATE, TryCatch #0 {, blocks: (B:5:0x0006, B:7:0x000a, B:9:0x0014, B:12:0x0023, B:17:0x002c, B:18:0x0033), top: B:24:0x0006, inners: #1 }] */
    @Override // a40.InterfaceC0495c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void h(long j2, java.util.concurrent.TimeUnit timeUnit) throws java.lang.IllegalStateException {
        b();
        if (timeUnit == null) {
            throw new java.lang.IllegalArgumentException("Time unit must not be null.");
        }
        synchronized (this) {
            if (this.f == null && this.e.b.isOpen()) {
                if (this.g <= java.lang.System.currentTimeMillis() - timeUnit.toMillis(j2)) {
                    try {
                        this.e.h();
                    } catch (java.io.IOException e) {
                        this.a.k("Problem closing idle connection.", e);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008b, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0092, code lost:
    
        throw r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00e8, code lost:
    
        throw r10;
     */
    @Override // a40.InterfaceC0495c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(a40.q qVar, long j2, java.util.concurrent.TimeUnit timeUnit) throws java.lang.IllegalStateException {
        b();
        if (!(qVar instanceof o40.u.b)) {
            throw new java.lang.IllegalArgumentException("Connection class mismatch, connection not obtained from this manager.");
        }
        if (this.a.f()) {
            this.a.o("Releasing connection " + qVar);
        }
        o40.u.b bVar = (o40.u.b) qVar;
        synchronized (bVar) {
            try {
                if (bVar.f == null) {
                    return;
                }
                a40.InterfaceC0495c interfaceC0495cJ = bVar.j();
                if (interfaceC0495cJ != null && interfaceC0495cJ != this) {
                    throw new java.lang.IllegalArgumentException("Connection not obtained from this manager.");
                }
                try {
                    if (bVar.isOpen() && (this.d || !bVar.L1())) {
                        if (this.a.f()) {
                            this.a.o("Released connection open but not reusable.");
                        }
                        bVar.shutdown();
                    }
                    bVar.g();
                    synchronized (this) {
                        this.f = null;
                        this.g = java.lang.System.currentTimeMillis();
                        if (j2 > 0) {
                            this.h = timeUnit.toMillis(j2) + this.g;
                        } else {
                            this.h = Long.MAX_VALUE;
                        }
                    }
                } catch (java.io.IOException e) {
                    if (this.a.f()) {
                        this.a.k("Exception shutting down released connection.", e);
                    }
                    bVar.g();
                    synchronized (this) {
                        this.f = null;
                        this.g = java.lang.System.currentTimeMillis();
                        if (j2 > 0) {
                            this.h = timeUnit.toMillis(j2) + this.g;
                        } else {
                            this.h = Long.MAX_VALUE;
                        }
                    }
                }
            } catch (java.lang.Throwable th) {
                throw th;
            } finally {
            }
        }
    }

    @Override // a40.InterfaceC0495c
    public d40.j m() {
        return this.b;
    }

    @Override // a40.InterfaceC0495c
    public void shutdown() {
        this.i = true;
        synchronized (this) {
            try {
                try {
                    if (this.e != null) {
                        this.e.i();
                    }
                    this.e = null;
                } catch (java.io.IOException e) {
                    this.a.k("Problem while shutting down manager.", e);
                    this.e = null;
                }
                this.f = null;
            } catch (java.lang.Throwable th) {
                this.e = null;
                this.f = null;
                throw th;
            }
        }
    }

    public u(d40.j jVar) {
        this.a = N30.i.q(getClass());
        if (jVar == null) {
            throw new java.lang.IllegalArgumentException("Scheme registry must not be null.");
        }
        this.b = jVar;
        this.c = d(jVar);
        this.e = new o40.u.c();
        this.f = null;
        this.g = -1L;
        this.d = false;
        this.i = false;
    }

    public u() {
        this(o40.t.a());
    }
}
