package com.mihoyo.hyperion.views.common.pagestatus;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {
    public static final boolean A(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView) {
        return (commonPageStatusView != null ? commonPageStatusView.getCurrentViewStatus() : null) instanceof com.mihoyo.hyperion.views.common.pagestatus.h.a;
    }

    public static final boolean B(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, @D60.m java.lang.Boolean bool) {
        if (commonPageStatusView == null) {
            return false;
        }
        com.mihoyo.hyperion.views.common.pagestatus.h<?> currentViewStatus = commonPageStatusView.getCurrentViewStatus();
        if (bool == null) {
            return currentViewStatus instanceof com.mihoyo.hyperion.views.common.pagestatus.h.d;
        }
        if (!(currentViewStatus instanceof com.mihoyo.hyperion.views.common.pagestatus.h.d)) {
            return false;
        }
        com.mihoyo.hyperion.views.common.pagestatus.g gVarG = ((com.mihoyo.hyperion.views.common.pagestatus.h.d) currentViewStatus).a().g();
        return bool.booleanValue() ? kotlin.jvm.internal.K.g(gVarG, com.mihoyo.hyperion.views.common.pagestatus.g.b.b) : kotlin.jvm.internal.K.g(gVarG, com.mihoyo.hyperion.views.common.pagestatus.g.a.b);
    }

    public static /* synthetic */ boolean C(com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, java.lang.Boolean bool, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            bool = null;
        }
        return B(commonPageStatusView, bool);
    }

    public static final void D(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView) {
        if (commonPageStatusView == null) {
            return;
        }
        com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.t(commonPageStatusView, com.mihoyo.hyperion.views.common.pagestatus.h.a.d, false, 2, null);
    }

    @kz.j
    public static final void E(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView) {
        J(commonPageStatusView, 0, 0, null, null, 15, null);
    }

    @kz.j
    public static final void F(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, @i.h0 int i) {
        J(commonPageStatusView, i, 0, null, null, 14, null);
    }

    @kz.j
    public static final void G(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, @i.h0 int i, @i.v int i2) {
        J(commonPageStatusView, i, i2, null, null, 12, null);
    }

    @kz.j
    public static final void H(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, @i.h0 int i, @i.v int i2, @D60.m java.lang.String str) {
        J(commonPageStatusView, i, i2, str, null, 8, null);
    }

    @kz.j
    public static final void I(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, @i.h0 int i, @i.v final int i2, @D60.m final java.lang.String str, @D60.m final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        if (commonPageStatusView == null) {
            return;
        }
        com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.t(commonPageStatusView, new com.mihoyo.hyperion.views.common.pagestatus.h.b(com.mihoyo.hyperion.views.common.pagestatus.b.d.a(new kotlin.jvm.functions.Function1() { // from class: fs.c
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.pagestatus.a.K(function0, str, i2, (com.mihoyo.hyperion.views.common.pagestatus.b) obj);
            }
        })), false, 2, null);
    }

    public static /* synthetic */ void J(com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, int i, int i2, java.lang.String str, kotlin.jvm.functions.Function0 function0, int i3, java.lang.Object obj) {
        android.content.Context context;
        if ((i3 & 1) != 0) {
            i = Lj.b.r.W1;
        }
        if ((i3 & 2) != 0) {
            i2 = Lj.b.h.kj;
        }
        if ((i3 & 4) != 0) {
            str = (commonPageStatusView == null || (context = commonPageStatusView.getContext()) == null) ? null : context.getString(i);
        }
        if ((i3 & 8) != 0) {
            function0 = null;
        }
        I(commonPageStatusView, i, i2, str, function0);
    }

    public static final Ky.N0 K(kotlin.jvm.functions.Function0 function0, final java.lang.String str, final int i, com.mihoyo.hyperion.views.common.pagestatus.b bVar) {
        kotlin.jvm.internal.K.p(bVar, "$this$get");
        bVar.a(com.mihoyo.hyperion.views.common.pagestatus.f.b.a(new kotlin.jvm.functions.Function1() { // from class: fs.f
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.pagestatus.a.L(str, (com.mihoyo.hyperion.views.common.pagestatus.f) obj);
            }
        }));
        bVar.b(com.mihoyo.hyperion.views.common.pagestatus.e.c.a(new kotlin.jvm.functions.Function1() { // from class: fs.g
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.pagestatus.a.M(i, (com.mihoyo.hyperion.views.common.pagestatus.e) obj);
            }
        }));
        bVar.c(function0);
        return Ky.N0.a;
    }

    public static final Ky.N0 L(java.lang.String str, com.mihoyo.hyperion.views.common.pagestatus.f fVar) {
        kotlin.jvm.internal.K.p(fVar, "$this$get");
        fVar.b(str);
        return Ky.N0.a;
    }

    public static final Ky.N0 M(int i, com.mihoyo.hyperion.views.common.pagestatus.e eVar) {
        kotlin.jvm.internal.K.p(eVar, "$this$get");
        eVar.d(java.lang.Integer.valueOf(i));
        return Ky.N0.a;
    }

    @kz.j
    public static final void N(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView) {
        S(commonPageStatusView, 0, 0, null, null, 15, null);
    }

    @kz.j
    public static final void O(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, @i.v int i) {
        S(commonPageStatusView, i, 0, null, null, 14, null);
    }

    @kz.j
    public static final void P(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, @i.v int i, @i.h0 int i2) {
        S(commonPageStatusView, i, i2, null, null, 12, null);
    }

    @kz.j
    public static final void Q(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, @i.v int i, @i.h0 int i2, @D60.m java.lang.String str) {
        S(commonPageStatusView, i, i2, str, null, 8, null);
    }

    @kz.j
    public static final void R(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, @i.v final int i, @i.h0 int i2, @D60.m final java.lang.String str, @D60.m final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        if (commonPageStatusView == null) {
            return;
        }
        com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.t(commonPageStatusView, new com.mihoyo.hyperion.views.common.pagestatus.h.c(com.mihoyo.hyperion.views.common.pagestatus.c.d.a(new kotlin.jvm.functions.Function1() { // from class: fs.h
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.pagestatus.a.T(function0, str, i, (com.mihoyo.hyperion.views.common.pagestatus.c) obj);
            }
        })), false, 2, null);
    }

    public static /* synthetic */ void S(com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, int i, int i2, java.lang.String str, kotlin.jvm.functions.Function0 function0, int i3, java.lang.Object obj) {
        android.content.Context context;
        if ((i3 & 1) != 0) {
            i = Lj.b.h.mj;
        }
        if ((i3 & 2) != 0) {
            i2 = Lj.b.r.Y1;
        }
        if ((i3 & 4) != 0) {
            str = (commonPageStatusView == null || (context = commonPageStatusView.getContext()) == null) ? null : context.getString(i2);
        }
        if ((i3 & 8) != 0) {
            function0 = null;
        }
        R(commonPageStatusView, i, i2, str, function0);
    }

    public static final Ky.N0 T(kotlin.jvm.functions.Function0 function0, final java.lang.String str, final int i, com.mihoyo.hyperion.views.common.pagestatus.c cVar) {
        kotlin.jvm.internal.K.p(cVar, "$this$get");
        cVar.a(com.mihoyo.hyperion.views.common.pagestatus.f.b.a(new kotlin.jvm.functions.Function1() { // from class: fs.n
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.pagestatus.a.U(str, (com.mihoyo.hyperion.views.common.pagestatus.f) obj);
            }
        }));
        cVar.b(com.mihoyo.hyperion.views.common.pagestatus.e.c.a(new kotlin.jvm.functions.Function1() { // from class: fs.d
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.pagestatus.a.V(i, (com.mihoyo.hyperion.views.common.pagestatus.e) obj);
            }
        }));
        cVar.c(function0);
        return Ky.N0.a;
    }

    public static final Ky.N0 U(java.lang.String str, com.mihoyo.hyperion.views.common.pagestatus.f fVar) {
        kotlin.jvm.internal.K.p(fVar, "$this$get");
        fVar.b(str);
        return Ky.N0.a;
    }

    public static final Ky.N0 V(int i, com.mihoyo.hyperion.views.common.pagestatus.e eVar) {
        kotlin.jvm.internal.K.p(eVar, "$this$get");
        eVar.d(java.lang.Integer.valueOf(i));
        return Ky.N0.a;
    }

    public static final void W(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView) {
        if (commonPageStatusView == null) {
            return;
        }
        com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.t(commonPageStatusView, new com.mihoyo.hyperion.views.common.pagestatus.h.d(com.mihoyo.hyperion.views.common.pagestatus.d.f.a(new kotlin.jvm.functions.Function1() { // from class: fs.m
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.pagestatus.a.X((com.mihoyo.hyperion.views.common.pagestatus.d) obj);
            }
        })), false, 2, null);
    }

    public static final Ky.N0 X(com.mihoyo.hyperion.views.common.pagestatus.d dVar) {
        kotlin.jvm.internal.K.p(dVar, "$this$get");
        dVar.j(com.mihoyo.hyperion.views.common.pagestatus.g.a.b);
        return Ky.N0.a;
    }

    @kz.j
    public static final void Y(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView) {
        c0(commonPageStatusView, 0, null, false, 7, null);
    }

    @kz.j
    public static final void Z(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, @i.h0 int i) {
        c0(commonPageStatusView, i, null, false, 6, null);
    }

    @kz.j
    public static final void a0(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, @i.h0 int i, @D60.m java.lang.String str) {
        c0(commonPageStatusView, i, str, false, 4, null);
    }

    @kz.j
    public static final void b0(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, @i.h0 int i, @D60.m final java.lang.String str, final boolean z) {
        if (commonPageStatusView == null) {
            return;
        }
        com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.t(commonPageStatusView, new com.mihoyo.hyperion.views.common.pagestatus.h.d(com.mihoyo.hyperion.views.common.pagestatus.d.f.a(new kotlin.jvm.functions.Function1() { // from class: fs.i
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.pagestatus.a.d0(z, str, (com.mihoyo.hyperion.views.common.pagestatus.d) obj);
            }
        })), false, 2, null);
    }

    public static /* synthetic */ void c0(com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, int i, java.lang.String str, boolean z, int i2, java.lang.Object obj) {
        android.content.Context context;
        if ((i2 & 1) != 0) {
            i = Lj.b.r.l3;
        }
        if ((i2 & 2) != 0) {
            str = (commonPageStatusView == null || (context = commonPageStatusView.getContext()) == null) ? null : context.getString(i);
        }
        if ((i2 & 4) != 0) {
            z = true;
        }
        b0(commonPageStatusView, i, str, z);
    }

    public static final Ky.N0 d0(boolean z, final java.lang.String str, com.mihoyo.hyperion.views.common.pagestatus.d dVar) {
        kotlin.jvm.internal.K.p(dVar, "$this$get");
        dVar.a(com.mihoyo.hyperion.views.common.pagestatus.f.b.a(new kotlin.jvm.functions.Function1() { // from class: fs.l
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.pagestatus.a.e0(str, (com.mihoyo.hyperion.views.common.pagestatus.f) obj);
            }
        }));
        dVar.i(z);
        dVar.j(com.mihoyo.hyperion.views.common.pagestatus.g.b.b);
        return Ky.N0.a;
    }

    public static final Ky.N0 e0(java.lang.String str, com.mihoyo.hyperion.views.common.pagestatus.f fVar) {
        kotlin.jvm.internal.K.p(fVar, "$this$get");
        fVar.b(str);
        return Ky.N0.a;
    }

    @kz.j
    public static final void f0(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView) {
        k0(commonPageStatusView, 0, 0, null, null, 15, null);
    }

    @kz.j
    public static final void g0(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, @i.v int i) {
        k0(commonPageStatusView, i, 0, null, null, 14, null);
    }

    @kz.j
    public static final void h0(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, @i.v int i, @i.h0 int i2) {
        k0(commonPageStatusView, i, i2, null, null, 12, null);
    }

    @kz.j
    public static final void i0(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, @i.v int i, @i.h0 int i2, @D60.m java.lang.String str) {
        k0(commonPageStatusView, i, i2, str, null, 8, null);
    }

    @kz.j
    public static final void j0(@D60.m com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, @i.v final int i, @i.h0 int i2, @D60.m final java.lang.String str, @D60.m final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        if (commonPageStatusView == null) {
            return;
        }
        com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.t(commonPageStatusView, new com.mihoyo.hyperion.views.common.pagestatus.h.c(com.mihoyo.hyperion.views.common.pagestatus.c.d.a(new kotlin.jvm.functions.Function1() { // from class: fs.e
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.pagestatus.a.l0(function0, str, i, (com.mihoyo.hyperion.views.common.pagestatus.c) obj);
            }
        })), false, 2, null);
    }

    public static /* synthetic */ void k0(com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, int i, int i2, java.lang.String str, kotlin.jvm.functions.Function0 function0, int i3, java.lang.Object obj) {
        android.content.Context context;
        if ((i3 & 1) != 0) {
            i = Lj.b.h.nj;
        }
        if ((i3 & 2) != 0) {
            i2 = Lj.b.r.o0;
        }
        if ((i3 & 4) != 0) {
            str = (commonPageStatusView == null || (context = commonPageStatusView.getContext()) == null) ? null : context.getString(i2);
        }
        if ((i3 & 8) != 0) {
            function0 = null;
        }
        j0(commonPageStatusView, i, i2, str, function0);
    }

    public static final Ky.N0 l0(kotlin.jvm.functions.Function0 function0, final java.lang.String str, final int i, com.mihoyo.hyperion.views.common.pagestatus.c cVar) {
        kotlin.jvm.internal.K.p(cVar, "$this$get");
        cVar.a(com.mihoyo.hyperion.views.common.pagestatus.f.b.a(new kotlin.jvm.functions.Function1() { // from class: fs.j
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.pagestatus.a.m0(str, (com.mihoyo.hyperion.views.common.pagestatus.f) obj);
            }
        }));
        cVar.b(com.mihoyo.hyperion.views.common.pagestatus.e.c.a(new kotlin.jvm.functions.Function1() { // from class: fs.k
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.pagestatus.a.n0(i, (com.mihoyo.hyperion.views.common.pagestatus.e) obj);
            }
        }));
        cVar.c(function0);
        return Ky.N0.a;
    }

    @D60.m
    @kz.j
    public static final com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView m(@D60.l android.app.Activity activity, @D60.m @i.D java.lang.Integer num, @D60.m android.view.ViewGroup.LayoutParams layoutParams, @D60.m kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(activity, "activity");
        android.view.View viewFindViewById = activity.findViewById(num != null ? num.intValue() : 16908290);
        android.view.ViewGroup viewGroup = viewFindViewById instanceof android.view.ViewGroup ? (android.view.ViewGroup) viewFindViewById : null;
        if (viewGroup == null) {
            android.view.View viewFindViewById2 = activity.findViewById(android.R.id.content);
            kotlin.jvm.internal.K.o(viewFindViewById2, "findViewById(...)");
            viewGroup = (android.view.ViewGroup) viewFindViewById2;
        }
        android.view.ViewGroup viewGroup2 = viewGroup;
        if (layoutParams == null) {
            layoutParams = viewGroup2.getLayoutParams();
        }
        android.view.ViewGroup.LayoutParams layoutParams2 = layoutParams;
        kotlin.jvm.internal.K.m(layoutParams2);
        return w(viewGroup2, layoutParams2, function0, null, 8, null);
    }

    public static final Ky.N0 m0(java.lang.String str, com.mihoyo.hyperion.views.common.pagestatus.f fVar) {
        kotlin.jvm.internal.K.p(fVar, "$this$get");
        fVar.b(str);
        return Ky.N0.a;
    }

    @D60.m
    @kz.j
    public static final com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView n(@D60.l android.app.Activity activity, @D60.m @i.D java.lang.Integer num, @D60.m kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(activity, "activity");
        return v(activity, num, null, function0, 4, null);
    }

    public static final Ky.N0 n0(int i, com.mihoyo.hyperion.views.common.pagestatus.e eVar) {
        kotlin.jvm.internal.K.p(eVar, "$this$get");
        eVar.d(java.lang.Integer.valueOf(i));
        return Ky.N0.a;
    }

    @D60.m
    @kz.j
    public static final com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView o(@D60.l android.app.Activity activity, @D60.m kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(activity, "activity");
        return v(activity, null, null, function0, 6, null);
    }

    @D60.m
    @kz.j
    public static final com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView p(@D60.l android.view.ViewGroup viewGroup, @D60.l android.view.ViewGroup.LayoutParams layoutParams, @D60.m kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(viewGroup, "rootAnchor");
        kotlin.jvm.internal.K.p(layoutParams, "layoutParams");
        return w(viewGroup, layoutParams, function0, null, 8, null);
    }

    @D60.m
    @kz.j
    public static final com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView q(@D60.l android.view.ViewGroup viewGroup, @D60.l android.view.ViewGroup.LayoutParams layoutParams, @D60.m kotlin.jvm.functions.Function0<Ky.N0> function0, @D60.m fs.InterfaceC0942D interfaceC0942D) {
        kotlin.jvm.internal.K.p(viewGroup, "rootAnchor");
        kotlin.jvm.internal.K.p(layoutParams, "layoutParams");
        android.view.ViewParent parent = viewGroup.getParent();
        com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView = null;
        android.view.ViewGroup viewGroup2 = parent instanceof android.view.ViewGroup ? (android.view.ViewGroup) parent : null;
        if (viewGroup2 == null) {
            return null;
        }
        int iIndexOfChild = viewGroup2.indexOfChild(viewGroup);
        if (-1 != iIndexOfChild) {
            viewGroup2.removeView(viewGroup);
            android.content.Context context = viewGroup.getContext();
            kotlin.jvm.internal.K.o(context, "getContext(...)");
            commonPageStatusView = new com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView(context, null, 0, 6, null);
            commonPageStatusView.setContentView(viewGroup);
            commonPageStatusView.setBearerLayoutParams(layoutParams);
            commonPageStatusView.setRetryOrLoadCallback(function0);
            if (interfaceC0942D != null) {
                commonPageStatusView.setDefaultBearer(interfaceC0942D);
            }
            viewGroup2.addView(commonPageStatusView, iIndexOfChild, viewGroup.getLayoutParams());
        }
        return commonPageStatusView;
    }

    @D60.m
    @kz.j
    public static final com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView r(@D60.l android.view.ViewGroup viewGroup, @D60.m kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(viewGroup, "rootAnchor");
        return w(viewGroup, null, function0, null, 10, null);
    }

    @D60.m
    @kz.j
    public static final com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView s(@D60.l androidx.fragment.app.Fragment fragment, @D60.m @i.D java.lang.Integer num, @D60.m android.view.ViewGroup.LayoutParams layoutParams, @D60.m kotlin.jvm.functions.Function0<Ky.N0> function0) {
        android.view.ViewGroup viewGroup;
        android.view.ViewGroup viewGroup2;
        android.view.ViewGroup viewGroup3;
        kotlin.jvm.internal.K.p(fragment, "fragment");
        if (num == null) {
            android.view.View view = fragment.getView();
            android.view.ViewParent parent = view != null ? view.getParent() : null;
            if (parent instanceof android.view.ViewGroup) {
                viewGroup = (android.view.ViewGroup) parent;
                viewGroup3 = viewGroup;
            }
            viewGroup3 = null;
        } else {
            android.view.View view2 = fragment.getView();
            if (view2 == null || (viewGroup2 = (android.view.ViewGroup) view2.findViewById(num.intValue())) == null) {
                android.view.View view3 = fragment.getView();
                android.view.ViewParent parent2 = view3 != null ? view3.getParent() : null;
                if (parent2 instanceof android.view.ViewGroup) {
                    viewGroup = (android.view.ViewGroup) parent2;
                    viewGroup3 = viewGroup;
                }
                viewGroup3 = null;
            } else {
                viewGroup3 = viewGroup2;
            }
        }
        if (viewGroup3 == null) {
            return null;
        }
        if (layoutParams == null) {
            layoutParams = viewGroup3.getLayoutParams();
        }
        android.view.ViewGroup.LayoutParams layoutParams2 = layoutParams;
        kotlin.jvm.internal.K.m(layoutParams2);
        return w(viewGroup3, layoutParams2, function0, null, 8, null);
    }

    @D60.m
    @kz.j
    public static final com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView t(@D60.l androidx.fragment.app.Fragment fragment, @D60.m @i.D java.lang.Integer num, @D60.m kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(fragment, "fragment");
        return x(fragment, num, null, function0, 4, null);
    }

    @D60.m
    @kz.j
    public static final com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView u(@D60.l androidx.fragment.app.Fragment fragment, @D60.m kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(fragment, "fragment");
        return x(fragment, null, null, function0, 6, null);
    }

    public static /* synthetic */ com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView v(android.app.Activity activity, java.lang.Integer num, android.view.ViewGroup.LayoutParams layoutParams, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            layoutParams = null;
        }
        return m(activity, num, layoutParams, function0);
    }

    public static /* synthetic */ com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView w(android.view.ViewGroup viewGroup, android.view.ViewGroup.LayoutParams layoutParams, kotlin.jvm.functions.Function0 function0, fs.InterfaceC0942D interfaceC0942D, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            layoutParams = viewGroup.getLayoutParams();
        }
        if ((i & 8) != 0) {
            interfaceC0942D = null;
        }
        return q(viewGroup, layoutParams, function0, interfaceC0942D);
    }

    public static /* synthetic */ com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView x(androidx.fragment.app.Fragment fragment, java.lang.Integer num, android.view.ViewGroup.LayoutParams layoutParams, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            layoutParams = null;
        }
        return s(fragment, num, layoutParams, function0);
    }

    @D60.m
    public static final com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView y(@D60.m android.app.Activity activity, @D60.m kotlin.jvm.functions.Function0<Ky.N0> function0) {
        if (activity == null) {
            return null;
        }
        return v(activity, null, null, function0, 6, null);
    }

    @D60.m
    public static final com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView z(@D60.m android.view.ViewGroup viewGroup, @D60.m kotlin.jvm.functions.Function0<Ky.N0> function0) {
        if (viewGroup == null) {
            return null;
        }
        return w(viewGroup, null, function0, null, 10, null);
    }
}
