package es;

@x0.v(parameters = 0)
/* renamed from: es.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0827k {

    @D60.l
    public static final es.C0827k.a d = new es.C0827k.a(null);
    public static final int e = 8;

    @D60.l
    public final android.view.View a;

    @D60.l
    public final lz.o<com.mihoyo.hyperion.user.entities.ReplyBubble, java.lang.Integer, java.lang.String, java.lang.String, Ky.N0> b;

    @D60.l
    public final kotlin.jvm.functions.Function0<Ky.N0> c;

    /* renamed from: es.k$a */
    public static final class a {

        /* renamed from: es.k$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0127a extends kotlin.jvm.internal.G implements lz.o<com.mihoyo.hyperion.user.entities.ReplyBubble, java.lang.Integer, java.lang.String, java.lang.String, Ky.N0> {
            public C0127a(java.lang.Object obj) {
                super(4, obj, com.mihoyo.hyperion.views.common.CommentPopViewV2.class, "updateContent", "updateContent(Lcom/mihoyo/hyperion/user/entities/ReplyBubble;ILjava/lang/String;Ljava/lang/String;)V", 0);
            }

            public final void M(com.mihoyo.hyperion.user.entities.ReplyBubble replyBubble, int i, java.lang.String str, java.lang.String str2) throws Ky.J {
                kotlin.jvm.internal.K.p(replyBubble, "p0");
                kotlin.jvm.internal.K.p(str, "p2");
                kotlin.jvm.internal.K.p(str2, "p3");
                ((com.mihoyo.hyperion.views.common.CommentPopViewV2) ((kotlin.jvm.internal.q) this).receiver).k(replyBubble, i, str, str2);
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3, java.lang.Object obj4) throws Ky.J {
                M((com.mihoyo.hyperion.user.entities.ReplyBubble) obj, ((java.lang.Number) obj2).intValue(), (java.lang.String) obj3, (java.lang.String) obj4);
                return Ky.N0.a;
            }
        }

        /* renamed from: es.k$a$b */
        public /* synthetic */ class b extends kotlin.jvm.internal.G implements kotlin.jvm.functions.Function0<Ky.N0> {
            public b(java.lang.Object obj) {
                super(0, obj, com.mihoyo.hyperion.views.common.CommentPopViewV2.class, "clearContent", "clearContent()V", 0);
            }

            public final void M() {
                ((com.mihoyo.hyperion.views.common.CommentPopViewV2) ((kotlin.jvm.internal.q) this).receiver).f();
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke() {
                M();
                return Ky.N0.a;
            }
        }

        /* renamed from: es.k$a$c */
        public /* synthetic */ class c extends kotlin.jvm.internal.G implements lz.o<com.mihoyo.hyperion.user.entities.ReplyBubble, java.lang.Integer, java.lang.String, java.lang.String, Ky.N0> {
            public c(java.lang.Object obj) {
                super(4, obj, com.mihoyo.hyperion.views.common.CommentPopViewV4.class, "updateContent", "updateContent(Lcom/mihoyo/hyperion/user/entities/ReplyBubble;ILjava/lang/String;Ljava/lang/String;)V", 0);
            }

            public final void M(com.mihoyo.hyperion.user.entities.ReplyBubble replyBubble, int i, java.lang.String str, java.lang.String str2) throws Ky.J {
                kotlin.jvm.internal.K.p(replyBubble, "p0");
                kotlin.jvm.internal.K.p(str, "p2");
                kotlin.jvm.internal.K.p(str2, "p3");
                ((com.mihoyo.hyperion.views.common.CommentPopViewV4) ((kotlin.jvm.internal.q) this).receiver).k(replyBubble, i, str, str2);
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3, java.lang.Object obj4) throws Ky.J {
                M((com.mihoyo.hyperion.user.entities.ReplyBubble) obj, ((java.lang.Number) obj2).intValue(), (java.lang.String) obj3, (java.lang.String) obj4);
                return Ky.N0.a;
            }
        }

        /* renamed from: es.k$a$d */
        public /* synthetic */ class d extends kotlin.jvm.internal.G implements kotlin.jvm.functions.Function0<Ky.N0> {
            public d(java.lang.Object obj) {
                super(0, obj, com.mihoyo.hyperion.views.common.CommentPopViewV4.class, "clearContent", "clearContent()V", 0);
            }

            public final void M() {
                ((com.mihoyo.hyperion.views.common.CommentPopViewV4) ((kotlin.jvm.internal.q) this).receiver).f();
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke() {
                M();
                return Ky.N0.a;
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final es.C0827k a(@D60.l com.mihoyo.hyperion.views.common.CommentPopViewV2 commentPopViewV2) {
            kotlin.jvm.internal.K.p(commentPopViewV2, "view");
            return new es.C0827k(commentPopViewV2, new es.C0827k.a.C0127a(commentPopViewV2), new es.C0827k.a.b(commentPopViewV2), null);
        }

        @D60.l
        public final es.C0827k b(@D60.l com.mihoyo.hyperion.views.common.CommentPopViewV4 commentPopViewV4) {
            kotlin.jvm.internal.K.p(commentPopViewV4, "view");
            return new es.C0827k(commentPopViewV4, new es.C0827k.a.c(commentPopViewV4), new es.C0827k.a.d(commentPopViewV4), null);
        }

        @D60.l
        public final es.C0827k c(@D60.l com.mihoyo.hyperion.views.common.CommentPopViewV2 commentPopViewV2, boolean z) {
            kotlin.jvm.internal.K.p(commentPopViewV2, "legacy");
            if (!z) {
                return a(commentPopViewV2);
            }
            android.view.ViewParent parent = commentPopViewV2.getParent();
            kotlin.jvm.internal.K.n(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            android.view.ViewGroup viewGroup = (android.view.ViewGroup) parent;
            int iIndexOfChild = viewGroup.indexOfChild(commentPopViewV2);
            android.content.Context context = commentPopViewV2.getContext();
            kotlin.jvm.internal.K.o(context, "getContext(...)");
            com.mihoyo.hyperion.views.common.CommentPopViewV4 commentPopViewV4 = new com.mihoyo.hyperion.views.common.CommentPopViewV4(context, null, 0, 6, null);
            commentPopViewV4.setId(commentPopViewV2.getId());
            commentPopViewV4.setVisibility(commentPopViewV2.getVisibility());
            commentPopViewV4.setZ(commentPopViewV2.getZ());
            commentPopViewV4.setLayoutParams(commentPopViewV2.getLayoutParams());
            android.view.ViewGroup.LayoutParams layoutParams = commentPopViewV4.getLayoutParams();
            android.view.ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof android.view.ViewGroup.MarginLayoutParams ? (android.view.ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = commentPopViewV4.getResources().getDimensionPixelSize(al.f1.g.N0);
                marginLayoutParams.setMarginEnd(commentPopViewV4.getResources().getDimensionPixelSize(al.f1.g.M0));
            }
            viewGroup.removeViewAt(iIndexOfChild);
            viewGroup.addView(commentPopViewV4, iIndexOfChild);
            return b(commentPopViewV4);
        }

        public a() {
        }
    }

    public /* synthetic */ C0827k(android.view.View view, lz.o oVar, kotlin.jvm.functions.Function0 function0, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(view, oVar, function0);
    }

    @D60.l
    public final kotlin.jvm.functions.Function0<Ky.N0> a() {
        return this.c;
    }

    @D60.l
    public final lz.o<com.mihoyo.hyperion.user.entities.ReplyBubble, java.lang.Integer, java.lang.String, java.lang.String, Ky.N0> b() {
        return this.b;
    }

    @D60.l
    public final android.view.View c() {
        return this.a;
    }

    public final void d(boolean z) {
        android.view.View view = this.a;
        if (view instanceof com.mihoyo.hyperion.views.common.CommentPopViewV2) {
            ((com.mihoyo.hyperion.views.common.CommentPopViewV2) view).setZ(z ? -1.0f : 0.0f);
        }
    }

    public C0827k(android.view.View view, lz.o<? super com.mihoyo.hyperion.user.entities.ReplyBubble, ? super java.lang.Integer, ? super java.lang.String, ? super java.lang.String, Ky.N0> oVar, kotlin.jvm.functions.Function0<Ky.N0> function0) {
        this.a = view;
        this.b = oVar;
        this.c = function0;
    }
}
