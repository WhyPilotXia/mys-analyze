package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class s0 {
    public static final long c = 0;
    public static final long d = -1;
    public long a = java.util.concurrent.TimeUnit.HOURS.toMillis(1);
    public long b = -1;

    public e60.s0 a(e60.r rVar) {
        long jC = c();
        java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.MILLISECONDS;
        f(rVar.J(e60.C0802s.a, null, "repositoryCacheExpireAfter", jC, timeUnit));
        e(rVar.J(e60.C0802s.a, null, "repositoryCacheCleanupDelay", -1L, timeUnit));
        return this;
    }

    public long b() {
        long j = this.b;
        return j < 0 ? java.lang.Math.min(this.a / 10, java.util.concurrent.TimeUnit.MINUTES.toMillis(10L)) : j;
    }

    public long c() {
        return this.a;
    }

    public void d() {
        e60.r0.q(this);
    }

    public void e(long j) {
        this.b = j;
    }

    public void f(long j) {
        this.a = j;
    }
}
