package x40;

@Q30.d
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class f<T> implements java.util.concurrent.Future<T> {
    public final java.util.concurrent.locks.Lock a;
    public final Z30.c<T> b;
    public final java.util.concurrent.locks.Condition c;
    public volatile boolean d;
    public volatile boolean e;
    public T f;

    public f(java.util.concurrent.locks.Lock lock, Z30.c<T> cVar) {
        this.a = lock;
        this.c = lock.newCondition();
        this.b = cVar;
    }

    public boolean a(java.util.Date date) throws java.lang.InterruptedException {
        boolean zAwaitUntil;
        this.a.lock();
        try {
            if (this.d) {
                throw new java.lang.InterruptedException("Operation interrupted");
            }
            if (date != null) {
                zAwaitUntil = this.c.awaitUntil(date);
            } else {
                this.c.await();
                zAwaitUntil = true;
            }
            if (this.d) {
                throw new java.lang.InterruptedException("Operation interrupted");
            }
            this.a.unlock();
            return zAwaitUntil;
        } catch (java.lang.Throwable th) {
            this.a.unlock();
            throw th;
        }
    }

    public abstract T b(long j, java.util.concurrent.TimeUnit timeUnit) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException, java.io.IOException;

    public void c() {
        this.a.lock();
        try {
            this.c.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        this.a.lock();
        try {
            if (this.e) {
                this.a.unlock();
                return false;
            }
            this.e = true;
            this.d = true;
            Z30.c<T> cVar = this.b;
            if (cVar != null) {
                cVar.c();
            }
            this.c.signalAll();
            this.a.unlock();
            return true;
        } catch (java.lang.Throwable th) {
            this.a.unlock();
            throw th;
        }
    }

    @Override // java.util.concurrent.Future
    public T get() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        try {
            return get(0L, java.util.concurrent.TimeUnit.MILLISECONDS);
        } catch (java.util.concurrent.TimeoutException e) {
            throw new java.util.concurrent.ExecutionException(e);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.d;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.e;
    }

    @Override // java.util.concurrent.Future
    public T get(long j, java.util.concurrent.TimeUnit timeUnit) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        T t;
        this.a.lock();
        try {
            try {
                if (this.e) {
                    t = this.f;
                } else {
                    this.f = b(j, timeUnit);
                    this.e = true;
                    Z30.c<T> cVar = this.b;
                    if (cVar != null) {
                        cVar.d(this.f);
                    }
                    t = this.f;
                }
                return t;
            } catch (java.io.IOException e) {
                this.e = true;
                this.f = null;
                Z30.c<T> cVar2 = this.b;
                if (cVar2 != null) {
                    cVar2.e(e);
                }
                throw new java.util.concurrent.ExecutionException(e);
            }
        } finally {
            this.a.unlock();
        }
    }
}
