package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class z0 implements e60.Y {
    public static final /* synthetic */ boolean h = false;
    public final e60.Y b;
    public final java.util.concurrent.locks.ReentrantLock c = new java.util.concurrent.locks.ReentrantLock();
    public final java.lang.Thread d = java.lang.Thread.currentThread();
    public final java.util.concurrent.atomic.AtomicInteger e = new java.util.concurrent.atomic.AtomicInteger(0);
    public final java.util.concurrent.atomic.AtomicInteger f = new java.util.concurrent.atomic.AtomicInteger(0);
    public final java.util.concurrent.Semaphore g = new java.util.concurrent.Semaphore(0);

    public z0(e60.Y y) {
        this.b = y;
    }

    @Override // e60.Y
    public void a(int i) {
        if (!f()) {
            throw new java.lang.IllegalStateException();
        }
        this.b.a(i);
    }

    @Override // e60.Y
    public void b(java.lang.String str, int i) {
        if (!f()) {
            throw new java.lang.IllegalStateException();
        }
        this.b.b(str, i);
    }

    @Override // e60.Y
    public void c() {
        if (!f()) {
            throw new java.lang.IllegalStateException();
        }
        this.b.c();
    }

    public final void d() {
        int andSet = this.f.getAndSet(0);
        if (andSet > 0) {
            this.b.update(andSet);
        }
    }

    public void e() {
        if (this.e.decrementAndGet() == 0) {
            this.g.release();
        }
    }

    public final boolean f() {
        return java.lang.Thread.currentThread() == this.d;
    }

    public void g() {
        d();
    }

    public void h() {
        i(1);
    }

    public void i(int i) {
        this.e.addAndGet(i);
    }

    @Override // e60.Y
    public boolean isCancelled() {
        this.c.lock();
        try {
            return this.b.isCancelled();
        } finally {
            this.c.unlock();
        }
    }

    public void j() throws java.lang.InterruptedException {
        while (this.e.get() > 0) {
            d();
            this.g.acquire();
        }
        d();
    }

    @Override // e60.Y
    public void update(int i) {
        if (this.f.getAndAdd(i) == 0) {
            this.g.release();
        }
    }
}
