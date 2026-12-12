package com.mihoyo.hyperion.views.postcard.image;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nCardHorizontalImage3View.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardHorizontalImage3View.kt\ncom/mihoyo/hyperion/views/postcard/image/CardHorizontalImage3View\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,80:1\n256#2,2:81\n256#2,2:83\n256#2,2:85\n256#2,2:87\n256#2,2:89\n256#2,2:91\n*S KotlinDebug\n*F\n+ 1 CardHorizontalImage3View.kt\ncom/mihoyo/hyperion/views/postcard/image/CardHorizontalImage3View\n*L\n54#1:81,2\n56#1:83,2\n62#1:85,2\n64#1:87,2\n70#1:89,2\n72#1:91,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CardHorizontalImage3View extends com.mihoyo.hyperion.views.postcard.view.MarkedImageView {
    public static final int f = 8;

    @D60.l
    public final Pj.A e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardHorizontalImage3View(@D60.l android.content.Context context) {
        super(context);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.A aB = Pj.A.b(android.view.LayoutInflater.from(getContext()), this, true);
        kotlin.jvm.internal.K.o(aB, "inflate(...)");
        this.e = aB;
        d();
        d();
    }

    private final void d() {
        setLayoutParams(new android.widget.LinearLayout.LayoutParams(-1, -2));
    }

    @D60.l
    public final java.util.List<android.view.View> getImageViewList() {
        Pj.A a = this.e;
        return Ny.H.s(new com.mihoyo.hyperion.views.postcard.view.MarkedImageView[]{a.b, a.c, a.d});
    }

    public final void i(@D60.l java.util.List<com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel> list) {
        kotlin.jvm.internal.K.p(list, "postCardImageViewModels");
        com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel postCardImageViewModel = (com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel) Ny.S.Z2(list, 0);
        if (postCardImageViewModel == null) {
            com.mihoyo.hyperion.views.postcard.view.MarkedImageView markedImageView = this.e.b;
            kotlin.jvm.internal.K.o(markedImageView, "cardImageIv1");
            markedImageView.setVisibility(8);
        } else {
            com.mihoyo.hyperion.views.postcard.view.MarkedImageView markedImageView2 = this.e.b;
            kotlin.jvm.internal.K.o(markedImageView2, "cardImageIv1");
            markedImageView2.setVisibility(0);
            this.e.b.e(postCardImageViewModel);
        }
        com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel postCardImageViewModel2 = (com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel) Ny.S.Z2(list, 1);
        if (postCardImageViewModel2 == null) {
            com.mihoyo.hyperion.views.postcard.view.MarkedImageView markedImageView3 = this.e.c;
            kotlin.jvm.internal.K.o(markedImageView3, "cardImageIv2");
            markedImageView3.setVisibility(8);
        } else {
            com.mihoyo.hyperion.views.postcard.view.MarkedImageView markedImageView4 = this.e.c;
            kotlin.jvm.internal.K.o(markedImageView4, "cardImageIv2");
            markedImageView4.setVisibility(0);
            this.e.c.e(postCardImageViewModel2);
        }
        com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel postCardImageViewModel3 = (com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel) Ny.S.Z2(list, 2);
        if (postCardImageViewModel3 == null) {
            com.mihoyo.hyperion.views.postcard.view.MarkedImageView markedImageView5 = this.e.d;
            kotlin.jvm.internal.K.o(markedImageView5, "cardImageIv3");
            markedImageView5.setVisibility(8);
        } else {
            com.mihoyo.hyperion.views.postcard.view.MarkedImageView markedImageView6 = this.e.d;
            kotlin.jvm.internal.K.o(markedImageView6, "cardImageIv3");
            markedImageView6.setVisibility(0);
            this.e.d.e(postCardImageViewModel3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardHorizontalImage3View(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.A aB = Pj.A.b(android.view.LayoutInflater.from(getContext()), this, true);
        kotlin.jvm.internal.K.o(aB, "inflate(...)");
        this.e = aB;
        d();
        d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardHorizontalImage3View(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.A aB = Pj.A.b(android.view.LayoutInflater.from(getContext()), this, true);
        kotlin.jvm.internal.K.o(aB, "inflate(...)");
        this.e = aB;
        d();
        d();
    }
}
