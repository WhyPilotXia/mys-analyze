package com.mihoyo.hyperion.views.postcard.view.feedcardV3;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nCardHorizontalImage3ViewV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardHorizontalImage3ViewV3.kt\ncom/mihoyo/hyperion/views/postcard/view/feedcardV3/CardHorizontalImage3ViewV3\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,77:1\n256#2,2:78\n256#2,2:80\n256#2,2:82\n256#2,2:84\n256#2,2:86\n256#2,2:88\n*S KotlinDebug\n*F\n+ 1 CardHorizontalImage3ViewV3.kt\ncom/mihoyo/hyperion/views/postcard/view/feedcardV3/CardHorizontalImage3ViewV3\n*L\n51#1:78,2\n53#1:80,2\n59#1:82,2\n61#1:84,2\n67#1:86,2\n69#1:88,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CardHorizontalImage3ViewV3 extends com.mihoyo.hyperion.views.postcard.view.feedcardV3.MarkedImageViewV3 {
    public static final int f = 8;

    @D60.l
    public final Pj.y e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardHorizontalImage3ViewV3(@D60.l android.content.Context context) {
        super(context);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.y yVarB = Pj.y.b(android.view.LayoutInflater.from(getContext()), this, true);
        kotlin.jvm.internal.K.o(yVarB, "inflate(...)");
        this.e = yVarB;
        d();
        d();
    }

    private final void d() {
        setLayoutParams(new android.widget.LinearLayout.LayoutParams(-1, -2));
    }

    @D60.l
    public final java.util.List<android.view.View> getImageViewList() {
        Pj.y yVar = this.e;
        return Ny.H.s(new com.mihoyo.hyperion.views.postcard.view.feedcardV3.MarkedImageViewV3[]{yVar.b, yVar.c, yVar.d});
    }

    public final void i(@D60.l java.util.List<com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel> list) {
        kotlin.jvm.internal.K.p(list, "postCardImageViewModels");
        com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel postCardImageViewModel = (com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel) Ny.S.Z2(list, 0);
        if (postCardImageViewModel == null) {
            com.mihoyo.hyperion.views.postcard.view.feedcardV3.MarkedImageViewV3 markedImageViewV3 = this.e.b;
            kotlin.jvm.internal.K.o(markedImageViewV3, "cardImageIv1");
            markedImageViewV3.setVisibility(8);
        } else {
            com.mihoyo.hyperion.views.postcard.view.feedcardV3.MarkedImageViewV3 markedImageViewV32 = this.e.b;
            kotlin.jvm.internal.K.o(markedImageViewV32, "cardImageIv1");
            markedImageViewV32.setVisibility(0);
            this.e.b.e(postCardImageViewModel);
        }
        com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel postCardImageViewModel2 = (com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel) Ny.S.Z2(list, 1);
        if (postCardImageViewModel2 == null) {
            com.mihoyo.hyperion.views.postcard.view.feedcardV3.MarkedImageViewV3 markedImageViewV33 = this.e.c;
            kotlin.jvm.internal.K.o(markedImageViewV33, "cardImageIv2");
            markedImageViewV33.setVisibility(8);
        } else {
            com.mihoyo.hyperion.views.postcard.view.feedcardV3.MarkedImageViewV3 markedImageViewV34 = this.e.c;
            kotlin.jvm.internal.K.o(markedImageViewV34, "cardImageIv2");
            markedImageViewV34.setVisibility(0);
            this.e.c.e(postCardImageViewModel2);
        }
        com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel postCardImageViewModel3 = (com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel) Ny.S.Z2(list, 2);
        if (postCardImageViewModel3 == null) {
            com.mihoyo.hyperion.views.postcard.view.feedcardV3.MarkedImageViewV3 markedImageViewV35 = this.e.d;
            kotlin.jvm.internal.K.o(markedImageViewV35, "cardImageIv3");
            markedImageViewV35.setVisibility(8);
        } else {
            com.mihoyo.hyperion.views.postcard.view.feedcardV3.MarkedImageViewV3 markedImageViewV36 = this.e.d;
            kotlin.jvm.internal.K.o(markedImageViewV36, "cardImageIv3");
            markedImageViewV36.setVisibility(0);
            this.e.d.e(postCardImageViewModel3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardHorizontalImage3ViewV3(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.y yVarB = Pj.y.b(android.view.LayoutInflater.from(getContext()), this, true);
        kotlin.jvm.internal.K.o(yVarB, "inflate(...)");
        this.e = yVarB;
        d();
        d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardHorizontalImage3ViewV3(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.y yVarB = Pj.y.b(android.view.LayoutInflater.from(getContext()), this, true);
        kotlin.jvm.internal.K.o(yVarB, "inflate(...)");
        this.e = yVarB;
        d();
        d();
    }
}
