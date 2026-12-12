package n20;

/* renamed from: n20.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1172g implements m20.InterfaceC1118b, m20.InterfaceC1117a {
    public static final int l = 76;
    public static final int m = 64;
    public static final int n = 2;
    public static final int o = 8192;
    public static final int p = 255;
    public static final byte q = 61;
    public final byte a = 61;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public byte[] f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public int k;

    public AbstractC1172g(int i, int i2, int i3, int i4) {
        this.b = i;
        this.c = i2;
        this.d = (i3 <= 0 || i4 <= 0) ? 0 : (i3 / i2) * i2;
        this.e = i4;
    }

    public static boolean p(byte b) {
        return b == 9 || b == 10 || b == 13 || b == 32;
    }

    public int a() {
        if (this.f != null) {
            return this.g - this.h;
        }
        return 0;
    }

    public boolean b(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        for (byte b : bArr) {
            if (61 == b || m(b)) {
                return true;
            }
        }
        return false;
    }

    public abstract void c(byte[] bArr, int i, int i2);

    public byte[] d(java.lang.String str) {
        return decode(n20.l.g(str));
    }

    @Override // m20.InterfaceC1120d
    public java.lang.Object decode(java.lang.Object obj) throws m20.C1121e {
        if (obj instanceof byte[]) {
            return decode((byte[]) obj);
        }
        if (obj instanceof java.lang.String) {
            return d((java.lang.String) obj);
        }
        throw new m20.C1121e("Parameter supplied to Base-N decode is not a byte[] or a String");
    }

    @Override // m20.InterfaceC1122f
    public java.lang.Object encode(java.lang.Object obj) throws m20.C1123g {
        if (obj instanceof byte[]) {
            return encode((byte[]) obj);
        }
        throw new m20.C1123g("Parameter supplied to Base-N encode is not a byte[]");
    }

    public abstract void f(byte[] bArr, int i, int i2);

    public java.lang.String g(byte[] bArr) {
        return n20.l.o(encode(bArr));
    }

    public java.lang.String h(byte[] bArr) {
        return n20.l.o(encode(bArr));
    }

    public void i(int i) {
        byte[] bArr = this.f;
        if (bArr == null || bArr.length < this.g + i) {
            s();
        }
    }

    public int j() {
        return 8192;
    }

    public long k(byte[] bArr) {
        int length = bArr.length;
        int i = this.b;
        long j = (((length + i) - 1) / i) * this.c;
        int i2 = this.d;
        return i2 > 0 ? j + ((((i2 + j) - 1) / i2) * this.e) : j;
    }

    public boolean l() {
        return this.f != null;
    }

    public abstract boolean m(byte b);

    public boolean n(java.lang.String str) {
        return o(n20.l.g(str), true);
    }

    public boolean o(byte[] bArr, boolean z) {
        byte b;
        for (int i = 0; i < bArr.length; i++) {
            if (!m(bArr[i]) && (!z || ((b = bArr[i]) != 61 && !p(b)))) {
                return false;
            }
        }
        return true;
    }

    public int q(byte[] bArr, int i, int i2) {
        if (this.f == null) {
            return this.i ? -1 : 0;
        }
        int iMin = java.lang.Math.min(a(), i2);
        java.lang.System.arraycopy(this.f, this.h, bArr, i, iMin);
        int i3 = this.h + iMin;
        this.h = i3;
        if (i3 >= this.g) {
            this.f = null;
        }
        return iMin;
    }

    public final void r() {
        this.f = null;
        this.g = 0;
        this.h = 0;
        this.j = 0;
        this.k = 0;
        this.i = false;
    }

    public final void s() {
        byte[] bArr = this.f;
        if (bArr == null) {
            this.f = new byte[j()];
            this.g = 0;
            this.h = 0;
        } else {
            byte[] bArr2 = new byte[bArr.length * 2];
            java.lang.System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.f = bArr2;
        }
    }

    @Override // m20.InterfaceC1118b
    public byte[] encode(byte[] bArr) {
        r();
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        f(bArr, 0, bArr.length);
        f(bArr, 0, -1);
        int i = this.g - this.h;
        byte[] bArr2 = new byte[i];
        q(bArr2, 0, i);
        return bArr2;
    }

    @Override // m20.InterfaceC1117a
    public byte[] decode(byte[] bArr) {
        r();
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        c(bArr, 0, bArr.length);
        c(bArr, 0, -1);
        int i = this.g;
        byte[] bArr2 = new byte[i];
        q(bArr2, 0, i);
        return bArr2;
    }
}
