package com.mihoyo.hyperion.views.postcard.view.feedcardV3;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nMarkedImageViewV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkedImageViewV3.kt\ncom/mihoyo/hyperion/views/postcard/view/feedcardV3/MarkedImageViewV3\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,151:1\n256#2,2:152\n256#2,2:154\n*S KotlinDebug\n*F\n+ 1 MarkedImageViewV3.kt\ncom/mihoyo/hyperion/views/postcard/view/feedcardV3/MarkedImageViewV3\n*L\n65#1:152,2\n68#1:154,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class MarkedImageViewV3 extends android.widget.FrameLayout {
    public static final int d = 8;

    @D60.l
    public java.lang.String a;

    @D60.l
    public final com.mihoyo.commlib.image.MiHoYoImageView b;

    @D60.l
    public final com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardImageInfoDescViewV3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkedImageViewV3(@D60.l android.content.Context context) {
        super(context);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = "";
        android.content.Context context2 = getContext();
        kotlin.jvm.internal.K.o(context2, "getContext(...)");
        com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageView = new com.mihoyo.commlib.image.MiHoYoImageView(context2);
        miHoYoImageView.setLayoutParams(new android.widget.FrameLayout.LayoutParams(-2, -2));
        miHoYoImageView.setBoundWidth(2);
        miHoYoImageView.setBoundColor(Re.U0.f(miHoYoImageView, Lj.b.f.o1));
        this.b = miHoYoImageView;
        android.content.Context context3 = getContext();
        kotlin.jvm.internal.K.o(context3, "getContext(...)");
        com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardImageInfoDescViewV3 cardImageInfoDescViewV3 = new com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardImageInfoDescViewV3(context3);
        android.widget.FrameLayout.LayoutParams layoutParams = new android.widget.FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        cardImageInfoDescViewV3.setLayoutParams(layoutParams);
        this.c = cardImageInfoDescViewV3;
        d();
    }

    private final void d() {
        addView(this.b);
        addView(this.c);
    }

    public static final Ky.N0 f(com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel postCardImageViewModel) {
        postCardImageViewModel.getImageClickCallback().invoke();
        return Ky.N0.a;
    }

    public static final Ky.N0 g(com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel postCardImageViewModel) {
        postCardImageViewModel.getImageClickCallback().invoke();
        return Ky.N0.a;
    }

    public static final Ky.N0 h(com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel postCardImageViewModel, java.lang.String str, java.lang.Object obj) {
        postCardImageViewModel.getImageLoadFinishCallback().invoke(str);
        return Ky.N0.a;
    }

    public final void e(@D60.l final com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel postCardImageViewModel) {
        kotlin.jvm.internal.K.p(postCardImageViewModel, "postCardImageViewModel");
        if (postCardImageViewModel.getImage().getUrl().length() == 0) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        this.a = postCardImageViewModel.getImage().getUrl();
        android.view.ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = postCardImageViewModel.getHeight();
            layoutParams.width = postCardImageViewModel.getWidth();
        }
        this.b.setLayoutParams(new android.widget.FrameLayout.LayoutParams(postCardImageViewModel.getWidth(), postCardImageViewModel.getHeight()));
        if (postCardImageViewModel.getScaleType() == android.widget.ImageView.ScaleType.MATRIX) {
            this.b.j(true, android.widget.ImageView.ScaleType.CENTER_CROP);
        } else {
            this.b.j(false, android.widget.ImageView.ScaleType.CENTER_CROP);
        }
        if (Ie.q.a.e()) {
            Re.P.o0(this, new kotlin.jvm.functions.Function0() { // from class: js.c
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.views.postcard.view.feedcardV3.MarkedImageViewV3.g(postCardImageViewModel);
                }
            });
            new Ie.p.a(this.b, this.a, new Ie.p.a.a.e(postCardImageViewModel.getWidth(), postCardImageViewModel.getHeight(), postCardImageViewModel.getImage().getWidth(), postCardImageViewModel.getImage().getHeight())).v(Re.S0.a.c(getContext(), Lj.b.f.E2)).e(tc.b.PREFER_RGB_565).p(new kotlin.jvm.functions.Function2() { // from class: js.d
                public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                    return com.mihoyo.hyperion.views.postcard.view.feedcardV3.MarkedImageViewV3.h(postCardImageViewModel, (java.lang.String) obj, obj2);
                }
            }).y(postCardImageViewModel.getLeftTopRadius(), postCardImageViewModel.getRightTopRadius(), postCardImageViewModel.getLeftBottomRadius(), postCardImageViewModel.getRightBottomRadius()).D(postCardImageViewModel.getTrackPageName()).E(postCardImageViewModel.getTrackPageTag()).r(postCardImageViewModel.getMetricsId()).c(false).f();
        } else {
            Re.P.o0(this, new kotlin.jvm.functions.Function0() { // from class: js.b
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.views.postcard.view.feedcardV3.MarkedImageViewV3.f(postCardImageViewModel);
                }
            });
            Ge.n.a.t(getContext(), this.b, this.a, postCardImageViewModel.getLeftTopRadius(), postCardImageViewModel.getRightTopRadius(), postCardImageViewModel.getRightBottomRadius(), postCardImageViewModel.getLeftBottomRadius(), postCardImageViewModel.getTrackPageName(), postCardImageViewModel.getTrackPageTag(), postCardImageViewModel.getMetricsId());
        }
        if (postCardImageViewModel.getImageCount() > 0) {
            this.c.a(postCardImageViewModel.getImageCount(), (60 & 2) != 0 ? false : false, (60 & 4) != 0 ? false : false, (60 & 8) == 0 ? false : false, (60 & 16) != 0 ? Re.P.Z(java.lang.Float.valueOf(4.0f)) : 0, (60 & 32) != 0 ? Re.P.Z(java.lang.Float.valueOf(4.0f)) : 0);
        } else {
            this.c.a(postCardImageViewModel.getImageCount(), (60 & 2) != 0 ? false : postCardImageViewModel.isDynamicImage(), (60 & 4) != 0 ? false : false, (60 & 8) == 0 ? false : false, (60 & 16) != 0 ? Re.P.Z(java.lang.Float.valueOf(4.0f)) : 0, (60 & 32) != 0 ? Re.P.Z(java.lang.Float.valueOf(4.0f)) : 0);
        }
    }

    @D60.l
    public final java.lang.String getZipImageUrl() {
        return this.a;
    }

    public final void setZipImageUrl(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.a = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkedImageViewV3(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = "";
        android.content.Context context2 = getContext();
        kotlin.jvm.internal.K.o(context2, "getContext(...)");
        com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageView = new com.mihoyo.commlib.image.MiHoYoImageView(context2);
        miHoYoImageView.setLayoutParams(new android.widget.FrameLayout.LayoutParams(-2, -2));
        miHoYoImageView.setBoundWidth(2);
        miHoYoImageView.setBoundColor(Re.U0.f(miHoYoImageView, Lj.b.f.o1));
        this.b = miHoYoImageView;
        android.content.Context context3 = getContext();
        kotlin.jvm.internal.K.o(context3, "getContext(...)");
        com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardImageInfoDescViewV3 cardImageInfoDescViewV3 = new com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardImageInfoDescViewV3(context3);
        android.widget.FrameLayout.LayoutParams layoutParams = new android.widget.FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        cardImageInfoDescViewV3.setLayoutParams(layoutParams);
        this.c = cardImageInfoDescViewV3;
        d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkedImageViewV3(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = "";
        android.content.Context context2 = getContext();
        kotlin.jvm.internal.K.o(context2, "getContext(...)");
        com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageView = new com.mihoyo.commlib.image.MiHoYoImageView(context2);
        miHoYoImageView.setLayoutParams(new android.widget.FrameLayout.LayoutParams(-2, -2));
        miHoYoImageView.setBoundWidth(2);
        miHoYoImageView.setBoundColor(Re.U0.f(miHoYoImageView, Lj.b.f.o1));
        this.b = miHoYoImageView;
        android.content.Context context3 = getContext();
        kotlin.jvm.internal.K.o(context3, "getContext(...)");
        com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardImageInfoDescViewV3 cardImageInfoDescViewV3 = new com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardImageInfoDescViewV3(context3);
        android.widget.FrameLayout.LayoutParams layoutParams = new android.widget.FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        cardImageInfoDescViewV3.setLayoutParams(layoutParams);
        this.c = cardImageInfoDescViewV3;
        d();
    }
}
