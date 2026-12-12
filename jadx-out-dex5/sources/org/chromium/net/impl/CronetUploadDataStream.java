package org.chromium.net.impl;

@Mw.d("cronet")
@i.n0
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CronetUploadDataStream extends org.chromium.net.C0 {
    public static final java.lang.String o = "CronetUploadDataStream";
    public final java.util.concurrent.Executor a;
    public final org.chromium.net.impl.VersionSafeCallbacks.g b;
    public final org.chromium.net.impl.CronetUrlRequest c;
    public long d;
    public long e;
    public long f;
    public java.nio.ByteBuffer i;

    @javax.annotation.concurrent.GuardedBy("mLock")
    public long k;

    @javax.annotation.concurrent.GuardedBy("mLock")
    public boolean m;
    public java.lang.Runnable n;
    public final java.util.concurrent.atomic.AtomicInteger g = new java.util.concurrent.atomic.AtomicInteger();
    public final java.lang.Runnable h = new org.chromium.net.impl.CronetUploadDataStream.a();
    public final java.lang.Object j = new java.lang.Object();

    @javax.annotation.concurrent.GuardedBy("mLock")
    public int l = 3;

    public class a implements java.lang.Runnable {
        public static final /* synthetic */ boolean b = false;

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (org.chromium.net.impl.CronetUploadDataStream.this.j) {
                try {
                    if (org.chromium.net.impl.CronetUploadDataStream.this.k == 0) {
                        return;
                    }
                    org.chromium.net.impl.CronetUploadDataStream.this.r(3);
                    if (org.chromium.net.impl.CronetUploadDataStream.this.i == null) {
                        throw new java.lang.IllegalStateException("Unexpected readData call. Buffer is null");
                    }
                    org.chromium.net.impl.CronetUploadDataStream.this.l = 0;
                    try {
                        org.chromium.net.impl.CronetUploadDataStream.this.q();
                        org.chromium.net.impl.VersionSafeCallbacks.g gVar = org.chromium.net.impl.CronetUploadDataStream.this.b;
                        org.chromium.net.impl.CronetUploadDataStream cronetUploadDataStream = org.chromium.net.impl.CronetUploadDataStream.this;
                        gVar.read(cronetUploadDataStream, cronetUploadDataStream.i);
                        org.chromium.net.impl.CronetUploadDataStream.this.g.incrementAndGet();
                    } catch (java.lang.Exception e) {
                        org.chromium.net.impl.CronetUploadDataStream.this.y(e);
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public class b implements java.lang.Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (org.chromium.net.impl.CronetUploadDataStream.this.j) {
                try {
                    if (org.chromium.net.impl.CronetUploadDataStream.this.k == 0) {
                        return;
                    }
                    org.chromium.net.impl.CronetUploadDataStream.this.r(3);
                    org.chromium.net.impl.CronetUploadDataStream.this.l = 1;
                    try {
                        org.chromium.net.impl.CronetUploadDataStream.this.q();
                        org.chromium.net.impl.CronetUploadDataStream.this.b.rewind(org.chromium.net.impl.CronetUploadDataStream.this);
                    } catch (java.lang.Exception e) {
                        org.chromium.net.impl.CronetUploadDataStream.this.y(e);
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public class c implements java.lang.Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                org.chromium.net.impl.CronetUploadDataStream.this.q();
                org.chromium.net.impl.CronetUploadDataStream.this.b.close();
            } catch (java.lang.Exception e) {
                f50.C0909l0.o(org.chromium.net.impl.CronetUploadDataStream.o, "Exception thrown when closing", e);
            }
        }
    }

    public interface d {
        @Mw.i("CronetUploadDataStreamAdapter")
        void a(long nativePtr);

        @Mw.i("CronetUploadDataStreamAdapter")
        void b(long nativePtr, int bytesRead, boolean finalChunk);

        @Mw.i("CronetUploadDataStreamAdapter")
        void c(long nativePtr);

        long d(org.chromium.net.impl.CronetUploadDataStream caller);

        long e(org.chromium.net.impl.CronetUploadDataStream caller, long length, long adapter);

        long f(org.chromium.net.impl.CronetUploadDataStream caller, long urlRequestAdapter, long length);
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface e {
        public static final int j9 = 0;
        public static final int k9 = 1;
        public static final int l9 = 2;
        public static final int m9 = 3;
    }

    public CronetUploadDataStream(org.chromium.net.A0 dataProvider, java.util.concurrent.Executor executor, org.chromium.net.impl.CronetUrlRequest request) {
        this.a = executor;
        this.b = new org.chromium.net.impl.VersionSafeCallbacks.g(dataProvider);
        this.c = request;
    }

    public static /* synthetic */ void x(java.lang.String str, java.lang.Runnable runnable) {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUploadDataStream#postTaskToExecutor " + str + " running callback");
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

    public void A(java.lang.Runnable onDestroyedCallbackForTesting) {
        this.n = onDestroyedCallbackForTesting;
    }

    @Override // org.chromium.net.C0
    public void a(java.lang.Exception exception) {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUploadDataStream#onReadError");
        try {
            synchronized (this.j) {
                r(0);
                y(exception);
            }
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

    @Override // org.chromium.net.C0
    @android.annotation.SuppressLint({"DefaultLocale"})
    public void b(boolean lastChunk) {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUploadDataStream#onReadSucceeded");
        try {
            synchronized (this.j) {
                try {
                    r(0);
                    if (this.f != this.i.limit()) {
                        throw new java.lang.IllegalStateException("ByteBuffer limit changed");
                    }
                    if (lastChunk && this.d >= 0) {
                        throw new java.lang.IllegalArgumentException("Non-chunked upload can't have last chunk");
                    }
                    int iPosition = this.i.position();
                    if (iPosition == 0 && !lastChunk) {
                        y(new java.lang.IllegalStateException("Bytes read can't be zero except for last chunk!"));
                        if (c1030iA != null) {
                            c1030iA.close();
                            return;
                        }
                        return;
                    }
                    long j = this.e - iPosition;
                    this.e = j;
                    if (j < 0 && this.d >= 0) {
                        throw new java.lang.IllegalArgumentException(java.lang.String.format("Read upload data length %d exceeds expected length %d", java.lang.Long.valueOf(this.d - this.e), java.lang.Long.valueOf(this.d)));
                    }
                    this.i = null;
                    this.l = 3;
                    u();
                    if (this.k == 0) {
                        if (c1030iA != null) {
                            c1030iA.close();
                        }
                    } else {
                        org.chromium.net.impl.o.g().b(this.k, iPosition, lastChunk);
                        if (c1030iA != null) {
                            c1030iA.close();
                        }
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        } catch (java.lang.Throwable th2) {
            if (c1030iA != null) {
                try {
                    c1030iA.close();
                } catch (java.lang.Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // org.chromium.net.C0
    public void c(java.lang.Exception exception) {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUploadDataStream#onRewindError");
        try {
            synchronized (this.j) {
                r(1);
                y(exception);
            }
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

    @Override // org.chromium.net.C0
    public void d() {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUploadDataStream#onRewindSucceeded");
        try {
            synchronized (this.j) {
                r(1);
                this.l = 3;
                this.e = this.d;
                if (this.k == 0) {
                    if (c1030iA != null) {
                        c1030iA.close();
                    }
                } else {
                    org.chromium.net.impl.o.g().c(this.k);
                    if (c1030iA != null) {
                        c1030iA.close();
                    }
                }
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

    @internal.org.jni_zero.CalledByNative
    public void onUploadDataStreamDestroyed() {
        t();
    }

    public void p(final long requestAdapter) {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUploadDataStream#attachNativeAdapterToRequest");
        try {
            synchronized (this.j) {
                this.k = org.chromium.net.impl.o.g().f(this, requestAdapter, this.d);
            }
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

    public final void q() {
        this.c.x();
    }

    @javax.annotation.concurrent.GuardedBy("mLock")
    public final void r(int mode) {
        if (this.l == mode) {
            return;
        }
        throw new java.lang.IllegalStateException("Expected " + mode + ", but was " + this.l);
    }

    @internal.org.jni_zero.CalledByNative
    public void readData(java.nio.ByteBuffer byteBuffer) {
        this.i = byteBuffer;
        this.f = byteBuffer.limit();
        z(this.h, "readData");
    }

    @internal.org.jni_zero.CalledByNative
    public void rewind() {
        z(new org.chromium.net.impl.CronetUploadDataStream.b(), "rewind");
    }

    public long s() throws java.io.IOException {
        long jE;
        synchronized (this.j) {
            this.k = org.chromium.net.impl.o.g().d(this);
            long length = this.b.getLength();
            this.d = length;
            this.e = length;
            jE = org.chromium.net.impl.o.g().e(this, this.d, this.k);
        }
        return jE;
    }

    public final void t() {
        synchronized (this.j) {
            try {
                if (this.l == 0) {
                    this.m = true;
                    return;
                }
                if (this.k == 0) {
                    return;
                }
                org.chromium.net.impl.o.g().a(this.k);
                this.k = 0L;
                java.lang.Runnable runnable = this.n;
                if (runnable != null) {
                    runnable.run();
                }
                z(new org.chromium.net.impl.CronetUploadDataStream.c(), "destroyAdapter");
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final void u() {
        synchronized (this.j) {
            try {
                if (this.l == 0) {
                    throw new java.lang.IllegalStateException("Method should not be called when read has not completed.");
                }
                if (this.m) {
                    t();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public int v() {
        return this.g.get();
    }

    public void w() {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUploadDataStream#initializeWithRequest");
        try {
            synchronized (this.j) {
                this.l = 2;
            }
            try {
                this.c.x();
                long length = this.b.getLength();
                this.d = length;
                this.e = length;
            } catch (java.lang.Throwable th) {
                y(th);
            }
            synchronized (this.j) {
                this.l = 3;
            }
            if (c1030iA != null) {
                c1030iA.close();
            }
        } catch (java.lang.Throwable th2) {
            if (c1030iA != null) {
                try {
                    c1030iA.close();
                } catch (java.lang.Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public final void y(java.lang.Throwable exception) {
        boolean z;
        synchronized (this.j) {
            int i = this.l;
            if (i == 3) {
                throw new java.lang.IllegalStateException("There is no read or rewind or length check in progress.", exception);
            }
            z = i == 2;
            this.l = 3;
            this.i = null;
            u();
        }
        if (z) {
            try {
                this.b.close();
            } catch (java.lang.Exception e2) {
                f50.C0909l0.o(o, "Failure closing data provider", e2);
            }
        }
        this.c.M(exception);
    }

    public void z(final java.lang.Runnable task, final java.lang.String name) {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUploadDataStream#postTaskToExecutor " + name);
        try {
            this.a.execute(new java.lang.Runnable() { // from class: v50.j1
                @Override // java.lang.Runnable
                public final void run() {
                    org.chromium.net.impl.CronetUploadDataStream.x(name, task);
                }
            });
        } catch (java.lang.Throwable th) {
            try {
                this.c.M(th);
            } catch (java.lang.Throwable th2) {
                if (c1030iA != null) {
                    try {
                        c1030iA.close();
                    } catch (java.lang.Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
        if (c1030iA != null) {
            c1030iA.close();
        }
    }
}
