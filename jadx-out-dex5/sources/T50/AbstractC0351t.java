package T50;

/* renamed from: T50.t, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0351t extends java.io.OutputStream {
    public abstract int a(long j, java.nio.ByteBuffer byteBuffer) throws java.io.IOException;

    public int v1() {
        return 0;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        write(new byte[]{(byte) i});
    }

    @Override // java.io.OutputStream
    public abstract void write(byte[] bArr, int i, int i2) throws java.io.IOException;
}
