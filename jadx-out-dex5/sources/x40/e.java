package x40;

@Q30.d
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class e<T, C> {
    public final java.lang.String a;
    public final T b;
    public final C c;
    public final long d;
    public final long e;

    @Q30.a("this")
    public long f;

    @Q30.a("this")
    public long g;
    public volatile java.lang.Object h;

    public e(java.lang.String str, T t, C c, long j, java.util.concurrent.TimeUnit timeUnit) {
        if (t == null) {
            throw new java.lang.IllegalArgumentException("Route may not be null");
        }
        if (c == null) {
            throw new java.lang.IllegalArgumentException("Connection may not be null");
        }
        if (timeUnit == null) {
            throw new java.lang.IllegalArgumentException("Time unit may not be null");
        }
        this.a = str;
        this.b = t;
        this.c = c;
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        this.d = jCurrentTimeMillis;
        if (j > 0) {
            this.e = jCurrentTimeMillis + timeUnit.toMillis(j);
        } else {
            this.e = Long.MAX_VALUE;
        }
        this.g = this.e;
    }

    public abstract void a();

    public C b() {
        return this.c;
    }

    public long c() {
        return this.d;
    }

    public synchronized long d() {
        return this.g;
    }

    public java.lang.String e() {
        return this.a;
    }

    public T f() {
        return this.b;
    }

    public java.lang.Object g() {
        return this.h;
    }

    public synchronized long h() {
        return this.f;
    }

    public long i() {
        return this.e;
    }

    public abstract boolean j();

    public synchronized boolean k(long j) {
        return j >= this.g;
    }

    public void l(java.lang.Object obj) {
        this.h = obj;
    }

    public synchronized void m(long j, java.util.concurrent.TimeUnit timeUnit) {
        try {
            if (timeUnit == null) {
                throw new java.lang.IllegalArgumentException("Time unit may not be null");
            }
            long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
            this.f = jCurrentTimeMillis;
            this.g = java.lang.Math.min(j > 0 ? jCurrentTimeMillis + timeUnit.toMillis(j) : Long.MAX_VALUE, this.e);
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    public java.lang.String toString() {
        return "[id:" + this.a + "][route:" + this.b + "][state:" + this.h + "]";
    }

    public e(java.lang.String str, T t, C c) {
        this(str, t, c, 0L, java.util.concurrent.TimeUnit.MILLISECONDS);
    }
}
