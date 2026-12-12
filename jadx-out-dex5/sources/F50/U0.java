package f50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class U0 {
    public static final long a = 60;
    public static final long b = 3600;
    public static final long c = 86400;
    public static final long d = 60000;
    public static final long e = 86400000;
    public static final long f = 31536000000L;
    public static final long g = 1000;
    public static final long h = 1000000;
    public static f50.U0.d i;

    @Lw.b("Class should get inlined by R8.")
    public static class a {
        public final long a = f50.U0.a();

        public long a() {
            return f50.U0.a() - this.a;
        }
    }

    @Lw.b("Class should get inlined by R8.")
    public static class b {
        public final long a = f50.U0.c();

        public long a() {
            return f50.U0.c() - this.a;
        }
    }

    @Lw.b("Class should get inlined by R8.")
    public static class c {
        public final long a = f50.U0.d();

        public long a() {
            return (f50.U0.d() - this.a) / 1000;
        }

        public long b() {
            return f50.U0.d() - this.a;
        }
    }

    public interface d {
        long a();

        long currentThreadTimeMillis();

        long currentTimeMillis();

        long uptimeMillis();
    }

    @Lw.b("Class should get inlined by R8.")
    public static class e {
        public final long a = f50.U0.e();

        public long a() {
            return f50.U0.e() - this.a;
        }
    }

    @Lw.b("Should get inlined by R8.")
    public static long a() {
        f50.U0.d dVar = i;
        return dVar != null ? dVar.currentThreadTimeMillis() : android.os.SystemClock.currentThreadTimeMillis();
    }

    @Lw.b("Should get inlined by R8.")
    public static long b() {
        f50.U0.d dVar = i;
        return dVar != null ? dVar.currentTimeMillis() : java.lang.System.currentTimeMillis();
    }

    @Lw.b("Should get inlined by R8.")
    public static long c() {
        f50.U0.d dVar = i;
        return dVar != null ? dVar.a() / h : android.os.SystemClock.elapsedRealtime();
    }

    @Lw.b("Should get inlined by R8.")
    public static long d() {
        f50.U0.d dVar = i;
        return dVar != null ? dVar.a() : android.os.SystemClock.elapsedRealtimeNanos();
    }

    @Lw.b("Should get inlined by R8.")
    public static long e() {
        f50.U0.d dVar = i;
        return dVar != null ? dVar.uptimeMillis() : android.os.SystemClock.uptimeMillis();
    }
}
