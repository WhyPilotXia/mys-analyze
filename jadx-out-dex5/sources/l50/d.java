package l50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class d<Result> {
    public static final java.lang.String g = "AsyncTask";
    public static final java.lang.String h = "Android.Jank.AsyncTaskGetOnUiThreadStatus";
    public static final java.util.concurrent.Executor i = new java.util.concurrent.Executor() { // from class: l50.c
        @Override // java.util.concurrent.Executor
        public final void execute(java.lang.Runnable runnable) {
            org.chromium.base.task.PostTask.A(1, runnable);
        }
    };
    public static final java.util.concurrent.Executor j = new l50.p();
    public static final l50.d.c k = new l50.d.c();
    public static final /* synthetic */ boolean l = false;
    public final java.util.concurrent.Callable<Result> a;
    public final l50.d<Result>.a b;
    public volatile int c = 0;
    public final java.util.concurrent.atomic.AtomicBoolean d = new java.util.concurrent.atomic.AtomicBoolean();
    public final java.util.concurrent.atomic.AtomicBoolean e = new java.util.concurrent.atomic.AtomicBoolean();
    public final int f = org.chromium.base.task.PostTask.l;

    public class a extends java.util.concurrent.FutureTask<Result> {
        public a(java.util.concurrent.Callable<Result> c) {
            super(c);
        }

        public java.lang.Class c() {
            return l50.d.this.getClass();
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            try {
                l50.d.this.z(get());
            } catch (java.lang.InterruptedException e) {
                f50.C0909l0.L(l50.d.g, e.toString());
            } catch (java.util.concurrent.CancellationException unused) {
                l50.d.this.z(null);
            } catch (java.util.concurrent.ExecutionException e2) {
                throw new java.lang.RuntimeException("An error occurred while executing doInBackground()", e2.getCause());
            }
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            try {
                org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("AsyncTask.run: " + l50.d.this.b.c().getName());
                try {
                    super.run();
                    if (traceEventA0 != null) {
                        traceEventA0.close();
                    }
                } finally {
                }
            } finally {
                java.lang.Thread.interrupted();
            }
        }
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface b {
        public static final int A1 = 0;
        public static final int B1 = 1;
        public static final int C1 = 2;
        public static final int D1 = 3;
    }

    public static class c implements java.util.concurrent.RejectedExecutionHandler {
        public static /* synthetic */ void b(java.lang.Runnable runnable) throws java.lang.SecurityException, java.lang.IllegalArgumentException {
            int threadPriority = android.os.Process.getThreadPriority(android.os.Process.myTid());
            try {
                runnable.run();
            } finally {
                android.os.Process.setThreadPriority(android.os.Process.myTid(), threadPriority);
            }
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(final java.lang.Runnable r, java.util.concurrent.ThreadPoolExecutor executor) {
            l50.d.i.execute(new java.lang.Runnable() { // from class: l50.e
                @Override // java.lang.Runnable
                public final void run() throws java.lang.SecurityException, java.lang.IllegalArgumentException {
                    l50.d.c.b(r);
                }
            });
        }

        public c() {
        }
    }

    public d() {
        java.util.concurrent.Callable<Result> callable = new java.util.concurrent.Callable() { // from class: l50.a
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return this.a.r();
            }
        };
        this.a = callable;
        this.b = new l50.d.a(callable);
    }

    public static void A() {
        java.util.concurrent.ThreadPoolExecutor threadPoolExecutor = (java.util.concurrent.ThreadPoolExecutor) android.os.AsyncTask.THREAD_POOL_EXECUTOR;
        if (threadPoolExecutor.isShutdown()) {
            return;
        }
        threadPoolExecutor.setRejectedExecutionHandler(k);
        threadPoolExecutor.shutdown();
    }

    public final boolean f(boolean mayInterruptIfRunning) {
        this.d.set(true);
        return this.b.cancel(mayInterruptIfRunning);
    }

    @i.o0
    public abstract Result g();

    @i.L
    public final l50.d<Result> h(java.util.concurrent.Executor exec) {
        k();
        exec.execute(this.b);
        return this;
    }

    @i.L
    public final l50.d<Result> i(l50.s taskRunner) {
        k();
        taskRunner.execute(this.b);
        return this;
    }

    @i.L
    public final l50.d<Result> j(int taskTraits) {
        k();
        org.chromium.base.task.PostTask.A(taskTraits, this.b);
        return this;
    }

    public final void k() {
        if (this.c != 0) {
            int i2 = this.c;
            if (i2 == 1) {
                throw new java.lang.IllegalStateException("Cannot execute task: the task is already running.");
            }
            if (i2 == 2) {
                throw new java.lang.IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        }
        this.c = 1;
        x();
    }

    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void s(Result result) {
        if (q()) {
            v(result);
        } else {
            w(result);
        }
        this.c = 2;
    }

    @Lw.e
    public final Result m() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        java.lang.String str;
        int iP = p();
        if (iP == 2 || !org.chromium.base.ThreadUtils.u()) {
            return this.b.get();
        }
        i50.C1028g.o(h, iP, 3);
        java.lang.StackTraceElement[] stackTrace = new java.lang.Exception().getStackTrace();
        if (stackTrace.length > 1) {
            str = stackTrace[1].getClassName() + "." + stackTrace[1].getMethodName() + ".";
        } else {
            str = "";
        }
        org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0(str + "AsyncTask.get");
        try {
            Result result = this.b.get();
            if (traceEventA0 == null) {
                return result;
            }
            traceEventA0.close();
            return result;
        } catch (java.lang.Throwable th) {
            if (traceEventA0 != null) {
                try {
                    traceEventA0.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Lw.e
    public final Result n(long timeout, java.util.concurrent.TimeUnit unit) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        java.lang.String str;
        int iP = p();
        if (iP == 2 || !org.chromium.base.ThreadUtils.u()) {
            return this.b.get(timeout, unit);
        }
        i50.C1028g.o(h, iP, 3);
        java.lang.StackTraceElement[] stackTrace = new java.lang.Exception().getStackTrace();
        if (stackTrace.length > 1) {
            str = stackTrace[1].getClassName() + "." + stackTrace[1].getMethodName() + ".";
        } else {
            str = "";
        }
        org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0(str + "AsyncTask.get");
        try {
            Result result = this.b.get(timeout, unit);
            if (traceEventA0 == null) {
                return result;
            }
            traceEventA0.close();
            return result;
        } catch (java.lang.Throwable th) {
            if (traceEventA0 != null) {
                try {
                    traceEventA0.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final int o() {
        return this.c;
    }

    public final int p() {
        if (this.c != 1 || this.e.get()) {
            return this.c;
        }
        return 0;
    }

    public final boolean q() {
        return this.d.get();
    }

    public final /* synthetic */ java.lang.Object r() throws java.lang.Exception {
        Result resultG;
        this.e.set(true);
        try {
            resultG = g();
            try {
                android.os.Binder.flushPendingCommands();
                return resultG;
            } catch (java.lang.Throwable th) {
                th = th;
                try {
                    this.d.set(true);
                    throw th;
                } finally {
                    y(resultG);
                }
            }
        } catch (java.lang.Throwable th2) {
            th = th2;
            resultG = null;
        }
    }

    @i.L
    public void u() {
    }

    @i.L
    public void v(Result result) {
        u();
    }

    @i.L
    public abstract void w(Result result);

    @i.L
    public void x() {
    }

    public final void y(final Result result) {
        if (this instanceof l50.g) {
            this.c = 2;
        } else if (this.f == org.chromium.base.task.PostTask.l) {
            org.chromium.base.ThreadUtils.n(new java.lang.Runnable() { // from class: l50.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.s(result);
                }
            });
        }
    }

    public final void z(Result result) {
        if (this.e.get()) {
            return;
        }
        y(result);
    }
}
