package v50;

@i.Z(extension = 31, version = 7)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0 extends android.net.http.UploadDataProvider {
    public final org.chromium.net.A0 a;

    public C0(org.chromium.net.A0 backend) {
        java.util.Objects.requireNonNull(backend, "Invalid UploadDataProvider.");
        this.a = backend;
    }

    @Override // android.net.http.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.a.close();
    }

    @Override // android.net.http.UploadDataProvider
    public long getLength() throws java.io.IOException {
        return this.a.getLength();
    }

    @Override // android.net.http.UploadDataProvider
    public void read(android.net.http.UploadDataSink uploadDataSink, java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        this.a.read(new v50.F0(uploadDataSink), byteBuffer);
    }

    @Override // android.net.http.UploadDataProvider
    public void rewind(android.net.http.UploadDataSink uploadDataSink) throws java.io.IOException {
        this.a.rewind(new v50.F0(uploadDataSink));
    }
}
