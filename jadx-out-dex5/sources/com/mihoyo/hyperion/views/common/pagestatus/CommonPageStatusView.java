package com.mihoyo.hyperion.views.common.pagestatus;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nCommonPageStatusView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonPageStatusView.kt\ncom/mihoyo/hyperion/views/common/pagestatus/CommonPageStatusView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,402:1\n1#2:403\n256#3,2:404\n*S KotlinDebug\n*F\n+ 1 CommonPageStatusView.kt\ncom/mihoyo/hyperion/views/common/pagestatus/CommonPageStatusView\n*L\n238#1:404,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class CommonPageStatusView extends android.widget.FrameLayout {

    @D60.l
    public static final com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.a m = new com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.a(null);
    public static final int n = 8;

    @D60.l
    public static final com.mihoyo.hyperion.views.common.pagestatus.h.d o = new com.mihoyo.hyperion.views.common.pagestatus.h.d(com.mihoyo.hyperion.views.common.pagestatus.d.f.a(new kotlin.jvm.functions.Function1() { // from class: fs.q
        public final java.lang.Object invoke(java.lang.Object obj) {
            return com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.o((com.mihoyo.hyperion.views.common.pagestatus.d) obj);
        }
    }));

    @D60.l
    public fs.InterfaceC0942D a;

    @D60.l
    public final kotlin.jvm.functions.Function0<Ky.N0> b;

    @D60.m
    public android.view.ViewGroup.LayoutParams c;

    @D60.m
    public fs.InterfaceC0942D d;

    @D60.m
    public fs.InterfaceC0942D e;

    @D60.m
    public fs.InterfaceC0942D f;

    @D60.m
    public fs.InterfaceC0942D g;

    @D60.m
    public android.view.View h;

    @D60.m
    public kotlin.jvm.functions.Function0<Ky.N0> i;

    @D60.m
    public com.mihoyo.hyperion.views.common.pagestatus.h<?> j;

    @D60.m
    public com.mihoyo.hyperion.views.common.pagestatus.h<?> k;
    public boolean l;

    public static final class a {

        /* renamed from: com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView$a$a, reason: collision with other inner class name */
        public static final class C0094a implements fs.InterfaceC0944a {
            public com.mihoyo.hyperion.views.common.pagestatus.e a;
            public com.mihoyo.hyperion.views.common.pagestatus.f b;
            public kotlin.jvm.functions.Function0<Ky.N0> c;

            public C0094a(final java.lang.String str) {
                this.b = com.mihoyo.hyperion.views.common.pagestatus.f.b.a(new kotlin.jvm.functions.Function1() { // from class: fs.A
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.a.C0094a.h(str, (com.mihoyo.hyperion.views.common.pagestatus.f) obj);
                    }
                });
            }

            public static final Ky.N0 h(java.lang.String str, com.mihoyo.hyperion.views.common.pagestatus.f fVar) {
                kotlin.jvm.internal.K.p(fVar, "$this$get");
                fVar.b(str);
                return Ky.N0.a;
            }

            @Override // fs.InterfaceC0944a
            public void a(com.mihoyo.hyperion.views.common.pagestatus.f fVar) {
                this.b = fVar;
            }

            @Override // fs.InterfaceC0944a
            public void b(com.mihoyo.hyperion.views.common.pagestatus.e eVar) {
                this.a = eVar;
            }

            @Override // fs.InterfaceC0944a
            public void c(kotlin.jvm.functions.Function0<Ky.N0> function0) {
                this.c = function0;
            }

            @Override // fs.InterfaceC0944a
            public com.mihoyo.hyperion.views.common.pagestatus.e d() {
                return this.a;
            }

            @Override // fs.InterfaceC0944a
            public com.mihoyo.hyperion.views.common.pagestatus.f e() {
                return this.b;
            }

            @Override // fs.InterfaceC0944a
            public kotlin.jvm.functions.Function0<Ky.N0> f() {
                return this.c;
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Ky.N0 l(final java.lang.String str, final android.content.Context context, com.mihoyo.hyperion.views.common.pagestatus.d dVar) {
            kotlin.jvm.internal.K.p(dVar, "$this$get");
            dVar.a(com.mihoyo.hyperion.views.common.pagestatus.f.b.a(new kotlin.jvm.functions.Function1() { // from class: fs.r
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.a.m(str, context, (com.mihoyo.hyperion.views.common.pagestatus.f) obj);
                }
            }));
            dVar.j(com.mihoyo.hyperion.views.common.pagestatus.g.b.b);
            return Ky.N0.a;
        }

        public static final Ky.N0 m(java.lang.String str, android.content.Context context, com.mihoyo.hyperion.views.common.pagestatus.f fVar) {
            kotlin.jvm.internal.K.p(fVar, "$this$get");
            if (JA.P.O3(str)) {
                str = context.getString(Lj.b.r.l3);
                kotlin.jvm.internal.K.m(str);
            }
            fVar.b(str);
            return Ky.N0.a;
        }

        public static final Ky.N0 n(final java.lang.String str, final android.content.Context context, com.mihoyo.hyperion.views.common.pagestatus.d dVar) {
            kotlin.jvm.internal.K.p(dVar, "$this$get");
            dVar.a(com.mihoyo.hyperion.views.common.pagestatus.f.b.a(new kotlin.jvm.functions.Function1() { // from class: fs.s
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.a.o(str, context, (com.mihoyo.hyperion.views.common.pagestatus.f) obj);
                }
            }));
            dVar.j(com.mihoyo.hyperion.views.common.pagestatus.g.a.b);
            return Ky.N0.a;
        }

        public static final Ky.N0 o(java.lang.String str, android.content.Context context, com.mihoyo.hyperion.views.common.pagestatus.f fVar) {
            kotlin.jvm.internal.K.p(fVar, "$this$get");
            if (JA.P.O3(str)) {
                str = context.getString(Lj.b.r.l3);
                kotlin.jvm.internal.K.m(str);
            }
            fVar.b(str);
            return Ky.N0.a;
        }

        public static final Ky.N0 p(java.lang.String str, final java.lang.String str2, final android.content.Context context, com.mihoyo.hyperion.views.common.pagestatus.b bVar) {
            kotlin.jvm.internal.K.p(bVar, "$this$get");
            final boolean zG = kotlin.jvm.internal.K.g(str, Ds.c.a.q());
            bVar.a(com.mihoyo.hyperion.views.common.pagestatus.f.b.a(new kotlin.jvm.functions.Function1() { // from class: fs.y
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.a.q(str2, context, zG, (com.mihoyo.hyperion.views.common.pagestatus.f) obj);
                }
            }));
            if (zG) {
                bVar.b(com.mihoyo.hyperion.views.common.pagestatus.e.c.a(new kotlin.jvm.functions.Function1() { // from class: fs.z
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.a.r((com.mihoyo.hyperion.views.common.pagestatus.e) obj);
                    }
                }));
            }
            return Ky.N0.a;
        }

        public static final Ky.N0 q(java.lang.String str, android.content.Context context, boolean z, com.mihoyo.hyperion.views.common.pagestatus.f fVar) {
            kotlin.jvm.internal.K.p(fVar, "$this$get");
            if (JA.P.O3(str)) {
                str = context.getString(z ? Lj.b.r.X1 : Lj.b.r.W1);
                kotlin.jvm.internal.K.m(str);
            }
            fVar.b(str);
            return Ky.N0.a;
        }

        public static final Ky.N0 r(com.mihoyo.hyperion.views.common.pagestatus.e eVar) {
            kotlin.jvm.internal.K.p(eVar, "$this$get");
            return Ky.N0.a;
        }

        public static final Ky.N0 s(final java.lang.String str, final android.content.Context context, com.mihoyo.hyperion.views.common.pagestatus.c cVar) {
            kotlin.jvm.internal.K.p(cVar, "$this$get");
            cVar.a(com.mihoyo.hyperion.views.common.pagestatus.f.b.a(new kotlin.jvm.functions.Function1() { // from class: fs.t
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.a.t(str, context, (com.mihoyo.hyperion.views.common.pagestatus.f) obj);
                }
            }));
            return Ky.N0.a;
        }

        public static final Ky.N0 t(java.lang.String str, android.content.Context context, com.mihoyo.hyperion.views.common.pagestatus.f fVar) {
            kotlin.jvm.internal.K.p(fVar, "$this$get");
            if (JA.P.O3(str)) {
                str = context.getString(Lj.b.r.Y1);
                kotlin.jvm.internal.K.m(str);
            }
            fVar.b(str);
            return Ky.N0.a;
        }

        public final com.mihoyo.hyperion.views.common.pagestatus.h<?> k(final android.content.Context context, final java.lang.String str, final java.lang.String str2) {
            Ds.c cVar = Ds.c.a;
            fs.InterfaceC0944a interfaceC0944aA = (kotlin.jvm.internal.K.g(str, cVar.l()) || kotlin.jvm.internal.K.g(str, cVar.m())) ? com.mihoyo.hyperion.views.common.pagestatus.d.f.a(new kotlin.jvm.functions.Function1() { // from class: fs.u
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.a.l(str2, context, (com.mihoyo.hyperion.views.common.pagestatus.d) obj);
                }
            }) : (kotlin.jvm.internal.K.g(str, cVar.e()) || kotlin.jvm.internal.K.g(str, cVar.f())) ? com.mihoyo.hyperion.views.common.pagestatus.d.f.a(new kotlin.jvm.functions.Function1() { // from class: fs.v
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.a.n(str2, context, (com.mihoyo.hyperion.views.common.pagestatus.d) obj);
                }
            }) : (kotlin.jvm.internal.K.g(str, cVar.c()) || kotlin.jvm.internal.K.g(str, cVar.d()) || kotlin.jvm.internal.K.g(str, cVar.j()) || kotlin.jvm.internal.K.g(str, cVar.k()) || kotlin.jvm.internal.K.g(str, cVar.a()) || kotlin.jvm.internal.K.g(str, cVar.q())) ? com.mihoyo.hyperion.views.common.pagestatus.b.d.a(new kotlin.jvm.functions.Function1() { // from class: fs.w
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.a.p(str, str2, context, (com.mihoyo.hyperion.views.common.pagestatus.b) obj);
                }
            }) : (kotlin.jvm.internal.K.g(str, cVar.h()) || kotlin.jvm.internal.K.g(str, cVar.g()) || kotlin.jvm.internal.K.g(str, cVar.p()) || kotlin.jvm.internal.K.g(str, cVar.i())) ? com.mihoyo.hyperion.views.common.pagestatus.c.d.a(new kotlin.jvm.functions.Function1() { // from class: fs.x
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.a.s(str2, context, (com.mihoyo.hyperion.views.common.pagestatus.c) obj);
                }
            }) : new com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.a.C0094a(str2);
            com.mihoyo.hyperion.views.common.pagestatus.h<?> dVar = interfaceC0944aA instanceof com.mihoyo.hyperion.views.common.pagestatus.d ? new com.mihoyo.hyperion.views.common.pagestatus.h.d((com.mihoyo.hyperion.views.common.pagestatus.d) interfaceC0944aA) : interfaceC0944aA instanceof com.mihoyo.hyperion.views.common.pagestatus.b ? new com.mihoyo.hyperion.views.common.pagestatus.h.b((com.mihoyo.hyperion.views.common.pagestatus.b) interfaceC0944aA) : interfaceC0944aA instanceof com.mihoyo.hyperion.views.common.pagestatus.c ? new com.mihoyo.hyperion.views.common.pagestatus.h.c((com.mihoyo.hyperion.views.common.pagestatus.c) interfaceC0944aA) : interfaceC0944aA instanceof fs.C0943E ? com.mihoyo.hyperion.views.common.pagestatus.h.a.d : new com.mihoyo.hyperion.views.common.pagestatus.h.e(interfaceC0944aA);
            dVar.c(str);
            return dVar;
        }

        public a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public CommonPageStatusView(@D60.l android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public static final Ky.N0 o(com.mihoyo.hyperion.views.common.pagestatus.d dVar) {
        kotlin.jvm.internal.K.p(dVar, "$this$get");
        dVar.j(com.mihoyo.hyperion.views.common.pagestatus.g.b.b);
        return Ky.N0.a;
    }

    public static final Ky.N0 p(com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView) {
        t(commonPageStatusView, new com.mihoyo.hyperion.views.common.pagestatus.h.d(com.mihoyo.hyperion.views.common.pagestatus.d.f.a(new kotlin.jvm.functions.Function1() { // from class: fs.p
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.q((com.mihoyo.hyperion.views.common.pagestatus.d) obj);
            }
        })), false, 2, null);
        return Ky.N0.a;
    }

    public static final Ky.N0 q(com.mihoyo.hyperion.views.common.pagestatus.d dVar) {
        kotlin.jvm.internal.K.p(dVar, "$this$get");
        dVar.j(com.mihoyo.hyperion.views.common.pagestatus.g.b.b);
        return Ky.N0.a;
    }

    public static /* synthetic */ void t(com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, com.mihoyo.hyperion.views.common.pagestatus.h hVar, boolean z, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshUi");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        commonPageStatusView.r(hVar, z);
    }

    public static /* synthetic */ void u(com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, java.lang.String str, java.lang.String str2, boolean z, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshUi");
        }
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            z = false;
        }
        commonPageStatusView.s(str, str2, z);
    }

    private final void w(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, boolean z, java.lang.String str6) {
        java.lang.String strB;
        java.lang.Integer numValueOf;
        com.mihoyo.hyperion.views.common.pagestatus.h<?> hVar = this.j;
        if (hVar == null || (strB = hVar.b()) == null) {
            strB = "unknown";
        }
        java.lang.String str7 = strB;
        int iIntValue = -1;
        if (z) {
            java.lang.String simpleName = getClass().getSimpleName();
            kotlin.jvm.internal.K.o(simpleName, "getSimpleName(...)");
            java.lang.String simpleName2 = getClass().getSimpleName();
            kotlin.jvm.internal.K.o(simpleName2, "getSimpleName(...)");
            android.view.View view = this.h;
            if (view != null) {
                android.view.ViewGroup viewGroup = view instanceof android.view.ViewGroup ? (android.view.ViewGroup) view : null;
                numValueOf = viewGroup != null ? java.lang.Integer.valueOf(viewGroup.getChildCount()) : null;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                }
            }
            Re.X.j(str, "unknown", simpleName, simpleName2, str7, (java.lang.Integer) null, java.lang.Integer.valueOf(iIntValue), (java.lang.Boolean) null, (java.lang.Boolean) null, (java.lang.Integer) null, str2, str3, str5, str6, 928, (java.lang.Object) null);
            return;
        }
        java.lang.String simpleName3 = getClass().getSimpleName();
        kotlin.jvm.internal.K.o(simpleName3, "getSimpleName(...)");
        java.lang.String simpleName4 = getClass().getSimpleName();
        kotlin.jvm.internal.K.o(simpleName4, "getSimpleName(...)");
        android.view.View view2 = this.h;
        if (view2 != null) {
            android.view.ViewGroup viewGroup2 = view2 instanceof android.view.ViewGroup ? (android.view.ViewGroup) view2 : null;
            numValueOf = viewGroup2 != null ? java.lang.Integer.valueOf(viewGroup2.getChildCount()) : null;
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            }
        }
        Re.X.g((java.lang.String) null, str, simpleName3, simpleName4, str7, (java.lang.Integer) null, java.lang.Integer.valueOf(iIntValue), (java.lang.Boolean) null, (java.lang.Boolean) null, (java.lang.Integer) null, str2, str3, str5, (java.lang.String) null, str6, 9121, (java.lang.Object) null);
    }

    public static /* synthetic */ void x(com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView commonPageStatusView, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, boolean z, java.lang.String str6, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trace");
        }
        commonPageStatusView.w(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) == 0 ? str5 : null, (i & 32) != 0 ? false : z, (i & 64) != 0 ? "" : str6);
    }

    @D60.m
    public final android.view.ViewGroup.LayoutParams getBearerLayoutParams() {
        return this.c;
    }

    @D60.m
    public final android.view.View getContentView() {
        return this.h;
    }

    @D60.m
    public final com.mihoyo.hyperion.views.common.pagestatus.h<?> getCurrentViewStatus() {
        return this.j;
    }

    @D60.l
    public final fs.InterfaceC0942D getDefaultBearer() {
        return this.a;
    }

    @D60.m
    public final fs.InterfaceC0942D getEmptyViewBearer() {
        fs.InterfaceC0942D interfaceC0942D = this.e;
        return interfaceC0942D == null ? this.a : interfaceC0942D;
    }

    @D60.m
    public final fs.InterfaceC0942D getErrorViewBearer() {
        fs.InterfaceC0942D interfaceC0942D = this.d;
        return interfaceC0942D == null ? this.a : interfaceC0942D;
    }

    @D60.m
    public final fs.InterfaceC0942D getLoadViewBearer() {
        fs.InterfaceC0942D interfaceC0942D = this.f;
        return interfaceC0942D == null ? this.a : interfaceC0942D;
    }

    @D60.m
    public final fs.InterfaceC0942D getOtherViewBearer() {
        return this.g;
    }

    @D60.m
    public final com.mihoyo.hyperion.views.common.pagestatus.h<?> getPreCurrentViewStatus() {
        return this.k;
    }

    public final boolean getRefreshOnAttach() {
        return this.l;
    }

    @D60.m
    public final kotlin.jvm.functions.Function0<Ky.N0> getRetryOrLoadCallback() {
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode()) {
            return;
        }
        y();
        com.mihoyo.hyperion.views.common.pagestatus.h<?> hVar = this.j;
        if (hVar == null && this.l) {
            t(this, o, false, 2, null);
            x(this, "status_view_attach", "refresh_default", "refresh_default_view_status", "no current status and refreshOnAttach true", "attach_content_if_needed", false, null, 96, null);
        } else {
            boolean z = hVar != null;
            x(this, "status_view_attach", "skip_default_refresh", "no_refresh", "already has status or refreshOnAttach false", "attach_content_if_needed", false, "hasCurrentStatus=" + z + " refreshOnAttach=" + this.l, 32, null);
        }
        android.view.View view = this.h;
        if (view != null) {
            if ((view != null ? view.getParent() : null) == null) {
                addView(this.h, getChildCount() - 1, getLayoutParams());
                x(this, "status_view_attach", "attach_content_view", "add_content_view", "content view detached", "finish_attach", false, null, 96, null);
                return;
            }
        }
        x(this, "status_view_attach", "content_already_attached_or_null", "skip_add_content_view", "content already attached or null", "finish_attach", false, null, 96, null);
    }

    public final void r(@D60.l com.mihoyo.hyperion.views.common.pagestatus.h<?> hVar, boolean z) {
        fs.InterfaceC0942D interfaceC0942D;
        fs.InterfaceC0942D errorViewBearer;
        java.lang.String strB;
        kotlin.jvm.internal.K.p(hVar, "status");
        if (!z && kotlin.jvm.internal.K.g(hVar, this.j)) {
            x(this, "refresh_ui", "same_status_return", "return", "status unchanged and not force", "skip", false, "status=" + hVar.b(), 32, null);
            return;
        }
        this.k = this.j;
        this.j = hVar;
        if (hVar instanceof com.mihoyo.hyperion.views.common.pagestatus.h.d) {
            com.mihoyo.hyperion.views.common.pagestatus.h.d dVar = (com.mihoyo.hyperion.views.common.pagestatus.h.d) hVar;
            if (kotlin.jvm.internal.K.g(dVar.a().g(), com.mihoyo.hyperion.views.common.pagestatus.g.a.b) && dVar.a().f() == null) {
                dVar.a().c(this.b);
            }
            fs.InterfaceC0942D loadViewBearer = getLoadViewBearer();
            if (loadViewBearer != null) {
                loadViewBearer.u(hVar, this, this.c);
            }
            if (kotlin.jvm.internal.K.g(dVar.a().g(), com.mihoyo.hyperion.views.common.pagestatus.g.b.b) && dVar.a().h()) {
                v();
                x(this, "refresh_ui", "load_start_and_auto_load", "retry_or_load", "load start with auto load", "invoke_callback", false, null, 96, null);
            }
        } else if (hVar instanceof com.mihoyo.hyperion.views.common.pagestatus.h.c) {
            com.mihoyo.hyperion.views.common.pagestatus.h.c cVar = (com.mihoyo.hyperion.views.common.pagestatus.h.c) hVar;
            if (cVar.a().f() == null) {
                cVar.a().c(this.b);
            }
            fs.InterfaceC0942D errorViewBearer2 = getErrorViewBearer();
            if (errorViewBearer2 != null) {
                errorViewBearer2.u(hVar, this, this.c);
            }
        } else if (hVar instanceof com.mihoyo.hyperion.views.common.pagestatus.h.b) {
            com.mihoyo.hyperion.views.common.pagestatus.h.b bVar = (com.mihoyo.hyperion.views.common.pagestatus.h.b) hVar;
            if (bVar.a().f() == null) {
                bVar.a().c(this.b);
            }
            fs.InterfaceC0942D emptyViewBearer = getEmptyViewBearer();
            if (emptyViewBearer != null) {
                emptyViewBearer.u(hVar, this, this.c);
            }
        } else if ((hVar instanceof com.mihoyo.hyperion.views.common.pagestatus.h.e) && (interfaceC0942D = this.g) != null) {
            interfaceC0942D.u(hVar, this, this.c);
        }
        com.mihoyo.hyperion.views.common.pagestatus.h<?> hVar2 = this.j;
        if (hVar2 instanceof com.mihoyo.hyperion.views.common.pagestatus.h.d) {
            errorViewBearer = getLoadViewBearer();
        } else if (hVar2 instanceof com.mihoyo.hyperion.views.common.pagestatus.h.b) {
            errorViewBearer = getEmptyViewBearer();
        } else if (hVar2 instanceof com.mihoyo.hyperion.views.common.pagestatus.h.c) {
            errorViewBearer = getErrorViewBearer();
        } else if (hVar2 instanceof com.mihoyo.hyperion.views.common.pagestatus.h.e) {
            errorViewBearer = this.g;
        } else {
            android.view.View view = this.h;
            if (view != null) {
                if ((view != null ? view.getParent() : null) == null) {
                    addView(this.h, getLayoutParams());
                }
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                android.view.View childAt = getChildAt(i);
                android.view.View view2 = this.h;
                boolean z2 = view2 != null && view2.getId() == childAt.getId() && kotlin.jvm.internal.K.g(this.h, childAt);
                kotlin.jvm.internal.K.m(childAt);
                childAt.setVisibility(z2 ? 0 : 8);
            }
            errorViewBearer = null;
        }
        com.mihoyo.hyperion.views.common.pagestatus.h<?> hVar3 = this.j;
        if (hVar3 == null || (strB = hVar3.b()) == null) {
            strB = "content";
        }
        java.lang.String str = strB;
        com.mihoyo.hyperion.views.common.pagestatus.h<?> hVar4 = this.k;
        java.lang.String strB2 = hVar4 != null ? hVar4.b() : null;
        com.mihoyo.hyperion.views.common.pagestatus.h<?> hVar5 = this.j;
        java.lang.String strB3 = hVar5 != null ? hVar5.b() : null;
        android.view.View view3 = this.h;
        x(this, "refresh_ui", str, "apply_status_visibility", "status branch handled", "setup_visible_or_finish", false, "preStatus=" + strB2 + " curStatus=" + strB3 + " contentParentNull=" + ((view3 != null ? view3.getParent() : null) == null), 32, null);
        if (errorViewBearer != null) {
            errorViewBearer.setEnabled(isEnabled());
        }
        if (errorViewBearer != null) {
            errorViewBearer.h(this.h, this.k, this.j);
        }
    }

    @Ky.l(message = "请使用refreshUi(status:ViewStatus)方法", replaceWith = @Ky.c0(expression = "refreshUi(statusToViewStatus(statusType, str))", imports = {"com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.Companion.statusToViewStatus"}))
    public final void s(@D60.l java.lang.String str, @D60.l java.lang.String str2, boolean z) {
        kotlin.jvm.internal.K.p(str, "statusType");
        kotlin.jvm.internal.K.p(str2, "str");
        com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.a aVar = m;
        android.content.Context context = getContext();
        kotlin.jvm.internal.K.o(context, "getContext(...)");
        r(aVar.k(context, str, str2), z);
    }

    public final void setBearerLayoutParams(@D60.m android.view.ViewGroup.LayoutParams layoutParams) {
        this.c = layoutParams;
    }

    public final void setContentView(@D60.m android.view.View view) {
        this.h = view;
    }

    public final void setDefaultBearer(@D60.l fs.InterfaceC0942D interfaceC0942D) {
        kotlin.jvm.internal.K.p(interfaceC0942D, "<set-?>");
        this.a = interfaceC0942D;
    }

    public final void setEmptyViewBearer(@D60.m fs.InterfaceC0942D interfaceC0942D) {
        this.e = interfaceC0942D;
    }

    public final void setErrorViewBearer(@D60.m fs.InterfaceC0942D interfaceC0942D) {
        this.d = interfaceC0942D;
    }

    public final void setLoadViewBearer(@D60.m fs.InterfaceC0942D interfaceC0942D) {
        this.f = interfaceC0942D;
    }

    public final void setOtherViewBearer(@D60.m fs.InterfaceC0942D interfaceC0942D) {
        this.g = interfaceC0942D;
    }

    public final void setRefreshOnAttach(boolean z) {
        this.l = z;
    }

    public final void setRetryOrLoadCallback(@D60.m kotlin.jvm.functions.Function0<Ky.N0> function0) {
        this.i = function0;
    }

    public void v() {
        kotlin.jvm.functions.Function0<Ky.N0> function0 = this.i;
        if (function0 != null) {
            function0.invoke();
        }
        kotlin.jvm.functions.Function0<Ky.N0> function02 = this.i;
        x(this, "retry_or_load", function02 == null ? "callback_null" : "callback_invoke", function02 == null ? "skip" : "invoke", "status click or load start", "trigger_upstream_load", false, null, 96, null);
    }

    public final void y() {
        if (getChildCount() > 0 && this.h == null) {
            android.view.View childAt = getChildAt(0);
            this.h = childAt;
            if (childAt != null) {
                Re.P.k0(childAt);
            }
            x(this, "try_init_content_view", "init_success", "set_first_child_as_content", "contentView null and has child", "use_for_status_switch", false, null, 96, null);
            return;
        }
        x(this, "try_init_content_view", "skip", "no_init", "no child or contentView already set", "return", false, "childCount=" + getChildCount() + " hasContentView=" + (this.h != null), 32, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public CommonPageStatusView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public /* synthetic */ CommonPageStatusView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public CommonPageStatusView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = new com.mihoyo.hyperion.views.common.pagestatus.MiHoYoPageStatusBearer(context, null, 0, 6, null);
        this.b = new kotlin.jvm.functions.Function0() { // from class: fs.o
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.p(this.a);
            }
        };
        this.l = true;
    }
}
