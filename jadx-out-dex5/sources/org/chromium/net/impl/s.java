package org.chromium.net.impl;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class s extends org.chromium.net.C0 {
    public static final int i = 8192;
    public final java.util.concurrent.atomic.AtomicInteger a = new java.util.concurrent.atomic.AtomicInteger(3);
    public final java.util.concurrent.Executor b;
    public final java.util.concurrent.Executor c;
    public final org.chromium.net.impl.VersionSafeCallbacks.g d;
    public java.nio.ByteBuffer e;
    public long f;
    public long g;
    public int h;

    public class a implements java.util.concurrent.Executor {
        public final /* synthetic */ java.util.concurrent.Executor a;

        public a(final java.util.concurrent.Executor val$userExecutor) {
            this.a = val$userExecutor;
        }

        @Override // java.util.concurrent.Executor
        public void execute(java.lang.Runnable runnable) {
            try {
                this.a.execute(runnable);
            } catch (java.util.concurrent.RejectedExecutionException e) {
                org.chromium.net.impl.s.this.B(e);
            }
        }
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface b {
        public static final int n9 = 0;
        public static final int o9 = 1;
        public static final int p9 = 2;
        public static final int q9 = 3;
    }

    public s(final java.util.concurrent.Executor userExecutor, java.util.concurrent.Executor executor, org.chromium.net.A0 provider) {
        this.b = new org.chromium.net.impl.s.a(userExecutor);
        this.c = executor;
        this.d = new org.chromium.net.impl.VersionSafeCallbacks.g(provider);
    }

    public static /* synthetic */ void t(java.lang.String str, java.lang.Runnable runnable) {
        i50.C1030i c1030iA = i50.C1030i.a("JavaUploadDataSinkBase#executeOnExecutor " + str + " running callback");
        try {
            runnable.run();
            if (c1030iA != null) {
                c1030iA.close();
            }
        } catch (java.lang.Throwable th) {
            if (c1030iA != null) {
                try {
                    c1030iA.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public abstract int A(java.nio.ByteBuffer buffer) throws java.io.IOException;

    public abstract void B(final java.lang.Throwable error);

    public final void C() {
        m(new org.chromium.net.impl.t.a() { // from class: v50.x1
            @Override // org.chromium.net.impl.t.a
            public final void run() throws java.lang.Exception {
                this.a.x();
            }
        }, "readFromProvider");
    }

    public void D(final boolean firstTime) {
        m(new org.chromium.net.impl.t.a() { // from class: v50.v1
            @Override // org.chromium.net.impl.t.a
            public final void run() throws java.lang.Exception {
                this.a.y(firstTime);
            }
        }, "start");
    }

    public final void E() {
        l(o(new org.chromium.net.impl.t.a() { // from class: v50.y1
            @Override // org.chromium.net.impl.t.a
            public final void run() throws java.lang.Exception {
                this.a.z();
            }
        }), "startRead");
    }

    @Override // org.chromium.net.C0
    public void a(java.lang.Exception exception) {
        B(exception);
    }

    @Override // org.chromium.net.C0
    public void b(final boolean finalChunk) {
        if (this.a.compareAndSet(0, 2)) {
            l(o(new org.chromium.net.impl.t.a() { // from class: v50.A1
                @Override // org.chromium.net.impl.t.a
                public final void run() throws java.lang.Exception {
                    this.a.v(finalChunk);
                }
            }), "onReadSucceeded");
            return;
        }
        throw new java.lang.IllegalStateException("onReadSucceeded() called when not awaiting a read result; in state: " + this.a.get());
    }

    @Override // org.chromium.net.C0
    public void c(java.lang.Exception exception) {
        B(exception);
    }

    @Override // org.chromium.net.C0
    public void d() {
        if (this.a.compareAndSet(1, 2)) {
            E();
            return;
        }
        throw new java.lang.IllegalStateException("onRewindSucceeded() called when not awaiting a rewind; in state: " + this.a.get());
    }

    public final void l(final java.lang.Runnable runnable, final java.lang.String name) {
        i50.C1030i c1030iA = i50.C1030i.a("JavaUploadDataSinkBase#executeOnExecutor " + name);
        try {
            this.c.execute(new java.lang.Runnable() { // from class: v50.z1
                @Override // java.lang.Runnable
                public final void run() {
                    org.chromium.net.impl.s.t(name, runnable);
                }
            });
            if (c1030iA != null) {
                c1030iA.close();
            }
        } catch (java.lang.Throwable th) {
            if (c1030iA != null) {
                try {
                    c1030iA.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final void m(final org.chromium.net.impl.t.a runnable, final java.lang.String name) {
        try {
            i50.C1030i c1030iA = i50.C1030i.a("Cronet JavaUploadDataSinkBase#executeOnUploadExecutor " + name);
            try {
                this.b.execute(new java.lang.Runnable() { // from class: v50.w1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.u(name, runnable);
                    }
                });
                if (c1030iA != null) {
                    c1030iA.close();
                }
            } finally {
            }
        } catch (java.util.concurrent.RejectedExecutionException e) {
            B(e);
        }
    }

    public abstract void n() throws java.io.IOException;

    public abstract java.lang.Runnable o(org.chromium.net.impl.t.a runnable);

    public int p() {
        return this.h;
    }

    public abstract java.lang.Runnable q(org.chromium.net.impl.t.a runnable);

    public abstract void r() throws java.io.IOException;

    public abstract void s(long totalBytes);

    public final /* synthetic */ void u(java.lang.String str, org.chromium.net.impl.t.a aVar) {
        i50.C1030i c1030iA = i50.C1030i.a("Cronet JavaUploadDataSinkBase#executeOnUploadExecutor " + str + " running callback");
        try {
            q(aVar).run();
            if (c1030iA != null) {
                c1030iA.close();
            }
        } catch (java.lang.Throwable th) {
            if (c1030iA != null) {
                try {
                    c1030iA.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final /* synthetic */ void v(boolean z) throws java.lang.Exception {
        long j = this.f;
        if (j != -1 && j - this.g < this.e.remaining()) {
            B(new java.lang.IllegalArgumentException(java.lang.String.format(java.util.Locale.getDefault(), "Read upload data length %d exceeds expected length %d", java.lang.Long.valueOf(this.g + this.e.remaining()), java.lang.Long.valueOf(this.f))));
            return;
        }
        if (this.e.remaining() == 0 && !z) {
            B(new java.lang.IllegalStateException("Bytes read can't be zero except for last chunk!"));
            return;
        }
        long jA = this.g + A(this.e);
        this.g = jA;
        long j2 = this.f;
        if (jA < j2 || (j2 == -1 && !z)) {
            this.a.set(0);
            C();
        } else if (j2 == -1) {
            n();
        } else if (j2 == jA) {
            n();
        } else {
            B(new java.lang.IllegalArgumentException(java.lang.String.format(java.util.Locale.getDefault(), "Read upload data length %d exceeds expected length %d", java.lang.Long.valueOf(this.g), java.lang.Long.valueOf(this.f))));
        }
    }

    public final /* synthetic */ void w() {
        this.h++;
    }

    public final /* synthetic */ void x() throws java.lang.Exception {
        this.d.read(this, this.e);
        this.c.execute(new java.lang.Runnable() { // from class: v50.u1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.w();
            }
        });
    }

    public final /* synthetic */ void y(boolean z) throws java.lang.Exception {
        long length = this.d.getLength();
        this.f = length;
        if (length == 0) {
            n();
            return;
        }
        if (length <= 0 || length >= 8192) {
            this.e = java.nio.ByteBuffer.allocateDirect(8192);
        } else {
            this.e = java.nio.ByteBuffer.allocateDirect(((int) length) + 1);
        }
        s(this.f);
        if (z) {
            E();
        } else {
            this.a.set(1);
            this.d.rewind(this);
        }
    }

    public final /* synthetic */ void z() throws java.lang.Exception {
        r();
        this.a.set(0);
        C();
    }
}
