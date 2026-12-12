package i50;

@Lw.m
@com.google.errorprone.annotations.DoNotMock("Use HistogramWatcher for histograms or UserActionTester for user actions instead.")
/* renamed from: i50.m, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface InterfaceC1034m {
    void a(java.lang.String name, long elapsedRealtimeMillis);

    java.util.List<i50.C1023b> b(java.lang.String name);

    void c(org.chromium.base.Callback<java.lang.String> callback);

    void d(org.chromium.base.Callback<java.lang.String> callback);

    void e(java.lang.String name, int sample, int min, int max, int numBuckets);

    void f(java.lang.String name, int sample);

    int g(java.lang.String name);

    void h(java.lang.String name, boolean sample);

    void i(java.lang.String name, int sample, int min, int max, int numBuckets);

    int j(java.lang.String name, int sample);
}
