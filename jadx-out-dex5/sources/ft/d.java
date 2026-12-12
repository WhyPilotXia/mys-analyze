package ft;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d implements com.facebook.react.runtime.ReactHostDelegate {

    @D60.l
    public final java.lang.String a;

    @D60.l
    public final com.facebook.react.bridge.JSBundleLoader b;

    @D60.l
    public final java.util.List<com.facebook.react.ReactPackage> c;

    @D60.l
    public final com.facebook.react.runtime.JSRuntimeFactory d;

    @D60.m
    public final com.facebook.react.runtime.BindingsInstaller e;

    @D60.l
    public final kotlin.jvm.functions.Function1<java.lang.Exception, Ky.N0> f;

    @D60.l
    public final com.facebook.react.ReactPackageTurboModuleManagerDelegate.Builder g;

    /* JADX WARN: Multi-variable type inference failed */
    public d(@D60.l java.lang.String str, @D60.l com.facebook.react.bridge.JSBundleLoader jSBundleLoader, @D60.l java.util.List<? extends com.facebook.react.ReactPackage> list, @D60.l com.facebook.react.runtime.JSRuntimeFactory jSRuntimeFactory, @D60.m com.facebook.react.runtime.BindingsInstaller bindingsInstaller, @D60.l kotlin.jvm.functions.Function1<? super java.lang.Exception, Ky.N0> function1, @D60.l com.facebook.react.ReactPackageTurboModuleManagerDelegate.Builder builder) {
        kotlin.jvm.internal.K.p(str, "jsMainModulePath");
        kotlin.jvm.internal.K.p(jSBundleLoader, "jsBundleLoader");
        kotlin.jvm.internal.K.p(list, "reactPackages");
        kotlin.jvm.internal.K.p(jSRuntimeFactory, "jsRuntimeFactory");
        kotlin.jvm.internal.K.p(function1, "exceptionHandler");
        kotlin.jvm.internal.K.p(builder, "turboModuleManagerDelegateBuilder");
        this.a = str;
        this.b = jSBundleLoader;
        this.c = list;
        this.d = jSRuntimeFactory;
        this.e = bindingsInstaller;
        this.f = function1;
        this.g = builder;
    }

    public static final Ky.N0 b(java.lang.Exception exc) throws java.lang.Exception {
        kotlin.jvm.internal.K.p(exc, "it");
        throw exc;
    }

    @D60.m
    public com.facebook.react.runtime.BindingsInstaller getBindingsInstaller() {
        return this.e;
    }

    @D60.l
    public com.facebook.react.bridge.JSBundleLoader getJsBundleLoader() {
        return this.b;
    }

    @D60.l
    public java.lang.String getJsMainModulePath() {
        return this.a;
    }

    @D60.l
    public com.facebook.react.runtime.JSRuntimeFactory getJsRuntimeFactory() {
        return this.d;
    }

    @D60.l
    public java.util.List<com.facebook.react.ReactPackage> getReactPackages() {
        return this.c;
    }

    @D60.l
    public com.facebook.react.ReactPackageTurboModuleManagerDelegate.Builder getTurboModuleManagerDelegateBuilder() {
        return this.g;
    }

    public void handleInstanceException(@D60.l java.lang.Exception exc) {
        kotlin.jvm.internal.K.p(exc, "error");
        this.f.invoke(exc);
    }

    public /* synthetic */ d(java.lang.String str, com.facebook.react.bridge.JSBundleLoader jSBundleLoader, java.util.List list, com.facebook.react.runtime.JSRuntimeFactory jSRuntimeFactory, com.facebook.react.runtime.BindingsInstaller bindingsInstaller, kotlin.jvm.functions.Function1 function1, com.facebook.react.ReactPackageTurboModuleManagerDelegate.Builder builder, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, jSBundleLoader, (i & 4) != 0 ? Ny.H.H() : list, (i & 8) != 0 ? new com.facebook.react.runtime.hermes.HermesInstance() : jSRuntimeFactory, (i & 16) != 0 ? null : bindingsInstaller, (i & 32) != 0 ? new kotlin.jvm.functions.Function1() { // from class: ft.c
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ft.d.b((java.lang.Exception) obj);
            }
        } : function1, builder);
    }
}
