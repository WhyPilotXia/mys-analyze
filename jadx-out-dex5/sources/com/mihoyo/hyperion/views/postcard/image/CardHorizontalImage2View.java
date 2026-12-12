package com.mihoyo.hyperion.views.postcard.image;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nCardHorizontalImage2View.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardHorizontalImage2View.kt\ncom/mihoyo/hyperion/views/postcard/image/CardHorizontalImage2View\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,78:1\n256#2,2:79\n256#2,2:81\n256#2,2:83\n256#2,2:85\n*S KotlinDebug\n*F\n+ 1 CardHorizontalImage2View.kt\ncom/mihoyo/hyperion/views/postcard/image/CardHorizontalImage2View\n*L\n64#1:79,2\n66#1:81,2\n72#1:83,2\n74#1:85,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CardHorizontalImage2View extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int b = 8;

    @D60.l
    public final Pj.z a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CardHorizontalImage2View(@D60.l android.content.Context context) {
        super(context);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.z zVarB = Pj.z.b(android.view.LayoutInflater.from(getContext()), this, true);
        kotlin.jvm.internal.K.o(zVarB, "inflate(...)");
        this.a = zVarB;
        B();
        B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void B() {
        setLayoutParams(new android.widget.LinearLayout.LayoutParams(-1, -2));
    }

    public final void C(@D60.l java.util.List<com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel> list) {
        kotlin.jvm.internal.K.p(list, "postCardImageViewModels");
        com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel postCardImageViewModel = (com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel) Ny.S.Z2(list, 0);
        if (postCardImageViewModel == null) {
            com.mihoyo.hyperion.views.postcard.view.MarkedImageView markedImageView = this.a.b;
            kotlin.jvm.internal.K.o(markedImageView, "postCardImageIv1");
            markedImageView.setVisibility(8);
        } else {
            com.mihoyo.hyperion.views.postcard.view.MarkedImageView markedImageView2 = this.a.b;
            kotlin.jvm.internal.K.o(markedImageView2, "postCardImageIv1");
            markedImageView2.setVisibility(0);
            this.a.b.e(postCardImageViewModel);
        }
        com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel postCardImageViewModel2 = (com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel) Ny.S.Z2(list, 1);
        if (postCardImageViewModel2 == null) {
            com.mihoyo.hyperion.views.postcard.view.MarkedImageView markedImageView3 = this.a.c;
            kotlin.jvm.internal.K.o(markedImageView3, "postCardImageIv2");
            markedImageView3.setVisibility(8);
        } else {
            com.mihoyo.hyperion.views.postcard.view.MarkedImageView markedImageView4 = this.a.c;
            kotlin.jvm.internal.K.o(markedImageView4, "postCardImageIv2");
            markedImageView4.setVisibility(0);
            this.a.c.e(postCardImageViewModel2);
        }
    }

    @D60.l
    public final java.util.List<android.view.View> getImageViewList() {
        Pj.z zVar = this.a;
        return Ny.H.s(new android.view.View[]{zVar.b, zVar.c});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CardHorizontalImage2View(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.z zVarB = Pj.z.b(android.view.LayoutInflater.from(getContext()), this, true);
        kotlin.jvm.internal.K.o(zVarB, "inflate(...)");
        this.a = zVarB;
        B();
        B();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CardHorizontalImage2View(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.z zVarB = Pj.z.b(android.view.LayoutInflater.from(getContext()), this, true);
        kotlin.jvm.internal.K.o(zVarB, "inflate(...)");
        this.a = zVarB;
        B();
        B();
    }
}
