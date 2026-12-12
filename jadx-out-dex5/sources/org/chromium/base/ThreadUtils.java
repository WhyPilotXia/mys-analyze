package org.chromium.base;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class ThreadUtils {
    public static final java.lang.Object a = new java.lang.Object();
    public static volatile boolean b;
    public static volatile android.os.Handler c;
    public static java.lang.Throwable d;
    public static boolean e;
    public static java.lang.Thread f;
    public static final /* synthetic */ boolean g = false;

    public static class a {
        public static final /* synthetic */ boolean b = false;
        public java.lang.Thread a;

        public a() {
            d();
        }

        public void a() {
            c(true);
        }

        public void b() {
            c(false);
        }

        public final void c(boolean allowInstrThread) {
            java.lang.Thread threadCurrentThread;
            if (!Kw.a.a || org.chromium.base.ThreadUtils.e || (threadCurrentThread = java.lang.Thread.currentThread()) == this.a) {
                return;
            }
            if (allowInstrThread && threadCurrentThread == org.chromium.base.ThreadUtils.f) {
                return;
            }
            org.chromium.base.ThreadUtils.j().getThread();
        }

        public void d() {
            if (Kw.a.a) {
                this.a = java.lang.Thread.currentThread();
            }
        }
    }

    public static void e() {
    }

    public static void f() {
    }

    public static void g() {
        if (!e && !u()) {
            throw new java.lang.IllegalStateException("Must be called on the UI thread.");
        }
    }

    public static void h() {
        b = false;
        org.chromium.base.task.PostTask.C();
        c = null;
        d = null;
    }

    public static android.os.Handler i() {
        if (c != null) {
            return c;
        }
        if (b) {
            throw new java.lang.RuntimeException("Did not yet override the UI thread");
        }
        w(android.os.Looper.getMainLooper());
        return c;
    }

    @internal.org.jni_zero.CalledByNative
    public static boolean isThreadPriorityAudio(int tid) {
        return android.os.Process.getThreadPriority(tid) == -16;
    }

    public static android.os.Looper j() {
        return i().getLooper();
    }

    public static void k(boolean disabled) {
        e = disabled;
        f50.N0.h(new java.lang.Runnable() { // from class: f50.T0
            @Override // java.lang.Runnable
            public final void run() {
                org.chromium.base.ThreadUtils.e = false;
            }
        });
    }

    public static void n(java.lang.Runnable r) {
        org.chromium.base.task.PostTask.A(7, r);
    }

    public static void o(java.lang.Runnable r, long delayMillis) {
        org.chromium.base.task.PostTask.z(7, r, delayMillis);
    }

    public static void p() {
        f = java.lang.Thread.currentThread();
    }

    public static void q(java.lang.Runnable r) {
        org.chromium.base.task.PostTask.D(7, r);
    }

    @Lw.n
    public static <T> T r(java.util.concurrent.Callable<T> callable) {
        return (T) org.chromium.base.task.PostTask.E(7, callable);
    }

    public static void s(java.lang.Runnable r) {
        org.chromium.base.task.PostTask.F(7, r);
    }

    @internal.org.jni_zero.CalledByNative
    public static void setThreadPriorityAudio(int tid) throws java.lang.SecurityException, java.lang.IllegalArgumentException {
        android.os.Process.setThreadPriority(tid, -16);
    }

    public static boolean t() {
        java.lang.Thread thread = f;
        return thread != null && thread == java.lang.Thread.currentThread();
    }

    public static boolean u() {
        return i().getLooper() == android.os.Looper.myLooper();
    }

    @java.lang.Deprecated
    public static void v(boolean disabled) {
        e = disabled;
        f50.N0.h(new java.lang.Runnable() { // from class: f50.S0
            @Override // java.lang.Runnable
            public final void run() {
                org.chromium.base.ThreadUtils.e = false;
            }
        });
    }

    public static void w(android.os.Looper looper) {
        synchronized (a) {
            try {
                if (c == null) {
                    if (Kw.a.a) {
                        d = new java.lang.Throwable("This is who set sUiThreadHandler.");
                    }
                    c = new android.os.Handler(looper);
                    org.chromium.base.TraceEvent.X();
                } else if (c.getLooper() != looper) {
                    java.lang.RuntimeException runtimeException = new java.lang.RuntimeException("UI thread looper is already set to " + java.lang.String.valueOf(c.getLooper()) + " (Main thread looper is " + java.lang.String.valueOf(android.os.Looper.getMainLooper()) + "), cannot set to new looper " + java.lang.String.valueOf(looper));
                    if (!Kw.a.a) {
                        throw runtimeException;
                    }
                    runtimeException.initCause(d);
                    throw runtimeException;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public static void x() {
        b = true;
        if (Kw.a.a && c != null) {
            throw new java.lang.AssertionError("UI Thread already set", d);
        }
    }
}
