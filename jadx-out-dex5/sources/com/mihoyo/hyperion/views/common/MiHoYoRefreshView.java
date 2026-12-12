package com.mihoyo.hyperion.views.common;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MiHoYoRefreshView extends android.widget.FrameLayout {

    @D60.l
    public static final com.mihoyo.hyperion.views.common.MiHoYoRefreshView.a e = new com.mihoyo.hyperion.views.common.MiHoYoRefreshView.a(null);
    public static final int f = 8;
    public static final int g = 180;
    public static final int h = 180;
    public final java.lang.String a;
    public final long b;

    @D60.l
    public final android.widget.ImageView c;
    public final android.animation.ObjectAnimator d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public static final class b extends com.bumptech.glide.request.target.n<android.graphics.drawable.Drawable> {
        public final /* synthetic */ android.widget.ImageView a;

        public b(android.widget.ImageView imageView) {
            this.a = imageView;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResourceReady(android.graphics.drawable.Drawable drawable, Nc.f<? super android.graphics.drawable.Drawable> fVar) {
            kotlin.jvm.internal.K.p(drawable, "resource");
            this.a.setImageDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MiHoYoRefreshView(@D60.l android.content.Context context) {
        super(context);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = com.mihoyo.hyperion.views.common.MiHoYoRefreshView.class.getSimpleName();
        this.b = 1000L;
        android.widget.ImageView imageView = new android.widget.ImageView(context);
        imageView.setLayoutParams(new android.widget.FrameLayout.LayoutParams(180, 180));
        if (context instanceof android.app.Activity) {
            android.app.Activity activity = (android.app.Activity) context;
            if (!activity.isDestroyed() && !activity.isFinishing()) {
                imageView.setLayerType(1, new android.graphics.Paint());
                Mc.i iVarR = new Mc.i().C(tc.b.PREFER_ARGB_8888).G0(true).r(vc.j.d);
                kotlin.jvm.internal.K.o(iVarR, "diskCacheStrategy(...)");
                Mc.i iVar = iVarR;
                if (!imageView.isInEditMode()) {
                    Ge.e.k(imageView).h0(java.lang.Integer.valueOf(Lj.b.h.Ek)).K1(iVar).i1(new com.mihoyo.hyperion.views.common.MiHoYoRefreshView.b(imageView));
                }
            }
        }
        this.c = imageView;
        android.animation.ObjectAnimator objectAnimatorOfFloat = android.animation.ObjectAnimator.ofFloat(imageView, "rotation", 0.0f, 360.0f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatCount(2000);
        objectAnimatorOfFloat.setInterpolator(new android.view.animation.LinearInterpolator());
        this.d = objectAnimatorOfFloat;
        addView(imageView);
    }

    public final void a() {
        Hc.c drawable = this.c.getDrawable();
        Hc.c cVar = drawable instanceof Hc.c ? drawable : null;
        if (cVar == null || cVar.isRunning()) {
            return;
        }
        cVar.start();
    }

    public final void b() {
        a();
    }

    public final void c() {
        Hc.c drawable = this.c.getDrawable();
        Hc.c cVar = drawable instanceof Hc.c ? drawable : null;
        if (cVar != null) {
            cVar.stop();
        }
    }

    public final void setPercent(float f2) {
        a();
        float f3 = (f2 * 0.5f) + 0.5f;
        this.c.setScaleX(f3);
        this.c.setScaleY(f3);
    }
}
