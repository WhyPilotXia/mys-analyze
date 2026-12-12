package Q20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends C20.c {
    public final com.github.luben.zstd.ZstdOutputStream a;

    public b(java.io.OutputStream outputStream, int i, boolean z, boolean z2) throws java.io.IOException {
        com.github.luben.zstd.ZstdOutputStream zstdOutputStream = new com.github.luben.zstd.ZstdOutputStream(outputStream, i);
        this.a = zstdOutputStream;
        zstdOutputStream.setCloseFrameOnFlush(z);
        zstdOutputStream.setChecksum(z2);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.a.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws java.io.IOException {
        this.a.flush();
    }

    public java.lang.String toString() {
        return this.a.toString();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        this.a.write(i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        this.a.write(bArr, i, i2);
    }

    public b(java.io.OutputStream outputStream, int i, boolean z) throws java.io.IOException {
        com.github.luben.zstd.ZstdOutputStream zstdOutputStream = new com.github.luben.zstd.ZstdOutputStream(outputStream, i);
        this.a = zstdOutputStream;
        zstdOutputStream.setCloseFrameOnFlush(z);
    }

    public b(java.io.OutputStream outputStream, int i) throws java.io.IOException {
        this.a = new com.github.luben.zstd.ZstdOutputStream(outputStream, i);
    }

    public b(java.io.OutputStream outputStream) throws java.io.IOException {
        this.a = new com.github.luben.zstd.ZstdOutputStream(outputStream);
    }
}
