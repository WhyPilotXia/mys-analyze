package A40;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e {
    public static final int a = 8;
    public static final int b = 16;
    public static final int c = 256;
    public static final int d = 704;
    public static final int e = 26;
    public static final int f = 6;
    public static final int g = 2;
    public static final int h = 8;
    public static final int i = 255;
    public static final int j = 18;
    public static final int l = 16;
    public static final int[] k = {1, 2, 3, 4, 0, 5, 17, 6, 16, 7, 8, 9, 10, 11, 12, 13, 14, 15};
    public static final int[] m = {3, 2, 1, 0, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 2, 2};
    public static final int[] n = {0, 0, 0, 0, -1, 1, -2, 2, -3, 3, -1, 1, -2, 2, -3, 3};
    public static final int[] o = {131072, 131076, 131075, 196610, 131072, 131076, 131075, 262145, 131072, 131076, 131075, 196610, 131072, 131076, 131075, 262149};

    public static void a(A40.l lVar) throws java.io.IOException {
        A40.a aVar = lVar.c;
        byte[] bArr = lVar.d;
        int i2 = lVar.g;
        if (i2 <= 0) {
            A40.a.k(aVar);
            lVar.a = 1;
            return;
        }
        int iMin = java.lang.Math.min(lVar.Q - lVar.r, i2);
        A40.a.c(aVar, bArr, lVar.r, iMin);
        lVar.g -= iMin;
        int i3 = lVar.r + iMin;
        lVar.r = i3;
        int i4 = lVar.Q;
        if (i3 != i4) {
            A40.a.k(aVar);
            lVar.a = 1;
        } else {
            lVar.b = 5;
            lVar.Y = i4;
            lVar.X = 0;
            lVar.a = 12;
        }
    }

    public static void b(A40.l lVar, int i2) {
        A40.a aVar = lVar.c;
        int[] iArr = lVar.p;
        int i3 = i2 * 2;
        A40.a.d(aVar);
        int[] iArr2 = lVar.e;
        int i4 = i2 * A40.g.a;
        int iR = r(iArr2, i4, aVar);
        lVar.n[i2] = m(lVar.f, i4, aVar);
        int i5 = iR == 1 ? iArr[i3 + 1] + 1 : iR == 0 ? iArr[i3] : iR - 2;
        int i6 = lVar.o[i2];
        if (i5 >= i6) {
            i5 -= i6;
        }
        int i7 = i3 + 1;
        iArr[i3] = iArr[i7];
        iArr[i7] = i5;
    }

    public static void c(A40.l lVar) {
        b(lVar, 1);
        lVar.F = lVar.l.c[lVar.p[3]];
    }

    public static int d(int i2, byte[] bArr, A40.a aVar) throws java.io.IOException {
        A40.a.j(aVar);
        int iH = h(aVar) + 1;
        if (iH == 1) {
            A40.n.a(bArr, 0, i2);
            return iH;
        }
        int i3 = A40.a.i(aVar, 1) == 1 ? A40.a.i(aVar, 4) + 1 : 0;
        int[] iArr = new int[A40.g.a];
        n(iH + i3, iArr, 0, aVar);
        int i4 = 0;
        while (i4 < i2) {
            A40.a.j(aVar);
            A40.a.d(aVar);
            int iR = r(iArr, 0, aVar);
            if (iR == 0) {
                bArr[i4] = 0;
            } else if (iR <= i3) {
                for (int i5 = (1 << iR) + A40.a.i(aVar, iR); i5 != 0; i5--) {
                    if (i4 >= i2) {
                        throw new A40.c("Corrupted context map");
                    }
                    bArr[i4] = 0;
                    i4++;
                }
            } else {
                bArr[i4] = (byte) (iR - i3);
            }
            i4++;
        }
        if (A40.a.i(aVar, 1) == 1) {
            j(bArr, i2);
        }
        return iH;
    }

    public static void e(A40.l lVar) {
        b(lVar, 2);
        lVar.C = lVar.p[5] << 2;
    }

    public static void f(A40.l lVar) {
        b(lVar, 0);
        int i2 = lVar.p[1];
        int i3 = i2 << 6;
        lVar.B = i3;
        int i4 = lVar.A[i3] & v60.C1740a.b;
        lVar.v = i4;
        lVar.w = lVar.k.c[i4];
        byte b2 = lVar.z[i2];
        int[] iArr = A40.d.b;
        lVar.D = iArr[b2];
        lVar.E = iArr[b2 + 1];
    }

    public static void g(A40.a aVar, A40.l lVar) {
        boolean z = A40.a.i(aVar, 1) == 1;
        lVar.h = z;
        lVar.g = 0;
        lVar.i = false;
        lVar.j = false;
        if (!z || A40.a.i(aVar, 1) == 0) {
            int i2 = A40.a.i(aVar, 2) + 4;
            if (i2 == 7) {
                lVar.j = true;
                if (A40.a.i(aVar, 1) != 0) {
                    throw new A40.c("Corrupted reserved bit");
                }
                int i3 = A40.a.i(aVar, 2);
                if (i3 == 0) {
                    return;
                }
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = A40.a.i(aVar, 8);
                    if (i5 == 0 && i4 + 1 == i3 && i3 > 1) {
                        throw new A40.c("Exuberant nibble");
                    }
                    lVar.g = (i5 << (i4 * 8)) | lVar.g;
                }
            } else {
                for (int i6 = 0; i6 < i2; i6++) {
                    int i7 = A40.a.i(aVar, 4);
                    if (i7 == 0 && i6 + 1 == i2 && i2 > 4) {
                        throw new A40.c("Exuberant nibble");
                    }
                    lVar.g = (i7 << (i6 * 4)) | lVar.g;
                }
            }
            lVar.g++;
            if (lVar.h) {
                return;
            }
            lVar.i = A40.a.i(aVar, 1) == 1;
        }
    }

    public static int h(A40.a aVar) {
        if (A40.a.i(aVar, 1) == 0) {
            return 0;
        }
        int i2 = A40.a.i(aVar, 3);
        if (i2 == 0) {
            return 1;
        }
        return A40.a.i(aVar, i2) + (1 << i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a6, code lost:
    
        throw new A40.c("Invalid backward reference");
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0307 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0013 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0013 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02d6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013b A[LOOP:2: B:48:0x013b->B:191:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void i(A40.l lVar) throws java.io.IOException {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = lVar.a;
        if (i8 == 0) {
            throw new java.lang.IllegalStateException("Can't decompress until initialized");
        }
        if (i8 == 11) {
            throw new java.lang.IllegalStateException("Can't decompress after close");
        }
        A40.a aVar = lVar.c;
        int i9 = lVar.Q - 1;
        byte[] bArr = lVar.d;
        while (true) {
            int i10 = lVar.a;
            if (i10 == 10) {
                if (i10 == 10) {
                    if (lVar.g < 0) {
                        throw new A40.c("Invalid metablock length");
                    }
                    A40.a.g(aVar);
                    A40.a.a(lVar.c, true);
                    return;
                }
                return;
            }
            if (i10 != 12) {
                int i11 = 0;
                switch (i10) {
                    case 1:
                        if (lVar.g < 0) {
                            throw new A40.c("Invalid metablock length");
                        }
                        q(lVar);
                        i9 = lVar.Q - 1;
                        bArr = lVar.d;
                        break;
                    case 2:
                        p(lVar);
                        lVar.a = 3;
                        if (lVar.g > 0) {
                            lVar.a = 1;
                            break;
                        } else {
                            A40.a.j(aVar);
                            if (lVar.n[1] == 0) {
                                c(lVar);
                            }
                            int[] iArr = lVar.n;
                            iArr[1] = iArr[1] - 1;
                            A40.a.d(aVar);
                            int iR = r(lVar.l.b, lVar.F, aVar);
                            int i12 = iR >>> 6;
                            lVar.G = 0;
                            if (i12 >= 2) {
                                i12 -= 2;
                                lVar.G = -1;
                            }
                            int i13 = A40.j.g[i12] + ((iR >>> 3) & 7);
                            int i14 = A40.j.h[i12] + (iR & 7);
                            lVar.y = A40.j.c[i13] + A40.a.i(aVar, A40.j.d[i13]);
                            lVar.M = A40.j.e[i14] + A40.a.i(aVar, A40.j.f[i14]);
                            lVar.x = 0;
                            lVar.a = 6;
                            if (lVar.u) {
                                int i15 = lVar.r;
                                int i16 = bArr[(i15 - 1) & i9] & v60.C1740a.b;
                                int i17 = bArr[(i15 - 2) & i9] & v60.C1740a.b;
                                while (true) {
                                    if (lVar.x < lVar.y) {
                                        A40.a.j(aVar);
                                        if (lVar.n[0] == 0) {
                                            f(lVar);
                                        }
                                        byte[] bArr2 = lVar.A;
                                        int i18 = lVar.B;
                                        int[] iArr2 = A40.d.a;
                                        int i19 = bArr2[i18 + (iArr2[lVar.E + i17] | iArr2[lVar.D + i16])] & v60.C1740a.b;
                                        int[] iArr3 = lVar.n;
                                        iArr3[0] = iArr3[0] - 1;
                                        A40.a.d(aVar);
                                        A40.h hVar = lVar.k;
                                        int iR2 = r(hVar.b, hVar.c[i19], aVar);
                                        int i20 = lVar.r;
                                        bArr[i20] = (byte) iR2;
                                        lVar.x++;
                                        lVar.r = i20 + 1;
                                        if (i20 == i9) {
                                            lVar.b = 6;
                                            lVar.Y = lVar.Q;
                                            lVar.X = 0;
                                            lVar.a = 12;
                                        } else {
                                            int i21 = i16;
                                            i16 = iR2;
                                            i17 = i21;
                                        }
                                    }
                                }
                            } else {
                                while (true) {
                                    if (lVar.x < lVar.y) {
                                        A40.a.j(aVar);
                                        if (lVar.n[0] == 0) {
                                            f(lVar);
                                        }
                                        int[] iArr4 = lVar.n;
                                        iArr4[0] = iArr4[0] - 1;
                                        A40.a.d(aVar);
                                        bArr[lVar.r] = (byte) r(lVar.k.b, lVar.w, aVar);
                                        lVar.x++;
                                        int i22 = lVar.r;
                                        lVar.r = i22 + 1;
                                        if (i22 == i9) {
                                            lVar.b = 6;
                                            lVar.Y = lVar.Q;
                                            lVar.X = 0;
                                            lVar.a = 12;
                                        }
                                    }
                                }
                            }
                            if (lVar.a == 6) {
                                continue;
                            } else {
                                int i23 = lVar.g - lVar.y;
                                lVar.g = i23;
                                if (i23 <= 0) {
                                    lVar.a = 3;
                                    break;
                                } else {
                                    if (lVar.G < 0) {
                                        A40.a.j(aVar);
                                        if (lVar.n[2] == 0) {
                                            e(lVar);
                                        }
                                        int[] iArr5 = lVar.n;
                                        iArr5[2] = iArr5[2] - 1;
                                        A40.a.d(aVar);
                                        A40.h hVar2 = lVar.m;
                                        int[] iArr6 = hVar2.b;
                                        int[] iArr7 = hVar2.c;
                                        byte[] bArr3 = lVar.H;
                                        int i24 = lVar.C;
                                        int i25 = lVar.M;
                                        int iR3 = r(iArr6, iArr7[bArr3[i24 + (i25 > 4 ? 3 : i25 - 2)] & v60.C1740a.b], aVar);
                                        lVar.G = iR3;
                                        int i26 = lVar.I;
                                        if (iR3 >= i26) {
                                            int i27 = iR3 - i26;
                                            int i28 = lVar.J & i27;
                                            int i29 = i27 >>> lVar.K;
                                            lVar.G = i29;
                                            int i31 = (i29 >>> 1) + 1;
                                            lVar.G = i26 + i28 + ((((((i29 & 1) + 2) << i31) - 4) + A40.a.i(aVar, i31)) << lVar.K);
                                        }
                                    }
                                    int iT = t(lVar.G, lVar.q, lVar.t);
                                    lVar.L = iT;
                                    if (iT < 0) {
                                        throw new A40.c("Negative distance");
                                    }
                                    int i32 = lVar.s;
                                    int i33 = lVar.O;
                                    if (i32 == i33 || (i7 = lVar.r) >= i33) {
                                        lVar.s = i33;
                                    } else {
                                        lVar.s = i7;
                                    }
                                    lVar.N = lVar.r;
                                    if (iT > lVar.s) {
                                        lVar.a = 9;
                                        break;
                                    } else {
                                        if (lVar.G > 0) {
                                            int[] iArr8 = lVar.q;
                                            int i34 = lVar.t;
                                            iArr8[i34 & 3] = iT;
                                            lVar.t = i34 + 1;
                                        }
                                        if (lVar.M > lVar.g) {
                                            throw new A40.c("Invalid backward reference");
                                        }
                                        lVar.x = 0;
                                        lVar.a = 7;
                                        int i35 = lVar.r;
                                        i2 = (i35 - lVar.L) & i9;
                                        i3 = lVar.M - lVar.x;
                                        if (i2 + i3 < i9 || i35 + i3 >= i9) {
                                            do {
                                                i4 = lVar.x;
                                                if (i4 >= lVar.M) {
                                                    i5 = lVar.r;
                                                    bArr[i5] = bArr[(i5 - lVar.L) & i9];
                                                    lVar.g--;
                                                    lVar.x = i4 + 1;
                                                    lVar.r = i5 + 1;
                                                }
                                            } while (i5 != i9);
                                            i6 = 7;
                                            lVar.b = 7;
                                            lVar.Y = lVar.Q;
                                            lVar.X = 0;
                                            lVar.a = 12;
                                            if (lVar.a != i6) {
                                                break;
                                            } else {
                                                lVar.a = 3;
                                                break;
                                            }
                                        } else {
                                            while (i11 < i3) {
                                                bArr[i35] = bArr[i2];
                                                i11++;
                                                i35++;
                                                i2++;
                                            }
                                            lVar.x += i3;
                                            lVar.g -= i3;
                                            lVar.r += i3;
                                        }
                                        i6 = 7;
                                        if (lVar.a != i6) {
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    case 3:
                        if (lVar.g > 0) {
                        }
                        break;
                    case 4:
                        while (lVar.g > 0) {
                            A40.a.j(aVar);
                            A40.a.i(aVar, 8);
                            lVar.g--;
                        }
                        lVar.a = 1;
                        break;
                    case 5:
                        a(lVar);
                        break;
                    case 6:
                        if (lVar.u) {
                        }
                        if (lVar.a == 6) {
                        }
                        break;
                    case 7:
                        int i352 = lVar.r;
                        i2 = (i352 - lVar.L) & i9;
                        i3 = lVar.M - lVar.x;
                        if (i2 + i3 < i9) {
                            do {
                                i4 = lVar.x;
                                if (i4 >= lVar.M) {
                                }
                            } while (i5 != i9);
                            i6 = 7;
                            lVar.b = 7;
                            lVar.Y = lVar.Q;
                            lVar.X = 0;
                            lVar.a = 12;
                            if (lVar.a != i6) {
                            }
                            break;
                        }
                        break;
                    case 8:
                        int i36 = lVar.Q;
                        java.lang.System.arraycopy(bArr, i36, bArr, 0, lVar.N - i36);
                        lVar.a = 3;
                        break;
                    case 9:
                        int i37 = lVar.M;
                        if (i37 < 4 || i37 > 24) {
                            break;
                        } else {
                            int i38 = A40.f.a[i37];
                            int i39 = (lVar.L - lVar.s) - 1;
                            int i41 = A40.f.b[i37];
                            int i42 = ((1 << i41) - 1) & i39;
                            int i43 = i39 >>> i41;
                            int i44 = i38 + (i42 * i37);
                            A40.m[] mVarArr = A40.m.d;
                            if (i43 >= mVarArr.length) {
                                throw new A40.c("Invalid backward reference");
                            }
                            int iB = A40.m.b(bArr, lVar.N, A40.f.a(), i44, lVar.M, mVarArr[i43]);
                            int i45 = lVar.N + iB;
                            lVar.N = i45;
                            lVar.r += iB;
                            lVar.g -= iB;
                            int i46 = lVar.Q;
                            if (i45 < i46) {
                                lVar.a = 3;
                                break;
                            } else {
                                lVar.b = 8;
                                lVar.Y = i46;
                                lVar.X = 0;
                                lVar.a = 12;
                                break;
                            }
                        }
                        break;
                    default:
                        throw new A40.c("Unexpected state " + lVar.a);
                }
            } else {
                if (!u(lVar)) {
                    return;
                }
                int i47 = lVar.r;
                int i48 = lVar.O;
                if (i47 >= i48) {
                    lVar.s = i48;
                }
                lVar.r = i47 & i9;
                lVar.a = lVar.b;
            }
        }
    }

    public static void j(byte[] bArr, int i2) {
        int[] iArr = new int[256];
        for (int i3 = 0; i3 < 256; i3++) {
            iArr[i3] = i3;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = bArr[i4] & v60.C1740a.b;
            bArr[i4] = (byte) iArr[i5];
            if (i5 != 0) {
                l(iArr, i5);
            }
        }
    }

    public static void k(A40.l lVar) {
        int i2;
        int i3 = lVar.P;
        long j2 = i3;
        long j3 = lVar.R;
        if (j2 > j3) {
            while (true) {
                int i4 = i3 >> 1;
                if (i4 <= ((int) j3) + lVar.S.length) {
                    break;
                } else {
                    i3 = i4;
                }
            }
            if (!lVar.h && i3 < 16384 && lVar.P >= 16384) {
                i3 = 16384;
            }
        }
        int i5 = lVar.Q;
        if (i3 <= i5) {
            return;
        }
        byte[] bArr = new byte[i3 + 37];
        byte[] bArr2 = lVar.d;
        if (bArr2 != null) {
            java.lang.System.arraycopy(bArr2, 0, bArr, 0, i5);
        } else {
            byte[] bArr3 = lVar.S;
            if (bArr3.length != 0) {
                int length = bArr3.length;
                int i6 = lVar.O;
                if (length > i6) {
                    i2 = length - i6;
                } else {
                    i6 = length;
                    i2 = 0;
                }
                java.lang.System.arraycopy(bArr3, i2, bArr, 0, i6);
                lVar.r = i6;
                lVar.T = i6;
            }
        }
        lVar.d = bArr;
        lVar.Q = i3;
    }

    public static void l(int[] iArr, int i2) {
        int i3 = iArr[i2];
        while (i2 > 0) {
            iArr[i2] = iArr[i2 - 1];
            i2--;
        }
        iArr[0] = i3;
    }

    public static int m(int[] iArr, int i2, A40.a aVar) {
        A40.a.d(aVar);
        int iR = r(iArr, i2, aVar);
        return A40.j.a[iR] + A40.a.i(aVar, A40.j.b[iR]);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void n(int i2, int[] iArr, int i3, A40.a aVar) throws java.io.IOException {
        int i4;
        int i5;
        int i6;
        A40.a.j(aVar);
        int[] iArr2 = new int[i2];
        int i7 = A40.a.i(aVar, 2);
        boolean z = true;
        if (i7 == 1) {
            int i8 = i2 - 1;
            int[] iArr3 = new int[4];
            int i9 = A40.a.i(aVar, 2) + 1;
            int i10 = 0;
            while (i8 != 0) {
                i8 >>= 1;
                i10++;
            }
            for (int i11 = 0; i11 < i9; i11++) {
                int i12 = A40.a.i(aVar, i10) % i2;
                iArr3[i11] = i12;
                iArr2[i12] = 2;
            }
            iArr2[iArr3[0]] = 1;
            if (i9 != 1) {
                if (i9 == 2) {
                    int i13 = iArr3[0];
                    int i14 = iArr3[1];
                    z = i13 != i14;
                    iArr2[i14] = 1;
                } else if (i9 != 3) {
                    int i15 = iArr3[0];
                    int i16 = iArr3[1];
                    boolean z2 = (i15 == i16 || i15 == (i5 = iArr3[2]) || i15 == (i6 = iArr3[3]) || i16 == i5 || i16 == i6 || i5 == i6) ? false : true;
                    if (A40.a.i(aVar, 1) == 1) {
                        iArr2[iArr3[2]] = 3;
                        iArr2[iArr3[3]] = 3;
                    } else {
                        iArr2[iArr3[0]] = 2;
                    }
                    z = z2;
                } else {
                    int i17 = iArr3[0];
                    int i18 = iArr3[1];
                    if (i17 != i18 && i17 != (i4 = iArr3[2]) && i18 != i4) {
                        z = true;
                    }
                }
            }
            if (z) {
                throw new A40.c("Can't readHuffmanCode");
            }
            A40.g.a(iArr, i3, 8, iArr2, i2);
            return;
        }
        int[] iArr4 = new int[18];
        int i19 = 0;
        int i20 = 32;
        while (i7 < 18 && i20 > 0) {
            int i21 = k[i7];
            A40.a.d(aVar);
            long j2 = aVar.f;
            int i22 = aVar.g;
            int i23 = o[((int) (j2 >>> i22)) & 15];
            aVar.g = i22 + (i23 >> 16);
            int i24 = i23 & 65535;
            iArr4[i21] = i24;
            if (i24 != 0) {
                i20 -= 32 >> i24;
                i19++;
            }
            i7++;
        }
        z = i19 == 1 || i20 == 0;
        o(iArr4, i2, iArr2, aVar);
        z = z;
        if (z) {
        }
    }

    public static void o(int[] iArr, int i2, int[] iArr2, A40.a aVar) throws java.io.IOException {
        int[] iArr3 = new int[32];
        A40.g.a(iArr3, 0, 5, iArr, 18);
        int i3 = 8;
        int i4 = 32768;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < i2 && i4 > 0) {
            A40.a.j(aVar);
            A40.a.d(aVar);
            long j2 = aVar.f;
            int i8 = aVar.g;
            int i9 = iArr3[((int) (j2 >>> i8)) & 31];
            aVar.g = i8 + (i9 >> 16);
            int i10 = i9 & 65535;
            if (i10 < 16) {
                int i11 = i5 + 1;
                iArr2[i5] = i10;
                if (i10 != 0) {
                    i4 -= 32768 >> i10;
                    i5 = i11;
                    i3 = i10;
                } else {
                    i5 = i11;
                }
                i7 = 0;
            } else {
                int i12 = i10 - 14;
                int i13 = i10 == 16 ? i3 : 0;
                if (i6 != i13) {
                    i7 = 0;
                    i6 = i13;
                }
                int i14 = (i7 > 0 ? (i7 - 2) << i12 : i7) + A40.a.i(aVar, i12) + 3;
                int i15 = i14 - i7;
                if (i5 + i15 > i2) {
                    throw new A40.c("symbol + repeatDelta > numSymbols");
                }
                int i16 = 0;
                while (i16 < i15) {
                    iArr2[i5] = i6;
                    i16++;
                    i5++;
                }
                if (i6 != 0) {
                    i4 -= i15 << (15 - i6);
                }
                i7 = i14;
            }
        }
        if (i4 != 0) {
            throw new A40.c("Unused space");
        }
        A40.n.b(iArr2, i5, i2 - i5);
    }

    public static void p(A40.l lVar) throws java.io.IOException {
        int i2;
        int[] iArr;
        A40.a aVar = lVar.c;
        for (int i3 = 0; i3 < 3; i3++) {
            lVar.o[i3] = h(aVar) + 1;
            lVar.n[i3] = 268435456;
            int i4 = lVar.o[i3];
            if (i4 > 1) {
                int[] iArr2 = lVar.e;
                int i5 = i3 * A40.g.a;
                n(i4 + 2, iArr2, i5, aVar);
                n(26, lVar.f, i5, aVar);
                lVar.n[i3] = m(lVar.f, i5, aVar);
            }
        }
        A40.a.j(aVar);
        lVar.K = A40.a.i(aVar, 2);
        int i6 = A40.a.i(aVar, 4);
        int i7 = lVar.K;
        int i8 = (i6 << i7) + 16;
        lVar.I = i8;
        lVar.J = (1 << i7) - 1;
        int i9 = i8 + (48 << i7);
        lVar.z = new byte[lVar.o[0]];
        int i10 = 0;
        while (true) {
            i2 = lVar.o[0];
            if (i10 >= i2) {
                break;
            }
            int iMin = java.lang.Math.min(i10 + 96, i2);
            while (i10 < iMin) {
                lVar.z[i10] = (byte) (A40.a.i(aVar, 2) << 1);
                i10++;
            }
            A40.a.j(aVar);
        }
        byte[] bArr = new byte[i2 << 6];
        lVar.A = bArr;
        int iD = d(i2 << 6, bArr, aVar);
        lVar.u = true;
        int i11 = 0;
        while (true) {
            iArr = lVar.o;
            if (i11 >= (iArr[0] << 6)) {
                break;
            }
            if (lVar.A[i11] != (i11 >> 6)) {
                lVar.u = false;
                break;
            }
            i11++;
        }
        int i12 = iArr[2];
        byte[] bArr2 = new byte[i12 << 2];
        lVar.H = bArr2;
        int iD2 = d(i12 << 2, bArr2, aVar);
        A40.h.b(lVar.k, 256, iD);
        A40.h.b(lVar.l, 704, lVar.o[1]);
        A40.h.b(lVar.m, i9, iD2);
        A40.h.a(lVar.k, aVar);
        A40.h.a(lVar.l, aVar);
        A40.h.a(lVar.m, aVar);
        lVar.B = 0;
        lVar.C = 0;
        int[] iArr3 = A40.d.b;
        byte b2 = lVar.z[0];
        lVar.D = iArr3[b2];
        lVar.E = iArr3[b2 + 1];
        lVar.v = 0;
        lVar.w = lVar.k.c[0];
        lVar.F = lVar.l.c[0];
        int[] iArr4 = lVar.p;
        iArr4[4] = 1;
        iArr4[2] = 1;
        iArr4[0] = 1;
        iArr4[5] = 0;
        iArr4[3] = 0;
        iArr4[1] = 0;
    }

    public static void q(A40.l lVar) throws java.io.IOException {
        A40.a aVar = lVar.c;
        if (lVar.h) {
            lVar.b = 10;
            lVar.Y = lVar.r;
            lVar.X = 0;
            lVar.a = 12;
            return;
        }
        A40.h hVar = lVar.k;
        hVar.b = null;
        hVar.c = null;
        A40.h hVar2 = lVar.l;
        hVar2.b = null;
        hVar2.c = null;
        A40.h hVar3 = lVar.m;
        hVar3.b = null;
        hVar3.c = null;
        A40.a.j(aVar);
        g(aVar, lVar);
        if (lVar.g != 0 || lVar.j) {
            if (lVar.i || lVar.j) {
                A40.a.g(aVar);
                lVar.a = lVar.j ? 4 : 5;
            } else {
                lVar.a = 2;
            }
            if (lVar.j) {
                return;
            }
            lVar.R += lVar.g;
            if (lVar.Q < lVar.P) {
                k(lVar);
            }
        }
    }

    public static int r(int[] iArr, int i2, A40.a aVar) {
        long j2 = aVar.f;
        int i3 = aVar.g;
        int i4 = (int) (j2 >>> i3);
        int i5 = i2 + (i4 & 255);
        int i6 = iArr[i5];
        int i7 = i6 >> 16;
        int i8 = i6 & 65535;
        if (i7 <= 8) {
            aVar.g = i3 + i7;
            return i8;
        }
        int i9 = iArr[i5 + i8 + ((i4 & ((1 << i7) - 1)) >>> 8)];
        aVar.g = i3 + (i9 >> 16) + 8;
        return i9 & 65535;
    }

    public static void s(A40.l lVar, byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        lVar.S = bArr;
    }

    public static int t(int i2, int[] iArr, int i3) {
        return i2 < 16 ? iArr[(i3 + m[i2]) & 3] + n[i2] : i2 - 15;
    }

    public static boolean u(A40.l lVar) {
        int i2 = lVar.T;
        if (i2 != 0) {
            lVar.X += i2;
            lVar.T = 0;
        }
        int iMin = java.lang.Math.min(lVar.V - lVar.W, lVar.Y - lVar.X);
        if (iMin != 0) {
            java.lang.System.arraycopy(lVar.d, lVar.X, lVar.Z, lVar.U + lVar.W, iMin);
            lVar.W += iMin;
            lVar.X += iMin;
        }
        return lVar.W < lVar.V;
    }
}
