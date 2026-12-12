package w60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends java.io.InputStream {
    public static final int i = 8096;
    public final byte[] a = new byte[1];
    public final byte[] b = new byte[i];
    public final java.io.InputStream c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public byte h;

    public a(java.io.InputStream inputStream, boolean z) {
        this.c = inputStream;
        this.g = z;
    }

    public final boolean a() throws java.io.IOException {
        int i2;
        this.d = 0;
        while (true) {
            int i3 = this.d;
            byte[] bArr = this.b;
            if (i3 >= bArr.length || (i2 = this.c.read(bArr, i3, bArr.length - i3)) < 0) {
                break;
            }
            this.d += i2;
        }
        int i4 = this.d;
        if (i4 < 1) {
            this.d = -1;
            return false;
        }
        if (this.g) {
            this.f = F50.q.k(this.b, i4);
            this.g = false;
        }
        this.e = 0;
        return true;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.c.close();
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        if (read(this.a, 0, 1) == 1) {
            return this.a[0] & v60.C1740a.b;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws java.io.IOException {
        int i4;
        if (i3 == 0) {
            return 0;
        }
        if (this.d == -1) {
            return -1;
        }
        int i5 = i3 + i2;
        int i6 = i2;
        while (i6 < i5 && (this.e != this.d || a())) {
            byte[] bArr2 = this.b;
            int i7 = this.e;
            this.e = i7 + 1;
            byte b = bArr2[i7];
            if (this.f || b != 10) {
                i4 = i6 + 1;
                this.h = b;
                bArr[i6] = b;
                i6 = i4;
            } else {
                if (b == 10) {
                    if (this.h == 13) {
                        i4 = i6 + 1;
                        this.h = b;
                        bArr[i6] = b;
                    } else {
                        this.h = (byte) 13;
                        bArr[i6] = 13;
                        this.e = i7;
                        i6++;
                    }
                } else {
                    i4 = i6 + 1;
                    this.h = b;
                    bArr[i6] = b;
                }
                i6 = i4;
            }
        }
        int i8 = i6 != i2 ? i6 - i2 : -1;
        if (i8 > 0) {
            this.h = bArr[i6 - 1];
        }
        return i8;
    }
}
