package com.mihoyo.hyperion.views.common;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nCommonLikeView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonLikeView.kt\ncom/mihoyo/hyperion/views/common/CommonLikeView\n+ 2 ActivityHelper.kt\ncom/mihoyo/commlib/utils/ActivityHelper\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,597:1\n41#2,16:598\n1#3:614\n*S KotlinDebug\n*F\n+ 1 CommonLikeView.kt\ncom/mihoyo/hyperion/views/common/CommonLikeView\n*L\n226#1:598,16\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class CommonLikeView extends androidx.appcompat.widget.AppCompatTextView {
    public static final int F = 8;

    @D60.l
    public java.lang.String A;
    public int B;

    @D60.l
    public com.mihoyo.hyperion.views.common.CommonLikeView.b C;
    public int D;
    public int E;

    @D60.l
    public java.lang.String a;

    @D60.l
    public java.lang.String b;

    @D60.l
    public java.lang.String c;
    public int d;

    @D60.m
    public java.lang.String e;

    @D60.l
    public kotlin.jvm.functions.Function0<java.lang.String> f;
    public boolean g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final boolean l;
    public final int m;
    public boolean n;

    @D60.l
    public java.lang.String o;
    public int p;

    @D60.l
    public java.lang.String q;

    @D60.l
    public java.lang.String r;
    public boolean s;

    @D60.l
    public com.mihoyo.hyperion.views.common.CommonLikeView.a t;

    @D60.l
    public java.lang.String u;

    @D60.l
    public java.lang.String v;

    @D60.l
    public kotlin.jvm.functions.Function1<? super java.lang.Boolean, Ky.N0> w;

    @D60.m
    public java.lang.String x;

    @D60.m
    public java.lang.String y;
    public boolean z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
        private static final /* synthetic */ com.mihoyo.hyperion.views.common.CommonLikeView.a[] $VALUES;
        public static final com.mihoyo.hyperion.views.common.CommonLikeView.a POST = new com.mihoyo.hyperion.views.common.CommonLikeView.a("POST", 0);
        public static final com.mihoyo.hyperion.views.common.CommonLikeView.a COMMENT = new com.mihoyo.hyperion.views.common.CommonLikeView.a("COMMENT", 1);
        public static final com.mihoyo.hyperion.views.common.CommonLikeView.a HOME_POST = new com.mihoyo.hyperion.views.common.CommonLikeView.a("HOME_POST", 2);
        public static final com.mihoyo.hyperion.views.common.CommonLikeView.a INSTANT = new com.mihoyo.hyperion.views.common.CommonLikeView.a("INSTANT", 3);
        public static final com.mihoyo.hyperion.views.common.CommonLikeView.a INSTANT_COMMENT = new com.mihoyo.hyperion.views.common.CommonLikeView.a("INSTANT_COMMENT", 4);

        private static final /* synthetic */ com.mihoyo.hyperion.views.common.CommonLikeView.a[] $values() {
            return new com.mihoyo.hyperion.views.common.CommonLikeView.a[]{POST, COMMENT, HOME_POST, INSTANT, INSTANT_COMMENT};
        }

        static {
            com.mihoyo.hyperion.views.common.CommonLikeView.a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = az.b.c(aVarArr$values);
        }

        private a(java.lang.String str, int i) {
        }

        @D60.l
        public static kotlin.enums.EnumEntries<com.mihoyo.hyperion.views.common.CommonLikeView.a> getEntries() {
            return $ENTRIES;
        }

        public static com.mihoyo.hyperion.views.common.CommonLikeView.a valueOf(java.lang.String str) {
            return (com.mihoyo.hyperion.views.common.CommonLikeView.a) java.lang.Enum.valueOf(com.mihoyo.hyperion.views.common.CommonLikeView.a.class, str);
        }

        public static com.mihoyo.hyperion.views.common.CommonLikeView.a[] values() {
            return (com.mihoyo.hyperion.views.common.CommonLikeView.a[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
        private static final /* synthetic */ com.mihoyo.hyperion.views.common.CommonLikeView.b[] $VALUES;
        public static final com.mihoyo.hyperion.views.common.CommonLikeView.b POST_CARD_MINI = new com.mihoyo.hyperion.views.common.CommonLikeView.b("POST_CARD_MINI", 0);

        private static final /* synthetic */ com.mihoyo.hyperion.views.common.CommonLikeView.b[] $values() {
            return new com.mihoyo.hyperion.views.common.CommonLikeView.b[]{POST_CARD_MINI};
        }

        static {
            com.mihoyo.hyperion.views.common.CommonLikeView.b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = az.b.c(bVarArr$values);
        }

        private b(java.lang.String str, int i) {
        }

        @D60.l
        public static kotlin.enums.EnumEntries<com.mihoyo.hyperion.views.common.CommonLikeView.b> getEntries() {
            return $ENTRIES;
        }

        public static com.mihoyo.hyperion.views.common.CommonLikeView.b valueOf(java.lang.String str) {
            return (com.mihoyo.hyperion.views.common.CommonLikeView.b) java.lang.Enum.valueOf(com.mihoyo.hyperion.views.common.CommonLikeView.b.class, str);
        }

        public static com.mihoyo.hyperion.views.common.CommonLikeView.b[] values() {
            return (com.mihoyo.hyperion.views.common.CommonLikeView.b[]) $VALUES.clone();
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[com.mihoyo.hyperion.views.common.CommonLikeView.a.values().length];
            try {
                iArr[com.mihoyo.hyperion.views.common.CommonLikeView.a.POST.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.hyperion.views.common.CommonLikeView.a.INSTANT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.mihoyo.hyperion.views.common.CommonLikeView.a.COMMENT.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.mihoyo.hyperion.views.common.CommonLikeView.a.INSTANT_COMMENT.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.mihoyo.hyperion.views.common.CommonLikeView.a.HOME_POST.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            a = iArr;
            int[] iArr2 = new int[com.mihoyo.hyperion.views.common.CommonLikeView.b.values().length];
            try {
                iArr2[com.mihoyo.hyperion.views.common.CommonLikeView.b.POST_CARD_MINI.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            b = iArr2;
        }
    }

    public /* synthetic */ class d extends kotlin.jvm.internal.G implements kotlin.jvm.functions.Function0<Ky.N0> {
        public d(java.lang.Object obj) {
            super(0, obj, com.mihoyo.hyperion.views.common.CommonLikeView.class, "callClick", "callClick()V", 0);
        }

        public final void M() {
            ((com.mihoyo.hyperion.views.common.CommonLikeView) ((kotlin.jvm.internal.q) this).receiver).O();
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            M();
            return Ky.N0.a;
        }
    }

    public static final class e extends com.bumptech.glide.request.target.n<android.graphics.drawable.Drawable> {
        public e() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResourceReady(android.graphics.drawable.Drawable drawable, Nc.f<? super android.graphics.drawable.Drawable> fVar) {
            kotlin.jvm.internal.K.p(drawable, "resource");
            if (com.mihoyo.hyperion.views.common.CommonLikeView.this.getGifSpeed()) {
                lf.g.a.p((Hc.c) drawable, 15);
            }
            drawable.setBounds(0, 0, com.mihoyo.hyperion.views.common.CommonLikeView.this.getDrawableWidth(), com.mihoyo.hyperion.views.common.CommonLikeView.this.getDrawableHeight());
            com.mihoyo.hyperion.views.common.CommonLikeView.this.setCompoundDrawables(drawable, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null);
            Hc.c cVar = drawable instanceof Hc.c ? (Hc.c) drawable : null;
            if (cVar != null) {
                cVar.q(1);
                cVar.start();
            }
        }
    }

    public static final class f implements kotlin.jvm.functions.Function0 {
        public static final com.mihoyo.hyperion.views.common.CommonLikeView.f a = new com.mihoyo.hyperion.views.common.CommonLikeView.f();

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final java.lang.Void invoke() {
            return null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonLikeView(@D60.l android.content.Context context) {
        this(context, null);
        kotlin.jvm.internal.K.p(context, "activity");
    }

    public static final Ky.N0 P(com.mihoyo.hyperion.views.common.CommonLikeView commonLikeView) throws Ky.J {
        commonLikeView.W();
        return Ky.N0.a;
    }

    public static final Ky.N0 Q(com.mihoyo.hyperion.views.common.CommonLikeView commonLikeView) {
        S(commonLikeView, null, 1, null);
        return Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void R(final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        android.app.Activity activity;
        if (!this.g) {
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
        Jh.f.j(Jh.f.a, activity2, (java.lang.String) null, (kotlin.jvm.functions.Function0) null, new kotlin.jvm.functions.Function1() { // from class: es.F
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.CommonLikeView.U(function0, (com.mihoyo.hyperion.model.bean.game.center.bean.GameRoleBean) obj);
            }
        }, 6, (java.lang.Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void S(com.mihoyo.hyperion.views.common.CommonLikeView commonLikeView, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkRole");
        }
        if ((i & 1) != 0) {
            function0 = new kotlin.jvm.functions.Function0() { // from class: es.C
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.views.common.CommonLikeView.T();
                }
            };
        }
        commonLikeView.R(function0);
    }

    public static final Ky.N0 T() {
        return Ky.N0.a;
    }

    public static final Ky.N0 U(kotlin.jvm.functions.Function0 function0, com.mihoyo.hyperion.model.bean.game.center.bean.GameRoleBean gameRoleBean) {
        kotlin.jvm.internal.K.p(gameRoleBean, "it");
        function0.invoke();
        return Ky.N0.a;
    }

    public static final void X(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final boolean Y(int i, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        if (i != -8002 && i != -8001) {
            return false;
        }
        com.mihoyo.hyperion.utils.AppUtils.INSTANCE.showToast(str);
        return true;
    }

    public static final Ky.N0 Z(com.mihoyo.hyperion.views.common.CommonLikeView commonLikeView, com.mihoyo.hyperion.net.model.bean.EmptyResponseBean emptyResponseBean) throws Ky.J {
        commonLikeView.y0();
        return Ky.N0.a;
    }

    public static final void a0(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 b0(com.mihoyo.hyperion.views.common.CommonLikeView commonLikeView, com.mihoyo.hyperion.net.model.bean.EmptyResponseBean emptyResponseBean) throws Ky.J {
        commonLikeView.y0();
        return Ky.N0.a;
    }

    public static final void c0(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final boolean d0(int i, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        if (i != -8002 && i != -8001) {
            return false;
        }
        com.mihoyo.hyperion.utils.AppUtils.INSTANCE.showToast(str);
        return true;
    }

    public static final Ky.N0 e0(com.mihoyo.hyperion.views.common.CommonLikeView commonLikeView, com.mihoyo.hyperion.net.model.bean.CommonResponseInfo commonResponseInfo) throws Ky.J {
        commonLikeView.y0();
        return Ky.N0.a;
    }

    public static final void f0(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 g0(com.mihoyo.hyperion.net.model.bean.EmptyResponseBean emptyResponseBean) {
        return Ky.N0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getDrawableHeight() throws Ky.J {
        if (this.E == 0) {
            setStyle(this.C);
        }
        return this.E;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getDrawableWidth() throws Ky.J {
        if (this.D == 0) {
            setStyle(this.C);
        }
        return this.D;
    }

    public static final void h0(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 i0(com.mihoyo.hyperion.views.common.CommonLikeView commonLikeView, com.mihoyo.hyperion.net.model.bean.CommonResponseInfo commonResponseInfo) throws Ky.J {
        commonLikeView.y0();
        return Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initView() {
        setGravity(16);
        setTextAppearance(getContext(), getTextAppearance());
        setCompoundDrawablePadding(Re.P.Z(3));
        setTextColor(getContext().getResources().getColorStateList(getTextColorId()));
        Re.P.o0(this, new com.mihoyo.hyperion.views.common.CommonLikeView.d(this));
    }

    public static final Ky.N0 l0(boolean z) {
        return Ky.N0.a;
    }

    public static /* synthetic */ void q0(com.mihoyo.hyperion.views.common.CommonLikeView commonLikeView, java.lang.String str, java.lang.String str2, boolean z, int i, boolean z2, com.mihoyo.hyperion.views.common.CommonLikeView.a aVar, boolean z3, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, int i2, java.lang.Object obj) throws Ky.J {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshForPostLike");
        }
        commonLikeView.p0(str, str2, z, i, z2, (i2 & 32) != 0 ? com.mihoyo.hyperion.views.common.CommonLikeView.a.POST : aVar, (i2 & 64) != 0 ? false : z3, (i2 & 128) != 0 ? "" : str3, (i2 & 256) != 0 ? "0" : str4, (i2 & 512) != 0 ? null : str5, (i2 & 1024) != 0 ? null : str6);
    }

    public static /* synthetic */ void s0(com.mihoyo.hyperion.views.common.CommonLikeView commonLikeView, boolean z, java.lang.Integer num, boolean z2, int i, java.lang.Object obj) throws Ky.J {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshLikeStatus");
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        commonLikeView.r0(z, num, z2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    /* JADX WARN: Multi-variable type inference failed */
    private final void setDrawable(boolean z) throws Ky.J {
        if (com.mihoyo.hyperion.views.common.CommonLikeView.c.b[this.C.ordinal()] != 1) {
            throw new Ky.J();
        }
        android.graphics.drawable.Drawable drawable = z ? getContext().getDrawable(getSelectedImageDrawableId()) : getContext().getDrawable(getNormalImageDrawableId());
        if (drawable != null) {
            drawable.setBounds(0, 0, getDrawableWidth(), getDrawableHeight());
        }
        setCompoundDrawables(drawable, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setLikeNumber(int i) {
        if (i < 0) {
            i = 0;
        }
        this.p = i;
        java.lang.String numbers = com.mihoyo.hyperion.utils.CommonNumberUtils.INSTANCE.formatNumbers(i);
        if (this.p == 0) {
            setText(this.o);
        } else {
            setText(numbers);
        }
    }

    public static /* synthetic */ void u0(com.mihoyo.hyperion.views.common.CommonLikeView commonLikeView, java.lang.String str, java.lang.String str2, java.lang.String str3, boolean z, int i, java.lang.String str4, java.lang.String str5, int i2, java.lang.Object obj) throws Ky.J {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshUiForCommentLike");
        }
        commonLikeView.t0(str, str2, str3, z, i, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? null : str5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O() {
        if (Qq.e.a.k0()) {
            if (com.mihoyo.hyperion.biz.login.account.AccountManager.checkUserRealName$default(com.mihoyo.hyperion.biz.login.account.AccountManager.INSTANCE, (android.content.Context) null, false, 1, (java.lang.Object) null)) {
                R(new kotlin.jvm.functions.Function0() { // from class: es.D
                    public final java.lang.Object invoke() {
                        return com.mihoyo.hyperion.views.common.CommonLikeView.P(this.a);
                    }
                });
            }
        } else {
            Xf.j jVar = Xf.j.a;
            android.content.Context context = getContext();
            kotlin.jvm.internal.K.o(context, "getContext(...)");
            Xf.j.i(jVar, context, false, new kotlin.jvm.functions.Function0() { // from class: es.E
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.views.common.CommonLikeView.Q(this.a);
                }
            }, 2, (java.lang.Object) null);
        }
    }

    public final void V() throws Ky.J {
        setLiked(false);
        setDrawable(false);
        setLikeNumber(this.p - 1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    /* JADX WARN: Multi-variable type inference failed */
    @android.annotation.SuppressLint({"CheckResult"})
    public final void W() throws Ky.J {
        int i = com.mihoyo.hyperion.views.common.CommonLikeView.c.a[this.t.ordinal()];
        if (i == 1) {
            x0(!this.n);
            if (!this.n && this.z) {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("doLikeEvent：浏览帖子接口触发");
                com.mihoyo.hyperion.track.PostTracker.a.c(this.q);
            }
            Wx.B bN0 = com.mihoyo.hyperion.post.detail.x1.n0(new com.mihoyo.hyperion.post.detail.x1(), this.q, this.n, (java.lang.String) null, this.x, this.y, 4, (java.lang.Object) null);
            final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: es.G
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.views.common.CommonLikeView.e0(this.a, (com.mihoyo.hyperion.net.model.bean.CommonResponseInfo) obj);
                }
            };
            bN0.F5(new fy.g() { // from class: es.J
                public final void accept(java.lang.Object obj) {
                    com.mihoyo.hyperion.views.common.CommonLikeView.f0(function1, obj);
                }
            }, new kn.h((kotlin.jvm.functions.Function2) null, 1, (kotlin.jvm.internal.DefaultConstructorMarker) null));
            return;
        }
        if (i == 2) {
            java.lang.String str = this.a.length() > 0 ? this.a : "InstantCard";
            java.lang.String str2 = this.e;
            if (str2 == null) {
                str2 = this.A;
            }
            java.lang.String str3 = str2;
            nq.r.F(new nq.g0(this.n ? "Unlike" : "Like", str3, str, java.lang.Integer.valueOf(this.d), (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, qq.a.a.click, this.A, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3696, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
            if (!this.n && this.z) {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("doLikeEvent：浏览动态接口触发");
                Wx.B bE = new bj.K().e(this.A);
                final kotlin.jvm.functions.Function1 function12 = new kotlin.jvm.functions.Function1() { // from class: es.K
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.mihoyo.hyperion.views.common.CommonLikeView.g0((com.mihoyo.hyperion.net.model.bean.EmptyResponseBean) obj);
                    }
                };
                bE.F5(new fy.g() { // from class: es.L
                    public final void accept(java.lang.Object obj) {
                        com.mihoyo.hyperion.views.common.CommonLikeView.h0(function12, obj);
                    }
                }, new kn.q(kn.r.ONLY_NOT_SHOW_WAF_ERROR, (kotlin.jvm.functions.Function2) null, 2, (kotlin.jvm.internal.DefaultConstructorMarker) null));
            }
            Wx.B b2 = bj.K.b(new bj.K(), this.A, !this.n, (java.lang.String) null, 4, (java.lang.Object) null);
            final kotlin.jvm.functions.Function1 function13 = new kotlin.jvm.functions.Function1() { // from class: es.M
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.views.common.CommonLikeView.i0(this.a, (com.mihoyo.hyperion.net.model.bean.CommonResponseInfo) obj);
                }
            };
            b2.F5(new fy.g() { // from class: es.N
                public final void accept(java.lang.Object obj) {
                    com.mihoyo.hyperion.views.common.CommonLikeView.X(function13, obj);
                }
            }, new kn.h(new kotlin.jvm.functions.Function2() { // from class: es.y
                public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                    return java.lang.Boolean.valueOf(com.mihoyo.hyperion.views.common.CommonLikeView.Y(((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
                }
            }));
            return;
        }
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    throw new Ky.J();
                }
                com.mihoyo.hyperion.post.detail.PostDetailActivity.a aVar = com.mihoyo.hyperion.post.detail.PostDetailActivity.n;
                android.content.Context context = getContext();
                kotlin.jvm.internal.K.o(context, "getContext(...)");
                com.mihoyo.hyperion.post.detail.PostDetailActivity.a.f(aVar, context, this.q, (java.lang.String) null, 0, false, false, (java.lang.String) null, 0, (com.mihoyo.hyperion.kit.share.Share.c.a) null, (java.lang.String) null, false, (java.lang.String) null, (java.lang.String) null, (android.os.Bundle) null, false, false, 0, (java.lang.String) null, (com.mihoyo.hyperion.model.bean.common.PostCardBean) null, (java.lang.String) null, 1048572, (java.lang.Object) null);
                Ky.N0 n0 = Ky.N0.a;
                return;
            }
            java.lang.String str4 = this.n ? "Unlike" : "Like";
            java.lang.String str5 = this.u;
            java.lang.String str6 = this.e;
            if (str6 == null) {
                str6 = this.q;
            }
            nq.r.F(new nq.g0(str4, str6, "Comment", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, str5, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3832, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
            Wx.B bW = new aj.h().w(this.A, this.u, this.n);
            final kotlin.jvm.functions.Function1 function14 = new kotlin.jvm.functions.Function1() { // from class: es.B
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.views.common.CommonLikeView.b0(this.a, (com.mihoyo.hyperion.net.model.bean.EmptyResponseBean) obj);
                }
            };
            bW.F5(new fy.g() { // from class: es.H
                public final void accept(java.lang.Object obj) {
                    com.mihoyo.hyperion.views.common.CommonLikeView.c0(function14, obj);
                }
            }, new kn.h(new kotlin.jvm.functions.Function2() { // from class: es.I
                public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                    return java.lang.Boolean.valueOf(com.mihoyo.hyperion.views.common.CommonLikeView.d0(((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
                }
            }));
            return;
        }
        Wx.B bK0 = new com.mihoyo.hyperion.post.detail.x1().k0(this.q, this.u, this.n, this.x, this.y);
        final kotlin.jvm.functions.Function1 function15 = new kotlin.jvm.functions.Function1() { // from class: es.z
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.CommonLikeView.Z(this.a, (com.mihoyo.hyperion.net.model.bean.EmptyResponseBean) obj);
            }
        };
        bK0.F5(new fy.g() { // from class: es.A
            public final void accept(java.lang.Object obj) {
                com.mihoyo.hyperion.views.common.CommonLikeView.a0(function15, obj);
            }
        }, new kn.h((kotlin.jvm.functions.Function2) null, 1, (kotlin.jvm.internal.DefaultConstructorMarker) null));
        java.lang.String str7 = this.u;
        java.lang.String str8 = this.n ? "Unlike" : "Like";
        qq.a.a aVar2 = qq.a.a.click;
        java.lang.String str9 = this.b.length() > 0 ? this.b : "Comment";
        java.lang.String str10 = this.c.length() > 0 ? this.c : this.u;
        nq.g0 g0Var = new nq.g0(str8, str10, str9, java.lang.Integer.valueOf(this.d), (java.lang.String) null, Ny.o0.M(new Ky.V[]{Ky.r0.a("commentId", this.u)}), Ny.o0.M(new Ky.V[]{Ky.r0.a("game_id", this.r)}), aVar2, str7, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3600, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        if (this.s) {
            g0Var.f().put("post_type", "Recommend");
        }
        java.lang.String str11 = this.x;
        if (str11 != null) {
            if (str11.length() <= 0) {
                str11 = null;
            }
            if (str11 != null) {
                g0Var.f().put("post_request_id", str11);
            }
        }
        java.lang.String str12 = this.y;
        if (str12 != null) {
            if (str12.length() <= 0) {
                str12 = null;
            }
            if (str12 != null) {
                g0Var.f().put("prev_post_request_id", str12);
            }
        }
        nq.r.F(g0Var, (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
        Ky.N0 n02 = Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void draw(@D60.l android.graphics.Canvas canvas) {
        kotlin.jvm.internal.K.p(canvas, "canvas");
        try {
            super/*android.view.View*/.draw(canvas);
        } catch (java.lang.Exception e2) {
            e2.printStackTrace();
        }
    }

    @D60.l
    public final java.lang.String getCommentModuleId() {
        return this.c;
    }

    @D60.l
    public final java.lang.String getCommentModuleName() {
        return this.b;
    }

    public int getGifDrawableId() {
        return this.k;
    }

    public boolean getGifSpeed() {
        return this.l;
    }

    @D60.l
    public final java.lang.String getLikeTextFor0() {
        return this.o;
    }

    public final boolean getNeedCheckRoleBind() {
        return this.g;
    }

    public int getNormalImageDrawableId() {
        return this.h;
    }

    @D60.l
    public final java.lang.String getPostModuleName() {
        return this.a;
    }

    public int getSelectedImageDrawableId() {
        return this.i;
    }

    public int getTextAppearance() {
        return this.m;
    }

    public int getTextColorId() {
        return this.j;
    }

    public final int getTrackIndex() {
        return this.d;
    }

    @D60.m
    public final java.lang.String getTrackModuleId() {
        return this.e;
    }

    @D60.l
    public final kotlin.jvm.functions.Function0<java.lang.String> getTrackRcmdReason() {
        return this.f;
    }

    public final void j0() throws Ky.J {
        setLiked(true);
        setDrawable(true);
        setLikeNumber(this.p + 1);
    }

    public final boolean k0() {
        return this.n;
    }

    public final void m0(@D60.l kotlin.jvm.functions.Function1<? super java.lang.Boolean, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(function1, "onLikeStatusChangeListener");
        this.w = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n0() throws Ky.J {
        int gifDrawableId = getGifDrawableId();
        if (gifDrawableId == 0) {
            setDrawable(true);
            return;
        }
        Ge.g gVarI2 = Ge.e.k(this).h0(java.lang.Integer.valueOf(gifDrawableId)).I2(true);
        vc.j jVar = vc.j.d;
        kotlin.jvm.internal.K.o(jVar, "RESOURCE");
        gVarI2.S1(jVar).i1(new com.mihoyo.hyperion.views.common.CommonLikeView.e());
    }

    public final void o0(@D60.l java.lang.String str, boolean z, int i, boolean z2) throws Ky.J {
        kotlin.jvm.internal.K.p(str, "instantId");
        this.A = str;
        setLiked(z);
        setLikeNumber(i);
        this.t = com.mihoyo.hyperion.views.common.CommonLikeView.a.INSTANT;
        this.z = z2;
        setDrawable(z);
    }

    public final void p0(@D60.l java.lang.String str, @D60.l java.lang.String str2, boolean z, int i, boolean z2, @D60.l com.mihoyo.hyperion.views.common.CommonLikeView.a aVar, boolean z3, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.m java.lang.String str5, @D60.m java.lang.String str6) throws Ky.J {
        kotlin.jvm.internal.K.p(str, "postId_");
        kotlin.jvm.internal.K.p(str2, "gameId");
        kotlin.jvm.internal.K.p(aVar, "mCardType");
        kotlin.jvm.internal.K.p(str3, "dataBox");
        kotlin.jvm.internal.K.p(str4, "likeTextFor0");
        this.q = str;
        this.r = str2;
        this.s = z3;
        setLiked(z);
        this.t = aVar;
        this.o = str4;
        setLikeNumber(i);
        this.v = str3;
        this.z = z2;
        this.x = str5;
        this.y = str6;
        setDrawable(z);
    }

    public final void r0(boolean z, @D60.m java.lang.Integer num, boolean z2) throws Ky.J {
        int iIntValue;
        if (this.t == com.mihoyo.hyperion.views.common.CommonLikeView.a.HOME_POST) {
            setLiked(false);
        } else {
            setLiked(z);
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = (z ? 1 : -1) + this.p;
        }
        setLikeNumber(iIntValue);
        boolean z3 = this.n;
        if (!z3 || z2) {
            setDrawable(z3);
        } else {
            n0();
        }
    }

    public final void setCommentModuleId(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.c = str;
    }

    public final void setCommentModuleName(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.b = str;
    }

    public final void setLikeTextFor0(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.o = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setLiked(boolean z) {
        setSelected(z);
        this.n = z;
    }

    public final void setNeedCheckRoleBind(boolean z) {
        this.g = z;
    }

    public final void setPostModuleName(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.a = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setStyle(@D60.l com.mihoyo.hyperion.views.common.CommonLikeView.b bVar) throws Ky.J {
        kotlin.jvm.internal.K.p(bVar, "style");
        this.C = bVar;
        if (com.mihoyo.hyperion.views.common.CommonLikeView.c.b[bVar.ordinal()] != 1) {
            throw new Ky.J();
        }
        android.graphics.drawable.Drawable drawable = getContext().getDrawable(getNormalImageDrawableId());
        java.lang.Integer numValueOf = drawable != null ? java.lang.Integer.valueOf(drawable.getIntrinsicWidth()) : null;
        kotlin.jvm.internal.K.m(numValueOf);
        this.D = numValueOf.intValue();
        this.E = drawable.getIntrinsicHeight();
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        setCompoundDrawables(drawable, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null);
        setGravity(16);
        setCompoundDrawablePadding(Re.P.Z(3));
        android.view.ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        setLayoutParams(layoutParams);
        setTextColor(getContext().getResources().getColorStateList(getTextColorId()));
    }

    public final void setTrackIndex(int i) {
        this.d = i;
    }

    public final void setTrackModuleId(@D60.m java.lang.String str) {
        this.e = str;
    }

    public final void setTrackRcmdReason(@D60.l kotlin.jvm.functions.Function0<java.lang.String> function0) {
        kotlin.jvm.internal.K.p(function0, "<set-?>");
        this.f = function0;
    }

    public final void t0(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, boolean z, int i, @D60.m java.lang.String str4, @D60.m java.lang.String str5) throws Ky.J {
        kotlin.jvm.internal.K.p(str, "postId_");
        kotlin.jvm.internal.K.p(str2, "gameId");
        kotlin.jvm.internal.K.p(str3, "commentId_");
        this.u = str3;
        this.q = str;
        this.r = str2;
        setLiked(z);
        this.t = com.mihoyo.hyperion.views.common.CommonLikeView.a.COMMENT;
        this.o = "赞";
        setLikeNumber(i);
        this.x = str4;
        this.y = str5;
        setDrawable(z);
    }

    public final void v0(@D60.l java.lang.String str, @D60.l java.lang.String str2, boolean z, int i) throws Ky.J {
        kotlin.jvm.internal.K.p(str, "instantId_");
        kotlin.jvm.internal.K.p(str2, "commentId_");
        this.u = str2;
        this.A = str;
        setLiked(z);
        this.t = com.mihoyo.hyperion.views.common.CommonLikeView.a.INSTANT_COMMENT;
        this.o = "赞";
        setLikeNumber(i);
        setDrawable(this.n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w0() {
        android.view.ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        setGravity(this.B == 0 ? 16 : 1);
        setLayoutParams(layoutParams);
    }

    public final void x0(boolean z) {
        java.lang.String str = this.a.length() > 0 ? this.a : "PostCard";
        java.lang.String str2 = this.q;
        java.lang.String str3 = z ? "Like" : "Unlike";
        qq.a.a aVar = qq.a.a.click;
        java.lang.String str4 = this.e;
        nq.g0 g0Var = new nq.g0(str3, str4 == null ? str2 : str4, str, java.lang.Integer.valueOf(this.d), (java.lang.String) null, (java.util.HashMap) null, Ny.o0.M(new Ky.V[]{Ky.r0.a("game_id", this.r)}), aVar, str2, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3632, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        if (this.s) {
            g0Var.f().put("post_type", "Recommend");
        }
        if (this.v.length() > 0) {
            g0Var.f().put("databox", this.v);
        }
        java.lang.String str5 = (java.lang.String) this.f.invoke();
        if (str5 != null) {
            g0Var.f().put("rcmd_reason", str5);
        }
        java.lang.String str6 = this.x;
        if (str6 != null) {
            if (str6.length() <= 0) {
                str6 = null;
            }
            if (str6 != null) {
                g0Var.f().put("post_request_id", str6);
            }
        }
        java.lang.String str7 = this.y;
        if (str7 != null) {
            if (str7.length() <= 0) {
                str7 = null;
            }
            if (str7 != null) {
                g0Var.f().put("prev_post_request_id", str7);
            }
        }
        nq.r.F(g0Var, (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
    }

    public final void y0() throws Ky.J {
        setLiked(!this.n);
        if (this.n) {
            setLikeNumber(this.p + 1);
        } else {
            setLikeNumber(this.p - 1);
        }
        s0(this, this.n, java.lang.Integer.valueOf(this.p), false, 4, null);
        this.w.invoke(java.lang.Boolean.valueOf(this.n));
        if (this.t == com.mihoyo.hyperion.views.common.CommonLikeView.a.POST) {
            com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.post(new com.mihoyo.hyperion.model.event.PostUpvoteTypeChangeEvent(this.q, Mj.a.a.a(this.n), (java.lang.Integer) null, 4, (kotlin.jvm.internal.DefaultConstructorMarker) null));
        }
        if (this.t == com.mihoyo.hyperion.views.common.CommonLikeView.a.INSTANT) {
            com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.post(new com.mihoyo.hyperion.model.event.InstantUpvoteTypeChangeEvent(this.A, Mj.a.a.a(this.n), (java.lang.Integer) null, 4, (kotlin.jvm.internal.DefaultConstructorMarker) null));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonLikeView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.K.p(context, "activity");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonLikeView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "activity");
        this.a = "";
        this.b = "";
        this.c = "";
        this.f = com.mihoyo.hyperion.views.common.CommonLikeView.f.a;
        this.h = al.f1.h.Qx;
        this.i = al.f1.h.Sx;
        this.j = al.f1.f.sk;
        this.k = al.f1.h.o1;
        this.l = true;
        this.m = al.f1.s.qb;
        this.o = "0";
        this.q = "";
        this.r = "0";
        this.t = com.mihoyo.hyperion.views.common.CommonLikeView.a.POST;
        this.u = "";
        this.v = "";
        this.w = new kotlin.jvm.functions.Function1() { // from class: es.x
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.CommonLikeView.l0(((java.lang.Boolean) obj).booleanValue());
            }
        };
        this.A = "";
        this.C = com.mihoyo.hyperion.views.common.CommonLikeView.b.POST_CARD_MINI;
        initView();
    }
}
