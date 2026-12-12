package Ns;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d {

    @D60.l
    public java.lang.String a;

    @D60.l
    public java.lang.String b;
    public boolean c;

    @D60.l
    public final Ns.c d;

    @D60.l
    public final Ns.b e;

    public d(@D60.l java.lang.String str, @D60.l java.lang.String str2, boolean z) {
        kotlin.jvm.internal.K.p(str, "page");
        kotlin.jvm.internal.K.p(str2, "platform");
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = new Ns.c();
        this.e = new Ns.b();
    }

    public static /* synthetic */ void d(Ns.d dVar, boolean z, double d, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFinalLoadFinished");
        }
        if ((i & 2) != 0) {
            d = 0.0d;
        }
        dVar.c(z, d);
    }

    public static /* synthetic */ void k(Ns.d dVar, double d, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPreloadFinished");
        }
        if ((i & 1) != 0) {
            d = 0.0d;
        }
        dVar.j(d);
    }

    public static /* synthetic */ void n(Ns.d dVar, java.lang.String str, java.lang.String str2, java.lang.Boolean bool, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updatePageMetricsData");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        dVar.m(str, str2, bool);
    }

    @D60.l
    public final Ns.c a() {
        return this.d;
    }

    @D60.l
    public final java.lang.String b() {
        return this.a;
    }

    public final void c(boolean z, double d) {
        this.d.b(new com.mihoyo.metrics.bean.PageLoadingMetricsData(this.a, z, this.b, this.c), d);
    }

    public final void e(int i, boolean z) {
        Ns.a.a.b(new com.mihoyo.metrics.bean.ListLoadCountMetricsData(i, z, this.a));
    }

    public final void f(int i, boolean z) {
        this.e.e(new com.mihoyo.metrics.bean.ListLoadMoreMetricsData(i, this.a, z));
    }

    public final void g() {
        this.e.f();
    }

    public final void h() {
        this.e.g();
    }

    public double i() {
        return this.d.d();
    }

    public final void j(double d) {
        this.d.e(d);
    }

    public final void l(@D60.l kotlin.jvm.functions.Function1<? super com.mihoyo.metrics.bean.MetricsResult, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(function1, "interceptor");
        this.d.g(function1);
    }

    public final void m(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.Boolean bool) {
        if (str != null) {
            this.a = str;
        }
        if (str2 != null) {
            this.b = str2;
        }
        if (bool != null) {
            this.c = bool.booleanValue();
        }
    }

    public /* synthetic */ d(java.lang.String str, java.lang.String str2, boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? com.mihoyo.metrics.bean.PlatformConstant.NATIVE : str2, (i & 4) != 0 ? false : z);
    }
}
