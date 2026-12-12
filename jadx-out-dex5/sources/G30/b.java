package G30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class b {
    public static final int b = 1048576;
    public final java.nio.ByteOrder a;

    public b() {
        this.a = A30.q.a;
    }

    public static int e(int i) {
        return (4 - (i % 4)) % 4;
    }

    public final void a(int i, int i2, byte[] bArr) {
        int i3 = i * i2;
        int length = bArr.length / i3;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = i4 * i3;
            for (int i6 = i3 - 1; i6 >= i2; i6--) {
                int i7 = i5 + i6;
                bArr[i7] = (byte) (bArr[i7] - bArr[i7 - i2]);
            }
        }
    }

    public final boolean b(java.awt.image.BufferedImage bufferedImage) {
        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        int i = 1048576 / width;
        int i2 = i < 1 ? 1 : i;
        int i3 = ((height + i2) - 1) / i2;
        int[] iArr = new int[i2 * width];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i4 * i2;
            int i6 = i5 + i2;
            if (i6 > height) {
                i6 = height;
            }
            int i7 = i6 - i5;
            bufferedImage.getRGB(0, i5, width, i7, iArr, 0, width);
            int i8 = i7 * width;
            for (int i9 = 0; i9 < i8; i9++) {
                if ((iArr[i9] & (-16777216)) != -16777216) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c(G30.l lVar, G30.l lVar2) throws Z20.i {
        java.util.List<G30.i> listJ = lVar2.j();
        listJ.sort(G30.i.i);
        for (G30.i iVar : lVar.j()) {
            int iBinarySearch = java.util.Collections.binarySearch(listJ, iVar, G30.i.i);
            if (iBinarySearch < 0) {
                lVar2.a(iVar);
            } else {
                G30.i iVar2 = listJ.get(iBinarySearch);
                for (G30.j jVar : iVar.U()) {
                    if (iVar2.T(jVar.b) == null) {
                        iVar2.Q(jVar);
                    }
                }
            }
        }
    }

    public final byte[][] d(java.awt.image.BufferedImage bufferedImage, int i, int i2, int i3) {
        char c;
        int i4 = i3;
        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        int i5 = ((height + i4) - 1) / i4;
        byte[][] bArr = new byte[i5][];
        int i6 = height;
        int i7 = 0;
        while (i7 < i5) {
            int iMin = java.lang.Math.min(i4, i6);
            i6 -= iMin;
            char c2 = '\b';
            byte[] bArr2 = new byte[iMin * ((((i2 * i) * width) + 7) / 8)];
            int i8 = i7 * i4;
            int i9 = i8 + i4;
            int i10 = 0;
            while (i8 < height && i8 < i9) {
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                while (i11 < width) {
                    int rgb = bufferedImage.getRGB(i11, i8);
                    int i14 = (rgb >> 16) & 255;
                    int i15 = width;
                    int i16 = (rgb >> 8) & 255;
                    int i17 = height;
                    int i18 = rgb & 255;
                    int i19 = i5;
                    if (i2 == 1) {
                        int i20 = (((i14 + i16) + i18) / 3 > 127 ? 0 : 1) | (i13 << 1);
                        int i21 = i12 + 1;
                        if (i21 == 8) {
                            bArr2[i10] = (byte) i20;
                            i10++;
                            i12 = 0;
                            i13 = 0;
                        } else {
                            i13 = i20;
                            i12 = i21;
                        }
                        c = '\b';
                    } else {
                        c = '\b';
                        if (i == 4) {
                            bArr2[i10] = (byte) i14;
                            bArr2[i10 + 1] = (byte) i16;
                            int i22 = i10 + 3;
                            bArr2[i10 + 2] = (byte) i18;
                            i10 += 4;
                            bArr2[i22] = (byte) (rgb >> 24);
                        } else {
                            bArr2[i10] = (byte) i14;
                            int i23 = i10 + 2;
                            bArr2[i10 + 1] = (byte) i16;
                            i10 += 3;
                            bArr2[i23] = (byte) i18;
                        }
                    }
                    i11++;
                    c2 = c;
                    width = i15;
                    height = i17;
                    i5 = i19;
                }
                int i24 = width;
                int i25 = height;
                int i26 = i5;
                char c3 = c2;
                if (i12 > 0) {
                    bArr2[i10] = (byte) (i13 << (8 - i12));
                    i10++;
                }
                i8++;
                c2 = c3;
                width = i24;
                height = i25;
                i5 = i26;
            }
            bArr[i7] = bArr2;
            i7++;
            i4 = i3;
            width = width;
            height = height;
            i5 = i5;
        }
        return bArr;
    }

    public G30.m f(G30.l lVar) throws Z20.i {
        java.util.List<G30.i> listJ = lVar.j();
        if (listJ.isEmpty()) {
            throw new Z20.i("No directories.");
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.HashMap map = new java.util.HashMap();
        G30.i iVar = null;
        G30.i iVar2 = null;
        G30.i iVar3 = null;
        G30.i iVarB = null;
        G30.j jVarB = null;
        G30.j jVarB2 = null;
        G30.j jVarB3 = null;
        for (G30.i iVar4 : listJ) {
            int i = iVar4.c;
            map.put(java.lang.Integer.valueOf(i), iVar4);
            if (i >= 0) {
                if (arrayList.contains(java.lang.Integer.valueOf(i))) {
                    throw new Z20.i("More than one directory with index: " + i + ".");
                }
                arrayList.add(java.lang.Integer.valueOf(i));
            } else if (i == -4) {
                if (iVar2 != null) {
                    throw new Z20.i("More than one Interoperability directory.");
                }
                iVar2 = iVar4;
            } else if (i != -3) {
                if (i != -2) {
                    throw new Z20.i("Unknown directory: " + i);
                }
                if (iVarB != null) {
                    throw new Z20.i("More than one EXIF directory.");
                }
                iVarB = iVar4;
            } else {
                if (iVar3 != null) {
                    throw new Z20.i("More than one GPS directory.");
                }
                iVar3 = iVar4;
            }
            java.util.HashSet hashSet = new java.util.HashSet();
            for (G30.j jVar : iVar4.U()) {
                if (hashSet.contains(java.lang.Integer.valueOf(jVar.a))) {
                    throw new Z20.i("Tag (" + jVar.b.b() + ") appears twice in directory.");
                }
                hashSet.add(java.lang.Integer.valueOf(jVar.a));
                int i2 = jVar.a;
                if (i2 == A30.f.W.b) {
                    if (jVarB2 != null) {
                        throw new Z20.i("More than one Exif directory offset field.");
                    }
                    jVarB2 = jVar;
                } else if (i2 == A30.f.N1.b) {
                    if (jVarB != null) {
                        throw new Z20.i("More than one Interoperability directory offset field.");
                    }
                    jVarB = jVar;
                } else if (i2 != A30.f.h0.b) {
                    continue;
                } else {
                    if (jVarB3 != null) {
                        throw new Z20.i("More than one GPS directory offset field.");
                    }
                    jVarB3 = jVar;
                }
            }
        }
        if (arrayList.isEmpty()) {
            throw new Z20.i("Missing root directory.");
        }
        arrayList.sort(null);
        int i3 = 0;
        while (i3 < arrayList.size()) {
            java.lang.Integer num = (java.lang.Integer) arrayList.get(i3);
            if (num.intValue() != i3) {
                throw new Z20.i("Missing directory: " + i3 + ".");
            }
            G30.i iVar5 = (G30.i) map.get(num);
            if (iVar != null) {
                iVar.e0(iVar5);
            }
            i3++;
            iVar = iVar5;
        }
        G30.i iVar6 = (G30.i) map.get(0);
        G30.m mVar = new G30.m(this.a, iVar6, map);
        if (iVar2 == null && jVarB != null) {
            throw new Z20.i("Output set has Interoperability Directory Offset field, but no Interoperability Directory");
        }
        if (iVar2 != null) {
            if (iVarB == null) {
                iVarB = lVar.b();
            }
            if (jVarB == null) {
                jVarB = G30.j.b(A30.f.N1, this.a);
                iVarB.Q(jVarB);
            }
            mVar.a(iVar2, jVarB);
        }
        if (iVarB == null && jVarB2 != null) {
            throw new Z20.i("Output set has Exif Directory Offset field, but no Exif Directory");
        }
        if (iVarB != null) {
            if (jVarB2 == null) {
                jVarB2 = G30.j.b(A30.f.W, this.a);
                iVar6.Q(jVarB2);
            }
            mVar.a(iVarB, jVarB2);
        }
        if (iVar3 == null && jVarB3 != null) {
            throw new Z20.i("Output set has GPS Directory Offset field, but no GPS Directory");
        }
        if (iVar3 != null) {
            if (jVarB3 == null) {
                jVarB3 = G30.j.b(A30.f.h0, this.a);
                iVar6.Q(jVarB3);
            }
            mVar.a(iVar3, jVarB3);
        }
        return mVar;
    }

    public abstract void g(java.io.OutputStream outputStream, G30.l lVar) throws Z20.i, java.io.IOException;

    /* JADX WARN: Removed duplicated region for block: B:105:0x01c7 A[LOOP:1: B:103:0x01c4->B:105:0x01c7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void h(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, z30.k kVar) throws Z20.i, java.io.IOException {
        int iIntValue;
        int iIntValue2;
        int i;
        int i2;
        int i3;
        byte[][] bArrD;
        G30.l lVar;
        java.lang.String str;
        short s;
        int iIntValue3;
        int i4;
        boolean z;
        int i5;
        short s2;
        int i6;
        int i7;
        short s3;
        G30.l lVarO = kVar.o();
        java.lang.String strI = kVar.i();
        Z20.p pVarC = kVar.c();
        if (pVarC == null) {
            pVarC = Z20.p.b(72.0d, 72.0d);
        }
        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        boolean z2 = bufferedImage.getColorModel().hasAlpha() && b(bufferedImage);
        java.lang.Integer numL = kVar.l();
        if (numL != null) {
            iIntValue = numL.intValue();
            java.lang.Integer numN = kVar.n();
            if (numN != null) {
                if (numN.intValue() < 8000) {
                    throw new Z20.i("Block size parameter " + numN + " is less than 8000 minimum");
                }
                iIntValue2 = numN.intValue() * 8;
            }
            if (iIntValue != 2 || iIntValue == 3 || iIntValue == 4) {
                i = 1;
                i2 = 1;
                i3 = 0;
            } else {
                i = z2 ? 4 : 3;
                i3 = 2;
                i2 = 8;
            }
            int iMax = java.lang.Math.max(1, iIntValue2 / ((width * i2) * i));
            bArrD = d(bufferedImage, i, i2, iMax);
            if (iIntValue != 2) {
                for (int i8 = 0; i8 < bArrD.length; i8++) {
                    byte[] bArr = bArrD[i8];
                    bArrD[i8] = d30.C0683e.c(bArr, width, bArr.length / ((width + 7) / 8));
                }
            } else {
                if (iIntValue == 3) {
                    java.lang.Integer numT = kVar.t();
                    int iIntValue4 = numT != null ? numT.intValue() : 0;
                    int i9 = iIntValue4 & 7;
                    boolean z3 = (iIntValue4 & 1) != 0;
                    if ((iIntValue4 & 2) != 0) {
                        throw new Z20.i("T.4 compression with the uncompressed mode extension is not yet supported");
                    }
                    boolean z4 = (iIntValue4 & 4) != 0;
                    int i10 = 0;
                    while (i10 < bArrD.length) {
                        if (z3) {
                            byte[] bArr2 = bArrD[i10];
                            z = z3;
                            bArrD[i10] = d30.C0683e.f(bArr2, width, bArr2.length / ((width + 7) / 8), z4, iMax);
                        } else {
                            z = z3;
                            byte[] bArr3 = bArrD[i10];
                            bArrD[i10] = d30.C0683e.e(bArr3, width, bArr3.length / ((width + 7) / 8), z4);
                        }
                        i10++;
                        z3 = z;
                    }
                    i4 = i9;
                    lVar = lVarO;
                    str = strI;
                    s = 1;
                    iIntValue3 = 0;
                    z30.e.a[] aVarArr = new z30.e.a[bArrD.length];
                    i5 = 0;
                    while (i5 < bArrD.length) {
                        short s4 = s;
                        byte[] bArr4 = bArrD[i5];
                        aVarArr[i5] = new z30.h.b(0L, bArr4.length, bArr4);
                        i5++;
                        bArrD = bArrD;
                        iIntValue3 = iIntValue3;
                        s = s4;
                        i = i;
                    }
                    s2 = s;
                    i6 = iIntValue3;
                    i7 = i;
                    G30.l lVar2 = new G30.l(this.a);
                    G30.i iVarE = lVar2.e();
                    iVarE.H(A30.v.n, width);
                    iVarE.H(A30.v.o, height);
                    iVarE.G(A30.v.V, (short) i3);
                    iVarE.G(A30.v.q, (short) iIntValue);
                    iVarE.G(A30.v.H0, (short) i7);
                    if (i7 != 1) {
                        s3 = 0;
                        iVarE.O(A30.v.p, (short) i2);
                    } else if (i7 == 3) {
                        s3 = 0;
                        short s5 = (short) i2;
                        iVarE.O(A30.v.p, s5, s5, s5);
                    } else if (i7 != 4) {
                        s3 = 0;
                    } else {
                        short s6 = (short) i2;
                        s3 = 0;
                        iVarE.O(A30.v.p, s6, s6, s6, s6);
                        iVarE.O(A30.v.I1, 2);
                    }
                    iVarE.H(A30.v.I0, iMax);
                    if (!pVarC.m()) {
                        iVarE.G(A30.v.f1, s3);
                        iVarE.w(A30.v.M0, b30.m.e(pVarC.e()));
                        iVarE.w(A30.v.N0, b30.m.e(pVarC.f()));
                    } else if (pVarC.k()) {
                        iVarE.G(A30.v.f1, (short) 2);
                        iVarE.w(A30.v.M0, b30.m.e(pVarC.h()));
                        iVarE.w(A30.v.N0, b30.m.e(pVarC.o()));
                    } else {
                        iVarE.G(A30.v.f1, (short) 1);
                        iVarE.w(A30.v.M0, b30.m.e(pVarC.g()));
                        iVarE.w(A30.v.N0, b30.m.e(pVarC.n()));
                    }
                    if (i4 != 0) {
                        iVarE.u(A30.v.d1, i4);
                    }
                    if (i6 != 0) {
                        iVarE.u(A30.v.e1, i6);
                    }
                    if (str != null) {
                        iVarE.o(A30.v.n2, str.getBytes(java.nio.charset.StandardCharsets.UTF_8));
                    }
                    if (s2 == 2) {
                        iVarE.G(A30.v.p1, s2);
                    }
                    iVarE.f0(new z30.h.c(aVarArr, iMax));
                    if (lVar != null) {
                        c(lVar, lVar2);
                    }
                    g(outputStream, lVar2);
                }
                if (iIntValue == 4) {
                    java.lang.Integer numU = kVar.u();
                    iIntValue3 = (numU != null ? numU.intValue() : 0) & 4;
                    for (int i11 = 0; i11 < bArrD.length; i11++) {
                        byte[] bArr5 = bArrD[i11];
                        bArrD[i11] = d30.C0683e.g(bArr5, width, bArr5.length / ((width + 7) / 8));
                    }
                    lVar = lVarO;
                    str = strI;
                    s = 1;
                    i4 = 0;
                    z30.e.a[] aVarArr2 = new z30.e.a[bArrD.length];
                    i5 = 0;
                    while (i5 < bArrD.length) {
                    }
                    s2 = s;
                    i6 = iIntValue3;
                    i7 = i;
                    G30.l lVar22 = new G30.l(this.a);
                    G30.i iVarE2 = lVar22.e();
                    iVarE2.H(A30.v.n, width);
                    iVarE2.H(A30.v.o, height);
                    iVarE2.G(A30.v.V, (short) i3);
                    iVarE2.G(A30.v.q, (short) iIntValue);
                    iVarE2.G(A30.v.H0, (short) i7);
                    if (i7 != 1) {
                    }
                    iVarE2.H(A30.v.I0, iMax);
                    if (!pVarC.m()) {
                    }
                    if (i4 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    if (str != null) {
                    }
                    if (s2 == 2) {
                    }
                    iVarE2.f0(new z30.h.c(aVarArr2, iMax));
                    if (lVar != null) {
                    }
                    g(outputStream, lVar22);
                }
                if (iIntValue != 32773) {
                    if (iIntValue == 5) {
                        int i12 = 0;
                        while (i12 < bArrD.length) {
                            byte[] bArr6 = bArrD[i12];
                            a(width, i, bArr6);
                            bArrD[i12] = new e30.C0748d(8, java.nio.ByteOrder.BIG_ENDIAN, true).g(bArr6);
                            i12++;
                            lVarO = lVarO;
                            strI = strI;
                        }
                        lVar = lVarO;
                        str = strI;
                    } else {
                        lVar = lVarO;
                        str = strI;
                        if (iIntValue != 8) {
                            if (iIntValue != 1) {
                                throw new Z20.i("Invalid compression parameter (Only CCITT 1D/Group 3/Group 4, LZW, Packbits, Zlib Deflate and uncompressed supported).");
                            }
                            s = 1;
                            iIntValue3 = 0;
                            i4 = 0;
                            z30.e.a[] aVarArr22 = new z30.e.a[bArrD.length];
                            i5 = 0;
                            while (i5 < bArrD.length) {
                            }
                            s2 = s;
                            i6 = iIntValue3;
                            i7 = i;
                            G30.l lVar222 = new G30.l(this.a);
                            G30.i iVarE22 = lVar222.e();
                            iVarE22.H(A30.v.n, width);
                            iVarE22.H(A30.v.o, height);
                            iVarE22.G(A30.v.V, (short) i3);
                            iVarE22.G(A30.v.q, (short) iIntValue);
                            iVarE22.G(A30.v.H0, (short) i7);
                            if (i7 != 1) {
                            }
                            iVarE22.H(A30.v.I0, iMax);
                            if (!pVarC.m()) {
                            }
                            if (i4 != 0) {
                            }
                            if (i6 != 0) {
                            }
                            if (str != null) {
                            }
                            if (s2 == 2) {
                            }
                            iVarE22.f0(new z30.h.c(aVarArr22, iMax));
                            if (lVar != null) {
                            }
                            g(outputStream, lVar222);
                        }
                        for (int i13 = 0; i13 < bArrD.length; i13++) {
                            a(width, i, bArrD[i13]);
                            bArrD[i13] = b30.r.a(bArrD[i13]);
                        }
                    }
                    s = 2;
                    iIntValue3 = 0;
                    i4 = 0;
                    z30.e.a[] aVarArr222 = new z30.e.a[bArrD.length];
                    i5 = 0;
                    while (i5 < bArrD.length) {
                    }
                    s2 = s;
                    i6 = iIntValue3;
                    i7 = i;
                    G30.l lVar2222 = new G30.l(this.a);
                    G30.i iVarE222 = lVar2222.e();
                    iVarE222.H(A30.v.n, width);
                    iVarE222.H(A30.v.o, height);
                    iVarE222.G(A30.v.V, (short) i3);
                    iVarE222.G(A30.v.q, (short) iIntValue);
                    iVarE222.G(A30.v.H0, (short) i7);
                    if (i7 != 1) {
                    }
                    iVarE222.H(A30.v.I0, iMax);
                    if (!pVarC.m()) {
                    }
                    if (i4 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    if (str != null) {
                    }
                    if (s2 == 2) {
                    }
                    iVarE222.f0(new z30.h.c(aVarArr222, iMax));
                    if (lVar != null) {
                    }
                    g(outputStream, lVar2222);
                }
                for (int i14 = 0; i14 < bArrD.length; i14++) {
                    bArrD[i14] = new b30.l().a(bArrD[i14]);
                }
            }
            lVar = lVarO;
            str = strI;
            s = 1;
            iIntValue3 = 0;
            i4 = 0;
            z30.e.a[] aVarArr2222 = new z30.e.a[bArrD.length];
            i5 = 0;
            while (i5 < bArrD.length) {
            }
            s2 = s;
            i6 = iIntValue3;
            i7 = i;
            G30.l lVar22222 = new G30.l(this.a);
            G30.i iVarE2222 = lVar22222.e();
            iVarE2222.H(A30.v.n, width);
            iVarE2222.H(A30.v.o, height);
            iVarE2222.G(A30.v.V, (short) i3);
            iVarE2222.G(A30.v.q, (short) iIntValue);
            iVarE2222.G(A30.v.H0, (short) i7);
            if (i7 != 1) {
            }
            iVarE2222.H(A30.v.I0, iMax);
            if (!pVarC.m()) {
            }
            if (i4 != 0) {
            }
            if (i6 != 0) {
            }
            if (str != null) {
            }
            if (s2 == 2) {
            }
            iVarE2222.f0(new z30.h.c(aVarArr2222, iMax));
            if (lVar != null) {
            }
            g(outputStream, lVar22222);
        }
        iIntValue = 5;
        iIntValue2 = 64000;
        if (iIntValue != 2) {
            i = 1;
            i2 = 1;
            i3 = 0;
        }
        int iMax2 = java.lang.Math.max(1, iIntValue2 / ((width * i2) * i));
        bArrD = d(bufferedImage, i, i2, iMax2);
        if (iIntValue != 2) {
        }
        lVar = lVarO;
        str = strI;
        s = 1;
        iIntValue3 = 0;
        i4 = 0;
        z30.e.a[] aVarArr22222 = new z30.e.a[bArrD.length];
        i5 = 0;
        while (i5 < bArrD.length) {
        }
        s2 = s;
        i6 = iIntValue3;
        i7 = i;
        G30.l lVar222222 = new G30.l(this.a);
        G30.i iVarE22222 = lVar222222.e();
        iVarE22222.H(A30.v.n, width);
        iVarE22222.H(A30.v.o, height);
        iVarE22222.G(A30.v.V, (short) i3);
        iVarE22222.G(A30.v.q, (short) iIntValue);
        iVarE22222.G(A30.v.H0, (short) i7);
        if (i7 != 1) {
        }
        iVarE22222.H(A30.v.I0, iMax2);
        if (!pVarC.m()) {
        }
        if (i4 != 0) {
        }
        if (i6 != 0) {
        }
        if (str != null) {
        }
        if (s2 == 2) {
        }
        iVarE22222.f0(new z30.h.c(aVarArr22222, iMax2));
        if (lVar != null) {
        }
        g(outputStream, lVar222222);
    }

    public void i(b30.e eVar) throws java.io.IOException {
        j(eVar, 8L);
    }

    public void j(b30.e eVar, long j) throws java.io.IOException {
        if (this.a == java.nio.ByteOrder.LITTLE_ENDIAN) {
            eVar.write(73);
            eVar.write(73);
        } else {
            eVar.write(77);
            eVar.write(77);
        }
        eVar.d(42);
        eVar.f((int) j);
    }

    public b(java.nio.ByteOrder byteOrder) {
        this.a = byteOrder;
    }
}
