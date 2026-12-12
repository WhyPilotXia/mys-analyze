package com.mihoyo.hyperion.views.common;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nMiHoYoPullRefreshLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MiHoYoPullRefreshLayout.kt\ncom/mihoyo/hyperion/views/common/MiHoYoPullRefreshLayout\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,465:1\n1869#2,2:466\n*S KotlinDebug\n*F\n+ 1 MiHoYoPullRefreshLayout.kt\ncom/mihoyo/hyperion/views/common/MiHoYoPullRefreshLayout\n*L\n344#1:466,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class MiHoYoPullRefreshLayout extends android.widget.LinearLayout {

    @D60.l
    public static final com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.c w = new com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.c(null);
    public static final int x = 8;
    public static final float y = 2.0f;
    public static final float z = 0.5f;
    public final int a;
    public int b;
    public final int c;
    public int d;
    public android.view.View e;

    @D60.l
    public final com.mihoyo.hyperion.views.common.MiHoYoRefreshView f;
    public boolean g;
    public boolean h;
    public boolean i;

    @D60.m
    public com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.d j;

    @D60.m
    public com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.e k;

    @D60.m
    public com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.f l;

    @D60.m
    public com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.b m;
    public long n;
    public float o;

    @D60.l
    public final kotlin.Lazy p;
    public final int q;
    public boolean r;
    public boolean s;
    public boolean t;
    public final Wx.B<java.lang.Long> u;

    @D60.l
    public final com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.h v;

    public static class a implements android.animation.Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@D60.l android.animation.Animator animator) {
            kotlin.jvm.internal.K.p(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@D60.l android.animation.Animator animator) {
            kotlin.jvm.internal.K.p(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@D60.l android.animation.Animator animator) {
            kotlin.jvm.internal.K.p(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@D60.l android.animation.Animator animator) {
            kotlin.jvm.internal.K.p(animator, "animation");
        }
    }

    public interface b {
        boolean c();
    }

    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public c() {
        }
    }

    public interface d {
        void onRefresh();
    }

    public interface e {
        boolean a();
    }

    public interface f {
        void a(int i);
    }

    public static final class g implements android.animation.Animator.AnimatorListener {
        public g() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(android.animation.Animator animator) {
            kotlin.jvm.internal.K.p(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator animator) {
            kotlin.jvm.internal.K.p(animator, "animation");
            com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.this.getInnerRefreshView().c();
            com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.this.i = false;
            com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout miHoYoPullRefreshLayout = com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.this;
            android.view.View view = miHoYoPullRefreshLayout.e;
            if (view == null) {
                kotlin.jvm.internal.K.S("mDragChildView");
                view = null;
            }
            miHoYoPullRefreshLayout.d = view.getTop();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(android.animation.Animator animator) {
            kotlin.jvm.internal.K.p(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(android.animation.Animator animator) {
            kotlin.jvm.internal.K.p(animator, "animation");
            com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.this.i = true;
            com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.this.getInnerRefreshView().c();
        }
    }

    public static final class h extends com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.a {
        public h() {
        }

        @Override // com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.a, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator animator) {
            kotlin.jvm.internal.K.p(animator, "animation");
            com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.this.i = false;
            com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.this.getInnerRefreshView().b();
            if (com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.this.getNeedTrackRefresh()) {
                nq.r.O(com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.this.getRefreshIsNowTrack());
            }
            com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.d dVar = com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.this.j;
            if (dVar != null) {
                dVar.onRefresh();
            }
            com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout miHoYoPullRefreshLayout = com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.this;
            android.view.View view = miHoYoPullRefreshLayout.e;
            if (view == null) {
                kotlin.jvm.internal.K.S("mDragChildView");
                view = null;
            }
            miHoYoPullRefreshLayout.d = view.getTop();
        }

        @Override // com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.a, android.animation.Animator.AnimatorListener
        public void onAnimationStart(android.animation.Animator animator) {
            kotlin.jvm.internal.K.p(animator, "animation");
            com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.this.i = true;
            com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.this.getInnerRefreshView().setVisibility(0);
            cy.c cVarD5 = com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.this.u.D5();
            kotlin.jvm.internal.K.o(cVarD5, "subscribe(...)");
            androidx.appcompat.app.AppCompatActivity context = com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.this.getContext();
            kotlin.jvm.internal.K.n(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            Fs.k.f(cVarD5, context);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiHoYoPullRefreshLayout(@D60.l android.content.Context context) {
        super(context);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = 20;
        this.b = (20 * 2) + 180;
        this.c = -(20 + 180);
        android.content.Context context2 = getContext();
        kotlin.jvm.internal.K.o(context2, "getContext(...)");
        this.f = new com.mihoyo.hyperion.views.common.MiHoYoRefreshView(context2);
        this.n = 400L;
        this.p = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: es.S
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.N();
            }
        });
        this.q = android.view.ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.s = true;
        this.t = true;
        Wx.B bB4 = Wx.B.g3(15L, java.util.concurrent.TimeUnit.SECONDS).a6(1L).b4(Zx.a.c());
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: es.T
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.O(this.a, (java.lang.Long) obj);
            }
        };
        this.u = bB4.Y1(new fy.g() { // from class: es.U
            public final void accept(java.lang.Object obj) {
                com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.P(function1, obj);
            }
        });
        this.v = new com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.h();
        K();
    }

    public static final void C(com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout miHoYoPullRefreshLayout, android.animation.ValueAnimator valueAnimator) {
        kotlin.jvm.internal.K.p(valueAnimator, "it");
        java.lang.Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.K.n(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        miHoYoPullRefreshLayout.Q(((java.lang.Integer) animatedValue).intValue());
    }

    public static final void E(com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout miHoYoPullRefreshLayout, android.animation.ValueAnimator valueAnimator) {
        kotlin.jvm.internal.K.p(valueAnimator, "it");
        java.lang.Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.K.n(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        miHoYoPullRefreshLayout.Q(((java.lang.Integer) animatedValue).intValue());
    }

    private final boolean G() {
        com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.b bVar = this.m;
        if (bVar != null) {
            kotlin.jvm.internal.K.m(bVar);
            return bVar.c();
        }
        android.view.View view = this.e;
        androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout = null;
        if (view == null) {
            kotlin.jvm.internal.K.S("mDragChildView");
            view = null;
        }
        if (view instanceof androidx.coordinatorlayout.widget.CoordinatorLayout) {
            androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout2 = this.e;
            if (coordinatorLayout2 == null) {
                kotlin.jvm.internal.K.S("mDragChildView");
            } else {
                coordinatorLayout = coordinatorLayout2;
            }
            androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout3 = coordinatorLayout;
            return coordinatorLayout3.getChildCount() <= 0 || coordinatorLayout3.getChildAt(0).getTop() >= 0;
        }
        android.view.View view2 = this.e;
        if (view2 == null) {
            kotlin.jvm.internal.K.S("mDragChildView");
            view2 = null;
        }
        if (view2 instanceof androidx.recyclerview.widget.RecyclerView) {
            androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout4 = this.e;
            if (coordinatorLayout4 == null) {
                kotlin.jvm.internal.K.S("mDragChildView");
            } else {
                coordinatorLayout = coordinatorLayout4;
            }
            return coordinatorLayout.canScrollVertically(-1);
        }
        android.view.View view3 = this.e;
        if (view3 == null) {
            kotlin.jvm.internal.K.S("mDragChildView");
            view3 = null;
        }
        if (view3 instanceof androidx.viewpager.widget.ViewPager) {
            android.view.View view4 = this.e;
            if (view4 == null) {
                kotlin.jvm.internal.K.S("mDragChildView");
                view4 = null;
            }
            androidx.viewpager.widget.ViewPager viewPager = (androidx.viewpager.widget.ViewPager) view4;
            if (viewPager.getChildCount() > 0) {
                return H(viewPager);
            }
            androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout5 = this.e;
            if (coordinatorLayout5 == null) {
                kotlin.jvm.internal.K.S("mDragChildView");
            } else {
                coordinatorLayout = coordinatorLayout5;
            }
            return coordinatorLayout.canScrollVertically(-1);
        }
        android.view.View view5 = this.e;
        if (view5 == null) {
            kotlin.jvm.internal.K.S("mDragChildView");
            view5 = null;
        }
        if (view5 instanceof android.view.ViewGroup) {
            android.view.View view6 = this.e;
            if (view6 == null) {
                kotlin.jvm.internal.K.S("mDragChildView");
                view6 = null;
            }
            android.view.ViewGroup viewGroup = (android.view.ViewGroup) view6;
            Ny.g0 it = uz.u.W1(0, viewGroup.getChildCount()).iterator();
            while (it.hasNext()) {
                android.view.View childAt = viewGroup.getChildAt(it.e());
                if (childAt == null) {
                    androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout6 = this.e;
                    if (coordinatorLayout6 == null) {
                        kotlin.jvm.internal.K.S("mDragChildView");
                    } else {
                        coordinatorLayout = coordinatorLayout6;
                    }
                    return coordinatorLayout.canScrollVertically(-1);
                }
                if (childAt instanceof androidx.recyclerview.widget.RecyclerView) {
                    return F((androidx.recyclerview.widget.RecyclerView) childAt);
                }
            }
        }
        androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout7 = this.e;
        if (coordinatorLayout7 == null) {
            kotlin.jvm.internal.K.S("mDragChildView");
        } else {
            coordinatorLayout = coordinatorLayout7;
        }
        return coordinatorLayout.canScrollVertically(-1);
    }

    private final void J() {
        if (getChildCount() > 0) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                android.view.View childAt = getChildAt(i);
                if (childAt != this.f) {
                    this.e = childAt;
                }
            }
        }
        if (this.e == null) {
            kotlin.jvm.internal.K.S("mDragChildView");
        }
    }

    private final void K() {
        setOrientation(1);
        setLayoutParams(new android.view.ViewGroup.LayoutParams(-1, -1));
        android.view.View view = this.f;
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = this.c;
        layoutParams.gravity = 1;
        layoutParams.bottomMargin = this.a;
        Ky.N0 n0 = Ky.N0.a;
        addView(view, 0, layoutParams);
        setWillNotDraw(false);
        androidx.core.view.x0.S1(this, true);
    }

    public static final android.view.animation.DecelerateInterpolator N() {
        return new android.view.animation.DecelerateInterpolator(2.0f);
    }

    public static final Ky.N0 O(com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout miHoYoPullRefreshLayout, java.lang.Long l) {
        if (miHoYoPullRefreshLayout.g) {
            miHoYoPullRefreshLayout.setRefreshing(false);
        }
        return Ky.N0.a;
    }

    public static final void P(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final void S(kotlin.jvm.functions.Function0 function0) {
        function0.invoke();
    }

    public static final void T(com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout miHoYoPullRefreshLayout, android.animation.ValueAnimator valueAnimator) {
        kotlin.jvm.internal.K.p(valueAnimator, "it");
        java.lang.Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.K.n(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        miHoYoPullRefreshLayout.Q(((java.lang.Integer) animatedValue).intValue());
    }

    private final android.view.animation.DecelerateInterpolator getMDecelerateInterpolator() {
        return (android.view.animation.DecelerateInterpolator) this.p.getValue();
    }

    public final void B() {
        android.animation.ValueAnimator valueAnimatorOfInt = android.animation.ValueAnimator.ofInt(this.d, 0);
        valueAnimatorOfInt.setDuration(this.n);
        valueAnimatorOfInt.setInterpolator(getMDecelerateInterpolator());
        valueAnimatorOfInt.addListener(new com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.g());
        valueAnimatorOfInt.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() { // from class: es.Q
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
                com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.C(this.a, valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
    }

    public final void D() {
        android.animation.ValueAnimator valueAnimatorOfInt = android.animation.ValueAnimator.ofInt(this.d, this.b);
        valueAnimatorOfInt.setDuration(this.n);
        valueAnimatorOfInt.setInterpolator(getMDecelerateInterpolator());
        valueAnimatorOfInt.addListener(this.v);
        valueAnimatorOfInt.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() { // from class: es.P
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
                com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.E(this.a, valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
    }

    public final boolean F(androidx.recyclerview.widget.RecyclerView recyclerView) {
        if (recyclerView.getLayoutManager() instanceof androidx.recyclerview.widget.LinearLayoutManager) {
            androidx.recyclerview.widget.LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
            kotlin.jvm.internal.K.n(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (layoutManager.getOrientation() == 1) {
                androidx.recyclerview.widget.LinearLayoutManager layoutManager2 = recyclerView.getLayoutManager();
                kotlin.jvm.internal.K.n(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                return layoutManager2.findFirstCompletelyVisibleItemPosition() != 0;
            }
        }
        if (recyclerView.getLayoutManager() instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager) {
            androidx.recyclerview.widget.StaggeredGridLayoutManager layoutManager3 = recyclerView.getLayoutManager();
            kotlin.jvm.internal.K.n(layoutManager3, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
            if (layoutManager3.getOrientation() == 1) {
                androidx.recyclerview.widget.StaggeredGridLayoutManager layoutManager4 = recyclerView.getLayoutManager();
                kotlin.jvm.internal.K.n(layoutManager4, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
                return layoutManager4.r((int[]) null)[0] != 0;
            }
        }
        return recyclerView.canScrollVertically(-1);
    }

    public final boolean H(androidx.viewpager.widget.ViewPager viewPager) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        android.view.View view = null;
        try {
            int currentItem = viewPager.getCurrentItem();
            int childCount = viewPager.getChildCount();
            android.view.View childAt = null;
            for (int i = 0; i < childCount; i++) {
                childAt = viewPager.getChildAt(i);
                androidx.viewpager.widget.ViewPager.g layoutParams = childAt.getLayoutParams();
                kotlin.jvm.internal.K.n(layoutParams, "null cannot be cast to non-null type androidx.viewpager.widget.ViewPager.LayoutParams");
                androidx.viewpager.widget.ViewPager.g gVar = layoutParams;
                java.lang.reflect.Field declaredField = gVar.getClass().getDeclaredField("position");
                kotlin.jvm.internal.K.o(declaredField, "getDeclaredField(...)");
                declaredField.setAccessible(true);
                java.lang.Object obj = declaredField.get(gVar);
                kotlin.jvm.internal.K.n(obj, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((java.lang.Integer) obj).intValue();
                if (!gVar.a && currentItem == iIntValue) {
                    break;
                }
            }
            if (childAt instanceof androidx.recyclerview.widget.RecyclerView) {
                return F((androidx.recyclerview.widget.RecyclerView) childAt);
            }
        } catch (java.lang.IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (java.lang.IllegalArgumentException e3) {
            e3.printStackTrace();
        } catch (java.lang.NoSuchFieldException e4) {
            e4.printStackTrace();
        }
        android.view.View view2 = this.e;
        if (view2 == null) {
            kotlin.jvm.internal.K.S("mDragChildView");
        } else {
            view = view2;
        }
        return view.canScrollVertically(-1);
    }

    public final void I() {
        com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.d dVar = this.j;
        if (dVar != null) {
            dVar.onRefresh();
        }
    }

    public final boolean L() {
        return this.t;
    }

    public final boolean M() {
        return this.g;
    }

    public void Q(int i) {
        com.mihoyo.hyperion.views.common.MiHoYoRefreshView miHoYoRefreshView = this.f;
        android.view.ViewGroup.LayoutParams layoutParams = miHoYoRefreshView.getLayoutParams();
        kotlin.jvm.internal.K.n(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        android.widget.LinearLayout.LayoutParams layoutParams2 = (android.widget.LinearLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = this.c + i;
        miHoYoRefreshView.setLayoutParams(layoutParams2);
        this.d = i;
        com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.f fVar = this.l;
        if (fVar != null) {
            fVar.a(i);
        }
    }

    public final void R(@D60.l final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(function0, "lambda");
        setOnRefreshListener(new com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.d() { // from class: es.V
            @Override // com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.d
            public final void onRefresh() {
                com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.S(function0);
            }
        });
    }

    @D60.l
    public final com.mihoyo.hyperion.views.common.MiHoYoRefreshView getInnerRefreshView() {
        return this.f;
    }

    @D60.m
    public final com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.e getInterceptEventListener() {
        return this.k;
    }

    @D60.m
    public final com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.b getMCanScrollUpDetector() {
        return this.m;
    }

    @D60.m
    public final com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.f getMVerticalOffsetListener() {
        return this.l;
    }

    public final boolean getNeedTrackRefresh() {
        return this.s;
    }

    public final boolean getRefreshIsNowTrack() {
        return this.r;
    }

    public final float getRefreshViewOffset() {
        return this.f.getTranslationY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.g) {
            setRefreshing(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(@D60.l android.view.MotionEvent motionEvent) {
        kotlin.jvm.internal.K.p(motionEvent, "ev");
        if (!isEnabled() || !this.t || G()) {
            return false;
        }
        if (this.g) {
            return motionEvent.getAction() == 2;
        }
        com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.e eVar = this.k;
        if ((eVar != null && eVar != null && !eVar.a()) || motionEvent.getY() == -1.0f) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.h = false;
            this.o = motionEvent.getY();
        } else if (action == 1) {
            this.h = false;
        } else if (action != 2) {
            if (action == 3) {
            }
        } else if (motionEvent.getY() - this.o > this.q && !this.h) {
            this.h = true;
        }
        if (this.h) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return this.h;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        J();
        int iMakeMeasureSpec = android.view.View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingRight()) - getPaddingLeft(), 1073741824);
        int iMakeMeasureSpec2 = android.view.View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824);
        android.view.View view = this.e;
        if (view == null) {
            kotlin.jvm.internal.K.S("mDragChildView");
            view = null;
        }
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f.measure(android.view.View.MeasureSpec.makeMeasureSpec(180, 1073741824), android.view.View.MeasureSpec.makeMeasureSpec(180, 1073741824));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        if (r0 != 3) goto L20;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(@D60.l android.view.MotionEvent motionEvent) {
        kotlin.jvm.internal.K.p(motionEvent, "ev");
        if (!this.h || this.g) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                float y2 = (motionEvent.getY() - this.o) * 0.5f;
                float f2 = y2 / this.b;
                if (f2 < 0.0f || java.lang.Float.isNaN(f2)) {
                    return false;
                }
                this.f.setPercent(java.lang.Math.min(1.0f, f2));
                Q((int) y2);
            }
            return true;
        }
        try {
            if ((motionEvent.getY() - this.o) * 0.5f > this.b) {
                this.f.setPercent(1.0f);
                this.g = true;
                D();
            } else {
                this.g = false;
                B();
            }
            this.h = false;
        } catch (java.lang.Exception unused) {
            this.g = false;
            B();
        }
        return false;
    }

    public final void setInterceptEventListener(@D60.m com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.e eVar) {
        this.k = eVar;
    }

    public final void setMCanScrollUpDetector(@D60.m com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.b bVar) {
        this.m = bVar;
    }

    public final void setMVerticalOffsetListener(@D60.m com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.f fVar) {
        this.l = fVar;
    }

    public final void setMaxRefreshPos(int i) {
        this.b = i;
    }

    public final void setNeedTrackRefresh(boolean z2) {
        this.s = z2;
    }

    public final void setOnRefreshListener(@D60.l com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.d dVar) {
        kotlin.jvm.internal.K.p(dVar, "listener");
        this.j = dVar;
    }

    public final void setRefreshEnabled(boolean z2) {
        this.t = z2;
    }

    public final void setRefreshIsNowTrack(boolean z2) {
        this.r = z2;
    }

    public final void setRefreshViewOffset(float f2) {
        this.f.setTranslationY(f2);
    }

    public final void setRefreshing(boolean z2) {
        if (this.t && this.g != z2) {
            J();
            this.g = z2;
            if (!z2) {
                B();
                return;
            }
            this.f.setPercent(1.0f);
            android.animation.ValueAnimator valueAnimatorOfInt = android.animation.ValueAnimator.ofInt(0, this.b);
            valueAnimatorOfInt.setDuration(this.n);
            valueAnimatorOfInt.setInterpolator(getMDecelerateInterpolator());
            valueAnimatorOfInt.addListener(this.v);
            valueAnimatorOfInt.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() { // from class: es.O
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
                    com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.T(this.a, valueAnimator);
                }
            });
            valueAnimatorOfInt.start();
        }
    }

    public final void setVerticalOffsetListener(@D60.l com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.f fVar) {
        kotlin.jvm.internal.K.p(fVar, "verticalOffsetListener");
        this.l = fVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiHoYoPullRefreshLayout(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = 20;
        this.b = (20 * 2) + 180;
        this.c = -(20 + 180);
        android.content.Context context2 = getContext();
        kotlin.jvm.internal.K.o(context2, "getContext(...)");
        this.f = new com.mihoyo.hyperion.views.common.MiHoYoRefreshView(context2);
        this.n = 400L;
        this.p = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: es.S
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.N();
            }
        });
        this.q = android.view.ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.s = true;
        this.t = true;
        Wx.B bB4 = Wx.B.g3(15L, java.util.concurrent.TimeUnit.SECONDS).a6(1L).b4(Zx.a.c());
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: es.T
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.O(this.a, (java.lang.Long) obj);
            }
        };
        this.u = bB4.Y1(new fy.g() { // from class: es.U
            public final void accept(java.lang.Object obj) {
                com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.P(function1, obj);
            }
        });
        this.v = new com.mihoyo.hyperion.views.common.MiHoYoPullRefreshLayout.h();
        K();
    }
}
