package t20;

/* renamed from: t20.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1579d extends java.io.OutputStream {
    public static final int c = 255;
    public final byte[] a = new byte[1];
    public long b;

    public boolean a(t20.InterfaceC1576a interfaceC1576a) {
        return true;
    }

    public abstract void b() throws java.io.IOException;

    public void c(int i) {
        d(i);
    }

    public void d(long j) {
        if (j != -1) {
            this.b += j;
        }
    }

    public abstract t20.InterfaceC1576a e(java.io.File file, java.lang.String str) throws java.io.IOException;

    public t20.InterfaceC1576a f(java.nio.file.Path path, java.lang.String str, java.nio.file.LinkOption... linkOptionArr) throws java.io.IOException {
        return e(path.toFile(), str);
    }

    public abstract void g() throws java.io.IOException;

    @java.lang.Deprecated
    public int getCount() {
        return (int) this.b;
    }

    public long j() {
        return this.b;
    }

    public abstract void o(t20.InterfaceC1576a interfaceC1576a) throws java.io.IOException;

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        byte[] bArr = this.a;
        bArr[0] = (byte) (i & 255);
        write(bArr, 0, 1);
    }
}
