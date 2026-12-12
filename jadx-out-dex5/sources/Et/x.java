package et;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class x extends com.facebook.react.ReactActivityDelegate {

    @D60.l
    public final com.mihoyo.reactlibrary.activity.MHYReactBaseActivity a;

    @D60.l
    public final java.lang.String b;

    @D60.m
    public android.os.Bundle c;

    @D60.l
    public final kotlin.Lazy d;

    @D60.m
    public com.facebook.react.interfaces.fabric.ReactSurface e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public x(@D60.l com.mihoyo.reactlibrary.activity.MHYReactBaseActivity mHYReactBaseActivity, @D60.l java.lang.String str) {
        super(mHYReactBaseActivity, str);
        kotlin.jvm.internal.K.p(mHYReactBaseActivity, "activity");
        kotlin.jvm.internal.K.p(str, "mainComponentName");
        this.a = mHYReactBaseActivity;
        this.b = str;
        this.d = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: et.v
            public final java.lang.Object invoke() {
                return et.x.v(this.a);
            }
        });
    }

    public static /* synthetic */ void g(et.x xVar, android.os.Bundle bundle, int i, java.lang.Object obj) throws com.facebook.react.bridge.ReactNoCrashSoftException {
        if ((i & 1) != 0) {
            bundle = null;
        }
        xVar.f(bundle);
    }

    public static final Ky.N0 h(et.x xVar) {
        kotlin.jvm.internal.K.p(xVar, "this$0");
        Vs.b.a.a("MhyReactNativeDelegate", "delegateLoadApp: host is ready callback");
        xVar.p();
        return Ky.N0.a;
    }

    public static final Ky.N0 n(et.x xVar, ft.C0956a c0956a) {
        kotlin.jvm.internal.K.p(xVar, "this$0");
        kotlin.jvm.internal.K.p(c0956a, "$wrapper");
        Vs.b.a.a("MhyReactNativeDelegate", "doBizLoad: host is ready callback");
        xVar.o(c0956a);
        return Ky.N0.a;
    }

    public static final ft.j v(et.x xVar) {
        kotlin.jvm.internal.K.p(xVar, "this$0");
        et.h hVar = et.h.a;
        android.app.Application application = xVar.a.getApplication();
        kotlin.jvm.internal.K.o(application, "getApplication(...)");
        return hVar.h(application, xVar.b);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.facebook.react.bridge.ReactNoCrashSoftException */
    public final void f(@D60.m android.os.Bundle bundle) throws com.facebook.react.bridge.ReactNoCrashSoftException {
        this.c = bundle;
        if (!com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture()) {
            throw new com.facebook.react.bridge.ReactNoCrashSoftException("Bridgeless must open");
        }
        if (r().v()) {
            this.a.U4(true);
            r().B(false);
        }
        if (r() instanceof ft.C0956a) {
            m();
        } else if (r().u()) {
            Vs.b.a.a("MhyReactNativeDelegate", "delegateLoadApp: host is ready");
            p();
        } else {
            Vs.b.a.a("MhyReactNativeDelegate", "delegateLoadApp: host is not ready,waiting...");
            r().A(new kotlin.jvm.functions.Function0() { // from class: et.u
                public final java.lang.Object invoke() {
                    return et.x.h(this.a);
                }
            });
        }
    }

    @D60.m
    public android.os.Bundle getLaunchOptions() {
        return this.c;
    }

    @D60.l
    public com.facebook.react.ReactHost getReactHost() {
        Vs.b.a.a("MhyReactNativeDelegate", "getReactHost: " + this.b);
        return q();
    }

    public final void i(@D60.m android.os.Bundle bundle) {
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        onCreate(bundle);
        Vs.b.a.a("MhyReactNativeDelegate", "loadApp cost time: " + (java.lang.System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public final void j() {
        onDestroy();
    }

    public final void k() {
        onPause();
    }

    public final void l() {
        onResume();
    }

    public void loadApp(@D60.m java.lang.String str) {
    }

    public final void m() {
        ft.j jVarR = r();
        final ft.C0956a c0956a = jVarR instanceof ft.C0956a ? (ft.C0956a) jVarR : null;
        if (c0956a != null) {
            if (c0956a.u()) {
                Vs.b.a.a("MhyReactNativeDelegate", "doBizLoad: host is ready");
                o(c0956a);
            } else {
                Vs.b.a.a("MhyReactNativeDelegate", "doBizLoad: host is not ready,waiting...");
                c0956a.A(new kotlin.jvm.functions.Function0() { // from class: et.w
                    public final java.lang.Object invoke() {
                        return et.x.n(this.a, c0956a);
                    }
                });
            }
        }
    }

    public final void o(ft.C0956a c0956a) {
        if (c0956a.D() == null) {
            if (this.e == null) {
                this.e = getReactHost().createSurface(this.a, this.b, this.c);
            }
            com.facebook.react.interfaces.fabric.ReactSurface reactSurface = this.e;
            if (reactSurface != null) {
                reactSurface.start();
            }
        } else {
            this.e = c0956a.C(this.a, this.c);
        }
        this.a.I4().addView(this.e != null ? r4.getView() : null, this.a.K4());
    }

    public void onDestroy() {
        try {
            com.facebook.react.interfaces.fabric.ReactSurface reactSurface = this.e;
            if (reactSurface != null) {
                reactSurface.stop();
            }
            this.e = null;
            Vs.b.a.a("MhyReactNativeDelegate", "ReactSurface stopped and cleared");
            r().w();
            super.onDestroy();
            q().onHostDestroy();
        } catch (java.lang.Throwable th) {
            Vs.b.a.b("MhyReactNativeDelegate", "Error stopping ReactSurface: " + th.getMessage());
            th.printStackTrace();
        }
    }

    public final void p() {
        com.facebook.react.ReactHost reactHost = getReactHost();
        java.lang.String strM = r().m();
        if (strM == null) {
            strM = "";
        }
        r().l().a(u(), strM);
        if (this.e == null) {
            this.e = reactHost.createSurface(this.a, this.b, this.c);
        }
        com.facebook.react.interfaces.fabric.ReactSurface reactSurface = this.e;
        if (reactSurface != null) {
            reactSurface.start();
        }
        this.a.I4().addView(this.e != null ? r0.getView() : null, this.a.K4());
    }

    @D60.l
    public final com.facebook.react.runtime.ReactHostImpl q() {
        return r().s();
    }

    @D60.l
    public final ft.j r() {
        return (ft.j) this.d.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.facebook.react.bridge.ReactNoCrashSoftException */
    @D60.l
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public et.C0842A getReactNativeHost() throws com.facebook.react.bridge.ReactNoCrashSoftException {
        throw new com.facebook.react.bridge.ReactNoCrashSoftException("Bridgeless must use ReactHost");
    }

    public final boolean t() {
        return et.C0843B.a.h();
    }

    public final boolean u() {
        return r().t();
    }
}
