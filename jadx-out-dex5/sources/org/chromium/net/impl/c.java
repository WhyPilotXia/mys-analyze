package org.chromium.net.impl;

@i.Z(extension = 31, version = 7)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c extends v50.H1 {
    public static final java.lang.String j = v50.H1.class.getSimpleName();
    public static boolean k;

    public c(java.lang.String url, java.util.Collection<java.lang.Object> annotations, org.chromium.net.t0.b metrics, int finishedReason, @i.Q org.chromium.net.E0 responseInfo, @i.Q org.chromium.net.AbstractC1306t exception) {
        super(url, annotations, metrics, finishedReason, responseInfo, exception);
    }

    public static void g(org.chromium.net.impl.b engine, java.lang.String url, java.util.Collection<java.lang.Object> annotations, org.chromium.net.impl.VersionSafeCallbacks.f listener, int finishedReason, org.chromium.net.E0 responseInfo, org.chromium.net.AbstractC1306t exception) {
        engine.I(new org.chromium.net.impl.c(url, annotations, org.chromium.net.impl.CronetMetrics.t(), finishedReason, responseInfo, exception), listener);
    }

    @Override // v50.H1, org.chromium.net.t0
    public org.chromium.net.t0.b d() {
        if (!k) {
            android.util.Log.i(j, "RequestFinishedInfo.getMetrics() is unsupported when HttpEngineNativeProvider is used. The Metrics object will return null values.");
            k = true;
        }
        return super.d();
    }
}
