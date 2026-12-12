package Ns;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class c {
    public double a;
    public double b;
    public double c;
    public double d;
    public double e;
    public boolean f;

    @D60.m
    public kotlin.jvm.functions.Function1<? super com.mihoyo.metrics.bean.MetricsResult, Ky.N0> g;

    public static /* synthetic */ void c(Ns.c cVar, com.mihoyo.metrics.bean.PageLoadingMetricsData pageLoadingMetricsData, double d, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            d = 0.0d;
        }
        cVar.b(pageLoadingMetricsData, d);
    }

    public static /* synthetic */ void f(Ns.c cVar, double d, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            d = 0.0d;
        }
        cVar.e(d);
    }

    public final void a(@D60.l com.mihoyo.metrics.bean.PageLoadingMetricsData pageLoadingMetricsData) {
        java.lang.String page;
        kotlin.jvm.internal.K.p(pageLoadingMetricsData, "data");
        if (this.f || (page = pageLoadingMetricsData.getPage()) == null || page.length() == 0 || !pageLoadingMetricsData.isSuccess()) {
            if (pageLoadingMetricsData.isSuccess()) {
                return;
            }
            this.f = true;
            return;
        }
        java.util.HashMap map = new java.util.HashMap();
        if (kotlin.jvm.internal.K.g(pageLoadingMetricsData.getPlatform(), com.mihoyo.metrics.bean.PlatformConstant.RN)) {
            this.b = this.d;
            this.c = this.e;
        }
        double d = this.b;
        double dMin = 0.0d;
        double d2 = d == 0.0d ? 0.0d : d - this.a;
        double d3 = this.c;
        double d4 = d3 == 0.0d ? 0.0d : d3 - this.a;
        if (d2 > 0.0d && d4 > 0.0d) {
            dMin = java.lang.Math.min(d2, d4);
        } else if (d2 > 0.0d) {
            dMin = d2;
        } else if (d4 > 0.0d) {
            dMin = d4;
        }
        map.put("local_data_load_cost", java.lang.Double.valueOf(d2));
        map.put("network_data_load_cost", java.lang.Double.valueOf(d4));
        map.put("first_load_cost", java.lang.Double.valueOf(dMin));
        java.util.HashMap map2 = new java.util.HashMap();
        map2.put(Xs.h.u, java.lang.String.valueOf(pageLoadingMetricsData.isSuccess()));
        map2.put("page", pageLoadingMetricsData.getPage());
        map2.put("platform", pageLoadingMetricsData.getPlatform());
        java.util.HashMap map3 = new java.util.HashMap();
        this.f = true;
        com.mihoyo.metrics.bean.MetricsResult metricsResult = new com.mihoyo.metrics.bean.MetricsResult(map, map2, map3);
        kotlin.jvm.functions.Function1<? super com.mihoyo.metrics.bean.MetricsResult, Ky.N0> function1 = this.g;
        if (function1 != null) {
            function1.invoke(metricsResult);
        }
        kotlin.jvm.functions.Function2<java.lang.String, com.mihoyo.metrics.bean.MetricsResult, Ky.N0> function2B = Gs.a.a.b();
        if (function2B != null) {
            function2B.invoke("page_loading_tti", metricsResult);
        }
    }

    public final void b(@D60.l com.mihoyo.metrics.bean.PageLoadingMetricsData pageLoadingMetricsData, double d) {
        kotlin.jvm.internal.K.p(pageLoadingMetricsData, "data");
        this.e = d;
        if (!pageLoadingMetricsData.getPreloadOnly()) {
            this.c = android.os.SystemClock.elapsedRealtime();
        }
        Gs.a.a.g("PageLoadingMetrics", "rnLoadFinishedTime: " + d + ", finishLoadFinishedTime: " + this.c + ", PageLoadingMetricsData: " + pageLoadingMetricsData);
        a(pageLoadingMetricsData);
    }

    public final double d() {
        this.a = android.os.SystemClock.elapsedRealtime();
        Gs.a.a.g("PageLoadingMetrics", "loadStartTime: " + this.a);
        return this.a;
    }

    public final void e(double d) {
        this.d = d;
        this.b = android.os.SystemClock.elapsedRealtime();
        Gs.a.a.g("PageLoadingMetrics", "rnPreloadFinishedTime: " + d + ", preloadFinishedTime: " + this.b);
    }

    public final void g(@D60.l kotlin.jvm.functions.Function1<? super com.mihoyo.metrics.bean.MetricsResult, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(function1, "interceptor");
        this.g = function1;
    }
}
