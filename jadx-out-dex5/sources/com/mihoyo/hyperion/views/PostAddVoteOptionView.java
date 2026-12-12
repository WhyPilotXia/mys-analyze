package com.mihoyo.hyperion.views;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nPostAddVoteOptionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostAddVoteOptionView.kt\ncom/mihoyo/hyperion/views/PostAddVoteOptionView\n+ 2 ViewAddVoteOption.kt\nkotlinx/android/synthetic/main/view_add_vote_option/view/ViewAddVoteOptionKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,242:1\n8#2:243\n8#2:244\n8#2:245\n8#2:246\n8#2:247\n8#2:248\n8#2:249\n8#2:250\n17#2:251\n14#2:252\n14#2:253\n17#2:254\n17#2:255\n14#2:256\n14#2:257\n14#2:258\n14#2:259\n14#2:260\n14#2:261\n14#2:262\n8#2:263\n8#2:264\n14#2:265\n14#2:266\n14#2:267\n14#2:268\n8#2:269\n8#2:270\n8#2:271\n14#2:272\n14#2:273\n17#2:274\n17#2:275\n14#2:278\n8#2:279\n256#3,2:276\n*S KotlinDebug\n*F\n+ 1 PostAddVoteOptionView.kt\ncom/mihoyo/hyperion/views/PostAddVoteOptionView\n*L\n41#1:243\n42#1:244\n43#1:245\n44#1:246\n47#1:247\n48#1:248\n49#1:249\n52#1:250\n63#1:251\n98#1:252\n102#1:253\n103#1:254\n105#1:255\n107#1:256\n108#1:257\n109#1:258\n112#1:259\n115#1:260\n116#1:261\n119#1:262\n125#1:263\n132#1:264\n137#1:265\n139#1:266\n149#1:267\n158#1:268\n173#1:269\n196#1:270\n197#1:271\n203#1:272\n205#1:273\n209#1:274\n210#1:275\n215#1:278\n217#1:279\n210#1:276,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PostAddVoteOptionView extends android.widget.FrameLayout {
    public static final int c = 8;

    @D60.m
    public android.view.View a;

    @D60.m
    public com.mihoyo.hyperion.views.PostAddVoteOptionView.a b;

    public interface a {
        void a(int i);
    }

    @kotlin.jvm.internal.r0({"SMAP\nPostAddVoteOptionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostAddVoteOptionView.kt\ncom/mihoyo/hyperion/views/PostAddVoteOptionView$addAOptionItem$mAddedOptionItem$1\n+ 2 ViewAddVoteOption.kt\nkotlinx/android/synthetic/main/view_add_vote_option/view/ViewAddVoteOptionKt\n*L\n1#1,242:1\n14#2:243\n14#2:244\n14#2:245\n14#2:246\n*S KotlinDebug\n*F\n+ 1 PostAddVoteOptionView.kt\ncom/mihoyo/hyperion/views/PostAddVoteOptionView$addAOptionItem$mAddedOptionItem$1\n*L\n80#1:243\n82#1:244\n88#1:245\n90#1:246\n*E\n"})
    public static final class b implements com.mihoyo.hyperion.views.AddedOptionItem.a {
        public b() {
        }

        public static final Ky.N0 c(com.mihoyo.hyperion.views.PostAddVoteOptionView postAddVoteOptionView, com.mihoyo.hyperion.views.AddedOptionItem addedOptionItem) {
            android.widget.LinearLayout linearLayout;
            android.widget.LinearLayout linearLayout2;
            android.view.View mRootView = postAddVoteOptionView.getMRootView();
            if (mRootView != null && (linearLayout2 = (android.widget.LinearLayout) cu.l.a(mRootView, wn.m.j.sc, android.widget.LinearLayout.class)) != null) {
                linearLayout2.removeView(addedOptionItem);
            }
            com.mihoyo.hyperion.views.PostAddVoteOptionView.a mMaxOptionListener = postAddVoteOptionView.getMMaxOptionListener();
            if (mMaxOptionListener != null) {
                android.view.View mRootView2 = postAddVoteOptionView.getMRootView();
                mMaxOptionListener.a((mRootView2 == null || (linearLayout = (android.widget.LinearLayout) cu.l.a(mRootView2, wn.m.j.sc, android.widget.LinearLayout.class)) == null) ? 0 : linearLayout.getChildCount());
            }
            postAddVoteOptionView.f();
            return Ky.N0.a;
        }

        @Override // com.mihoyo.hyperion.views.AddedOptionItem.a
        public void a(final com.mihoyo.hyperion.views.AddedOptionItem addedOptionItem) {
            android.widget.LinearLayout linearLayout;
            android.widget.LinearLayout linearLayout2;
            kotlin.jvm.internal.K.p(addedOptionItem, "item");
            java.lang.String optionInfo = addedOptionItem.getOptionInfo();
            if (optionInfo != null && !JA.P.O3(optionInfo)) {
                final com.mihoyo.hyperion.views.PostAddVoteOptionView postAddVoteOptionView = com.mihoyo.hyperion.views.PostAddVoteOptionView.this;
                postAddVoteOptionView.i(new kotlin.jvm.functions.Function0() { // from class: ds.t0
                    public final java.lang.Object invoke() {
                        return com.mihoyo.hyperion.views.PostAddVoteOptionView.b.c(postAddVoteOptionView, addedOptionItem);
                    }
                });
                return;
            }
            android.view.View mRootView = com.mihoyo.hyperion.views.PostAddVoteOptionView.this.getMRootView();
            if (mRootView != null && (linearLayout2 = (android.widget.LinearLayout) cu.l.a(mRootView, wn.m.j.sc, android.widget.LinearLayout.class)) != null) {
                linearLayout2.removeView(addedOptionItem);
            }
            com.mihoyo.hyperion.views.PostAddVoteOptionView.a mMaxOptionListener = com.mihoyo.hyperion.views.PostAddVoteOptionView.this.getMMaxOptionListener();
            if (mMaxOptionListener != null) {
                android.view.View mRootView2 = com.mihoyo.hyperion.views.PostAddVoteOptionView.this.getMRootView();
                mMaxOptionListener.a((mRootView2 == null || (linearLayout = (android.widget.LinearLayout) cu.l.a(mRootView2, wn.m.j.sc, android.widget.LinearLayout.class)) == null) ? 0 : linearLayout.getChildCount());
            }
            com.mihoyo.hyperion.views.PostAddVoteOptionView.this.f();
        }
    }

    public static final class c implements android.text.TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(android.text.Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(java.lang.CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(java.lang.CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostAddVoteOptionView(@D60.l android.content.Context context) {
        this(context, null);
        kotlin.jvm.internal.K.p(context, "context");
        new com.mihoyo.hyperion.views.PostAddVoteOptionView(context, null, 0);
    }

    public static final Ky.N0 h(com.mihoyo.hyperion.views.PostAddVoteOptionView postAddVoteOptionView) {
        postAddVoteOptionView.e();
        postAddVoteOptionView.f();
        return Ky.N0.a;
    }

    public static final void j(kotlin.jvm.functions.Function0 function0, android.content.DialogInterface dialogInterface, int i) {
        function0.invoke();
    }

    public static final void k(android.content.DialogInterface dialogInterface, int i) {
    }

    public final void e() {
        android.widget.LinearLayout linearLayout;
        com.mihoyo.hyperion.views.AddedOptionItem addedOptionItem = new com.mihoyo.hyperion.views.AddedOptionItem(getContext(), new com.mihoyo.hyperion.views.PostAddVoteOptionView.b());
        android.view.View view = this.a;
        if (view == null || (linearLayout = (android.widget.LinearLayout) cu.l.a(view, wn.m.j.sc, android.widget.LinearLayout.class)) == null) {
            return;
        }
        linearLayout.addView(addedOptionItem);
    }

    public final void f() {
        android.widget.LinearLayout linearLayout;
        android.widget.LinearLayout linearLayout2;
        android.widget.LinearLayout linearLayout3;
        android.widget.LinearLayout linearLayout4;
        android.widget.LinearLayout linearLayout5;
        android.widget.LinearLayout linearLayout6;
        android.widget.LinearLayout linearLayout7;
        android.widget.LinearLayout linearLayout8;
        android.view.View view = this.a;
        int i = 0;
        if (((view == null || (linearLayout8 = (android.widget.LinearLayout) cu.l.a(view, wn.m.j.sc, android.widget.LinearLayout.class)) == null) ? 0 : linearLayout8.getChildCount()) >= 50) {
            android.widget.LinearLayout linearLayout9 = (android.widget.LinearLayout) cu.l.a(this, wn.m.j.rc, android.widget.LinearLayout.class);
            kotlin.jvm.internal.K.o(linearLayout9, "<get-mOptionAddLL>(...)");
            Re.P.h0(linearLayout9);
        } else {
            android.widget.LinearLayout linearLayout10 = (android.widget.LinearLayout) cu.l.a(this, wn.m.j.rc, android.widget.LinearLayout.class);
            kotlin.jvm.internal.K.o(linearLayout10, "<get-mOptionAddLL>(...)");
            Re.P.C0(linearLayout10);
        }
        android.view.View view2 = this.a;
        if (((view2 == null || (linearLayout7 = (android.widget.LinearLayout) cu.l.a(view2, wn.m.j.sc, android.widget.LinearLayout.class)) == null) ? 0 : linearLayout7.getChildCount()) > 2) {
            android.view.View view3 = this.a;
            int childCount = (view3 == null || (linearLayout3 = (android.widget.LinearLayout) cu.l.a(view3, wn.m.j.sc, android.widget.LinearLayout.class)) == null) ? 0 : linearLayout3.getChildCount();
            while (i < childCount) {
                android.view.View view4 = this.a;
                android.view.View childAt = (view4 == null || (linearLayout2 = (android.widget.LinearLayout) cu.l.a(view4, wn.m.j.sc, android.widget.LinearLayout.class)) == null) ? null : linearLayout2.getChildAt(i);
                kotlin.jvm.internal.K.n(childAt, "null cannot be cast to non-null type com.mihoyo.hyperion.views.AddedOptionItem");
                ((com.mihoyo.hyperion.views.AddedOptionItem) childAt).d(true);
                android.view.View view5 = this.a;
                android.view.View childAt2 = (view5 == null || (linearLayout = (android.widget.LinearLayout) cu.l.a(view5, wn.m.j.sc, android.widget.LinearLayout.class)) == null) ? null : linearLayout.getChildAt(i);
                kotlin.jvm.internal.K.n(childAt2, "null cannot be cast to non-null type com.mihoyo.hyperion.views.AddedOptionItem");
                i++;
                ((com.mihoyo.hyperion.views.AddedOptionItem) childAt2).c("选项" + i + "(不超过40字)");
            }
            return;
        }
        android.view.View view6 = this.a;
        int childCount2 = (view6 == null || (linearLayout6 = (android.widget.LinearLayout) cu.l.a(view6, wn.m.j.sc, android.widget.LinearLayout.class)) == null) ? 0 : linearLayout6.getChildCount();
        int i2 = 0;
        while (i2 < childCount2) {
            android.view.View view7 = this.a;
            android.view.View childAt3 = (view7 == null || (linearLayout5 = (android.widget.LinearLayout) cu.l.a(view7, wn.m.j.sc, android.widget.LinearLayout.class)) == null) ? null : linearLayout5.getChildAt(i2);
            kotlin.jvm.internal.K.n(childAt3, "null cannot be cast to non-null type com.mihoyo.hyperion.views.AddedOptionItem");
            ((com.mihoyo.hyperion.views.AddedOptionItem) childAt3).d(false);
            android.view.View view8 = this.a;
            android.view.View childAt4 = (view8 == null || (linearLayout4 = (android.widget.LinearLayout) cu.l.a(view8, wn.m.j.sc, android.widget.LinearLayout.class)) == null) ? null : linearLayout4.getChildAt(i2);
            kotlin.jvm.internal.K.n(childAt4, "null cannot be cast to non-null type com.mihoyo.hyperion.views.AddedOptionItem");
            i2++;
            ((com.mihoyo.hyperion.views.AddedOptionItem) childAt4).c("选项" + i2 + "(不超过40字)");
        }
    }

    public final void g(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        this.a = android.view.LayoutInflater.from(context).inflate(wn.m.m.L4, this);
        ((com.mihoyo.hyperion.views.PostEditView) cu.l.a(this, wn.m.j.xc, com.mihoyo.hyperion.views.PostEditView.class)).setTitleStr("");
        ((com.mihoyo.hyperion.views.PostEditView) cu.l.a(this, wn.m.j.xc, com.mihoyo.hyperion.views.PostEditView.class)).setEtHint("标题（必填，不超过30字）");
        ((com.mihoyo.hyperion.views.PostEditView) cu.l.a(this, wn.m.j.xc, com.mihoyo.hyperion.views.PostEditView.class)).setShowTipTv("0/30");
        ((com.mihoyo.hyperion.views.PostEditView) cu.l.a(this, wn.m.j.xc, com.mihoyo.hyperion.views.PostEditView.class)).setTipTvColor(d2.d.getColor(context, wn.m.f.Ek));
        ((com.mihoyo.hyperion.views.PostEditView) cu.l.a(this, wn.m.j.xc, com.mihoyo.hyperion.views.PostEditView.class)).setEtMaxCount(30);
        com.mihoyo.hyperion.views.PostEditView.c((com.mihoyo.hyperion.views.PostEditView) cu.l.a(this, wn.m.j.xc, com.mihoyo.hyperion.views.PostEditView.class), 2, false, 2, null);
        ((com.mihoyo.hyperion.views.PostEditView) cu.l.a(this, wn.m.j.xc, com.mihoyo.hyperion.views.PostEditView.class)).setEtColot(d2.d.getColor(context, wn.m.f.cl));
        ((com.mihoyo.hyperion.views.PostEditView) cu.l.a(this, wn.m.j.xc, com.mihoyo.hyperion.views.PostEditView.class)).getPostEdit().addTextChangedListener(new com.mihoyo.hyperion.views.PostAddVoteOptionView.c());
        android.widget.LinearLayout linearLayout = (android.widget.LinearLayout) cu.l.a(this, wn.m.j.rc, android.widget.LinearLayout.class);
        kotlin.jvm.internal.K.o(linearLayout, "<get-mOptionAddLL>(...)");
        Re.P.o0(linearLayout, new kotlin.jvm.functions.Function0() { // from class: ds.s0
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.PostAddVoteOptionView.h(this.a);
            }
        });
        e();
        e();
        f();
    }

    @D60.l
    public final java.util.List<java.lang.String> getAllOptions() {
        android.widget.LinearLayout linearLayout;
        android.widget.LinearLayout linearLayout2;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        android.view.View view = this.a;
        int childCount = (view == null || (linearLayout2 = (android.widget.LinearLayout) cu.l.a(view, wn.m.j.sc, android.widget.LinearLayout.class)) == null) ? 0 : linearLayout2.getChildCount();
        for (int i = 0; i < childCount; i++) {
            android.view.View view2 = this.a;
            android.view.View childAt = (view2 == null || (linearLayout = (android.widget.LinearLayout) cu.l.a(view2, wn.m.j.sc, android.widget.LinearLayout.class)) == null) ? null : linearLayout.getChildAt(i);
            kotlin.jvm.internal.K.n(childAt, "null cannot be cast to non-null type com.mihoyo.hyperion.views.AddedOptionItem");
            arrayList.add(JA.P.b6(((com.mihoyo.hyperion.views.AddedOptionItem) childAt).getOptionInfo()).toString());
        }
        return arrayList;
    }

    @D60.m
    public final com.mihoyo.hyperion.views.PostAddVoteOptionView.a getMMaxOptionListener() {
        return this.b;
    }

    @D60.m
    public final android.view.View getMRootView() {
        return this.a;
    }

    @D60.m
    public final java.lang.String getVoteTitle() {
        return ((com.mihoyo.hyperion.views.PostEditView) cu.l.a(this, wn.m.j.xc, com.mihoyo.hyperion.views.PostEditView.class)).getPostEditEtTxt();
    }

    public final void i(final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        new android.app.AlertDialog.Builder(getContext()).setTitle("提示").setMessage("确定要删除吗？").setPositiveButton("确认", new android.content.DialogInterface.OnClickListener() { // from class: ds.q0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i) {
                com.mihoyo.hyperion.views.PostAddVoteOptionView.j(function0, dialogInterface, i);
            }
        }).setNegativeButton("取消", new android.content.DialogInterface.OnClickListener() { // from class: ds.r0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i) {
                com.mihoyo.hyperion.views.PostAddVoteOptionView.k(dialogInterface, i);
            }
        }).show();
    }

    public final void setEditable(boolean z) {
        android.widget.LinearLayout linearLayout;
        android.widget.LinearLayout linearLayout2;
        android.widget.LinearLayout linearLayout3;
        android.widget.EditText postEdit = ((com.mihoyo.hyperion.views.PostEditView) cu.l.a(this, wn.m.j.xc, com.mihoyo.hyperion.views.PostEditView.class)).getPostEdit();
        if (z) {
            postEdit.setFocusable(true);
            postEdit.setFocusableInTouchMode(true);
            postEdit.setCursorVisible(true);
            postEdit.setLongClickable(true);
        } else {
            postEdit.clearFocus();
            postEdit.setFocusable(false);
            postEdit.setFocusableInTouchMode(false);
            postEdit.setCursorVisible(false);
            postEdit.setLongClickable(false);
        }
        if (!z) {
            ((com.mihoyo.hyperion.views.PostEditView) cu.l.a(this, wn.m.j.xc, com.mihoyo.hyperion.views.PostEditView.class)).getPostEdit().setSingleLine(false);
            ((com.mihoyo.hyperion.views.PostEditView) cu.l.a(this, wn.m.j.xc, com.mihoyo.hyperion.views.PostEditView.class)).getPostEdit().setMaxLines(Integer.MAX_VALUE);
        }
        android.view.View view = this.a;
        int childCount = (view == null || (linearLayout3 = (android.widget.LinearLayout) cu.l.a(view, wn.m.j.sc, android.widget.LinearLayout.class)) == null) ? 0 : linearLayout3.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            android.view.View view2 = this.a;
            android.view.KeyEvent.Callback childAt = (view2 == null || (linearLayout2 = (android.widget.LinearLayout) cu.l.a(view2, wn.m.j.sc, android.widget.LinearLayout.class)) == null) ? null : linearLayout2.getChildAt(i);
            com.mihoyo.hyperion.views.AddedOptionItem addedOptionItem = childAt instanceof com.mihoyo.hyperion.views.AddedOptionItem ? (com.mihoyo.hyperion.views.AddedOptionItem) childAt : null;
            if (addedOptionItem != null) {
                addedOptionItem.setEditable(z);
            }
            i++;
        }
        ((android.widget.LinearLayout) cu.l.a(this, wn.m.j.rc, android.widget.LinearLayout.class)).setEnabled(z);
        android.widget.LinearLayout linearLayout4 = (android.widget.LinearLayout) cu.l.a(this, wn.m.j.rc, android.widget.LinearLayout.class);
        kotlin.jvm.internal.K.o(linearLayout4, "<get-mOptionAddLL>(...)");
        linearLayout4.setVisibility(z ? 0 : 8);
        if (z) {
            return;
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            android.view.View view3 = this.a;
            android.view.View childAt2 = (view3 == null || (linearLayout = (android.widget.LinearLayout) cu.l.a(view3, wn.m.j.sc, android.widget.LinearLayout.class)) == null) ? null : linearLayout.getChildAt(i2);
            com.mihoyo.hyperion.views.AddedOptionItem addedOptionItem2 = childAt2 instanceof com.mihoyo.hyperion.views.AddedOptionItem ? (com.mihoyo.hyperion.views.AddedOptionItem) childAt2 : null;
            if (addedOptionItem2 != null) {
                addedOptionItem2.d(false);
            }
        }
        ((com.mihoyo.hyperion.views.PostEditView) cu.l.a(this, wn.m.j.xc, com.mihoyo.hyperion.views.PostEditView.class)).setShowTipTv("");
    }

    public final void setMMaxOptionListener(@D60.m com.mihoyo.hyperion.views.PostAddVoteOptionView.a aVar) {
        this.b = aVar;
    }

    public final void setMRootView(@D60.m android.view.View view) {
        this.a = view;
    }

    public final void setMaxOptionListener(@D60.l com.mihoyo.hyperion.views.PostAddVoteOptionView.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "maxOptionListener");
        this.b = aVar;
    }

    public final void setVoteOptions(@D60.l java.util.List<java.lang.String> list) {
        android.widget.LinearLayout linearLayout;
        android.widget.LinearLayout linearLayout2;
        kotlin.jvm.internal.K.p(list, "options");
        android.view.View view = this.a;
        if (view != null && (linearLayout2 = (android.widget.LinearLayout) cu.l.a(view, wn.m.j.sc, android.widget.LinearLayout.class)) != null) {
            linearLayout2.removeAllViews();
        }
        int iMax = java.lang.Math.max(list.size(), 2);
        for (int i = 0; i < iMax; i++) {
            e();
            if (i < list.size() && list.get(i).length() > 0) {
                android.view.View view2 = this.a;
                android.view.KeyEvent.Callback childAt = (view2 == null || (linearLayout = (android.widget.LinearLayout) cu.l.a(view2, wn.m.j.sc, android.widget.LinearLayout.class)) == null) ? null : linearLayout.getChildAt(i);
                com.mihoyo.hyperion.views.AddedOptionItem addedOptionItem = childAt instanceof com.mihoyo.hyperion.views.AddedOptionItem ? (com.mihoyo.hyperion.views.AddedOptionItem) childAt : null;
                if (addedOptionItem != null) {
                    addedOptionItem.setOptionInfo(list.get(i));
                }
            }
        }
        f();
    }

    public final void setVoteTitle(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "title");
        ((com.mihoyo.hyperion.views.PostEditView) cu.l.a(this, wn.m.j.xc, com.mihoyo.hyperion.views.PostEditView.class)).setPostEditEtTxt(str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostAddVoteOptionView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.K.p(context, "context");
        new com.mihoyo.hyperion.views.PostAddVoteOptionView(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostAddVoteOptionView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        g(context);
    }
}
