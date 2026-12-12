package com.mihoyo.hyperion.views;

@x0.v(parameters = 1)
@kotlin.jvm.internal.r0({"SMAP\nPostEditView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostEditView.kt\ncom/mihoyo/hyperion/views/PostEditView\n+ 2 ViewPostEdit.kt\nkotlinx/android/synthetic/main/view_post_edit/view/ViewPostEditKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,263:1\n8#2:264\n8#2:265\n8#2:266\n11#2:267\n11#2:268\n11#2:269\n11#2:270\n14#2:271\n14#2:272\n20#2:273\n20#2:274\n20#2:275\n11#2:276\n23#2:277\n14#2:278\n11#2:279\n14#2:280\n14#2:281\n11#2:282\n11#2:283\n11#2:284\n17#2:285\n17#2:286\n17#2:287\n11#2:290\n11#2:291\n11#2:292\n11#2:293\n11#2:294\n20#2:295\n20#2:296\n11#2:297\n11#2:298\n11#2:299\n17#2:300\n11#2:301\n11#2:302\n11#2:303\n11#2:304\n11#2:305\n11#2:306\n20#2:307\n20#2:308\n17#2:309\n11#2:310\n11#2:311\n256#3,2:288\n*S KotlinDebug\n*F\n+ 1 PostEditView.kt\ncom/mihoyo/hyperion/views/PostEditView\n*L\n45#1:264\n46#1:265\n48#1:266\n53#1:267\n59#1:268\n63#1:269\n67#1:270\n71#1:271\n72#1:272\n76#1:273\n77#1:274\n81#1:275\n85#1:276\n89#1:277\n93#1:278\n97#1:279\n101#1:280\n102#1:281\n109#1:282\n110#1:283\n117#1:284\n121#1:285\n129#1:286\n126#1:287\n138#1:290\n139#1:291\n140#1:292\n143#1:293\n149#1:294\n158#1:295\n163#1:296\n165#1:297\n169#1:298\n171#1:299\n176#1:300\n183#1:301\n184#1:302\n190#1:303\n191#1:304\n194#1:305\n195#1:306\n199#1:307\n209#1:308\n214#1:309\n232#1:310\n233#1:311\n126#1:288,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PostEditView extends android.widget.FrameLayout {
    public static final int a = 0;

    public static final class a extends android.text.InputFilter.LengthFilter {
        public a(int i) {
            super(i);
        }
    }

    @kotlin.jvm.internal.r0({"SMAP\nPostEditView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostEditView.kt\ncom/mihoyo/hyperion/views/PostEditView$setEtMaxCount$2\n+ 2 ViewPostEdit.kt\nkotlinx/android/synthetic/main/view_post_edit/view/ViewPostEditKt\n*L\n1#1,263:1\n20#2:264\n11#2:265\n11#2:266\n11#2:267\n11#2:268\n*S KotlinDebug\n*F\n+ 1 PostEditView.kt\ncom/mihoyo/hyperion/views/PostEditView$setEtMaxCount$2\n*L\n241#1:264\n242#1:265\n243#1:266\n248#1:267\n249#1:268\n*E\n"})
    public static final class b implements android.text.TextWatcher {
        public java.lang.CharSequence a;
        public int b;
        public int c;
        public final /* synthetic */ int e;

        public b(int i) {
            this.e = i;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(android.text.Editable editable) {
            int length = editable != null ? editable.length() : 0;
            ((android.widget.TextView) cu.l.a(com.mihoyo.hyperion.views.PostEditView.this, wn.m.j.Bg, android.widget.TextView.class)).setText(length + K50.c.r + this.e);
            this.b = cu.l.a(com.mihoyo.hyperion.views.PostEditView.this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).getSelectionStart();
            this.c = cu.l.a(com.mihoyo.hyperion.views.PostEditView.this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).getSelectionEnd();
            java.lang.CharSequence charSequence = this.a;
            if ((charSequence != null ? charSequence.length() : 0) > this.e) {
                if (editable != null) {
                    editable.delete(this.b - 1, this.c);
                }
                int i = this.c;
                cu.l.a(com.mihoyo.hyperion.views.PostEditView.this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setText(editable);
                cu.l.a(com.mihoyo.hyperion.views.PostEditView.this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setSelection(i);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(java.lang.CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(java.lang.CharSequence charSequence, int i, int i2, int i3) {
            this.a = charSequence;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostEditView(@D60.l android.content.Context context) {
        this(context, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public static /* synthetic */ void c(com.mihoyo.hyperion.views.PostEditView postEditView, int i, boolean z, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        postEditView.b(i, z);
    }

    public final void a(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.view.LayoutInflater.from(context).inflate(wn.m.m.F5, this);
    }

    public final void b(int i, boolean z) {
        if (i == 0) {
            cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setSingleLine(true);
            cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setMaxLines(1);
            cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setGravity(16);
            return;
        }
        if (i == 1) {
            android.view.ViewGroup.LayoutParams layoutParams = cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).getLayoutParams();
            kotlin.jvm.internal.K.n(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            android.widget.RelativeLayout.LayoutParams layoutParams2 = (android.widget.RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.height = Re.P.Z(90);
            layoutParams2.topMargin = Re.P.Z(10);
            layoutParams2.setMarginEnd(Re.P.Z(0));
            layoutParams2.bottomMargin = Re.P.Z(35);
            cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setLayoutParams(layoutParams2);
            android.view.ViewGroup.LayoutParams layoutParams3 = ((android.widget.TextView) cu.l.a(this, wn.m.j.Bg, android.widget.TextView.class)).getLayoutParams();
            kotlin.jvm.internal.K.n(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            android.widget.RelativeLayout.LayoutParams layoutParams4 = (android.widget.RelativeLayout.LayoutParams) layoutParams3;
            layoutParams4.addRule(2, wn.m.j.Ag);
            layoutParams4.bottomMargin = Re.P.Z(15);
            ((android.widget.TextView) cu.l.a(this, wn.m.j.Bg, android.widget.TextView.class)).setLayoutParams(layoutParams4);
            cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setGravity(51);
            return;
        }
        if (i == 2) {
            cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setSingleLine(true);
            d();
            cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setMaxLines(1);
            return;
        }
        if (i != 3) {
            return;
        }
        android.view.View viewA = cu.l.a(this, wn.m.j.Ag, android.view.View.class);
        android.widget.RelativeLayout.LayoutParams layoutParams5 = new android.widget.RelativeLayout.LayoutParams(-1, Re.P.Z(1));
        layoutParams5.addRule(12);
        viewA.setLayoutParams(layoutParams5);
        com.mihoyo.commlib.views.text.ScrollEditText scrollEditTextA = cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class);
        android.view.ViewGroup.LayoutParams layoutParams6 = cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).getLayoutParams();
        kotlin.jvm.internal.K.n(layoutParams6, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        android.widget.RelativeLayout.LayoutParams layoutParams7 = (android.widget.RelativeLayout.LayoutParams) layoutParams6;
        layoutParams7.width = -1;
        layoutParams7.height = -1;
        layoutParams7.setMarginEnd(0);
        scrollEditTextA.setLayoutParams(layoutParams7);
        cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setGravity(51);
        cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setPadding(0, Re.P.Z(16), 0, Re.P.Z(16));
        cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setSingleLine(z);
        cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setLineSpacing(Re.P.Z(2), 1.0f);
        if (z) {
            android.widget.TextView textView = (android.widget.TextView) cu.l.a(this, wn.m.j.Bg, android.widget.TextView.class);
            android.widget.RelativeLayout.LayoutParams layoutParams8 = new android.widget.RelativeLayout.LayoutParams(-2, -2);
            layoutParams8.addRule(15);
            layoutParams8.addRule(21);
            textView.setLayoutParams(layoutParams8);
            return;
        }
        android.widget.TextView textView2 = (android.widget.TextView) cu.l.a(this, wn.m.j.Bg, android.widget.TextView.class);
        android.widget.RelativeLayout.LayoutParams layoutParams9 = new android.widget.RelativeLayout.LayoutParams(-2, -2);
        layoutParams9.addRule(2, cu.l.a(this, wn.m.j.Ag, android.view.View.class).getId());
        layoutParams9.addRule(21);
        layoutParams9.setMargins(0, 0, 0, Re.P.Z(15));
        textView2.setLayoutParams(layoutParams9);
    }

    public final void d() {
        cu.l.a(this, wn.m.j.Ag, android.view.View.class).setBackground(getResources().getDrawable(wn.m.h.Cp));
    }

    public final boolean getLineVisibility() {
        return cu.l.a(this, wn.m.j.Ag, android.view.View.class).getVisibility() == 0;
    }

    @D60.l
    public final android.widget.EditText getPostEdit() {
        com.mihoyo.commlib.views.text.ScrollEditText scrollEditTextA = cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class);
        kotlin.jvm.internal.K.o(scrollEditTextA, "<get-post_edit_et>(...)");
        return scrollEditTextA;
    }

    @D60.m
    public final java.lang.String getPostEditEtTxt() {
        if (android.text.TextUtils.isEmpty(cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).getText())) {
            return null;
        }
        return java.lang.String.valueOf(cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).getText());
    }

    @D60.l
    public final android.widget.TextView getPostEditTv() {
        android.widget.TextView textView = (android.widget.TextView) cu.l.a(this, wn.m.j.Dg, android.widget.TextView.class);
        kotlin.jvm.internal.K.o(textView, "<get-post_edit_tv>(...)");
        return textView;
    }

    @D60.m
    public final java.lang.String getPostEditTvTxt() {
        if (android.text.TextUtils.isEmpty(((android.widget.TextView) cu.l.a(this, wn.m.j.Dg, android.widget.TextView.class)).getText())) {
            return null;
        }
        return ((android.widget.TextView) cu.l.a(this, wn.m.j.Dg, android.widget.TextView.class)).getText().toString();
    }

    public final void setEtColot(int i) {
        cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setTextColor(i);
    }

    public final void setEtHint(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "hint");
        cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setHint(str);
    }

    public final void setEtHintColor(int i) {
        cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setHintTextColor(i);
    }

    public final void setEtHintSize(float f) {
        cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setTextSize(f);
    }

    public final void setEtMaxCount(int i) {
        cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setFilters(new android.text.InputFilter[]{new com.mihoyo.hyperion.views.PostEditView.a(i)});
        cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).addTextChangedListener(new com.mihoyo.hyperion.views.PostEditView.b(i));
    }

    public final void setLineVisibility(boolean z) {
        android.view.View viewA = cu.l.a(this, wn.m.j.Ag, android.view.View.class);
        kotlin.jvm.internal.K.o(viewA, "<get-post_edit_line>(...)");
        viewA.setVisibility(z ? 0 : 8);
    }

    public final void setPostEditEtTxt(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "text");
        cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setText(str);
    }

    public final void setShowArrow(int i) {
        ((android.widget.ImageView) cu.l.a(this, wn.m.j.yg, android.widget.ImageView.class)).setVisibility(i);
    }

    public final void setShowEt(int i) {
        cu.l.a(this, wn.m.j.zg, com.mihoyo.commlib.views.text.ScrollEditText.class).setVisibility(i);
    }

    public final void setShowTipTv(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "str");
        ((android.widget.TextView) cu.l.a(this, wn.m.j.Bg, android.widget.TextView.class)).setVisibility(0);
        ((android.widget.TextView) cu.l.a(this, wn.m.j.Bg, android.widget.TextView.class)).setText(str);
    }

    public final void setTipTvColor(int i) {
        ((android.widget.TextView) cu.l.a(this, wn.m.j.Bg, android.widget.TextView.class)).setTextColor(i);
    }

    public final void setTitleStr(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "title");
        if (android.text.TextUtils.isEmpty(str)) {
            ((android.widget.TextView) cu.l.a(this, wn.m.j.Cg, android.widget.TextView.class)).setVisibility(8);
        } else {
            ((android.widget.TextView) cu.l.a(this, wn.m.j.Cg, android.widget.TextView.class)).setVisibility(0);
            ((android.widget.TextView) cu.l.a(this, wn.m.j.Cg, android.widget.TextView.class)).setText(str);
        }
    }

    public final void setTitleTv(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "txt");
        ((android.widget.TextView) cu.l.a(this, wn.m.j.Dg, android.widget.TextView.class)).setVisibility(0);
        ((android.widget.TextView) cu.l.a(this, wn.m.j.Dg, android.widget.TextView.class)).setText(str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostEditView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.K.p(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostEditView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        a(context);
    }
}
