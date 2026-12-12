package y60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class c implements java.lang.AutoCloseable {
    public static void a(java.lang.Iterable<y60.c> iterable, java.time.Duration duration) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        java.util.Iterator<y60.c> it = iterable.iterator();
        if (!it.hasNext()) {
            return;
        }
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        long millis = duration.toMillis() + jCurrentTimeMillis;
        while (true) {
            long j = millis - jCurrentTimeMillis;
            if (j < 0) {
                throw new java.util.concurrent.TimeoutException();
            }
            it.next().b(java.time.Duration.ofMillis(j));
            if (!it.hasNext()) {
                return;
            } else {
                jCurrentTimeMillis = java.lang.System.currentTimeMillis();
            }
        }
    }

    public abstract void b(java.time.Duration duration) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException;

    public java.util.Date c() {
        return new java.util.Date(f());
    }

    @Override // java.lang.AutoCloseable
    public void close() {
    }

    public java.time.Instant d() {
        long jE = e();
        return java.time.Instant.ofEpochSecond(jE / f50.U0.h, (jE % f50.U0.h) * 1000);
    }

    public long e() {
        return g(java.util.concurrent.TimeUnit.MICROSECONDS);
    }

    public long f() {
        return g(java.util.concurrent.TimeUnit.MILLISECONDS);
    }

    public abstract long g(java.util.concurrent.TimeUnit timeUnit);

    public java.sql.Timestamp j() {
        return java.sql.Timestamp.from(d());
    }

    public java.lang.String toString() {
        return d().toString();
    }
}
