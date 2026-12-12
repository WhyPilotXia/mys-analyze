package e60;

/* renamed from: e60.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0782b implements java.lang.Comparable<e60.AbstractC0782b> {
    public static final byte[] f = {A20.i.Q0, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    public static final char[] g = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;

    public static boolean C(e60.AbstractC0782b abstractC0782b, e60.AbstractC0782b abstractC0782b2) {
        if (v60.Y.a(abstractC0782b, abstractC0782b2)) {
            return true;
        }
        return abstractC0782b.c == abstractC0782b2.c && abstractC0782b.d == abstractC0782b2.d && abstractC0782b.e == abstractC0782b2.e && abstractC0782b.a == abstractC0782b2.a && abstractC0782b.b == abstractC0782b2.b;
    }

    public static void k0(java.io.OutputStream outputStream, int i) throws java.io.IOException {
        outputStream.write(i >>> 24);
        outputStream.write(i >>> 16);
        outputStream.write(i >>> 8);
        outputStream.write(i);
    }

    @java.lang.Deprecated
    public static boolean x(e60.AbstractC0782b abstractC0782b, e60.AbstractC0782b abstractC0782b2) {
        return C(abstractC0782b, abstractC0782b2);
    }

    public static void y(byte[] bArr, int i, int i2) {
        int i3 = i + 7;
        while (i3 >= i && i2 != 0) {
            bArr[i3] = f[i2 & 15];
            i2 >>>= 4;
            i3--;
        }
        while (i3 >= i) {
            bArr[i3] = A20.i.Q0;
            i3--;
        }
    }

    public static void z(char[] cArr, int i, int i2) {
        int i3 = i + 7;
        while (i3 >= i && i2 != 0) {
            cArr[i3] = g[i2 & 15];
            i2 >>>= 4;
            i3--;
        }
        while (i3 >= i) {
            cArr[i3] = '0';
            i3--;
        }
    }

    public final int A(int i) {
        int i2;
        int i3 = i >> 2;
        if (i3 == 0) {
            i2 = this.a;
        } else if (i3 == 1) {
            i2 = this.b;
        } else if (i3 == 2) {
            i2 = this.c;
        } else if (i3 == 3) {
            i2 = this.d;
        } else {
            if (i3 != 4) {
                throw new java.lang.ArrayIndexOutOfBoundsException(i);
            }
            i2 = this.e;
        }
        return (i2 >>> ((3 - (i & 3)) * 8)) & 255;
    }

    public final int B() {
        return this.a >>> 24;
    }

    public final java.lang.String Q() {
        return new java.lang.String(X());
    }

    public boolean R(e60.C0780a c0780a) {
        return c0780a.m(this) == 0;
    }

    public final byte[] S() {
        byte[] bArr = new byte[40];
        y(bArr, 0, this.a);
        y(bArr, 8, this.b);
        y(bArr, 16, this.c);
        y(bArr, 24, this.d);
        y(bArr, 32, this.e);
        return bArr;
    }

    public final void V(char[] cArr) {
        z(cArr, 0, this.a);
        z(cArr, 8, this.b);
        z(cArr, 16, this.c);
        z(cArr, 24, this.d);
        z(cArr, 32, this.e);
    }

    public final char[] X() {
        char[] cArr = new char[40];
        V(cArr);
        return cArr;
    }

    public e60.C0780a a(int i) {
        return new e60.C0780a(i, e60.C0780a.k(i, 1, this.a), e60.C0780a.k(i, 2, this.b), e60.C0780a.k(i, 3, this.c), e60.C0780a.k(i, 4, this.d), e60.C0780a.k(i, 5, this.e));
    }

    public abstract e60.M a0();

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int compareTo(e60.AbstractC0782b abstractC0782b) {
        if (this == abstractC0782b) {
            return 0;
        }
        int iA = v60.I.a(this.a, abstractC0782b.a);
        if (iA != 0) {
            return iA;
        }
        int iA2 = v60.I.a(this.b, abstractC0782b.b);
        if (iA2 != 0) {
            return iA2;
        }
        int iA3 = v60.I.a(this.c, abstractC0782b.c);
        if (iA3 != 0) {
            return iA3;
        }
        int iA4 = v60.I.a(this.d, abstractC0782b.d);
        return iA4 != 0 ? iA4 : v60.I.a(this.e, abstractC0782b.e);
    }

    public final int c(byte[] bArr, int i) {
        int iA = v60.I.a(this.a, v60.I.c(bArr, i));
        if (iA != 0) {
            return iA;
        }
        int iA2 = v60.I.a(this.b, v60.I.c(bArr, i + 4));
        if (iA2 != 0) {
            return iA2;
        }
        int iA3 = v60.I.a(this.c, v60.I.c(bArr, i + 8));
        if (iA3 != 0) {
            return iA3;
        }
        int iA4 = v60.I.a(this.d, v60.I.c(bArr, i + 12));
        return iA4 != 0 ? iA4 : v60.I.a(this.e, v60.I.c(bArr, i + 16));
    }

    public final int d(int[] iArr, int i) {
        int iA = v60.I.a(this.a, iArr[i]);
        if (iA != 0) {
            return iA;
        }
        int iA2 = v60.I.a(this.b, iArr[i + 1]);
        if (iA2 != 0) {
            return iA2;
        }
        int iA3 = v60.I.a(this.c, iArr[i + 2]);
        if (iA3 != 0) {
            return iA3;
        }
        int iA4 = v60.I.a(this.d, iArr[i + 3]);
        return iA4 != 0 ? iA4 : v60.I.a(this.e, iArr[i + 4]);
    }

    public final e60.M e() {
        return getClass() == e60.M.class ? (e60.M) this : new e60.M(this);
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj instanceof e60.AbstractC0782b) {
            return w((e60.AbstractC0782b) obj);
        }
        return false;
    }

    public void f(java.io.OutputStream outputStream) throws java.io.IOException {
        k0(outputStream, this.a);
        k0(outputStream, this.b);
        k0(outputStream, this.c);
        k0(outputStream, this.d);
        k0(outputStream, this.e);
    }

    public final java.lang.String getName() {
        return Q();
    }

    public final int hashCode() {
        return this.b;
    }

    public void j(java.nio.ByteBuffer byteBuffer) {
        byteBuffer.putInt(this.a);
        byteBuffer.putInt(this.b);
        byteBuffer.putInt(this.c);
        byteBuffer.putInt(this.d);
        byteBuffer.putInt(this.e);
    }

    public void n(byte[] bArr, int i) {
        v60.I.k(bArr, i, this.a);
        v60.I.k(bArr, i + 4, this.b);
        v60.I.k(bArr, i + 8, this.c);
        v60.I.k(bArr, i + 12, this.d);
        v60.I.k(bArr, i + 16, this.e);
    }

    public void o(int[] iArr, int i) {
        iArr[i] = this.a;
        iArr[i + 1] = this.b;
        iArr[i + 2] = this.c;
        iArr[i + 3] = this.d;
        iArr[i + 4] = this.e;
    }

    public void p(java.io.OutputStream outputStream) throws java.io.IOException {
        outputStream.write(S());
    }

    public void q(java.io.Writer writer) throws java.io.IOException {
        writer.write(X());
    }

    public void r(java.nio.ByteBuffer byteBuffer) {
        byteBuffer.put(S());
    }

    public void s(byte[] bArr, int i) {
        y(bArr, i, this.a);
        y(bArr, i + 8, this.b);
        y(bArr, i + 16, this.c);
        y(bArr, i + 24, this.d);
        y(bArr, i + 32, this.e);
    }

    public java.lang.String toString() {
        return "AnyObjectId[" + Q() + "]";
    }

    public void u(char[] cArr, java.io.Writer writer) throws java.io.IOException {
        V(cArr);
        writer.write(cArr, 0, 40);
    }

    public void v(char[] cArr, java.lang.StringBuilder sb) {
        V(cArr);
        sb.append(cArr, 0, 40);
    }

    public final boolean w(e60.AbstractC0782b abstractC0782b) {
        if (abstractC0782b != null) {
            return C(this, abstractC0782b);
        }
        return false;
    }
}
