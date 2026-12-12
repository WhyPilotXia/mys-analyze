package org.chromium.net.impl;

@Mw.d("cronet")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CompletionOnceCallback implements java.lang.AutoCloseable {
    public final long a;
    public boolean b;

    public interface a {
        void a(long nativeCompletionOnceCallbackAdapter, int result);
    }

    @internal.org.jni_zero.CalledByNative
    public CompletionOnceCallback(long completionOnceCallbackAdapter) {
        this.a = completionOnceCallbackAdapter;
    }

    public void a(int result) {
        if (this.b) {
            throw new java.lang.IllegalStateException("This callback can only be run once");
        }
        org.chromium.net.impl.f.b().a(this.a, result);
        this.b = true;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (!this.b) {
            throw new java.lang.AssertionError("run should always be called prior to close");
        }
    }
}
