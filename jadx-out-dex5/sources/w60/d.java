package w60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d extends java.io.OutputStream {
    public static final int h = 8000;
    public final java.io.OutputStream a;
    public int b;
    public byte[] c;
    public byte[] d;
    public int e;
    public boolean f;
    public boolean g;

    public d(java.io.OutputStream outputStream) {
        this(outputStream, true);
    }

    public final int a(byte[] bArr, int i, int i2) throws java.io.IOException {
        int i3 = this.e;
        byte[] bArr2 = this.c;
        if (i3 > bArr2.length) {
            return i2;
        }
        int iMin = java.lang.Math.min(bArr2.length - i3, i2);
        java.lang.System.arraycopy(bArr, i, this.c, this.e, iMin);
        this.e += iMin;
        int i4 = i2 - iMin;
        if (i4 > 0) {
            b();
        }
        return i4;
    }

    public final void b() throws java.io.IOException {
        if (this.f) {
            boolean zK = F50.q.k(this.c, this.e);
            this.g = zK;
            if (!zK) {
                this.g = F50.q.n(this.c, this.e);
            }
            this.f = false;
        }
        int i = this.e;
        byte[] bArr = this.c;
        this.e = bArr.length + 1;
        write(bArr, 0, i);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        flush();
        int i = this.b;
        if (i == 13) {
            this.a.write(i);
            this.b = -1;
        }
        this.a.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws java.io.IOException {
        if (this.e <= this.c.length) {
            b();
        }
        this.a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        byte[] bArr = this.d;
        bArr[0] = (byte) i;
        write(bArr, 0, 1);
    }

    public d(java.io.OutputStream outputStream, boolean z) {
        this.b = -1;
        this.c = new byte[8000];
        this.d = new byte[1];
        this.e = 0;
        this.a = outputStream;
        this.f = z;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws java.io.IOException {
        int iA = a(bArr, 0, bArr.length);
        if (iA > 0) {
            write(bArr, bArr.length - iA, iA);
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        int i3;
        int iA = a(bArr, i, i2);
        if (iA <= 0) {
            return;
        }
        int i4 = (i + i2) - iA;
        if (this.g) {
            this.a.write(bArr, i4, iA);
            return;
        }
        int i5 = i4;
        int i6 = i5;
        while (true) {
            i3 = i4 + iA;
            if (i5 >= i3) {
                break;
            }
            byte b = bArr[i5];
            if (b != 10) {
                if (b != 13) {
                    if (this.b == 13) {
                        this.a.write(13);
                        i6 = i5;
                    }
                    this.b = -1;
                } else {
                    if (i6 < i5) {
                        this.a.write(bArr, i6, i5 - i6);
                    }
                    i6 = i5 + 1;
                    this.b = 13;
                }
            } else if (this.b == 13) {
                this.a.write(10);
                i6 = i5 + 1;
                this.b = -1;
            } else {
                int i7 = i5 + 1;
                if (i6 < i7) {
                    this.a.write(bArr, i6, i7 - i6);
                }
                i6 = i7;
            }
            i5++;
        }
        if (i6 < i3) {
            this.a.write(bArr, i6, i3 - i6);
        }
    }
}
