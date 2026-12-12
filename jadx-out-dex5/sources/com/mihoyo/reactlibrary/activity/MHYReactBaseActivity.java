package com.mihoyo.reactlibrary.activity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class MHYReactBaseActivity extends androidx.appcompat.app.AppCompatActivity implements com.facebook.react.modules.core.DefaultHardwareBackBtnHandler, com.facebook.react.modules.core.PermissionAwareActivity, Ys.a, gt.InterfaceC0977a {
    public boolean b;

    @D60.l
    public final kotlin.Lazy a = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Ws.b
        public final java.lang.Object invoke() {
            return com.mihoyo.reactlibrary.activity.MHYReactBaseActivity.Q4(this.a);
        }
    });

    @D60.l
    public final kotlin.Lazy c = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Ws.c
        public final java.lang.Object invoke() {
            return com.mihoyo.reactlibrary.activity.MHYReactBaseActivity.X4(this.a);
        }
    });

    @D60.l
    public final kotlin.Lazy d = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Ws.d
        public final java.lang.Object invoke() {
            return com.mihoyo.reactlibrary.activity.MHYReactBaseActivity.R4(this.a);
        }
    });

    @D60.l
    public final kotlin.Lazy e = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Ws.e
        public final java.lang.Object invoke() {
            return com.mihoyo.reactlibrary.activity.MHYReactBaseActivity.M4(this.a);
        }
    });

    @D60.l
    public final kotlin.Lazy f = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Ws.f
        public final java.lang.Object invoke() {
            return com.mihoyo.reactlibrary.activity.MHYReactBaseActivity.P4(this.a);
        }
    });

    @D60.l
    public final kotlin.Lazy g = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Ws.g
        public final java.lang.Object invoke() {
            return com.mihoyo.reactlibrary.activity.MHYReactBaseActivity.Y4(this.a);
        }
    });

    /* JADX WARN: Multi-variable type inference failed */
    public static final android.os.Bundle M4(com.mihoyo.reactlibrary.activity.MHYReactBaseActivity mHYReactBaseActivity) {
        kotlin.jvm.internal.K.p(mHYReactBaseActivity, "this$0");
        return mHYReactBaseActivity.getIntent().getBundleExtra(ht.c.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final java.lang.String P4(com.mihoyo.reactlibrary.activity.MHYReactBaseActivity mHYReactBaseActivity) {
        kotlin.jvm.internal.K.p(mHYReactBaseActivity, "this$0");
        return mHYReactBaseActivity.getIntent().getStringExtra(ht.c.f);
    }

    public static final et.x Q4(com.mihoyo.reactlibrary.activity.MHYReactBaseActivity mHYReactBaseActivity) {
        kotlin.jvm.internal.K.p(mHYReactBaseActivity, "this$0");
        return mHYReactBaseActivity.D4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final java.lang.String R4(com.mihoyo.reactlibrary.activity.MHYReactBaseActivity mHYReactBaseActivity) {
        java.lang.String strH;
        kotlin.jvm.internal.K.p(mHYReactBaseActivity, "this$0");
        java.lang.String stringExtra = mHYReactBaseActivity.getIntent().getStringExtra("module");
        if (stringExtra == null) {
            stringExtra = "";
        }
        et.h.a aVar = et.h.a.u().get(stringExtra);
        return (aVar == null || (strH = aVar.h()) == null) ? "" : strH;
    }

    public static final Ky.N0 V4(com.mihoyo.reactlibrary.activity.MHYReactBaseActivity mHYReactBaseActivity, ht.n nVar) {
        kotlin.jvm.internal.K.p(mHYReactBaseActivity, "this$0");
        kotlin.jvm.internal.K.p(nVar, "it");
        java.lang.String string = nVar.f().getString("action");
        if (string == null) {
            return Ky.N0.a;
        }
        int i = nVar.f().getInt("hashCode");
        android.os.Bundle bundle = nVar.f().getBundle("data");
        if (bundle == null) {
            bundle = new android.os.Bundle();
        }
        if (mHYReactBaseActivity.hashCode() == i) {
            Vs.b.a.a("MHYReactBaseActivity", "onReactContextInitializedSuccess: currentHashCode is same as sourceHashCode, ignore event");
            return Ky.N0.a;
        }
        java.lang.String strE = nVar.e();
        if (kotlin.jvm.internal.K.g(strE, ht.f.d)) {
            mHYReactBaseActivity.S4(string, bundle);
        } else if (kotlin.jvm.internal.K.g(strE, ht.f.e)) {
            mHYReactBaseActivity.W4(string, bundle);
        }
        return Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final java.lang.String X4(com.mihoyo.reactlibrary.activity.MHYReactBaseActivity mHYReactBaseActivity) {
        java.lang.String string;
        kotlin.jvm.internal.K.p(mHYReactBaseActivity, "this$0");
        android.os.Bundle bundleExtra = mHYReactBaseActivity.getIntent().getBundleExtra(ht.c.d);
        return (bundleExtra == null || (string = bundleExtra.getString(ht.c.c)) == null) ? "" : string;
    }

    public static final com.facebook.react.bridge.ReactSoftExceptionLoggerProxy.ReactSoftExceptionListener Y4(final com.mihoyo.reactlibrary.activity.MHYReactBaseActivity mHYReactBaseActivity) {
        kotlin.jvm.internal.K.p(mHYReactBaseActivity, "this$0");
        return new com.facebook.react.bridge.ReactSoftExceptionLoggerProxy.ReactSoftExceptionListener() { // from class: Ws.h
            public final void logSoftException(java.lang.String str, java.lang.Throwable th) {
                com.mihoyo.reactlibrary.activity.MHYReactBaseActivity.Z4(this.a, str, th);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void Z4(com.mihoyo.reactlibrary.activity.MHYReactBaseActivity mHYReactBaseActivity, java.lang.String str, java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(mHYReactBaseActivity, "this$0");
        kotlin.jvm.internal.K.p(str, "p0");
        kotlin.jvm.internal.K.p(th, "p1");
        gt.InterfaceC0978b interfaceC0978bB = et.C0843B.a.b();
        if (interfaceC0978bB != null) {
            interfaceC0978bB.a(mHYReactBaseActivity, th, new java.util.HashMap<>());
        }
    }

    @D60.l
    public et.x D4() {
        return new et.x(this, getMainComponentName());
    }

    public final com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboEventEmitterModule E4() {
        com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboEventEmitterModule mHYTurboEventEmitterModule = null;
        try {
            com.facebook.react.bridge.ReactContext currentReactContext = getReactHost().getCurrentReactContext();
            if (currentReactContext == null || !currentReactContext.hasActiveReactInstance()) {
                Vs.b.a.b("MHYReactBaseActivity", "ReactContext 为 null，React 可能未初始化");
            } else {
                mHYTurboEventEmitterModule = (com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboEventEmitterModule) currentReactContext.getNativeModule(com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboEventEmitterModule.class);
            }
        } catch (java.lang.Throwable th) {
            Vs.b.a.b("MHYReactBaseActivity", "获取 EventEmitter 模块失败: " + th.getMessage());
            th.printStackTrace();
        }
        return mHYTurboEventEmitterModule;
    }

    @D60.m
    public final android.os.Bundle F4() {
        return (android.os.Bundle) this.e.getValue();
    }

    @D60.m
    public final java.lang.String G4() {
        return (java.lang.String) this.f.getValue();
    }

    public final et.x H4() {
        return (et.x) this.a.getValue();
    }

    @D60.l
    public abstract android.view.ViewGroup I4();

    public final java.lang.String J4() {
        return (java.lang.String) this.c.getValue();
    }

    @D60.l
    public abstract android.view.ViewGroup.LayoutParams K4();

    public final com.facebook.react.bridge.ReactSoftExceptionLoggerProxy.ReactSoftExceptionListener L4() {
        return (com.facebook.react.bridge.ReactSoftExceptionLoggerProxy.ReactSoftExceptionListener) this.g.getValue();
    }

    public final boolean N4() {
        return H4().r().t();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O4() {
        try {
            if (this.b) {
                finish();
            } else {
                H4().f(F4());
            }
        } catch (java.lang.Throwable th) {
            ht.g.a.a(this, ht.g.a.REACT_NATIVE_CONTAINER_INIT, th);
            if (th instanceof java.lang.Exception) {
                T4(th);
            }
        }
    }

    public void S4(@D60.l java.lang.String str, @D60.l android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(str, "action");
        kotlin.jvm.internal.K.p(bundle, "data");
        f3(str, bundle);
    }

    public void T4(@D60.l java.lang.Exception exc) {
        kotlin.jvm.internal.K.p(exc, "e");
    }

    public void U4(boolean z) {
        ht.f fVarE = et.C0843B.a.e();
        if (fVarE != null) {
            fVarE.n(this, new kotlin.jvm.functions.Function1() { // from class: Ws.a
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.reactlibrary.activity.MHYReactBaseActivity.V4(this.a, (ht.n) obj);
                }
            });
        }
    }

    public void W4(@D60.l java.lang.String str, @D60.l android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(str, "action");
        kotlin.jvm.internal.K.p(bundle, "data");
        Vs.b.a.a("MHYReactBaseActivity", "onReactEventReceived: " + str + ", data: " + bundle + "}");
    }

    @Override // Ys.a
    public void f3(@D60.l java.lang.String str, @D60.l android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(str, "eventName");
        kotlin.jvm.internal.K.p(bundle, "data");
        try {
            com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboEventEmitterModule mHYTurboEventEmitterModuleE4 = E4();
            if (mHYTurboEventEmitterModuleE4 != null) {
                mHYTurboEventEmitterModuleE4.sendEventToJS(str, bundle);
                Vs.b.a.a("MHYReactBaseActivity", "sendMessageToJS 成功: " + str + ", data: " + bundle + ", hashCode: " + hashCode());
            } else {
                Vs.b.a.b("MHYReactBaseActivity", "sendMessageToJS 失败: EventEmitter 模块未找到，React 可能未初始化完成");
            }
        } catch (java.lang.Throwable th) {
            Vs.b.a.b("MHYReactBaseActivity", "sendMessageToJS 异常: " + th.getMessage());
            th.printStackTrace();
        }
    }

    @D60.l
    public final java.lang.String getMainComponentName() {
        return (java.lang.String) this.d.getValue();
    }

    @D60.l
    public final com.facebook.react.ReactHost getReactHost() {
        return H4().getReactHost();
    }

    public void invokeDefaultOnBackPressed() {
        super/*androidx.activity.ComponentActivity*/.onBackPressed();
    }

    @Override // gt.InterfaceC0977a
    @D60.l
    public java.lang.String m2(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "key");
        return "";
    }

    @Override // gt.InterfaceC0977a
    @D60.l
    public java.lang.String o3(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "key");
        return "";
    }

    public void onActivityResult(int i, int i2, @D60.m android.content.Intent intent) {
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
        if (this.b) {
            return;
        }
        H4().onActivityResult(i, i2, intent);
    }

    public void onBackPressed() {
        if (this.b) {
            super/*androidx.activity.ComponentActivity*/.onBackPressed();
        }
        if (H4().onBackPressed()) {
            return;
        }
        super/*androidx.activity.ComponentActivity*/.onBackPressed();
    }

    public void onConfigurationChanged(@D60.l android.content.res.Configuration configuration) {
        kotlin.jvm.internal.K.p(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        H4().onConfigurationChanged(configuration);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@D60.m android.os.Bundle bundle) {
        Vs.b bVar = Vs.b.a;
        bVar.a("MHYReactBaseActivity", "onCreate");
        try {
            super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
            H4().i(bundle);
            com.facebook.react.bridge.ReactSoftExceptionLoggerProxy.addListener(L4());
            java.lang.String stringExtra = getIntent().getStringExtra("module");
            et.h hVar = et.h.a;
            if (hVar.u().get(stringExtra) == null) {
                throw new java.lang.IllegalArgumentException("use invalid biztag: " + stringExtra + ", please check ");
            }
            if (stringExtra != null && stringExtra.length() != 0) {
                hVar.E(stringExtra, this);
            }
            bVar.a("MHYReactBaseActivity", "mainComponentName: " + stringExtra + " preRequestKey: " + J4());
        } catch (java.lang.Throwable th) {
            this.b = true;
            ht.g.a.a(this, ht.g.a.REACT_NATIVE_CONTAINER_INIT, th);
            if (th instanceof java.lang.Exception) {
                T4(th);
            }
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDestroy() {
        java.lang.String stringExtra = getIntent().getStringExtra("module");
        if (stringExtra != null && stringExtra.length() != 0) {
            et.h.a.I(stringExtra, this);
        }
        super.onDestroy();
        com.facebook.react.bridge.ReactSoftExceptionLoggerProxy.removeListener(L4());
        H4().j();
        if (J4().length() > 0) {
            et.s.a.e(J4());
        }
    }

    public boolean onKeyDown(int i, @D60.l android.view.KeyEvent keyEvent) {
        kotlin.jvm.internal.K.p(keyEvent, "event");
        return this.b ? super.onKeyDown(i, keyEvent) : H4().onKeyDown(i, keyEvent) || super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onKeyLongPress(int i, @D60.l android.view.KeyEvent keyEvent) {
        kotlin.jvm.internal.K.p(keyEvent, "event");
        return this.b ? super/*android.app.Activity*/.onKeyLongPress(i, keyEvent) : H4().onKeyLongPress(i, keyEvent) || super/*android.app.Activity*/.onKeyLongPress(i, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onKeyUp(int i, @D60.l android.view.KeyEvent keyEvent) {
        kotlin.jvm.internal.K.p(keyEvent, "event");
        return this.b ? super/*android.app.Activity*/.onKeyUp(i, keyEvent) : H4().onKeyUp(i, keyEvent) || super/*android.app.Activity*/.onKeyUp(i, keyEvent);
    }

    public void onNewIntent(@D60.l android.content.Intent intent) {
        kotlin.jvm.internal.K.p(intent, "intent");
        if (H4().onNewIntent(intent)) {
            return;
        }
        super/*androidx.fragment.app.FragmentActivity*/.onNewIntent(intent);
    }

    public void onPause() {
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
        if (this.b) {
            return;
        }
        H4().k();
        f3(ht.c.k, new android.os.Bundle());
    }

    public void onRequestPermissionsResult(int i, @D60.l java.lang.String[] strArr, @D60.l int[] iArr) {
        kotlin.jvm.internal.K.p(strArr, "permissions");
        kotlin.jvm.internal.K.p(iArr, "grantResults");
        super/*androidx.fragment.app.FragmentActivity*/.onRequestPermissionsResult(i, strArr, iArr);
        H4().onRequestPermissionsResult(i, strArr, iArr);
    }

    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        if (this.b) {
            return;
        }
        H4().l();
        f3(ht.c.j, new android.os.Bundle());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onWindowFocusChanged(boolean z) {
        super/*android.app.Activity*/.onWindowFocusChanged(z);
        com.facebook.react.bridge.ReactContext currentReactContext = H4().q().getCurrentReactContext();
        if (currentReactContext == null || !currentReactContext.hasActiveReactInstance()) {
            return;
        }
        H4().onWindowFocusChanged(z);
    }

    @Override // Ys.a
    public void r3(@D60.m com.facebook.react.bridge.ReadableMap readableMap) {
    }

    public void requestPermissions(@D60.l java.lang.String[] strArr, int i, @D60.m com.facebook.react.modules.core.PermissionListener permissionListener) {
        kotlin.jvm.internal.K.p(strArr, "permissions");
        H4().requestPermissions(strArr, i, permissionListener);
    }
}
