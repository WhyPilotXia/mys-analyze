package y50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class l implements java.util.concurrent.Executor {
    public static final long g = -1;
    public static final /* synthetic */ boolean h = false;
    public boolean b;
    public boolean c;
    public java.io.InterruptedIOException d;
    public java.lang.RuntimeException e;
    public long f = -1;
    public final java.util.concurrent.BlockingQueue<java.lang.Runnable> a = new java.util.concurrent.LinkedBlockingQueue();

    public final boolean a() {
        long j = this.f;
        if (j != -1) {
            return j == java.lang.Thread.currentThread().getId();
        }
        this.f = java.lang.Thread.currentThread().getId();
        return true;
    }

    public boolean b() {
        return this.c;
    }

    public boolean c() {
        return this.b;
    }

    public void d() throws java.io.IOException {
        e(0);
    }

    public void e(int timeoutMilli) throws java.io.IOException {
        java.lang.Runnable runnableF;
        i50.C1030i c1030iA = i50.C1030i.a("Cronet MessageLoop#loop");
        try {
            long jNanoTime = java.lang.System.nanoTime();
            long jConvert = java.util.concurrent.TimeUnit.NANOSECONDS.convert(timeoutMilli, java.util.concurrent.TimeUnit.MILLISECONDS);
            if (this.c) {
                java.io.InterruptedIOException interruptedIOException = this.d;
                if (interruptedIOException == null) {
                    throw this.e;
                }
                throw interruptedIOException;
            }
            if (this.b) {
                throw new java.lang.IllegalStateException("Cannot run loop when it is already running.");
            }
            this.b = true;
            while (this.b) {
                if (timeoutMilli == 0) {
                    try {
                        runnableF = f(false, 0L);
                    } catch (java.io.InterruptedIOException e) {
                        this.b = false;
                        this.c = true;
                        this.d = e;
                        throw e;
                    } catch (java.lang.RuntimeException e2) {
                        this.b = false;
                        this.c = true;
                        this.e = e2;
                        throw e2;
                    }
                } else {
                    runnableF = f(true, (jConvert - java.lang.System.nanoTime()) + jNanoTime);
                }
                i50.C1030i c1030iA2 = i50.C1030i.a("Cronet MessageLoop#loop running task");
                try {
                    runnableF.run();
                    if (c1030iA2 != null) {
                        c1030iA2.close();
                    }
                } catch (java.lang.Throwable th) {
                    if (c1030iA2 != null) {
                        try {
                            c1030iA2.close();
                        } catch (java.lang.Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            if (c1030iA != null) {
                c1030iA.close();
            }
        } catch (java.lang.Throwable th3) {
            if (c1030iA != null) {
                try {
                    c1030iA.close();
                } catch (java.lang.Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(java.lang.Runnable task) throws java.util.concurrent.RejectedExecutionException, java.lang.InterruptedException {
        if (task == null) {
            throw new java.lang.IllegalArgumentException();
        }
        try {
            this.a.put(task);
        } catch (java.lang.InterruptedException e) {
            throw new java.util.concurrent.RejectedExecutionException(e);
        }
    }

    public final java.lang.Runnable f(boolean useTimeout, long timeoutNano) throws java.io.InterruptedIOException {
        try {
            java.lang.Runnable runnableTake = !useTimeout ? this.a.take() : this.a.poll(timeoutNano, java.util.concurrent.TimeUnit.NANOSECONDS);
            if (runnableTake != null) {
                return runnableTake;
            }
            throw new java.net.SocketTimeoutException();
        } catch (java.lang.InterruptedException e) {
            java.io.InterruptedIOException interruptedIOException = new java.io.InterruptedIOException();
            interruptedIOException.initCause(e);
            throw interruptedIOException;
        }
    }

    public void quit() {
        this.b = false;
    }
}
