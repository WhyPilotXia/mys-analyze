package com.mihoyo.hyperion.views.common;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MiHoYoTabLayout extends android.widget.HorizontalScrollView implements androidx.viewpager.widget.ViewPager.j {

    @D60.l
    public static final com.mihoyo.hyperion.views.common.MiHoYoTabLayout.a J = new com.mihoyo.hyperion.views.common.MiHoYoTabLayout.a(null);
    public static final int K = 8;
    public static final int L = 1;
    public static final int M = 2;
    public static final int N = 3;
    public static final int O = 4;
    public static final int P = 5;
    public static final float Q = 1.5f;

    @D60.l
    public final android.graphics.Rect A;
    public int B;

    @D60.m
    public com.mihoyo.hyperion.views.common.MiHoYoTabLayout.c C;

    @D60.m
    public es.i0 D;

    @D60.m
    public Ye.c E;

    @D60.l
    public java.util.List<java.lang.String> F;

    @D60.l
    public java.util.List<java.lang.String> G;
    public boolean H;

    @D60.l
    public final kotlin.Lazy I;

    @D60.l
    public java.lang.String a;

    @D60.m
    public java.util.HashMap<java.lang.String, java.lang.String> b;
    public boolean c;

    @D60.l
    public final android.widget.LinearLayout d;
    public int e;
    public float f;
    public int g;
    public int h;

    @D60.l
    public final android.graphics.drawable.GradientDrawable i;

    @D60.l
    public final android.graphics.Rect j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;

    @D60.l
    public kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r;

    @D60.l
    public kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> s;
    public float t;
    public int u;
    public boolean v;
    public boolean w;

    @D60.m
    public android.graphics.drawable.BitmapDrawable x;

    @D60.m
    public com.mihoyo.hyperion.views.common.MiHoYoTabLayout.b y;
    public boolean z;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @x0.v(parameters = 1)
    public static final class b {
        public static final int g = 0;
        public final boolean a;
        public final int b;
        public final int c;
        public final int d;
        public final boolean e;
        public final int f;

        public b() {
            this(false, 0, 0, 0, false, 0, 63, null);
        }

        public final int a() {
            return this.d;
        }

        public final int b() {
            return this.c;
        }

        public final int c() {
            return this.f;
        }

        public final int d() {
            return this.b;
        }

        public final boolean e() {
            return this.a;
        }

        public final boolean f() {
            return this.e;
        }

        public b(boolean z, int i, int i2, int i3, boolean z2, int i4) {
            this.a = z;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = z2;
            this.f = i4;
        }

        public /* synthetic */ b(boolean z, int i, int i2, int i3, boolean z2, int i4, int i5, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? false : z, (i5 & 2) != 0 ? 0 : i, (i5 & 4) != 0 ? 0 : i2, (i5 & 8) != 0 ? 0 : i3, (i5 & 16) != 0 ? false : z2, (i5 & 32) != 0 ? 0 : i4);
        }
    }

    public interface c {
        @D60.l
        android.view.View a(int i);
    }

    public static final class d extends android.animation.AnimatorListenerAdapter {
        public final /* synthetic */ int b;

        public d(int i) {
            this.b = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator animator) {
            kotlin.jvm.internal.K.p(animator, "animation");
            super.onAnimationEnd(animator);
            com.mihoyo.hyperion.views.common.MiHoYoTabLayout.this.e = this.b;
            com.mihoyo.hyperion.views.common.MiHoYoTabLayout.this.f = 0.0f;
            com.mihoyo.hyperion.views.common.MiHoYoTabLayout miHoYoTabLayout = com.mihoyo.hyperion.views.common.MiHoYoTabLayout.this;
            miHoYoTabLayout.m0(miHoYoTabLayout.e);
        }
    }

    public static final class e extends androidx.viewpager2.widget.ViewPager2.j {
        public e() {
        }

        public void onPageScrollStateChanged(int i) {
            com.mihoyo.hyperion.views.common.MiHoYoTabLayout.this.onPageScrollStateChanged(i);
        }

        public void onPageScrolled(int i, float f, int i2) {
            com.mihoyo.hyperion.views.common.MiHoYoTabLayout.this.onPageScrolled(i, f, i2);
        }

        public void onPageSelected(int i) {
            com.mihoyo.hyperion.views.common.MiHoYoTabLayout.this.onPageSelected(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiHoYoTabLayout(@D60.l android.content.Context context) {
        super(context);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = "ToolBar";
        this.c = true;
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new android.widget.FrameLayout.LayoutParams(-1, -1));
        this.d = linearLayout;
        this.i = new android.graphics.drawable.GradientDrawable();
        this.j = new android.graphics.Rect();
        this.k = Re.U0.f(this, Lj.b.f.Mj);
        this.l = Re.P.Z(5);
        this.m = Re.P.Z(16);
        this.o = Re.P.Z(20);
        this.r = new kotlin.jvm.functions.Function1() { // from class: es.W
            public final java.lang.Object invoke(java.lang.Object obj) {
                return java.lang.Integer.valueOf(com.mihoyo.hyperion.views.common.MiHoYoTabLayout.F(((java.lang.Integer) obj).intValue()));
            }
        };
        this.s = new kotlin.jvm.functions.Function1() { // from class: es.Y
            public final java.lang.Object invoke(java.lang.Object obj) {
                return java.lang.Integer.valueOf(com.mihoyo.hyperion.views.common.MiHoYoTabLayout.H(((java.lang.Integer) obj).intValue()));
            }
        };
        this.t = 16.0f;
        this.u = 6;
        this.A = new android.graphics.Rect();
        this.B = 2;
        this.F = new java.util.ArrayList();
        this.G = new java.util.ArrayList();
        this.I = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: es.Z
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.common.MiHoYoTabLayout.R(this.a);
            }
        });
        P(context, null);
    }

    private final java.lang.String E(int i) {
        return (this.G.isEmpty() || this.G.size() <= i) ? this.G.isEmpty() ? "0" : this.G.get(0) : this.G.get(i);
    }

    public static final int F(int i) {
        return 0;
    }

    public static final int H(int i) {
        return 0;
    }

    private final java.lang.String I(int i) {
        return (this.F.isEmpty() || this.F.size() <= i) ? "" : this.F.get(i);
    }

    private final void K(androidx.viewpager2.widget.ViewPager2 viewPager2) {
        this.d.removeAllViews();
        int i = this.g;
        for (int i2 = 0; i2 < i; i2++) {
            r(viewPager2, i2);
        }
        m0(this.e);
    }

    public static final int L(androidx.viewpager.widget.ViewPager viewPager) {
        return viewPager.getCurrentItem();
    }

    public static final Ky.N0 M(androidx.viewpager.widget.ViewPager viewPager, int i) {
        viewPager.setCurrentItem(i);
        return Ky.N0.a;
    }

    public static final Ky.N0 O(com.mihoyo.hyperion.views.common.MiHoYoTabLayout miHoYoTabLayout, android.view.View view) {
        int iIndexOfChild = miHoYoTabLayout.d.indexOfChild(view);
        if (iIndexOfChild != -1) {
            if (miHoYoTabLayout.e != iIndexOfChild) {
                miHoYoTabLayout.v(iIndexOfChild);
                Ye.c cVar = miHoYoTabLayout.E;
                if (cVar != null) {
                    kotlin.jvm.internal.K.m(cVar);
                    cVar.a(iIndexOfChild);
                }
                nq.r.F(new nq.g0("ListBtn", (java.lang.String) null, miHoYoTabLayout.a, java.lang.Integer.valueOf(iIndexOfChild), (java.lang.String) null, (java.util.HashMap) null, Ny.o0.M(new Ky.V[]{Ky.r0.a("game_id", miHoYoTabLayout.E(iIndexOfChild))}), (qq.a.a) null, miHoYoTabLayout.I(iIndexOfChild), (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3762, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
            } else {
                Ye.c cVar2 = miHoYoTabLayout.E;
                if ((cVar2 != null ? cVar2.b(iIndexOfChild, !miHoYoTabLayout.H, view) : true) && (view instanceof com.mihoyo.commlib.views.tablayout.GeneralTabItemView)) {
                    boolean z = !miHoYoTabLayout.H;
                    miHoYoTabLayout.H = z;
                    ((com.mihoyo.commlib.views.tablayout.GeneralTabItemView) view).setArrowStatus(z);
                }
            }
        }
        return Ky.N0.a;
    }

    private final void P(android.content.Context context, android.util.AttributeSet attributeSet) {
        U(context, attributeSet);
        setHorizontalScrollBarEnabled(false);
        setFillViewport(true);
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        addView(this.d);
    }

    public static final com.mihoyo.hyperion.views.common.MiHoYoTabLayout.e R(com.mihoyo.hyperion.views.common.MiHoYoTabLayout miHoYoTabLayout) {
        return miHoYoTabLayout.new e();
    }

    public static final void S(com.mihoyo.hyperion.views.common.MiHoYoTabLayout miHoYoTabLayout) {
        miHoYoTabLayout.X();
        miHoYoTabLayout.invalidate();
    }

    private final void U(android.content.Context context, android.util.AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        android.content.res.TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Lj.b.t.sp);
        kotlin.jvm.internal.K.o(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.k = typedArrayObtainStyledAttributes.getColor(Lj.b.t.tp, this.k);
        this.l = (int) typedArrayObtainStyledAttributes.getDimension(Lj.b.t.vp, this.l);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static /* synthetic */ void c0(com.mihoyo.hyperion.views.common.MiHoYoTabLayout miHoYoTabLayout, java.lang.String[] strArr, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        miHoYoTabLayout.b0(strArr, i);
    }

    public static /* synthetic */ void e0(com.mihoyo.hyperion.views.common.MiHoYoTabLayout miHoYoTabLayout, androidx.viewpager.widget.ViewPager viewPager, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        miHoYoTabLayout.d0(viewPager, i);
    }

    public static /* synthetic */ void g0(com.mihoyo.hyperion.views.common.MiHoYoTabLayout miHoYoTabLayout, androidx.viewpager2.widget.ViewPager2 viewPager2, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        miHoYoTabLayout.f0(viewPager2, i);
    }

    private final com.mihoyo.hyperion.views.common.MiHoYoTabLayout.e getOnPageChangeCallback() {
        return (com.mihoyo.hyperion.views.common.MiHoYoTabLayout.e) this.I.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(int i) {
        int i2 = this.g;
        int i3 = 0;
        while (i3 < i2) {
            android.view.View childAt = this.d.getChildAt(i3);
            if (childAt instanceof Ye.b) {
                boolean z = i3 == i;
                Ye.b bVar = (Ye.b) childAt;
                bVar.setSelectedStatus(z);
                if (this.v) {
                    float fG = G(bVar);
                    childAt.setScaleX(z ? fG : 1.0f);
                    if (!z) {
                        fG = 1.0f;
                    }
                    childAt.setScaleY(fG);
                }
            }
            i3++;
        }
    }

    public static final int s(androidx.viewpager2.widget.ViewPager2 viewPager2) {
        return viewPager2.getCurrentItem();
    }

    public static final Ky.N0 t(androidx.viewpager2.widget.ViewPager2 viewPager2, int i) {
        viewPager2.s(i, false);
        return Ky.N0.a;
    }

    public static final void w(com.mihoyo.hyperion.views.common.MiHoYoTabLayout miHoYoTabLayout, int i, android.animation.ValueAnimator valueAnimator) {
        kotlin.jvm.internal.K.p(valueAnimator, "it");
        java.lang.Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.K.n(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((java.lang.Float) animatedValue).floatValue();
        miHoYoTabLayout.f = fFloatValue;
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("TabLayoutAnimator value " + fFloatValue);
        miHoYoTabLayout.k0(miHoYoTabLayout.e, i);
        miHoYoTabLayout.invalidate();
    }

    public static final Ky.N0 z(com.mihoyo.hyperion.views.common.MiHoYoTabLayout miHoYoTabLayout, android.view.View view, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function1 function1) {
        if (!miHoYoTabLayout.c) {
            return Ky.N0.a;
        }
        int iIndexOfChild = miHoYoTabLayout.d.indexOfChild(view);
        if (iIndexOfChild != -1) {
            nq.r.F(new nq.g0("ListBtn", (java.lang.String) null, miHoYoTabLayout.a, java.lang.Integer.valueOf(iIndexOfChild), (java.lang.String) null, miHoYoTabLayout.D(view), Ny.o0.M(new Ky.V[]{Ky.r0.a("game_id", miHoYoTabLayout.E(iIndexOfChild))}), (qq.a.a) null, miHoYoTabLayout.I(iIndexOfChild), (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3730, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
            if (((java.lang.Number) function0.invoke()).intValue() != iIndexOfChild) {
                function1.invoke(java.lang.Integer.valueOf(iIndexOfChild));
                Ye.c cVar = miHoYoTabLayout.E;
                if (cVar != null) {
                    cVar.a(iIndexOfChild);
                }
            } else {
                Ye.c cVar2 = miHoYoTabLayout.E;
                if ((cVar2 != null ? cVar2.b(iIndexOfChild, !miHoYoTabLayout.H, view) : true) && (view instanceof com.mihoyo.commlib.views.tablayout.GeneralTabItemView)) {
                    boolean z = !miHoYoTabLayout.H;
                    miHoYoTabLayout.H = z;
                    ((com.mihoyo.commlib.views.tablayout.GeneralTabItemView) view).setArrowStatus(z);
                }
            }
        }
        return Ky.N0.a;
    }

    public final android.widget.LinearLayout.LayoutParams A(int i) {
        int i2 = this.B;
        if (i2 == 1) {
            android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-2, -1);
            layoutParams.gravity = 17;
            layoutParams.rightMargin = this.p;
            return layoutParams;
        }
        if (i2 == 2) {
            android.widget.LinearLayout.LayoutParams layoutParams2 = new android.widget.LinearLayout.LayoutParams(0, -1);
            layoutParams2.width = 0;
            layoutParams2.weight = 1.0f;
            return layoutParams2;
        }
        if (i2 == 4) {
            android.widget.LinearLayout.LayoutParams layoutParams3 = new android.widget.LinearLayout.LayoutParams(-2, -1);
            layoutParams3.gravity = 17;
            layoutParams3.rightMargin = this.p;
            layoutParams3.leftMargin = this.q;
            return layoutParams3;
        }
        if (i2 != 5) {
            android.widget.LinearLayout.LayoutParams layoutParams4 = new android.widget.LinearLayout.LayoutParams(-2, -1);
            layoutParams4.gravity = 17;
            layoutParams4.rightMargin = this.p;
            layoutParams4.leftMargin = this.q;
            return layoutParams4;
        }
        android.widget.LinearLayout.LayoutParams layoutParams5 = new android.widget.LinearLayout.LayoutParams(-2, -1);
        layoutParams5.gravity = 17;
        layoutParams5.rightMargin = ((java.lang.Number) this.s.invoke(java.lang.Integer.valueOf(i))).intValue();
        layoutParams5.leftMargin = ((java.lang.Number) this.r.invoke(java.lang.Integer.valueOf(i))).intValue();
        return layoutParams5;
    }

    public final void B() {
        android.view.View childAt = this.d.getChildAt(this.e);
        if (childAt == null) {
            return;
        }
        float left = childAt.getLeft();
        float right = childAt.getRight();
        int i = this.e;
        if (i < this.g - 1) {
            android.view.View childAt2 = this.d.getChildAt(i + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f = this.f;
            left += (left2 - left) * f;
            right += f * (right2 - right);
        }
        android.graphics.Rect rect = this.j;
        int i2 = (int) left;
        rect.left = i2;
        int i3 = (int) right;
        rect.right = i3;
        android.graphics.Rect rect2 = this.A;
        rect2.left = i2;
        rect2.right = i3;
        if (this.m > 0) {
            int left3 = childAt.getLeft() + (((childAt.getWidth() - this.m) - C(this.e)) / 2);
            int i4 = this.e;
            if (i4 < this.g - 1) {
                android.view.View childAt3 = this.d.getChildAt(i4 + 1);
                left3 += (int) (this.f * ((childAt3.getLeft() + (((childAt3.getWidth() - this.m) - C(this.e + 1)) / 2)) - left3));
            }
            android.graphics.Rect rect3 = this.j;
            rect3.left = left3;
            rect3.right = left3 + this.m;
        }
    }

    public final int C(int i) {
        com.mihoyo.commlib.views.tablayout.GeneralTabItemView childAt = this.d.getChildAt(i);
        if (!(childAt instanceof com.mihoyo.commlib.views.tablayout.GeneralTabItemView)) {
            return 0;
        }
        com.mihoyo.commlib.views.tablayout.GeneralTabItemView generalTabItemView = childAt;
        return ((android.widget.LinearLayout) generalTabItemView.findViewById(Lj.b.j.n9)).getWidth() - ((android.widget.TextView) generalTabItemView.findViewById(Lj.b.j.Ab)).getWidth();
    }

    public final java.util.HashMap<java.lang.String, java.lang.String> D(android.view.View view) {
        java.util.HashMap<java.lang.String, java.lang.String> map = this.b;
        if (map != null) {
            return map;
        }
        if (this.z && (view instanceof Ye.b)) {
            return Ny.o0.M(new Ky.V[]{Ky.r0.a("biz_dot", ((Ye.b) view).d() ? "1" : "0")});
        }
        return new java.util.HashMap<>();
    }

    public final float G(Ye.b bVar) {
        if (bVar.getTabTextScaleWhenSelected() >= 1.0f) {
            return bVar.getTabTextScaleWhenSelected();
        }
        return 1.5f;
    }

    public final void J(final androidx.viewpager.widget.ViewPager viewPager) {
        android.view.View generalTabItemView;
        this.d.removeAllViews();
        int i = this.g;
        for (int i2 = 0; i2 < i; i2++) {
            com.mihoyo.hyperion.views.common.MiHoYoTabLayout.c cVar = this.C;
            if (cVar == null || (generalTabItemView = cVar.a(i2)) == null) {
                android.content.Context context = getContext();
                kotlin.jvm.internal.K.o(context, "getContext(...)");
                generalTabItemView = new com.mihoyo.commlib.views.tablayout.GeneralTabItemView(context, false, 0.0f, 0, 0, 30, (kotlin.jvm.internal.DefaultConstructorMarker) null);
            }
            androidx.viewpager.widget.a adapter = viewPager.getAdapter();
            y(generalTabItemView, java.lang.String.valueOf(adapter != null ? adapter.getPageTitle(i2) : null), new kotlin.jvm.functions.Function0() { // from class: es.a0
                public final java.lang.Object invoke() {
                    return java.lang.Integer.valueOf(com.mihoyo.hyperion.views.common.MiHoYoTabLayout.L(viewPager));
                }
            }, new kotlin.jvm.functions.Function1() { // from class: es.b0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.views.common.MiHoYoTabLayout.M(viewPager, ((java.lang.Integer) obj).intValue());
                }
            });
            this.d.addView(generalTabItemView, i2, A(i2));
        }
        m0(this.e);
    }

    public final void N(java.lang.String[] strArr) {
        final android.view.View generalTabItemView;
        android.widget.LinearLayout.LayoutParams layoutParams;
        this.d.removeAllViews();
        int i = this.g;
        for (int i2 = 0; i2 < i; i2++) {
            com.mihoyo.hyperion.views.common.MiHoYoTabLayout.c cVar = this.C;
            if (cVar == null || (generalTabItemView = cVar.a(i2)) == null) {
                android.content.Context context = getContext();
                kotlin.jvm.internal.K.o(context, "getContext(...)");
                generalTabItemView = new com.mihoyo.commlib.views.tablayout.GeneralTabItemView(context, false, this.t, 0, 0, 26, (kotlin.jvm.internal.DefaultConstructorMarker) null);
            }
            if (generalTabItemView instanceof Ye.b) {
                ((Ye.b) generalTabItemView).setTitle(strArr[i2]);
            }
            Re.P.o0(generalTabItemView, new kotlin.jvm.functions.Function0() { // from class: es.f0
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.views.common.MiHoYoTabLayout.O(this.a, generalTabItemView);
                }
            });
            int i3 = this.B;
            if (i3 == 1) {
                layoutParams = new android.widget.LinearLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                layoutParams.rightMargin = this.p;
            } else if (i3 != 2) {
                layoutParams = new android.widget.LinearLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                layoutParams.rightMargin = this.p;
                layoutParams.leftMargin = this.q;
            } else {
                layoutParams = new android.widget.LinearLayout.LayoutParams(0, -1);
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            }
            this.d.addView(generalTabItemView, i2, layoutParams);
        }
        m0(this.e);
    }

    public final void Q(@D60.l androidx.viewpager.widget.ViewPager viewPager) {
        kotlin.jvm.internal.K.p(viewPager, "viewPager");
        d0(viewPager, viewPager.getCurrentItem());
    }

    public final void T(int i) {
        if (i == 4) {
            this.d.setGravity(17);
        } else {
            this.d.setGravity(0);
        }
    }

    public final synchronized void V(@D60.l java.lang.String str, int i) {
        kotlin.jvm.internal.K.p(str, "id");
        this.F.remove(str);
        this.G.remove(str);
        this.g--;
        this.d.removeViewAt(i);
    }

    public final void W(@D60.l androidx.viewpager2.widget.ViewPager2 viewPager2, @D60.l es.i0 i0Var) {
        kotlin.jvm.internal.K.p(viewPager2, "vp2");
        kotlin.jvm.internal.K.p(i0Var, "titleProvider");
        setTitleProvider(i0Var);
        K(viewPager2);
    }

    public final void X() {
        if (this.g <= 0) {
            return;
        }
        int left = (this.d.getChildAt(this.e).getLeft() + ((int) (this.f * this.d.getChildAt(this.e).getWidth()))) - ((getWidth() / 2) - getPaddingLeft());
        B();
        android.graphics.Rect rect = this.A;
        int i = left + ((rect.right - rect.left) / 2);
        if (i != this.h) {
            this.h = i;
            if (this.w) {
                smoothScrollTo(i, 0);
            } else {
                scrollTo(i, 0);
            }
        }
    }

    public final void Y(int i, boolean z) {
        if (this.d.getChildCount() > i) {
            com.mihoyo.commlib.views.tablayout.GeneralTabItemView childAt = this.d.getChildAt(i);
            if (childAt instanceof com.mihoyo.commlib.views.tablayout.GeneralTabItemView) {
                this.H = z;
                childAt.setArrowStatus(z);
            }
        }
    }

    public final void Z(int i, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "title");
        if (this.d.getChildCount() > i) {
            com.mihoyo.commlib.views.tablayout.GeneralTabItemView childAt = this.d.getChildAt(i);
            if (childAt instanceof com.mihoyo.commlib.views.tablayout.GeneralTabItemView) {
                childAt.setTitleText(str);
            }
        }
    }

    public final void a0(int i, boolean z) {
        Ye.b childAt = this.d.getChildAt(i);
        if (childAt instanceof Ye.b) {
            if (z) {
                childAt.c();
            } else {
                childAt.a();
            }
        }
    }

    public final void b0(@D60.l java.lang.String[] strArr, int i) {
        kotlin.jvm.internal.K.p(strArr, "tabs");
        this.g = strArr.length;
        this.e = i;
        N(strArr);
        int i2 = this.g;
        int i3 = 0;
        while (i3 < i2) {
            android.view.View childAt = this.d.getChildAt(i3);
            if (childAt instanceof Ye.b) {
                Ye.b bVar = (Ye.b) childAt;
                bVar.setSelectedStatus(i3 == i);
                if (this.v && i3 == i) {
                    childAt.setScaleX(G(bVar));
                    childAt.setScaleY(G((Ye.b) childAt));
                }
            }
            i3++;
        }
    }

    public final void d0(@D60.l androidx.viewpager.widget.ViewPager viewPager, int i) {
        kotlin.jvm.internal.K.p(viewPager, "vp");
        if (viewPager.getAdapter() == null) {
            return;
        }
        androidx.viewpager.widget.a adapter = viewPager.getAdapter();
        kotlin.jvm.internal.K.m(adapter);
        this.g = adapter.getCount();
        viewPager.removeOnPageChangeListener(this);
        viewPager.addOnPageChangeListener(this);
        this.e = i;
        J(viewPager);
        m0(i);
    }

    public final void f0(@D60.l androidx.viewpager2.widget.ViewPager2 viewPager2, int i) {
        kotlin.jvm.internal.K.p(viewPager2, "vp2");
        if (viewPager2.getAdapter() == null) {
            return;
        }
        androidx.recyclerview.widget.RecyclerView.h adapter = viewPager2.getAdapter();
        kotlin.jvm.internal.K.m(adapter);
        this.g = adapter.getItemCount();
        viewPager2.x(getOnPageChangeCallback());
        viewPager2.n(getOnPageChangeCallback());
        this.e = i;
        K(viewPager2);
        m0(i);
    }

    public final boolean getEnableTitleScaleAnimation() {
        return this.v;
    }

    @D60.l
    public final kotlin.jvm.functions.Function1<java.lang.Integer, java.lang.Integer> getGetLeftMargin() {
        return this.r;
    }

    @D60.l
    public final kotlin.jvm.functions.Function1<java.lang.Integer, java.lang.Integer> getGetRightMargin() {
        return this.s;
    }

    public final int getIndicatorBottomMargin() {
        return this.n;
    }

    public final int getIndicatorColor() {
        return this.k;
    }

    public final int getIndicatorCornerRadius() {
        return this.o;
    }

    public final int getIndicatorHeight() {
        return this.l;
    }

    public final int getIndicatorWidth() {
        return this.m;
    }

    @D60.m
    public final com.mihoyo.hyperion.views.common.MiHoYoTabLayout.b getMIndicatorCustomParams() {
        return this.y;
    }

    public final boolean getMTabItemClickable() {
        return this.c;
    }

    public final boolean getScrollWithAnimation() {
        return this.w;
    }

    public final boolean getTabClickTrackRedDot() {
        return this.z;
    }

    public final int getTabItemLayoutType() {
        return this.B;
    }

    @D60.m
    public final com.mihoyo.hyperion.views.common.MiHoYoTabLayout.c getTabItemProvider() {
        return this.C;
    }

    public final int getTabLeftMargin() {
        return this.q;
    }

    public final int getTabMaxEms() {
        return this.u;
    }

    public final int getTabRightMargin() {
        return this.p;
    }

    public final float getTabTextSize() {
        return this.t;
    }

    @D60.l
    public final android.widget.LinearLayout getTabsContainer() {
        return this.d;
    }

    @D60.m
    public final java.util.HashMap<java.lang.String, java.lang.String> getTrackEventExtraInfo() {
        return this.b;
    }

    @D60.l
    public final java.lang.String getTrackModuleName() {
        return this.a;
    }

    public final void h0(int i, int i2) {
        com.mihoyo.commlib.views.tablayout.GeneralTabItemView childAt = this.d.getChildAt(i);
        if ((childAt instanceof Ye.b) && (childAt instanceof com.mihoyo.commlib.views.tablayout.GeneralTabItemView)) {
            childAt.g(i2);
        }
    }

    public final void i0(int i, int i2) {
        Ye.b childAt = this.d.getChildAt(i);
        if (childAt instanceof Ye.b) {
            childAt.b(i2);
        }
    }

    public final void j0() {
        android.view.View childAt;
        com.mihoyo.hyperion.views.common.MiHoYoTabLayout.b bVar = this.y;
        if (bVar == null || !bVar.f() || this.B != 2 || (childAt = this.d.getChildAt(this.e)) == null) {
            return;
        }
        this.m = childAt.getWidth();
    }

    public final void k0(int i, int i2) {
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("update indicator from " + i + " to " + i2);
        android.view.View childAt = this.d.getChildAt(i);
        if (childAt == null) {
            return;
        }
        float left = childAt.getLeft();
        float right = childAt.getRight();
        android.view.View childAt2 = this.d.getChildAt(i2);
        float left2 = childAt2.getLeft();
        float right2 = childAt2.getRight();
        float f = this.f;
        float f2 = right + (f * (right2 - right));
        android.graphics.Rect rect = this.j;
        int i3 = (int) (left + ((left2 - left) * f));
        rect.left = i3;
        int i4 = (int) f2;
        rect.right = i4;
        android.graphics.Rect rect2 = this.A;
        rect2.left = i3;
        rect2.right = i4;
        if (this.m > 0) {
            int left3 = childAt.getLeft() + ((childAt.getWidth() - this.m) / 2);
            android.view.View childAt3 = this.d.getChildAt(i2);
            int left4 = childAt3.getLeft();
            int width = childAt3.getWidth();
            int i5 = this.m;
            int i6 = left3 + ((int) (this.f * ((left4 + ((width - i5) / 2)) - left3)));
            android.graphics.Rect rect3 = this.j;
            rect3.left = i6;
            rect3.right = i6 + i5;
        }
    }

    public final void l0() {
        java.lang.String string;
        es.i0 i0Var;
        java.lang.CharSequence charSequenceA;
        int childCount = this.d.getChildCount();
        if (childCount < 1) {
            return;
        }
        for (int i = 0; i < childCount; i++) {
            try {
                i0Var = this.D;
            } catch (java.lang.Throwable unused) {
            }
            if (i0Var == null || (charSequenceA = i0Var.a(i)) == null || (string = charSequenceA.toString()) == null) {
                string = "";
            }
            android.view.View childAt = this.d.getChildAt(i);
            if (childAt != null) {
                x(childAt, string);
            }
        }
    }

    @Override // android.view.View
    public void onDraw(@D60.l android.graphics.Canvas canvas) {
        kotlin.jvm.internal.K.p(canvas, "canvas");
        super.onDraw(canvas);
        if (isInEditMode() || this.g <= 0 || this.d.getChildCount() == 0) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        if (this.l <= 0 || this.m <= 0) {
            return;
        }
        this.i.setColor(this.k);
        int i = height - this.l;
        int i2 = this.n;
        int iD = i - i2;
        int i3 = height - i2;
        android.graphics.Rect rect = this.j;
        int i4 = rect.left + paddingLeft;
        int i5 = paddingLeft + rect.right;
        com.mihoyo.hyperion.views.common.MiHoYoTabLayout.b bVar = this.y;
        if (bVar != null && bVar.e()) {
            iD = bVar.d();
            i3 = this.l + iD;
        }
        this.i.setBounds(i4, iD, i5, i3);
        this.i.setCornerRadius(this.o);
        this.i.draw(canvas);
        com.mihoyo.hyperion.views.common.MiHoYoTabLayout.b bVar2 = this.y;
        if (bVar2 == null || bVar2.b() == 0) {
            return;
        }
        if (this.x == null) {
            this.x = new android.graphics.drawable.BitmapDrawable(getContext().getResources(), android.graphics.BitmapFactory.decodeResource(getContext().getResources(), bVar2.b()));
        }
        int iC = (i4 + (this.m / 2)) - (bVar2.c() / 2);
        android.graphics.drawable.BitmapDrawable bitmapDrawable = this.x;
        if (bitmapDrawable != null) {
            bitmapDrawable.setBounds(iC, i3, bVar2.c() + iC, bVar2.a() + i3);
        }
        android.graphics.drawable.BitmapDrawable bitmapDrawable2 = this.x;
        if (bitmapDrawable2 != null) {
            bitmapDrawable2.draw(canvas);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j0();
        B();
    }

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageScrolled(int i, float f, int i2) {
        this.e = i;
        this.f = f;
        post(new java.lang.Runnable() { // from class: es.d0
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.hyperion.views.common.MiHoYoTabLayout.S(this.a);
            }
        });
    }

    public void onPageSelected(int i) {
        m0(i);
    }

    public final void p(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "id");
        this.G.add(str);
    }

    public final synchronized void q(@D60.l androidx.viewpager2.widget.ViewPager2 viewPager2, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(viewPager2, "vp2");
        kotlin.jvm.internal.K.p(str, "id");
        u(str);
        p(str);
        int i = this.g;
        this.g = i + 1;
        r(viewPager2, i);
    }

    public final void r(final androidx.viewpager2.widget.ViewPager2 viewPager2, int i) {
        android.view.View generalTabItemView;
        es.i0 i0Var = this.D;
        if (i0Var == null) {
            androidx.recyclerview.widget.RecyclerView.h adapter = viewPager2.getAdapter();
            i0Var = adapter instanceof es.i0 ? (es.i0) adapter : null;
        }
        com.mihoyo.hyperion.views.common.MiHoYoTabLayout.c cVar = this.C;
        if (cVar == null || (generalTabItemView = cVar.a(i)) == null) {
            android.content.Context context = getContext();
            kotlin.jvm.internal.K.o(context, "getContext(...)");
            generalTabItemView = new com.mihoyo.commlib.views.tablayout.GeneralTabItemView(context, false, 0.0f, 0, 0, 30, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        }
        y(generalTabItemView, java.lang.String.valueOf(i0Var != null ? i0Var.a(i) : null), new kotlin.jvm.functions.Function0() { // from class: es.g0
            public final java.lang.Object invoke() {
                return java.lang.Integer.valueOf(com.mihoyo.hyperion.views.common.MiHoYoTabLayout.s(viewPager2));
            }
        }, new kotlin.jvm.functions.Function1() { // from class: es.X
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.MiHoYoTabLayout.t(viewPager2, ((java.lang.Integer) obj).intValue());
            }
        });
        this.d.addView(generalTabItemView, i, A(i));
    }

    public final void setEnableTitleScaleAnimation(boolean z) {
        this.v = z;
    }

    public final void setGameId(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "gameId");
        setGameIds(Ny.H.s(new java.lang.String[]{str}));
    }

    public final void setGameIds(@D60.l java.util.List<java.lang.String> list) {
        kotlin.jvm.internal.K.p(list, "ids");
        this.G.addAll(list);
    }

    public final void setGetLeftMargin(@D60.l kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> function1) {
        kotlin.jvm.internal.K.p(function1, "<set-?>");
        this.r = function1;
    }

    public final void setGetRightMargin(@D60.l kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> function1) {
        kotlin.jvm.internal.K.p(function1, "<set-?>");
        this.s = function1;
    }

    public final void setIndicatorBottomMargin(int i) {
        this.n = i;
    }

    public final void setIndicatorColor(int i) {
        this.k = i;
    }

    public final void setIndicatorCornerRadius(int i) {
        this.o = i;
    }

    public final void setIndicatorHeight(int i) {
        this.l = i;
    }

    public final void setIndicatorWidth(int i) {
        this.m = i;
    }

    public final void setMIndicatorCustomParams(@D60.m com.mihoyo.hyperion.views.common.MiHoYoTabLayout.b bVar) {
        this.y = bVar;
    }

    public final void setMTabItemClickable(boolean z) {
        this.c = z;
    }

    public final void setOnTabSelectListener(@D60.l Ye.c cVar) {
        kotlin.jvm.internal.K.p(cVar, "listener");
        this.E = cVar;
    }

    public final void setScrollWithAnimation(boolean z) {
        this.w = z;
    }

    public final void setTabClickTrackRedDot(boolean z) {
        this.z = z;
    }

    public final void setTabItemLayoutType(int i) {
        this.B = i;
        T(i);
    }

    public final void setTabItemProvider(@D60.m com.mihoyo.hyperion.views.common.MiHoYoTabLayout.c cVar) {
        this.C = cVar;
    }

    public final void setTabLeftMargin(int i) {
        this.q = i;
    }

    public final void setTabMaxEms(int i) {
        this.u = i;
    }

    public final void setTabRightMargin(int i) {
        this.p = i;
    }

    public final void setTabTextSize(float f) {
        this.t = f;
    }

    public final void setTitleProvider(@D60.l es.i0 i0Var) {
        kotlin.jvm.internal.K.p(i0Var, "titleProvider");
        this.D = i0Var;
    }

    public final void setTrackEventExtraInfo(@D60.m java.util.HashMap<java.lang.String, java.lang.String> map) {
        this.b = map;
    }

    public final void setTrackIds(@D60.l java.util.List<java.lang.String> list) {
        kotlin.jvm.internal.K.p(list, "ids");
        this.F.clear();
        this.F.addAll(list);
    }

    public final void setTrackModuleName(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.a = str;
    }

    public final void u(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "id");
        this.F.add(str);
    }

    public final void v(final int i) {
        android.animation.ValueAnimator valueAnimatorOfFloat = android.animation.ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() { // from class: es.e0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
                com.mihoyo.hyperion.views.common.MiHoYoTabLayout.w(this.a, i, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new com.mihoyo.hyperion.views.common.MiHoYoTabLayout.d(i));
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.start();
    }

    public final void x(android.view.View view, java.lang.String str) {
        if (view instanceof Ye.b) {
            ((Ye.b) view).setTitle(str);
        }
        if (view instanceof com.mihoyo.commlib.views.tablayout.GeneralTabItemView) {
            ((com.mihoyo.commlib.views.tablayout.GeneralTabItemView) view).setMaxEms(this.u);
        }
    }

    public final void y(final android.view.View view, java.lang.String str, final kotlin.jvm.functions.Function0<java.lang.Integer> function0, final kotlin.jvm.functions.Function1<? super java.lang.Integer, Ky.N0> function1) {
        x(view, str);
        Re.P.o0(view, new kotlin.jvm.functions.Function0() { // from class: es.c0
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.common.MiHoYoTabLayout.z(this.a, view, function0, function1);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiHoYoTabLayout(@D60.l android.content.Context context, @D60.l android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(attributeSet, "attrs");
        this.a = "ToolBar";
        this.c = true;
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new android.widget.FrameLayout.LayoutParams(-1, -1));
        this.d = linearLayout;
        this.i = new android.graphics.drawable.GradientDrawable();
        this.j = new android.graphics.Rect();
        this.k = Re.U0.f(this, Lj.b.f.Mj);
        this.l = Re.P.Z(5);
        this.m = Re.P.Z(16);
        this.o = Re.P.Z(20);
        this.r = new kotlin.jvm.functions.Function1() { // from class: es.W
            public final java.lang.Object invoke(java.lang.Object obj) {
                return java.lang.Integer.valueOf(com.mihoyo.hyperion.views.common.MiHoYoTabLayout.F(((java.lang.Integer) obj).intValue()));
            }
        };
        this.s = new kotlin.jvm.functions.Function1() { // from class: es.Y
            public final java.lang.Object invoke(java.lang.Object obj) {
                return java.lang.Integer.valueOf(com.mihoyo.hyperion.views.common.MiHoYoTabLayout.H(((java.lang.Integer) obj).intValue()));
            }
        };
        this.t = 16.0f;
        this.u = 6;
        this.A = new android.graphics.Rect();
        this.B = 2;
        this.F = new java.util.ArrayList();
        this.G = new java.util.ArrayList();
        this.I = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: es.Z
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.common.MiHoYoTabLayout.R(this.a);
            }
        });
        P(context, attributeSet);
    }
}
