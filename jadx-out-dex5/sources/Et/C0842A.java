package et;

@Ky.l(message = "use MHYReactHostWrapper instead")
@kotlin.jvm.internal.r0({"SMAP\nMHYReactNativeHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MHYReactNativeHost.kt\ncom/mihoyo/reactlibrary/manager/MHYReactNativeHost\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,201:1\n1557#2:202\n1628#2,3:203\n*S KotlinDebug\n*F\n+ 1 MHYReactNativeHost.kt\ncom/mihoyo/reactlibrary/manager/MHYReactNativeHost\n*L\n56#1:202\n56#1:203,3\n*E\n"})
/* renamed from: et.A, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0842A extends com.facebook.react.defaults.DefaultReactNativeHost {

    @D60.l
    public final android.app.Application a;
    public final boolean b;

    @D60.l
    public final et.h.a c;

    @D60.m
    public com.mihoyo.reactlibrary.view.MHYReactRootView d;

    @D60.m
    public android.app.Activity e;
    public boolean f;

    @D60.m
    public android.os.Bundle g;

    @D60.m
    public java.lang.reflect.Field h;

    @D60.l
    public final kotlin.Lazy i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0842A(@D60.l android.app.Application application, boolean z, @D60.l et.h.a aVar) {
        super(application);
        kotlin.jvm.internal.K.p(application, "application");
        kotlin.jvm.internal.K.p(aVar, "config");
        this.a = application;
        this.b = z;
        this.c = aVar;
        this.i = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: et.y
            public final java.lang.Object invoke() {
                return et.C0842A.i();
            }
        });
    }

    public static /* synthetic */ com.mihoyo.reactlibrary.view.MHYReactRootView g(et.C0842A c0842a, android.app.Activity activity, android.os.Bundle bundle, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            bundle = null;
        }
        return c0842a.f(activity, bundle);
    }

    public static final bt.C0540a i() {
        return new bt.C0540a();
    }

    public static final Ky.N0 m(et.C0842A c0842a) {
        kotlin.jvm.internal.K.p(c0842a, "this$0");
        com.mihoyo.reactlibrary.view.MHYReactRootView mHYReactRootView = c0842a.d;
        if (mHYReactRootView != null) {
            mHYReactRootView.removeAllViews();
        }
        com.mihoyo.reactlibrary.view.MHYReactRootView mHYReactRootView2 = c0842a.d;
        if (mHYReactRootView2 != null) {
            mHYReactRootView2.setId(-1);
        }
        c0842a.d = null;
        c0842a.clear();
        return Ky.N0.a;
    }

    @D60.l
    public com.facebook.react.ReactInstanceManager createReactInstanceManager() {
        com.facebook.react.bridge.ReactMarker.logMarker(com.facebook.react.bridge.ReactMarkerConstants.BUILD_REACT_INSTANCE_MANAGER_START);
        com.facebook.react.ReactInstanceManagerBuilder choreographerProvider = com.facebook.react.ReactInstanceManager.builder().setApplication(this.a).setJSMainModulePath(getJSMainModuleName()).setUseDeveloperSupport(getUseDeveloperSupport()).setDevSupportManagerFactory(getDevSupportManagerFactory()).setDevLoadingViewManager(getDevLoadingViewManager()).setRequireActivity(getShouldRequireActivity()).setSurfaceDelegateFactory(getSurfaceDelegateFactory()).setLazyViewManagersEnabled(getLazyViewManagersEnabled()).setRedBoxHandler(getRedBoxHandler()).setJavaScriptExecutorFactory(getJavaScriptExecutorFactory()).setUIManagerProvider(getUIManagerProvider()).setInitialLifecycleState(com.facebook.react.common.LifecycleState.BEFORE_CREATE).setReactPackageTurboModuleManagerDelegateBuilder(getReactPackageTurboModuleManagerDelegateBuilder()).setChoreographerProvider(getChoreographerProvider());
        if (et.C0843B.a.b() != null) {
            choreographerProvider.setJSExceptionHandler(e());
        }
        for (com.facebook.react.ReactPackage reactPackage : getPackages()) {
            kotlin.jvm.internal.K.n(reactPackage, "null cannot be cast to non-null type com.facebook.react.ReactPackage");
            choreographerProvider.addPackage(reactPackage);
        }
        java.lang.String jSBundleFile = getJSBundleFile();
        if (!this.b) {
            if (jSBundleFile != null) {
                this.f = true;
                choreographerProvider.setJSBundleFile(jSBundleFile);
            } else {
                this.f = false;
                choreographerProvider.setBundleAssetName((java.lang.String) com.facebook.infer.annotation.Assertions.assertNotNull(getBundleAssetName()));
            }
        }
        com.facebook.react.ReactInstanceManager reactInstanceManagerBuild = choreographerProvider.build();
        com.facebook.react.bridge.ReactMarker.logMarker(com.facebook.react.bridge.ReactMarkerConstants.BUILD_REACT_INSTANCE_MANAGER_END);
        return reactInstanceManagerBuild;
    }

    public final bt.C0540a e() {
        return (bt.C0540a) this.i.getValue();
    }

    @D60.l
    public final com.mihoyo.reactlibrary.view.MHYReactRootView f(@D60.l android.app.Activity activity, @D60.m android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(activity, "activity");
        com.mihoyo.reactlibrary.view.MHYReactRootView mHYReactRootView = new com.mihoyo.reactlibrary.view.MHYReactRootView(activity, null, 0, 6, null);
        this.d = mHYReactRootView;
        mHYReactRootView.setIsFabric(true);
        com.mihoyo.reactlibrary.view.MHYReactRootView mHYReactRootView2 = this.d;
        if (mHYReactRootView2 != null) {
            mHYReactRootView2.startReactApplication(getReactInstanceManager(), this.c.h(), bundle);
        }
        com.mihoyo.reactlibrary.view.MHYReactRootView mHYReactRootView3 = this.d;
        kotlin.jvm.internal.K.m(mHYReactRootView3);
        return mHYReactRootView3;
    }

    @D60.m
    public java.lang.String getBundleAssetName() {
        if (this.b) {
            return null;
        }
        return ct.C0677b.a.v(this.c.h(), this.c.i());
    }

    @D60.m
    public java.lang.String getJSBundleFile() {
        if (this.b) {
            return null;
        }
        return ct.C0677b.a.r(this.a, this.c.h());
    }

    @D60.l
    public java.lang.String getJSMainModuleName() {
        return e60.C0802s.B1;
    }

    @D60.m
    public com.facebook.react.bridge.JavaScriptExecutorFactory getJavaScriptExecutorFactory() {
        com.facebook.hermes.reactexecutor.HermesExecutorFactory hermesExecutorFactory = new com.facebook.hermes.reactexecutor.HermesExecutorFactory();
        if (this.b) {
            hermesExecutorFactory.setDebuggerName("hylLab");
            hermesExecutorFactory.setEnableDebugger(true);
        }
        return hermesExecutorFactory;
    }

    @D60.l
    public java.util.List<com.facebook.react.ReactPackage> getPackages() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.List<com.facebook.react.ReactPackage> listK = this.c.k();
        java.util.ArrayList arrayList2 = new java.util.ArrayList(Ny.I.b0(listK, 10));
        java.util.Iterator<T> it = listK.iterator();
        while (it.hasNext()) {
            arrayList2.add((com.facebook.react.ReactPackage) it.next());
        }
        arrayList.addAll(arrayList2);
        arrayList.add(new com.facebook.react.shell.MainReactPackage((com.facebook.react.shell.MainPackageConfig) null, 1, (kotlin.jvm.internal.DefaultConstructorMarker) null));
        return arrayList;
    }

    public boolean getUseDeveloperSupport() {
        return this.b;
    }

    public final boolean h() {
        return this.f;
    }

    public boolean isHermesEnabled() {
        return true;
    }

    public boolean isNewArchEnabled() {
        return true;
    }

    public final void j() {
        com.mihoyo.reactlibrary.view.MHYReactRootView mHYReactRootView = this.d;
        if (mHYReactRootView != null) {
            mHYReactRootView.unmountReactApplication();
        }
        this.e = null;
        this.g = null;
        clear();
        this.d = null;
    }

    public final void k(@D60.l com.facebook.react.bridge.ReactContext reactContext) {
        kotlin.jvm.internal.K.p(reactContext, "context");
        if (et.C0843B.a.b() != null) {
            e().a(reactContext);
        }
    }

    public final void l() {
        com.mihoyo.reactlibrary.view.MHYReactRootView mHYReactRootView = this.d;
        if (mHYReactRootView != null) {
            mHYReactRootView.setBlockRemoveAllViews(true);
        }
        com.mihoyo.reactlibrary.view.MHYReactRootView mHYReactRootView2 = this.d;
        if (mHYReactRootView2 != null) {
            mHYReactRootView2.setBlockRestId(true);
        }
        com.mihoyo.reactlibrary.view.MHYReactRootView mHYReactRootView3 = this.d;
        if (mHYReactRootView3 != null) {
            mHYReactRootView3.unmountReactApplication();
        }
        ht.l.a.h(50L, new kotlin.jvm.functions.Function0() { // from class: et.z
            public final java.lang.Object invoke() {
                return et.C0842A.m(this.a);
            }
        });
    }
}
