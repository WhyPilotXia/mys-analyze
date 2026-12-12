package kt;

/* renamed from: kt.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1093b {

    @D60.l
    public static final kt.C1093b a = new kt.C1093b();

    @D60.m
    public static xt.a b;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void i(kt.C1093b c1093b, android.content.Context context, yt.d dVar, java.lang.String str, lz.n nVar, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            str = "";
        }
        if ((i & 8) != 0) {
            nVar = null;
        }
        c1093b.h(context, dVar, str, nVar);
    }

    public static /* synthetic */ void k(kt.C1093b c1093b, android.content.Context context, yt.d dVar, java.lang.String str, lz.n nVar, g.a aVar, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            str = "";
        }
        java.lang.String str2 = str;
        if ((i & 8) != 0) {
            nVar = null;
        }
        c1093b.j(context, dVar, str2, nVar, aVar);
    }

    public final void a(int i) {
        d().b(i);
    }

    public final void b() {
        d().g();
    }

    public final void c() {
        d().i();
    }

    public final xt.a d() {
        xt.a aVar = b;
        kotlin.jvm.internal.K.m(aVar);
        return aVar;
    }

    @D60.m
    public final <T> T e(@D60.l java.lang.Class<T> cls, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(cls, "serviceClazz");
        kotlin.jvm.internal.K.p(str, "name");
        return (T) d().h(cls, str);
    }

    @D60.m
    public final <T> java.util.Set<T> f(@D60.l java.lang.Class<T> cls) {
        kotlin.jvm.internal.K.p(cls, "serviceClazz");
        return d().j(cls);
    }

    @i.L
    public final void g(@D60.l android.app.Application application) {
        kotlin.jvm.internal.K.p(application, "app");
        if (b == null) {
            throw new java.lang.IllegalArgumentException("before install,HoYoRouter must set a Delegate by calling setDelegate method");
        }
        d().k(application);
    }

    public final void h(@D60.l android.content.Context context, @D60.l yt.d dVar, @D60.l java.lang.String str, @D60.m lz.n<? super W00.T, ? super yt.e, ? super Wy.f<? super Ky.N0>, ? extends java.lang.Object> nVar) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(dVar, "routeRequest");
        kotlin.jvm.internal.K.p(str, "moduleName");
        d().m(context, dVar, str, nVar);
    }

    public final void j(@D60.l android.content.Context context, @D60.l yt.d dVar, @D60.l java.lang.String str, @D60.m lz.n<? super W00.T, ? super yt.e, ? super Wy.f<? super Ky.N0>, ? extends java.lang.Object> nVar, @D60.l g.a<androidx.activity.result.ActivityResult> aVar) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(dVar, "routeRequest");
        kotlin.jvm.internal.K.p(str, "moduleName");
        kotlin.jvm.internal.K.p(aVar, "activityResultCallback");
        d().l(context, dVar, str, nVar, aVar);
    }

    @i.L
    public final void l(@D60.l android.app.Application application) {
        kotlin.jvm.internal.K.p(application, "app");
        d().f(application);
    }

    public final void m(@D60.l yt.h hVar, @D60.l yt.a aVar) {
        kotlin.jvm.internal.K.p(hVar, "bootStrapV2");
        kotlin.jvm.internal.K.p(aVar, "meta");
        d().c(hVar, aVar);
    }

    public final void n(@D60.l java.lang.String str, @D60.l yt.o oVar) {
        kotlin.jvm.internal.K.p(str, "moduleName");
        kotlin.jvm.internal.K.p(oVar, "routeMeta");
        d().e(str, oVar);
    }

    public final <T> void o(@D60.l yt.p pVar, @D60.l javax.inject.Provider<? extends T> provider) {
        kotlin.jvm.internal.K.p(pVar, "serviceMeta");
        kotlin.jvm.internal.K.p(provider, "serviceProvider");
        d().a(pVar, provider);
    }

    public final void p(@D60.l java.lang.Class<? extends yt.g> cls, @D60.l yt.q qVar) {
        kotlin.jvm.internal.K.p(cls, "bootStrap");
        kotlin.jvm.internal.K.p(qVar, "taskMeta");
        d().d(cls, qVar);
    }

    public final void q(@D60.l xt.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "delegate");
        b = aVar;
    }
}
