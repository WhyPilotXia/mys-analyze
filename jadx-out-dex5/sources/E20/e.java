package E20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e {
    public static final int m = 1000;
    public static final int n = 100;
    public static final int o = 1000;
    public static final int p = 10;
    public static final int[] q = {1, 4, 13, 40, 121, 364, 1093, 3280, 9841, 29524, 88573, 265720, 797161, 2391484};
    public static final int r = 20;
    public static final int s = 10;
    public static final int t = 30;
    public static final int u = 2097152;
    public static final int v = -2097153;
    public int a;
    public int b;
    public boolean c;
    public final int[] d = new int[1000];
    public final int[] e = new int[1000];
    public final int[] f = new int[1000];
    public final int[] g = new int[256];
    public final int[] h = new int[256];
    public final boolean[] i = new boolean[256];
    public final int[] j = new int[65537];
    public final char[] k;
    public int[] l;

    public e(E20.b.a aVar) {
        this.k = aVar.s;
    }

    public static byte o(byte b, byte b2, byte b3) {
        if (b < b2) {
            if (b2 >= b3) {
                if (b >= b3) {
                    return b;
                }
                return b3;
            }
            return b2;
        }
        if (b2 <= b3) {
            if (b <= b3) {
                return b;
            }
            return b3;
        }
        return b2;
    }

    public static void p(int[] iArr, int i, int i2, int i3) {
        int i4 = i3 + i;
        while (i < i4) {
            int i5 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i5;
            i2++;
            i++;
        }
    }

    public void a(E20.b.a aVar, int i) {
        this.b = i * 30;
        this.a = 0;
        this.c = true;
        if (i + 1 < 10000) {
            d(aVar, i);
        } else {
            n(aVar, i);
            if (this.c && this.a > this.b) {
                d(aVar, i);
            }
        }
        int[] iArr = aVar.r;
        aVar.t = -1;
        for (int i2 = 0; i2 <= i; i2++) {
            if (iArr[i2] == 0) {
                aVar.t = i2;
                return;
            }
        }
    }

    public final void b(int[] iArr, int[] iArr2, int i, int i2) {
        boolean z;
        int[] iArr3 = iArr2;
        char c = 0;
        h(0, i, i2);
        long j = 0;
        int i3 = 1;
        long j2 = 0;
        int i4 = 1;
        while (i4 > 0) {
            int i5 = i4 - 1;
            int[] iArrG = g(i5);
            int i6 = iArrG[c];
            int i7 = iArrG[i3];
            if (i7 - i6 < 10) {
                c(iArr, iArr3, i6, i7);
                i4 = i5;
            } else {
                j2 = ((j2 * 7621) + 1) % 32768;
                long j3 = j2 % 3;
                long j4 = j3 == j ? iArr3[iArr[i6]] : j3 == 1 ? iArr3[iArr[(i6 + i7) >>> i3]] : iArr3[iArr[i7]];
                int i8 = i7;
                int i9 = i8;
                int i10 = i6;
                int i11 = i10;
                while (true) {
                    if (i11 <= i8) {
                        int i12 = iArr3[iArr[i11]] - ((int) j4);
                        if (i12 == 0) {
                            i(iArr, i11, i10);
                            i10++;
                            i11++;
                        } else {
                            if (i12 <= 0) {
                                z = true;
                                i11++;
                            }
                            iArr3 = iArr2;
                        }
                    }
                    while (i11 <= i8) {
                        int i13 = iArr3[iArr[i8]] - ((int) j4);
                        if (i13 == 0) {
                            i(iArr, i8, i9);
                            i9--;
                        } else if (i13 < 0) {
                            break;
                        }
                        i8--;
                        iArr3 = iArr2;
                    }
                    if (i11 > i8) {
                        break;
                    }
                    z = true;
                    i(iArr, i11, i8);
                    i11++;
                    i8--;
                    iArr3 = iArr2;
                }
                if (i9 < i10) {
                    iArr3 = iArr2;
                    i4 = i5;
                    c = 0;
                    j = 0;
                    i3 = 1;
                } else {
                    int iF = f(i10 - i6, i11 - i10);
                    j(iArr, i6, i11 - iF, iF);
                    int i14 = i7 - i9;
                    int i15 = i9 - i8;
                    int iF2 = f(i14, i15);
                    j(iArr, i8 + 1, (i7 - iF2) + 1, iF2);
                    int i16 = ((i11 + i6) - i10) - 1;
                    int i17 = (i7 - i15) + 1;
                    if (i16 - i6 > i7 - i17) {
                        h(i5, i6, i16);
                        h(i4, i17, i7);
                        i4++;
                    } else {
                        h(i5, i17, i7);
                        h(i4, i6, i16);
                        i4++;
                    }
                    iArr3 = iArr2;
                    i3 = 1;
                    c = 0;
                    j = 0;
                }
            }
        }
    }

    public final void c(int[] iArr, int[] iArr2, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 - i > 3) {
            for (int i3 = i2 - 4; i3 >= i; i3--) {
                int i4 = iArr[i3];
                int i5 = iArr2[i4];
                int i6 = i3 + 4;
                while (i6 <= i2) {
                    int i7 = iArr[i6];
                    if (i5 > iArr2[i7]) {
                        iArr[i6 - 4] = i7;
                        i6 += 4;
                    }
                }
                iArr[i6 - 4] = i4;
            }
        }
        for (int i8 = i2 - 1; i8 >= i; i8--) {
            int i9 = iArr[i8];
            int i10 = iArr2[i9];
            int i11 = i8 + 1;
            while (i11 <= i2) {
                int i12 = iArr[i11];
                if (i10 > iArr2[i12]) {
                    iArr[i11 - 1] = i12;
                    i11++;
                }
            }
            iArr[i11 - 1] = i9;
        }
    }

    public final void d(E20.b.a aVar, int i) {
        byte[] bArr = aVar.q;
        int i2 = i + 1;
        bArr[0] = bArr[i2];
        e(aVar.r, bArr, i2);
        for (int i3 = 0; i3 < i2; i3++) {
            aVar.r[i3] = r2[i3] - 1;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            int[] iArr = aVar.r;
            if (iArr[i4] == -1) {
                iArr[i4] = i;
                return;
            }
        }
    }

    public final void e(int[] iArr, byte[] bArr, int i) {
        int i2;
        int[] iArr2 = new int[A20.i.p0];
        int[] iArrK = k();
        for (int i3 = 0; i3 < i; i3++) {
            iArrK[i3] = 0;
        }
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = bArr[i4] & v60.C1740a.b;
            iArr2[i5] = iArr2[i5] + 1;
        }
        for (int i6 = 1; i6 < 257; i6++) {
            iArr2[i6] = iArr2[i6] + iArr2[i6 - 1];
        }
        for (int i7 = 0; i7 < i; i7++) {
            int i8 = bArr[i7] & v60.C1740a.b;
            int i9 = iArr2[i8] - 1;
            iArr2[i8] = i9;
            iArr[i9] = i7;
        }
        java.util.BitSet bitSet = new java.util.BitSet(i + 64);
        for (int i10 = 0; i10 < 256; i10++) {
            bitSet.set(iArr2[i10]);
        }
        for (int i11 = 0; i11 < 32; i11++) {
            int i12 = (i11 * 2) + i;
            bitSet.set(i12);
            bitSet.clear(i12 + 1);
        }
        int i13 = 1;
        do {
            int i14 = 0;
            for (int i15 = 0; i15 < i; i15++) {
                if (bitSet.get(i15)) {
                    i14 = i15;
                }
                int i16 = iArr[i15] - i13;
                if (i16 < 0) {
                    i16 += i;
                }
                iArrK[i16] = i14;
            }
            int iNextSetBit = -1;
            i2 = 0;
            while (true) {
                int iNextClearBit = bitSet.nextClearBit(iNextSetBit + 1);
                int i17 = iNextClearBit - 1;
                if (i17 >= i || (iNextSetBit = bitSet.nextSetBit(iNextClearBit + 1) - 1) >= i) {
                    break;
                }
                if (iNextSetBit > i17) {
                    i2 += (iNextSetBit - i17) + 1;
                    b(iArr, iArrK, i17, iNextSetBit);
                    int i18 = -1;
                    while (i17 <= iNextSetBit) {
                        int i19 = iArrK[iArr[i17]];
                        if (i18 != i19) {
                            bitSet.set(i17);
                            i18 = i19;
                        }
                        i17++;
                    }
                }
            }
            i13 *= 2;
            if (i13 > i) {
                return;
            }
        } while (i2 != 0);
    }

    public final int f(int i, int i2) {
        return i < i2 ? i : i2;
    }

    public final int[] g(int i) {
        return new int[]{this.d[i], this.e[i]};
    }

    public final void h(int i, int i2, int i3) {
        this.d[i] = i2;
        this.e[i] = i3;
    }

    public final void i(int[] iArr, int i, int i2) {
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
    }

    public final void j(int[] iArr, int i, int i2, int i3) {
        while (i3 > 0) {
            i(iArr, i, i2);
            i++;
            i2++;
            i3--;
        }
    }

    public final int[] k() {
        if (this.l == null) {
            this.l = new int[this.k.length / 2];
        }
        return this.l;
    }

    public final void l(E20.b.a aVar, int i, int i2, int i3, int i4) {
        boolean z;
        int i5;
        int i6;
        int[] iArr = this.d;
        int[] iArr2 = this.e;
        int[] iArr3 = this.f;
        int[] iArr4 = aVar.r;
        byte[] bArr = aVar.q;
        iArr[0] = i;
        iArr2[0] = i2;
        iArr3[0] = i3;
        boolean z2 = true;
        int i7 = 1;
        while (true) {
            int i8 = i7 - 1;
            if (i8 < 0) {
                return;
            }
            int i9 = iArr[i8];
            int i10 = iArr2[i8];
            int i11 = iArr3[i8];
            if (i10 - i9 < 20 || i11 > 10) {
                z = z2;
                if (m(aVar, i9, i10, i11, i4)) {
                    return;
                } else {
                    i7 = i8;
                }
            } else {
                int i12 = i11 + 1;
                int iO = o(bArr[iArr4[i9] + i12], bArr[iArr4[i10] + i12], bArr[iArr4[(i9 + i10) >>> 1] + i12]) & v60.C1740a.b;
                int i13 = i9;
                int i14 = i13;
                int i15 = i10;
                int i16 = i15;
                while (true) {
                    if (i14 <= i15) {
                        int i17 = iArr4[i14];
                        int i18 = (bArr[i17 + i12] & v60.C1740a.b) - iO;
                        if (i18 == 0) {
                            iArr4[i14] = iArr4[i13];
                            iArr4[i13] = i17;
                            i13++;
                            i14++;
                        } else if (i18 < 0) {
                            i14++;
                        }
                    }
                    i5 = i16;
                    while (true) {
                        if (i14 > i15) {
                            i6 = i7;
                            break;
                        }
                        int i19 = iArr4[i15];
                        i6 = i7;
                        int i20 = (bArr[i19 + i12] & v60.C1740a.b) - iO;
                        if (i20 != 0) {
                            if (i20 <= 0) {
                                break;
                            } else {
                                i15--;
                            }
                        } else {
                            iArr4[i15] = iArr4[i5];
                            iArr4[i5] = i19;
                            i5--;
                            i15--;
                        }
                        i7 = i6;
                    }
                    if (i14 > i15) {
                        break;
                    }
                    int i21 = iArr4[i14];
                    iArr4[i14] = iArr4[i15];
                    iArr4[i15] = i21;
                    i7 = i6;
                    i16 = i5;
                    i15--;
                    i14++;
                }
                if (i5 < i13) {
                    iArr[i8] = i9;
                    iArr2[i8] = i10;
                    iArr3[i8] = i12;
                    i7 = i6;
                    z = true;
                } else {
                    int i22 = i13 - i9;
                    int i23 = i14 - i13;
                    if (i22 >= i23) {
                        i22 = i23;
                    }
                    p(iArr4, i9, i14 - i22, i22);
                    int i24 = i10 - i5;
                    int i25 = i5 - i15;
                    if (i24 >= i25) {
                        i24 = i25;
                    }
                    z = true;
                    p(iArr4, i14, (i10 - i24) + 1, i24);
                    int i26 = (i14 + i9) - i13;
                    int i27 = i10 - i25;
                    iArr[i8] = i9;
                    iArr2[i8] = i26 - 1;
                    iArr3[i8] = i11;
                    iArr[i6] = i26;
                    iArr2[i6] = i27;
                    iArr3[i6] = i12;
                    int i28 = i6 + 1;
                    iArr[i28] = i27 + 1;
                    iArr2[i28] = i10;
                    iArr3[i28] = i11;
                    i7 = i6 + 2;
                }
            }
            z2 = z;
        }
    }

    public final boolean m(E20.b.a aVar, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = (i2 - i) + 1;
        if (i10 < 2) {
            return this.c && this.a > this.b;
        }
        int i11 = 0;
        while (q[i11] < i10) {
            i11++;
        }
        int[] iArr = aVar.r;
        char[] cArr = this.k;
        byte[] bArr = aVar.q;
        int i12 = i4 + 1;
        boolean z = this.c;
        int i13 = this.b;
        int i14 = this.a;
        loop1: while (true) {
            i11--;
            if (i11 < 0) {
                break;
            }
            int i15 = q[i11];
            int i16 = i + i15;
            int i17 = i16 - 1;
            while (i16 <= i2) {
                int i18 = 3;
                while (i16 <= i2) {
                    int i19 = i18 - 1;
                    if (i19 < 0) {
                        break;
                    }
                    int i20 = iArr[i16];
                    int i21 = i20 + i3;
                    int i22 = i16;
                    boolean z2 = false;
                    int i23 = 0;
                    while (true) {
                        if (z2) {
                            iArr[i22] = i23;
                            i9 = i22 - i15;
                            if (i9 <= i17) {
                                i8 = i11;
                                i6 = i15;
                                i5 = i17;
                                i7 = i19;
                                break;
                            }
                            i22 = i9;
                        } else {
                            z2 = true;
                        }
                        int i24 = iArr[i22 - i15];
                        int i25 = i24 + i3;
                        byte b = bArr[i25 + 1];
                        byte b2 = bArr[i21 + 1];
                        if (b != b2) {
                            i8 = i11;
                            i6 = i15;
                            i5 = i17;
                            i7 = i19;
                            if ((b & v60.C1740a.b) <= (b2 & v60.C1740a.b)) {
                                break;
                            }
                            i23 = i24;
                            i11 = i8;
                            i19 = i7;
                            i15 = i6;
                            i17 = i5;
                        } else {
                            byte b3 = bArr[i25 + 2];
                            byte b4 = bArr[i21 + 2];
                            if (b3 != b4) {
                                i8 = i11;
                                i6 = i15;
                                i5 = i17;
                                i7 = i19;
                                if ((b3 & v60.C1740a.b) <= (b4 & v60.C1740a.b)) {
                                    break;
                                }
                                i23 = i24;
                                i11 = i8;
                                i19 = i7;
                                i15 = i6;
                                i17 = i5;
                            } else {
                                byte b5 = bArr[i25 + 3];
                                byte b6 = bArr[i21 + 3];
                                if (b5 != b6) {
                                    i8 = i11;
                                    i6 = i15;
                                    i5 = i17;
                                    i7 = i19;
                                    if ((b5 & v60.C1740a.b) <= (b6 & v60.C1740a.b)) {
                                        break;
                                    }
                                    i23 = i24;
                                    i11 = i8;
                                    i19 = i7;
                                    i15 = i6;
                                    i17 = i5;
                                } else {
                                    byte b7 = bArr[i25 + 4];
                                    byte b8 = bArr[i21 + 4];
                                    if (b7 != b8) {
                                        i8 = i11;
                                        i6 = i15;
                                        i5 = i17;
                                        i7 = i19;
                                        if ((b7 & v60.C1740a.b) <= (b8 & v60.C1740a.b)) {
                                            break;
                                        }
                                        i23 = i24;
                                        i11 = i8;
                                        i19 = i7;
                                        i15 = i6;
                                        i17 = i5;
                                    } else {
                                        byte b9 = bArr[i25 + 5];
                                        byte b10 = bArr[i21 + 5];
                                        if (b9 != b10) {
                                            i8 = i11;
                                            i6 = i15;
                                            i5 = i17;
                                            i7 = i19;
                                            if ((b9 & v60.C1740a.b) <= (b10 & v60.C1740a.b)) {
                                                break;
                                            }
                                            i23 = i24;
                                            i11 = i8;
                                            i19 = i7;
                                            i15 = i6;
                                            i17 = i5;
                                        } else {
                                            int i26 = i25 + 6;
                                            byte b11 = bArr[i26];
                                            int i27 = i21 + 6;
                                            i8 = i11;
                                            byte b12 = bArr[i27];
                                            if (b11 != b12) {
                                                i6 = i15;
                                                i5 = i17;
                                                i7 = i19;
                                                if ((b11 & v60.C1740a.b) <= (b12 & v60.C1740a.b)) {
                                                    break;
                                                }
                                                i23 = i24;
                                                i11 = i8;
                                                i19 = i7;
                                                i15 = i6;
                                                i17 = i5;
                                            } else {
                                                int i28 = i4;
                                                while (true) {
                                                    if (i28 <= 0) {
                                                        i6 = i15;
                                                        i5 = i17;
                                                        i7 = i19;
                                                        break;
                                                    }
                                                    int i29 = i28 - 4;
                                                    int i31 = i26 + 1;
                                                    byte b13 = bArr[i31];
                                                    int i32 = i27 + 1;
                                                    i6 = i15;
                                                    byte b14 = bArr[i32];
                                                    if (b13 != b14) {
                                                        i5 = i17;
                                                        i7 = i19;
                                                        if ((b13 & v60.C1740a.b) <= (b14 & v60.C1740a.b)) {
                                                            break;
                                                        }
                                                    } else {
                                                        char c = cArr[i26];
                                                        char c2 = cArr[i27];
                                                        if (c != c2) {
                                                            i5 = i17;
                                                            i7 = i19;
                                                            if (c <= c2) {
                                                                break;
                                                            }
                                                        } else {
                                                            int i33 = i26 + 2;
                                                            byte b15 = bArr[i33];
                                                            int i34 = i27 + 2;
                                                            i5 = i17;
                                                            byte b16 = bArr[i34];
                                                            if (b15 != b16) {
                                                                i7 = i19;
                                                                if ((b15 & v60.C1740a.b) <= (b16 & v60.C1740a.b)) {
                                                                    break;
                                                                }
                                                            } else {
                                                                char c3 = cArr[i31];
                                                                char c4 = cArr[i32];
                                                                if (c3 != c4) {
                                                                    i7 = i19;
                                                                    if (c3 <= c4) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    int i35 = i26 + 3;
                                                                    byte b17 = bArr[i35];
                                                                    int i36 = i27 + 3;
                                                                    i7 = i19;
                                                                    byte b18 = bArr[i36];
                                                                    if (b17 != b18) {
                                                                        if ((b17 & v60.C1740a.b) <= (b18 & v60.C1740a.b)) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        char c5 = cArr[i33];
                                                                        char c6 = cArr[i34];
                                                                        if (c5 != c6) {
                                                                            if (c5 <= c6) {
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            int i37 = i26 + 4;
                                                                            byte b19 = bArr[i37];
                                                                            i27 += 4;
                                                                            byte b20 = bArr[i27];
                                                                            if (b19 != b20) {
                                                                                if ((b19 & v60.C1740a.b) <= (b20 & v60.C1740a.b)) {
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                char c7 = cArr[i35];
                                                                                char c8 = cArr[i36];
                                                                                if (c7 != c8) {
                                                                                    if (c7 <= c8) {
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    if (i37 >= i12) {
                                                                                        i37 -= i12;
                                                                                    }
                                                                                    i26 = i37;
                                                                                    if (i27 >= i12) {
                                                                                        i27 -= i12;
                                                                                    }
                                                                                    i14++;
                                                                                    i28 = i29;
                                                                                    i19 = i7;
                                                                                    i15 = i6;
                                                                                    i17 = i5;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                i23 = i24;
                                                i11 = i8;
                                                i19 = i7;
                                                i15 = i6;
                                                i17 = i5;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i9 = i22;
                    iArr[i9] = i20;
                    i16++;
                    i11 = i8;
                    i18 = i7;
                    i15 = i6;
                    i17 = i5;
                }
                int i38 = i11;
                int i39 = i15;
                int i41 = i17;
                if (z && i16 <= i2 && i14 > i13) {
                    break loop1;
                }
                i11 = i38;
                i15 = i39;
                i17 = i41;
            }
        }
        this.a = i14;
        return z && i14 > i13;
    }

    public final void n(E20.b.a aVar, int i) {
        int i2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        int i6;
        int[] iArr2 = this.g;
        int[] iArr3 = this.h;
        boolean[] zArr = this.i;
        int[] iArr4 = this.j;
        byte[] bArr = aVar.q;
        int[] iArr5 = aVar.r;
        char[] cArr = this.k;
        int i7 = this.b;
        boolean z = this.c;
        int i8 = 65537;
        while (true) {
            i8--;
            if (i8 < 0) {
                break;
            } else {
                iArr4[i8] = 0;
            }
        }
        for (int i9 = 0; i9 < 20; i9++) {
            bArr[i + i9 + 2] = bArr[(i9 % (i + 1)) + 1];
        }
        int i10 = i + 21;
        while (true) {
            i10--;
            if (i10 < 0) {
                break;
            } else {
                cArr[i10] = 0;
            }
        }
        int i11 = i + 1;
        byte b = bArr[i11];
        bArr[0] = b;
        int i12 = 255;
        int i13 = b & v60.C1740a.b;
        int i14 = 0;
        while (i14 <= i) {
            i14++;
            int i15 = bArr[i14] & v60.C1740a.b;
            int i16 = (i13 << 8) + i15;
            iArr4[i16] = iArr4[i16] + 1;
            i13 = i15;
        }
        for (int i17 = 1; i17 <= 65536; i17++) {
            iArr4[i17] = iArr4[i17] + iArr4[i17 - 1];
        }
        boolean z2 = true;
        int i18 = bArr[1] & v60.C1740a.b;
        int i19 = 0;
        while (i19 < i) {
            int i20 = bArr[i19 + 2] & v60.C1740a.b;
            int i21 = (i18 << 8) + i20;
            int i22 = iArr4[i21] - 1;
            iArr4[i21] = i22;
            iArr5[i22] = i19;
            i19++;
            i18 = i20;
            z2 = true;
        }
        int i23 = ((bArr[i11] & v60.C1740a.b) << 8) + (bArr[z2 ? 1 : 0] & v60.C1740a.b);
        int i24 = iArr4[i23] - 1;
        iArr4[i23] = i24;
        iArr5[i24] = i;
        int i25 = 256;
        while (true) {
            i25--;
            if (i25 < 0) {
                break;
            }
            zArr[i25] = false;
            iArr2[i25] = i25;
        }
        int i26 = 364;
        while (i26 != 1) {
            i26 /= 3;
            int i27 = i26;
            while (i27 <= i12) {
                int i28 = iArr2[i27];
                int i29 = iArr4[(i28 + 1) << 8] - iArr4[i28 << 8];
                int i31 = i26 - 1;
                int i32 = iArr2[i27 - i26];
                int i33 = i27;
                while (true) {
                    i6 = i7;
                    if (iArr4[(i32 + 1) << 8] - iArr4[i32 << 8] <= i29) {
                        break;
                    }
                    iArr2[i33] = i32;
                    int i34 = i33 - i26;
                    if (i34 <= i31) {
                        i33 = i34;
                        break;
                    } else {
                        i32 = iArr2[i34 - i26];
                        i33 = i34;
                        i7 = i6;
                    }
                }
                iArr2[i33] = i28;
                i27++;
                i7 = i6;
                i12 = 255;
            }
        }
        int i35 = i7;
        int i36 = 0;
        while (i36 <= i12) {
            int i37 = iArr2[i36];
            int i38 = 0;
            while (i38 <= i12) {
                int i39 = (i37 << 8) + i38;
                int i41 = iArr4[i39];
                if ((i41 & 2097152) != 2097152) {
                    int i42 = i41 & v;
                    int i43 = (iArr4[i39 + 1] & v) - 1;
                    if (i43 > i42) {
                        i5 = 2097152;
                        i2 = i38;
                        i3 = i35;
                        iArr = iArr2;
                        i4 = i36;
                        l(aVar, i42, i43, 2, i);
                        if (z && this.a > i3) {
                            return;
                        }
                    } else {
                        i5 = 2097152;
                        i2 = i38;
                        i3 = i35;
                        iArr = iArr2;
                        i4 = i36;
                    }
                    iArr4[i39] = i41 | i5;
                } else {
                    i2 = i38;
                    i3 = i35;
                    iArr = iArr2;
                    i4 = i36;
                }
                i38 = i2 + 1;
                i36 = i4;
                iArr2 = iArr;
                i12 = 255;
                i35 = i3;
            }
            int i44 = i35;
            int[] iArr6 = iArr2;
            int i45 = i36;
            int i46 = 0;
            for (int i47 = i12; i46 <= i47; i47 = 255) {
                iArr3[i46] = iArr4[(i46 << 8) + i37] & v;
                i46++;
            }
            int i48 = i37 << 8;
            int i49 = iArr4[i48] & v;
            int i51 = (i37 + 1) << 8;
            int i52 = iArr4[i51] & v;
            while (i49 < i52) {
                int i53 = iArr5[i49];
                int i54 = i52;
                int i55 = bArr[i53] & 255;
                if (!zArr[i55]) {
                    iArr5[iArr3[i55]] = i53 == 0 ? i : i53 - 1;
                    iArr3[i55] = iArr3[i55] + 1;
                }
                i49++;
                i52 = i54;
            }
            int i56 = 256;
            while (true) {
                i56--;
                if (i56 < 0) {
                    break;
                }
                int i57 = (i56 << 8) + i37;
                iArr4[i57] = iArr4[i57] | 2097152;
            }
            zArr[i37] = true;
            if (i45 < 255) {
                int i58 = iArr4[i48] & v;
                int i59 = ((-2097153) & iArr4[i51]) - i58;
                int i61 = 0;
                while ((i59 >> i61) > 65534) {
                    i61++;
                }
                int i62 = 0;
                while (i62 < i59) {
                    int i63 = iArr5[i58 + i62];
                    char c = (char) (i62 >> i61);
                    cArr[i63] = c;
                    int i64 = i58;
                    if (i63 < 20) {
                        cArr[i63 + i + 1] = c;
                    }
                    i62++;
                    i58 = i64;
                }
            }
            i36 = i45 + 1;
            iArr2 = iArr6;
            i12 = 255;
            i35 = i44;
        }
    }
}
