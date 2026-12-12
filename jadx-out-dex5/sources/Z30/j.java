package z30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j extends Z20.g<z30.k> implements b30.p {
    public static final java.lang.String d;
    public static final java.lang.String[] e;

    static {
        Z20.e eVar = Z20.e.TIFF;
        d = eVar.getDefaultExtension();
        e = eVar.getExtensions();
    }

    @Override // Z20.g
    public java.lang.String S() {
        return d;
    }

    public final java.awt.Rectangle W0(z30.k kVar) throws Z20.h {
        if (kVar.w()) {
            return new java.awt.Rectangle(kVar.r(), kVar.s(), kVar.q(), kVar.p());
        }
        return null;
    }

    @Override // Z20.g
    public Z20.b X(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        Z20.b bVarI = Z20.b.i();
        z30.k kVar = new z30.k();
        new z30.r(kVar.d()).s(abstractC0542a, kVar, bVarI);
        return bVarI;
    }

    public java.util.List<byte[]> X0(c30.AbstractC0542a abstractC0542a, z30.k kVar) throws Z20.h, java.io.IOException {
        z30.C1925b c1925bU = new z30.r(kVar != null && kVar.d()).u(abstractC0542a, true, Z20.b.i());
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i = 0; i < c1925bU.b.size(); i++) {
            for (z30.C1926c.a aVar : c1925bU.b.get(i).U()) {
                arrayList.add(abstractC0542a.c(aVar.a, aVar.b));
            }
        }
        return arrayList;
    }

    @Override // Z20.g
    /* renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public java.awt.image.BufferedImage C(c30.AbstractC0542a abstractC0542a, z30.k kVar) throws Z20.h, java.io.IOException {
        if (kVar == null) {
            kVar = new z30.k();
        }
        Z20.b bVarI = Z20.b.i();
        z30.r rVar = new z30.r(kVar.d());
        z30.C1925b c1925bY = rVar.y(abstractC0542a, true, bVarI);
        java.awt.image.BufferedImage bufferedImageR = c1925bY.b.get(0).R(rVar.j(), kVar);
        if (bufferedImageR != null) {
            return bufferedImageR;
        }
        throw new Z20.h("TIFF does not contain an image.");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public java.awt.image.BufferedImage Z0(z30.C1926c c1926c, java.nio.ByteOrder byteOrder, z30.k kVar) throws Z20.h, java.io.IOException {
        int[] iArrN;
        int iP;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int[] iArr;
        int i2;
        java.awt.Rectangle rectangle;
        int i3;
        int i4;
        if (c1926c.e == null) {
            throw new Z20.h("TIFF missing entries");
        }
        F30.B b = A30.v.q;
        int iW = (c1926c.g(b) != null ? c1926c.w(b) : 1) & 65535;
        int iN = c1926c.N(A30.v.n);
        int iN2 = c1926c.N(A30.v.o);
        java.awt.Rectangle rectangleW0 = W0(kVar);
        if (rectangleW0 != null) {
            if (rectangleW0.width <= 0) {
                throw new Z20.h("negative or zero subimage width");
            }
            if (rectangleW0.height <= 0) {
                throw new Z20.h("negative or zero subimage height");
            }
            if (rectangleW0.x < 0 || rectangleW0.x >= iN) {
                throw new Z20.h("subimage x is outside raster");
            }
            if (rectangleW0.x + rectangleW0.width > iN) {
                throw new Z20.h("subimage (x+width) is outside raster");
            }
            if (rectangleW0.y < 0 || rectangleW0.y >= iN2) {
                throw new Z20.h("subimage y is outside raster");
            }
            if (rectangleW0.y + rectangleW0.height > iN2) {
                throw new Z20.h("subimage (y+height) is outside raster");
            }
        }
        z30.f fVarG = c1926c.g(A30.v.H0);
        int iO = fVarG != null ? fVarG.o() : 1;
        boolean z4 = false;
        int[] iArr2 = {1};
        z30.f fVarG2 = c1926c.g(A30.v.p);
        if (fVarG2 != null) {
            iArrN = fVarG2.n();
            iP = fVarG2.p();
        } else {
            iArrN = iArr2;
            iP = iO;
        }
        z30.f fVarG3 = c1926c.g(A30.v.p1);
        int iP2 = fVarG3 != null ? fVarG3.p() : -1;
        if (iO != iArrN.length) {
            throw new Z20.h("Tiff: samplesPerPixel (" + iO + ")!=fBitsPerSample.length (" + iArrN.length + ")");
        }
        int iW2 = c1926c.w(A30.v.V) & 65535;
        if (iW2 == 2 && iO == 4) {
            z30.f fVarG4 = c1926c.g(A30.v.I1);
            if (fVarG4 != null) {
                int iO2 = fVarG4.o();
                if (iO2 == 1) {
                    z = true;
                    z4 = true;
                } else if (iO2 == 2) {
                    z = false;
                    z4 = true;
                }
            }
        } else {
            z = false;
        }
        D30.a aVarM = kVar.m();
        if (aVarM == null) {
            z3 = z4;
            z2 = z;
            i = 2;
            rectangle = rectangleW0;
            i3 = iW2;
            iArr = iArrN;
            i2 = iP;
            aVarM = f1(c1926c, iW2, iP, iArrN, iP2, iO, iN, iN2);
        } else {
            z2 = z;
            z3 = z4;
            i = 2;
            iArr = iArrN;
            i2 = iP;
            rectangle = rectangleW0;
            i3 = iW2;
        }
        D30.a aVar = aVarM;
        z30.f fVarG5 = c1926c.g(A30.v.O0);
        A30.u uVarLenientValueOf = fVarG5 == null ? A30.u.CHUNKY : A30.u.lenientValueOf(fVarG5.o());
        if (uVarLenientValueOf != A30.u.PLANAR) {
            i4 = i2;
        } else {
            if (i3 != i || (i4 = i2) != 24) {
                throw new Z20.h("For planar configuration 2, only 24 bit RGB is currently supported");
            }
            if (c1926c.g(A30.v.x0) == null) {
                throw new Z20.h("For planar configuration 2, only strips-organization is supported");
            }
        }
        return c1926c.T().c(c1926c, aVar, i4, iArr, iP2, iO, iN, iN2, iW, uVarLenientValueOf, byteOrder).f(rectangle, z3, z2).c();
    }

    @Override // Z20.g
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public z30.k V() {
        return new z30.k();
    }

    @Override // b30.p
    public java.lang.String b(c30.AbstractC0542a abstractC0542a, b30.q qVar) throws Z20.h, java.io.IOException {
        if (qVar == null) {
            qVar = new b30.q();
        }
        byte[] bArrX = new z30.r(qVar.d()).u(abstractC0542a, false, Z20.b.i()).b.get(0).x(A30.v.n2, false);
        if (bArrX == null) {
            return null;
        }
        return new java.lang.String(bArrX, java.nio.charset.StandardCharsets.UTF_8);
    }

    @Override // Z20.g
    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public byte[] l0(c30.AbstractC0542a abstractC0542a, z30.k kVar) throws Z20.h, java.io.IOException {
        return new z30.r(kVar != null && kVar.d()).y(abstractC0542a, false, Z20.b.i()).b.get(0).x(A30.t.d, false);
    }

    @Override // Z20.g
    /* renamed from: c1, reason: merged with bridge method [inline-methods] */
    public Z20.f H0(c30.AbstractC0542a abstractC0542a, z30.k kVar) throws Z20.h, java.io.IOException {
        int iRound;
        int i;
        float f;
        float f2;
        Z20.f.b bVar;
        int iRound2;
        float f3;
        z30.C1925b c1925bU = new z30.r(kVar != null && kVar.d()).u(abstractC0542a, false, Z20.b.i());
        z30.C1926c c1926c = c1925bU.b.get(0);
        z30.f fVarH = c1926c.h(A30.v.n, true);
        z30.f fVarH2 = c1926c.h(A30.v.o, true);
        if (fVarH == null || fVarH2 == null) {
            throw new Z20.h("TIFF image missing size info.");
        }
        int iO = fVarH2.o();
        int iO2 = fVarH.o();
        z30.f fVarG = c1926c.g(A30.v.f1);
        int iO3 = (fVarG == null || fVarG.x() == null) ? 2 : fVarG.o();
        double d2 = iO3 != 2 ? iO3 != 3 ? -1.0d : 2.54d : 1.0d;
        if (d2 > 0.0d) {
            z30.f fVarG2 = c1926c.g(A30.v.M0);
            z30.f fVarG3 = c1926c.g(A30.v.N0);
            if (fVarG2 == null || fVarG2.x() == null) {
                iRound2 = -1;
                f3 = -1.0f;
            } else {
                double dK = fVarG2.k() * d2;
                iRound2 = (int) java.lang.Math.round(dK);
                f3 = (float) (iO2 / dK);
            }
            if (fVarG3 == null || fVarG3.x() == null) {
                i = iRound2;
                f2 = f3;
                iRound = -1;
                f = -1.0f;
            } else {
                double dK2 = fVarG3.k() * d2;
                i = iRound2;
                f2 = f3;
                iRound = (int) java.lang.Math.round(dK2);
                f = (float) (iO / dK2);
            }
        } else {
            iRound = -1;
            i = -1;
            f = -1.0f;
            f2 = -1.0f;
        }
        z30.f fVarG4 = c1926c.g(A30.v.p);
        int iP = (fVarG4 == null || fVarG4.x() == null) ? 1 : fVarG4.p();
        java.util.List<z30.f> list = c1926c.e;
        java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
        java.util.Iterator<z30.f> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        Z20.e eVar = Z20.e.TIFF;
        int size = c1925bU.b.size();
        java.lang.String str = "Tiff v." + c1925bU.a.e;
        boolean z = c1926c.g(A30.v.v1) != null;
        Z20.f.a aVar = Z20.f.a.RGB;
        F30.B b = A30.v.q;
        int iW = 65535 & (c1926c.g(b) != null ? c1926c.w(b) : (short) 1);
        if (iW == 32771) {
            bVar = Z20.f.b.NONE;
        } else if (iW != 32773) {
            switch (iW) {
                case 1:
                    bVar = Z20.f.b.NONE;
                    break;
                case 2:
                    bVar = Z20.f.b.CCITT_1D;
                    break;
                case 3:
                    bVar = Z20.f.b.CCITT_GROUP_3;
                    break;
                case 4:
                    bVar = Z20.f.b.CCITT_GROUP_4;
                    break;
                case 5:
                    bVar = Z20.f.b.LZW;
                    break;
                case 6:
                    bVar = Z20.f.b.JPEG;
                    break;
                default:
                    bVar = Z20.f.b.UNKNOWN;
                    break;
            }
        } else {
            bVar = Z20.f.b.PACKBITS;
        }
        return new Z20.f(str, iP, arrayList, eVar, "TIFF Tag-based Image File Format", iO, "image/tiff", size, iRound, f, i, f2, iO2, false, false, z, aVar, bVar);
    }

    @Override // Z20.g
    /* renamed from: d1, reason: merged with bridge method [inline-methods] */
    public java.awt.Dimension K0(c30.AbstractC0542a abstractC0542a, z30.k kVar) throws Z20.h, java.io.IOException {
        z30.C1926c c1926c = new z30.r(kVar != null && kVar.d()).y(abstractC0542a, false, Z20.b.i()).b.get(0);
        z30.f fVarH = c1926c.h(A30.v.n, true);
        z30.f fVarH2 = c1926c.h(A30.v.o, true);
        if (fVarH == null || fVarH2 == null) {
            throw new Z20.h("TIFF image missing size info.");
        }
        return new java.awt.Dimension(fVarH.o(), fVarH2.o());
    }

    @Override // Z20.g
    /* renamed from: e1, reason: merged with bridge method [inline-methods] */
    public b30.k Q0(c30.AbstractC0542a abstractC0542a, z30.k kVar) throws Z20.h, java.io.IOException {
        if (kVar == null) {
            kVar = V();
        }
        Z20.b bVarI = Z20.b.i();
        z30.r rVar = new z30.r(kVar.d());
        z30.C1925b c1925bS = rVar.s(abstractC0542a, kVar, bVarI);
        java.util.List<z30.C1926c> list = c1925bS.b;
        z30.i iVar = new z30.i(c1925bS);
        for (z30.C1926c c1926c : list) {
            z30.i.a aVar = new z30.i.a(rVar.j(), c1926c);
            java.util.Iterator<z30.f> it = c1926c.j().iterator();
            while (it.hasNext()) {
                aVar.e(it.next());
            }
            iVar.b(aVar);
        }
        return iVar;
    }

    public final D30.a f1(z30.C1926c c1926c, int i, int i2, int[] iArr, int i3, int i4, int i5, int i6) throws Z20.h {
        if (i == 0 || i == 1) {
            return new D30.b(i4, iArr, i3, i5, i6, i == 0);
        }
        if (i == 2) {
            return new D30.g(i4, iArr, i3, i5, i6);
        }
        if (i == 3) {
            int[] iArrN = c1926c.h(A30.v.v1, true).n();
            int i7 = (1 << i2) * 3;
            if (iArrN.length == i7) {
                return new D30.f(i4, iArr, i3, i5, i6, iArrN);
            }
            throw new Z20.h("Tiff: fColorMap.length (" + iArrN.length + ")!=expectedColormapSize (" + i7 + ")");
        }
        if (i == 5) {
            return new D30.d(i4, iArr, i3, i5, i6);
        }
        if (i == 6) {
            return new D30.h(i4, iArr, i3, i5, i6);
        }
        if (i == 8) {
            return new D30.c(i4, iArr, i3, i5, i6);
        }
        switch (i) {
            case A30.v.h0 /* 32844 */:
            case A30.v.i0 /* 32845 */:
                return new D30.e(i4, iArr, i3, i5, i6);
            default:
                throw new Z20.h("TIFF: Unknown fPhotometricInterpretation: " + i);
        }
    }

    public z30.l g1(z30.C1926c c1926c, java.nio.ByteOrder byteOrder, z30.k kVar) throws Z20.h, java.io.IOException {
        int[] iArrN;
        int iP;
        if (c1926c.e == null) {
            throw new Z20.h("TIFF missing entries");
        }
        z30.k kVarV = kVar == null ? V() : kVar;
        short[] sArrI = c1926c.I(A30.v.L1, true);
        if (sArrI == null || sArrI.length < 1) {
            throw new Z20.h("Directory does not specify numeric raster data");
        }
        z30.f fVarG = c1926c.g(A30.v.H0);
        int iO = fVarG != null ? fVarG.o() : 1;
        int[] iArr = {1};
        z30.f fVarG2 = c1926c.g(A30.v.p);
        if (fVarG2 != null) {
            iArrN = fVarG2.n();
            iP = fVarG2.p();
        } else {
            iArrN = iArr;
            iP = iO;
        }
        F30.B b = A30.v.q;
        int iW = (c1926c.g(b) != null ? c1926c.w(b) : 1) & 65535;
        int iN = c1926c.N(A30.v.n);
        int iN2 = c1926c.N(A30.v.o);
        java.awt.Rectangle rectangleW0 = W0(kVarV);
        if (rectangleW0 != null) {
            if (rectangleW0.width <= 0) {
                throw new Z20.h("negative or zero subimage width");
            }
            if (rectangleW0.height <= 0) {
                throw new Z20.h("negative or zero subimage height");
            }
            if (rectangleW0.x < 0 || rectangleW0.x >= iN) {
                throw new Z20.h("subimage x is outside raster");
            }
            if (rectangleW0.x + rectangleW0.width > iN) {
                throw new Z20.h("subimage (x+width) is outside raster");
            }
            if (rectangleW0.y < 0 || rectangleW0.y >= iN2) {
                throw new Z20.h("subimage y is outside raster");
            }
            if (rectangleW0.y + rectangleW0.height > iN2) {
                throw new Z20.h("subimage (y+height) is outside raster");
            }
            if (rectangleW0.x == 0 && rectangleW0.y == 0 && rectangleW0.width == iN && rectangleW0.height == iN2) {
                rectangleW0 = null;
            }
        }
        z30.f fVarG3 = c1926c.g(A30.v.p1);
        int iP2 = fVarG3 != null ? fVarG3.p() : -1;
        z30.f fVarG4 = c1926c.g(A30.v.O0);
        A30.u uVarLenientValueOf = fVarG4 == null ? A30.u.CHUNKY : A30.u.lenientValueOf(fVarG4.o());
        short s = sArrI[0];
        if (s == 3) {
            int i = iArrN[0];
            if (i != 32 && i != 64) {
                throw new Z20.h("TIFF floating-point data uses unsupported bits-per-sample: " + iArrN[0]);
            }
            if (iP2 != -1 && iP2 != 1 && iP2 != 3) {
                throw new Z20.h("TIFF floating-point data uses unsupported horizontal-differencing predictor");
            }
        } else {
            if (s != 2) {
                throw new Z20.h("TIFF does not provide a supported raster-data format");
            }
            if (iO != 1) {
                throw new Z20.h("TIFF integer data uses unsupported samples per pixel: " + iO);
            }
            if (iP != 16 && iP != 32) {
                throw new Z20.h("TIFF integer data uses unsupported bits-per-pixel: " + iP);
            }
            if (iP2 != -1 && iP2 != 1 && iP2 != 2) {
                throw new Z20.h("TIFF integer data uses unsupported horizontal-differencing predictor");
            }
        }
        int i2 = iO;
        return c1926c.T().c(c1926c, new D30.b(i2, iArrN, iP2, iN, iN2, false), iP, iArrN, iP2, i2, iN, iN2, iW, uVarLenientValueOf, byteOrder).g(rectangleW0);
    }

    @Override // Z20.g
    public java.lang.String getName() {
        return "Tiff-Custom";
    }

    @Override // Z20.g
    /* renamed from: h1, reason: merged with bridge method [inline-methods] */
    public void V0(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, z30.k kVar) throws Z20.i, java.io.IOException {
        if (kVar == null) {
            kVar = new z30.k();
        }
        new G30.f().h(bufferedImage, outputStream, kVar);
    }

    @Override // Z20.g
    public boolean v(java.io.PrintWriter printWriter, c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        try {
            printWriter.println("tiff.dumpImageFile");
            Z20.f fVarF0 = F0(abstractC0542a);
            if (fVarF0 == null) {
                printWriter.println("");
                return false;
            }
            fVarF0.s(printWriter, "");
            printWriter.println("");
            java.util.List<z30.C1926c> list = new z30.r(true).s(abstractC0542a, new z30.k(), Z20.b.i()).b;
            if (list == null) {
                printWriter.println("");
                return false;
            }
            for (int i = 0; i < list.size(); i++) {
                java.util.List<z30.f> list2 = list.get(i).e;
                if (list2 == null) {
                    printWriter.println("");
                    return false;
                }
                java.util.Iterator<z30.f> it = list2.iterator();
                while (it.hasNext()) {
                    it.next().c(printWriter, java.lang.Integer.toString(i));
                }
            }
            printWriter.println("");
            printWriter.println("");
            return true;
        } catch (java.lang.Throwable th) {
            printWriter.println("");
            throw th;
        }
    }

    @Override // Z20.g
    public java.lang.String[] w() {
        return e;
    }

    @Override // Z20.g
    public Z20.d[] x() {
        return new Z20.d[]{Z20.e.TIFF};
    }

    @Override // Z20.g
    public java.util.List<java.awt.image.BufferedImage> y(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        Z20.b bVarI = Z20.b.i();
        z30.r rVar = new z30.r(true);
        z30.C1925b c1925bU = rVar.u(abstractC0542a, true, bVarI);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i = 0; i < c1925bU.b.size(); i++) {
            java.awt.image.BufferedImage bufferedImageR = c1925bU.b.get(i).R(rVar.j(), null);
            if (bufferedImageR != null) {
                arrayList.add(bufferedImageR);
            }
        }
        return arrayList;
    }
}
