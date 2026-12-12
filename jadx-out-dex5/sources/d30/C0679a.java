package d30;

/* renamed from: d30.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0679a extends java.io.OutputStream {
    public byte[] a;
    public int b;
    public int c;
    public int d;

    public C0679a() {
        this.d = 128;
        this.a = new byte[16];
    }

    public int a() {
        int i = 0;
        for (int i2 = this.d; i2 != 0; i2 >>>= 1) {
            i++;
        }
        return i;
    }

    public byte[] b() {
        flush();
        int i = this.b;
        byte[] bArr = this.a;
        if (i == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i];
        java.lang.System.arraycopy(bArr, 0, bArr2, 0, i);
        return bArr2;
    }

    public void c(int i) {
        if (i != 0) {
            this.c |= this.d;
        }
        int i2 = this.d >>> 1;
        this.d = i2;
        if (i2 == 0) {
            flush();
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        flush();
    }

    public final void d(int i) {
        int i2 = this.b;
        byte[] bArr = this.a;
        if (i2 >= bArr.length) {
            byte[] bArr2 = new byte[bArr.length * 2];
            java.lang.System.arraycopy(bArr, 0, bArr2, 0, i2);
            this.a = bArr2;
        }
        byte[] bArr3 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        bArr3[i3] = (byte) i;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        if (this.d != 128) {
            d(this.c);
            this.c = 0;
            this.d = 128;
        }
    }

    public int size() {
        return this.b;
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        flush();
        d(i);
    }

    public C0679a(int i) {
        this.d = 128;
        this.a = new byte[i];
    }
}
