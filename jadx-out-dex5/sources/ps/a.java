package Ps;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {
    public boolean a;

    public final void a(@D60.l com.mihoyo.metrics.bean.VideoPlayMetricsData videoPlayMetricsData) {
        kotlin.jvm.internal.K.p(videoPlayMetricsData, "data");
        Gs.a aVar = Gs.a.a;
        aVar.g("VideoPlayMetrics", "VideoPlayMetricsData: " + videoPlayMetricsData);
        java.lang.String page = videoPlayMetricsData.getPage();
        if (page == null || page.length() == 0 || this.a) {
            return;
        }
        java.util.HashMap map = new java.util.HashMap();
        map.put("first_frame_cost", java.lang.Double.valueOf(videoPlayMetricsData.getFirstFrameTime() - videoPlayMetricsData.getPlayStartTime()));
        java.util.HashMap map2 = new java.util.HashMap();
        map2.put(Xs.h.u, java.lang.String.valueOf(videoPlayMetricsData.isSuccess()));
        map2.put("page", videoPlayMetricsData.getPage());
        map2.put("has_jank", java.lang.String.valueOf(videoPlayMetricsData.getHasJank()));
        java.lang.String videoFormat = videoPlayMetricsData.getVideoFormat();
        if (videoFormat == null) {
            videoFormat = "";
        }
        map2.put("video_format", videoFormat);
        java.lang.String videoResolution = videoPlayMetricsData.getVideoResolution();
        if (videoResolution == null) {
            videoResolution = "";
        }
        map2.put("video_resolution", videoResolution);
        map2.put("video_duration", java.lang.String.valueOf(videoPlayMetricsData.getVideoDuration()));
        map2.put(Xs.h.v, java.lang.String.valueOf(videoPlayMetricsData.getErrorCode()));
        java.lang.String errorMessage = videoPlayMetricsData.getErrorMessage();
        map2.put(Xs.h.w, errorMessage != null ? errorMessage : "");
        map2.put("platform", videoPlayMetricsData.getPlatform());
        java.util.HashMap map3 = new java.util.HashMap();
        this.a = true;
        kotlin.jvm.functions.Function2<java.lang.String, com.mihoyo.metrics.bean.MetricsResult, Ky.N0> function2B = aVar.b();
        if (function2B != null) {
            function2B.invoke("video_play_metrics", new com.mihoyo.metrics.bean.MetricsResult(map, map2, map3));
        }
    }
}
