package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
class PAGAnimator {
    private java.lang.ref.WeakReference a;
    private float b;
    private long nativeContext = 0;

    public interface Listener {
        void onAnimationCancel(org.libpag.PAGAnimator pAGAnimator);

        void onAnimationEnd(org.libpag.PAGAnimator pAGAnimator);

        void onAnimationRepeat(org.libpag.PAGAnimator pAGAnimator);

        void onAnimationStart(org.libpag.PAGAnimator pAGAnimator);

        void onAnimationUpdate(org.libpag.PAGAnimator pAGAnimator);
    }

    static {
        B60.a.e("pag");
        nativeInit();
    }

    private PAGAnimator(android.content.Context context, org.libpag.PAGAnimator.Listener listener) {
        this.a = null;
        this.b = 1.0f;
        this.a = new java.lang.ref.WeakReference(listener);
        if (context != null) {
            this.b = android.provider.Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        }
        nativeSetup();
    }

    public static org.libpag.PAGAnimator a(android.content.Context context, org.libpag.PAGAnimator.Listener listener) {
        if (listener == null) {
            return null;
        }
        return new org.libpag.PAGAnimator(context, listener);
    }

    private native void doStart();

    private native void nativeFinalize();

    private static native void nativeInit();

    private native void nativeRelease();

    private native void nativeSetup();

    private void onAnimationCancel() {
        org.libpag.PAGAnimator.Listener listener = (org.libpag.PAGAnimator.Listener) this.a.get();
        if (listener != null) {
            listener.onAnimationCancel(this);
        }
    }

    private void onAnimationEnd() {
        org.libpag.PAGAnimator.Listener listener = (org.libpag.PAGAnimator.Listener) this.a.get();
        if (listener != null) {
            listener.onAnimationEnd(this);
        }
    }

    private void onAnimationRepeat() {
        org.libpag.PAGAnimator.Listener listener = (org.libpag.PAGAnimator.Listener) this.a.get();
        if (listener != null) {
            listener.onAnimationRepeat(this);
        }
    }

    private void onAnimationStart() {
        org.libpag.PAGAnimator.Listener listener = (org.libpag.PAGAnimator.Listener) this.a.get();
        if (listener != null) {
            listener.onAnimationStart(this);
        }
    }

    private void onAnimationUpdate() {
        org.libpag.PAGAnimator.Listener listener = (org.libpag.PAGAnimator.Listener) this.a.get();
        if (listener != null) {
            listener.onAnimationUpdate(this);
        }
    }

    public native void cancel();

    public native long duration();

    public void finalize() {
        nativeFinalize();
    }

    public native boolean isRunning();

    public native boolean isSync();

    public native double progress();

    public native int repeatCount();

    public native void setDuration(long j);

    public native void setProgress(double d);

    public native void setRepeatCount(int i);

    public native void setSync(boolean z);

    public native void update();

    public void a() {
        if (this.b != 0.0f) {
            doStart();
            return;
        }
        android.util.Log.e("libpag", "PAGAnimator.play() The scale of animator duration is turned off!");
        org.libpag.PAGAnimator.Listener listener = (org.libpag.PAGAnimator.Listener) this.a.get();
        if (listener != null) {
            listener.onAnimationUpdate(this);
            listener.onAnimationEnd(this);
        }
    }
}
