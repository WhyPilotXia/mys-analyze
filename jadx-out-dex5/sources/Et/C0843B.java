package et;

/* renamed from: et.B, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0843B {

    @D60.l
    public static final et.C0843B a = new et.C0843B();

    @D60.l
    public static final et.h b = et.h.a;
    public static volatile boolean c;
    public static boolean d;
    public static boolean e;

    @D60.m
    public static gt.InterfaceC0979c f;

    @D60.m
    public static gt.InterfaceC0980d g;

    @D60.m
    public static ht.f h;

    public final boolean a() {
        return e;
    }

    @D60.m
    public final gt.InterfaceC0978b b() {
        gt.InterfaceC0979c interfaceC0979c = f;
        if (interfaceC0979c != null) {
            return interfaceC0979c.f();
        }
        return null;
    }

    public final boolean c() {
        return c;
    }

    @D60.m
    public final gt.InterfaceC0979c d() {
        return f;
    }

    @D60.m
    public final ht.f e() {
        return h;
    }

    @D60.m
    public final gt.InterfaceC0980d f() {
        return g;
    }

    public final void g(@D60.l gt.InterfaceC0979c interfaceC0979c) {
        kotlin.jvm.internal.K.p(interfaceC0979c, "initInterface");
        try {
        } catch (java.lang.Throwable th) {
            c = false;
            ht.g.a.a(null, ht.g.a.REACT_NATIVE_SYSTEM_INIT, th);
            th.printStackTrace();
            Vs.b.a.a("MhyReactNativeDelegate", "initialize failed:" + th.getMessage());
        }
        if (c) {
            return;
        }
        f = interfaceC0979c;
        et.h.a.H(interfaceC0979c.b());
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        d = interfaceC0979c.d().d();
        com.facebook.soloader.SoLoader.init(interfaceC0979c.c(), com.facebook.react.soloader.OpenSourceMergedSoMapping.INSTANCE);
        long jCurrentTimeMillis2 = java.lang.System.currentTimeMillis();
        Vs.b bVar = Vs.b.a;
        bVar.a("MHYReactNativeSDK", "🚀 正在初始化新架构 (TurboModule + Fabric + Bridgeless)");
        com.facebook.react.defaults.DefaultNewArchitectureEntryPoint.load(true, true, true);
        bVar.a("MHYReactNativeSDK", "✅ 新架构初始化完成: SoLoader耗时:" + (jCurrentTimeMillis2 - jCurrentTimeMillis) + "ms, NewArch耗时:" + (java.lang.System.currentTimeMillis() - jCurrentTimeMillis2) + "ms");
        dt.AbstractC0744e abstractC0744eE = interfaceC0979c.e();
        if (abstractC0744eE != null) {
            com.facebook.react.modules.network.OkHttpClientProvider.setOkHttpClientFactory(abstractC0744eE);
        }
        android.content.Context applicationContext = interfaceC0979c.c().getApplicationContext();
        kotlin.jvm.internal.K.n(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ht.f fVar = new ht.f((android.app.Application) applicationContext);
        h = fVar;
        at.g.a.b(fVar);
        c = true;
        bVar.a("MhyReactNativeDelegate", "initialize cost time: " + (java.lang.System.currentTimeMillis() - jCurrentTimeMillis) + org.eclipse.jgit.transport.M.c);
        try {
            com.tencent.mmkv.MMKV.initialize(interfaceC0979c.c());
        } catch (java.lang.Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final boolean h() {
        return d;
    }

    public final boolean i(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, e60.C0805v.i);
        kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        gt.InterfaceC0980d interfaceC0980d = g;
        if (interfaceC0980d == null) {
            return false;
        }
        interfaceC0980d.logD(str, str2);
        return true;
    }

    public final boolean j(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, e60.C0805v.i);
        kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        gt.InterfaceC0980d interfaceC0980d = g;
        if (interfaceC0980d == null) {
            return false;
        }
        interfaceC0980d.a(str, str2);
        return true;
    }

    public final void k(@D60.l android.app.Application application) {
        kotlin.jvm.internal.K.p(application, "context");
        et.h.a.B(application);
    }

    public final void l(@D60.l android.app.Application application, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(application, "context");
        kotlin.jvm.internal.K.p(str, "bizTags");
        et.h.a.D(application, str);
    }

    public final void m(@D60.l android.app.Application application) {
        kotlin.jvm.internal.K.p(application, "context");
        b.B(application);
    }

    public final void n(boolean z) {
        e = z;
    }

    public final void o(@D60.l gt.InterfaceC0980d interfaceC0980d) {
        kotlin.jvm.internal.K.p(interfaceC0980d, "reportInterface");
        if (g == null) {
            g = interfaceC0980d;
        }
    }
}
