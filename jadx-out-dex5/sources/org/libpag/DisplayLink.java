package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
class DisplayLink implements android.animation.ValueAnimator.AnimatorUpdateListener {
    private android.animation.ValueAnimator a;
    private long nativeContext = 0;
    private android.os.Handler b = new android.os.Handler(android.os.Looper.getMainLooper());

    public class a implements java.lang.Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            org.libpag.DisplayLink.this.a.start();
        }
    }

    public class b implements java.lang.Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            org.libpag.DisplayLink.this.a.cancel();
        }
    }

    private DisplayLink() {
        android.animation.ValueAnimator valueAnimatorOfFloat = android.animation.ValueAnimator.ofFloat(0.0f, 1.0f);
        this.a = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1000L);
        this.a.addUpdateListener(this);
        this.a.setRepeatCount(-1);
    }

    public static org.libpag.DisplayLink Create(long j) {
        org.libpag.DisplayLink displayLink = new org.libpag.DisplayLink();
        displayLink.nativeContext = j;
        return displayLink;
    }

    private native void onUpdate(long j);

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        onUpdate(this.nativeContext);
    }

    public void start() {
        this.b.post(new org.libpag.DisplayLink.a());
    }

    public void stop() {
        this.b.post(new org.libpag.DisplayLink.b());
    }
}
