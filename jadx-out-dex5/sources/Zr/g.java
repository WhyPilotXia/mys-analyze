package Zr;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class g {

    @D60.l
    public static final Zr.g a = new Zr.g();
    public static final int b = 0;

    @D60.l
    public final android.view.WindowManager.LayoutParams a(@D60.l android.view.View view) {
        kotlin.jvm.internal.K.p(view, "view");
        if (view.getContext() instanceof android.app.Activity) {
            android.content.Context context = view.getContext();
            kotlin.jvm.internal.K.n(context, "null cannot be cast to non-null type android.app.Activity");
            android.view.Window window = ((android.app.Activity) context).getWindow();
            if (window != null) {
                android.view.WindowManager.LayoutParams attributes = window.getAttributes();
                kotlin.jvm.internal.K.o(attributes, "getAttributes(...)");
                return attributes;
            }
        }
        android.view.WindowManager.LayoutParams layoutParams = new android.view.WindowManager.LayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        return layoutParams;
    }

    @D60.l
    public final com.bytedance.playerkit.utils.event.Event b(int i) {
        switch (i) {
        }
        return new com.bytedance.playerkit.player.event.StateIDLE();
    }

    public final void c(@D60.l android.view.View view) {
        kotlin.jvm.internal.K.p(view, "view");
        android.view.ViewParent parent = view.getParent();
        android.view.ViewGroup viewGroup = parent instanceof android.view.ViewGroup ? (android.view.ViewGroup) parent : null;
        if (viewGroup == null) {
            return;
        }
        viewGroup.removeView(view);
    }
}
