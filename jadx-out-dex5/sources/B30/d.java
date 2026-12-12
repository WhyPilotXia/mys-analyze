package B30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class d {
    public final z30.C1926c a;
    public final D30.a b;
    public final int[] c;
    public final int d;
    public final int[] e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final A30.u k;

    public d(z30.C1926c c1926c, D30.a aVar, int[] iArr, int i, int i2, int i3, int i4, int i5, A30.u uVar) {
        this.a = c1926c;
        this.b = aVar;
        this.c = iArr;
        this.d = iArr.length;
        this.g = i2;
        this.j = i3;
        this.f = i;
        this.h = i4;
        this.i = i5;
        this.k = uVar;
        this.e = new int[i2];
    }

    public int[] a(int[] iArr) {
        if (this.f == 2) {
            for (int i = 0; i < iArr.length; i++) {
                int i2 = iArr[i];
                int[] iArr2 = this.e;
                int i3 = (i2 + iArr2[i]) & 255;
                iArr[i] = i3;
                iArr2[i] = i3;
            }
        }
        return iArr;
    }

    public void b(int i, int i2, int i3, byte[] bArr) {
        int i4 = i * i3;
        int i5 = 0;
        while (i5 < i2) {
            i5++;
            int i6 = i5 * i4;
            for (int i7 = (i5 * i4) + i3; i7 < i6; i7++) {
                bArr[i7] = (byte) (bArr[i7] + bArr[i7 - i3]);
            }
        }
    }

    public byte[] c(byte[] bArr, int i, int i2, int i3, int i4) throws java.util.zip.DataFormatException, Z20.h, java.io.IOException {
        byte[] bArr2;
        z30.f fVarG = this.a.g(A30.v.q0);
        int iO = fVarG != null ? fVarG.o() : 1;
        if (iO == 1) {
            bArr2 = bArr;
        } else {
            if (iO != 2) {
                throw new Z20.h("TIFF FillOrder=" + iO + " is invalid");
            }
            bArr2 = new byte[bArr.length];
            for (int i5 = 0; i5 < bArr.length; i5++) {
                bArr2[i5] = (byte) (java.lang.Integer.reverse(bArr[i5] & v60.C1740a.b) >>> 24);
            }
        }
        if (i == 1) {
            return bArr2;
        }
        if (i == 2) {
            return d30.C0683e.h(bArr2, i3, i4);
        }
        if (i == 3) {
            z30.f fVarG2 = this.a.g(A30.v.d1);
            int iO2 = fVarG2 != null ? fVarG2.o() : 0;
            boolean z = (iO2 & 1) != 0;
            if ((iO2 & 2) != 0) {
                throw new Z20.h("T.4 compression with the uncompressed mode extension is not yet supported");
            }
            boolean z2 = (iO2 & 4) != 0;
            return z ? d30.C0683e.j(bArr2, i3, i4, z2) : d30.C0683e.i(bArr2, i3, i4, z2);
        }
        if (i == 4) {
            z30.f fVarG3 = this.a.g(A30.v.e1);
            if (((fVarG3 != null ? fVarG3.o() : 0) & 2) == 0) {
                return d30.C0683e.k(bArr2, i3, i4);
            }
            throw new Z20.h("T.6 compression with the uncompressed mode extension is not yet supported");
        }
        if (i == 5) {
            java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bArr2);
            e30.C0749e c0749e = new e30.C0749e(8, java.nio.ByteOrder.BIG_ENDIAN);
            c0749e.k();
            return c0749e.e(byteArrayInputStream, i2);
        }
        if (i != 8) {
            if (i == 32773) {
                return new b30.l().b(bArr2, i2);
            }
            if (i != 32946) {
                throw new Z20.h("Tiff: unknown/unsupported compression: " + i);
            }
        }
        return b30.r.b(bArr, i2);
    }

    public void d(B30.a aVar, int[] iArr) throws java.io.IOException {
        int i = 0;
        while (true) {
            int[] iArr2 = this.c;
            if (i >= iArr2.length) {
                return;
            }
            int i2 = iArr2[i];
            int iC = aVar.c(i2);
            if (i2 < 8) {
                int i3 = iC & 1;
                int i4 = 8 - i2;
                iC <<= i4;
                if (i3 > 0) {
                    iC = ((1 << i4) - 1) | iC;
                }
            } else if (i2 > 8) {
                iC >>= i2 - 8;
            }
            iArr[i] = iC;
            i++;
        }
    }

    public boolean e(int i) {
        for (int i2 : this.c) {
            if (i2 != i) {
                return false;
            }
        }
        return true;
    }

    public abstract b30.j f(java.awt.Rectangle rectangle, boolean z, boolean z2) throws Z20.h, java.io.IOException;

    public abstract z30.l g(java.awt.Rectangle rectangle) throws Z20.h, java.io.IOException;

    public void h() {
        java.util.Arrays.fill(this.e, 0);
    }

    public void i(int i, int i2, int i3, int i4, int[] iArr, int i5, int i6, int i7, int i8, int i9, float[] fArr) {
        int i10 = i3;
        int i11 = i - i5;
        int i12 = i2 - i6;
        int i13 = i11 + i10;
        int i14 = i12 + i4;
        if (i11 < 0) {
            i11 = 0;
        }
        if (i12 < 0) {
            i12 = 0;
        }
        if (i13 > i7) {
            i13 = i7;
        }
        if (i14 > i8) {
            i14 = i8;
        }
        int i15 = (i11 + i5) - i;
        int i16 = (i12 + i6) - i2;
        if (i15 < 0) {
            i11 -= i15;
            i15 = 0;
        }
        if (i16 < 0) {
            i12 -= i16;
            i16 = 0;
        }
        int i17 = i13 - i11;
        int i18 = i14 - i12;
        if (i17 <= 0 || i18 <= 0) {
            return;
        }
        if (i17 > i10) {
            i17 = i10;
        }
        if (i18 > i4) {
            i18 = i4;
        }
        if (i9 == 1) {
            for (int i19 = 0; i19 < i18; i19++) {
                int i20 = ((i12 + i19) * i7) + i11;
                int i21 = ((i16 + i19) * i10) + i15;
                for (int i22 = 0; i22 < i17; i22++) {
                    fArr[i20 + i22] = java.lang.Float.intBitsToFloat(iArr[i21 + i22]);
                }
            }
            return;
        }
        if (this.k == A30.u.CHUNKY) {
            int i23 = i7 * i8;
            for (int i24 = 0; i24 < i18; i24++) {
                int i25 = ((i12 + i24) * i7) + i11;
                int i26 = ((i16 + i24) * i10) + i15;
                for (int i27 = 0; i27 < i17; i27++) {
                    for (int i28 = 0; i28 < i9; i28++) {
                        fArr[(i28 * i23) + i25 + i27] = java.lang.Float.intBitsToFloat(iArr[((i26 + i27) * i9) + i28]);
                    }
                }
            }
            return;
        }
        int i29 = 0;
        while (i29 < i9) {
            int i31 = i29 * i7 * i8;
            int i32 = i29 * i10 * i4;
            int i33 = 0;
            while (i33 < i18) {
                int i34 = i31 + ((i12 + i33) * i7) + i11;
                int i35 = i32 + ((i16 + i33) * i10) + i15;
                for (int i36 = 0; i36 < i17; i36++) {
                    fArr[i34 + i36] = java.lang.Float.intBitsToFloat(iArr[i35 + i36]);
                }
                i33++;
                i10 = i3;
            }
            i29++;
            i10 = i3;
        }
    }

    public void j(int i, int i2, int i3, int i4, int[] iArr, int i5, int i6, int i7, int i8, int[] iArr2) {
        int i9 = i - i5;
        int i10 = i2 - i6;
        int i11 = i9 + i3;
        int i12 = i10 + i4;
        if (i9 < 0) {
            i9 = 0;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        if (i11 > i7) {
            i11 = i7;
        }
        if (i12 <= i8) {
            i8 = i12;
        }
        int i13 = (i5 + i9) - i;
        int i14 = (i6 + i10) - i2;
        if (i13 < 0) {
            i9 -= i13;
            i13 = 0;
        }
        if (i14 < 0) {
            i10 -= i14;
            i14 = 0;
        }
        int i15 = i11 - i9;
        int i16 = i8 - i10;
        if (i15 <= 0 || i16 <= 0) {
            return;
        }
        if (i15 > i3) {
            i15 = i3;
        }
        if (i16 <= i4) {
            i4 = i16;
        }
        for (int i17 = 0; i17 < i4; i17++) {
            java.lang.System.arraycopy(iArr, ((i14 + i17) * i3) + i13, iArr2, ((i10 + i17) * i7) + i9, i15);
        }
    }

    public int[] k(int i, int i2, int i3, byte[] bArr, int i4, java.nio.ByteOrder byteOrder) throws Z20.h {
        int[] iArr;
        int i5 = i;
        int i6 = i3;
        byte[] bArr2 = bArr;
        int i7 = this.g;
        int i8 = i4 / i7;
        int i9 = i6 * i7 * (i8 / 8);
        int i10 = i9 * i2;
        int i11 = bArr2.length < i10 ? i10 / i9 : i2;
        int[] iArr2 = new int[i6 * i7 * i2];
        if (this.f != 3) {
            if (i8 == 64) {
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                while (i12 < i11) {
                    int i15 = 0;
                    while (i15 < i6) {
                        long j = bArr2[i13] & 255;
                        int i16 = i12;
                        long j2 = bArr2[i13 + 1] & 255;
                        int i17 = i15;
                        int i18 = i11;
                        long j3 = bArr2[i13 + 2] & 255;
                        int[] iArr3 = iArr2;
                        long j4 = bArr2[i13 + 3] & 255;
                        long j5 = bArr2[i13 + 4] & 255;
                        long j6 = bArr2[i13 + 5] & 255;
                        int i19 = i13 + 7;
                        int i20 = i14;
                        long j7 = bArr2[i13 + 6] & 255;
                        i13 += 8;
                        long j8 = bArr2[i19] & 255;
                        long j9 = byteOrder == java.nio.ByteOrder.LITTLE_ENDIAN ? (j6 << 40) | (j8 << 56) | (j7 << 48) | (j5 << 32) | (j4 << 24) | (j3 << 16) | (j2 << 8) | j : (j6 << 16) | (j << 56) | (j2 << 48) | (j3 << 40) | (j4 << 32) | (j5 << 24) | (j7 << 8) | j8;
                        i14 = i20 + 1;
                        iArr3[i20] = java.lang.Float.floatToRawIntBits((float) java.lang.Double.longBitsToDouble(j9));
                        i15 = i17 + 1;
                        i6 = i3;
                        bArr2 = bArr;
                        i11 = i18;
                        i12 = i16;
                        iArr2 = iArr3;
                    }
                    i12++;
                    i6 = i3;
                    bArr2 = bArr;
                }
                iArr = iArr2;
            } else {
                int i21 = i11;
                iArr = iArr2;
                if (i8 != 32) {
                    throw new Z20.h("Imaging does not support floating-point samples with " + i4 + " bits per sample");
                }
                int i22 = 0;
                int i23 = 0;
                for (int i24 = 0; i24 < i21; i24++) {
                    int i25 = 0;
                    while (i25 < this.g * i3) {
                        int i26 = bArr[i22] & v60.C1740a.b;
                        int i27 = bArr[i22 + 1] & v60.C1740a.b;
                        int i28 = i22 + 3;
                        int i29 = bArr[i22 + 2] & v60.C1740a.b;
                        i22 += 4;
                        int i31 = bArr[i28] & v60.C1740a.b;
                        iArr[i23] = byteOrder == java.nio.ByteOrder.LITTLE_ENDIAN ? (i27 << 8) | (i29 << 16) | (i31 << 24) | i26 : (i27 << 16) | (i26 << 24) | (i29 << 8) | i31;
                        i25++;
                        i23++;
                    }
                }
            }
            return iArr;
        }
        if (i4 / i7 != 32) {
            throw new Z20.h("Imaging does not yet support floating-point data with predictor type 3 for " + i4 + " bits per sample");
        }
        if (this.k == A30.u.CHUNKY) {
            int i32 = i6 * 4 * i7;
            for (int i33 = 0; i33 < i11; i33++) {
                int i34 = i33 * i32;
                int i35 = this.g;
                int i36 = (i6 * i35) + i34;
                int i37 = (i6 * i35) + i36;
                int i38 = (i35 * i6) + i37;
                for (int i39 = 1; i39 < i32; i39++) {
                    int i41 = i34 + i39;
                    bArr2[i41] = (byte) (bArr2[i41] + bArr2[i41 - 1]);
                }
                int i42 = i33 * i6;
                int i43 = 0;
                while (i43 < this.g * i5) {
                    iArr2[i42] = ((bArr2[i37 + i43] & v60.C1740a.b) << 8) | ((bArr2[i34 + i43] & v60.C1740a.b) << 24) | ((bArr2[i36 + i43] & v60.C1740a.b) << 16) | (bArr2[i38 + i43] & v60.C1740a.b);
                    i43++;
                    i32 = i32;
                    i34 = i34;
                    i42++;
                }
            }
        } else {
            int i44 = i6 * 4;
            int i45 = 0;
            while (i45 < this.g) {
                int i46 = i45 * i11 * i6;
                int i47 = i46 * 4;
                int i48 = 0;
                while (i48 < i11) {
                    int i49 = (i48 * i44) + i47;
                    int i51 = i49 + i6;
                    int i52 = i51 + i6;
                    int i53 = i52 + i6;
                    int i54 = 1;
                    while (i54 < i44) {
                        int i55 = i49 + i54;
                        bArr2[i55] = (byte) (bArr2[i55] + bArr2[i55 - 1]);
                        i54++;
                        i44 = i44;
                    }
                    int i56 = i44;
                    int i57 = (i48 * i6) + i46;
                    int i58 = 0;
                    while (i58 < i5) {
                        iArr2[i57] = ((bArr2[i49 + i58] & v60.C1740a.b) << 24) | ((bArr2[i51 + i58] & v60.C1740a.b) << 16) | ((bArr2[i52 + i58] & v60.C1740a.b) << 8) | (bArr2[i53 + i58] & v60.C1740a.b);
                        i58++;
                        i5 = i;
                        i46 = i46;
                        i57++;
                        i47 = i47;
                        i49 = i49;
                    }
                    i48++;
                    i5 = i;
                    i44 = i56;
                }
                i45++;
                i5 = i;
            }
        }
        return iArr2;
    }

    public int[] l(int i, int i2, int i3, byte[] bArr, int i4, int i5, java.nio.ByteOrder byteOrder) {
        int i6 = i5 / 8;
        int i7 = i6 * i3 * i2;
        int i8 = bArr.length < i7 ? i7 / i3 : i2;
        int[] iArr = new int[i3 * i2];
        int i9 = 2;
        boolean z = i4 == 2;
        int i10 = 0;
        while (i10 < i8) {
            int i11 = i10 * i3;
            int i12 = i11 * i6;
            if (i5 == 16) {
                if (byteOrder == java.nio.ByteOrder.LITTLE_ENDIAN) {
                    int i13 = 0;
                    while (i13 < i) {
                        iArr[i11 + i13] = (bArr[i12 + 1] << 8) | (bArr[i12] & v60.C1740a.b);
                        i13++;
                        i12 += i9;
                    }
                } else {
                    int i14 = 0;
                    while (i14 < i) {
                        iArr[i11 + i14] = (bArr[i12 + 1] & v60.C1740a.b) | (bArr[i12] << 8);
                        i14++;
                        i12 += i9;
                    }
                }
            } else if (i5 == 32) {
                if (byteOrder == java.nio.ByteOrder.LITTLE_ENDIAN) {
                    int i15 = 0;
                    while (i15 < i) {
                        iArr[i11 + i15] = ((bArr[i12 + 2] & v60.C1740a.b) << 16) | (bArr[i12 + 3] << 24) | ((bArr[i12 + 1] & v60.C1740a.b) << 8) | (bArr[i12] & v60.C1740a.b);
                        i15++;
                        i12 += 4;
                    }
                } else {
                    int i16 = 0;
                    while (i16 < i) {
                        iArr[i11 + i16] = (bArr[i12] << 24) | ((bArr[i12 + 1] & v60.C1740a.b) << 16) | ((bArr[i12 + 2] & v60.C1740a.b) << 8) | (bArr[i12 + 3] & v60.C1740a.b);
                        i16++;
                        i12 += 4;
                    }
                }
            }
            if (z) {
                for (int i17 = 1; i17 < i; i17++) {
                    int i18 = i11 + i17;
                    iArr[i18] = iArr[i18] + iArr[i18 - 1];
                }
            }
            i10++;
            i9 = 2;
        }
        return iArr;
    }
}
