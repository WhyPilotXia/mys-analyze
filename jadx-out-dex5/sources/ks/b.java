package Ks;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {

    @D60.l
    public static final Ks.b a = new Ks.b();

    public final void a(@D60.l com.mihoyo.metrics.bean.ImageUploadMetricsData imageUploadMetricsData) {
        kotlin.jvm.internal.K.p(imageUploadMetricsData, "data");
        java.lang.String page = imageUploadMetricsData.getPage();
        if (page == null || page.length() == 0) {
            return;
        }
        java.util.HashMap map = new java.util.HashMap();
        map.put("upload_cost", java.lang.Double.valueOf(imageUploadMetricsData.getUploadEndTime() - imageUploadMetricsData.getUploadStartTime()));
        map.put("upload_speed", java.lang.Double.valueOf(imageUploadMetricsData.getFileSize() > 0 ? imageUploadMetricsData.getFileSize() / (imageUploadMetricsData.getUploadEndTime() - imageUploadMetricsData.getUploadStartTime()) : 0.0d));
        java.util.HashMap map2 = new java.util.HashMap();
        map2.put(Xs.h.u, java.lang.String.valueOf(imageUploadMetricsData.isSuccess()));
        map2.put("page", imageUploadMetricsData.getPage());
        map2.put(Xs.h.x, imageUploadMetricsData.getFileExt());
        map2.put(Xs.h.y, Os.a.a.a(imageUploadMetricsData.getFileSize()));
        java.lang.String errorMessage = imageUploadMetricsData.getErrorMessage();
        if (errorMessage == null) {
            errorMessage = "";
        }
        map2.put(Xs.h.w, errorMessage);
        map2.put(Xs.h.v, java.lang.String.valueOf(imageUploadMetricsData.getErrorCode()));
        java.util.HashMap map3 = new java.util.HashMap();
        map3.put("file_size", java.lang.String.valueOf(imageUploadMetricsData.getFileSize()));
        kotlin.jvm.functions.Function2<java.lang.String, com.mihoyo.metrics.bean.MetricsResult, Ky.N0> function2B = Gs.a.a.b();
        if (function2B != null) {
            function2B.invoke("image_upload_tti_v2", new com.mihoyo.metrics.bean.MetricsResult(map, map2, map3));
        }
    }

    public final void b(@D60.l com.mihoyo.metrics.bean.ImageUploadMetricsData imageUploadMetricsData) {
        kotlin.jvm.internal.K.p(imageUploadMetricsData, "data");
        Gs.a.a.g("ImageUploadMetrics", "ImageUploadMetricsData: " + imageUploadMetricsData);
        a(imageUploadMetricsData);
    }
}
