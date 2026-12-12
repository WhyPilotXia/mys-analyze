package org.chromium.base;

@Lw.m
@Mw.d("base::android")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class JniCallbackImpl<T> implements f50.InterfaceC0901h0<T>, f50.InterfaceRunnableC0903i0, f50.InterfaceC0905j0<T>, f50.InterfaceRunnableC0907k0 {
    public final g50.C0971c a = g50.C0971c.c(this);
    public long b;
    public final boolean c;

    public interface a {
        void a(boolean isRepeating, long callbackPtr);

        void b(boolean isRepeating, long callbackPtr, java.lang.Object result);
    }

    @internal.org.jni_zero.CalledByNative
    public JniCallbackImpl(boolean isRepeating, long nativePointer) {
        this.c = isRepeating;
        this.b = nativePointer;
    }

    @Override // g50.InterfaceC0970b
    public void destroy() {
        if (this.b != 0) {
            org.chromium.base.h.c().a(this.c, this.b);
            this.b = 0L;
            g50.C0971c.e(this.a);
        }
    }

    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public void d(T result) {
        if (this.b == 0) {
            throw null;
        }
        org.chromium.base.h.c().b(this.c, this.b, result);
        if (this.c) {
            return;
        }
        this.b = 0L;
        g50.C0971c.e(this.a);
    }

    @Override // java.lang.Runnable
    public void run() {
        d(null);
    }
}
