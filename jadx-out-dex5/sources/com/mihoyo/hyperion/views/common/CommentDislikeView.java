package com.mihoyo.hyperion.views.common;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nCommentDislikeView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommentDislikeView.kt\ncom/mihoyo/hyperion/views/common/CommentDislikeView\n+ 2 ActivityHelper.kt\ncom/mihoyo/commlib/utils/ActivityHelper\n*L\n1#1,133:1\n41#2,16:134\n*S KotlinDebug\n*F\n+ 1 CommentDislikeView.kt\ncom/mihoyo/hyperion/views/common/CommentDislikeView\n*L\n64#1:134,16\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class CommentDislikeView extends androidx.appcompat.widget.AppCompatImageView {
    public static final int d = 8;
    public boolean a;

    @D60.l
    public kotlin.jvm.functions.Function1<? super java.lang.Boolean, Ky.N0> b;
    public boolean c;

    public static final class a extends com.bumptech.glide.request.target.n<android.graphics.drawable.Drawable> {
        public a() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResourceReady(android.graphics.drawable.Drawable drawable, Nc.f<? super android.graphics.drawable.Drawable> fVar) {
            kotlin.jvm.internal.K.p(drawable, "drawable");
            Hc.c cVar = (Hc.c) drawable;
            lf.g.a.p(cVar, 15);
            drawable.setBounds(0, 0, cVar.getIntrinsicWidth(), cVar.getIntrinsicHeight());
            com.mihoyo.hyperion.views.common.CommentDislikeView.this.setImageDrawable(drawable);
            Hc.c cVar2 = (Hc.c) drawable;
            cVar2.q(1);
            cVar2.start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CommentDislikeView(@D60.l final android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        this.b = new kotlin.jvm.functions.Function1() { // from class: es.b
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.CommentDislikeView.t(((java.lang.Boolean) obj).booleanValue());
            }
        };
        Re.P.o0(this, new kotlin.jvm.functions.Function0() { // from class: es.c
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.common.CommentDislikeView.j(this.a, context);
            }
        });
    }

    public static final Ky.N0 j(final com.mihoyo.hyperion.views.common.CommentDislikeView commentDislikeView, android.content.Context context) {
        if (!Qq.e.a.k0()) {
            Xf.j.i(Xf.j.a, context, false, new kotlin.jvm.functions.Function0() { // from class: es.e
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.views.common.CommentDislikeView.s(this.a);
                }
            }, 2, (java.lang.Object) null);
        } else if (com.mihoyo.hyperion.biz.login.account.AccountManager.checkUserRealName$default(com.mihoyo.hyperion.biz.login.account.AccountManager.INSTANCE, (android.content.Context) null, false, 1, (java.lang.Object) null)) {
            commentDislikeView.k(new kotlin.jvm.functions.Function0() { // from class: es.d
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.views.common.CommentDislikeView.r(this.a);
                }
            });
        }
        return Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void l(com.mihoyo.hyperion.views.common.CommentDislikeView commentDislikeView, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkRole");
        }
        if ((i & 1) != 0) {
            function0 = new kotlin.jvm.functions.Function0() { // from class: es.a
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.views.common.CommentDislikeView.n();
                }
            };
        }
        commentDislikeView.k(function0);
    }

    public static final Ky.N0 n() {
        return Ky.N0.a;
    }

    public static final Ky.N0 p(kotlin.jvm.functions.Function0 function0, com.mihoyo.hyperion.model.bean.game.center.bean.GameRoleBean gameRoleBean) {
        kotlin.jvm.internal.K.p(gameRoleBean, "it");
        function0.invoke();
        return Ky.N0.a;
    }

    public static final Ky.N0 r(com.mihoyo.hyperion.views.common.CommentDislikeView commentDislikeView) {
        commentDislikeView.b.invoke(java.lang.Boolean.valueOf(!commentDislikeView.a));
        return Ky.N0.a;
    }

    public static final Ky.N0 s(com.mihoyo.hyperion.views.common.CommentDislikeView commentDislikeView) {
        l(commentDislikeView, null, 1, null);
        return Ky.N0.a;
    }

    public static final Ky.N0 t(boolean z) {
        return Ky.N0.a;
    }

    public int getDislikeImageDrawableId() {
        return al.f1.h.zw;
    }

    public int getGifDrawableId() {
        return al.f1.h.yo;
    }

    public final boolean getNeedCheckRoleBind() {
        return this.c;
    }

    public int getNormalImageDrawableId() {
        return al.f1.h.yw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        android.app.Activity activity;
        if (!this.c) {
            function0.invoke();
            return;
        }
        Re.a aVar = Re.a.a;
        android.content.Context context = getContext();
        kotlin.jvm.internal.K.o(context, "getContext(...)");
        if (!(context instanceof android.app.Activity)) {
            while (true) {
                if (!(context instanceof android.content.ContextWrapper)) {
                    activity = null;
                    break;
                }
                context = ((android.content.ContextWrapper) context).getBaseContext();
                if (context instanceof android.app.Activity) {
                    activity = (android.app.Activity) context;
                    break;
                }
            }
        } else {
            activity = (android.app.Activity) context;
        }
        android.app.Activity activity2 = activity;
        if (activity2 == null) {
            return;
        }
        Jh.f.j(Jh.f.a, activity2, (java.lang.String) null, (kotlin.jvm.functions.Function0) null, new kotlin.jvm.functions.Function1() { // from class: es.f
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.CommentDislikeView.p(function0, (com.mihoyo.hyperion.model.bean.game.center.bean.GameRoleBean) obj);
            }
        }, 6, (java.lang.Object) null);
    }

    public final boolean q() {
        return this.a;
    }

    public final void setDislike(boolean z) {
        this.a = z;
        setImageResource(z ? getDislikeImageDrawableId() : getNormalImageDrawableId());
    }

    public final void setNeedCheckRoleBind(boolean z) {
        this.c = z;
    }

    public final void u(@D60.l kotlin.jvm.functions.Function1<? super java.lang.Boolean, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(function1, "action");
        this.b = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v() {
        if (getGifDrawableId() == 0) {
            setImageResource(getDislikeImageDrawableId());
            return;
        }
        Ge.g gVarI2 = Ge.e.k(this).h0(java.lang.Integer.valueOf(getGifDrawableId())).I2(true);
        vc.j jVar = vc.j.d;
        kotlin.jvm.internal.K.o(jVar, "RESOURCE");
        kotlin.jvm.internal.K.m(gVarI2.S1(jVar).i1(new com.mihoyo.hyperion.views.common.CommentDislikeView.a()));
    }

    public final void w() {
        this.a = true;
        v();
    }
}
