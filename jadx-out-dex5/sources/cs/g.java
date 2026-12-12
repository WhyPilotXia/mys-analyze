package cs;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nOkLayoutInflater.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkLayoutInflater.kt\ncom/mihoyo/hyperion/viewpreload/OkLayoutInflater\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,170:1\n117#2,13:171\n*S KotlinDebug\n*F\n+ 1 OkLayoutInflater.kt\ncom/mihoyo/hyperion/viewpreload/OkLayoutInflater\n*L\n72#1:171,13\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class g implements androidx.lifecycle.G {

    @D60.l
    public static final cs.g.b h = new cs.g.b(null);
    public static final int i = 8;

    @D60.l
    public static final java.lang.String j = "OkLayoutInflater";
    public android.content.Context a;

    @D60.m
    public androidx.fragment.app.Fragment b;

    @D60.l
    public final kotlin.Lazy c;

    @D60.l
    public final W00.A d;

    @D60.l
    public final java.util.concurrent.ThreadPoolExecutor e;

    @D60.l
    public final W00.A0 f;

    @D60.l
    public final W00.T g;

    public static final class a extends android.view.LayoutInflater {

        @D60.l
        public static final cs.g.a.C0117a a = new cs.g.a.C0117a(null);

        @D60.l
        public static final java.lang.String[] b = {"android.widget.", "android.webkit.", "android.app."};

        /* renamed from: cs.g$a$a, reason: collision with other inner class name */
        public static final class C0117a {
            public /* synthetic */ C0117a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C0117a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@D60.l android.content.Context context) {
            super(context);
            kotlin.jvm.internal.K.p(context, "context");
            if (context instanceof androidx.appcompat.app.AppCompatActivity) {
                android.view.LayoutInflater.Factory2 delegate = ((androidx.appcompat.app.AppCompatActivity) context).getDelegate();
                kotlin.jvm.internal.K.o(delegate, "getDelegate(...)");
                if (delegate instanceof android.view.LayoutInflater.Factory2) {
                    androidx.core.view.I.d(this, delegate);
                }
            }
        }

        @Override // android.view.LayoutInflater
        @D60.l
        public android.view.LayoutInflater cloneInContext(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "newContext");
            return new cs.g.a(context);
        }

        @Override // android.view.LayoutInflater
        @D60.l
        public android.view.View onCreateView(@D60.l java.lang.String str, @D60.l android.util.AttributeSet attributeSet) throws android.view.InflateException, java.lang.ClassNotFoundException {
            android.view.View viewCreateView;
            kotlin.jvm.internal.K.p(str, "name");
            kotlin.jvm.internal.K.p(attributeSet, "attrs");
            for (java.lang.String str2 : b) {
                try {
                    viewCreateView = createView(str, str2, attributeSet);
                } catch (java.lang.ClassNotFoundException unused) {
                }
                if (viewCreateView != null) {
                    return viewCreateView;
                }
            }
            android.view.View viewOnCreateView = super.onCreateView(str, attributeSet);
            kotlin.jvm.internal.K.o(viewOnCreateView, "onCreateView(...)");
            return viewOnCreateView;
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    @Zy.f(c = "com.mihoyo.hyperion.viewpreload.OkLayoutInflater$inflateView$3$1", f = "OkLayoutInflater.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super android.view.View>, java.lang.Object> {
        public int a;
        public final /* synthetic */ int c;
        public final /* synthetic */ android.view.ViewGroup d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, android.view.ViewGroup viewGroup, Wy.f<? super cs.g.c> fVar) {
            super(2, fVar);
            this.c = i;
            this.d = viewGroup;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return cs.g.this.new c(this.c, this.d, fVar);
        }

        public final java.lang.Object invoke(W00.T t, Wy.f<? super android.view.View> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            Yy.d.l();
            if (this.a != 0) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ky.f0.n(obj);
            return cs.g.this.g().inflate(this.c, this.d, false);
        }
    }

    @kotlin.jvm.internal.r0({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnDetach$1\n+ 2 OkLayoutInflater.kt\ncom/mihoyo/hyperion/viewpreload/OkLayoutInflater\n*L\n1#1,414:1\n73#2,2:415\n*E\n"})
    public static final class d implements android.view.View.OnAttachStateChangeListener {
        public final /* synthetic */ android.view.View a;
        public final /* synthetic */ cs.g b;

        public d(android.view.View view, cs.g gVar) {
            this.a = view;
            this.b = gVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@D60.l android.view.View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@D60.l android.view.View view) {
            this.a.removeOnAttachStateChangeListener(this);
            this.b.f();
        }
    }

    public g(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        this.c = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: cs.f
            public final java.lang.Object invoke() {
                return cs.g.o(this.a);
            }
        });
        W00.A aC = W00.r1.c((W00.Q0) null, 1, (java.lang.Object) null);
        this.d = aC;
        java.util.concurrent.ThreadPoolExecutor threadPoolExecutorB = cs.b.b(cs.b.a, 0, 0, 0L, null, "view-preload-pool", 0, 47, null);
        this.e = threadPoolExecutorB;
        W00.A0 a0D = W00.C0.d(threadPoolExecutorB);
        this.f = a0D;
        this.g = W00.U.a(a0D.E1(aC));
        n(context);
    }

    public static /* synthetic */ java.lang.Object i(cs.g gVar, int i2, android.view.ViewGroup viewGroup, boolean z, Wy.f fVar, int i3, java.lang.Object obj) {
        if ((i3 & 4) != 0) {
            z = false;
        }
        return gVar.h(i2, viewGroup, z, fVar);
    }

    public static /* synthetic */ java.lang.Object l(cs.g gVar, int i2, android.view.ViewGroup viewGroup, boolean z, Wy.f fVar, int i3, java.lang.Object obj) {
        if ((i3 & 4) != 0) {
            z = false;
        }
        return gVar.k(i2, viewGroup, z, fVar);
    }

    private final void n(android.content.Context context) {
        androidx.lifecycle.z lifecycle;
        this.a = context;
        androidx.fragment.app.Fragment fragment = this.b;
        if (fragment != null) {
            kotlin.jvm.internal.K.m(fragment);
            lifecycle = fragment.getViewLifecycleOwner().getLifecycle();
        } else {
            lifecycle = context instanceof androidx.lifecycle.K ? ((androidx.lifecycle.K) context).getLifecycle() : null;
        }
        if (lifecycle != null) {
            lifecycle.c(this);
        } else {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(j, "Current context does not seem to have a Lifecycle, make sure to call `cancel()` in your onDestroy or other appropriate lifecycle callback.");
        }
    }

    public static final cs.g.a o(cs.g gVar) {
        android.content.Context context = gVar.a;
        if (context == null) {
            kotlin.jvm.internal.K.S("context");
            context = null;
        }
        return new cs.g.a(context);
    }

    public final void e() {
        W00.Q0.a.b(this.d, (java.util.concurrent.CancellationException) null, 1, (java.lang.Object) null);
        W00.T0.t(this.d, (java.util.concurrent.CancellationException) null, 1, (java.lang.Object) null);
    }

    public final void f() {
        W00.T0.t(this.d, (java.util.concurrent.CancellationException) null, 1, (java.lang.Object) null);
    }

    public final cs.g.a g() {
        return (cs.g.a) this.c.getValue();
    }

    @D60.m
    public final java.lang.Object h(@i.J int i2, @D60.m android.view.ViewGroup viewGroup, boolean z, @D60.l Wy.f<? super android.view.View> fVar) {
        return k(i2, viewGroup, z, fVar);
    }

    public final java.lang.Object k(@i.J int i2, android.view.ViewGroup viewGroup, boolean z, Wy.f<? super android.view.View> fVar) {
        java.lang.Object objB;
        try {
            Ky.e0.a aVar = Ky.e0.b;
            objB = Ky.e0.b(g().inflate(i2, viewGroup, false));
        } catch (java.lang.Throwable th) {
            Ky.e0.a aVar2 = Ky.e0.b;
            objB = Ky.e0.b(Ky.f0.a(th));
        }
        if (Ky.e0.e(objB) == null) {
            return objB;
        }
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.e(j, "The background thread failed to inflate. Inflation falls back to the main thread.");
        if (!z) {
            return null;
        }
        java.lang.Object objH = W00.i.h(W00.m0.e(), new cs.g.c(i2, viewGroup, null), fVar);
        return objH == Yy.d.l() ? objH : (android.view.View) objH;
    }

    @D60.l
    public final android.view.LayoutInflater m() {
        cs.g.a aVarG = g();
        kotlin.jvm.internal.K.n(aVarG, "null cannot be cast to non-null type android.view.LayoutInflater");
        return aVarG;
    }

    public void onStateChanged(@D60.l androidx.lifecycle.K k, @D60.l androidx.lifecycle.z.a aVar) {
        kotlin.jvm.internal.K.p(k, "source");
        kotlin.jvm.internal.K.p(aVar, "event");
        if (aVar == androidx.lifecycle.z.a.ON_DESTROY) {
            e();
        }
    }

    @D60.l
    public final W00.T p() {
        return this.g;
    }

    public g(@D60.l androidx.fragment.app.Fragment fragment) {
        kotlin.jvm.internal.K.p(fragment, "fragment");
        this.c = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: cs.f
            public final java.lang.Object invoke() {
                return cs.g.o(this.a);
            }
        });
        W00.A aC = W00.r1.c((W00.Q0) null, 1, (java.lang.Object) null);
        this.d = aC;
        java.util.concurrent.ThreadPoolExecutor threadPoolExecutorB = cs.b.b(cs.b.a, 0, 0, 0L, null, "view-preload-pool", 0, 47, null);
        this.e = threadPoolExecutorB;
        W00.A0 a0D = W00.C0.d(threadPoolExecutorB);
        this.f = a0D;
        this.g = W00.U.a(a0D.E1(aC));
        this.b = fragment;
        android.content.Context contextRequireContext = fragment.requireContext();
        kotlin.jvm.internal.K.o(contextRequireContext, "requireContext(...)");
        n(contextRequireContext);
    }

    public g(@D60.l android.view.View view) {
        kotlin.jvm.internal.K.p(view, "view");
        this.c = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: cs.f
            public final java.lang.Object invoke() {
                return cs.g.o(this.a);
            }
        });
        W00.A aC = W00.r1.c((W00.Q0) null, 1, (java.lang.Object) null);
        this.d = aC;
        java.util.concurrent.ThreadPoolExecutor threadPoolExecutorB = cs.b.b(cs.b.a, 0, 0, 0L, null, "view-preload-pool", 0, 47, null);
        this.e = threadPoolExecutorB;
        W00.A0 a0D = W00.C0.d(threadPoolExecutorB);
        this.f = a0D;
        this.g = W00.U.a(a0D.E1(aC));
        this.a = view.getContext();
        if (!view.isAttachedToWindow()) {
            f();
        } else {
            view.addOnAttachStateChangeListener(new cs.g.d(view, this));
        }
    }
}
