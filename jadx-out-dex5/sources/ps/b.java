package Ps;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {

    @D60.m
    public com.mihoyo.metrics.bean.VideoUploadTimeDimension a;

    public final void a(@D60.l com.mihoyo.metrics.bean.VideoUploadMetricsData videoUploadMetricsData) {
        java.lang.String page;
        kotlin.jvm.internal.K.p(videoUploadMetricsData, "data");
        if (this.a == null || (page = videoUploadMetricsData.getPage()) == null || page.length() == 0) {
            this.a = null;
            return;
        }
        java.util.HashMap map = new java.util.HashMap();
        com.mihoyo.metrics.bean.VideoUploadTimeDimension videoUploadTimeDimension = this.a;
        long uploadResumeTime = videoUploadTimeDimension != null ? videoUploadTimeDimension.getUploadResumeTime() : 0L;
        com.mihoyo.metrics.bean.VideoUploadTimeDimension videoUploadTimeDimension2 = this.a;
        long uploadPauseTime = videoUploadTimeDimension2 != null ? videoUploadTimeDimension2.getUploadPauseTime() : 0L;
        com.mihoyo.metrics.bean.VideoUploadTimeDimension videoUploadTimeDimension3 = this.a;
        long uploadStartTime = videoUploadTimeDimension3 != null ? videoUploadTimeDimension3.getUploadStartTime() : 0L;
        com.mihoyo.metrics.bean.VideoUploadTimeDimension videoUploadTimeDimension4 = this.a;
        long uploadEndTime = videoUploadTimeDimension4 != null ? videoUploadTimeDimension4.getUploadEndTime() : 0L;
        long j = uploadPauseTime - uploadResumeTime;
        long j2 = j > 0 ? (uploadEndTime - uploadStartTime) - j : uploadEndTime - uploadStartTime;
        double d = j2;
        map.put("upload_cost", java.lang.Double.valueOf(d));
        map.put("upload_speed", java.lang.Double.valueOf((videoUploadMetricsData.getFileSize() <= 0 || j2 <= 0) ? 0.0d : (videoUploadMetricsData.getFileSize() / 1024.0d) / (d / 1000.0d)));
        map.put("width", java.lang.Double.valueOf(videoUploadMetricsData.getWidth()));
        map.put("height", java.lang.Double.valueOf(videoUploadMetricsData.getHeight()));
        map.put("duration", java.lang.Double.valueOf(videoUploadMetricsData.getDuration()));
        java.util.HashMap map2 = new java.util.HashMap();
        map2.put(Xs.h.u, java.lang.String.valueOf(videoUploadMetricsData.isSuccess()));
        map2.put("page", videoUploadMetricsData.getPage());
        map2.put(Xs.h.x, videoUploadMetricsData.getFileExt());
        map2.put(Xs.h.y, Os.a.a.b(videoUploadMetricsData.getFileSize()));
        map2.put(Xs.h.v, java.lang.String.valueOf(videoUploadMetricsData.getErrorCode()));
        java.lang.String errorMessage = videoUploadMetricsData.getErrorMessage();
        if (errorMessage == null) {
            errorMessage = "";
        }
        map2.put(Xs.h.w, errorMessage);
        java.util.HashMap map3 = new java.util.HashMap();
        map3.put("file_size", java.lang.Long.valueOf(videoUploadMetricsData.getFileSize()));
        kotlin.jvm.functions.Function2<java.lang.String, com.mihoyo.metrics.bean.MetricsResult, Ky.N0> function2B = Gs.a.a.b();
        if (function2B != null) {
            function2B.invoke("video_upload_tti", new com.mihoyo.metrics.bean.MetricsResult(map, map2, map3));
        }
    }

    public final void b() {
        this.a = null;
        Gs.a.a.g("VideoUploadMetrics", "onUploadCancel");
    }

    public final void c(@D60.l com.mihoyo.metrics.bean.VideoUploadMetricsData videoUploadMetricsData) {
        kotlin.jvm.internal.K.p(videoUploadMetricsData, "data");
        com.mihoyo.metrics.bean.VideoUploadTimeDimension videoUploadTimeDimension = this.a;
        if (videoUploadTimeDimension != null) {
            videoUploadTimeDimension.setUploadEndTime(android.os.SystemClock.elapsedRealtime());
        }
        a(videoUploadMetricsData);
        Gs.a aVar = Gs.a.a;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("uploadEndTime: ");
        com.mihoyo.metrics.bean.VideoUploadTimeDimension videoUploadTimeDimension2 = this.a;
        sb.append(videoUploadTimeDimension2 != null ? java.lang.Long.valueOf(videoUploadTimeDimension2.getUploadEndTime()) : null);
        sb.append(", data: ");
        sb.append(videoUploadMetricsData);
        aVar.g("VideoUploadMetrics", sb.toString());
    }

    public final void d() {
        com.mihoyo.metrics.bean.VideoUploadTimeDimension videoUploadTimeDimension = this.a;
        if (videoUploadTimeDimension != null) {
            videoUploadTimeDimension.setUploadPauseTime(android.os.SystemClock.elapsedRealtime());
        }
        Gs.a aVar = Gs.a.a;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("uploadPauseTime: ");
        com.mihoyo.metrics.bean.VideoUploadTimeDimension videoUploadTimeDimension2 = this.a;
        sb.append(videoUploadTimeDimension2 != null ? java.lang.Long.valueOf(videoUploadTimeDimension2.getUploadPauseTime()) : null);
        aVar.g("VideoUploadMetrics", sb.toString());
    }

    public final void e() {
        com.mihoyo.metrics.bean.VideoUploadTimeDimension videoUploadTimeDimension = this.a;
        if (videoUploadTimeDimension != null) {
            videoUploadTimeDimension.setUploadResumeTime(android.os.SystemClock.elapsedRealtime());
        }
        Gs.a aVar = Gs.a.a;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("uploadResumeTime: ");
        com.mihoyo.metrics.bean.VideoUploadTimeDimension videoUploadTimeDimension2 = this.a;
        sb.append(videoUploadTimeDimension2 != null ? java.lang.Long.valueOf(videoUploadTimeDimension2.getUploadResumeTime()) : null);
        aVar.g("VideoUploadMetrics", sb.toString());
    }

    public final void f() {
        com.mihoyo.metrics.bean.VideoUploadTimeDimension videoUploadTimeDimension = new com.mihoyo.metrics.bean.VideoUploadTimeDimension(0L, 0L, 0L, 0L, 15, null);
        this.a = videoUploadTimeDimension;
        videoUploadTimeDimension.setUploadStartTime(android.os.SystemClock.elapsedRealtime());
        Gs.a aVar = Gs.a.a;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("uploadStartTime: ");
        com.mihoyo.metrics.bean.VideoUploadTimeDimension videoUploadTimeDimension2 = this.a;
        sb.append(videoUploadTimeDimension2 != null ? java.lang.Long.valueOf(videoUploadTimeDimension2.getUploadStartTime()) : null);
        aVar.g("VideoUploadMetrics", sb.toString());
    }
}
