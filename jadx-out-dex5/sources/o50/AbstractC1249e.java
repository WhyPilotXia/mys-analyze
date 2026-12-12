package o50;

/* renamed from: o50.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1249e extends org.chromium.net.D0.b {
    public static final int a = 32768;

    public abstract void a(org.chromium.net.E0 info, java.nio.ByteBuffer bodyChunk) throws java.lang.Exception;

    public abstract void b(@i.Q org.chromium.net.E0 info);

    public abstract void c(@i.Q org.chromium.net.E0 info, org.chromium.net.AbstractC1306t exception);

    public abstract void d(org.chromium.net.E0 info) throws java.lang.Exception;

    public abstract void e(org.chromium.net.E0 info);

    public abstract boolean f(org.chromium.net.E0 info, java.lang.String newLocationUrl) throws java.lang.Exception;

    @Override // org.chromium.net.D0.b
    public final void onCanceled(org.chromium.net.D0 request, org.chromium.net.E0 info) {
        b(info);
    }

    @Override // org.chromium.net.D0.b
    public final void onFailed(org.chromium.net.D0 request, org.chromium.net.E0 info, org.chromium.net.AbstractC1306t error) {
        c(info, error);
    }

    @Override // org.chromium.net.D0.b
    public final void onReadCompleted(org.chromium.net.D0 request, org.chromium.net.E0 info, java.nio.ByteBuffer byteBuffer) throws java.lang.Exception {
        a(info, byteBuffer);
        request.e(byteBuffer);
    }

    @Override // org.chromium.net.D0.b
    public final void onRedirectReceived(org.chromium.net.D0 request, org.chromium.net.E0 info, java.lang.String newLocationUrl) throws java.lang.Exception {
        if (f(info, newLocationUrl)) {
            request.b();
        } else {
            request.a();
        }
    }

    @Override // org.chromium.net.D0.b
    public final void onResponseStarted(org.chromium.net.D0 request, org.chromium.net.E0 info) throws java.lang.Exception {
        d(info);
        request.e(java.nio.ByteBuffer.allocateDirect(32768));
    }

    @Override // org.chromium.net.D0.b
    public final void onSucceeded(org.chromium.net.D0 request, org.chromium.net.E0 info) {
        e(info);
    }
}
