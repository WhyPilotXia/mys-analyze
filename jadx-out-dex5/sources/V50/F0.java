package v50;

@i.Z(extension = 31, version = 7)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class F0 extends org.chromium.net.C0 {
    public final android.net.http.UploadDataSink a;

    public F0(android.net.http.UploadDataSink backend) {
        this.a = backend;
    }

    @Override // org.chromium.net.C0
    public void a(java.lang.Exception exception) {
        this.a.onReadError(exception);
    }

    @Override // org.chromium.net.C0
    public void b(boolean finalChunk) {
        K3.j.a(this.a, finalChunk);
    }

    @Override // org.chromium.net.C0
    public void c(java.lang.Exception exception) {
        this.a.onRewindError(exception);
    }

    @Override // org.chromium.net.C0
    public void d() {
        K3.k.a(this.a);
    }
}
