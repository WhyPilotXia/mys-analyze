package z40;

@Q30.c
/* renamed from: z40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1927a implements java.io.Serializable {
    public static final long c = 4359112959524048036L;
    public byte[] a;
    public int b;

    public C1927a(int i) {
        if (i < 0) {
            throw new java.lang.IllegalArgumentException("Buffer capacity may not be negative");
        }
        this.a = new byte[i];
    }

    public void a(int i) {
        int i2 = this.b + 1;
        if (i2 > this.a.length) {
            j(i2);
        }
        this.a[this.b] = (byte) i;
        this.b = i2;
    }

    public void b(z40.C1928b c1928b, int i, int i2) {
        if (c1928b == null) {
            return;
        }
        d(c1928b.i(), i, i2);
    }

    public void c(byte[] bArr, int i, int i2) {
        int i3;
        if (bArr == null) {
            return;
        }
        if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) < 0 || i3 > bArr.length) {
            throw new java.lang.IndexOutOfBoundsException("off: " + i + " len: " + i2 + " b.length: " + bArr.length);
        }
        if (i2 == 0) {
            return;
        }
        int i4 = this.b + i2;
        if (i4 > this.a.length) {
            j(i4);
        }
        java.lang.System.arraycopy(bArr, i, this.a, this.b, i2);
        this.b = i4;
    }

    public void d(char[] cArr, int i, int i2) {
        int i3;
        if (cArr == null) {
            return;
        }
        if (i < 0 || i > cArr.length || i2 < 0 || (i3 = i + i2) < 0 || i3 > cArr.length) {
            throw new java.lang.IndexOutOfBoundsException("off: " + i + " len: " + i2 + " b.length: " + cArr.length);
        }
        if (i2 == 0) {
            return;
        }
        int i4 = this.b;
        int i5 = i2 + i4;
        if (i5 > this.a.length) {
            j(i5);
        }
        while (i4 < i5) {
            this.a[i4] = (byte) cArr[i];
            i++;
            i4++;
        }
        this.b = i5;
    }

    public byte[] e() {
        return this.a;
    }

    public int f(int i) {
        return this.a[i];
    }

    public int g() {
        return this.a.length;
    }

    public void h() {
        this.b = 0;
    }

    public void i(int i) {
        if (i <= 0) {
            return;
        }
        int length = this.a.length;
        int i2 = this.b;
        if (i > length - i2) {
            j(i2 + i);
        }
    }

    public final void j(int i) {
        byte[] bArr = new byte[java.lang.Math.max(this.a.length << 1, i)];
        java.lang.System.arraycopy(this.a, 0, bArr, 0, this.b);
        this.a = bArr;
    }

    public int k(byte b) {
        return l(b, 0, this.b);
    }

    public int l(byte b, int i, int i2) {
        if (i < 0) {
            i = 0;
        }
        int i3 = this.b;
        if (i2 > i3) {
            i2 = i3;
        }
        if (i > i2) {
            return -1;
        }
        while (i < i2) {
            if (this.a[i] == b) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public boolean m() {
        return this.b == 0;
    }

    public boolean n() {
        return this.b == this.a.length;
    }

    public int o() {
        return this.b;
    }

    public void p(int i) {
        if (i >= 0 && i <= this.a.length) {
            this.b = i;
            return;
        }
        throw new java.lang.IndexOutOfBoundsException("len: " + i + " < 0 or > buffer len: " + this.a.length);
    }

    public byte[] q() {
        int i = this.b;
        byte[] bArr = new byte[i];
        if (i > 0) {
            java.lang.System.arraycopy(this.a, 0, bArr, 0, i);
        }
        return bArr;
    }
}
