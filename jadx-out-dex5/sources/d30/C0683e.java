package d30;

/* renamed from: d30.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0683e {
    public static final d30.C0681c<java.lang.Integer> a = new d30.C0681c<>();
    public static final d30.C0681c<java.lang.Integer> b = new d30.C0681c<>();
    public static final d30.C0681c<d30.C0684f.a> c = new d30.C0681c<>();
    public static final int d = 0;
    public static final int e = 1;

    static {
        try {
            for (d30.C0684f.a aVar : d30.C0684f.a) {
                a.c(aVar.a, aVar.b);
            }
            for (d30.C0684f.a aVar2 : d30.C0684f.c) {
                a.c(aVar2.a, aVar2.b);
            }
            for (d30.C0684f.a aVar3 : d30.C0684f.b) {
                b.c(aVar3.a, aVar3.b);
            }
            for (d30.C0684f.a aVar4 : d30.C0684f.d) {
                b.c(aVar4.a, aVar4.b);
            }
            for (d30.C0684f.a aVar5 : d30.C0684f.e) {
                a.c(aVar5.a, aVar5.b);
                b.c(aVar5.a, aVar5.b);
            }
            d30.C0681c<d30.C0684f.a> c0681c = c;
            d30.C0684f.a aVar6 = d30.C0684f.f;
            c0681c.c(aVar6.a, aVar6);
            d30.C0684f.a aVar7 = d30.C0684f.g;
            c0681c.c(aVar7.a, aVar7);
            d30.C0684f.a aVar8 = d30.C0684f.h;
            c0681c.c(aVar8.a, aVar8);
            d30.C0684f.a aVar9 = d30.C0684f.i;
            c0681c.c(aVar9.a, aVar9);
            d30.C0684f.a aVar10 = d30.C0684f.j;
            c0681c.c(aVar10.a, aVar10);
            d30.C0684f.a aVar11 = d30.C0684f.k;
            c0681c.c(aVar11.a, aVar11);
            d30.C0684f.a aVar12 = d30.C0684f.l;
            c0681c.c(aVar12.a, aVar12);
            d30.C0684f.a aVar13 = d30.C0684f.m;
            c0681c.c(aVar13.a, aVar13);
            d30.C0684f.a aVar14 = d30.C0684f.n;
            c0681c.c(aVar14.a, aVar14);
            d30.C0684f.a aVar15 = d30.C0684f.o;
            c0681c.c(aVar15.a, aVar15);
            d30.C0684f.a aVar16 = d30.C0684f.p;
            c0681c.c(aVar16.a, aVar16);
            d30.C0684f.a aVar17 = d30.C0684f.t;
            c0681c.c(aVar17.a, aVar17);
            d30.C0684f.a aVar18 = d30.C0684f.u;
            c0681c.c(aVar18.a, aVar18);
            d30.C0684f.a aVar19 = d30.C0684f.v;
            c0681c.c(aVar19.a, aVar19);
            d30.C0684f.a aVar20 = d30.C0684f.q;
            c0681c.c(aVar20.a, aVar20);
            d30.C0684f.a aVar21 = d30.C0684f.r;
            c0681c.c(aVar21.a, aVar21);
            d30.C0684f.a aVar22 = d30.C0684f.s;
            c0681c.c(aVar22.a, aVar22);
        } catch (d30.C0682d e2) {
            throw new java.lang.Error(e2);
        }
    }

    public static int a(int[] iArr, int i) {
        if (i < 0 || i >= iArr.length) {
            return 0;
        }
        return iArr[i];
    }

    public static void b(d30.C0680b c0680b, d30.C0679a c0679a, int[] iArr, int i) throws Z20.i {
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            try {
                int iC = c0680b.c(1);
                if (iArr != null) {
                    iArr[i4] = iC;
                }
                if (i3 == iC) {
                    i2++;
                } else {
                    q(c0679a, i2, i3);
                    i2 = 1;
                    i3 = iC;
                }
            } catch (java.io.IOException e2) {
                throw new Z20.i("Error reading image to compress", (java.lang.Throwable) e2);
            }
        }
        q(c0679a, i2, i3);
    }

    public static byte[] c(byte[] bArr, int i, int i2) throws Z20.i {
        d30.C0680b c0680b = new d30.C0680b(new java.io.ByteArrayInputStream(bArr));
        d30.C0679a c0679a = new d30.C0679a();
        for (int i3 = 0; i3 < i2; i3++) {
            try {
                b(c0680b, c0679a, null, i);
                c0680b.a();
                c0679a.flush();
            } catch (java.lang.Throwable th) {
                try {
                    c0679a.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] bArrB = c0679a.b();
        c0679a.close();
        return bArrB;
    }

    public static int d(int i, int i2, int i3, d30.C0679a c0679a, int i4, int[] iArr) {
        int i5 = i2 - i3;
        if (-3 <= i5 && i5 <= 3) {
            (i5 != -3 ? i5 != -2 ? i5 != -1 ? i5 != 0 ? i5 != 1 ? i5 != 2 ? d30.C0684f.s : d30.C0684f.r : d30.C0684f.q : d30.C0684f.p : d30.C0684f.t : d30.C0684f.u : d30.C0684f.v).a(c0679a);
            return i2;
        }
        int i6 = 1 - i4;
        int iO = o(iArr, i6, i2 + 1);
        d30.C0684f.o.a(c0679a);
        q(c0679a, i2 - i, i4);
        q(c0679a, iO - i2, i6);
        return iO;
    }

    public static byte[] e(byte[] bArr, int i, int i2, boolean z) throws Z20.i {
        d30.C0680b c0680b = new d30.C0680b(new java.io.ByteArrayInputStream(bArr));
        d30.C0679a c0679a = new d30.C0679a();
        try {
            if (z) {
                d30.C0684f.j.a(c0679a);
            } else {
                d30.C0684f.f.a(c0679a);
            }
            for (int i3 = 0; i3 < i2; i3++) {
                b(c0680b, c0679a, null, i);
                if (z) {
                    int iA = c0679a.a();
                    if (iA < 4) {
                        c0679a.flush();
                        iA = 8;
                    }
                    while (iA > 4) {
                        c0679a.c(0);
                        iA--;
                    }
                }
                d30.C0684f.f.a(c0679a);
                c0680b.a();
            }
            byte[] bArrB = c0679a.b();
            c0679a.close();
            return bArrB;
        } catch (java.lang.Throwable th) {
            try {
                c0679a.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static byte[] f(byte[] bArr, int i, int i2, boolean z, int i3) throws Z20.i {
        d30.C0680b c0680b = new d30.C0680b(new java.io.ByteArrayInputStream(bArr));
        d30.C0679a c0679a = new d30.C0679a();
        int[] iArr = new int[i];
        int[] iArr2 = new int[i];
        if (z) {
            d30.C0684f.j.a(c0679a);
        } else {
            d30.C0684f.f.a(c0679a);
        }
        int i4 = 0;
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i2) {
            if (i6 > 0) {
                c0679a.c(i4);
                for (int i7 = i4; i7 < i; i7++) {
                    try {
                        iArr4[i7] = c0680b.c(1);
                    } catch (java.io.IOException e2) {
                        throw new Z20.i("Error reading image to compress", (java.lang.Throwable) e2);
                    }
                }
                int iO = o(iArr4, i4, i4);
                int iO2 = o(iArr3, i4, i4);
                int iO3 = o(iArr3, 1, iO2 + 1);
                int iO4 = iO;
                int iO5 = iO2;
                int iD = i4;
                int i8 = iD;
                while (iD < i) {
                    if (iO3 < iO4) {
                        d30.C0684f.n.a(c0679a);
                        iD = iO3;
                    } else {
                        int i9 = iO4;
                        iD = d(iD, iO4, iO5, c0679a, i8, iArr4);
                        if (iD == i9) {
                            i8 = 1 - i8;
                        }
                    }
                    int i10 = i8;
                    int iA = a(iArr3, iD);
                    int i11 = iD + 1;
                    iO4 = o(iArr4, i10, i11);
                    iO5 = i10 == iA ? o(iArr3, iA, i11) : o(iArr3, 1 - iA, o(iArr3, iA, i11) + 1);
                    iO3 = o(iArr3, 1 - i10, iO5 + 1);
                    i8 = i10;
                }
                int[] iArr5 = iArr4;
                iArr4 = iArr3;
                iArr3 = iArr5;
            } else {
                c0679a.c(1);
                b(c0680b, c0679a, iArr3, i);
            }
            if (z) {
                int iA2 = c0679a.a();
                if (iA2 < 4) {
                    c0679a.flush();
                    iA2 = 8;
                }
                while (iA2 > 4) {
                    c0679a.c(0);
                    iA2--;
                }
            }
            d30.C0684f.f.a(c0679a);
            i6++;
            if (i6 == i3) {
                i6 = 0;
            }
            c0680b.a();
            i5++;
            i4 = 0;
        }
        return c0679a.b();
    }

    public static byte[] g(byte[] bArr, int i, int i2) throws Z20.i, java.io.IOException {
        try {
            java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bArr);
            try {
                d30.C0680b c0680b = new d30.C0680b(byteArrayInputStream);
                try {
                    d30.C0679a c0679a = new d30.C0679a();
                    int i3 = 0;
                    int[] iArr = new int[i];
                    int[] iArr2 = new int[i];
                    int i4 = 0;
                    while (i4 < i2) {
                        for (int i5 = i3; i5 < i; i5++) {
                            try {
                                iArr2[i5] = c0680b.c(1);
                            } catch (java.io.IOException e2) {
                                throw new Z20.i("Error reading image to compress", (java.lang.Throwable) e2);
                            }
                        }
                        int iO = o(iArr2, i3, i3);
                        int iO2 = o(iArr, i3, i3);
                        int iO3 = o(iArr, 1, iO2 + 1);
                        int iO4 = iO;
                        int iO5 = iO2;
                        int iD = i3;
                        int i6 = iD;
                        while (iD < i) {
                            if (iO3 < iO4) {
                                d30.C0684f.n.a(c0679a);
                                iD = iO3;
                            } else {
                                int i7 = iO4;
                                iD = d(iD, iO4, iO5, c0679a, i6, iArr2);
                                if (iD == i7) {
                                    i6 = 1 - i6;
                                }
                            }
                            int i8 = i6;
                            int iA = a(iArr, iD);
                            int i9 = iD + 1;
                            iO4 = o(iArr2, i8, i9);
                            iO5 = i8 == iA ? o(iArr, iA, i9) : o(iArr, 1 - iA, o(iArr, iA, i9) + 1);
                            iO3 = o(iArr, 1 - i8, iO5 + 1);
                            i6 = i8;
                        }
                        c0680b.a();
                        i4++;
                        i3 = 0;
                        int[] iArr3 = iArr2;
                        iArr2 = iArr;
                        iArr = iArr3;
                    }
                    d30.C0684f.a aVar = d30.C0684f.f;
                    aVar.a(c0679a);
                    aVar.a(c0679a);
                    byte[] bArrB = c0679a.b();
                    c0680b.close();
                    byteArrayInputStream.close();
                    return bArrB;
                } finally {
                }
            } finally {
            }
        } catch (java.io.IOException e3) {
            throw new Z20.i("I/O error", (java.lang.Throwable) e3);
        }
    }

    public static byte[] h(byte[] bArr, int i, int i2) throws Z20.h, java.io.IOException {
        try {
            java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bArr);
            try {
                d30.C0680b c0680b = new d30.C0680b(byteArrayInputStream);
                try {
                    d30.C0679a c0679a = new d30.C0679a();
                    for (int i3 = 0; i3 < i2; i3++) {
                        int i4 = 0;
                        int i5 = 0;
                        while (i4 < i) {
                            try {
                                int iP = p(c0680b, i5);
                                for (int i6 = 0; i6 < iP; i6++) {
                                    c0679a.c(i5);
                                }
                                i5 = 1 - i5;
                                i4 += iP;
                            } finally {
                            }
                        }
                        if (i4 == i) {
                            c0680b.a();
                            c0679a.flush();
                        } else if (i4 > i) {
                            throw new Z20.h("Unrecoverable row length error in image row " + i3);
                        }
                    }
                    byte[] bArrB = c0679a.b();
                    c0679a.close();
                    c0680b.close();
                    byteArrayInputStream.close();
                    return bArrB;
                } finally {
                }
            } finally {
            }
        } catch (java.io.IOException e2) {
            throw new Z20.h("Error reading image to decompress", e2);
        }
    }

    public static byte[] i(byte[] bArr, int i, int i2, boolean z) throws Z20.h {
        d30.C0680b c0680b = new d30.C0680b(new java.io.ByteArrayInputStream(bArr));
        d30.C0679a c0679a = new d30.C0679a();
        for (int i3 = 0; i3 < i2; i3++) {
            try {
                try {
                    if (!m(c.a(c0680b), z)) {
                        throw new Z20.h("Expected EOL not found");
                    }
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < i) {
                        int iP = p(c0680b, i5);
                        for (int i6 = 0; i6 < iP; i6++) {
                            c0679a.c(i5);
                        }
                        i5 = 1 - i5;
                        i4 += iP;
                    }
                    if (i4 == i) {
                        c0679a.flush();
                    } else if (i4 > i) {
                        throw new Z20.h("Unrecoverable row length error in image row " + i3);
                    }
                } catch (d30.C0682d e2) {
                    throw new Z20.h("Decompression error", e2);
                }
            } catch (java.lang.Throwable th) {
                try {
                    c0679a.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] bArrB = c0679a.b();
        c0679a.close();
        return bArrB;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00a1 A[Catch: all -> 0x004a, d -> 0x004d, IOException -> 0x0050, TryCatch #2 {all -> 0x004a, blocks: (B:3:0x000f, B:6:0x0015, B:8:0x0023, B:10:0x002a, B:12:0x0039, B:14:0x0045, B:47:0x009b, B:49:0x00a1, B:51:0x00b5, B:50:0x00a8, B:22:0x0053, B:24:0x0057, B:25:0x006b, B:46:0x0094, B:28:0x0071, B:31:0x0077, B:34:0x007d, B:37:0x0083, B:40:0x0089, B:43:0x008f, B:52:0x00c0, B:53:0x00d8, B:62:0x00f4, B:64:0x00fa, B:65:0x00fe, B:66:0x0114, B:56:0x00dd, B:58:0x00e4, B:67:0x0115, B:68:0x011c, B:71:0x0125, B:69:0x011d, B:70:0x0124), top: B:81:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a8 A[Catch: all -> 0x004a, d -> 0x004d, IOException -> 0x0050, TryCatch #2 {all -> 0x004a, blocks: (B:3:0x000f, B:6:0x0015, B:8:0x0023, B:10:0x002a, B:12:0x0039, B:14:0x0045, B:47:0x009b, B:49:0x00a1, B:51:0x00b5, B:50:0x00a8, B:22:0x0053, B:24:0x0057, B:25:0x006b, B:46:0x0094, B:28:0x0071, B:31:0x0077, B:34:0x007d, B:37:0x0083, B:40:0x0089, B:43:0x008f, B:52:0x00c0, B:53:0x00d8, B:62:0x00f4, B:64:0x00fa, B:65:0x00fe, B:66:0x0114, B:56:0x00dd, B:58:0x00e4, B:67:0x0115, B:68:0x011c, B:71:0x0125, B:69:0x011d, B:70:0x0124), top: B:81:0x000f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] j(byte[] bArr, int i, int i2, boolean z) throws Z20.h {
        int i3;
        int i4;
        d30.C0680b c0680b = new d30.C0680b(new java.io.ByteArrayInputStream(bArr));
        d30.C0679a c0679a = new d30.C0679a();
        try {
            int[] iArr = new int[i];
            for (int i5 = 0; i5 < i2; i5++) {
                try {
                    if (!m(c.a(c0680b), z)) {
                        throw new Z20.h("Expected EOL not found");
                    }
                    if (c0680b.c(1) == 0) {
                        int iO = o(iArr, 0, 0);
                        int iO2 = o(iArr, 1, iO + 1);
                        int i6 = 0;
                        i3 = 0;
                        int i7 = 0;
                        while (i6 < i) {
                            d30.C0684f.a aVarA = c.a(c0680b);
                            if (aVarA == d30.C0684f.n) {
                                l(c0679a, iArr, i6, iO2, i7);
                            } else if (aVarA == d30.C0684f.o) {
                                int iP = p(c0680b, i7) + i6;
                                l(c0679a, iArr, i6, iP, i7);
                                int i8 = 1 - i7;
                                int iP2 = p(c0680b, i8) + iP;
                                l(c0679a, iArr, iP, iP2, i8);
                                i3 = iP2;
                                int iA = a(iArr, i3);
                                iO = i7 != iA ? o(iArr, iA, i3 + 1) : o(iArr, 1 - iA, o(iArr, iA, i3 + 1) + 1);
                                iO2 = o(iArr, 1 - i7, iO + 1);
                                i6 = i3;
                            } else {
                                if (aVarA == d30.C0684f.p) {
                                    i4 = 0;
                                } else if (aVarA == d30.C0684f.t) {
                                    i4 = -1;
                                } else if (aVarA == d30.C0684f.u) {
                                    i4 = -2;
                                } else if (aVarA == d30.C0684f.v) {
                                    i4 = -3;
                                } else if (aVarA == d30.C0684f.q) {
                                    i4 = 1;
                                } else if (aVarA == d30.C0684f.r) {
                                    i4 = 2;
                                } else {
                                    if (aVarA != d30.C0684f.s) {
                                        throw new Z20.h("Invalid/unknown T.4 control code " + aVarA.a);
                                    }
                                    i4 = 3;
                                }
                                iO2 = i4 + iO;
                                l(c0679a, iArr, i6, iO2, i7);
                                i7 = 1 - i7;
                            }
                            i3 = iO2;
                            int iA2 = a(iArr, i3);
                            if (i7 != iA2) {
                            }
                            iO2 = o(iArr, 1 - i7, iO + 1);
                            i6 = i3;
                        }
                    } else {
                        int i9 = 0;
                        i3 = 0;
                        while (i3 < i) {
                            int iP3 = p(c0680b, i9);
                            for (int i10 = 0; i10 < iP3; i10++) {
                                c0679a.c(i9);
                                iArr[i3 + i10] = i9;
                            }
                            i9 = 1 - i9;
                            i3 += iP3;
                        }
                    }
                    if (i3 == i) {
                        c0679a.flush();
                    } else if (i3 > i) {
                        throw new Z20.h("Unrecoverable row length error in image row " + i5);
                    }
                } catch (d30.C0682d e2) {
                    e = e2;
                    throw new Z20.h("Decompression error", e);
                } catch (java.io.IOException e3) {
                    e = e3;
                    throw new Z20.h("Decompression error", e);
                }
            }
            byte[] bArrB = c0679a.b();
            c0679a.close();
            return bArrB;
        } catch (java.lang.Throwable th) {
            try {
                c0679a.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0087 A[Catch: d -> 0x0036, TryCatch #0 {d -> 0x0036, blocks: (B:4:0x0015, B:6:0x0025, B:8:0x0031, B:37:0x0081, B:39:0x0087, B:41:0x009b, B:40:0x008e, B:12:0x0039, B:14:0x003d, B:15:0x0051, B:36:0x007a, B:18:0x0057, B:21:0x005d, B:24:0x0063, B:27:0x0069, B:30:0x006f, B:33:0x0075, B:42:0x00a6, B:43:0x00be), top: B:54:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008e A[Catch: d -> 0x0036, TryCatch #0 {d -> 0x0036, blocks: (B:4:0x0015, B:6:0x0025, B:8:0x0031, B:37:0x0081, B:39:0x0087, B:41:0x009b, B:40:0x008e, B:12:0x0039, B:14:0x003d, B:15:0x0051, B:36:0x007a, B:18:0x0057, B:21:0x005d, B:24:0x0063, B:27:0x0069, B:30:0x006f, B:33:0x0075, B:42:0x00a6, B:43:0x00be), top: B:54:0x0015 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] k(byte[] bArr, int i, int i2) throws Z20.h {
        int i3;
        d30.C0680b c0680b = new d30.C0680b(new java.io.ByteArrayInputStream(bArr));
        d30.C0679a c0679a = new d30.C0679a();
        int[] iArr = new int[i];
        for (int i4 = 0; i4 < i2; i4++) {
            try {
                int iO = o(iArr, 0, 0);
                int iO2 = o(iArr, 1, iO + 1);
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (i5 < i) {
                    d30.C0684f.a aVarA = c.a(c0680b);
                    if (aVarA == d30.C0684f.n) {
                        l(c0679a, iArr, i5, iO2, i7);
                    } else if (aVarA == d30.C0684f.o) {
                        int iP = p(c0680b, i7) + i5;
                        l(c0679a, iArr, i5, iP, i7);
                        int i8 = 1 - i7;
                        int iP2 = p(c0680b, i8) + iP;
                        l(c0679a, iArr, iP, iP2, i8);
                        i6 = iP2;
                        int iA = a(iArr, i6);
                        iO = i7 != iA ? o(iArr, iA, i6 + 1) : o(iArr, 1 - iA, o(iArr, iA, i6 + 1) + 1);
                        iO2 = o(iArr, 1 - i7, iO + 1);
                        i5 = i6;
                    } else {
                        if (aVarA == d30.C0684f.p) {
                            i3 = 0;
                        } else if (aVarA == d30.C0684f.t) {
                            i3 = -1;
                        } else if (aVarA == d30.C0684f.u) {
                            i3 = -2;
                        } else if (aVarA == d30.C0684f.v) {
                            i3 = -3;
                        } else if (aVarA == d30.C0684f.q) {
                            i3 = 1;
                        } else if (aVarA == d30.C0684f.r) {
                            i3 = 2;
                        } else {
                            if (aVarA != d30.C0684f.s) {
                                throw new Z20.h("Invalid/unknown T.6 control code " + aVarA.a);
                            }
                            i3 = 3;
                        }
                        iO2 = i3 + iO;
                        l(c0679a, iArr, i5, iO2, i7);
                        i7 = 1 - i7;
                    }
                    i6 = iO2;
                    int iA2 = a(iArr, i6);
                    if (i7 != iA2) {
                    }
                    iO2 = o(iArr, 1 - i7, iO + 1);
                    i5 = i6;
                }
                if (i6 == i) {
                    c0679a.flush();
                } else if (i6 > i) {
                    throw new Z20.h("Unrecoverable row length error in image row " + i4);
                }
            } catch (d30.C0682d e2) {
                throw new Z20.h("Decompression error", e2);
            }
        }
        return c0679a.b();
    }

    public static void l(d30.C0679a c0679a, int[] iArr, int i, int i2, int i3) {
        while (i < i2) {
            iArr[i] = i3;
            c0679a.c(i3);
            i++;
        }
    }

    public static boolean m(d30.C0684f.a aVar, boolean z) {
        if (aVar == d30.C0684f.f) {
            return true;
        }
        if (z) {
            return aVar == d30.C0684f.g || aVar == d30.C0684f.h || aVar == d30.C0684f.i || aVar == d30.C0684f.j || aVar == d30.C0684f.k || aVar == d30.C0684f.l || aVar == d30.C0684f.m;
        }
        return false;
    }

    public static d30.C0684f.a n(d30.C0684f.a[] aVarArr, int i) {
        int i2;
        int length = aVarArr.length - 1;
        int i3 = 0;
        do {
            int i4 = (i3 + length) >>> 1;
            if (aVarArr[i4].b.intValue() <= i && ((i2 = i4 + 1) >= aVarArr.length || i < aVarArr[i2].b.intValue())) {
                return aVarArr[i4];
            }
            if (aVarArr[i4].b.intValue() > i) {
                length = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        } while (i3 < length);
        return aVarArr[i3];
    }

    public static int o(int[] iArr, int i, int i2) {
        while (i2 < iArr.length && iArr[i2] == i) {
            i2++;
        }
        return java.lang.Math.min(i2, iArr.length);
    }

    public static int p(d30.C0680b c0680b, int i) throws Z20.h {
        java.lang.Integer numA;
        int iIntValue = 0;
        do {
            if (i == 0) {
                try {
                    numA = a.a(c0680b);
                } catch (d30.C0682d e2) {
                    throw new Z20.h("Decompression error", e2);
                }
            } else {
                numA = b.a(c0680b);
            }
            iIntValue += numA.intValue();
        } while (numA.intValue() > 63);
        return iIntValue;
    }

    public static void q(d30.C0679a c0679a, int i, int i2) {
        d30.C0684f.a[] aVarArr;
        d30.C0684f.a[] aVarArr2;
        if (i2 == 0) {
            aVarArr = d30.C0684f.c;
            aVarArr2 = d30.C0684f.a;
        } else {
            aVarArr = d30.C0684f.d;
            aVarArr2 = d30.C0684f.b;
        }
        while (i >= 1792) {
            d30.C0684f.a aVarN = n(d30.C0684f.e, i);
            aVarN.a(c0679a);
            i -= aVarN.b.intValue();
        }
        while (i >= 64) {
            d30.C0684f.a aVarN2 = n(aVarArr, i);
            aVarN2.a(c0679a);
            i -= aVarN2.b.intValue();
        }
        aVarArr2[i].a(c0679a);
    }
}
