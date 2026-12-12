package f50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class N0 {
    public static final java.lang.Object a = new java.lang.Object();

    @i.B("sLock")
    public static java.util.LinkedHashSet<java.lang.Runnable> b;

    @i.B("sLock")
    public static java.util.LinkedHashSet<java.lang.Runnable> c;

    @i.B("sLock")
    public static int d;

    @i.B("sLock")
    public static boolean e;
    public static final /* synthetic */ boolean f = false;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface a {
        public static final int q0 = 0;
        public static final int r0 = 1;
        public static final int s0 = 2;
        public static final int t0 = 3;
        public static final int u0 = 4;
    }

    public static void a() {
        synchronized (a) {
            d = 1;
            f(c);
            f(b);
        }
    }

    public static void b() {
        synchronized (a) {
            d = 3;
            f(c);
        }
    }

    public static void c() {
        synchronized (a) {
            d = 2;
            f(b);
        }
    }

    public static void d() {
        synchronized (a) {
            d = 4;
            f(c);
        }
    }

    @Lw.j
    public static void e() {
        synchronized (a) {
            d = 1;
            c = new java.util.LinkedHashSet<>();
            b = new java.util.LinkedHashSet<>();
        }
    }

    @i.B("sLock")
    public static void f(java.util.LinkedHashSet<java.lang.Runnable> activeSet) {
        java.util.ArrayList arrayList = new java.util.ArrayList(activeSet);
        activeSet.clear();
        java.util.Collections.reverse(arrayList);
        e = true;
        java.util.Iterator it = arrayList.iterator();
        java.lang.Throwable th = null;
        while (it.hasNext()) {
            try {
                ((java.lang.Runnable) it.next()).run();
            } catch (java.lang.Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
        }
        e = false;
        if (th != null) {
            throw new java.lang.RuntimeException(th);
        }
    }

    public static int g() {
        int i;
        synchronized (a) {
            i = d;
        }
        return i;
    }

    public static void h(java.lang.Runnable runnable) {
        if (Kw.a.h) {
            synchronized (a) {
                try {
                    if (e) {
                        throw new java.lang.IllegalStateException("ResettersForTesting.register() called from within a resetting callback.");
                    }
                    int i = d;
                    if (i == 1 || i == 2) {
                        b.add(runnable);
                    } else if (i == 3 || i == 4) {
                        c.add(runnable);
                    }
                } finally {
                }
            }
        }
    }
}
