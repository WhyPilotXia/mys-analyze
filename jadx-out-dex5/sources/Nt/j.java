package nt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class j {

    @D60.l
    public static final W00.T a = W00.U.a(new W00.S("HoYoRouterGlobalScope"));

    @D60.l
    public static final java.lang.String b = "com.mihoyo.router.defaultKey";

    @D60.l
    public static final <T> javax.inject.Provider<T> a(@D60.l javax.inject.Provider<T> provider) {
        kotlin.jvm.internal.K.p(provider, "<this>");
        return new nt.k(provider);
    }

    @D60.l
    public static final W00.T b() {
        return a;
    }

    @D60.l
    public static final java.lang.String c(@D60.l java.lang.Class<? extends yt.j> cls) {
        kotlin.jvm.internal.K.p(cls, "<this>");
        java.lang.String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new java.lang.IllegalArgumentException("Local and anonymous classes can not be IInitializeTaskAction");
        }
        return "com.mihoyo.router.defaultKey:" + canonicalName;
    }

    @D60.l
    public static final java.util.List<yt.k> d() throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        try {
            java.lang.Object objInvoke = java.lang.Class.forName("com.mihoyo.router.core.internal.generated.ModuleProxyStubs").getMethod(e60.C0805v.x0, null).invoke(null, null);
            java.util.List<yt.k> list = objInvoke instanceof java.util.List ? (java.util.List) objInvoke : null;
            return list == null ? Ny.H.H() : list;
        } catch (java.lang.Exception e) {
            e.printStackTrace();
            return Ny.H.H();
        }
    }

    @D60.l
    public static final yt.d e(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<this>");
        return f(str).b();
    }

    @D60.l
    public static final yt.d.a f(@D60.l java.lang.String str) throws yt.f {
        kotlin.jvm.internal.K.p(str, "<this>");
        try {
            android.net.Uri uri = android.net.Uri.parse(str);
            yt.d.a aVar = new yt.d.a();
            kotlin.jvm.internal.K.o(uri, "uri");
            return aVar.h(uri);
        } catch (java.lang.Exception e) {
            throw new yt.f(e.getMessage());
        }
    }
}
