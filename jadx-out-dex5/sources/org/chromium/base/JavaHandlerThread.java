package org.chromium.base;

@Lw.m
@Mw.d("base::android")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class JavaHandlerThread {
    public static final /* synthetic */ boolean c = false;
    public final android.os.HandlerThread a;
    public java.lang.Throwable b;

    public class a implements java.lang.Runnable {
        public final /* synthetic */ long a;
        public final /* synthetic */ long b;

        public a(final long val$nativeThread, final long val$nativeEvent) {
            this.a = val$nativeThread;
            this.b = val$nativeEvent;
        }

        @Override // java.lang.Runnable
        public void run() {
            org.chromium.base.g.c().a(this.a, this.b);
        }
    }

    public class b implements java.lang.Runnable {
        public final /* synthetic */ long a;

        public b(final long val$nativeThread) {
            this.a = val$nativeThread;
        }

        @Override // java.lang.Runnable
        public void run() {
            org.chromium.base.JavaHandlerThread.this.a.quit();
            org.chromium.base.g.c().b(this.a);
        }
    }

    public class c implements java.lang.Thread.UncaughtExceptionHandler {
        public c() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(java.lang.Thread t, java.lang.Throwable e) {
            org.chromium.base.JavaHandlerThread.this.b = e;
        }
    }

    public interface d {
        void a(long nativeJavaHandlerThread, long nativeEvent);

        void b(long nativeJavaHandlerThread);
    }

    public JavaHandlerThread(java.lang.String name, int priority) {
        this.a = new android.os.HandlerThread(name, priority);
    }

    @internal.org.jni_zero.CalledByNative
    public static org.chromium.base.JavaHandlerThread create(java.lang.String name, int priority) {
        return new org.chromium.base.JavaHandlerThread(name, priority);
    }

    public android.os.Looper c() {
        return this.a.getLooper();
    }

    public final boolean d() {
        return this.a.getState() != java.lang.Thread.State.NEW;
    }

    public void e() {
        if (d()) {
            return;
        }
        this.a.start();
    }

    @internal.org.jni_zero.CalledByNative
    public final java.lang.Throwable getUncaughtExceptionIfAny() {
        return this.b;
    }

    @internal.org.jni_zero.CalledByNative
    public final boolean isAlive() {
        return this.a.isAlive();
    }

    @internal.org.jni_zero.CalledByNative
    public final void joinThread() throws java.lang.InterruptedException {
        boolean z = false;
        while (!z) {
            try {
                this.a.join();
                z = true;
            } catch (java.lang.InterruptedException unused) {
            }
        }
    }

    @internal.org.jni_zero.CalledByNative
    public final void listenForUncaughtExceptionsForTesting() {
        this.a.setUncaughtExceptionHandler(new org.chromium.base.JavaHandlerThread.c());
    }

    @internal.org.jni_zero.CalledByNative
    public final void quitThreadSafely(final long nativeThread) {
        new android.os.Handler(this.a.getLooper()).post(new org.chromium.base.JavaHandlerThread.b(nativeThread));
        this.a.getLooper().quitSafely();
    }

    @internal.org.jni_zero.CalledByNative
    public final void startAndInitialize(final long nativeThread, final long nativeEvent) {
        e();
        new android.os.Handler(this.a.getLooper()).post(new org.chromium.base.JavaHandlerThread.a(nativeThread, nativeEvent));
    }
}
