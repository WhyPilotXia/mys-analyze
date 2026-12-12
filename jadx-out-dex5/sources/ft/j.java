package ft;

@kotlin.jvm.internal.r0({"SMAP\nMHYReactHostWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MHYReactHostWrapper.kt\ncom/mihoyo/reactlibrary/manager/bridgeless/MHYReactHostWrapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,155:1\n1557#2:156\n1628#2,3:157\n*S KotlinDebug\n*F\n+ 1 MHYReactHostWrapper.kt\ncom/mihoyo/reactlibrary/manager/bridgeless/MHYReactHostWrapper\n*L\n82#1:156\n82#1:157,3\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j {

    @D60.l
    public final android.app.Application a;
    public final boolean b;

    @D60.l
    public final et.h.a c;

    @D60.m
    public et.h.a d;

    @D60.m
    public kotlin.jvm.functions.Function0<Ky.N0> e;
    public boolean f;
    public boolean g;
    public boolean h;

    @D60.l
    public final kotlin.Lazy i;

    @D60.l
    public final kotlin.Lazy j;

    @D60.l
    public final kotlin.Lazy k;

    @D60.l
    public final kotlin.Lazy l;

    public j(@D60.l android.app.Application application, boolean z, @D60.l et.h.a aVar) {
        kotlin.jvm.internal.K.p(application, "application");
        kotlin.jvm.internal.K.p(aVar, "baseConfig");
        this.a = application;
        this.b = z;
        this.c = aVar;
        this.i = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: ft.e
            public final java.lang.Object invoke() {
                return ft.j.f(this.a);
            }
        });
        this.j = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: ft.f
            public final java.lang.Object invoke() {
                return ft.j.h(this.a);
            }
        });
        this.k = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: ft.g
            public final java.lang.Object invoke() {
                return ft.j.g();
            }
        });
        this.l = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: ft.h
            public final java.lang.Object invoke() {
                return ft.j.x(this.a);
            }
        });
    }

    public static final ft.C0957b f(ft.j jVar) {
        kotlin.jvm.internal.K.p(jVar, "this$0");
        return new ft.C0957b(jVar.a, jVar.b);
    }

    public static final com.facebook.react.fabric.ComponentFactory g() {
        return new com.facebook.react.fabric.ComponentFactory();
    }

    public static final ft.d h(final ft.j jVar) {
        kotlin.jvm.internal.K.p(jVar, "this$0");
        com.facebook.react.defaults.DefaultTurboModuleManagerDelegate.Builder builder = new com.facebook.react.defaults.DefaultTurboModuleManagerDelegate.Builder();
        com.facebook.react.defaults.DefaultComponentsRegistry.register(jVar.n());
        return new ft.d(e60.C0802s.B1, jVar.l(), jVar.r(), new com.facebook.react.runtime.hermes.HermesInstance(), null, new kotlin.jvm.functions.Function1() { // from class: ft.i
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ft.j.i(this.a, (java.lang.Exception) obj);
            }
        }, builder);
    }

    public static final Ky.N0 i(ft.j jVar, java.lang.Exception exc) {
        kotlin.jvm.internal.K.p(jVar, "this$0");
        kotlin.jvm.internal.K.p(exc, "p0");
        ht.g.a.a(jVar.a, ht.g.a.REACT_NATIVE_JS, exc);
        return Ky.N0.a;
    }

    public static final com.facebook.react.runtime.ReactHostImpl x(ft.j jVar) {
        kotlin.jvm.internal.K.p(jVar, "this$0");
        android.app.Application application = jVar.a;
        com.facebook.react.fabric.ComponentFactory componentFactoryN = jVar.n();
        boolean z = jVar.b;
        return new com.facebook.react.runtime.ReactHostImpl(application, jVar.p(), componentFactoryN, z, z);
    }

    public final void A(@D60.l kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(function0, Mt.a.b);
        this.e = function0;
    }

    public final void B(boolean z) {
        this.h = z;
    }

    @D60.l
    public final android.app.Application j() {
        return this.a;
    }

    @D60.l
    public final java.lang.String k() {
        if (this.b) {
            return "";
        }
        Vs.b.a.a("MHYHostManager", "getBundleAssetName: " + o().h() + org.eclipse.jgit.transport.M.c);
        return ct.C0677b.a.v(o().h(), o().i());
    }

    @D60.l
    public final ft.C0957b l() {
        return (ft.C0957b) this.i.getValue();
    }

    @D60.m
    public final java.lang.String m() {
        java.lang.String strQ = q();
        Vs.b.a.a("MHYHostManager", "getBundlePath: " + strQ + " hash:" + hashCode());
        if (this.b) {
            return null;
        }
        if (strQ != null) {
            this.g = true;
            return strQ;
        }
        this.g = false;
        return (java.lang.String) com.facebook.infer.annotation.Assertions.assertNotNull(k());
    }

    @D60.l
    public final com.facebook.react.fabric.ComponentFactory n() {
        return (com.facebook.react.fabric.ComponentFactory) this.k.getValue();
    }

    @D60.l
    public final et.h.a o() {
        et.h.a aVar = this.d;
        return aVar == null ? this.c : aVar;
    }

    @D60.l
    public final ft.d p() {
        return (ft.d) this.j.getValue();
    }

    @D60.m
    public final java.lang.String q() {
        Vs.b.a.a("MHYHostManager", "getJSBundleFile: " + o().h() + org.eclipse.jgit.transport.M.c);
        if (this.b) {
            return null;
        }
        return ct.C0677b.a.r(this.a, o().h());
    }

    @D60.l
    public final java.util.List<com.facebook.react.ReactPackage> r() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.addAll(this.c.k());
        arrayList.add(new com.facebook.react.shell.MainReactPackage((com.facebook.react.shell.MainPackageConfig) null, 1, (kotlin.jvm.internal.DefaultConstructorMarker) null));
        Vs.b bVar = Vs.b.a;
        int size = arrayList.size();
        java.util.ArrayList arrayList2 = new java.util.ArrayList(Ny.I.b0(arrayList, 10));
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((com.facebook.react.ReactPackage) it.next()).getClass().getSimpleName());
        }
        bVar.a("MHYHostManager", "getPackages: size=" + size + " packages= " + arrayList2);
        return arrayList;
    }

    @D60.l
    public final com.facebook.react.runtime.ReactHostImpl s() {
        return (com.facebook.react.runtime.ReactHostImpl) this.l.getValue();
    }

    public final boolean t() {
        return this.g;
    }

    public final boolean u() {
        return this.f;
    }

    public final boolean v() {
        return this.h;
    }

    public void w() {
        Vs.b.a.a("MHYHostManager", "onDestroy: " + o().h() + " hash:" + hashCode());
        this.d = null;
        z(false);
        this.e = null;
        this.g = false;
        this.h = false;
    }

    public final void y(@D60.l et.h.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "config");
        this.d = aVar;
        Vs.b.a.a("MHYHostManager", "setBizConfig: " + aVar.h() + ", isDebug: " + this.b + " hash:" + hashCode());
    }

    public final void z(boolean z) {
        this.f = z;
        if (z) {
            kotlin.jvm.functions.Function0<Ky.N0> function0 = this.e;
            if (function0 != null) {
                function0.invoke();
            }
            this.e = null;
        }
    }
}
