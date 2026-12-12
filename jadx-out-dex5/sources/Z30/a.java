package Z30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a<T> implements java.util.concurrent.Future<T>, Z30.b {
    public final Z30.c<T> a;
    public volatile boolean b;
    public volatile boolean c;
    public volatile T d;
    public volatile java.lang.Exception e;

    public a(Z30.c<T> cVar) {
        this.a = cVar;
    }

    public boolean a(T t) {
        synchronized (this) {
            try {
                if (this.b) {
                    return false;
                }
                this.b = true;
                this.d = t;
                notifyAll();
                Z30.c<T> cVar = this.a;
                if (cVar != null) {
                    cVar.d(t);
                }
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public boolean b(java.lang.Exception exc) {
        synchronized (this) {
            try {
                if (this.b) {
                    return false;
                }
                this.b = true;
                this.e = exc;
                notifyAll();
                Z30.c<T> cVar = this.a;
                if (cVar != null) {
                    cVar.e(exc);
                }
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final T c() throws java.util.concurrent.ExecutionException {
        if (this.e == null) {
            return this.d;
        }
        throw new java.util.concurrent.ExecutionException(this.e);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        synchronized (this) {
            try {
                if (this.b) {
                    return false;
                }
                this.b = true;
                this.c = true;
                notifyAll();
                Z30.c<T> cVar = this.a;
                if (cVar != null) {
                    cVar.c();
                }
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public synchronized T get() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        while (!this.b) {
            try {
                wait();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return c();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.b;
    }

    @Override // java.util.concurrent.Future
    public synchronized T get(long j, java.util.concurrent.TimeUnit timeUnit) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        long millis = timeUnit.toMillis(j);
        long jCurrentTimeMillis = millis <= 0 ? 0L : java.lang.System.currentTimeMillis();
        if (this.b) {
            return c();
        }
        if (millis > 0) {
            long jCurrentTimeMillis2 = millis;
            do {
                wait(jCurrentTimeMillis2);
                if (this.b) {
                    return c();
                }
                jCurrentTimeMillis2 = millis - (java.lang.System.currentTimeMillis() - jCurrentTimeMillis);
            } while (jCurrentTimeMillis2 > 0);
            throw new java.util.concurrent.TimeoutException();
        }
        throw new java.util.concurrent.TimeoutException();
    }

    @Override // Z30.b
    public boolean cancel() {
        return cancel(true);
    }
}
