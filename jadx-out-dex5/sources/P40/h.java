package p40;

@Q30.d
@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h implements a40.InterfaceC0495c {
    public final N30.a a;
    public final d40.j b;
    public final p40.AbstractC1424a c;
    public final p40.C1428e d;
    public final a40.InterfaceC0497e e;
    public final b40.g f;

    public class a implements a40.InterfaceC0498f {
        public final /* synthetic */ p40.InterfaceC1429f a;
        public final /* synthetic */ c40.C0547b b;

        public a(p40.InterfaceC1429f interfaceC1429f, c40.C0547b c0547b) {
            this.a = interfaceC1429f;
            this.b = c0547b;
        }

        @Override // a40.InterfaceC0498f
        public void a() {
            this.a.a();
        }

        @Override // a40.InterfaceC0498f
        public a40.q b(long j, java.util.concurrent.TimeUnit timeUnit) throws java.lang.InterruptedException, a40.C0501i {
            if (this.b == null) {
                throw new java.lang.IllegalArgumentException("Route may not be null.");
            }
            if (p40.h.this.a.f()) {
                p40.h.this.a.o("Get connection: " + this.b + ", timeout = " + j);
            }
            return new p40.C1427d(p40.h.this, this.a.b(j, timeUnit));
        }
    }

    public h(d40.j jVar) {
        this(jVar, -1L, java.util.concurrent.TimeUnit.MILLISECONDS);
    }

    @Override // a40.InterfaceC0495c
    public void a() {
        this.a.o("Closing expired connections");
        this.d.b();
    }

    @Override // a40.InterfaceC0495c
    public a40.InterfaceC0498f c(c40.C0547b c0547b, java.lang.Object obj) {
        return new p40.h.a(this.d.j(c0547b, obj), c0547b);
    }

    public a40.InterfaceC0497e d(d40.j jVar) {
        return new o40.C1237g(jVar);
    }

    public p40.AbstractC1424a e(w40.i iVar) {
        return new p40.C1428e(this.e, iVar);
    }

    public p40.C1428e f(long j, java.util.concurrent.TimeUnit timeUnit) {
        return new p40.C1428e(this.e, this.f, 20, j, timeUnit);
    }

    public void finalize() throws java.lang.Throwable {
        try {
            shutdown();
        } finally {
            super.finalize();
        }
    }

    public int g() {
        return this.d.t();
    }

    @Override // a40.InterfaceC0495c
    public void h(long j, java.util.concurrent.TimeUnit timeUnit) {
        if (this.a.f()) {
            this.a.o("Closing connections idle longer than " + j + org.eclipse.jgit.transport.M.c + timeUnit);
        }
        this.d.c(j, timeUnit);
    }

    public int i(c40.C0547b c0547b) {
        return this.d.u(c0547b);
    }

    @Override // a40.InterfaceC0495c
    public void j(a40.q qVar, long j, java.util.concurrent.TimeUnit timeUnit) {
        boolean zL1;
        p40.C1428e c1428e;
        if (!(qVar instanceof p40.C1427d)) {
            throw new java.lang.IllegalArgumentException("Connection class mismatch, connection not obtained from this manager.");
        }
        p40.C1427d c1427d = (p40.C1427d) qVar;
        if (c1427d.z() != null && c1427d.j() != this) {
            throw new java.lang.IllegalArgumentException("Connection not obtained from this manager.");
        }
        synchronized (c1427d) {
            p40.C1425b c1425b = (p40.C1425b) c1427d.z();
            try {
                if (c1425b == null) {
                    return;
                }
                try {
                    if (c1427d.isOpen() && !c1427d.L1()) {
                        c1427d.shutdown();
                    }
                    zL1 = c1427d.L1();
                    if (this.a.f()) {
                        if (zL1) {
                            this.a.o("Released connection is reusable.");
                        } else {
                            this.a.o("Released connection is not reusable.");
                        }
                    }
                    c1427d.g();
                    c1428e = this.d;
                } catch (java.io.IOException e) {
                    if (this.a.f()) {
                        this.a.k("Exception shutting down released connection.", e);
                    }
                    zL1 = c1427d.L1();
                    if (this.a.f()) {
                        if (zL1) {
                            this.a.o("Released connection is reusable.");
                        } else {
                            this.a.o("Released connection is not reusable.");
                        }
                    }
                    c1427d.g();
                    c1428e = this.d;
                }
                c1428e.f(c1425b, zL1, j, timeUnit);
            } catch (java.lang.Throwable th) {
                boolean zL12 = c1427d.L1();
                if (this.a.f()) {
                    if (zL12) {
                        this.a.o("Released connection is reusable.");
                    } else {
                        this.a.o("Released connection is not reusable.");
                    }
                }
                c1427d.g();
                this.d.f(c1425b, zL12, j, timeUnit);
                throw th;
            }
        }
    }

    public int k() {
        return this.f.c();
    }

    public int l(c40.C0547b c0547b) {
        return this.f.a(c0547b);
    }

    @Override // a40.InterfaceC0495c
    public d40.j m() {
        return this.b;
    }

    public int n() {
        return this.d.y();
    }

    public void o(int i) {
        this.f.d(i);
    }

    public void p(c40.C0547b c0547b, int i) {
        this.f.e(c0547b, i);
    }

    public void q(int i) {
        this.d.D(i);
    }

    @Override // a40.InterfaceC0495c
    public void shutdown() {
        this.a.o("Shutting down");
        this.d.k();
    }

    public h() {
        this(o40.t.a());
    }

    public h(d40.j jVar, long j, java.util.concurrent.TimeUnit timeUnit) {
        this(jVar, j, timeUnit, new b40.g());
    }

    public h(d40.j jVar, long j, java.util.concurrent.TimeUnit timeUnit, b40.g gVar) {
        if (jVar != null) {
            this.a = N30.i.q(getClass());
            this.b = jVar;
            this.f = gVar;
            this.e = d(jVar);
            p40.C1428e c1428eF = f(j, timeUnit);
            this.d = c1428eF;
            this.c = c1428eF;
            return;
        }
        throw new java.lang.IllegalArgumentException("Scheme registry may not be null");
    }

    public h(w40.i iVar, d40.j jVar) {
        if (jVar != null) {
            this.a = N30.i.q(getClass());
            this.b = jVar;
            this.f = new b40.g();
            this.e = d(jVar);
            p40.C1428e c1428e = (p40.C1428e) e(iVar);
            this.d = c1428e;
            this.c = c1428e;
            return;
        }
        throw new java.lang.IllegalArgumentException("Scheme registry may not be null");
    }
}
