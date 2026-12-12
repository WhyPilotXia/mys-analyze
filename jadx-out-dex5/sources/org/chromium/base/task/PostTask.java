package org.chromium.base.task;

@Lw.m
@Mw.d("base")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class PostTask {
    public static final java.lang.String a = "PostTask";
    public static final boolean b;
    public static final java.lang.Object c;

    @javax.annotation.concurrent.GuardedBy("sPreNativeTaskRunnerLock")
    public static java.util.List<org.chromium.base.task.TaskRunnerImpl> d;
    public static volatile boolean e;
    public static volatile boolean f;
    public static l50.j g;
    public static volatile java.util.concurrent.Executor h;
    public static volatile org.chromium.base.task.PostTask.a i;
    public static final java.lang.ThreadLocal<l50.q> j;
    public static final l50.s[] k;
    public static int l;
    public static final /* synthetic */ boolean m = false;

    public interface a {
        void a(java.lang.Runnable task, long delay);
    }

    public static class b implements java.lang.Runnable {
        public final l50.q a;
        public final java.lang.Runnable b;

        public b(l50.q taskOrigin, java.lang.Runnable wrappedRunnable) {
            this.a = taskOrigin;
            this.b = wrappedRunnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((java.lang.ThreadLocal) Kw.b.b(org.chromium.base.task.PostTask.j)).set(this.a);
            try {
                this.b.run();
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    static {
        boolean z = Kw.a.a;
        b = z;
        c = new java.lang.Object();
        d = new java.util.ArrayList();
        g = new l50.j();
        j = z ? new java.lang.ThreadLocal<>() : null;
        k = new l50.s[10];
        resetTaskRunner();
    }

    public static void A(int taskTraits, java.lang.Runnable task) {
        z(taskTraits, task, 0L);
    }

    public static boolean B(org.chromium.base.task.TaskRunnerImpl taskRunner) {
        synchronized (c) {
            try {
                java.util.List<org.chromium.base.task.TaskRunnerImpl> list = d;
                if (list == null) {
                    return false;
                }
                list.add(taskRunner);
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public static void C() {
    }

    public static void D(int taskTraits, java.lang.Runnable task) {
        if (d(taskTraits)) {
            task.run();
        } else {
            A(taskTraits, task);
        }
    }

    public static <T> T E(int i2, java.util.concurrent.Callable<T> callable) {
        return (T) G(i2, new java.util.concurrent.FutureTask(callable));
    }

    public static void F(int taskTraits, java.lang.Runnable r) {
        G(taskTraits, new java.util.concurrent.FutureTask(r, null));
    }

    @Lw.n
    public static <T> T G(int taskTraits, java.util.concurrent.FutureTask<T> task) {
        D(taskTraits, b ? y(null, task) : task);
        try {
            return task.get();
        } catch (java.lang.Exception e2) {
            throw new java.lang.RuntimeException(e2.getCause());
        }
    }

    public static void H(org.chromium.base.task.PostTask.a executor) {
        i = executor;
        f50.N0.h(new java.lang.Runnable() { // from class: l50.l
            @Override // java.lang.Runnable
            public final void run() {
                org.chromium.base.task.PostTask.i = null;
            }
        });
    }

    public static void I(java.util.concurrent.Executor executor) {
        h = executor;
        f50.N0.h(new java.lang.Runnable() { // from class: l50.k
            @Override // java.lang.Runnable
            public final void run() {
                org.chromium.base.task.PostTask.h = null;
            }
        });
    }

    public static boolean d(int taskTraits) {
        return u(taskTraits) && org.chromium.base.ThreadUtils.u() && e(taskTraits);
    }

    public static boolean e(int taskTraits) {
        return taskTraits == 9 || !f;
    }

    public static l50.m f(int taskTraits) {
        return u(taskTraits) ? (l50.m) k[taskTraits] : new l50.n(taskTraits);
    }

    public static void g(boolean disable) {
        f = disable;
    }

    public static void h() throws java.lang.InterruptedException {
        l50.j jVar = g;
        int size = jVar.getQueue().size() + jVar.getActiveCount();
        if (size > 0) {
            jVar.shutdownNow();
            jVar.awaitTermination(1L, java.util.concurrent.TimeUnit.SECONDS);
            g = new l50.j();
        }
        synchronized (c) {
            try {
                java.util.List<org.chromium.base.task.TaskRunnerImpl> list = d;
                if (list != null) {
                    java.util.Iterator<org.chromium.base.task.TaskRunnerImpl> it = list.iterator();
                    while (it.hasNext()) {
                        size += it.next().c();
                    }
                }
                l++;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        h = null;
        i = null;
        if (size > 0) {
            f50.C0909l0.M(a, "%d background task(s) existed after test finished.", java.lang.Integer.valueOf(size));
        }
    }

    public static l50.s i() {
        return k[0];
    }

    public static l50.s j() {
        return k[1];
    }

    public static l50.s k() {
        return k[4];
    }

    public static l50.s l() {
        return k[5];
    }

    public static l50.s m() {
        return k[2];
    }

    public static org.chromium.base.task.PostTask.a n() {
        if (i != null) {
            return i;
        }
        return null;
    }

    public static java.util.concurrent.Executor o() {
        return h != null ? h : g;
    }

    @internal.org.jni_zero.CalledByNative
    public static void onNativeSchedulerReady() {
        java.util.List<org.chromium.base.task.TaskRunnerImpl> list;
        if (e) {
            return;
        }
        e = true;
        synchronized (c) {
            list = d;
            d = null;
        }
        java.util.Iterator<org.chromium.base.task.TaskRunnerImpl> it = list.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    public static java.lang.Exception p() {
        if (!b) {
            return null;
        }
        java.lang.ThreadLocal<l50.q> threadLocal = j;
        Kw.b.b(threadLocal);
        return threadLocal.get();
    }

    public static l50.s q(int taskTraits) {
        return k[taskTraits];
    }

    public static l50.s r() {
        return k[6];
    }

    @internal.org.jni_zero.CalledByNative
    public static void resetTaskRunner() {
        for (int i2 = 0; i2 <= 5; i2++) {
            k[i2] = new org.chromium.base.task.TaskRunnerImpl(i2);
        }
        for (int i3 = 6; i3 <= 9; i3++) {
            k[i3] = new l50.w(i3);
        }
    }

    public static l50.s s() {
        return k[8];
    }

    public static l50.s t() {
        return k[7];
    }

    public static boolean u(int taskTraits) {
        return taskTraits >= 6;
    }

    public static <T extends java.lang.Throwable> T x(T exception) {
        java.lang.Exception excP = p();
        if (excP != null) {
            java.lang.Throwable cause = exception;
            while (cause.getCause() != null) {
                cause = cause.getCause();
            }
            try {
                cause.initCause(excP);
            } catch (java.lang.Exception unused) {
            }
        }
        return exception;
    }

    public static java.lang.Runnable y(l50.q taskOrigin, java.lang.Runnable origTask) {
        return origTask instanceof org.chromium.base.task.PostTask.b ? origTask : new org.chromium.base.task.PostTask.b(taskOrigin, origTask);
    }

    public static void z(int taskTraits, java.lang.Runnable task, long delay) {
        k[taskTraits].c1(task, delay);
    }
}
