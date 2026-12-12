package com.mihoyo.hyperion.views.postcard.view.feedcardV3;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nPostCardImageContentViewV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostCardImageContentViewV3.kt\ncom/mihoyo/hyperion/views/postcard/view/feedcardV3/PostCardImageContentViewV3\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,256:1\n256#2,2:257\n256#2,2:259\n256#2,2:261\n256#2,2:263\n256#2,2:265\n256#2,2:267\n256#2,2:269\n256#2,2:271\n*S KotlinDebug\n*F\n+ 1 PostCardImageContentViewV3.kt\ncom/mihoyo/hyperion/views/postcard/view/feedcardV3/PostCardImageContentViewV3\n*L\n113#1:257,2\n135#1:259,2\n144#1:261,2\n151#1:263,2\n172#1:265,2\n182#1:267,2\n195#1:269,2\n197#1:271,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PostCardImageContentViewV3 extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int c = 8;

    @D60.l
    public final Pj.E a;

    @D60.m
    public js.C1065e b;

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
    public PostCardImageContentViewV3(@D60.l android.content.Context context) {
        super(context);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.E eB = Pj.E.b(android.view.LayoutInflater.from(getContext()), this, true);
        kotlin.jvm.internal.K.o(eB, "inflate(...)");
        this.a = eB;
        C();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void C() {
        setLayoutParams(new android.view.ViewGroup.MarginLayoutParams(-1, -2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void E(com.mihoyo.hyperion.views.postcard.view.feedcardV3.PostCardImageContentViewV3 postCardImageContentViewV3, hs.f fVar, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) throws Ky.J {
        if ((i & 2) != 0) {
            function1 = null;
        }
        postCardImageContentViewV3.D(fVar, function1);
    }

    private final void F() {
        android.graphics.Typeface typefaceDefaultFromStyle;
        js.C1065e c1065e = this.b;
        if (c1065e != null) {
            android.text.SpannableStringBuilder spannableStringBuilderM = c1065e.a().m();
            android.text.SpannableStringBuilder spannableStringBuilderI = c1065e.a().i();
            try {
                if (JA.P.O3(spannableStringBuilderM)) {
                    androidx.appcompat.widget.AppCompatTextView appCompatTextView = this.a.d;
                    kotlin.jvm.internal.K.o(appCompatTextView, "mPostCardTvTitle");
                    appCompatTextView.setVisibility(8);
                    android.view.ViewGroup.LayoutParams layoutParams = this.a.c.getLayoutParams();
                    kotlin.jvm.internal.K.n(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    android.view.ViewGroup.MarginLayoutParams marginLayoutParams = (android.view.ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.topMargin = Re.P.Z(0);
                    this.a.c.setLayoutParams(marginLayoutParams);
                } else {
                    androidx.appcompat.widget.AppCompatTextView appCompatTextView2 = this.a.d;
                    kotlin.jvm.internal.K.o(appCompatTextView2, "mPostCardTvTitle");
                    appCompatTextView2.setVisibility(0);
                    this.a.d.setText(spannableStringBuilderM);
                    android.view.ViewGroup.LayoutParams layoutParams2 = this.a.c.getLayoutParams();
                    kotlin.jvm.internal.K.n(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    android.view.ViewGroup.MarginLayoutParams marginLayoutParams2 = (android.view.ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams2.topMargin = Re.P.Z(2);
                    this.a.c.setLayoutParams(marginLayoutParams2);
                }
            } catch (java.lang.Throwable unused) {
            }
            if (JA.P.O3(spannableStringBuilderI)) {
                androidx.appcompat.widget.AppCompatTextView appCompatTextView3 = this.a.c;
                kotlin.jvm.internal.K.o(appCompatTextView3, "mPostCardTvContent");
                appCompatTextView3.setVisibility(8);
            } else {
                androidx.appcompat.widget.AppCompatTextView appCompatTextView4 = this.a.c;
                kotlin.jvm.internal.K.o(appCompatTextView4, "mPostCardTvContent");
                appCompatTextView4.setVisibility(0);
                this.a.c.setText(spannableStringBuilderI);
            }
            this.a.c.setMaxLines(c1065e.a().k());
            androidx.appcompat.widget.AppCompatTextView appCompatTextView5 = this.a.d;
            if (c1065e.a().l()) {
                this.a.d.setTextSize(15.0f);
                typefaceDefaultFromStyle = android.graphics.Typeface.defaultFromStyle(1);
            } else {
                this.a.d.setTextSize(14.0f);
                typefaceDefaultFromStyle = android.graphics.Typeface.defaultFromStyle(0);
            }
            appCompatTextView5.setTypeface(typefaceDefaultFromStyle);
            this.a.d.setTextColor(c1065e.a().n());
            this.a.c.setTextColor(c1065e.a().j());
            if (c1065e.a().l()) {
                androidx.core.widget.q.A(this.a.d, Re.P.f0(21));
                androidx.core.widget.q.A(this.a.c, Re.P.f0(21));
            } else {
                androidx.core.widget.q.A(this.a.d, Re.P.f0(22));
                androidx.core.widget.q.A(this.a.c, Re.P.f0(22));
            }
        }
    }

    public final void B(js.C1065e c1065e) {
        try {
            android.widget.LinearLayout linearLayout = this.a.b;
            kotlin.jvm.internal.K.o(linearLayout, "contentLayout");
            linearLayout.setVisibility(0);
            if (JA.P.O3(c1065e.a().m()) && JA.P.O3(c1065e.a().i())) {
                android.view.ViewGroup.LayoutParams layoutParams = this.a.b.getLayoutParams();
                kotlin.jvm.internal.K.n(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                android.view.ViewGroup.MarginLayoutParams marginLayoutParams = (android.view.ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = Re.P.Z(0);
                this.a.b.setLayoutParams(marginLayoutParams);
            } else {
                android.view.ViewGroup.LayoutParams layoutParams2 = this.a.b.getLayoutParams();
                kotlin.jvm.internal.K.n(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                android.view.ViewGroup.MarginLayoutParams marginLayoutParams2 = (android.view.ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.topMargin = Re.P.Z(8);
                this.a.b.setLayoutParams(marginLayoutParams2);
            }
        } catch (java.lang.Throwable unused) {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    /* JADX WARN: Multi-variable type inference failed */
    public final void D(@D60.l hs.f fVar, @D60.m kotlin.jvm.functions.Function1<? super android.widget.LinearLayout, Ky.N0> function1) throws Ky.J {
        kotlin.jvm.internal.K.p(fVar, "style");
        this.a.b.removeAllViews();
        int i = com.mihoyo.hyperion.views.postcard.view.feedcardV3.PostCardImageContentViewV3.a.a[fVar.ordinal()];
        if (i == 1) {
            android.widget.LinearLayout linearLayout = this.a.b;
            android.content.Context context = getContext();
            kotlin.jvm.internal.K.o(context, "getContext(...)");
            linearLayout.addView(new com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardHorizontalImage1ViewV3(context));
            return;
        }
        if (i == 2) {
            android.widget.LinearLayout linearLayout2 = this.a.b;
            android.content.Context context2 = getContext();
            kotlin.jvm.internal.K.o(context2, "getContext(...)");
            linearLayout2.addView(new com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardHorizontalImage2ViewV3(context2));
            return;
        }
        if (i == 3) {
            android.widget.LinearLayout linearLayout3 = this.a.b;
            android.content.Context context3 = getContext();
            kotlin.jvm.internal.K.o(context3, "getContext(...)");
            linearLayout3.addView(new com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardHorizontalImage3ViewV3(context3));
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

    public final void G(@D60.l js.C1065e c1065e) {
        kotlin.jvm.functions.Function1<android.view.View, Ky.N0> function1C;
        kotlin.jvm.internal.K.p(c1065e, "model");
        this.b = c1065e;
        F();
        if (!c1065e.d()) {
            if (!c1065e.e()) {
                android.widget.LinearLayout linearLayout = this.a.b;
                kotlin.jvm.internal.K.o(linearLayout, "contentLayout");
                linearLayout.setVisibility(8);
                return;
            }
            android.widget.LinearLayout linearLayout2 = this.a.b;
            kotlin.jvm.internal.K.o(linearLayout2, "contentLayout");
            linearLayout2.setVisibility(0);
            B(c1065e);
            android.view.View childAt = this.a.b.getChildAt(0);
            if (childAt == null || (function1C = c1065e.c()) == null) {
                return;
            }
            function1C.invoke(childAt);
            return;
        }
        android.widget.LinearLayout linearLayout3 = this.a.b;
        kotlin.jvm.internal.K.o(linearLayout3, "contentLayout");
        linearLayout3.setVisibility(0);
        B(c1065e);
        java.lang.Object childAt2 = this.a.b.getChildAt(0);
        if (childAt2 == null) {
            return;
        }
        if (childAt2 instanceof com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardHorizontalImage1ViewV3) {
            ((com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardHorizontalImage1ViewV3) childAt2).i(c1065e.b().get(0));
        } else if (childAt2 instanceof com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardHorizontalImage2ViewV3) {
            ((com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardHorizontalImage2ViewV3) childAt2).C(c1065e.b());
        } else if (childAt2 instanceof com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardHorizontalImage3ViewV3) {
            ((com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardHorizontalImage3ViewV3) childAt2).i(c1065e.b());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @D60.l
    public final java.util.List<android.view.View> getImageViewList() {
        java.lang.Object childAt = this.a.b.getChildAt(0);
        return childAt instanceof com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardHorizontalImage1ViewV3 ? Ny.H.s(new com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardHorizontalImage1ViewV3[]{childAt}) : childAt instanceof com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardHorizontalImage2ViewV3 ? ((com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardHorizontalImage2ViewV3) childAt).getImageViewList() : childAt instanceof com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardHorizontalImage3ViewV3 ? ((com.mihoyo.hyperion.views.postcard.view.feedcardV3.CardHorizontalImage3ViewV3) childAt).getImageViewList() : new java.util.ArrayList();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PostCardImageContentViewV3(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.E eB = Pj.E.b(android.view.LayoutInflater.from(getContext()), this, true);
        kotlin.jvm.internal.K.o(eB, "inflate(...)");
        this.a = eB;
        C();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PostCardImageContentViewV3(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.E eB = Pj.E.b(android.view.LayoutInflater.from(getContext()), this, true);
        kotlin.jvm.internal.K.o(eB, "inflate(...)");
        this.a = eB;
        C();
    }
}
