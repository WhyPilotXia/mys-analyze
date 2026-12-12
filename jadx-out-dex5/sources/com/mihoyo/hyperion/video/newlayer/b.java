package com.mihoyo.hyperion.video.newlayer;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class b extends com.bytedance.playerkit.player.playback.VideoLayer {
    public static final long DEFAULT_ANIMATE_DISMISS_DELAY = 2000;
    public static final long DEFAULT_ANIMATE_DURATION = 10;
    public static final int DISMISSING = -1;
    public static final int IDLE = 0;
    public static final int SHOWING = 1;
    public android.animation.Animator.AnimatorListener mAnimateDismissListener;
    public android.animation.Animator.AnimatorListener mAnimateShowListener;
    private android.animation.Animator mAnimator;
    private int mState = 0;
    protected final android.os.Handler mH = new android.os.Handler(android.os.Looper.getMainLooper());
    protected final java.lang.Runnable animateDismissRunnable = new java.lang.Runnable() { // from class: com.mihoyo.hyperion.video.newlayer.a
        @Override // java.lang.Runnable
        public final void run() {
            this.a.animateDismiss();
        }
    };

    public class a extends android.animation.AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(android.animation.Animator animation) {
            com.mihoyo.hyperion.video.newlayer.b.this.resetViewAnimateProperty();
            com.bytedance.playerkit.utils.L.v(com.mihoyo.hyperion.video.newlayer.b.this, "animateShow", new java.lang.Object[]{Mt.f.d});
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator animation) {
            com.mihoyo.hyperion.video.newlayer.b.this.resetViewAnimateProperty();
            com.mihoyo.hyperion.video.newlayer.b.this.c(0);
            com.bytedance.playerkit.utils.L.v(com.mihoyo.hyperion.video.newlayer.b.this, "animateShow", new java.lang.Object[]{"end"});
        }
    }

    /* renamed from: com.mihoyo.hyperion.video.newlayer.b$b, reason: collision with other inner class name */
    public class C0087b extends android.animation.AnimatorListenerAdapter {
        public C0087b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(android.animation.Animator animation) {
            com.mihoyo.hyperion.video.newlayer.b.this.resetViewAnimateProperty();
            com.bytedance.playerkit.utils.L.v(com.mihoyo.hyperion.video.newlayer.b.this, "animateDismiss", new java.lang.Object[]{Mt.f.d});
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator animation) {
            if (((com.bytedance.playerkit.player.playback.VideoLayer) com.mihoyo.hyperion.video.newlayer.b.this).isCanAutoHide) {
                com.mihoyo.hyperion.video.newlayer.b.this.dismiss();
            }
            com.bytedance.playerkit.utils.L.v(com.mihoyo.hyperion.video.newlayer.b.this, "animateDismiss", new java.lang.Object[]{"end"});
        }
    }

    public static java.lang.String b(int state) {
        if (state == -1) {
            return "dismissing";
        }
        if (state == 0) {
            return "idle";
        }
        if (state == 1) {
            return "showing";
        }
        throw new java.lang.IllegalArgumentException();
    }

    public void animateDismiss() {
        animateDismiss(null);
    }

    public void animateShow(boolean autoDismiss) {
        animateShow(autoDismiss, null);
    }

    public final void animateToggle(boolean autoDismiss) {
        int i = this.mState;
        if (i == -1) {
            animateShow(autoDismiss);
            return;
        }
        if (i != 0) {
            if (i != 1) {
                return;
            }
            animateDismiss();
        } else if (isShowing()) {
            animateDismiss();
        } else {
            animateShow(autoDismiss);
        }
    }

    public final void c(int state) {
        int i = this.mState;
        if (i != state) {
            com.bytedance.playerkit.utils.L.v(this, "setState", new java.lang.Object[]{b(i), b(state)});
            this.mState = state;
        }
    }

    public android.animation.Animator createAnimator() {
        android.animation.ObjectAnimator objectAnimator = new android.animation.ObjectAnimator();
        objectAnimator.setPropertyName("alpha");
        return objectAnimator;
    }

    public void dismiss() {
        removeDismissRunnable();
        android.animation.Animator animator = this.mAnimator;
        if (animator != null && animator.isStarted()) {
            this.mAnimator.removeAllListeners();
            this.mAnimator.cancel();
        }
        super.dismiss();
        resetViewAnimateProperty();
        c(0);
    }

    public final int getAnimateState() {
        return this.mState;
    }

    public void hide() {
        removeDismissRunnable();
        android.animation.Animator animator = this.mAnimator;
        if (animator != null && animator.isStarted()) {
            this.mAnimator.removeAllListeners();
            this.mAnimator.cancel();
        }
        super.hide();
        resetViewAnimateProperty();
        c(0);
    }

    public void initAnimateDismissProperty(android.animation.Animator animator) {
        if (animator instanceof android.animation.ObjectAnimator) {
            ((android.animation.ObjectAnimator) animator).setFloatValues(1.0f, 0.0f);
        }
    }

    public void initAnimateShowProperty(android.animation.Animator animator) {
        if (animator instanceof android.animation.ObjectAnimator) {
            ((android.animation.ObjectAnimator) animator).setFloatValues(0.0f, 1.0f);
        }
    }

    public boolean isAnimateDismissing() {
        return this.mState == -1;
    }

    public boolean isAnimateShowing() {
        return this.mState == 1;
    }

    public void postDismissRunnable() {
        this.mH.postDelayed(this.animateDismissRunnable, 2000L);
    }

    public void removeDismissRunnable() {
        this.mH.removeCallbacks(this.animateDismissRunnable);
    }

    public void requestAnimateDismiss(@i.O java.lang.String reason) {
        animateDismiss();
    }

    public void resetViewAnimateProperty() {
        android.view.View view = getView();
        if (view != null) {
            view.setAlpha(1.0f);
        }
    }

    public void setAnimateDismissListener(android.animation.Animator.AnimatorListener listener) {
        this.mAnimateDismissListener = listener;
    }

    public void setAnimateShowListener(android.animation.Animator.AnimatorListener listener) {
        this.mAnimateShowListener = listener;
    }

    public void show() {
        removeDismissRunnable();
        android.animation.Animator animator = this.mAnimator;
        if (animator != null && animator.isStarted()) {
            this.mAnimator.removeAllListeners();
            this.mAnimator.cancel();
        }
        super.show();
        resetViewAnimateProperty();
        c(0);
    }

    public final void animateDismiss(android.animation.Animator.AnimatorListener listener) {
        animateDismiss(0L, 10L, listener);
    }

    public void animateShow(boolean autoDismiss, @i.Q android.animation.Animator.AnimatorListener showListener) {
        animateShow(0L, 10L, autoDismiss, showListener);
    }

    public final void animateDismiss(long startDelay, long duration, android.animation.Animator.AnimatorListener listener) {
        removeDismissRunnable();
        int i = this.mState;
        if (i == -1) {
            com.bytedance.playerkit.utils.L.v(this, "animateDismiss", new java.lang.Object[]{b(i), b(-1), e60.C0802s.p0});
            return;
        }
        if (i == 1) {
            com.bytedance.playerkit.utils.L.v(this, "animateDismiss", new java.lang.Object[]{b(i), b(-1), Mt.f.d});
            android.animation.Animator animator = this.mAnimator;
            if (animator != null && animator.isStarted()) {
                this.mAnimator.cancel();
            }
        } else if (!isShowing()) {
            com.bytedance.playerkit.utils.L.v(this, "animateDismiss", new java.lang.Object[]{b(this.mState), b(-1), e60.C0802s.p0});
            return;
        }
        com.bytedance.playerkit.utils.L.v(this, "animateDismiss", new java.lang.Object[]{"start"});
        if (this.mAnimator == null) {
            this.mAnimator = createAnimator();
        }
        this.mAnimator.removeAllListeners();
        this.mAnimator.setStartDelay(startDelay);
        this.mAnimator.setDuration(duration);
        initAnimateDismissProperty(this.mAnimator);
        this.mAnimator.start();
        this.mAnimator.addListener(new com.mihoyo.hyperion.video.newlayer.b.C0087b());
        if (listener != null) {
            this.mAnimator.addListener(listener);
        }
        android.animation.Animator.AnimatorListener animatorListener = this.mAnimateDismissListener;
        if (animatorListener != null) {
            this.mAnimator.addListener(animatorListener);
        }
        c(-1);
    }

    public final void animateShow(long startDelay, long duration, boolean autoDismiss, @i.Q android.animation.Animator.AnimatorListener showListener) {
        removeDismissRunnable();
        int i = this.mState;
        if (i == 1) {
            com.bytedance.playerkit.utils.L.v(this, "animateShow", new java.lang.Object[]{b(i), b(1), e60.C0802s.p0});
            if (autoDismiss) {
                postDismissRunnable();
                return;
            }
            return;
        }
        if (i == -1) {
            com.bytedance.playerkit.utils.L.v(this, "animateShow", new java.lang.Object[]{b(i), b(1), Mt.f.d});
            android.animation.Animator animator = this.mAnimator;
            if (animator != null && animator.isStarted()) {
                this.mAnimator.cancel();
            }
        } else if (isShowing()) {
            com.bytedance.playerkit.utils.L.v(this, "animateShow", new java.lang.Object[]{b(this.mState), b(1), e60.C0802s.p0});
            if (autoDismiss) {
                postDismissRunnable();
                return;
            }
            return;
        }
        com.bytedance.playerkit.utils.L.v(this, "animateShow", new java.lang.Object[]{"start"});
        show();
        if (isShowing()) {
            if (this.mAnimator == null) {
                android.animation.Animator animatorCreateAnimator = createAnimator();
                this.mAnimator = animatorCreateAnimator;
                animatorCreateAnimator.setTarget(getView());
            }
            this.mAnimator.removeAllListeners();
            this.mAnimator.setStartDelay(startDelay);
            this.mAnimator.setDuration(duration);
            initAnimateShowProperty(this.mAnimator);
            this.mAnimator.start();
            this.mAnimator.addListener(new com.mihoyo.hyperion.video.newlayer.b.a());
            if (showListener != null) {
                this.mAnimator.addListener(showListener);
            }
            android.animation.Animator.AnimatorListener animatorListener = this.mAnimateShowListener;
            if (animatorListener != null) {
                this.mAnimator.addListener(animatorListener);
            }
            c(1);
            if (autoDismiss) {
                postDismissRunnable();
            }
        }
    }
}
