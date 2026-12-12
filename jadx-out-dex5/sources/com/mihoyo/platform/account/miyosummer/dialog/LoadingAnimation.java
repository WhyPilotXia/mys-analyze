package com.mihoyo.platform.account.miyosummer.dialog;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LoadingAnimation extends android.view.animation.AnimationSet {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingAnimation(@D60.l android.content.Context context, int i) {
        super(true);
        kotlin.jvm.internal.K.p(context, "context");
        setInterpolator(context, android.R.anim.linear_interpolator);
        android.view.animation.RotateAnimation rotateAnimation = new android.view.animation.RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setDuration(i);
        addAnimation(rotateAnimation);
    }
}
