package z40;

@Q30.c
/* renamed from: z40.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1928b implements java.io.Serializable {
    public static final long c = -6208952725094867135L;
    public char[] a;
    public int b;

    public C1928b(int i) {
        if (i < 0) {
            throw new java.lang.IllegalArgumentException("Buffer capacity may not be negative");
        }
        this.a = new char[i];
    }

    public void a(char c2) {
        int i = this.b + 1;
        if (i > this.a.length) {
            n(i);
        }
        this.a[this.b] = c2;
        this.b = i;
    }

    public void b(java.lang.Object obj) {
        c(java.lang.String.valueOf(obj));
    }

    public void c(java.lang.String str) {
        if (str == null) {
            str = "null";
        }
        int length = str.length();
        int i = this.b + length;
        if (i > this.a.length) {
            n(i);
        }
        str.getChars(0, length, this.a, this.b);
        this.b = i;
    }

    public void d(z40.C1927a c1927a, int i, int i2) {
        if (c1927a == null) {
            return;
        }
        g(c1927a.e(), i, i2);
    }

    public void e(z40.C1928b c1928b) {
        if (c1928b == null) {
            return;
        }
        h(c1928b.a, 0, c1928b.b);
    }

    public void f(z40.C1928b c1928b, int i, int i2) {
        if (c1928b == null) {
            return;
        }
        h(c1928b.a, i, i2);
    }

    public void g(byte[] bArr, int i, int i2) {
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
        int i4 = this.b;
        int i5 = i2 + i4;
        if (i5 > this.a.length) {
            n(i5);
        }
        while (i4 < i5) {
            this.a[i4] = (char) (bArr[i] & v60.C1740a.b);
            i++;
            i4++;
        }
        this.b = i5;
    }

    public void h(char[] cArr, int i, int i2) {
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
        int i4 = this.b + i2;
        if (i4 > this.a.length) {
            n(i4);
        }
        java.lang.System.arraycopy(cArr, i, this.a, this.b, i2);
        this.b = i4;
    }

    public char[] i() {
        return this.a;
    }

    public int j() {
        return this.a.length;
    }

    public char k(int i) {
        return this.a[i];
    }

    public void l() {
        this.b = 0;
    }

    public void m(int i) {
        if (i <= 0) {
            return;
        }
        int length = this.a.length;
        int i2 = this.b;
        if (i > length - i2) {
            n(i2 + i);
        }
    }

    public final void n(int i) {
        char[] cArr = new char[java.lang.Math.max(this.a.length << 1, i)];
        java.lang.System.arraycopy(this.a, 0, cArr, 0, this.b);
        this.a = cArr;
    }

    public int o(int i) {
        return p(i, 0, this.b);
    }

    public int p(int i, int i2, int i3) {
        if (i2 < 0) {
            i2 = 0;
        }
        int i4 = this.b;
        if (i3 > i4) {
            i3 = i4;
        }
        if (i2 > i3) {
            return -1;
        }
        while (i2 < i3) {
            if (this.a[i2] == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public boolean q() {
        return this.b == 0;
    }

    public boolean r() {
        return this.b == this.a.length;
    }

    public int s() {
        return this.b;
    }

    public void t(int i) {
        if (i >= 0 && i <= this.a.length) {
            this.b = i;
            return;
        }
        throw new java.lang.IndexOutOfBoundsException("len: " + i + " < 0 or > buffer len: " + this.a.length);
    }

    public java.lang.String toString() {
        return new java.lang.String(this.a, 0, this.b);
    }

    public java.lang.String u(int i, int i2) {
        return new java.lang.String(this.a, i, i2 - i);
    }

    public java.lang.String v(int i, int i2) {
        if (i < 0) {
            throw new java.lang.IndexOutOfBoundsException("Negative beginIndex: " + i);
        }
        if (i2 > this.b) {
            throw new java.lang.IndexOutOfBoundsException("endIndex: " + i2 + " > length: " + this.b);
        }
        if (i > i2) {
            throw new java.lang.IndexOutOfBoundsException("beginIndex: " + i + " > endIndex: " + i2);
        }
        while (i < i2 && y40.C1889e.a(this.a[i])) {
            i++;
        }
        while (i2 > i && y40.C1889e.a(this.a[i2 - 1])) {
            i2--;
        }
        return new java.lang.String(this.a, i, i2 - i);
    }

    public char[] w() {
        int i = this.b;
        char[] cArr = new char[i];
        if (i > 0) {
            java.lang.System.arraycopy(this.a, 0, cArr, 0, i);
        }
        return cArr;
    }
}
