package com.mihoyo.hyperion.views.postcard.view;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nPostCardImageContentView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostCardImageContentView.kt\ncom/mihoyo/hyperion/views/postcard/view/PostCardImageContentView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,177:1\n256#2,2:178\n256#2,2:180\n256#2,2:182\n256#2,2:184\n*S KotlinDebug\n*F\n+ 1 PostCardImageContentView.kt\ncom/mihoyo/hyperion/views/postcard/view/PostCardImageContentView\n*L\n113#1:178,2\n135#1:180,2\n144#1:182,2\n149#1:184,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PostCardImageContentView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int c = 8;

    @D60.l
    public final Pj.D a;

    @D60.m
    public is.d b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[hs.f.values().length];
            try {
                iArr[hs.f.HORIZONTAL1.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[hs.f.HORIZONTAL2.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[hs.f.HORIZONTAL3.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[hs.f.VIDEO.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PostCardImageContentView(@D60.l android.content.Context context) {
        super(context);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.D dB = Pj.D.b(android.view.LayoutInflater.from(getContext()), this, true);
        kotlin.jvm.internal.K.o(dB, "inflate(...)");
        this.a = dB;
        C();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void C() {
        setLayoutParams(new android.view.ViewGroup.MarginLayoutParams(-1, -2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void E(com.mihoyo.hyperion.views.postcard.view.PostCardImageContentView postCardImageContentView, hs.f fVar, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) throws Ky.J {
        if ((i & 2) != 0) {
            function1 = null;
        }
        postCardImageContentView.D(fVar, function1);
    }

    private final void F() {
        is.d dVar = this.b;
        if (dVar != null) {
            this.a.c.setText(dVar.b());
            this.a.c.setMaxLines(dVar.c());
            this.a.c.setLineHeight(Re.P.Z(22));
        }
    }

    public final void B() {
        android.widget.LinearLayout linearLayout = this.a.b;
        kotlin.jvm.internal.K.o(linearLayout, "contentLayout");
        linearLayout.setVisibility(0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    /* JADX WARN: Multi-variable type inference failed */
    public final void D(@D60.l hs.f fVar, @D60.m kotlin.jvm.functions.Function1<? super android.widget.LinearLayout, Ky.N0> function1) throws Ky.J {
        kotlin.jvm.internal.K.p(fVar, "style");
        this.a.b.removeAllViews();
        int i = com.mihoyo.hyperion.views.postcard.view.PostCardImageContentView.a.a[fVar.ordinal()];
        if (i == 1) {
            android.widget.LinearLayout linearLayout = this.a.b;
            android.content.Context context = getContext();
            kotlin.jvm.internal.K.o(context, "getContext(...)");
            linearLayout.addView(new com.mihoyo.hyperion.views.postcard.image.CardHorizontalImage1View(context));
            return;
        }
        if (i == 2) {
            android.widget.LinearLayout linearLayout2 = this.a.b;
            android.content.Context context2 = getContext();
            kotlin.jvm.internal.K.o(context2, "getContext(...)");
            linearLayout2.addView(new com.mihoyo.hyperion.views.postcard.image.CardHorizontalImage2View(context2));
            return;
        }
        if (i == 3) {
            android.widget.LinearLayout linearLayout3 = this.a.b;
            android.content.Context context3 = getContext();
            kotlin.jvm.internal.K.o(context3, "getContext(...)");
            linearLayout3.addView(new com.mihoyo.hyperion.views.postcard.image.CardHorizontalImage3View(context3));
            return;
        }
        if (i != 4) {
            throw new Ky.J();
        }
        if (function1 != null) {
            android.widget.LinearLayout linearLayout4 = this.a.b;
            kotlin.jvm.internal.K.o(linearLayout4, "contentLayout");
            function1.invoke(linearLayout4);
        }
    }

    public final void G(@D60.l is.d dVar) {
        kotlin.jvm.functions.Function1<android.view.View, Ky.N0> function1D;
        kotlin.jvm.internal.K.p(dVar, "model");
        this.b = dVar;
        F();
        if (!dVar.e()) {
            if (!dVar.f()) {
                android.widget.LinearLayout linearLayout = this.a.b;
                kotlin.jvm.internal.K.o(linearLayout, "contentLayout");
                linearLayout.setVisibility(8);
                return;
            }
            android.widget.LinearLayout linearLayout2 = this.a.b;
            kotlin.jvm.internal.K.o(linearLayout2, "contentLayout");
            linearLayout2.setVisibility(0);
            B();
            android.view.View childAt = this.a.b.getChildAt(0);
            if (childAt == null || (function1D = dVar.d()) == null) {
                return;
            }
            function1D.invoke(childAt);
            return;
        }
        android.widget.LinearLayout linearLayout3 = this.a.b;
        kotlin.jvm.internal.K.o(linearLayout3, "contentLayout");
        linearLayout3.setVisibility(0);
        B();
        java.lang.Object childAt2 = this.a.b.getChildAt(0);
        if (childAt2 == null) {
            return;
        }
        if (childAt2 instanceof com.mihoyo.hyperion.views.postcard.image.CardHorizontalImage1View) {
            ((com.mihoyo.hyperion.views.postcard.image.CardHorizontalImage1View) childAt2).i(dVar.a().get(0));
        } else if (childAt2 instanceof com.mihoyo.hyperion.views.postcard.image.CardHorizontalImage2View) {
            ((com.mihoyo.hyperion.views.postcard.image.CardHorizontalImage2View) childAt2).C(dVar.a());
        } else if (childAt2 instanceof com.mihoyo.hyperion.views.postcard.image.CardHorizontalImage3View) {
            ((com.mihoyo.hyperion.views.postcard.image.CardHorizontalImage3View) childAt2).i(dVar.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @D60.l
    public final java.util.List<android.view.View> getImageViewList() {
        java.lang.Object childAt = this.a.b.getChildAt(0);
        return childAt instanceof com.mihoyo.hyperion.views.postcard.image.CardHorizontalImage1View ? Ny.H.s(new com.mihoyo.hyperion.views.postcard.image.CardHorizontalImage1View[]{childAt}) : childAt instanceof com.mihoyo.hyperion.views.postcard.image.CardHorizontalImage2View ? ((com.mihoyo.hyperion.views.postcard.image.CardHorizontalImage2View) childAt).getImageViewList() : childAt instanceof com.mihoyo.hyperion.views.postcard.image.CardHorizontalImage3View ? ((com.mihoyo.hyperion.views.postcard.image.CardHorizontalImage3View) childAt).getImageViewList() : new java.util.ArrayList();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PostCardImageContentView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.D dB = Pj.D.b(android.view.LayoutInflater.from(getContext()), this, true);
        kotlin.jvm.internal.K.o(dB, "inflate(...)");
        this.a = dB;
        C();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PostCardImageContentView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.D dB = Pj.D.b(android.view.LayoutInflater.from(getContext()), this, true);
        kotlin.jvm.internal.K.o(dB, "inflate(...)");
        this.a = dB;
        C();
    }
}
