package org.chromium.base;

@Lw.m
@Mw.d("base::android")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class EarlyTraceEvent {

    @i.n0
    public static final int a = 0;

    @i.n0
    public static final int b = 1;

    @i.n0
    public static final int c = 2;

    @i.n0
    public static volatile int d = 0;
    public static volatile boolean e = false;
    public static final java.lang.String f = "bg_startup_tracing";
    public static boolean g = false;
    public static final java.lang.String h = "/data/local/chrome-trace-config.json";
    public static final java.lang.String i = "trace-startup";
    public static final java.lang.String j = "trace-early-java-in-child";

    @i.n0
    @javax.annotation.concurrent.GuardedBy("sLock")
    public static java.util.List<org.chromium.base.EarlyTraceEvent.d> l;

    @i.n0
    @javax.annotation.concurrent.GuardedBy("sLock")
    public static java.util.List<org.chromium.base.EarlyTraceEvent.c> m;
    public static final /* synthetic */ boolean p = false;

    @i.n0
    public static final java.lang.Object k = new java.lang.Object();

    @i.n0
    @javax.annotation.concurrent.GuardedBy("sLock")
    public static final java.util.List<org.chromium.base.EarlyTraceEvent.b> n = new java.util.ArrayList();

    @i.n0
    @javax.annotation.concurrent.GuardedBy("sLock")
    public static final java.util.List<org.chromium.base.EarlyTraceEvent.a> o = new java.util.ArrayList();

    @i.n0
    public static final class a {
        public final long a;
        public final long b = android.os.SystemClock.uptimeMillis();
        public final int c;

        public a(long id, int launchCause) {
            this.a = id;
            this.c = launchCause;
        }
    }

    @i.n0
    public static final class b {
        public final long a;
        public final long b;

        public b(long id, long timeMs) {
            this.a = id;
            this.b = timeMs;
        }
    }

    @i.n0
    public static final class c {
        public final boolean a;
        public final java.lang.String b;
        public final long c;
        public final long d = java.lang.System.nanoTime();

        public c(java.lang.String name, long id, boolean isStart) {
            this.b = name;
            this.c = id;
            this.a = isStart;
        }
    }

    @i.n0
    public static final class d {
        public final boolean a;
        public final boolean b;
        public final java.lang.String c;
        public final int d = android.os.Process.myTid();
        public final long e = java.lang.System.nanoTime();
        public final long f = android.os.SystemClock.currentThreadTimeMillis();

        public d(java.lang.String name, boolean isStart, boolean isToplevel) {
            this.a = isStart;
            this.b = isToplevel;
            this.c = name;
        }
    }

    public interface e {
        void a(java.lang.String name, long timeNanos, int threadId, long threadMillis);

        void b(java.lang.String name, long timeNanos, int threadId, long threadMillis);

        void c(java.lang.String name, long id, long timeNanos);

        void d(java.lang.String name, long timeNanos, int threadId, long threadMillis);

        void e(java.lang.String name, long timeNanos, int threadId, long threadMillis);

        void f(long id, long timeNanos);
    }

    public static void a(java.lang.String name, boolean isToplevel) {
        if (h()) {
            org.chromium.base.EarlyTraceEvent.d dVar = new org.chromium.base.EarlyTraceEvent.d(name, true, isToplevel);
            synchronized (k) {
                try {
                    if (h()) {
                        l.add(dVar);
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void b() {
        synchronized (k) {
            try {
                if (h()) {
                    if (!l.isEmpty()) {
                        e(l);
                        l.clear();
                    }
                    if (!m.isEmpty()) {
                        d(m);
                        m.clear();
                    }
                    d = 2;
                    l = null;
                    m = null;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public static void c() {
        synchronized (k) {
            try {
                java.util.List<org.chromium.base.EarlyTraceEvent.b> list = n;
                if (!list.isEmpty()) {
                    for (org.chromium.base.EarlyTraceEvent.b bVar : list) {
                        org.chromium.base.l.x().h(bVar.a, bVar.b);
                    }
                    n.clear();
                }
                java.util.List<org.chromium.base.EarlyTraceEvent.a> list2 = o;
                if (!list2.isEmpty()) {
                    for (org.chromium.base.EarlyTraceEvent.a aVar : list2) {
                        org.chromium.base.l.x().v(aVar.a, aVar.b, aVar.c);
                    }
                    o.clear();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public static void d(java.util.List<org.chromium.base.EarlyTraceEvent.c> events) {
        for (org.chromium.base.EarlyTraceEvent.c cVar : events) {
            if (cVar.a) {
                org.chromium.base.e.g().c(cVar.b, cVar.c, cVar.d);
            } else {
                org.chromium.base.e.g().f(cVar.c, cVar.d);
            }
        }
    }

    public static void e(java.util.List<org.chromium.base.EarlyTraceEvent.d> events) {
        for (org.chromium.base.EarlyTraceEvent.d dVar : events) {
            if (dVar.a) {
                if (dVar.b) {
                    org.chromium.base.e.g().d(dVar.c, dVar.e, dVar.d, dVar.f);
                } else {
                    org.chromium.base.e.g().a(dVar.c, dVar.e, dVar.d, dVar.f);
                }
            } else if (dVar.b) {
                org.chromium.base.e.g().b(dVar.c, dVar.e, dVar.d, dVar.f);
            } else {
                org.chromium.base.e.g().e(dVar.c, dVar.e, dVar.d, dVar.f);
            }
        }
    }

    public static void f() {
        e = true;
        g();
    }

    public static void g() {
        synchronized (k) {
            try {
                if (d != 0) {
                    return;
                }
                l = new java.util.ArrayList();
                m = new java.util.ArrayList();
                d = 1;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @internal.org.jni_zero.CalledByNative
    public static boolean getBackgroundStartupTracingFlag() {
        return g;
    }

    @Lw.h({"sEvents", "sAsyncEvents"})
    public static boolean h() {
        return d == 1;
    }

    public static void i(java.lang.String name, boolean isToplevel) {
        if (h()) {
            org.chromium.base.EarlyTraceEvent.d dVar = new org.chromium.base.EarlyTraceEvent.d(name, false, isToplevel);
            synchronized (k) {
                try {
                    if (h()) {
                        l.add(dVar);
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void j(java.lang.String name, long id) {
        if (h()) {
            org.chromium.base.EarlyTraceEvent.c cVar = new org.chromium.base.EarlyTraceEvent.c(name, id, false);
            synchronized (k) {
                try {
                    if (h()) {
                        m.add(cVar);
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static java.util.List<org.chromium.base.EarlyTraceEvent.d> k(java.lang.String eventName) {
        synchronized (k) {
            try {
                java.util.ArrayList arrayList = new java.util.ArrayList();
                if (!h()) {
                    return arrayList;
                }
                for (org.chromium.base.EarlyTraceEvent.d dVar : l) {
                    if (dVar.c.equals(eventName)) {
                        arrayList.add(dVar);
                    }
                }
                return arrayList;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public static void l() {
        boolean zExists;
        org.chromium.base.ThreadUtils.f();
        if (d != 0) {
            return;
        }
        android.os.StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = android.os.StrictMode.allowThreadDiskReads();
        try {
            boolean z = true;
            if (f50.C0864D.f().k(i)) {
                zExists = true;
            } else {
                try {
                    zExists = new java.io.File(h).exists();
                } catch (java.lang.SecurityException unused) {
                    zExists = false;
                }
            }
            if (!f50.C0869I.e().getBoolean(f, false)) {
                z = zExists;
            } else if (zExists) {
                setBackgroundStartupTracingFlag(false);
                g = false;
                z = zExists;
            } else {
                g = true;
            }
            if (z) {
                g();
            }
        } finally {
            android.os.StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    public static void m() {
        if (e) {
            synchronized (k) {
                try {
                    if (!f50.C0864D.f().k(j)) {
                        n();
                    } else {
                        if (d == 0) {
                            g();
                        }
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void n() {
        synchronized (k) {
            d = 0;
            l = null;
            m = null;
        }
    }

    public static void o(java.lang.String name, long id) {
        if (h()) {
            org.chromium.base.EarlyTraceEvent.c cVar = new org.chromium.base.EarlyTraceEvent.c(name, id, true);
            synchronized (k) {
                try {
                    if (h()) {
                        m.add(cVar);
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void p(long activityId, long startTimeMs) {
        org.chromium.base.EarlyTraceEvent.b bVar = new org.chromium.base.EarlyTraceEvent.b(activityId, startTimeMs);
        synchronized (k) {
            n.add(bVar);
        }
    }

    public static void q(long activityId, int launchCause) {
        org.chromium.base.EarlyTraceEvent.a aVar = new org.chromium.base.EarlyTraceEvent.a(activityId, launchCause);
        synchronized (k) {
            o.add(aVar);
        }
    }

    @internal.org.jni_zero.CalledByNative
    public static void setBackgroundStartupTracingFlag(boolean enabled) {
        f50.Q0 q0D = f50.Q0.d();
        try {
            f50.C0869I.e().edit().putBoolean(f, enabled).apply();
            if (q0D != null) {
                q0D.close();
            }
        } catch (java.lang.Throwable th) {
            if (q0D != null) {
                try {
                    q0D.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
