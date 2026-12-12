package n20;

/* renamed from: n20.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1166a extends n20.AbstractC1172g {
    public static final byte[] A = {13, 10};
    public static final byte[] B = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 63, -1, -1, 26, 27, 28, 29, 30, 31, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, U20.D.j, U20.D.m, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};
    public static final byte[] C = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, A20.i.a1, A20.i.b1, 77, 78, 79, 80, 81, X50.r.e, A20.i.c1, 84, 85, 86, 87, A20.i.e1, 89, 90, 50, 51, 52, 53, 54, 55};
    public static final byte[] D = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, U20.D.j, U20.D.m, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32};
    public static final byte[] E = {A20.i.Q0, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, A20.i.a1, A20.i.b1, 77, 78, 79, 80, 81, X50.r.e, A20.i.c1, 84, 85, 86};
    public static final int F = 31;
    public static final int x = 5;
    public static final int y = 8;
    public static final int z = 5;
    public long r;
    public final int s;
    public final byte[] t;
    public final int u;
    public final byte[] v;
    public final byte[] w;

    public C1166a() {
        this(false);
    }

    @Override // n20.AbstractC1172g
    public void c(byte[] bArr, int i, int i2) {
        byte b;
        if (this.i) {
        }
        if (i2 < 0) {
            this.i = true;
        }
        int i3 = 0;
        int i4 = i;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            int i5 = i4 + 1;
            byte b2 = bArr[i4];
            if (b2 == 61) {
                this.i = true;
                break;
            }
            i(this.s);
            if (b2 >= 0) {
                byte[] bArr2 = this.t;
                if (b2 < bArr2.length && (b = bArr2[b2]) >= 0) {
                    int i6 = (this.k + 1) % 8;
                    this.k = i6;
                    this.r = (this.r << 5) + b;
                    if (i6 == 0) {
                        byte[] bArr3 = this.f;
                        int i7 = this.g;
                        int i8 = i7 + 1;
                        this.g = i8;
                        bArr3[i7] = (byte) ((r10 >> 32) & 255);
                        int i9 = i7 + 2;
                        this.g = i9;
                        bArr3[i8] = (byte) ((r10 >> 24) & 255);
                        int i10 = i7 + 3;
                        this.g = i10;
                        bArr3[i9] = (byte) ((r10 >> 16) & 255);
                        int i11 = i7 + 4;
                        this.g = i11;
                        bArr3[i10] = (byte) ((r10 >> 8) & 255);
                        this.g = i7 + 5;
                        bArr3[i11] = (byte) (r10 & 255);
                    }
                }
            }
            i3++;
            i4 = i5;
        }
        if (!this.i || this.k < 2) {
            return;
        }
        i(this.s);
        switch (this.k) {
            case 2:
                byte[] bArr4 = this.f;
                int i12 = this.g;
                this.g = i12 + 1;
                bArr4[i12] = (byte) ((this.r >> 2) & 255);
                break;
            case 3:
                byte[] bArr5 = this.f;
                int i13 = this.g;
                this.g = i13 + 1;
                bArr5[i13] = (byte) ((this.r >> 7) & 255);
                break;
            case 4:
                this.r = this.r >> 4;
                byte[] bArr6 = this.f;
                int i14 = this.g;
                int i15 = i14 + 1;
                this.g = i15;
                bArr6[i14] = (byte) ((r1 >> 12) & 255);
                this.g = i14 + 2;
                bArr6[i15] = (byte) (r7 & 255);
                break;
            case 5:
                this.r = this.r >> 1;
                byte[] bArr7 = this.f;
                int i16 = this.g;
                int i17 = i16 + 1;
                this.g = i17;
                bArr7[i16] = (byte) ((r3 >> 17) & 255);
                int i18 = i16 + 2;
                this.g = i18;
                bArr7[i17] = (byte) ((r3 >> 9) & 255);
                this.g = i16 + 3;
                bArr7[i18] = (byte) (r1 & 255);
                break;
            case 6:
                this.r = this.r >> 6;
                byte[] bArr8 = this.f;
                int i19 = this.g;
                int i20 = i19 + 1;
                this.g = i20;
                bArr8[i19] = (byte) ((r1 >> 22) & 255);
                int i21 = i19 + 2;
                this.g = i21;
                bArr8[i20] = (byte) ((r1 >> 14) & 255);
                this.g = i19 + 3;
                bArr8[i21] = (byte) (r3 & 255);
                break;
            case 7:
                this.r = this.r >> 3;
                byte[] bArr9 = this.f;
                int i22 = this.g;
                int i23 = i22 + 1;
                this.g = i23;
                bArr9[i22] = (byte) ((r1 >> 27) & 255);
                int i24 = i22 + 2;
                this.g = i24;
                bArr9[i23] = (byte) ((r1 >> 19) & 255);
                int i25 = i22 + 3;
                this.g = i25;
                bArr9[i24] = (byte) ((r1 >> 11) & 255);
                this.g = i22 + 4;
                bArr9[i25] = (byte) (r7 & 255);
                break;
        }
    }

    @Override // n20.AbstractC1172g
    public void f(byte[] bArr, int i, int i2) {
        boolean z2;
        if (this.i) {
            return;
        }
        boolean z3 = false;
        int i3 = 1;
        if (i2 >= 0) {
            int i4 = i;
            int i5 = 0;
            while (i5 < i2) {
                i(this.u);
                int i6 = (this.k + i3) % 5;
                this.k = i6;
                int i7 = i4 + 1;
                int i8 = bArr[i4];
                if (i8 < 0) {
                    i8 += 256;
                }
                long j = (this.r << 8) + i8;
                this.r = j;
                if (i6 == 0) {
                    byte[] bArr2 = this.f;
                    int i9 = this.g;
                    int i10 = i9 + 1;
                    this.g = i10;
                    byte[] bArr3 = this.v;
                    bArr2[i9] = bArr3[((int) (j >> 35)) & 31];
                    int i11 = i9 + 2;
                    this.g = i11;
                    bArr2[i10] = bArr3[((int) (j >> 30)) & 31];
                    int i12 = i9 + 3;
                    this.g = i12;
                    bArr2[i11] = bArr3[((int) (j >> 25)) & 31];
                    int i13 = i9 + 4;
                    this.g = i13;
                    bArr2[i12] = bArr3[((int) (j >> 20)) & 31];
                    int i14 = i9 + 5;
                    this.g = i14;
                    bArr2[i13] = bArr3[((int) (j >> 15)) & 31];
                    int i15 = i9 + 6;
                    this.g = i15;
                    bArr2[i14] = bArr3[((int) (j >> 10)) & 31];
                    int i16 = i9 + 7;
                    this.g = i16;
                    bArr2[i15] = bArr3[((int) (j >> 5)) & 31];
                    int i17 = i9 + 8;
                    this.g = i17;
                    bArr2[i16] = bArr3[((int) j) & 31];
                    int i18 = this.j + 8;
                    this.j = i18;
                    int i19 = this.d;
                    if (i19 <= 0 || i19 > i18) {
                        z2 = false;
                    } else {
                        byte[] bArr4 = this.w;
                        z2 = false;
                        java.lang.System.arraycopy(bArr4, 0, bArr2, i17, bArr4.length);
                        this.g += this.w.length;
                        this.j = 0;
                    }
                } else {
                    z2 = z3;
                }
                i5++;
                z3 = z2;
                i4 = i7;
                i3 = 1;
            }
            return;
        }
        this.i = true;
        if (this.k == 0 && this.d == 0) {
            return;
        }
        i(this.u);
        int i20 = this.g;
        int i21 = this.k;
        if (i21 == 1) {
            byte[] bArr5 = this.f;
            int i22 = i20 + 1;
            this.g = i22;
            byte[] bArr6 = this.v;
            long j2 = this.r;
            bArr5[i20] = bArr6[((int) (j2 >> 3)) & 31];
            int i23 = i20 + 2;
            this.g = i23;
            bArr5[i22] = bArr6[((int) (j2 << 2)) & 31];
            int i24 = i20 + 3;
            this.g = i24;
            bArr5[i23] = 61;
            int i25 = i20 + 4;
            this.g = i25;
            bArr5[i24] = 61;
            int i26 = i20 + 5;
            this.g = i26;
            bArr5[i25] = 61;
            int i27 = i20 + 6;
            this.g = i27;
            bArr5[i26] = 61;
            int i28 = i20 + 7;
            this.g = i28;
            bArr5[i27] = 61;
            this.g = i20 + 8;
            bArr5[i28] = 61;
        } else if (i21 == 2) {
            byte[] bArr7 = this.f;
            int i29 = i20 + 1;
            this.g = i29;
            byte[] bArr8 = this.v;
            long j3 = this.r;
            bArr7[i20] = bArr8[((int) (j3 >> 11)) & 31];
            int i31 = i20 + 2;
            this.g = i31;
            bArr7[i29] = bArr8[((int) (j3 >> 6)) & 31];
            int i32 = i20 + 3;
            this.g = i32;
            bArr7[i31] = bArr8[((int) (j3 >> 1)) & 31];
            int i33 = i20 + 4;
            this.g = i33;
            bArr7[i32] = bArr8[((int) (j3 << 4)) & 31];
            int i34 = i20 + 5;
            this.g = i34;
            bArr7[i33] = 61;
            int i35 = i20 + 6;
            this.g = i35;
            bArr7[i34] = 61;
            int i36 = i20 + 7;
            this.g = i36;
            bArr7[i35] = 61;
            this.g = i20 + 8;
            bArr7[i36] = 61;
        } else if (i21 == 3) {
            byte[] bArr9 = this.f;
            int i37 = i20 + 1;
            this.g = i37;
            byte[] bArr10 = this.v;
            long j4 = this.r;
            bArr9[i20] = bArr10[((int) (j4 >> 19)) & 31];
            int i38 = i20 + 2;
            this.g = i38;
            bArr9[i37] = bArr10[((int) (j4 >> 14)) & 31];
            int i39 = i20 + 3;
            this.g = i39;
            bArr9[i38] = bArr10[((int) (j4 >> 9)) & 31];
            int i41 = i20 + 4;
            this.g = i41;
            bArr9[i39] = bArr10[((int) (j4 >> 4)) & 31];
            int i42 = i20 + 5;
            this.g = i42;
            bArr9[i41] = bArr10[((int) (j4 << 1)) & 31];
            int i43 = i20 + 6;
            this.g = i43;
            bArr9[i42] = 61;
            int i44 = i20 + 7;
            this.g = i44;
            bArr9[i43] = 61;
            this.g = i20 + 8;
            bArr9[i44] = 61;
        } else if (i21 == 4) {
            byte[] bArr11 = this.f;
            int i45 = i20 + 1;
            this.g = i45;
            byte[] bArr12 = this.v;
            long j5 = this.r;
            bArr11[i20] = bArr12[((int) (j5 >> 27)) & 31];
            int i46 = i20 + 2;
            this.g = i46;
            bArr11[i45] = bArr12[((int) (j5 >> 22)) & 31];
            int i47 = i20 + 3;
            this.g = i47;
            bArr11[i46] = bArr12[((int) (j5 >> 17)) & 31];
            int i48 = i20 + 4;
            this.g = i48;
            bArr11[i47] = bArr12[((int) (j5 >> 12)) & 31];
            int i49 = i20 + 5;
            this.g = i49;
            bArr11[i48] = bArr12[((int) (j5 >> 7)) & 31];
            int i51 = i20 + 6;
            this.g = i51;
            bArr11[i49] = bArr12[((int) (j5 >> 2)) & 31];
            int i52 = i20 + 7;
            this.g = i52;
            bArr11[i51] = bArr12[((int) (j5 << 3)) & 31];
            this.g = i20 + 8;
            bArr11[i52] = 61;
        }
        int i53 = this.j;
        int i54 = this.g;
        int i55 = i53 + (i54 - i20);
        this.j = i55;
        if (this.d <= 0 || i55 <= 0) {
            return;
        }
        byte[] bArr13 = this.w;
        java.lang.System.arraycopy(bArr13, 0, this.f, i54, bArr13.length);
        this.g += this.w.length;
    }

    @Override // n20.AbstractC1172g
    public boolean m(byte b) {
        if (b >= 0) {
            byte[] bArr = this.t;
            if (b < bArr.length && bArr[b] != -1) {
                return true;
            }
        }
        return false;
    }

    public C1166a(boolean z2) {
        this(0, null, z2);
    }

    public C1166a(int i) {
        this(i, A);
    }

    public C1166a(int i, byte[] bArr) {
        this(i, bArr, false);
    }

    public C1166a(int i, byte[] bArr, boolean z2) {
        super(5, 8, i, bArr == null ? 0 : bArr.length);
        if (z2) {
            this.v = E;
            this.t = D;
        } else {
            this.v = C;
            this.t = B;
        }
        if (i <= 0) {
            this.u = 8;
            this.w = null;
        } else if (bArr != null) {
            if (!b(bArr)) {
                this.u = bArr.length + 8;
                byte[] bArr2 = new byte[bArr.length];
                this.w = bArr2;
                java.lang.System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                throw new java.lang.IllegalArgumentException("lineSeparator must not contain Base32 characters: [" + n20.l.o(bArr) + "]");
            }
        } else {
            throw new java.lang.IllegalArgumentException("lineLength " + i + " > 0, but lineSeparator is null");
        }
        this.s = this.u - 1;
    }
}
