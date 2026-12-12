package Hs;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {

    @D60.l
    public static final Hs.a a = new Hs.a();

    public final void a(@D60.l com.mihoyo.metrics.bean.ContinuousJankMetricsData continuousJankMetricsData) {
        kotlin.jvm.internal.K.p(continuousJankMetricsData, "data");
        Gs.a aVar = Gs.a.a;
        aVar.g("FrameJankMetrics", "ContinuousJankMetricsData: " + continuousJankMetricsData);
        java.lang.String page = continuousJankMetricsData.getPage();
        if (page == null || page.length() == 0) {
            return;
        }
        java.util.HashMap map = new java.util.HashMap();
        double sessionEndTime = continuousJankMetricsData.getSessionEndTime() - continuousJankMetricsData.getSessionStartTime();
        map.put("session_cost", java.lang.Double.valueOf(sessionEndTime));
        map.put("continuous_jank_duration_ms", java.lang.Double.valueOf(continuousJankMetricsData.getContinuousJankDuration()));
        map.put("max_jank_frame_ms", java.lang.Double.valueOf(continuousJankMetricsData.getMaxJankFramesDuration()));
        map.put("total_frame_count", java.lang.Double.valueOf(continuousJankMetricsData.getTotalFrameCount()));
        map.put("jank_frame_count", java.lang.Double.valueOf(continuousJankMetricsData.getJankFrameCount()));
        map.put("continuous_jank", java.lang.Double.valueOf(continuousJankMetricsData.getContinuousJankDuration() / ((sessionEndTime / 1000) / 60)));
        java.util.HashMap map2 = new java.util.HashMap();
        map2.put("type", continuousJankMetricsData.isScrolling() ? "scrolling" : "idle");
        map2.put("page", continuousJankMetricsData.getPage());
        map2.put("platform", continuousJankMetricsData.getPlatform());
        map2.put("continuous_config_version", java.lang.String.valueOf(continuousJankMetricsData.getContinuousConfigVersion()));
        java.util.HashMap map3 = new java.util.HashMap();
        kotlin.jvm.functions.Function2<java.lang.String, com.mihoyo.metrics.bean.MetricsResult, Ky.N0> function2B = aVar.b();
        if (function2B != null) {
            function2B.invoke("continuous_jank_metrics", new com.mihoyo.metrics.bean.MetricsResult(map, map2, map3));
        }
    }

    public final void b(@D60.l com.mihoyo.metrics.bean.FrameJankMetricsData frameJankMetricsData) {
        kotlin.jvm.internal.K.p(frameJankMetricsData, "data");
        Gs.a aVar = Gs.a.a;
        aVar.g("FrameJankMetrics", "FrameJankMetricsData: " + frameJankMetricsData);
        java.util.HashMap map = new java.util.HashMap();
        double sessionEndTime = (double) (frameJankMetricsData.getSessionEndTime() - frameJankMetricsData.getSessionStartTime());
        double d = (sessionEndTime / ((double) 1000)) / ((double) 60);
        map.put("session_cost", java.lang.Double.valueOf(sessionEndTime));
        map.put("total_frames", java.lang.Double.valueOf(frameJankMetricsData.getTotalFrames()));
        map.put("dropped_frames", java.lang.Double.valueOf(frameJankMetricsData.getDroppedFrames()));
        map.put("jank_rate", java.lang.Double.valueOf(frameJankMetricsData.getDroppedFrames() / d));
        map.put("light_jank_rate", java.lang.Double.valueOf(frameJankMetricsData.getLightJankFrames() / d));
        map.put("light_jank_frames", java.lang.Double.valueOf(frameJankMetricsData.getLightJankFrames()));
        map.put("medium_jank_rate", java.lang.Double.valueOf(frameJankMetricsData.getMediumJankFrames() / d));
        map.put("medium_jank_frames", java.lang.Double.valueOf(frameJankMetricsData.getMediumJankFrames()));
        map.put("heavy_jank_rate", java.lang.Double.valueOf(frameJankMetricsData.getHeavyJankFrames() / d));
        map.put("heavy_jank_frames", java.lang.Double.valueOf(frameJankMetricsData.getHeavyJankFrames()));
        map.put("extreme_jank_rate", java.lang.Double.valueOf(frameJankMetricsData.getExtremeJankFrames() / d));
        map.put("extreme_jank_frames", java.lang.Double.valueOf(frameJankMetricsData.getExtremeJankFrames()));
        map.put("continuous_jank_count", java.lang.Double.valueOf(frameJankMetricsData.getContinuousJankCount()));
        map.put("continuous_jank_rate", java.lang.Double.valueOf(frameJankMetricsData.getContinuousJankCount() / d));
        java.util.HashMap map2 = new java.util.HashMap();
        map2.put("type", frameJankMetricsData.isScrolling() ? "scrolling" : "idle");
        map2.put("page", frameJankMetricsData.getPage());
        map2.put("platform", frameJankMetricsData.getPlatform());
        map2.put("jank_config_version", java.lang.String.valueOf(frameJankMetricsData.getJankConfigVersion()));
        map2.put("continuous_config_version", java.lang.String.valueOf(frameJankMetricsData.getContinuousConfigVersion()));
        java.util.HashMap map3 = new java.util.HashMap();
        kotlin.jvm.functions.Function2<java.lang.String, com.mihoyo.metrics.bean.MetricsResult, Ky.N0> function2B = aVar.b();
        if (function2B != null) {
            function2B.invoke("frame_jank_metrics", new com.mihoyo.metrics.bean.MetricsResult(map, map2, map3));
        }
    }
}
