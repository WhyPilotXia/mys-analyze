package n20;

/* renamed from: n20.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1169d extends n20.AbstractC1172g {
    public static final byte[] A = {13, 10};
    public static final byte[] B = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, A20.i.a1, A20.i.b1, 77, 78, 79, 80, 81, X50.r.e, A20.i.c1, 84, 85, 86, 87, A20.i.e1, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, X50.r.i, 106, 107, 108, 109, 110, X50.r.g, 112, 113, X50.r.f, 115, 116, 117, 118, 119, A20.i.d1, 121, 122, A20.i.Q0, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    public static final byte[] C = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, A20.i.a1, A20.i.b1, 77, 78, 79, 80, 81, X50.r.e, A20.i.c1, 84, 85, 86, 87, A20.i.e1, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, X50.r.i, 106, 107, 108, 109, 110, X50.r.g, 112, 113, X50.r.f, 115, 116, 117, 118, 119, A20.i.d1, 121, 122, A20.i.Q0, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, r20.C1513b.h};
    public static final byte[] D = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, U20.D.j, U20.D.m, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, r20.e.c, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, A20.i.Q0, 49, 50, 51};
    public static final int E = 63;
    public static final int x = 6;
    public static final int y = 3;
    public static final int z = 4;
    public final byte[] r;
    public final byte[] s;
    public final byte[] t;
    public final int u;
    public final int v;
    public int w;

    public C1169d() {
        this(0);
    }

    public static byte[] A(byte[] bArr) {
        return x(bArr, true);
    }

    public static java.lang.String B(byte[] bArr) {
        return n20.l.o(x(bArr, false));
    }

    public static byte[] C(byte[] bArr) {
        return y(bArr, false, true);
    }

    public static java.lang.String D(byte[] bArr) {
        return n20.l.o(y(bArr, false, true));
    }

    public static byte[] E(java.math.BigInteger bigInteger) {
        if (bigInteger != null) {
            return x(K(bigInteger), false);
        }
        throw new java.lang.NullPointerException("encodeInteger called with null parameter");
    }

    public static boolean F(byte[] bArr) {
        return I(bArr);
    }

    public static boolean G(byte b) {
        if (b != 61) {
            if (b >= 0) {
                byte[] bArr = D;
                if (b >= bArr.length || bArr[b] == -1) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean H(java.lang.String str) {
        return I(n20.l.g(str));
    }

    public static boolean I(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            if (!G(bArr[i]) && !n20.AbstractC1172g.p(bArr[i])) {
                return false;
            }
        }
        return true;
    }

    public static byte[] K(java.math.BigInteger bigInteger) {
        int iBitLength = ((bigInteger.bitLength() + 7) >> 3) << 3;
        byte[] byteArray = bigInteger.toByteArray();
        int i = 1;
        if (bigInteger.bitLength() % 8 != 0 && (bigInteger.bitLength() / 8) + 1 == iBitLength / 8) {
            return byteArray;
        }
        int length = byteArray.length;
        if (bigInteger.bitLength() % 8 == 0) {
            length--;
        } else {
            i = 0;
        }
        int i2 = iBitLength / 8;
        int i3 = i2 - length;
        byte[] bArr = new byte[i2];
        java.lang.System.arraycopy(byteArray, i, bArr, i3, length);
        return bArr;
    }

    public static byte[] t(java.lang.String str) {
        return new n20.C1169d().d(str);
    }

    public static byte[] u(byte[] bArr) {
        return new n20.C1169d().decode(bArr);
    }

    public static java.math.BigInteger v(byte[] bArr) {
        return new java.math.BigInteger(1, u(bArr));
    }

    public static byte[] w(byte[] bArr) {
        return x(bArr, false);
    }

    public static byte[] x(byte[] bArr, boolean z2) {
        return y(bArr, z2, false);
    }

    public static byte[] y(byte[] bArr, boolean z2, boolean z3) {
        return z(bArr, z2, z3, Integer.MAX_VALUE);
    }

    public static byte[] z(byte[] bArr, boolean z2, boolean z3, int i) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        n20.C1169d c1169d = z2 ? new n20.C1169d(z3) : new n20.C1169d(0, A, z3);
        long jK = c1169d.k(bArr);
        if (jK <= i) {
            return c1169d.encode(bArr);
        }
        throw new java.lang.IllegalArgumentException("Input array too big, the output array would be bigger (" + jK + ") than the specified maximum size of " + i);
    }

    public boolean J() {
        return this.r == C;
    }

    @Override // n20.AbstractC1172g
    public void c(byte[] bArr, int i, int i2) {
        byte b;
        if (this.i) {
            return;
        }
        if (i2 < 0) {
            this.i = true;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            i(this.u);
            int i4 = i + 1;
            byte b2 = bArr[i];
            if (b2 == 61) {
                this.i = true;
                break;
            }
            if (b2 >= 0) {
                byte[] bArr2 = D;
                if (b2 < bArr2.length && (b = bArr2[b2]) >= 0) {
                    int i5 = (this.k + 1) % 4;
                    this.k = i5;
                    int i6 = (this.w << 6) + b;
                    this.w = i6;
                    if (i5 == 0) {
                        byte[] bArr3 = this.f;
                        int i7 = this.g;
                        int i8 = i7 + 1;
                        this.g = i8;
                        bArr3[i7] = (byte) ((i6 >> 16) & 255);
                        int i9 = i7 + 2;
                        this.g = i9;
                        bArr3[i8] = (byte) ((i6 >> 8) & 255);
                        this.g = i7 + 3;
                        bArr3[i9] = (byte) (i6 & 255);
                    }
                }
            }
            i3++;
            i = i4;
        }
        if (!this.i || this.k == 0) {
            return;
        }
        i(this.u);
        int i10 = this.k;
        if (i10 == 2) {
            int i11 = this.w >> 4;
            this.w = i11;
            byte[] bArr4 = this.f;
            int i12 = this.g;
            this.g = i12 + 1;
            bArr4[i12] = (byte) (i11 & 255);
            return;
        }
        if (i10 != 3) {
            return;
        }
        int i13 = this.w;
        int i14 = i13 >> 2;
        this.w = i14;
        byte[] bArr5 = this.f;
        int i15 = this.g;
        int i16 = i15 + 1;
        this.g = i16;
        bArr5[i15] = (byte) ((i13 >> 10) & 255);
        this.g = i15 + 2;
        bArr5[i16] = (byte) (i14 & 255);
    }

    @Override // n20.AbstractC1172g
    public void f(byte[] bArr, int i, int i2) {
        if (this.i) {
            return;
        }
        if (i2 >= 0) {
            int i3 = 0;
            while (i3 < i2) {
                i(this.v);
                int i4 = (this.k + 1) % 3;
                this.k = i4;
                int i5 = i + 1;
                int i6 = bArr[i];
                if (i6 < 0) {
                    i6 += 256;
                }
                int i7 = (this.w << 8) + i6;
                this.w = i7;
                if (i4 == 0) {
                    byte[] bArr2 = this.f;
                    int i8 = this.g;
                    int i9 = i8 + 1;
                    this.g = i9;
                    byte[] bArr3 = this.r;
                    bArr2[i8] = bArr3[(i7 >> 18) & 63];
                    int i10 = i8 + 2;
                    this.g = i10;
                    bArr2[i9] = bArr3[(i7 >> 12) & 63];
                    int i11 = i8 + 3;
                    this.g = i11;
                    bArr2[i10] = bArr3[(i7 >> 6) & 63];
                    int i12 = i8 + 4;
                    this.g = i12;
                    bArr2[i11] = bArr3[i7 & 63];
                    int i13 = this.j + 4;
                    this.j = i13;
                    int i14 = this.d;
                    if (i14 > 0 && i14 <= i13) {
                        byte[] bArr4 = this.t;
                        java.lang.System.arraycopy(bArr4, 0, bArr2, i12, bArr4.length);
                        this.g += this.t.length;
                        this.j = 0;
                    }
                }
                i3++;
                i = i5;
            }
            return;
        }
        this.i = true;
        if (this.k == 0 && this.d == 0) {
            return;
        }
        i(this.v);
        int i15 = this.g;
        int i16 = this.k;
        if (i16 == 1) {
            byte[] bArr5 = this.f;
            int i17 = i15 + 1;
            this.g = i17;
            byte[] bArr6 = this.r;
            int i18 = this.w;
            bArr5[i15] = bArr6[(i18 >> 2) & 63];
            int i19 = i15 + 2;
            this.g = i19;
            bArr5[i17] = bArr6[(i18 << 4) & 63];
            if (bArr6 == B) {
                int i20 = i15 + 3;
                this.g = i20;
                bArr5[i19] = 61;
                this.g = i15 + 4;
                bArr5[i20] = 61;
            }
        } else if (i16 == 2) {
            byte[] bArr7 = this.f;
            int i21 = i15 + 1;
            this.g = i21;
            byte[] bArr8 = this.r;
            int i22 = this.w;
            bArr7[i15] = bArr8[(i22 >> 10) & 63];
            int i23 = i15 + 2;
            this.g = i23;
            bArr7[i21] = bArr8[(i22 >> 4) & 63];
            int i24 = i15 + 3;
            this.g = i24;
            bArr7[i23] = bArr8[(i22 << 2) & 63];
            if (bArr8 == B) {
                this.g = i15 + 4;
                bArr7[i24] = 61;
            }
        }
        int i25 = this.j;
        int i26 = this.g;
        int i27 = i25 + (i26 - i15);
        this.j = i27;
        if (this.d <= 0 || i27 <= 0) {
            return;
        }
        byte[] bArr9 = this.t;
        java.lang.System.arraycopy(bArr9, 0, this.f, i26, bArr9.length);
        this.g += this.t.length;
    }

    @Override // n20.AbstractC1172g
    public boolean m(byte b) {
        if (b >= 0) {
            byte[] bArr = this.s;
            if (b < bArr.length && bArr[b] != -1) {
                return true;
            }
        }
        return false;
    }

    public C1169d(boolean z2) {
        this(76, A, z2);
    }

    public C1169d(int i) {
        this(i, A);
    }

    public C1169d(int i, byte[] bArr) {
        this(i, bArr, false);
    }

    public C1169d(int i, byte[] bArr, boolean z2) {
        super(3, 4, i, bArr == null ? 0 : bArr.length);
        this.s = D;
        if (bArr != null) {
            if (b(bArr)) {
                throw new java.lang.IllegalArgumentException("lineSeparator must not contain base64 characters: [" + n20.l.o(bArr) + "]");
            }
            if (i > 0) {
                this.v = bArr.length + 4;
                byte[] bArr2 = new byte[bArr.length];
                this.t = bArr2;
                java.lang.System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                this.v = 4;
                this.t = null;
            }
        } else {
            this.v = 4;
            this.t = null;
        }
        this.u = this.v - 1;
        this.r = z2 ? C : B;
    }
}
