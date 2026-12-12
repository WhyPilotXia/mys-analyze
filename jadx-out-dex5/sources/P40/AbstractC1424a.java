package p40;

@java.lang.Deprecated
/* renamed from: p40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1424a {

    @Q30.a("poolLock")
    public int d;
    public volatile boolean e;
    public java.util.Set<p40.C1426c> f;
    public java.lang.ref.ReferenceQueue<java.lang.Object> g;
    public final N30.a a = N30.i.q(getClass());

    @Q30.a("poolLock")
    public java.util.Set<p40.C1425b> c = new java.util.HashSet();
    public o40.C1243m h = new o40.C1243m();
    public final java.util.concurrent.locks.Lock b = new java.util.concurrent.locks.ReentrantLock();

    public void a(a40.s sVar) {
        if (sVar != null) {
            try {
                sVar.close();
            } catch (java.io.IOException e) {
                this.a.k("I/O error closing connection", e);
            }
        }
    }

    public void b() {
        this.b.lock();
        try {
            this.h.b();
        } finally {
            this.b.unlock();
        }
    }

    public void c(long j, java.util.concurrent.TimeUnit timeUnit) {
        if (timeUnit == null) {
            throw new java.lang.IllegalArgumentException("Time unit must not be null.");
        }
        this.b.lock();
        try {
            this.h.c(timeUnit.toMillis(j));
        } finally {
            this.b.unlock();
        }
    }

    public abstract void d();

    public void e() throws java.lang.IllegalStateException {
    }

    public abstract void f(p40.C1425b c1425b, boolean z, long j, java.util.concurrent.TimeUnit timeUnit);

    public final p40.C1425b g(c40.C0547b c0547b, java.lang.Object obj, long j, java.util.concurrent.TimeUnit timeUnit) throws java.lang.InterruptedException, a40.C0501i {
        return j(c0547b, obj).b(j, timeUnit);
    }

    public abstract void h(c40.C0547b c0547b);

    public void i(java.lang.ref.Reference<?> reference) {
    }

    public abstract p40.InterfaceC1429f j(c40.C0547b c0547b, java.lang.Object obj);

    public void k() {
        this.b.lock();
        try {
            if (this.e) {
                this.b.unlock();
                return;
            }
            java.util.Iterator<p40.C1425b> it = this.c.iterator();
            while (it.hasNext()) {
                p40.C1425b next = it.next();
                it.remove();
                a(next.h());
            }
            this.h.e();
            this.e = true;
            this.b.unlock();
        } catch (java.lang.Throwable th) {
            this.b.unlock();
            throw th;
        }
    }
}
