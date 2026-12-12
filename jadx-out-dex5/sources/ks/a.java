package Ks;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {

    @D60.l
    public static final Ks.a a = new Ks.a();

    @D60.l
    public static final java.util.LinkedHashMap<java.lang.String, com.mihoyo.metrics.bean.ImageLoadVisiableData> b = new java.util.LinkedHashMap<>(5000);

    @D60.l
    public static final java.util.LinkedHashMap<java.lang.String, com.mihoyo.metrics.bean.ImageLoadMetricsData> c = new java.util.LinkedHashMap<>(5000);

    public final void a(java.lang.String str) {
        b.remove(str);
        c.remove(str);
    }

    public final void b(@D60.l java.lang.String str) {
        java.lang.String page;
        java.lang.Number numberValueOf;
        kotlin.jvm.internal.K.p(str, "id");
        com.mihoyo.metrics.bean.ImageLoadVisiableData imageLoadVisiableData = b.get(str);
        com.mihoyo.metrics.bean.ImageLoadMetricsData imageLoadMetricsData = c.get(str);
        if (imageLoadMetricsData == null || (page = imageLoadMetricsData.getPage()) == null || page.length() == 0 || kotlin.jvm.internal.K.g(imageLoadMetricsData.isSuccess(), "false")) {
            return;
        }
        java.util.HashMap map = new java.util.HashMap();
        if (imageLoadVisiableData == null || imageLoadVisiableData.getExposureStartTime() == 0) {
            numberValueOf = java.lang.Double.valueOf(0.0d);
        } else if (imageLoadVisiableData.getExposureStartTime() < imageLoadVisiableData.getExposureEndTime()) {
            return;
        } else {
            numberValueOf = java.lang.Long.valueOf(java.lang.Math.max(imageLoadMetricsData.getDecodeEndTime() - imageLoadVisiableData.getExposureStartTime(), 0L));
        }
        if (imageLoadMetricsData.getLoadStartTime() == 0) {
            map.put("image_load_cost", java.lang.Double.valueOf(0.0d));
            map.put("visible_cost", java.lang.Double.valueOf(numberValueOf.doubleValue()));
            map.put("download_cost", java.lang.Double.valueOf(0.0d));
            map.put("decode_total_cost", java.lang.Double.valueOf(0.0d));
            map.put("decode_data_cost", java.lang.Double.valueOf(0.0d));
            map.put("image_load_cost_v2", java.lang.Double.valueOf(0.0d));
            map.put("image_load_wait_cost", java.lang.Double.valueOf(0.0d));
            map.put("image_active_load_cost", java.lang.Double.valueOf(0.0d));
        } else if (imageLoadMetricsData.getRequestEndTime() == 0) {
            map.put("image_load_cost", java.lang.Double.valueOf(imageLoadMetricsData.getDecodeEndTime() - imageLoadMetricsData.getLoadStartTime()));
            map.put("visible_cost", java.lang.Double.valueOf(numberValueOf.doubleValue()));
            map.put("download_cost", java.lang.Double.valueOf(0.0d));
            map.put("decode_total_cost", java.lang.Double.valueOf(imageLoadMetricsData.getDecodeEndTime() - imageLoadMetricsData.getLoadStartTime()));
            map.put("decode_data_cost", java.lang.Double.valueOf(0.0d));
            map.put("image_load_cost_v2", java.lang.Double.valueOf(imageLoadMetricsData.getDecodeEndTime() - imageLoadMetricsData.getCallImageShowTime()));
            map.put("image_load_wait_cost", java.lang.Double.valueOf(imageLoadMetricsData.getLoadStartTime() - imageLoadMetricsData.getCallImageShowTime()));
            map.put("image_active_load_cost", java.lang.Double.valueOf(imageLoadMetricsData.getDecodeEndTime() - imageLoadMetricsData.getLoadStartTime()));
        } else {
            map.put("image_load_cost", java.lang.Double.valueOf(imageLoadMetricsData.getDecodeEndTime() - imageLoadMetricsData.getLoadStartTime()));
            map.put("visible_cost", java.lang.Double.valueOf(numberValueOf.doubleValue()));
            map.put("download_cost", java.lang.Double.valueOf(imageLoadMetricsData.getRequestEndTime() - imageLoadMetricsData.getLoadStartTime()));
            map.put("decode_total_cost", java.lang.Double.valueOf(imageLoadMetricsData.getDecodeEndTime() - imageLoadMetricsData.getRequestEndTime()));
            map.put("decode_data_cost", java.lang.Double.valueOf(0.0d));
            map.put("image_load_cost_v2", java.lang.Double.valueOf(imageLoadMetricsData.getDecodeEndTime() - imageLoadMetricsData.getCallImageShowTime()));
            map.put("image_load_wait_cost", java.lang.Double.valueOf(imageLoadMetricsData.getLoadStartTime() - imageLoadMetricsData.getCallImageShowTime()));
            map.put("image_active_load_cost", java.lang.Double.valueOf(imageLoadMetricsData.getDecodeEndTime() - imageLoadMetricsData.getLoadStartTime()));
        }
        if (imageLoadMetricsData.getWidth() != null && imageLoadMetricsData.getHeight() != null) {
            map.put("width", java.lang.Double.valueOf(imageLoadMetricsData.getWidth().intValue()));
            map.put("height", java.lang.Double.valueOf(imageLoadMetricsData.getHeight().intValue()));
        }
        java.util.HashMap map2 = new java.util.HashMap();
        map2.put(Xs.h.s, imageLoadMetricsData.getCacheType());
        map2.put("page", imageLoadMetricsData.getPage());
        map2.put(e60.C0805v.i, imageLoadMetricsData.getTag());
        map2.put(Xs.h.x, imageLoadMetricsData.getFileExt().length() == 0 ? Os.a.a.c(imageLoadMetricsData.getImageUrl()) : imageLoadMetricsData.getFileExt());
        map2.put(Xs.h.u, imageLoadMetricsData.isSuccess());
        map2.put(Xs.h.y, Os.a.a.a(imageLoadMetricsData.getFileSize()));
        map2.put("platform", imageLoadMetricsData.getPlatform());
        java.util.HashMap map3 = new java.util.HashMap();
        map3.put("file_size", java.lang.String.valueOf(imageLoadMetricsData.getFileSize()));
        map3.put("image_url", imageLoadMetricsData.getImageUrl());
        a(str);
        kotlin.jvm.functions.Function2<java.lang.String, com.mihoyo.metrics.bean.MetricsResult, Ky.N0> function2B = Gs.a.a.b();
        if (function2B != null) {
            function2B.invoke("image_visible_load_tti", new com.mihoyo.metrics.bean.MetricsResult(map, map2, map3));
        }
    }

    public final void c(@D60.l java.lang.String str, @D60.l com.mihoyo.metrics.bean.ImageLoadMetricsData imageLoadMetricsData) {
        kotlin.jvm.internal.K.p(str, "id");
        kotlin.jvm.internal.K.p(imageLoadMetricsData, "data");
        Gs.a.a.g("ImageLoadMetrics", "id: " + str + ", ImageLoadMetricsData: " + imageLoadMetricsData);
        c.put(str, imageLoadMetricsData);
        b(str);
    }

    public final void d(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "id");
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        java.util.LinkedHashMap<java.lang.String, com.mihoyo.metrics.bean.ImageLoadVisiableData> linkedHashMap = b;
        com.mihoyo.metrics.bean.ImageLoadVisiableData imageLoadVisiableData = linkedHashMap.get(str);
        if (imageLoadVisiableData == null) {
            linkedHashMap.put(str, new com.mihoyo.metrics.bean.ImageLoadVisiableData(0L, jElapsedRealtime));
        } else {
            imageLoadVisiableData.setExposureEndTime(jElapsedRealtime);
        }
        Gs.a aVar = Gs.a.a;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("id: ");
        sb.append(str);
        sb.append(", exposureEndTime: ");
        com.mihoyo.metrics.bean.ImageLoadVisiableData imageLoadVisiableData2 = linkedHashMap.get(str);
        sb.append(imageLoadVisiableData2 != null ? java.lang.Long.valueOf(imageLoadVisiableData2.getExposureEndTime()) : null);
        aVar.g("ImageLoadMetrics", sb.toString());
    }

    public final void e(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "id");
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        java.util.LinkedHashMap<java.lang.String, com.mihoyo.metrics.bean.ImageLoadVisiableData> linkedHashMap = b;
        com.mihoyo.metrics.bean.ImageLoadVisiableData imageLoadVisiableData = linkedHashMap.get(str);
        if (imageLoadVisiableData == null) {
            linkedHashMap.put(str, new com.mihoyo.metrics.bean.ImageLoadVisiableData(jElapsedRealtime, 0L));
        } else {
            imageLoadVisiableData.setExposureStartTime(jElapsedRealtime);
        }
        Gs.a aVar = Gs.a.a;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("id: ");
        sb.append(str);
        sb.append(", exposureStartTime: ");
        com.mihoyo.metrics.bean.ImageLoadVisiableData imageLoadVisiableData2 = linkedHashMap.get(str);
        sb.append(imageLoadVisiableData2 != null ? java.lang.Long.valueOf(imageLoadVisiableData2.getExposureStartTime()) : null);
        aVar.g("ImageLoadMetrics", sb.toString());
        b(str);
    }
}
