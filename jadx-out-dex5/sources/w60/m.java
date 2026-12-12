package w60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m extends java.io.OutputStream {
    public final java.io.OutputStream a;
    public final java.util.concurrent.ExecutorService b = new java.util.concurrent.ThreadPoolExecutor(1, 1, 0, java.util.concurrent.TimeUnit.MILLISECONDS, new java.util.concurrent.ArrayBlockingQueue(1), new w60.m.a(null));
    public java.util.concurrent.Future<java.lang.Void> c;

    public static class a implements java.util.concurrent.ThreadFactory {
        public static final java.util.concurrent.atomic.AtomicInteger a = new java.util.concurrent.atomic.AtomicInteger();

        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public java.lang.Thread newThread(java.lang.Runnable runnable) {
            return new java.lang.Thread(runnable, w60.m.class.getSimpleName() + Y30.f.h + a.incrementAndGet());
        }

        public /* synthetic */ a(w60.m.a aVar) {
            this();
        }
    }

    public m(java.io.OutputStream outputStream) {
        this.a = outputStream;
    }

    public static void f(java.util.concurrent.Future<java.lang.Void> future) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.io.IOException {
        try {
            future.get();
        } catch (java.lang.InterruptedException e) {
            throw r(e);
        } catch (java.util.concurrent.ExecutionException e2) {
            throw new java.io.IOException(e2.getCause());
        }
    }

    public static java.io.InterruptedIOException r(java.lang.InterruptedException interruptedException) {
        java.io.InterruptedIOException interruptedIOException = new java.io.InterruptedIOException();
        interruptedIOException.initCause(interruptedException);
        return interruptedIOException;
    }

    public final boolean B() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        try {
            this.c.get(0L, java.util.concurrent.TimeUnit.MILLISECONDS);
            this.c = null;
            return true;
        } catch (java.lang.InterruptedException | java.util.concurrent.TimeoutException unused) {
            return false;
        } catch (java.util.concurrent.ExecutionException unused2) {
            this.c = null;
            return true;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (this.b.isShutdown()) {
            return;
        }
        try {
            if (this.c == null || B()) {
                g();
            } else {
                j();
            }
            this.b.shutdown();
        } catch (java.lang.Throwable th) {
            this.b.shutdown();
            throw th;
        }
    }

    public final void e() throws java.io.IOException {
        if (this.b.isShutdown()) {
            throw new java.io.IOException(P50.a.d().q1);
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.io.IOException {
        e();
        o(new java.util.concurrent.Callable() { // from class: w60.k
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return this.a.w();
            }
        });
    }

    public final void g() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.io.IOException {
        o(new java.util.concurrent.Callable() { // from class: w60.i
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return this.a.x();
            }
        });
    }

    public final void j() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException, java.io.IOException {
        this.c.cancel(true);
        try {
            java.util.concurrent.Future futureSubmit = this.b.submit(new java.util.concurrent.Callable() { // from class: w60.l
                @Override // java.util.concurrent.Callable
                public final java.lang.Object call() {
                    return this.a.z();
                }
            });
            try {
                futureSubmit.get(200L, java.util.concurrent.TimeUnit.MILLISECONDS);
            } catch (java.lang.InterruptedException e) {
                e = e;
                futureSubmit.cancel(true);
                throw new java.io.IOException(e);
            } catch (java.util.concurrent.ExecutionException e2) {
                throw new java.io.IOException(e2.getCause());
            } catch (java.util.concurrent.TimeoutException e3) {
                e = e3;
                futureSubmit.cancel(true);
                throw new java.io.IOException(e);
            }
        } catch (java.util.concurrent.RejectedExecutionException e4) {
            throw new java.io.IOException(e4);
        }
    }

    public final void o(java.util.concurrent.Callable<java.lang.Void> callable) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.io.IOException {
        java.util.concurrent.Future<java.lang.Void> future = this.c;
        if (future != null) {
            f(future);
        }
        try {
            java.util.concurrent.Future<java.lang.Void> futureSubmit = this.b.submit(callable);
            this.c = futureSubmit;
            f(futureSubmit);
            this.c = null;
        } catch (java.util.concurrent.RejectedExecutionException e) {
            throw new java.io.IOException(e);
        }
    }

    public final /* synthetic */ java.lang.Void s(byte[] bArr, int i, int i2) throws java.lang.Exception {
        this.a.write(bArr, i, i2);
        return null;
    }

    public final /* synthetic */ java.lang.Void w() throws java.lang.Exception {
        this.a.flush();
        return null;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.io.IOException {
        write(new byte[]{(byte) i}, 0, 1);
    }

    public final /* synthetic */ java.lang.Void x() throws java.lang.Exception {
        this.a.close();
        return null;
    }

    public final /* synthetic */ java.lang.Void z() throws java.lang.Exception {
        this.a.close();
        return null;
    }

    @Override // java.io.OutputStream
    public void write(final byte[] bArr, final int i, final int i2) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.io.IOException {
        e();
        o(new java.util.concurrent.Callable() { // from class: w60.j
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return this.a.s(bArr, i, i2);
            }
        });
    }
}
