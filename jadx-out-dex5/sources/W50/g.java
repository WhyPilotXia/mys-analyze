package W50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g {
    public static final int e = 65536;
    public static final int f = 8;
    public static final int g = 127;
    public final java.io.OutputStream a;
    public final byte[] b;
    public final int c;
    public int d;

    public g(java.io.OutputStream outputStream, long j, long j2) throws java.io.IOException {
        this(outputStream, j, j2, 0);
    }

    public boolean a(long j, int i) throws java.io.IOException {
        if (i == 0) {
            return true;
        }
        while (true) {
            int iB = 0;
            while (65536 < i) {
                iB = b(iB, j, 65536);
                j += 65536;
                i -= 65536;
                byte[] bArr = this.b;
                if (bArr.length < iB + 8) {
                    int i2 = this.c;
                    if (i2 != 0 && i2 < this.d + iB) {
                        return false;
                    }
                    this.a.write(bArr, 0, iB);
                    this.d += iB;
                }
            }
            int iB2 = b(iB, j, i);
            int i3 = this.c;
            if (i3 != 0 && i3 < this.d + iB2) {
                return false;
            }
            this.a.write(this.b, 0, iB2);
            this.d += iB2;
            return true;
        }
    }

    public final int b(int i, long j, int i2) {
        int i3;
        int i4;
        int i5 = i + 1;
        byte b = (byte) (j & 255);
        if (b != 0) {
            i3 = i + 2;
            this.b[i5] = b;
            i4 = M60.a.l;
        } else {
            i3 = i5;
            i4 = 128;
        }
        byte b2 = (byte) ((j >>> 8) & 255);
        if (b2 != 0) {
            i4 |= 2;
            this.b[i3] = b2;
            i3++;
        }
        byte b3 = (byte) ((j >>> 16) & 255);
        if (b3 != 0) {
            i4 |= 4;
            this.b[i3] = b3;
            i3++;
        }
        byte b4 = (byte) ((j >>> 24) & 255);
        if (b4 != 0) {
            i4 |= 8;
            this.b[i3] = b4;
            i3++;
        }
        if (i2 != 65536) {
            byte b5 = (byte) (i2 & 255);
            if (b5 != 0) {
                i4 |= 16;
                this.b[i3] = b5;
                i3++;
            }
            byte b6 = (byte) ((i2 >>> 8) & 255);
            if (b6 != 0) {
                this.b[i3] = b6;
                i4 |= 32;
                i3++;
            }
            byte b7 = (byte) ((i2 >>> 16) & 255);
            if (b7 != 0) {
                i4 |= 64;
                this.b[i3] = b7;
                i3++;
            }
        }
        this.b[i] = (byte) i4;
        return i3;
    }

    public int c() {
        return this.d;
    }

    public boolean d(java.lang.String str) throws java.io.IOException {
        return e(e60.C0805v.b(str));
    }

    public boolean e(byte[] bArr) throws java.io.IOException {
        return f(bArr, 0, bArr.length);
    }

    public boolean f(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 <= 0) {
            return true;
        }
        int i3 = this.c;
        if (i3 != 0) {
            int i4 = i2 / 127;
            if (i2 % 127 != 0) {
                i4++;
            }
            if (i3 < this.d + i4 + i2) {
                return false;
            }
        }
        do {
            int iMin = java.lang.Math.min(127, i2);
            this.a.write((byte) iMin);
            this.a.write(bArr, i, iMin);
            i += iMin;
            i2 -= iMin;
            this.d += iMin + 1;
        } while (i2 > 0);
        return true;
    }

    public final void g(long j) throws java.io.IOException {
        int i = 0;
        while (j >= 128) {
            this.b[i] = (byte) ((((int) j) & 127) | 128);
            j >>>= 7;
            i++;
        }
        byte[] bArr = this.b;
        int i2 = i + 1;
        bArr[i] = (byte) (((int) j) & 127);
        int i3 = this.d + i2;
        this.d = i3;
        int i4 = this.c;
        if (i4 == 0 || i3 < i4) {
            this.a.write(bArr, 0, i2);
        }
    }

    public g(java.io.OutputStream outputStream, long j, long j2, int i) throws java.io.IOException {
        this.b = new byte[32];
        this.a = outputStream;
        this.c = i;
        g(j);
        g(j2);
    }
}
