package com.mihoyo.hyperion.views.postcard.view.feedcardV3;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nCardHorizontalImage2ViewV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardHorizontalImage2ViewV3.kt\ncom/mihoyo/hyperion/views/postcard/view/feedcardV3/CardHorizontalImage2ViewV3\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,74:1\n256#2,2:75\n256#2,2:77\n256#2,2:79\n256#2,2:81\n*S KotlinDebug\n*F\n+ 1 CardHorizontalImage2ViewV3.kt\ncom/mihoyo/hyperion/views/postcard/view/feedcardV3/CardHorizontalImage2ViewV3\n*L\n60#1:75,2\n62#1:77,2\n68#1:79,2\n70#1:81,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CardHorizontalImage2ViewV3 extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int b = 8;

    @D60.l
    public final Pj.x a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CardHorizontalImage2ViewV3(@D60.l android.content.Context context) {
        super(context);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.x xVarB = Pj.x.b(android.view.LayoutInflater.from(getContext()), this, true);
        kotlin.jvm.internal.K.o(xVarB, "inflate(...)");
        this.a = xVarB;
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
            com.mihoyo.hyperion.views.postcard.view.feedcardV3.MarkedImageViewV3 markedImageViewV3 = this.a.b;
            kotlin.jvm.internal.K.o(markedImageViewV3, "postCardImageIv1");
            markedImageViewV3.setVisibility(8);
        } else {
            com.mihoyo.hyperion.views.postcard.view.feedcardV3.MarkedImageViewV3 markedImageViewV32 = this.a.b;
            kotlin.jvm.internal.K.o(markedImageViewV32, "postCardImageIv1");
            markedImageViewV32.setVisibility(0);
            this.a.b.e(postCardImageViewModel);
        }
        com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel postCardImageViewModel2 = (com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel) Ny.S.Z2(list, 1);
        if (postCardImageViewModel2 == null) {
            com.mihoyo.hyperion.views.postcard.view.feedcardV3.MarkedImageViewV3 markedImageViewV33 = this.a.c;
            kotlin.jvm.internal.K.o(markedImageViewV33, "postCardImageIv2");
            markedImageViewV33.setVisibility(8);
        } else {
            com.mihoyo.hyperion.views.postcard.view.feedcardV3.MarkedImageViewV3 markedImageViewV34 = this.a.c;
            kotlin.jvm.internal.K.o(markedImageViewV34, "postCardImageIv2");
            markedImageViewV34.setVisibility(0);
            this.a.c.e(postCardImageViewModel2);
        }
    }

    @D60.l
    public final java.util.List<android.view.View> getImageViewList() {
        Pj.x xVar = this.a;
        return Ny.H.s(new android.view.View[]{xVar.b, xVar.c});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CardHorizontalImage2ViewV3(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.x xVarB = Pj.x.b(android.view.LayoutInflater.from(getContext()), this, true);
        kotlin.jvm.internal.K.o(xVarB, "inflate(...)");
        this.a = xVarB;
        B();
        B();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CardHorizontalImage2ViewV3(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.x xVarB = Pj.x.b(android.view.LayoutInflater.from(getContext()), this, true);
        kotlin.jvm.internal.K.o(xVarB, "inflate(...)");
        this.a = xVarB;
        B();
        B();
    }
}
