package com.mihoyo.hyperion.views.common;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nCommentPopViewV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommentPopViewV2.kt\ncom/mihoyo/hyperion/views/common/CommentPopViewV2\n+ 2 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,126:1\n18#2:127\n256#3,2:128\n256#3,2:130\n256#3,2:132\n256#3,2:134\n*S KotlinDebug\n*F\n+ 1 CommentPopViewV2.kt\ncom/mihoyo/hyperion/views/common/CommentPopViewV2\n*L\n33#1:127\n77#1:128,2\n78#1:130,2\n97#1:132,2\n98#1:134,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CommentPopViewV2 extends android.widget.FrameLayout {
    public static final int d = 8;

    @D60.l
    public final kotlin.Lazy a;

    @D60.l
    public java.lang.String b;

    @D60.l
    public java.lang.String c;

    @kotlin.jvm.internal.r0({"SMAP\nViewBindingHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt$lazyBind$4\n+ 2 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt\n*L\n1#1,115:1\n38#2:116\n63#2,24:117\n*S KotlinDebug\n*F\n+ 1 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt$lazyBind$4\n*L\n18#1:116\n18#1:117,24\n*E\n"})
    public static final class a implements kotlin.jvm.functions.Function0<cl.V6> {
        public final /* synthetic */ android.view.ViewGroup a;
        public final /* synthetic */ boolean b;

        public a(android.view.ViewGroup viewGroup, boolean z) {
            this.a = viewGroup;
            this.b = z;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final cl.V6 invoke() throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            android.view.ViewGroup viewGroup = this.a;
            boolean z = this.b;
            android.view.LayoutInflater layoutInflaterFrom = android.view.LayoutInflater.from(viewGroup.getContext());
            kotlin.jvm.internal.K.o(layoutInflaterFrom, "from(...)");
            java.lang.Object objInvoke = cl.V6.class.getMethod("b", android.view.LayoutInflater.class, android.view.ViewGroup.class, java.lang.Boolean.TYPE).invoke(null, layoutInflaterFrom, viewGroup, java.lang.Boolean.FALSE);
            if (objInvoke instanceof cl.V6) {
                if (z) {
                    viewGroup.addView(((q5.b) objInvoke).getRoot());
                }
                return (q5.b) objInvoke;
            }
            throw new android.view.InflateException("Cant inflate ViewBinding " + cl.V6.class.getName());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public CommentPopViewV2(@D60.l android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public static final Ky.N0 e(final com.mihoyo.hyperion.views.common.CommentPopViewV2 commentPopViewV2, final android.content.Context context) {
        nq.r.z(new nq.g0("CommentBubble", (java.lang.String) null, "Comment", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, commentPopViewV2.c, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3834, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
        com.mihoyo.hyperion.biz.login.account.AccountManager.doOperationNeedLogin$default(com.mihoyo.hyperion.biz.login.account.AccountManager.INSTANCE, false, new kotlin.jvm.functions.Function0() { // from class: es.q
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.common.CommentPopViewV2.h(context, commentPopViewV2);
            }
        }, 1, (java.lang.Object) null);
        return Ky.N0.a;
    }

    private final cl.V6 getBinding() {
        return (cl.V6) this.a.getValue();
    }

    public static final Ky.N0 h(android.content.Context context, final com.mihoyo.hyperion.views.common.CommentPopViewV2 commentPopViewV2) {
        ef.a.i(ef.a.a, yj.c.b.B.k.i(new kotlin.jvm.functions.Function1() { // from class: es.s
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.CommentPopViewV2.i(this.a, (yj.c.b.B.b) obj);
            }
        }), context, (g.a) null, 2, (java.lang.Object) null);
        return Ky.N0.a;
    }

    public static final Ky.N0 i(com.mihoyo.hyperion.views.common.CommentPopViewV2 commentPopViewV2, yj.c.b.B.b bVar) {
        kotlin.jvm.internal.K.p(bVar, "it");
        bVar.z("tab_pop");
        bVar.y(commentPopViewV2.b);
        return Ky.N0.a;
    }

    public static final void l(org.libpag.PAGImageView pAGImageView, org.libpag.PAGFile pAGFile) {
        if (pAGFile != null) {
            pAGImageView.setRenderScale(java.lang.Math.min(Re.P.Z(28) / pAGFile.height(), 0.99f));
            pAGImageView.play();
        }
    }

    public final void f() {
        getBinding().a().setBackgroundColor(0);
        getBinding().c.setImageDrawable((android.graphics.drawable.Drawable) null);
    }

    public final org.libpag.PAGImageView g() {
        android.content.Context context = getContext();
        kotlin.jvm.internal.K.o(context, "getContext(...)");
        com.mihoyo.hyperion.pag.MysPagImageView mysPagImageView = new com.mihoyo.hyperion.pag.MysPagImageView(context, (android.util.AttributeSet) null, 0, 6, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        android.widget.FrameLayout.LayoutParams layoutParams = new android.widget.FrameLayout.LayoutParams(Re.P.Z(115), Re.P.Z(28));
        layoutParams.gravity = 8388613;
        mysPagImageView.setLayoutParams(layoutParams);
        mysPagImageView.setScaleMode(3);
        return mysPagImageView;
    }

    public final int j(int i) throws android.content.res.Resources.NotFoundException {
        int integer;
        try {
            integer = getResources().getInteger(yi.o.i.f);
        } catch (java.lang.Exception unused) {
            integer = 255;
        }
        return i2.h.D(i, uz.u.I(integer, 0, 255));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    public final void k(@D60.l com.mihoyo.hyperion.user.entities.ReplyBubble replyBubble, int i, @D60.l java.lang.String str, @D60.l java.lang.String str2) throws Ky.J {
        com.bumptech.glide.m mVarE;
        kotlin.jvm.internal.K.p(replyBubble, "bubble");
        kotlin.jvm.internal.K.p(str, "assetsId");
        kotlin.jvm.internal.K.p(str2, "name");
        this.b = str;
        this.c = str2;
        un.a.a aVarC = un.a.a.c(replyBubble.getPagUrl(), replyBubble.getGifUrl(), replyBubble.getUrl());
        if (aVarC instanceof un.a.a.b) {
            try {
                if (getBinding().b.getChildCount() == 0) {
                    getBinding().b.addView(g());
                }
                android.view.View childAt = getBinding().b.getChildAt(0);
                kotlin.jvm.internal.K.n(childAt, "null cannot be cast to non-null type org.libpag.PAGImageView");
                final org.libpag.PAGImageView pAGImageView = (org.libpag.PAGImageView) childAt;
                androidx.appcompat.widget.AppCompatImageView appCompatImageView = getBinding().c;
                kotlin.jvm.internal.K.o(appCompatImageView, "popImageView");
                appCompatImageView.setVisibility(8);
                android.widget.FrameLayout frameLayout = getBinding().b;
                kotlin.jvm.internal.K.o(frameLayout, "pagGroup");
                frameLayout.setVisibility(0);
                pAGImageView.setRepeatCount(Integer.MAX_VALUE);
                pAGImageView.setPathAsync(aVarC.a(), new org.libpag.PAGFile.LoadListener() { // from class: es.p
                    @Override // org.libpag.PAGFile.LoadListener
                    public final void onLoad(org.libpag.PAGFile pAGFile) {
                        com.mihoyo.hyperion.views.common.CommentPopViewV2.l(pAGImageView, pAGFile);
                    }
                });
            } catch (java.lang.Throwable th) {
                th.printStackTrace();
                Ky.N0 n0 = Ky.N0.a;
            }
        } else {
            if (!(aVarC instanceof un.a.a.a) && !(aVarC instanceof un.a.a.c)) {
                throw new Ky.J();
            }
            androidx.appcompat.widget.AppCompatImageView appCompatImageView2 = getBinding().c;
            kotlin.jvm.internal.K.o(appCompatImageView2, "popImageView");
            appCompatImageView2.setVisibility(0);
            android.widget.FrameLayout frameLayout2 = getBinding().b;
            kotlin.jvm.internal.K.o(frameLayout2, "pagGroup");
            frameLayout2.setVisibility(8);
            com.bumptech.glide.n nVarN = mf.E.a.n(getBinding().c);
            if (nVarN != null && (mVarE = nVarN.E(aVarC.a())) != null) {
                mVarE.l1(getBinding().c);
            }
        }
        getBinding().a().setBackgroundColor(j(i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public CommentPopViewV2(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public /* synthetic */ CommentPopViewV2(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public CommentPopViewV2(@D60.l final android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = Ky.G.c(new com.mihoyo.hyperion.views.common.CommentPopViewV2.a(this, true));
        this.b = "";
        this.c = "";
        android.widget.FrameLayout frameLayoutA = getBinding().a();
        kotlin.jvm.internal.K.o(frameLayoutA, "getRoot(...)");
        Re.P.o0(frameLayoutA, new kotlin.jvm.functions.Function0() { // from class: es.r
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.common.CommentPopViewV2.e(this.a, context);
            }
        });
    }
}
