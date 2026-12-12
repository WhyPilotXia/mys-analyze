package com.mihoyo.hyperion.views.postcard.view;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nCardImageInfoDescView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardImageInfoDescView.kt\ncom/mihoyo/hyperion/views/postcard/view/CardImageInfoDescView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,171:1\n256#2,2:172\n256#2,2:174\n256#2,2:176\n256#2,2:178\n326#2,4:180\n*S KotlinDebug\n*F\n+ 1 CardImageInfoDescView.kt\ncom/mihoyo/hyperion/views/postcard/view/CardImageInfoDescView\n*L\n124#1:172,2\n126#1:174,2\n135#1:176,2\n136#1:178,2\n149#1:180,4\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CardImageInfoDescView extends android.widget.FrameLayout {
    public static final int f = 8;

    @D60.l
    public final android.widget.TextView a;

    @D60.l
    public final android.widget.LinearLayout b;

    @D60.l
    public final com.mihoyo.hyperion.views.postcard.view.CardImageInfoDescView.SimpleMarkTextView c;

    @D60.l
    public final com.mihoyo.hyperion.views.postcard.view.CardImageInfoDescView.SimpleMarkTextView d;

    @D60.l
    public final android.widget.LinearLayout e;

    @x0.v(parameters = 1)
    @android.annotation.SuppressLint({"ViewConstructor"})
    public static final class SimpleMarkTextView extends androidx.appcompat.widget.AppCompatTextView {
        public static final int a = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SimpleMarkTextView(@D60.l android.content.Context context, @D60.l java.lang.String str) {
            super(context);
            kotlin.jvm.internal.K.p(context, "context");
            kotlin.jvm.internal.K.p(str, "desc");
            setText(str);
            setBackground(Re.S0.a.c(context, Lj.b.h.u1));
            setTextSize(2, 11.0f);
            setTextColor(Re.U0.f(this, Lj.b.f.sk));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CardImageInfoDescView(@D60.l android.content.Context context) {
        this(context, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public final void a() {
    }

    public final void b(int i, boolean z, boolean z2, boolean z3, int i2, int i3) {
        boolean z4 = true;
        if (i > 1) {
            this.a.setText(i + "张");
            this.b.setVisibility(0);
        } else {
            this.b.setVisibility(8);
        }
        if (z || (!z2 && !z3)) {
            z4 = false;
        }
        this.c.setVisibility(z ? 0 : 8);
        this.d.setVisibility(z4 ? 0 : 8);
        if (!z) {
            if (z4) {
                this.d.setText(z3 ? "宽图" : "长图");
            } else {
                this.d.setText("");
            }
        }
        try {
            android.widget.LinearLayout linearLayout = this.e;
            android.view.ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new java.lang.NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            android.view.ViewGroup.MarginLayoutParams marginLayoutParams = (android.view.ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = i2;
            marginLayoutParams.setMarginEnd(i3);
            linearLayout.setLayoutParams(marginLayoutParams);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CardImageInfoDescView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.K.p(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View, com.mihoyo.hyperion.views.postcard.view.CardImageInfoDescView$SimpleMarkTextView] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.view.View, android.widget.TextView, com.mihoyo.hyperion.views.postcard.view.CardImageInfoDescView$SimpleMarkTextView] */
    public CardImageInfoDescView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        android.widget.TextView textView = new android.widget.TextView(getContext());
        textView.setTextSize(2, 11.0f);
        textView.setTextColor(Re.U0.f(textView, Lj.b.f.sk));
        android.widget.FrameLayout.LayoutParams layoutParams = new android.widget.FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        layoutParams.leftMargin = Re.P.Z(1);
        textView.setLayoutParams(layoutParams);
        this.a = textView;
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(getContext());
        Re.S0 s0 = Re.S0.a;
        linearLayout.setBackground(s0.c(linearLayout.getContext(), Lj.b.h.w1));
        linearLayout.setOrientation(0);
        linearLayout.setPadding(Re.P.Z(4), Re.P.Z(1), Re.P.Z(4), Re.P.Z(1));
        android.widget.FrameLayout.LayoutParams layoutParams2 = new android.widget.FrameLayout.LayoutParams(-2, -2);
        layoutParams2.setMarginStart(Re.P.Z(java.lang.Float.valueOf(3.0f)));
        linearLayout.setLayoutParams(layoutParams2);
        android.widget.ImageView imageView = new android.widget.ImageView(linearLayout.getContext());
        android.widget.FrameLayout.LayoutParams layoutParams3 = new android.widget.FrameLayout.LayoutParams(Re.P.Z(12), Re.P.Z(12));
        layoutParams3.gravity = 16;
        imageView.setLayoutParams(layoutParams3);
        imageView.setImageDrawable(s0.c(imageView.getContext(), Lj.b.h.th));
        linearLayout.addView(imageView);
        linearLayout.addView(textView);
        linearLayout.setGravity(17);
        this.b = linearLayout;
        android.content.Context context2 = getContext();
        kotlin.jvm.internal.K.o(context2, "getContext(...)");
        ?? simpleMarkTextView = new com.mihoyo.hyperion.views.postcard.view.CardImageInfoDescView.SimpleMarkTextView(context2, "动图");
        this.c = simpleMarkTextView;
        android.content.Context context3 = getContext();
        kotlin.jvm.internal.K.o(context3, "getContext(...)");
        ?? simpleMarkTextView2 = new com.mihoyo.hyperion.views.postcard.view.CardImageInfoDescView.SimpleMarkTextView(context3, "长图");
        simpleMarkTextView2.setGravity(17);
        this.d = simpleMarkTextView2;
        android.widget.LinearLayout linearLayout2 = new android.widget.LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        android.widget.FrameLayout.LayoutParams layoutParams4 = new android.widget.FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 8388693;
        java.lang.Float fValueOf = java.lang.Float.valueOf(4.0f);
        layoutParams4.bottomMargin = Re.P.Z(fValueOf);
        layoutParams4.setMarginEnd(Re.P.Z(fValueOf));
        linearLayout2.setLayoutParams(layoutParams4);
        linearLayout2.addView(simpleMarkTextView);
        linearLayout2.addView(linearLayout);
        this.e = linearLayout2;
        android.widget.LinearLayout.LayoutParams layoutParams5 = new android.widget.LinearLayout.LayoutParams(-2, -2);
        simpleMarkTextView.setPadding(Re.P.Z(5), Re.P.Z(2), Re.P.Z(5), Re.P.Z(2));
        simpleMarkTextView.setLayoutParams(layoutParams5);
        android.widget.FrameLayout.LayoutParams layoutParams6 = new android.widget.FrameLayout.LayoutParams(Re.P.Z(30), Re.P.Z(16));
        layoutParams6.gravity = 8388693;
        layoutParams6.setMargins(0, 0, Re.P.Z(4), Re.P.Z(4));
        simpleMarkTextView2.setLayoutParams(layoutParams6);
        addView(simpleMarkTextView2);
        addView(linearLayout2);
        a();
    }
}
