package com.mihoyo.hyperion.views.common;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nCommentGuidePopView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommentGuidePopView.kt\ncom/mihoyo/hyperion/views/common/CommentGuidePopView\n+ 2 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,80:1\n18#2:81\n254#3:82\n256#3,2:83\n256#3,2:85\n256#3,2:87\n*S KotlinDebug\n*F\n+ 1 CommentGuidePopView.kt\ncom/mihoyo/hyperion/views/common/CommentGuidePopView\n*L\n21#1:81\n56#1:82\n57#1:83,2\n46#1:85,2\n50#1:87,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CommentGuidePopView extends android.widget.FrameLayout {

    @D60.l
    public static final com.mihoyo.hyperion.views.common.CommentGuidePopView.a b = new com.mihoyo.hyperion.views.common.CommentGuidePopView.a(null);
    public static final int c = 8;

    @D60.l
    public final kotlin.Lazy a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @kotlin.jvm.internal.r0({"SMAP\nViewBindingHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt$lazyBind$4\n+ 2 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt\n*L\n1#1,115:1\n38#2:116\n63#2,24:117\n*S KotlinDebug\n*F\n+ 1 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt$lazyBind$4\n*L\n18#1:116\n18#1:117,24\n*E\n"})
    public static final class b implements kotlin.jvm.functions.Function0<cl.L6> {
        public final /* synthetic */ android.view.ViewGroup a;
        public final /* synthetic */ boolean b;

        public b(android.view.ViewGroup viewGroup, boolean z) {
            this.a = viewGroup;
            this.b = z;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final cl.L6 invoke() throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            android.view.ViewGroup viewGroup = this.a;
            boolean z = this.b;
            android.view.LayoutInflater layoutInflaterFrom = android.view.LayoutInflater.from(viewGroup.getContext());
            kotlin.jvm.internal.K.o(layoutInflaterFrom, "from(...)");
            java.lang.Object objInvoke = cl.L6.class.getMethod("b", android.view.LayoutInflater.class, android.view.ViewGroup.class, java.lang.Boolean.TYPE).invoke(null, layoutInflaterFrom, viewGroup, java.lang.Boolean.FALSE);
            if (objInvoke instanceof cl.L6) {
                if (z) {
                    viewGroup.addView(((q5.b) objInvoke).getRoot());
                }
                return (q5.b) objInvoke;
            }
            throw new android.view.InflateException("Cant inflate ViewBinding " + cl.L6.class.getName());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public CommentGuidePopView(@D60.l android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public static final Ky.N0 e(android.content.Context context, com.mihoyo.hyperion.views.common.CommentGuidePopView commentGuidePopView) {
        ef.a.i(ef.a.a, yj.c.b.B.k.i(new kotlin.jvm.functions.Function1() { // from class: es.j
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.CommentGuidePopView.g((yj.c.b.B.b) obj);
            }
        }), context, (g.a) null, 2, (java.lang.Object) null);
        nq.g0 g0Var = new nq.g0("ListBtn", "CommentBubble", "PopupPage", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, "Confirm", (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3832, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        nq.L.c(g0Var.f(), Dn.Q.a.b(), nq.J.CLICK, (nq.K) null, 4, (java.lang.Object) null);
        nq.r.z(g0Var, (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
        commentGuidePopView.setVisibility(8);
        return Ky.N0.a;
    }

    public static final Ky.N0 f(com.mihoyo.hyperion.views.common.CommentGuidePopView commentGuidePopView) {
        commentGuidePopView.setVisibility(8);
        return Ky.N0.a;
    }

    public static final Ky.N0 g(yj.c.b.B.b bVar) {
        kotlin.jvm.internal.K.p(bVar, "it");
        bVar.z("tab_pop");
        return Ky.N0.a;
    }

    private final cl.L6 getBinding() {
        return (cl.L6) this.a.getValue();
    }

    public static final void i() {
        nq.g0 g0Var = new nq.g0("Show", "CommentBubble", "PopupPage", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 4088, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        nq.L.c(g0Var.f(), Dn.Q.a.b(), nq.J.SHOW, (nq.K) null, 4, (java.lang.Object) null);
        nq.r.z(g0Var, (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
    }

    public final void h(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "gameId");
        Dn.Q q = Dn.Q.a;
        boolean zA = q.a(str);
        if (getVisibility() != 0) {
            setVisibility(zA ? 0 : 8);
            if (zA) {
                postDelayed(new java.lang.Runnable() { // from class: es.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.mihoyo.hyperion.views.common.CommentGuidePopView.i();
                    }
                }, 500L);
            }
        }
        if (zA) {
            q.d();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public CommentGuidePopView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public /* synthetic */ CommentGuidePopView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public CommentGuidePopView(@D60.l final android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = Ky.G.c(new com.mihoyo.hyperion.views.common.CommentGuidePopView.b(this, true));
        android.widget.TextView textView = getBinding().d;
        kotlin.jvm.internal.K.o(textView, "goTv");
        Re.P.o0(textView, new kotlin.jvm.functions.Function0() { // from class: es.h
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.common.CommentGuidePopView.e(context, this);
            }
        });
        androidx.appcompat.widget.AppCompatImageView appCompatImageView = getBinding().b;
        kotlin.jvm.internal.K.o(appCompatImageView, "closeIv");
        Re.P.o0(appCompatImageView, new kotlin.jvm.functions.Function0() { // from class: es.i
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.common.CommentGuidePopView.f(this.a);
            }
        });
    }
}
