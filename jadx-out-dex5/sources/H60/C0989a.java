package h60;

/* renamed from: h60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0989a extends java.io.OutputStream {
    public final java.io.OutputStream a;
    public boolean b = true;

    public C0989a(java.io.OutputStream outputStream) {
        this.a = outputStream;
    }

    public void a() throws java.io.IOException {
        if (this.b) {
            return;
        }
        write(10);
    }

    public boolean b() {
        return this.b;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        this.a.write(i);
        this.b = i == 10;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 > 0) {
            this.a.write(bArr, i, i2);
            this.b = bArr[i + (i2 - 1)] == 10;
        }
    }
}
