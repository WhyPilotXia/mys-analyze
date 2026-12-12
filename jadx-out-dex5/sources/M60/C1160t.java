package m60;

/* renamed from: m60.t, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1160t {
    public final byte[] a;
    public final java.nio.charset.Charset b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public C1160t(byte[] bArr, java.nio.charset.Charset charset, int i, int i2, int i3, int i4) {
        this.a = bArr;
        this.b = charset;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    public java.lang.String a() {
        int iY = v60.O.y(this.a, this.e, '<');
        if (this.f > iY) {
            int iY2 = v60.O.y(this.a, iY, '>');
            if (this.f < iY2) {
                return null;
            }
            return v60.O.g(this.b, this.a, iY, iY2 - 1);
        }
        int iY3 = v60.O.y(this.a, this.e, '@');
        if (this.e >= iY3 || iY3 >= this.f) {
            return null;
        }
        return c();
    }

    public java.lang.String b() {
        return v60.O.g(this.b, this.a, this.c, this.d);
    }

    public java.lang.String c() {
        return v60.O.g(this.b, this.a, this.e, this.f);
    }

    public boolean d(m60.C1159s c1159s) {
        byte[] bArr = c1159s.b;
        int length = bArr.length;
        int i = this.c;
        if (this.d - i != length) {
            return false;
        }
        int i2 = 0;
        while (i2 < length) {
            int i3 = i + 1;
            byte b = this.a[i];
            if (65 <= b && b <= 90) {
                b = (byte) (b + 32);
            }
            int i4 = i2 + 1;
            if (b != bArr[i2]) {
                return false;
            }
            i2 = i4;
            i = i3;
        }
        return true;
    }

    public java.lang.String toString() {
        return java.lang.String.valueOf(b()) + ": " + c();
    }
}
