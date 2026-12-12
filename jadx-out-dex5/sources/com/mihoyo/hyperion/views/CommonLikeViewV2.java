package com.mihoyo.hyperion.views;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nCommonLikeViewV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonLikeViewV2.kt\ncom/mihoyo/hyperion/views/CommonLikeViewV2\n+ 2 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 6 ActivityHelper.kt\ncom/mihoyo/commlib/utils/ActivityHelper\n*L\n1#1,792:1\n18#2:793\n256#3,2:794\n256#3,2:796\n256#3,2:799\n256#3,2:801\n256#3,2:803\n256#3,2:822\n256#3,2:824\n1#4:798\n46#5:805\n41#6,16:806\n*S KotlinDebug\n*F\n+ 1 CommonLikeViewV2.kt\ncom/mihoyo/hyperion/views/CommonLikeViewV2\n*L\n80#1:793\n208#1:794,2\n209#1:796,2\n241#1:799,2\n245#1:801,2\n246#1:803,2\n567#1:822,2\n577#1:824,2\n247#1:805\n317#1:806,16\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class CommonLikeViewV2 extends android.widget.FrameLayout {
    public static final int K = 8;

    @D60.l
    public java.lang.String A;

    @D60.l
    public java.lang.String B;

    @D60.l
    public kotlin.jvm.functions.Function1<? super java.lang.Boolean, Ky.N0> C;

    @D60.m
    public java.lang.String D;

    @D60.m
    public java.lang.String E;
    public boolean F;

    @D60.l
    public java.lang.String G;

    @D60.l
    public com.mihoyo.hyperion.views.CommonLikeViewV2.b H;
    public int I;
    public int J;

    @D60.l
    public final kotlin.Lazy a;

    @D60.l
    public java.lang.String b;

    @D60.l
    public java.lang.String c;

    @D60.l
    public java.lang.String d;
    public int e;

    @D60.m
    public java.lang.String f;

    @D60.l
    public kotlin.jvm.functions.Function0<java.lang.String> g;
    public boolean h;

    @D60.m
    public com.mihoyo.hyperion.comment.v2.common.CommentDislikeViewV2 i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;

    @D60.l
    public final java.lang.String o;

    @D60.m
    public com.mihoyo.hyperion.kit.ui.views.F p;
    public boolean q;
    public final boolean r;
    public final int s;
    public boolean t;

    @D60.l
    public java.lang.String u;
    public int v;

    @D60.l
    public java.lang.String w;

    @D60.l
    public java.lang.String x;
    public boolean y;

    @D60.l
    public com.mihoyo.hyperion.views.CommonLikeViewV2.a z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
        private static final /* synthetic */ com.mihoyo.hyperion.views.CommonLikeViewV2.a[] $VALUES;
        public static final com.mihoyo.hyperion.views.CommonLikeViewV2.a POST = new com.mihoyo.hyperion.views.CommonLikeViewV2.a("POST", 0);
        public static final com.mihoyo.hyperion.views.CommonLikeViewV2.a COMMENT = new com.mihoyo.hyperion.views.CommonLikeViewV2.a("COMMENT", 1);
        public static final com.mihoyo.hyperion.views.CommonLikeViewV2.a HOME_POST = new com.mihoyo.hyperion.views.CommonLikeViewV2.a("HOME_POST", 2);
        public static final com.mihoyo.hyperion.views.CommonLikeViewV2.a INSTANT = new com.mihoyo.hyperion.views.CommonLikeViewV2.a("INSTANT", 3);
        public static final com.mihoyo.hyperion.views.CommonLikeViewV2.a INSTANT_COMMENT = new com.mihoyo.hyperion.views.CommonLikeViewV2.a("INSTANT_COMMENT", 4);

        private static final /* synthetic */ com.mihoyo.hyperion.views.CommonLikeViewV2.a[] $values() {
            return new com.mihoyo.hyperion.views.CommonLikeViewV2.a[]{POST, COMMENT, HOME_POST, INSTANT, INSTANT_COMMENT};
        }

        static {
            com.mihoyo.hyperion.views.CommonLikeViewV2.a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = az.b.c(aVarArr$values);
        }

        private a(java.lang.String str, int i) {
        }

        @D60.l
        public static kotlin.enums.EnumEntries<com.mihoyo.hyperion.views.CommonLikeViewV2.a> getEntries() {
            return $ENTRIES;
        }

        public static com.mihoyo.hyperion.views.CommonLikeViewV2.a valueOf(java.lang.String str) {
            return (com.mihoyo.hyperion.views.CommonLikeViewV2.a) java.lang.Enum.valueOf(com.mihoyo.hyperion.views.CommonLikeViewV2.a.class, str);
        }

        public static com.mihoyo.hyperion.views.CommonLikeViewV2.a[] values() {
            return (com.mihoyo.hyperion.views.CommonLikeViewV2.a[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
        private static final /* synthetic */ com.mihoyo.hyperion.views.CommonLikeViewV2.b[] $VALUES;
        public static final com.mihoyo.hyperion.views.CommonLikeViewV2.b POST_CARD_MINI = new com.mihoyo.hyperion.views.CommonLikeViewV2.b("POST_CARD_MINI", 0);

        private static final /* synthetic */ com.mihoyo.hyperion.views.CommonLikeViewV2.b[] $values() {
            return new com.mihoyo.hyperion.views.CommonLikeViewV2.b[]{POST_CARD_MINI};
        }

        static {
            com.mihoyo.hyperion.views.CommonLikeViewV2.b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = az.b.c(bVarArr$values);
        }

        private b(java.lang.String str, int i) {
        }

        @D60.l
        public static kotlin.enums.EnumEntries<com.mihoyo.hyperion.views.CommonLikeViewV2.b> getEntries() {
            return $ENTRIES;
        }

        public static com.mihoyo.hyperion.views.CommonLikeViewV2.b valueOf(java.lang.String str) {
            return (com.mihoyo.hyperion.views.CommonLikeViewV2.b) java.lang.Enum.valueOf(com.mihoyo.hyperion.views.CommonLikeViewV2.b.class, str);
        }

        public static com.mihoyo.hyperion.views.CommonLikeViewV2.b[] values() {
            return (com.mihoyo.hyperion.views.CommonLikeViewV2.b[]) $VALUES.clone();
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[com.mihoyo.hyperion.views.CommonLikeViewV2.a.values().length];
            try {
                iArr[com.mihoyo.hyperion.views.CommonLikeViewV2.a.POST.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.hyperion.views.CommonLikeViewV2.a.INSTANT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.mihoyo.hyperion.views.CommonLikeViewV2.a.COMMENT.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.mihoyo.hyperion.views.CommonLikeViewV2.a.INSTANT_COMMENT.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.mihoyo.hyperion.views.CommonLikeViewV2.a.HOME_POST.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            a = iArr;
            int[] iArr2 = new int[com.mihoyo.hyperion.views.CommonLikeViewV2.b.values().length];
            try {
                iArr2[com.mihoyo.hyperion.views.CommonLikeViewV2.b.POST_CARD_MINI.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            b = iArr2;
        }
    }

    public /* synthetic */ class d extends kotlin.jvm.internal.G implements kotlin.jvm.functions.Function0<Ky.N0> {
        public d(java.lang.Object obj) {
            super(0, obj, com.mihoyo.hyperion.views.CommonLikeViewV2.class, "callClick", "callClick()V", 0);
        }

        public final void M() {
            ((com.mihoyo.hyperion.views.CommonLikeViewV2) ((kotlin.jvm.internal.q) this).receiver).B();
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
            if (com.mihoyo.hyperion.views.CommonLikeViewV2.this.getGifSpeed()) {
                lf.g.a.p((Hc.c) drawable, 15);
            }
            drawable.setBounds(0, 0, com.mihoyo.hyperion.views.CommonLikeViewV2.this.getDrawableWidth(), com.mihoyo.hyperion.views.CommonLikeViewV2.this.getDrawableHeight());
            com.mihoyo.hyperion.views.CommonLikeViewV2.this.getBinding().b.setImageDrawable(drawable);
            Hc.c cVar = drawable instanceof Hc.c ? (Hc.c) drawable : null;
            if (cVar != null) {
                cVar.q(1);
                cVar.start();
            }
        }
    }

    @kotlin.jvm.internal.r0({"SMAP\nCommonLikeViewV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonLikeViewV2.kt\ncom/mihoyo/hyperion/views/CommonLikeViewV2$playPag$3$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,792:1\n256#2,2:793\n*S KotlinDebug\n*F\n+ 1 CommonLikeViewV2.kt\ncom/mihoyo/hyperion/views/CommonLikeViewV2$playPag$3$1\n*L\n257#1:793,2\n*E\n"})
    public static final class f implements org.libpag.PAGImageView.PAGImageViewListener {
        public f() {
        }

        @Override // org.libpag.PAGImageView.PAGImageViewListener
        public void onAnimationCancel(org.libpag.PAGImageView pAGImageView) {
        }

        @Override // org.libpag.PAGImageView.PAGImageViewListener
        public void onAnimationEnd(org.libpag.PAGImageView pAGImageView) {
        }

        @Override // org.libpag.PAGImageView.PAGImageViewListener
        public void onAnimationRepeat(org.libpag.PAGImageView pAGImageView) {
        }

        @Override // org.libpag.PAGImageView.PAGImageViewListener
        public void onAnimationStart(org.libpag.PAGImageView pAGImageView) throws Ky.J {
            com.mihoyo.hyperion.views.CommonLikeViewV2.this.setDrawable(true);
            androidx.appcompat.widget.AppCompatImageView appCompatImageView = com.mihoyo.hyperion.views.CommonLikeViewV2.this.getBinding().b;
            kotlin.jvm.internal.K.o(appCompatImageView, "imageView");
            appCompatImageView.setVisibility(8);
        }

        @Override // org.libpag.PAGImageView.PAGImageViewListener
        public void onAnimationUpdate(org.libpag.PAGImageView pAGImageView) {
        }
    }

    @kotlin.jvm.internal.r0({"SMAP\nViewBindingHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt$lazyBind$4\n+ 2 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt\n*L\n1#1,115:1\n38#2:116\n63#2,24:117\n*S KotlinDebug\n*F\n+ 1 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt$lazyBind$4\n*L\n18#1:116\n18#1:117,24\n*E\n"})
    public static final class g implements kotlin.jvm.functions.Function0<cl.Q6> {
        public final /* synthetic */ android.view.ViewGroup a;
        public final /* synthetic */ boolean b;

        public g(android.view.ViewGroup viewGroup, boolean z) {
            this.a = viewGroup;
            this.b = z;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final cl.Q6 invoke() throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            android.view.ViewGroup viewGroup = this.a;
            boolean z = this.b;
            android.view.LayoutInflater layoutInflaterFrom = android.view.LayoutInflater.from(viewGroup.getContext());
            kotlin.jvm.internal.K.o(layoutInflaterFrom, "from(...)");
            java.lang.Object objInvoke = cl.Q6.class.getMethod("b", android.view.LayoutInflater.class, android.view.ViewGroup.class, java.lang.Boolean.TYPE).invoke(null, layoutInflaterFrom, viewGroup, java.lang.Boolean.FALSE);
            if (objInvoke instanceof cl.Q6) {
                if (z) {
                    viewGroup.addView(((q5.b) objInvoke).getRoot());
                }
                return (q5.b) objInvoke;
            }
            throw new android.view.InflateException("Cant inflate ViewBinding " + cl.Q6.class.getName());
        }
    }

    public static final class h implements kotlin.jvm.functions.Function0 {
        public static final com.mihoyo.hyperion.views.CommonLikeViewV2.h a = new com.mihoyo.hyperion.views.CommonLikeViewV2.h();

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final java.lang.Void invoke() {
            return null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonLikeViewV2(@D60.l android.content.Context context) {
        this(context, null);
        kotlin.jvm.internal.K.p(context, "activity");
    }

    public static final Ky.N0 C(com.mihoyo.hyperion.views.CommonLikeViewV2 commonLikeViewV2) throws Ky.J {
        commonLikeViewV2.K();
        return Ky.N0.a;
    }

    public static final Ky.N0 D(com.mihoyo.hyperion.views.CommonLikeViewV2 commonLikeViewV2) {
        F(commonLikeViewV2, null, 1, null);
        return Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void F(com.mihoyo.hyperion.views.CommonLikeViewV2 commonLikeViewV2, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkRole");
        }
        if ((i & 1) != 0) {
            function0 = new kotlin.jvm.functions.Function0() { // from class: ds.K
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.views.CommonLikeViewV2.G();
                }
            };
        }
        commonLikeViewV2.E(function0);
    }

    public static final Ky.N0 G() {
        return Ky.N0.a;
    }

    public static final Ky.N0 H(kotlin.jvm.functions.Function0 function0, com.mihoyo.hyperion.model.bean.game.center.bean.GameRoleBean gameRoleBean) {
        kotlin.jvm.internal.K.p(gameRoleBean, "it");
        function0.invoke();
        return Ky.N0.a;
    }

    public static final Ky.N0 L(com.mihoyo.hyperion.views.CommonLikeViewV2 commonLikeViewV2, com.mihoyo.hyperion.net.model.bean.CommonResponseInfo commonResponseInfo) {
        commonLikeViewV2.C.invoke(java.lang.Boolean.valueOf(commonLikeViewV2.t));
        com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.post(new com.mihoyo.hyperion.model.event.PostUpvoteTypeChangeEvent(commonLikeViewV2.w, Mj.a.a.a(commonLikeViewV2.t), (java.lang.Integer) null, 4, (kotlin.jvm.internal.DefaultConstructorMarker) null));
        return Ky.N0.a;
    }

    public static final void M(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final boolean N(com.mihoyo.hyperion.views.CommonLikeViewV2 commonLikeViewV2, boolean z, int i, boolean z2, int i2, java.lang.String str) throws Ky.J {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        commonLikeViewV2.o0(z, i, z2);
        return false;
    }

    public static final Ky.N0 O(com.mihoyo.hyperion.net.model.bean.EmptyResponseBean emptyResponseBean) {
        return Ky.N0.a;
    }

    public static final void P(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 Q(com.mihoyo.hyperion.views.CommonLikeViewV2 commonLikeViewV2, com.mihoyo.hyperion.net.model.bean.CommonResponseInfo commonResponseInfo) {
        commonLikeViewV2.C.invoke(java.lang.Boolean.valueOf(commonLikeViewV2.t));
        com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.post(new com.mihoyo.hyperion.model.event.InstantUpvoteTypeChangeEvent(commonLikeViewV2.G, Mj.a.a.a(commonLikeViewV2.t), (java.lang.Integer) null, 4, (kotlin.jvm.internal.DefaultConstructorMarker) null));
        return Ky.N0.a;
    }

    public static final void R(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final boolean S(com.mihoyo.hyperion.views.CommonLikeViewV2 commonLikeViewV2, boolean z, int i, boolean z2, int i2, java.lang.String str) throws Ky.J {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        commonLikeViewV2.o0(z, i, z2);
        if (i2 != -8002 && i2 != -8001) {
            return false;
        }
        com.mihoyo.hyperion.utils.AppUtils.INSTANCE.showToast(str);
        return true;
    }

    public static final Ky.N0 T(com.mihoyo.hyperion.views.CommonLikeViewV2 commonLikeViewV2, com.mihoyo.hyperion.net.model.bean.EmptyResponseBean emptyResponseBean) {
        commonLikeViewV2.C.invoke(java.lang.Boolean.valueOf(commonLikeViewV2.t));
        return Ky.N0.a;
    }

    public static final void U(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final boolean V(com.mihoyo.hyperion.views.CommonLikeViewV2 commonLikeViewV2, boolean z, int i, boolean z2, int i2, java.lang.String str) throws Ky.J {
        kotlin.jvm.internal.K.p(str, "<unused var>");
        commonLikeViewV2.o0(z, i, z2);
        return false;
    }

    public static final Ky.N0 W(com.mihoyo.hyperion.views.CommonLikeViewV2 commonLikeViewV2, com.mihoyo.hyperion.net.model.bean.EmptyResponseBean emptyResponseBean) {
        commonLikeViewV2.C.invoke(java.lang.Boolean.valueOf(commonLikeViewV2.t));
        return Ky.N0.a;
    }

    public static final void X(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final boolean Y(com.mihoyo.hyperion.views.CommonLikeViewV2 commonLikeViewV2, boolean z, int i, boolean z2, int i2, java.lang.String str) throws Ky.J {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        commonLikeViewV2.o0(z, i, z2);
        if (i2 != -8002 && i2 != -8001) {
            return false;
        }
        com.mihoyo.hyperion.utils.AppUtils.INSTANCE.showToast(str);
        return true;
    }

    public static final Ky.N0 c0(boolean z) {
        return Ky.N0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final cl.Q6 getBinding() {
        return (cl.Q6) this.a.getValue();
    }

    private final int getCurrentNormalIcon() {
        return this.q ? al.f1.h.LD : getNormalImageDrawableId();
    }

    private final int getCurrentSelectedIcon() {
        return this.q ? al.f1.h.hD : getSelectedImageDrawableId();
    }

    private final int getCurrentTextColorId() {
        return this.q ? al.f1.f.qk : getTextColorId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getDrawableHeight() throws Ky.J {
        if (this.J == 0) {
            setStyle(this.H);
        }
        return this.J;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getDrawableWidth() throws Ky.J {
        if (this.I == 0) {
            setStyle(this.H);
        }
        return this.I;
    }

    public static /* synthetic */ void i0(com.mihoyo.hyperion.views.CommonLikeViewV2 commonLikeViewV2, java.lang.String str, java.lang.String str2, boolean z, int i, boolean z2, com.mihoyo.hyperion.views.CommonLikeViewV2.a aVar, boolean z3, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, int i2, java.lang.Object obj) throws Ky.J {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshForPostLike");
        }
        commonLikeViewV2.h0(str, str2, z, i, z2, (i2 & 32) != 0 ? com.mihoyo.hyperion.views.CommonLikeViewV2.a.POST : aVar, (i2 & 64) != 0 ? false : z3, (i2 & 128) != 0 ? "" : str3, (i2 & 256) != 0 ? "0" : str4, (i2 & 512) != 0 ? null : str5, (i2 & 1024) != 0 ? null : str6);
    }

    public static /* synthetic */ void k0(com.mihoyo.hyperion.views.CommonLikeViewV2 commonLikeViewV2, boolean z, java.lang.Integer num, boolean z2, int i, java.lang.Object obj) throws Ky.J {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshLikeStatus");
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        commonLikeViewV2.j0(z, num, z2);
    }

    public static /* synthetic */ void m0(com.mihoyo.hyperion.views.CommonLikeViewV2 commonLikeViewV2, java.lang.String str, java.lang.String str2, java.lang.String str3, boolean z, int i, java.lang.String str4, java.lang.String str5, int i2, java.lang.Object obj) throws Ky.J {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshUiForCommentLike");
        }
        commonLikeViewV2.l0(str, str2, str3, z, i, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? null : str5);
    }

    public static final Ky.N0 p0(com.mihoyo.hyperion.views.CommonLikeViewV2 commonLikeViewV2) throws Ky.J {
        commonLikeViewV2.setStyle(commonLikeViewV2.H);
        commonLikeViewV2.setDrawable(commonLikeViewV2.t);
        return Ky.N0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    public final void setDrawable(boolean z) throws Ky.J {
        android.content.res.ColorStateList colorStateListValueOf;
        android.graphics.drawable.Drawable drawable;
        com.mihoyo.hyperion.kit.ui.views.F f2 = this.p;
        if (f2 != null) {
            f2.e();
        }
        if (com.mihoyo.hyperion.views.CommonLikeViewV2.c.b[this.H.ordinal()] != 1) {
            throw new Ky.J();
        }
        androidx.appcompat.widget.AppCompatImageView appCompatImageView = getBinding().b;
        kotlin.jvm.internal.K.o(appCompatImageView, "imageView");
        appCompatImageView.setVisibility(0);
        androidx.appcompat.widget.AppCompatImageView appCompatImageView2 = getBinding().b;
        if (this.q) {
            colorStateListValueOf = android.content.res.ColorStateList.valueOf(getContext().getColor(z ? al.f1.f.Ik : al.f1.f.e3));
        } else {
            colorStateListValueOf = null;
        }
        appCompatImageView2.setImageTintList(colorStateListValueOf);
        if (z) {
            drawable = getContext().getDrawable(getCurrentSelectedIcon());
        } else {
            android.widget.FrameLayout frameLayout = getBinding().c;
            kotlin.jvm.internal.K.o(frameLayout, "pagGroup");
            frameLayout.setVisibility(8);
            drawable = getContext().getDrawable(getCurrentNormalIcon());
        }
        if (drawable != null) {
            drawable.setBounds(0, 0, getDrawableWidth(), getDrawableHeight());
        }
        getBinding().b.setImageDrawable(drawable);
    }

    private final void setLikeNumber(int i) {
        if (i < 0) {
            i = 0;
        }
        this.v = i;
        java.lang.String numbers = com.mihoyo.hyperion.utils.CommonNumberUtils.INSTANCE.formatNumbers(i);
        if (this.v == 0) {
            getBinding().d.setText(this.u);
        } else {
            getBinding().d.setText(numbers);
        }
    }

    public final void A(@D60.l com.mihoyo.hyperion.comment.v2.common.CommentDislikeViewV2 commentDislikeViewV2) {
        kotlin.jvm.internal.K.p(commentDislikeViewV2, "dislikeView");
        this.i = commentDislikeViewV2;
        commentDislikeViewV2.p(this);
    }

    public final void B() {
        if (Qq.e.a.k0()) {
            if (com.mihoyo.hyperion.biz.login.account.AccountManager.checkUserRealName$default(com.mihoyo.hyperion.biz.login.account.AccountManager.INSTANCE, (android.content.Context) null, false, 1, (java.lang.Object) null)) {
                E(new kotlin.jvm.functions.Function0() { // from class: ds.Z
                    public final java.lang.Object invoke() {
                        return com.mihoyo.hyperion.views.CommonLikeViewV2.C(this.a);
                    }
                });
            }
        } else {
            Xf.j jVar = Xf.j.a;
            android.content.Context context = getContext();
            kotlin.jvm.internal.K.o(context, "getContext(...)");
            Xf.j.i(jVar, context, false, new kotlin.jvm.functions.Function0() { // from class: ds.a0
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.views.CommonLikeViewV2.D(this.a);
                }
            }, 2, (java.lang.Object) null);
        }
    }

    public final void E(final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        android.app.Activity activity;
        if (!this.h) {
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
        Jh.f.j(Jh.f.a, activity2, (java.lang.String) null, (kotlin.jvm.functions.Function0) null, new kotlin.jvm.functions.Function1() { // from class: ds.Y
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.CommonLikeViewV2.H(function0, (com.mihoyo.hyperion.model.bean.game.center.bean.GameRoleBean) obj);
            }
        }, 6, (java.lang.Object) null);
    }

    public final com.mihoyo.hyperion.pag.MysPagImageView I() {
        android.content.Context context = getContext();
        kotlin.jvm.internal.K.o(context, "getContext(...)");
        com.mihoyo.hyperion.pag.MysPagImageView mysPagImageView = new com.mihoyo.hyperion.pag.MysPagImageView(context, (android.util.AttributeSet) null, 0, 6, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        android.widget.FrameLayout.LayoutParams layoutParams = new android.widget.FrameLayout.LayoutParams(Re.P.Z(21), Re.P.Z(21));
        layoutParams.gravity = 8388613;
        mysPagImageView.setLayoutParams(layoutParams);
        mysPagImageView.setScaleMode(3);
        return mysPagImageView;
    }

    public final void J() throws Ky.J {
        setLiked(false);
        setDrawable(false);
        setLikeNumber(this.v - 1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    @android.annotation.SuppressLint({"CheckResult"})
    public final void K() throws Ky.J {
        com.mihoyo.hyperion.comment.v2.common.CommentDislikeViewV2 commentDislikeViewV2;
        final boolean z = this.t;
        final int i = this.v;
        com.mihoyo.hyperion.comment.v2.common.CommentDislikeViewV2 commentDislikeViewV22 = this.i;
        final boolean zA = commentDislikeViewV22 != null ? commentDislikeViewV22.A() : false;
        if (zA && (commentDislikeViewV2 = this.i) != null) {
            commentDislikeViewV2.setDislike(false);
        }
        boolean z2 = this.t;
        boolean z3 = !z2;
        setLiked(z3);
        if (z2) {
            setLikeNumber(this.v - 1);
        } else {
            setLikeNumber(this.v + 1);
        }
        if (z2) {
            setDrawable(z3);
        } else if (JA.P.O3(getPagFilePath())) {
            e0();
        } else {
            f0();
        }
        int i2 = com.mihoyo.hyperion.views.CommonLikeViewV2.c.a[this.z.ordinal()];
        if (i2 == 1) {
            r0(z3);
            if (!z2 && this.F) {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("doLikeEvent：浏览帖子接口触发");
                com.mihoyo.hyperion.track.PostTracker.a.c(this.w);
            }
            Wx.B bN0 = com.mihoyo.hyperion.post.detail.x1.n0(new com.mihoyo.hyperion.post.detail.x1(), this.w, z, (java.lang.String) null, this.D, this.E, 4, (java.lang.Object) null);
            final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: ds.b0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.views.CommonLikeViewV2.L(this.a, (com.mihoyo.hyperion.net.model.bean.CommonResponseInfo) obj);
                }
            };
            bN0.F5(new fy.g() { // from class: ds.M
                public final void accept(java.lang.Object obj) {
                    com.mihoyo.hyperion.views.CommonLikeViewV2.M(function1, obj);
                }
            }, new kn.h(new kotlin.jvm.functions.Function2() { // from class: ds.N
                public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                    return java.lang.Boolean.valueOf(com.mihoyo.hyperion.views.CommonLikeViewV2.N(this.a, z, i, zA, ((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
                }
            }));
            return;
        }
        if (i2 == 2) {
            java.lang.String str = this.b.length() > 0 ? this.b : "InstantCard";
            java.lang.String str2 = this.f;
            if (str2 == null) {
                str2 = this.G;
            }
            nq.r.F(new nq.g0(!z2 ? "Like" : "Unlike", str2, str, java.lang.Integer.valueOf(this.e), (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, qq.a.a.click, this.G, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3696, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
            if (!z2 && this.F) {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("doLikeEvent：浏览动态接口触发");
                Wx.B bE = new bj.K().e(this.G);
                final kotlin.jvm.functions.Function1 function12 = new kotlin.jvm.functions.Function1() { // from class: ds.O
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.mihoyo.hyperion.views.CommonLikeViewV2.O((com.mihoyo.hyperion.net.model.bean.EmptyResponseBean) obj);
                    }
                };
                bE.F5(new fy.g() { // from class: ds.P
                    public final void accept(java.lang.Object obj) {
                        com.mihoyo.hyperion.views.CommonLikeViewV2.P(function12, obj);
                    }
                }, new kn.q(kn.r.ONLY_NOT_SHOW_WAF_ERROR, (kotlin.jvm.functions.Function2) null, 2, (kotlin.jvm.internal.DefaultConstructorMarker) null));
            }
            Wx.B b2 = bj.K.b(new bj.K(), this.G, z3, (java.lang.String) null, 4, (java.lang.Object) null);
            final kotlin.jvm.functions.Function1 function13 = new kotlin.jvm.functions.Function1() { // from class: ds.Q
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.views.CommonLikeViewV2.Q(this.a, (com.mihoyo.hyperion.net.model.bean.CommonResponseInfo) obj);
                }
            };
            b2.F5(new fy.g() { // from class: ds.S
                public final void accept(java.lang.Object obj) {
                    com.mihoyo.hyperion.views.CommonLikeViewV2.R(function13, obj);
                }
            }, new kn.h(new kotlin.jvm.functions.Function2() { // from class: ds.T
                public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                    return java.lang.Boolean.valueOf(com.mihoyo.hyperion.views.CommonLikeViewV2.S(this.a, z, i, zA, ((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
                }
            }));
            return;
        }
        if (i2 != 3) {
            if (i2 != 4) {
                if (i2 != 5) {
                    throw new Ky.J();
                }
                com.mihoyo.hyperion.post.detail.PostDetailActivity.a aVar = com.mihoyo.hyperion.post.detail.PostDetailActivity.n;
                android.content.Context context = getContext();
                kotlin.jvm.internal.K.o(context, "getContext(...)");
                com.mihoyo.hyperion.post.detail.PostDetailActivity.a.f(aVar, context, this.w, (java.lang.String) null, 0, false, false, (java.lang.String) null, 0, (com.mihoyo.hyperion.kit.share.Share.c.a) null, (java.lang.String) null, false, (java.lang.String) null, (java.lang.String) null, (android.os.Bundle) null, false, false, 0, (java.lang.String) null, (com.mihoyo.hyperion.model.bean.common.PostCardBean) null, (java.lang.String) null, 1048572, (java.lang.Object) null);
                Ky.N0 n0 = Ky.N0.a;
                return;
            }
            java.lang.String str3 = !z2 ? "Like" : "Unlike";
            java.lang.String str4 = this.A;
            java.lang.String str5 = this.f;
            if (str5 == null) {
                str5 = this.w;
            }
            nq.r.F(new nq.g0(str3, str5, "Comment", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, str4, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3832, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
            Wx.B bW = new aj.h().w(this.G, this.A, z);
            final kotlin.jvm.functions.Function1 function14 = new kotlin.jvm.functions.Function1() { // from class: ds.d0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.views.CommonLikeViewV2.W(this.a, (com.mihoyo.hyperion.net.model.bean.EmptyResponseBean) obj);
                }
            };
            bW.F5(new fy.g() { // from class: ds.e0
                public final void accept(java.lang.Object obj) {
                    com.mihoyo.hyperion.views.CommonLikeViewV2.X(function14, obj);
                }
            }, new kn.h(new kotlin.jvm.functions.Function2() { // from class: ds.L
                public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                    return java.lang.Boolean.valueOf(com.mihoyo.hyperion.views.CommonLikeViewV2.Y(this.a, z, i, zA, ((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
                }
            }));
            return;
        }
        java.lang.String str6 = this.A;
        java.lang.String str7 = !z2 ? "Like" : "Unlike";
        qq.a.a aVar2 = qq.a.a.click;
        java.lang.String str8 = this.c.length() > 0 ? this.c : "Comment";
        nq.g0 g0Var = new nq.g0(str7, this.d.length() > 0 ? this.d : this.A, str8, java.lang.Integer.valueOf(this.e), (java.lang.String) null, Ny.o0.M(new Ky.V[]{Ky.r0.a("commentId", this.A)}), Ny.o0.M(new Ky.V[]{Ky.r0.a("game_id", this.x)}), aVar2, str6, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3600, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        if (this.y) {
            g0Var.f().put("post_type", "Recommend");
        }
        java.lang.String str9 = this.D;
        if (str9 != null) {
            if (str9.length() <= 0) {
                str9 = null;
            }
            if (str9 != null) {
                g0Var.f().put("post_request_id", str9);
            }
        }
        java.lang.String str10 = this.E;
        if (str10 != null) {
            if (str10.length() <= 0) {
                str10 = null;
            }
            if (str10 != null) {
                g0Var.f().put("prev_post_request_id", str10);
            }
        }
        nq.r.F(g0Var, (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
        Wx.B bK0 = new com.mihoyo.hyperion.post.detail.x1().k0(this.w, this.A, z, this.D, this.E);
        final kotlin.jvm.functions.Function1 function15 = new kotlin.jvm.functions.Function1() { // from class: ds.U
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.CommonLikeViewV2.T(this.a, (com.mihoyo.hyperion.net.model.bean.EmptyResponseBean) obj);
            }
        };
        bK0.F5(new fy.g() { // from class: ds.V
            public final void accept(java.lang.Object obj) {
                com.mihoyo.hyperion.views.CommonLikeViewV2.U(function15, obj);
            }
        }, new kn.h(new kotlin.jvm.functions.Function2() { // from class: ds.c0
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return java.lang.Boolean.valueOf(com.mihoyo.hyperion.views.CommonLikeViewV2.V(this.a, z, i, zA, ((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
            }
        }));
    }

    public final void Z() throws Ky.J {
        setLiked(true);
        setDrawable(true);
        setLikeNumber(this.v + 1);
    }

    public final void a0() {
        getBinding().d.setTextAppearance(getContext(), getTextAppearance());
        getBinding().d.setCompoundDrawablePadding(Re.P.Z(3));
        getBinding().d.setTextColor(getContext().getResources().getColorStateList(getCurrentTextColorId()));
        Re.P.o0(this, new com.mihoyo.hyperion.views.CommonLikeViewV2.d(this));
    }

    public final boolean b0() {
        return this.t;
    }

    public final void d0(@D60.l kotlin.jvm.functions.Function1<? super java.lang.Boolean, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(function1, "onLikeStatusChangeListener");
        this.C = function1;
    }

    @Override // android.view.View
    public void draw(@D60.l android.graphics.Canvas canvas) {
        kotlin.jvm.internal.K.p(canvas, "canvas");
        try {
            super.draw(canvas);
        } catch (java.lang.Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void e0() {
        android.widget.FrameLayout frameLayout = getBinding().c;
        kotlin.jvm.internal.K.o(frameLayout, "pagGroup");
        frameLayout.setVisibility(8);
        androidx.appcompat.widget.AppCompatImageView appCompatImageView = getBinding().b;
        kotlin.jvm.internal.K.o(appCompatImageView, "imageView");
        appCompatImageView.setVisibility(0);
        Ge.g gVarI2 = Ge.e.k(this).h0(java.lang.Integer.valueOf(getGifDrawableId())).I2(true);
        vc.j jVar = vc.j.d;
        kotlin.jvm.internal.K.o(jVar, "RESOURCE");
        gVarI2.S1(jVar).i1(new com.mihoyo.hyperion.views.CommonLikeViewV2.e());
    }

    public final void f0() {
        com.mihoyo.hyperion.kit.ui.views.F f2 = this.p;
        if (f2 != null) {
            if (!f2.g()) {
                f2 = null;
            }
            if (f2 != null) {
                androidx.appcompat.widget.AppCompatImageView appCompatImageView = getBinding().b;
                kotlin.jvm.internal.K.o(appCompatImageView, "imageView");
                appCompatImageView.setVisibility(8);
                Nn.a aVar = Nn.a.a;
                android.content.Context context = getContext();
                kotlin.jvm.internal.K.o(context, "getContext(...)");
                f2.i(aVar.d(context));
                return;
            }
        }
        androidx.appcompat.widget.AppCompatImageView appCompatImageView2 = getBinding().b;
        kotlin.jvm.internal.K.o(appCompatImageView2, "imageView");
        appCompatImageView2.setVisibility(8);
        android.widget.FrameLayout frameLayout = getBinding().c;
        kotlin.jvm.internal.K.o(frameLayout, "pagGroup");
        frameLayout.setVisibility(0);
        android.widget.FrameLayout frameLayout2 = getBinding().c;
        kotlin.jvm.internal.K.o(frameLayout2, "pagGroup");
        if (frameLayout2.getChildCount() == 0) {
            getBinding().c.addView(I());
        }
        com.mihoyo.hyperion.pag.MysPagImageView childAt = getBinding().c.getChildAt(0);
        kotlin.jvm.internal.K.n(childAt, "null cannot be cast to non-null type com.mihoyo.hyperion.pag.MysPagImageView");
        com.mihoyo.hyperion.pag.MysPagImageView mysPagImageView = childAt;
        mysPagImageView.setRepeatCount(1);
        mysPagImageView.setPath(getPagFilePath());
        mysPagImageView.addListener(new com.mihoyo.hyperion.views.CommonLikeViewV2.f());
        mysPagImageView.play();
    }

    public final void g0(@D60.l java.lang.String str, boolean z, int i, boolean z2) throws Ky.J {
        kotlin.jvm.internal.K.p(str, "instantId");
        this.G = str;
        setLiked(z);
        setLikeNumber(i);
        this.z = com.mihoyo.hyperion.views.CommonLikeViewV2.a.INSTANT;
        this.F = z2;
        setDrawable(z);
    }

    @D60.l
    public final java.lang.String getCommentModuleId() {
        return this.d;
    }

    @D60.l
    public final java.lang.String getCommentModuleName() {
        return this.c;
    }

    public int getGifDrawableId() {
        return this.n;
    }

    public boolean getGifSpeed() {
        return this.r;
    }

    public int getIconNormalColorId() {
        return this.m;
    }

    @D60.l
    public final java.lang.String getLikeTextFor0() {
        return this.u;
    }

    public final boolean getNeedCheckRoleBind() {
        return this.h;
    }

    public int getNormalImageDrawableId() {
        return this.j;
    }

    @D60.l
    public java.lang.String getPagFilePath() {
        return this.o;
    }

    @D60.l
    public final java.lang.String getPostModuleName() {
        return this.b;
    }

    public int getSelectedImageDrawableId() {
        return this.k;
    }

    public int getTextAppearance() {
        return this.s;
    }

    public int getTextColorId() {
        return this.l;
    }

    public final int getTrackIndex() {
        return this.e;
    }

    @D60.m
    public final java.lang.String getTrackModuleId() {
        return this.f;
    }

    @D60.l
    public final kotlin.jvm.functions.Function0<java.lang.String> getTrackRcmdReason() {
        return this.g;
    }

    public final void h0(@D60.l java.lang.String str, @D60.l java.lang.String str2, boolean z, int i, boolean z2, @D60.l com.mihoyo.hyperion.views.CommonLikeViewV2.a aVar, boolean z3, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.m java.lang.String str5, @D60.m java.lang.String str6) throws Ky.J {
        kotlin.jvm.internal.K.p(str, "postId");
        kotlin.jvm.internal.K.p(str2, "gameId");
        kotlin.jvm.internal.K.p(aVar, "mCardType");
        kotlin.jvm.internal.K.p(str3, "dataBox");
        kotlin.jvm.internal.K.p(str4, "likeTextFor0");
        this.w = str;
        this.x = str2;
        this.y = z3;
        setLiked(z);
        this.z = aVar;
        this.u = str4;
        setLikeNumber(i);
        this.B = str3;
        this.F = z2;
        this.D = str5;
        this.E = str6;
        setDrawable(z);
    }

    public final void j0(boolean z, @D60.m java.lang.Integer num, boolean z2) throws Ky.J {
        if (this.z == com.mihoyo.hyperion.views.CommonLikeViewV2.a.HOME_POST) {
            setLiked(false);
        } else {
            setLiked(z);
        }
        int iIntValue = this.v + (z ? 1 : -1);
        if (num != null) {
            iIntValue = num.intValue();
        }
        setLikeNumber(iIntValue);
        boolean z3 = this.t;
        if (!z3 || z2) {
            setDrawable(z3);
        } else if (JA.P.O3(getPagFilePath())) {
            e0();
        } else {
            f0();
        }
    }

    public final void l0(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, boolean z, int i, @D60.m java.lang.String str4, @D60.m java.lang.String str5) throws Ky.J {
        kotlin.jvm.internal.K.p(str, "postId");
        kotlin.jvm.internal.K.p(str2, "gameId");
        kotlin.jvm.internal.K.p(str3, "commentId");
        this.A = str3;
        this.w = str;
        this.x = str2;
        setLiked(z);
        this.z = com.mihoyo.hyperion.views.CommonLikeViewV2.a.COMMENT;
        this.u = "赞";
        setLikeNumber(i);
        this.D = str4;
        this.E = str5;
        setDrawable(z);
    }

    public final void n0(@D60.l java.lang.String str, @D60.l java.lang.String str2, boolean z, int i) throws Ky.J {
        kotlin.jvm.internal.K.p(str, "instantId");
        kotlin.jvm.internal.K.p(str2, "commentId");
        this.A = str2;
        this.G = str;
        setLiked(z);
        this.z = com.mihoyo.hyperion.views.CommonLikeViewV2.a.INSTANT_COMMENT;
        this.u = "赞";
        setLikeNumber(i);
        setDrawable(z);
    }

    public final void o0(boolean z, int i, boolean z2) throws Ky.J {
        setLiked(z);
        setLikeNumber(i);
        setDrawable(z);
        com.mihoyo.hyperion.comment.v2.common.CommentDislikeViewV2 commentDislikeViewV2 = this.i;
        if (commentDislikeViewV2 != null) {
            commentDislikeViewV2.setDislike(z2);
        }
    }

    public final void q0() {
    }

    public final void r0(boolean z) {
        java.lang.String str = this.b.length() > 0 ? this.b : "PostCard";
        java.lang.String str2 = this.w;
        java.lang.String str3 = z ? "Like" : "Unlike";
        qq.a.a aVar = qq.a.a.click;
        java.lang.String str4 = this.f;
        nq.g0 g0Var = new nq.g0(str3, str4 == null ? str2 : str4, str, java.lang.Integer.valueOf(this.e), (java.lang.String) null, (java.util.HashMap) null, Ny.o0.M(new Ky.V[]{Ky.r0.a("game_id", this.x)}), aVar, str2, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3632, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        if (this.y) {
            g0Var.f().put("post_type", "Recommend");
        }
        if (this.B.length() > 0) {
            g0Var.f().put("databox", this.B);
        }
        java.lang.String str5 = (java.lang.String) this.g.invoke();
        if (str5 != null) {
            g0Var.f().put("rcmd_reason", str5);
        }
        java.lang.String str6 = this.D;
        if (str6 != null) {
            if (str6.length() <= 0) {
                str6 = null;
            }
            if (str6 != null) {
                g0Var.f().put("post_request_id", str6);
            }
        }
        java.lang.String str7 = this.E;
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

    public final void setCommentExperienceV4(boolean z) throws Ky.J {
        if (z && this.p == null) {
            android.widget.FrameLayout frameLayout = getBinding().c;
            kotlin.jvm.internal.K.o(frameLayout, "pagGroup");
            androidx.appcompat.widget.AppCompatImageView appCompatImageView = getBinding().b;
            kotlin.jvm.internal.K.o(appCompatImageView, "imageView");
            this.p = new com.mihoyo.hyperion.kit.ui.views.F(this, frameLayout, appCompatImageView, true, 0.0f, new kotlin.jvm.functions.Function0() { // from class: ds.X
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.views.CommonLikeViewV2.p0(this.a);
                }
            }, 16, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        }
        boolean z2 = this.q != z;
        this.q = z;
        com.mihoyo.hyperion.kit.ui.views.F f2 = this.p;
        if (f2 != null) {
            f2.m(z);
        }
        if (z2) {
            setStyle(this.H);
            setDrawable(this.t);
        }
    }

    public final void setCommentModuleId(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.d = str;
    }

    public final void setCommentModuleName(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.c = str;
    }

    public final void setLikeTextFor0(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.u = str;
    }

    public final void setLiked(boolean z) {
        getBinding().d.setSelected(z);
        this.t = z;
    }

    public final void setNeedCheckRoleBind(boolean z) {
        this.h = z;
    }

    public final void setPostModuleName(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.b = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    public final void setStyle(@D60.l com.mihoyo.hyperion.views.CommonLikeViewV2.b bVar) throws Ky.J {
        kotlin.jvm.internal.K.p(bVar, "style");
        this.H = bVar;
        if (com.mihoyo.hyperion.views.CommonLikeViewV2.c.b[bVar.ordinal()] != 1) {
            throw new Ky.J();
        }
        android.graphics.drawable.Drawable drawable = getContext().getDrawable(getCurrentNormalIcon());
        java.lang.Integer numValueOf = drawable != null ? java.lang.Integer.valueOf(drawable.getIntrinsicWidth()) : null;
        kotlin.jvm.internal.K.m(numValueOf);
        this.I = numValueOf.intValue();
        this.J = drawable.getIntrinsicHeight();
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        getBinding().b.setImageDrawable(drawable);
        getBinding().d.setTextColor(getContext().getResources().getColorStateList(getCurrentTextColorId()));
    }

    public final void setTrackIndex(int i) {
        this.e = i;
    }

    public final void setTrackModuleId(@D60.m java.lang.String str) {
        this.f = str;
    }

    public final void setTrackRcmdReason(@D60.l kotlin.jvm.functions.Function0<java.lang.String> function0) {
        kotlin.jvm.internal.K.p(function0, "<set-?>");
        this.g = function0;
    }

    public final void z() {
        android.view.ViewGroup.LayoutParams layoutParams;
        android.view.ViewParent parent = getBinding().b.getParent();
        android.view.ViewGroup.LayoutParams layoutParams2 = null;
        android.view.ViewGroup viewGroup = parent instanceof android.view.ViewGroup ? (android.view.ViewGroup) parent : null;
        if (viewGroup != null) {
            android.view.ViewParent parent2 = getBinding().b.getParent();
            android.view.ViewGroup viewGroup2 = parent2 instanceof android.view.ViewGroup ? (android.view.ViewGroup) parent2 : null;
            if (viewGroup2 != null && (layoutParams = viewGroup2.getLayoutParams()) != null) {
                layoutParams.width = Re.P.Z(24);
                layoutParams.height = Re.P.Z(24);
                layoutParams2 = layoutParams;
            }
            viewGroup.setLayoutParams(layoutParams2);
        }
        androidx.appcompat.widget.AppCompatImageView appCompatImageView = getBinding().b;
        android.view.ViewGroup.LayoutParams layoutParams3 = getBinding().b.getLayoutParams();
        layoutParams3.width = Re.P.Z(16);
        layoutParams3.height = Re.P.Z(16);
        appCompatImageView.setLayoutParams(layoutParams3);
        android.widget.FrameLayout frameLayout = getBinding().c;
        android.view.ViewGroup.LayoutParams layoutParams4 = getBinding().c.getLayoutParams();
        layoutParams4.width = Re.P.Z(24);
        layoutParams4.height = Re.P.Z(24);
        frameLayout.setLayoutParams(layoutParams4);
        getBinding().d.setCompoundDrawablePadding(Re.P.Z(4));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonLikeViewV2(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.K.p(context, "activity");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonLikeViewV2(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "activity");
        this.a = Ky.G.c(new com.mihoyo.hyperion.views.CommonLikeViewV2.g(this, true));
        this.b = "";
        this.c = "";
        this.d = "";
        this.g = com.mihoyo.hyperion.views.CommonLikeViewV2.h.a;
        this.j = al.f1.h.Qx;
        this.k = al.f1.h.Sx;
        this.l = al.f1.f.uk;
        this.m = al.f1.f.e3;
        this.n = al.f1.h.o1;
        this.o = "";
        this.r = true;
        this.s = al.f1.s.qb;
        this.u = "0";
        this.w = "";
        this.x = "0";
        this.z = com.mihoyo.hyperion.views.CommonLikeViewV2.a.POST;
        this.A = "";
        this.B = "";
        this.C = new kotlin.jvm.functions.Function1() { // from class: ds.W
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.CommonLikeViewV2.c0(((java.lang.Boolean) obj).booleanValue());
            }
        };
        this.G = "";
        this.H = com.mihoyo.hyperion.views.CommonLikeViewV2.b.POST_CARD_MINI;
        a0();
    }
}
