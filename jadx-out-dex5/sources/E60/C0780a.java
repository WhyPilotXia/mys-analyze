package e60;

/* renamed from: e60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0780a implements java.io.Serializable {
    public static final long g = 1;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public C0780a(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }

    public static final e60.C0780a a(byte[] bArr, int i, int i2) {
        try {
            return new e60.C0780a(i2 - i, f(bArr, i, i2), f(bArr, i + 8, i2), f(bArr, i + 16, i2), f(bArr, i + 24, i2), f(bArr, i + 32, i2));
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            H50.C0256q c0256q = new H50.C0256q(bArr, i, i2 - i);
            c0256q.initCause(e);
            throw c0256q;
        }
    }

    public static final e60.C0780a b(e60.AbstractC0782b abstractC0782b) {
        return new e60.C0780a(40, abstractC0782b.a, abstractC0782b.b, abstractC0782b.c, abstractC0782b.d, abstractC0782b.e);
    }

    public static final e60.C0780a c(java.lang.String str) {
        if (str.length() > 40) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().R5, str));
        }
        byte[] bArrD = e60.C0805v.d(str);
        return a(bArrD, 0, bArrD.length);
    }

    public static final e60.C0780a d(byte[] bArr, int i, int i2) {
        int i3 = i2 - i;
        if (i3 <= 40) {
            return a(bArr, i, i2);
        }
        throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().T5, java.lang.Integer.valueOf(i3), 40));
    }

    public static final int f(byte[] bArr, int i, int i2) {
        if (8 <= i2 - i) {
            return v60.O.D(bArr, i);
        }
        int i3 = 0;
        int iE = 0;
        while (i3 < 8 && i < i2) {
            iE = (iE << 4) | v60.O.E(bArr[i]);
            i3++;
            i++;
        }
        return iE << ((8 - i3) * 4);
    }

    public static final boolean h(java.lang.String str) {
        if (str.length() >= 2 && 40 >= str.length()) {
            for (int i = 0; i < str.length(); i++) {
                try {
                    v60.O.E((byte) str.charAt(i));
                } catch (java.lang.ArrayIndexOutOfBoundsException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public static int k(int i, int i2, int i3) {
        int i4 = (i2 - 1) * 8;
        if (i4 + 8 <= i) {
            return i3;
        }
        if (i <= i4) {
            return 0;
        }
        int i5 = 32 - ((i - i4) * 4);
        return (i3 >>> i5) << i5;
    }

    public final int e() {
        return this.b >>> 24;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof e60.C0780a) {
            e60.C0780a c0780a = (e60.C0780a) obj;
            if (this.a == c0780a.a && this.b == c0780a.b && this.c == c0780a.c && this.d == c0780a.d && this.e == c0780a.e && this.f == c0780a.f) {
                return true;
            }
        }
        return false;
    }

    public boolean g() {
        return i() == 40;
    }

    public int hashCode() {
        return this.b;
    }

    public int i() {
        return this.a;
    }

    public final int j(int i, int i2) {
        return k(this.a, i, i2);
    }

    public final java.lang.String l() {
        char[] cArr = new char[40];
        e60.AbstractC0782b.z(cArr, 0, this.b);
        int i = this.a;
        if (i <= 8) {
            return new java.lang.String(cArr, 0, i);
        }
        e60.AbstractC0782b.z(cArr, 8, this.c);
        int i2 = this.a;
        if (i2 <= 16) {
            return new java.lang.String(cArr, 0, i2);
        }
        e60.AbstractC0782b.z(cArr, 16, this.d);
        int i3 = this.a;
        if (i3 <= 24) {
            return new java.lang.String(cArr, 0, i3);
        }
        e60.AbstractC0782b.z(cArr, 24, this.e);
        int i4 = this.a;
        if (i4 <= 32) {
            return new java.lang.String(cArr, 0, i4);
        }
        e60.AbstractC0782b.z(cArr, 32, this.f);
        return new java.lang.String(cArr, 0, this.a);
    }

    public final int m(e60.AbstractC0782b abstractC0782b) {
        int iA = v60.I.a(this.b, j(1, abstractC0782b.a));
        if (iA != 0) {
            return iA;
        }
        int iA2 = v60.I.a(this.c, j(2, abstractC0782b.b));
        if (iA2 != 0) {
            return iA2;
        }
        int iA3 = v60.I.a(this.d, j(3, abstractC0782b.c));
        if (iA3 != 0) {
            return iA3;
        }
        int iA4 = v60.I.a(this.e, j(4, abstractC0782b.d));
        return iA4 != 0 ? iA4 : v60.I.a(this.f, j(5, abstractC0782b.e));
    }

    public final int n(byte[] bArr, int i) {
        int iA = v60.I.a(this.b, j(1, v60.I.c(bArr, i)));
        if (iA != 0) {
            return iA;
        }
        int iA2 = v60.I.a(this.c, j(2, v60.I.c(bArr, i + 4)));
        if (iA2 != 0) {
            return iA2;
        }
        int iA3 = v60.I.a(this.d, j(3, v60.I.c(bArr, i + 8)));
        if (iA3 != 0) {
            return iA3;
        }
        int iA4 = v60.I.a(this.e, j(4, v60.I.c(bArr, i + 12)));
        return iA4 != 0 ? iA4 : v60.I.a(this.f, j(5, v60.I.c(bArr, i + 16)));
    }

    public final int o(int[] iArr, int i) {
        int iA = v60.I.a(this.b, j(1, iArr[i]));
        if (iA != 0) {
            return iA;
        }
        int iA2 = v60.I.a(this.c, j(2, iArr[i + 1]));
        if (iA2 != 0) {
            return iA2;
        }
        int iA3 = v60.I.a(this.d, j(3, iArr[i + 2]));
        if (iA3 != 0) {
            return iA3;
        }
        int iA4 = v60.I.a(this.e, j(4, iArr[i + 3]));
        return iA4 != 0 ? iA4 : v60.I.a(this.f, j(5, iArr[i + 4]));
    }

    public e60.M p() {
        if (g()) {
            return new e60.M(this.b, this.c, this.d, this.e, this.f);
        }
        return null;
    }

    public java.lang.String toString() {
        return "AbbreviatedObjectId[" + l() + "]";
    }
}
