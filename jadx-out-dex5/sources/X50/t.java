package X50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class t extends java.io.OutputStream {
    public final byte[] a = new byte[10];
    public final w60.e b;
    public final boolean c;
    public java.util.zip.Deflater d;
    public java.util.zip.DeflaterOutputStream e;
    public int f;
    public int g;
    public int h;
    public byte[] i;
    public int j;
    public long k;

    public t(java.io.OutputStream outputStream, int i, boolean z) {
        this.g = i;
        this.i = new byte[i];
        this.c = z;
        this.b = new w60.e(outputStream);
    }

    public static int d(long j) {
        int i = 1;
        while (true) {
            long j2 = j >>> 7;
            if (j2 == 0) {
                return i;
            }
            j = j2 - 1;
            i++;
        }
    }

    public void B(int i) {
        e(3);
        v60.I.j(this.i, this.j, i);
        this.j += 3;
    }

    public void P(long j) {
        byte[] bArr = this.a;
        int length = bArr.length - 1;
        bArr[length] = (byte) (j & 127);
        while (true) {
            long j2 = j >>> 7;
            if (j2 == 0) {
                byte[] bArr2 = this.a;
                write(bArr2, length, bArr2.length - length);
                return;
            } else {
                length--;
                j = j2 - 1;
                this.a[length] = (byte) ((j & 127) | 128);
            }
        }
    }

    public void Q(java.lang.String str) {
        R(str.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }

    public void R(byte[] bArr) {
        P(bArr.length);
        write(bArr, 0, bArr.length);
    }

    public void a(byte b) {
        this.f = b;
        int i = this.j;
        this.h = i;
        this.j = i + 4;
    }

    public int b() {
        return this.g - this.j;
    }

    public int c() {
        return this.j;
    }

    public final void e(int i) {
        int i2 = this.j;
        int i3 = i2 + i;
        byte[] bArr = this.i;
        if (i3 > bArr.length) {
            this.i = java.util.Arrays.copyOf(this.i, java.lang.Math.max(i2 + i, bArr.length * 2));
        }
    }

    public int f(int i) {
        if (!this.c) {
            return 0;
        }
        long size = size() + i;
        int i2 = this.g;
        long j = size % i2;
        if (j > 0) {
            return i2 - ((int) j);
        }
        return 0;
    }

    public void g() throws java.io.IOException {
        this.b.write(this.i, 0, this.j);
        this.j = 0;
        java.util.zip.Deflater deflater = this.d;
        if (deflater != null) {
            deflater.end();
        }
    }

    public void j() throws java.io.IOException {
        int i = this.j;
        if (i > this.g && this.f != 105) {
            throw new java.io.IOException(P50.a.d().z8);
        }
        v60.I.k(this.i, this.h, i | (this.f << 24));
        if (this.f == 103) {
            this.b.write(this.i, 0, 4);
            java.util.zip.Deflater deflater = this.d;
            if (deflater != null) {
                deflater.reset();
            } else {
                this.d = new java.util.zip.Deflater(9);
                this.e = new java.util.zip.DeflaterOutputStream(this.b, this.d);
            }
            this.e.write(this.i, 4, this.j - 4);
            this.e.finish();
        } else {
            this.b.write(this.i, 0, this.j);
        }
        this.j = 0;
        this.f = 0;
        this.h = 0;
    }

    public void o() throws java.io.IOException {
        if (this.j == 24 && this.b.a() == 0) {
            this.b.write(this.i, 0, this.j);
            this.j = 0;
        }
    }

    public void r() throws java.io.IOException {
        if (this.c) {
            long size = size();
            int i = this.g;
            long j = size % i;
            if (j > 0) {
                int i2 = i - ((int) j);
                e(i2);
                java.util.Arrays.fill(this.i, 0, i2, (byte) 0);
                this.b.write(this.i, 0, i2);
                this.k += i2;
            }
        }
    }

    public long s() {
        return this.k;
    }

    public long size() {
        return this.b.a();
    }

    public void w(int i) {
        this.g = i;
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        e(1);
        byte[] bArr = this.i;
        int i2 = this.j;
        this.j = i2 + 1;
        bArr[i2] = (byte) i;
    }

    public void x(e60.M m) {
        e(20);
        m.n(this.i, this.j);
        this.j += 20;
    }

    public void z(int i) {
        e(2);
        v60.I.i(this.i, this.j, i);
        this.j += 2;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        e(i2);
        java.lang.System.arraycopy(bArr, i, this.i, this.j, i2);
        this.j += i2;
    }
}
