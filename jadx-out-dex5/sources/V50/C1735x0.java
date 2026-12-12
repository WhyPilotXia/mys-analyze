package v50;

@i.Z(extension = 31, version = 7)
/* renamed from: v50.x0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1735x0 extends org.chromium.net.Z {
    public final android.net.http.NetworkException l;

    public C1735x0(android.net.http.NetworkException backend) {
        this(backend, false);
    }

    @Override // org.chromium.net.Z
    public int a() {
        return -1;
    }

    @Override // org.chromium.net.Z
    public int b() {
        return K3.P.a(this.l);
    }

    @Override // org.chromium.net.Z
    public boolean c() {
        return this.l.isImmediatelyRetryable();
    }

    public C1735x0(android.net.http.NetworkException backend, boolean expectQuicException) {
        super(backend.getMessage(), backend);
        this.l = backend;
        if (!expectQuicException && v50.C1733w0.a(backend)) {
            throw new java.lang.IllegalArgumentException("Translating QuicException as NetworkException results in loss of information. Make sure you handle QuicException first. See the stacktrace for where the translation is being performed, and the cause for the exception being translated.", backend);
        }
    }
}
