package com.mihoyo.hyperion.views.postcard.view;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class VillaAvatarIconView extends android.widget.FrameLayout {
    public static final int c = 8;

    @D60.l
    public final com.mihoyo.sora.widget.vector.ClipLayout a;

    @D60.l
    public final android.widget.ImageView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VillaAvatarIconView(@D60.l android.content.Context context) {
        super(context);
        kotlin.jvm.internal.K.p(context, "context");
        com.mihoyo.sora.widget.vector.ClipLayout clipLayout = new com.mihoyo.sora.widget.vector.ClipLayout(context);
        this.a = clipLayout;
        android.widget.ImageView imageView = new android.widget.ImageView(context);
        this.b = imageView;
        attachViewToParent(clipLayout, 0, new android.widget.FrameLayout.LayoutParams(-1, -1));
        clipLayout.addView(imageView, new android.widget.FrameLayout.LayoutParams(-1, -1));
        a();
    }

    public final void a() {
        this.a.setStrokeWidth(Re.P.Z(1));
        this.a.setStrokeColor(yi.j.A(getContext(), yi.o.e.P0));
        this.a.setPercentageRadius(0.5f);
    }

    @D60.l
    public final android.widget.ImageView getIconView() {
        return this.b;
    }
}
