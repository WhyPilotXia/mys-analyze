package bs;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class n extends android.animation.LayoutTransition {
    public n() {
        setAnimator(2, android.animation.ObjectAnimator.ofPropertyValuesHolder(null, android.animation.PropertyValuesHolder.ofFloat("translationX", -800.0f, 0.0f), android.animation.PropertyValuesHolder.ofFloat("alpha", 0.0f, 1.0f)));
        disableTransitionType(1);
        disableTransitionType(3);
        setAnimateParentHierarchy(false);
        setDuration(500L);
        setStartDelay(2, 100L);
    }
}
