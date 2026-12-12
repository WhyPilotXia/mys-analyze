package com.mihoyo.hyperion.views.common;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nCommentPopViewV4.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommentPopViewV4.kt\ncom/mihoyo/hyperion/views/common/CommentPopViewV4\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,134:1\n256#2,2:135\n256#2,2:137\n256#2,2:139\n256#2,2:141\n*S KotlinDebug\n*F\n+ 1 CommentPopViewV4.kt\ncom/mihoyo/hyperion/views/common/CommentPopViewV4\n*L\n81#1:135,2\n82#1:137,2\n101#1:139,2\n102#1:141,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CommentPopViewV4 extends android.widget.FrameLayout {
    public static final int d = 8;

    @D60.l
    public final cl.W6 a;

    @D60.l
    public java.lang.String b;

    @D60.l
    public java.lang.String c;

    public static final class a extends android.graphics.drawable.ShapeDrawable.ShaderFactory {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
        public android.graphics.Shader resize(int i, int i2) {
            return new android.graphics.LinearGradient(uz.u.u(i, 1), 0.0f, uz.u.u(i, 1) * 0.0469083f, 0.0f, this.a, this.b, android.graphics.Shader.TileMode.CLAMP);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public CommentPopViewV4(@D60.l android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public static final Ky.N0 e(final com.mihoyo.hyperion.views.common.CommentPopViewV4 commentPopViewV4, final android.content.Context context) {
        nq.r.z(new nq.g0("CommentBubble", (java.lang.String) null, "Comment", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, commentPopViewV4.c, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3834, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
        com.mihoyo.hyperion.biz.login.account.AccountManager.doOperationNeedLogin$default(com.mihoyo.hyperion.biz.login.account.AccountManager.INSTANCE, false, new kotlin.jvm.functions.Function0() { // from class: es.u
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.common.CommentPopViewV4.i(context, commentPopViewV4);
            }
        }, 1, (java.lang.Object) null);
        return Ky.N0.a;
    }

    private final int getMediaHeight() {
        return getResources().getDimensionPixelSize(al.f1.g.O0);
    }

    private final int getMediaWidth() {
        return getResources().getDimensionPixelSize(al.f1.g.P0);
    }

    public static final Ky.N0 i(android.content.Context context, final com.mihoyo.hyperion.views.common.CommentPopViewV4 commentPopViewV4) {
        ef.a.i(ef.a.a, yj.c.b.B.k.i(new kotlin.jvm.functions.Function1() { // from class: es.v
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.CommentPopViewV4.j(this.a, (yj.c.b.B.b) obj);
            }
        }), context, (g.a) null, 2, (java.lang.Object) null);
        return Ky.N0.a;
    }

    public static final Ky.N0 j(com.mihoyo.hyperion.views.common.CommentPopViewV4 commentPopViewV4, yj.c.b.B.b bVar) {
        kotlin.jvm.internal.K.p(bVar, "it");
        bVar.z("tab_pop");
        bVar.y(commentPopViewV4.b);
        return Ky.N0.a;
    }

    public static final void l(com.mihoyo.hyperion.views.common.CommentPopViewV4 commentPopViewV4, org.libpag.PAGImageView pAGImageView, org.libpag.PAGFile pAGFile) {
        if (pAGFile != null) {
            pAGImageView.setRenderScale(java.lang.Math.min(commentPopViewV4.getMediaHeight() / pAGFile.height(), 0.99f));
            pAGImageView.play();
        }
    }

    public final void f() {
        this.a.a().setBackground(null);
        this.a.c.setImageDrawable((android.graphics.drawable.Drawable) null);
    }

    public final android.graphics.drawable.ShapeDrawable g(int i) {
        if (android.graphics.Color.alpha(i) == 0) {
            return null;
        }
        int iD = i2.h.D(i, 38);
        int iD2 = i2.h.D(i, 0);
        android.graphics.drawable.ShapeDrawable shapeDrawable = new android.graphics.drawable.ShapeDrawable(new android.graphics.drawable.shapes.RectShape());
        shapeDrawable.setShaderFactory(new com.mihoyo.hyperion.views.common.CommentPopViewV4.a(iD, iD2));
        return shapeDrawable;
    }

    public final org.libpag.PAGImageView h() {
        android.content.Context context = getContext();
        kotlin.jvm.internal.K.o(context, "getContext(...)");
        com.mihoyo.hyperion.pag.MysPagImageView mysPagImageView = new com.mihoyo.hyperion.pag.MysPagImageView(context, (android.util.AttributeSet) null, 0, 6, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        android.widget.FrameLayout.LayoutParams layoutParams = new android.widget.FrameLayout.LayoutParams(getMediaWidth(), getMediaHeight());
        layoutParams.gravity = 8388613;
        mysPagImageView.setLayoutParams(layoutParams);
        mysPagImageView.setScaleMode(3);
        return mysPagImageView;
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
                if (this.a.b.getChildCount() == 0) {
                    this.a.b.addView(h());
                }
                android.view.View childAt = this.a.b.getChildAt(0);
                kotlin.jvm.internal.K.n(childAt, "null cannot be cast to non-null type org.libpag.PAGImageView");
                final org.libpag.PAGImageView pAGImageView = (org.libpag.PAGImageView) childAt;
                androidx.appcompat.widget.AppCompatImageView appCompatImageView = this.a.c;
                kotlin.jvm.internal.K.o(appCompatImageView, "popImageView");
                appCompatImageView.setVisibility(8);
                android.widget.FrameLayout frameLayout = this.a.b;
                kotlin.jvm.internal.K.o(frameLayout, "pagGroup");
                frameLayout.setVisibility(0);
                pAGImageView.setRepeatCount(Integer.MAX_VALUE);
                pAGImageView.setPathAsync(aVarC.a(), new org.libpag.PAGFile.LoadListener() { // from class: es.t
                    @Override // org.libpag.PAGFile.LoadListener
                    public final void onLoad(org.libpag.PAGFile pAGFile) {
                        com.mihoyo.hyperion.views.common.CommentPopViewV4.l(this.a, pAGImageView, pAGFile);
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
            androidx.appcompat.widget.AppCompatImageView appCompatImageView2 = this.a.c;
            kotlin.jvm.internal.K.o(appCompatImageView2, "popImageView");
            appCompatImageView2.setVisibility(0);
            android.widget.FrameLayout frameLayout2 = this.a.b;
            kotlin.jvm.internal.K.o(frameLayout2, "pagGroup");
            frameLayout2.setVisibility(8);
            com.bumptech.glide.n nVarN = mf.E.a.n(this.a.c);
            if (nVarN != null && (mVarE = nVarN.E(aVarC.a())) != null) {
                mVarE.l1(this.a.c);
            }
        }
        this.a.a().setBackground(g(i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public CommentPopViewV4(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public /* synthetic */ CommentPopViewV4(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public CommentPopViewV4(@D60.l final android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        cl.W6 w6B = cl.W6.b(android.view.LayoutInflater.from(context), this, true);
        kotlin.jvm.internal.K.o(w6B, "inflate(...)");
        this.a = w6B;
        this.b = "";
        this.c = "";
        com.mihoyo.hyperion.kit.base.ui.ShawClipLayout shawClipLayoutA = w6B.a();
        kotlin.jvm.internal.K.o(shawClipLayoutA, "getRoot(...)");
        Re.P.o0(shawClipLayoutA, new kotlin.jvm.functions.Function0() { // from class: es.w
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.common.CommentPopViewV4.e(this.a, context);
            }
        });
    }
}
