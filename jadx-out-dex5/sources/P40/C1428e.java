package p40;

@java.lang.Deprecated
/* renamed from: p40.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1428e extends p40.AbstractC1424a {
    public final N30.a i;
    public final java.util.concurrent.locks.Lock j;
    public final a40.InterfaceC0497e k;
    public final b40.f l;
    public final java.util.Set<p40.C1425b> m;
    public final java.util.Queue<p40.C1425b> n;
    public final java.util.Queue<p40.i> o;
    public final java.util.Map<c40.C0547b, p40.C1430g> p;
    public final long q;
    public final java.util.concurrent.TimeUnit r;
    public volatile boolean s;
    public volatile int t;
    public volatile int u;

    /* renamed from: p40.e$a */
    public class a implements p40.InterfaceC1429f {
        public final /* synthetic */ p40.j a;
        public final /* synthetic */ c40.C0547b b;
        public final /* synthetic */ java.lang.Object c;

        public a(p40.j jVar, c40.C0547b c0547b, java.lang.Object obj) {
            this.a = jVar;
            this.b = c0547b;
            this.c = obj;
        }

        @Override // p40.InterfaceC1429f
        public void a() {
            p40.C1428e.this.j.lock();
            try {
                this.a.a();
            } finally {
                p40.C1428e.this.j.unlock();
            }
        }

        @Override // p40.InterfaceC1429f
        public p40.C1425b b(long j, java.util.concurrent.TimeUnit timeUnit) throws java.lang.InterruptedException, a40.C0501i {
            return p40.C1428e.this.v(this.b, this.c, j, timeUnit, this.a);
        }
    }

    public C1428e(a40.InterfaceC0497e interfaceC0497e, b40.f fVar, int i) {
        this(interfaceC0497e, fVar, i, -1L, java.util.concurrent.TimeUnit.MILLISECONDS);
    }

    public p40.C1430g A(c40.C0547b c0547b) {
        return new p40.C1430g(c0547b, this.l);
    }

    public p40.i B(java.util.concurrent.locks.Condition condition, p40.C1430g c1430g) {
        return new p40.i(condition, c1430g);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003c A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:4:0x0007, B:6:0x000d, B:8:0x0015, B:11:0x0037, B:23:0x006e, B:12:0x003c, B:14:0x0044, B:16:0x004c, B:17:0x0053, B:18:0x005c, B:20:0x0064), top: B:28:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C(p40.C1430g c1430g) {
        p40.i iVarL;
        this.j.lock();
        if (c1430g != null) {
            try {
                if (c1430g.j()) {
                    if (this.i.f()) {
                        this.i.o("Notifying thread waiting on pool [" + c1430g.i() + "]");
                    }
                    iVarL = c1430g.l();
                } else if (this.o.isEmpty()) {
                    if (this.i.f()) {
                        this.i.o("Notifying no-one, there are no waiting threads");
                    }
                    iVarL = null;
                } else {
                    if (this.i.f()) {
                        this.i.o("Notifying thread waiting on any pool");
                    }
                    iVarL = this.o.remove();
                }
            } catch (java.lang.Throwable th) {
                this.j.unlock();
                throw th;
            }
        }
        if (iVarL != null) {
            iVarL.f();
        }
        this.j.unlock();
    }

    public void D(int i) {
        this.j.lock();
        try {
            this.t = i;
        } finally {
            this.j.unlock();
        }
    }

    @Override // p40.AbstractC1424a
    public void b() {
        this.i.o("Closing expired connections");
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        this.j.lock();
        try {
            java.util.Iterator<p40.C1425b> it = this.n.iterator();
            while (it.hasNext()) {
                p40.C1425b next = it.next();
                if (next.o(jCurrentTimeMillis)) {
                    if (this.i.f()) {
                        this.i.o("Closing connection expired @ " + new java.util.Date(next.j()));
                    }
                    it.remove();
                    r(next);
                }
            }
            this.j.unlock();
        } catch (java.lang.Throwable th) {
            this.j.unlock();
            throw th;
        }
    }

    @Override // p40.AbstractC1424a
    public void c(long j, java.util.concurrent.TimeUnit timeUnit) {
        if (timeUnit == null) {
            throw new java.lang.IllegalArgumentException("Time unit must not be null.");
        }
        if (j < 0) {
            j = 0;
        }
        if (this.i.f()) {
            this.i.o("Closing connections idle longer than " + j + org.eclipse.jgit.transport.M.c + timeUnit);
        }
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis() - timeUnit.toMillis(j);
        this.j.lock();
        try {
            java.util.Iterator<p40.C1425b> it = this.n.iterator();
            while (it.hasNext()) {
                p40.C1425b next = it.next();
                if (next.l() <= jCurrentTimeMillis) {
                    if (this.i.f()) {
                        this.i.o("Closing connection last used @ " + new java.util.Date(next.l()));
                    }
                    it.remove();
                    r(next);
                }
            }
            this.j.unlock();
        } catch (java.lang.Throwable th) {
            this.j.unlock();
            throw th;
        }
    }

    @Override // p40.AbstractC1424a
    public void d() {
        this.j.lock();
        try {
            java.util.Iterator<p40.C1425b> it = this.n.iterator();
            while (it.hasNext()) {
                p40.C1425b next = it.next();
                if (!next.h().isOpen()) {
                    it.remove();
                    r(next);
                }
            }
        } finally {
            this.j.unlock();
        }
    }

    @Override // p40.AbstractC1424a
    public void f(p40.C1425b c1425b, boolean z, long j, java.util.concurrent.TimeUnit timeUnit) {
        java.lang.String str;
        c40.C0547b c0547bK = c1425b.k();
        if (this.i.f()) {
            this.i.o("Releasing connection [" + c0547bK + "][" + c1425b.a() + "]");
        }
        this.j.lock();
        try {
            if (this.s) {
                m(c1425b);
                return;
            }
            this.m.remove(c1425b);
            p40.C1430g c1430gZ = z(c0547bK, true);
            if (!z || c1430gZ.f() < 0) {
                m(c1425b);
                c1430gZ.d();
                this.u--;
            } else {
                if (this.i.f()) {
                    if (j > 0) {
                        str = "for " + j + org.eclipse.jgit.transport.M.c + timeUnit;
                    } else {
                        str = "indefinitely";
                    }
                    this.i.o("Pooling connection [" + c0547bK + "][" + c1425b.a() + "]; keep alive " + str);
                }
                c1430gZ.e(c1425b);
                c1425b.p(j, timeUnit);
                this.n.add(c1425b);
            }
            C(c1430gZ);
        } finally {
            this.j.unlock();
        }
    }

    @Override // p40.AbstractC1424a
    public void h(c40.C0547b c0547b) {
        this.j.lock();
        try {
            p40.C1430g c1430gZ = z(c0547b, true);
            c1430gZ.d();
            if (c1430gZ.k()) {
                this.p.remove(c0547b);
            }
            this.u--;
            C(c1430gZ);
            this.j.unlock();
        } catch (java.lang.Throwable th) {
            this.j.unlock();
            throw th;
        }
    }

    @Override // p40.AbstractC1424a
    public p40.InterfaceC1429f j(c40.C0547b c0547b, java.lang.Object obj) {
        return new p40.C1428e.a(new p40.j(), c0547b, obj);
    }

    @Override // p40.AbstractC1424a
    public void k() {
        this.j.lock();
        try {
            if (this.s) {
                this.j.unlock();
                return;
            }
            this.s = true;
            java.util.Iterator<p40.C1425b> it = this.m.iterator();
            while (it.hasNext()) {
                p40.C1425b next = it.next();
                it.remove();
                m(next);
            }
            java.util.Iterator<p40.C1425b> it2 = this.n.iterator();
            while (it2.hasNext()) {
                p40.C1425b next2 = it2.next();
                it2.remove();
                if (this.i.f()) {
                    this.i.o("Closing connection [" + next2.k() + "][" + next2.a() + "]");
                }
                m(next2);
            }
            java.util.Iterator<p40.i> it3 = this.o.iterator();
            while (it3.hasNext()) {
                p40.i next3 = it3.next();
                it3.remove();
                next3.f();
            }
            this.p.clear();
            this.j.unlock();
        } catch (java.lang.Throwable th) {
            this.j.unlock();
            throw th;
        }
    }

    public final void m(p40.C1425b c1425b) {
        a40.s sVarH = c1425b.h();
        if (sVarH != null) {
            try {
                sVarH.close();
            } catch (java.io.IOException e) {
                this.i.k("I/O error closing connection", e);
            }
        }
    }

    public p40.C1425b n(p40.C1430g c1430g, a40.InterfaceC0497e interfaceC0497e) {
        if (this.i.f()) {
            this.i.o("Creating new connection [" + c1430g.i() + "]");
        }
        p40.C1425b c1425b = new p40.C1425b(interfaceC0497e, c1430g.i(), this.q, this.r);
        this.j.lock();
        try {
            c1430g.b(c1425b);
            this.u++;
            this.m.add(c1425b);
            return c1425b;
        } finally {
            this.j.unlock();
        }
    }

    public java.util.Queue<p40.C1425b> o() {
        return new java.util.LinkedList();
    }

    public java.util.Map<c40.C0547b, p40.C1430g> p() {
        return new java.util.HashMap();
    }

    public java.util.Queue<p40.i> q() {
        return new java.util.LinkedList();
    }

    public void r(p40.C1425b c1425b) {
        c40.C0547b c0547bK = c1425b.k();
        if (this.i.f()) {
            this.i.o("Deleting connection [" + c0547bK + "][" + c1425b.a() + "]");
        }
        this.j.lock();
        try {
            m(c1425b);
            p40.C1430g c1430gZ = z(c0547bK, true);
            c1430gZ.c(c1425b);
            this.u--;
            if (c1430gZ.k()) {
                this.p.remove(c0547bK);
            }
        } finally {
            this.j.unlock();
        }
    }

    public void s() {
        this.j.lock();
        try {
            p40.C1425b c1425bRemove = this.n.remove();
            if (c1425bRemove != null) {
                r(c1425bRemove);
            } else if (this.i.f()) {
                this.i.o("No free connection to delete");
            }
            this.j.unlock();
        } catch (java.lang.Throwable th) {
            this.j.unlock();
            throw th;
        }
    }

    public int t() {
        this.j.lock();
        try {
            return this.u;
        } finally {
            this.j.unlock();
        }
    }

    public int u(c40.C0547b c0547b) {
        this.j.lock();
        try {
            p40.C1430g c1430gZ = z(c0547b, false);
            return c1430gZ != null ? c1430gZ.g() : 0;
        } finally {
            this.j.unlock();
        }
    }

    public p40.C1425b v(c40.C0547b c0547b, java.lang.Object obj, long j, java.util.concurrent.TimeUnit timeUnit, p40.j jVar) throws java.lang.InterruptedException, a40.C0501i {
        p40.C1425b c1425bW = null;
        java.util.Date date = j > 0 ? new java.util.Date(java.lang.System.currentTimeMillis() + timeUnit.toMillis(j)) : null;
        this.j.lock();
        try {
            p40.C1430g c1430gZ = z(c0547b, true);
            p40.i iVarB = null;
            while (c1425bW == null) {
                if (this.s) {
                    throw new java.lang.IllegalStateException("Connection pool shut down");
                }
                if (this.i.f()) {
                    this.i.o("[" + c0547b + "] total kept alive: " + this.n.size() + ", total issued: " + this.m.size() + ", total allocated: " + this.u + " out of " + this.t);
                }
                c1425bW = w(c1430gZ, obj);
                if (c1425bW == null) {
                    boolean z = c1430gZ.f() > 0;
                    if (this.i.f()) {
                        this.i.o("Available capacity: " + c1430gZ.f() + " out of " + c1430gZ.h() + " [" + c0547b + "][" + obj + "]");
                    }
                    if (z && this.u < this.t) {
                        c1425bW = n(c1430gZ, this.k);
                    } else if (!z || this.n.isEmpty()) {
                        if (this.i.f()) {
                            this.i.o("Need to wait for connection [" + c0547b + "][" + obj + "]");
                        }
                        if (iVarB == null) {
                            iVarB = B(this.j.newCondition(), c1430gZ);
                            jVar.b(iVarB);
                        }
                        try {
                            c1430gZ.m(iVarB);
                            this.o.add(iVarB);
                            if (!iVarB.a(date) && date != null && date.getTime() <= java.lang.System.currentTimeMillis()) {
                                throw new a40.C0501i("Timeout waiting for connection from pool");
                            }
                        } finally {
                            c1430gZ.n(iVarB);
                            this.o.remove(iVarB);
                        }
                    } else {
                        s();
                        c1430gZ = z(c0547b, true);
                        c1425bW = n(c1430gZ, this.k);
                    }
                }
            }
            return c1425bW;
        } finally {
            this.j.unlock();
        }
    }

    public p40.C1425b w(p40.C1430g c1430g, java.lang.Object obj) {
        this.j.lock();
        p40.C1425b c1425bA = null;
        boolean z = false;
        while (!z) {
            try {
                c1425bA = c1430g.a(obj);
                if (c1425bA != null) {
                    if (this.i.f()) {
                        this.i.o("Getting free connection [" + c1430g.i() + "][" + obj + "]");
                    }
                    this.n.remove(c1425bA);
                    if (c1425bA.o(java.lang.System.currentTimeMillis())) {
                        if (this.i.f()) {
                            this.i.o("Closing expired free connection [" + c1430g.i() + "][" + obj + "]");
                        }
                        m(c1425bA);
                        c1430g.d();
                        this.u--;
                    } else {
                        this.m.add(c1425bA);
                    }
                } else if (this.i.f()) {
                    this.i.o("No free connections [" + c1430g.i() + "][" + obj + "]");
                }
                z = true;
            } catch (java.lang.Throwable th) {
                this.j.unlock();
                throw th;
            }
        }
        this.j.unlock();
        return c1425bA;
    }

    public java.util.concurrent.locks.Lock x() {
        return this.j;
    }

    public int y() {
        return this.t;
    }

    public p40.C1430g z(c40.C0547b c0547b, boolean z) {
        this.j.lock();
        try {
            p40.C1430g c1430gA = this.p.get(c0547b);
            if (c1430gA == null && z) {
                c1430gA = A(c0547b);
                this.p.put(c0547b, c1430gA);
            }
            return c1430gA;
        } finally {
            this.j.unlock();
        }
    }

    public C1428e(a40.InterfaceC0497e interfaceC0497e, b40.f fVar, int i, long j, java.util.concurrent.TimeUnit timeUnit) {
        this.i = N30.i.q(getClass());
        if (interfaceC0497e == null) {
            throw new java.lang.IllegalArgumentException("Connection operator may not be null");
        }
        if (fVar == null) {
            throw new java.lang.IllegalArgumentException("Connections per route may not be null");
        }
        this.j = this.b;
        this.m = this.c;
        this.k = interfaceC0497e;
        this.l = fVar;
        this.t = i;
        this.n = o();
        this.o = q();
        this.p = p();
        this.q = j;
        this.r = timeUnit;
    }

    public C1428e(a40.InterfaceC0497e interfaceC0497e, w40.i iVar) {
        this(interfaceC0497e, b40.e.a(iVar), b40.e.b(iVar));
    }
}
