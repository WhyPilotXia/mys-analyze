package Ns;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {
    public long a = -1;
    public long b = -1;
    public long c = -1;

    public final void a(@D60.l com.mihoyo.metrics.bean.ListLoadMoreMetricsData listLoadMoreMetricsData) {
        kotlin.jvm.internal.K.p(listLoadMoreMetricsData, "data");
        java.lang.String page = listLoadMoreMetricsData.getPage();
        if (page == null || page.length() == 0) {
            return;
        }
        if (this.c < 0) {
            return;
        }
        long j = this.a;
        long j2 = j > 0 ? this.b - j : 0L;
        this.a = -1L;
        this.b = -1L;
        this.c = -1L;
        java.util.HashMap map = new java.util.HashMap();
        map.put("load_duration", java.lang.Double.valueOf(j2));
        map.put("data_count", java.lang.Double.valueOf(listLoadMoreMetricsData.getDataCount()));
        java.util.HashMap map2 = new java.util.HashMap();
        map2.put("page", listLoadMoreMetricsData.getPage());
        map2.put(Xs.h.u, java.lang.String.valueOf(listLoadMoreMetricsData.isSuccess()));
        java.util.HashMap map3 = new java.util.HashMap();
        kotlin.jvm.functions.Function2<java.lang.String, com.mihoyo.metrics.bean.MetricsResult, Ky.N0> function2B = Gs.a.a.b();
        if (function2B != null) {
            function2B.invoke("list_load_more_tti", new com.mihoyo.metrics.bean.MetricsResult(map, map2, map3));
        }
    }

    public final long b() {
        return this.c;
    }

    public final long c() {
        return this.b;
    }

    public final long d() {
        return this.a;
    }

    public final void e(@D60.l com.mihoyo.metrics.bean.ListLoadMoreMetricsData listLoadMoreMetricsData) {
        kotlin.jvm.internal.K.p(listLoadMoreMetricsData, "data");
        if (this.b == -1) {
            this.b = android.os.SystemClock.elapsedRealtime();
        }
        Gs.a.a.g("ListLoadMoreMetrics", "loadEndTime: " + this.b + ", ListLoadMoreMetricsData: " + listLoadMoreMetricsData.getDataCount());
        a(listLoadMoreMetricsData);
    }

    public final void f() {
        if (this.c == -1) {
            this.c = android.os.SystemClock.elapsedRealtime();
        }
        Gs.a.a.g("ListLoadMoreMetrics", "onListLoadMoreStart: " + this.c);
    }

    public final void g() {
        if (this.a == -1) {
            this.a = android.os.SystemClock.elapsedRealtime();
        }
        Gs.a.a.g("ListLoadMoreMetrics", "loadMoreVisibleTime: " + this.a);
    }

    public final void h(long j) {
        this.c = j;
    }

    public final void i(long j) {
        this.b = j;
    }

    public final void j(long j) {
        this.a = j;
    }
}
