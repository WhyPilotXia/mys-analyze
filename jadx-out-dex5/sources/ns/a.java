package Ns;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {

    @D60.l
    public static final Ns.a a = new Ns.a();

    public final void a(com.mihoyo.metrics.bean.ListLoadCountMetricsData listLoadCountMetricsData) {
        java.lang.String page = listLoadCountMetricsData.getPage();
        if (page == null || page.length() == 0) {
            return;
        }
        java.util.HashMap map = new java.util.HashMap();
        map.put("data_count", java.lang.Double.valueOf(listLoadCountMetricsData.getDataCount()));
        java.util.HashMap map2 = new java.util.HashMap();
        map2.put(Xs.h.u, java.lang.String.valueOf(listLoadCountMetricsData.isSuccess()));
        map2.put("page", listLoadCountMetricsData.getPage());
        java.util.HashMap map3 = new java.util.HashMap();
        kotlin.jvm.functions.Function2<java.lang.String, com.mihoyo.metrics.bean.MetricsResult, Ky.N0> function2B = Gs.a.a.b();
        if (function2B != null) {
            function2B.invoke("list_load_count", new com.mihoyo.metrics.bean.MetricsResult(map, map2, map3));
        }
    }

    public final void b(@D60.l com.mihoyo.metrics.bean.ListLoadCountMetricsData listLoadCountMetricsData) {
        kotlin.jvm.internal.K.p(listLoadCountMetricsData, "data");
        Gs.a.a.g("ListLoadCountMetrics", "listLoadCount: " + listLoadCountMetricsData.getDataCount());
        a(listLoadCountMetricsData);
    }
}
