package y60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b implements y60.a {
    public static final java.util.concurrent.atomic.AtomicLong a = new java.util.concurrent.atomic.AtomicLong();

    public class a extends y60.c {
        public final /* synthetic */ long b;

        public a(long j) {
            this.b = j;
        }

        @Override // y60.c
        public void b(java.time.Duration duration) {
        }

        @Override // y60.c
        public long g(java.util.concurrent.TimeUnit timeUnit) {
            return timeUnit.convert(this.b, java.util.concurrent.TimeUnit.MICROSECONDS);
        }
    }

    public static long b() {
        java.util.concurrent.atomic.AtomicLong atomicLong;
        long j;
        long jMax;
        long micros = java.util.concurrent.TimeUnit.MILLISECONDS.toMicros(java.lang.System.currentTimeMillis());
        do {
            atomicLong = a;
            j = atomicLong.get();
            jMax = java.lang.Math.max(1 + j, micros);
        } while (!atomicLong.compareAndSet(j, jMax));
        return jMax;
    }

    @Override // y60.a
    public y60.c a() {
        return new y60.b.a(b());
    }
}
