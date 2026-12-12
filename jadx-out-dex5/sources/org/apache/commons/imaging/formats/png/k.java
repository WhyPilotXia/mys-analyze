package org.apache.commons.imaging.formats.png;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k extends Z20.g<org.apache.commons.imaging.formats.png.l> implements b30.p {
    public static final java.util.logging.Logger d = java.util.logging.Logger.getLogger(org.apache.commons.imaging.formats.png.k.class.getName());
    public static final java.lang.String e;
    public static final java.lang.String[] f;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[org.apache.commons.imaging.formats.png.e.values().length];
            b = iArr;
            try {
                iArr[org.apache.commons.imaging.formats.png.e.NONE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                b[org.apache.commons.imaging.formats.png.e.ADAM7.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[org.apache.commons.imaging.formats.png.g.values().length];
            a = iArr2;
            try {
                iArr2[org.apache.commons.imaging.formats.png.g.GREYSCALE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                a[org.apache.commons.imaging.formats.png.g.TRUE_COLOR.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                a[org.apache.commons.imaging.formats.png.g.INDEXED_COLOR.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                a[org.apache.commons.imaging.formats.png.g.GREYSCALE_WITH_ALPHA.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                a[org.apache.commons.imaging.formats.png.g.TRUE_COLOR_WITH_ALPHA.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
        }
    }

    static {
        Z20.e eVar = Z20.e.PNG;
        e = eVar.getDefaultExtension();
        f = eVar.getExtensions();
    }

    public static java.lang.String Y0(int i) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append((char) ((i >> 24) & 255));
        sb.append((char) ((i >> 16) & 255));
        sb.append((char) ((i >> 8) & 255));
        sb.append((char) (i & 255));
        return sb.toString();
    }

    @Override // Z20.g
    public java.lang.String S() {
        return e;
    }

    public final java.util.List<r30.C1514a> W0(java.util.List<r30.C1514a> list, org.apache.commons.imaging.formats.png.b bVar) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (r30.C1514a c1514a : list) {
            if (c1514a.d == bVar.value) {
                arrayList.add(c1514a);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01de  */
    @Override // Z20.g
    /* renamed from: X0, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public java.awt.image.BufferedImage C(c30.AbstractC0542a abstractC0542a, org.apache.commons.imaging.formats.png.l lVar) throws Z20.h, java.io.IOException {
        org.apache.commons.imaging.formats.png.d dVar;
        org.apache.commons.imaging.formats.png.o qVar;
        org.apache.commons.imaging.formats.png.b bVar = org.apache.commons.imaging.formats.png.b.IHDR;
        org.apache.commons.imaging.formats.png.b bVar2 = org.apache.commons.imaging.formats.png.b.PLTE;
        org.apache.commons.imaging.formats.png.b bVar3 = org.apache.commons.imaging.formats.png.b.IDAT;
        java.util.List<r30.C1514a> listI1 = i1(abstractC0542a, new org.apache.commons.imaging.formats.png.b[]{bVar, bVar2, bVar3, org.apache.commons.imaging.formats.png.b.tRNS, org.apache.commons.imaging.formats.png.b.iCCP, org.apache.commons.imaging.formats.png.b.gAMA, org.apache.commons.imaging.formats.png.b.sRGB}, false);
        if (listI1.isEmpty()) {
            throw new Z20.h("PNG: no chunks");
        }
        java.util.List<r30.C1514a> listW0 = W0(listI1, bVar);
        if (listW0.size() != 1) {
            throw new Z20.h("PNG contains more than one Header");
        }
        r30.C1518e c1518e = (r30.C1518e) listW0.get(0);
        java.util.List<r30.C1514a> listW02 = W0(listI1, bVar2);
        if (listW02.size() > 1) {
            throw new Z20.h("PNG contains more than one Palette");
        }
        java.awt.color.ICC_Profile iCC_Profile = null;
        r30.C1521h c1521h = listW02.size() == 1 ? (r30.C1521h) listW02.get(0) : null;
        java.util.List<r30.C1514a> listW03 = W0(listI1, bVar3);
        if (listW03.isEmpty()) {
            throw new Z20.h("PNG missing image data");
        }
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        java.util.Iterator<r30.C1514a> it = listW03.iterator();
        while (it.hasNext()) {
            byteArrayOutputStream.write(((r30.C1517d) it.next()).o());
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        java.util.List<r30.C1514a> listW04 = W0(listI1, org.apache.commons.imaging.formats.png.b.tRNS);
        t30.AbstractC1587a abstractC1587aF1 = !listW04.isEmpty() ? f1(c1518e.o, listW04.get(0)) : null;
        java.util.List<r30.C1514a> listW05 = W0(listI1, org.apache.commons.imaging.formats.png.b.sRGB);
        java.util.List<r30.C1514a> listW06 = W0(listI1, org.apache.commons.imaging.formats.png.b.gAMA);
        java.util.List<r30.C1514a> listW07 = W0(listI1, org.apache.commons.imaging.formats.png.b.iCCP);
        if (listW05.size() > 1) {
            throw new Z20.h("PNG: unexpected sRGB chunk");
        }
        if (listW06.size() > 1) {
            throw new Z20.h("PNG: unexpected gAMA chunk");
        }
        if (listW07.size() > 1) {
            throw new Z20.h("PNG: unexpected iCCP chunk");
        }
        if (listW05.size() != 1) {
            if (listW07.size() == 1) {
                java.util.logging.Logger logger = d;
                if (logger.isLoggable(java.util.logging.Level.FINEST)) {
                    logger.finest("iCCP.");
                }
                try {
                    dVar = null;
                    iCC_Profile = java.awt.color.ICC_Profile.getInstance(((r30.C1516c) listW07.get(0)).r());
                } catch (java.lang.IllegalArgumentException e2) {
                    throw new Z20.h("The image data does not correspond to a valid ICC Profile", e2);
                }
            } else if (listW06.size() == 1) {
                double dR = ((r30.C1515b) listW06.get(0)).r();
                org.apache.commons.imaging.formats.png.d dVar2 = java.lang.Math.abs(1.0d - dR) >= 0.5d ? new org.apache.commons.imaging.formats.png.d(dR, 1.0d) : null;
                if (dVar2 != null && c1521h != null) {
                    c1521h.r(dVar2);
                }
                dVar = dVar2;
            }
            int i = c1518e.l;
            int i2 = c1518e.m;
            org.apache.commons.imaging.formats.png.g gVar = c1518e.o;
            int i3 = c1518e.n;
            if (c1518e.q == 0) {
                throw new Z20.h("PNG: unknown FilterMethod: " + c1518e.q);
            }
            int samplesPerPixel = i3 * gVar.getSamplesPerPixel();
            boolean z = gVar.hasAlpha() || abstractC1587aF1 != null;
            java.awt.image.BufferedImage bufferedImageA = gVar.isGreyscale() ? R(lVar).a(i, i2, z) : R(lVar).b(i, i2, z);
            java.util.zip.InflaterInputStream inflaterInputStream = new java.util.zip.InflaterInputStream(new java.io.ByteArrayInputStream(byteArray));
            int i4 = org.apache.commons.imaging.formats.png.k.a.b[c1518e.r.ordinal()];
            if (i4 == 1) {
                qVar = new org.apache.commons.imaging.formats.png.q(i, i2, inflaterInputStream, bufferedImageA, gVar, i3, samplesPerPixel, c1521h, dVar, abstractC1587aF1);
            } else {
                if (i4 != 2) {
                    throw new Z20.h("Unknown InterlaceMethod: " + c1518e.r);
                }
                qVar = new org.apache.commons.imaging.formats.png.p(i, i2, inflaterInputStream, bufferedImageA, gVar, i3, samplesPerPixel, c1521h, dVar, abstractC1587aF1);
            }
            qVar.a();
            if (iCC_Profile == null || new K30.d().v(iCC_Profile)) {
                return bufferedImageA;
            }
            return new Z20.a().a(bufferedImageA, new java.awt.color.ICC_ColorSpace(iCC_Profile), java.awt.image.ColorModel.getRGBdefault().getColorSpace());
        }
        java.util.logging.Logger logger2 = d;
        if (logger2.isLoggable(java.util.logging.Level.FINEST)) {
            logger2.finest("sRGB, no color management necessary.");
        }
        dVar = null;
        int i5 = c1518e.l;
        int i22 = c1518e.m;
        org.apache.commons.imaging.formats.png.g gVar2 = c1518e.o;
        int i32 = c1518e.n;
        if (c1518e.q == 0) {
        }
    }

    public java.util.List<java.lang.String> Z0(java.io.InputStream inputStream) throws Z20.h, java.io.IOException {
        java.util.List<r30.C1514a> listJ1 = j1(inputStream, null, false);
        java.util.ArrayList arrayList = new java.util.ArrayList(listJ1.size());
        java.util.Iterator<r30.C1514a> it = listJ1.iterator();
        while (it.hasNext()) {
            arrayList.add(Y0(it.next().d));
        }
        return arrayList;
    }

    @Override // Z20.g
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public org.apache.commons.imaging.formats.png.l V() {
        return new org.apache.commons.imaging.formats.png.l();
    }

    @Override // b30.p
    public java.lang.String b(c30.AbstractC0542a abstractC0542a, b30.q qVar) throws Z20.h, java.io.IOException {
        java.util.List<r30.C1514a> listI1 = i1(abstractC0542a, new org.apache.commons.imaging.formats.png.b[]{org.apache.commons.imaging.formats.png.b.iTXt}, false);
        if (listI1.isEmpty()) {
            return null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<r30.C1514a> it = listI1.iterator();
        while (it.hasNext()) {
            r30.C1519f c1519f = (r30.C1519f) it.next();
            if (c1519f.s().equals(org.apache.commons.imaging.formats.png.h.e)) {
                arrayList.add(c1519f);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() <= 1) {
            return ((r30.C1519f) arrayList.get(0)).u();
        }
        throw new Z20.h("PNG contains more than one XMP chunk.");
    }

    @Override // Z20.g
    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public byte[] l0(c30.AbstractC0542a abstractC0542a, org.apache.commons.imaging.formats.png.l lVar) throws Z20.h, java.io.IOException {
        java.util.List<r30.C1514a> listI1 = i1(abstractC0542a, new org.apache.commons.imaging.formats.png.b[]{org.apache.commons.imaging.formats.png.b.iCCP}, true);
        if (listI1.isEmpty()) {
            return null;
        }
        if (listI1.size() <= 1) {
            return ((r30.C1516c) listI1.get(0)).r();
        }
        throw new Z20.h("PNG contains more than one ICC Profile ");
    }

    @Override // Z20.g
    /* renamed from: c1, reason: merged with bridge method [inline-methods] */
    public Z20.f H0(c30.AbstractC0542a abstractC0542a, org.apache.commons.imaging.formats.png.l lVar) throws Z20.h, java.io.IOException {
        r30.C1518e c1518e;
        int i;
        float f2;
        float f3;
        int iRound;
        int i2;
        Z20.f.a aVar;
        org.apache.commons.imaging.formats.png.b bVar = org.apache.commons.imaging.formats.png.b.IHDR;
        org.apache.commons.imaging.formats.png.b bVar2 = org.apache.commons.imaging.formats.png.b.pHYs;
        org.apache.commons.imaging.formats.png.b bVar3 = org.apache.commons.imaging.formats.png.b.sCAL;
        org.apache.commons.imaging.formats.png.b bVar4 = org.apache.commons.imaging.formats.png.b.tEXt;
        org.apache.commons.imaging.formats.png.b bVar5 = org.apache.commons.imaging.formats.png.b.zTXt;
        org.apache.commons.imaging.formats.png.b bVar6 = org.apache.commons.imaging.formats.png.b.tRNS;
        org.apache.commons.imaging.formats.png.b bVar7 = org.apache.commons.imaging.formats.png.b.PLTE;
        org.apache.commons.imaging.formats.png.b bVar8 = org.apache.commons.imaging.formats.png.b.iTXt;
        java.util.List<r30.C1514a> listI1 = i1(abstractC0542a, new org.apache.commons.imaging.formats.png.b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8}, false);
        if (listI1.isEmpty()) {
            throw new Z20.h("PNG: no chunks");
        }
        java.util.List<r30.C1514a> listW0 = W0(listI1, bVar);
        if (listW0.size() != 1) {
            throw new Z20.h("PNG contains more than one Header");
        }
        r30.C1518e c1518e2 = (r30.C1518e) listW0.get(0);
        boolean zHasAlpha = !W0(listI1, bVar6).isEmpty() ? true : c1518e2.o.hasAlpha();
        java.util.List<r30.C1514a> listW02 = W0(listI1, bVar2);
        if (listW02.size() > 1) {
            throw new Z20.h("PNG contains more than one pHYs: " + listW02.size());
        }
        r30.C1520g c1520g = listW02.size() == 1 ? (r30.C1520g) listW02.get(0) : null;
        org.apache.commons.imaging.formats.png.f fVarA = org.apache.commons.imaging.formats.png.f.f;
        java.util.List<r30.C1514a> listW03 = W0(listI1, bVar3);
        if (listW03.size() > 1) {
            throw new Z20.h("PNG contains more than one sCAL:" + listW03.size());
        }
        if (listW03.size() == 1) {
            r30.C1522i c1522i = (r30.C1522i) listW03.get(0);
            fVarA = c1522i.n == 1 ? org.apache.commons.imaging.formats.png.f.a(c1522i.l, c1522i.m) : org.apache.commons.imaging.formats.png.f.b(c1522i.l, c1522i.m);
        }
        org.apache.commons.imaging.formats.png.f fVar = fVarA;
        java.util.List<r30.C1514a> listW04 = W0(listI1, bVar4);
        java.util.List<r30.C1514a> listW05 = W0(listI1, bVar5);
        java.util.List<r30.C1514a> listW06 = W0(listI1, bVar8);
        int size = listW04.size() + listW05.size() + listW06.size();
        java.util.ArrayList arrayList = new java.util.ArrayList(size);
        java.util.ArrayList arrayList2 = new java.util.ArrayList(size);
        java.util.Iterator<r30.C1514a> it = listW04.iterator();
        while (it.hasNext()) {
            r30.C1523j c1523j = (r30.C1523j) it.next();
            arrayList.add(c1523j.l + ": " + c1523j.m);
            arrayList2.add(c1523j.r());
        }
        java.util.Iterator<r30.C1514a> it2 = listW05.iterator();
        while (it2.hasNext()) {
            r30.C1524k c1524k = (r30.C1524k) it2.next();
            arrayList.add(c1524k.l + ": " + c1524k.m);
            arrayList2.add(c1524k.r());
        }
        java.util.Iterator<r30.C1514a> it3 = listW06.iterator();
        while (it3.hasNext()) {
            r30.C1519f c1519f = (r30.C1519f) it3.next();
            arrayList.add(c1519f.l + ": " + c1519f.m);
            arrayList2.add(c1519f.r());
        }
        int samplesPerPixel = c1518e2.n * c1518e2.o.getSamplesPerPixel();
        Z20.e eVar = Z20.e.PNG;
        int i3 = c1518e2.m;
        int i4 = c1518e2.l;
        boolean zIsProgressive = c1518e2.r.isProgressive();
        if (c1520g == null || c1520g.n != 1) {
            c1518e = c1518e2;
            i = i3;
            f2 = -1.0f;
            f3 = -1.0f;
            iRound = -1;
            i2 = -1;
        } else {
            int iRound2 = (int) java.lang.Math.round(c1520g.l * 0.0254d);
            c1518e = c1518e2;
            i = i3;
            f3 = (float) (i4 / (c1520g.l * 0.0254d));
            iRound = (int) java.lang.Math.round(c1520g.m * 0.0254d);
            f2 = (float) (i3 / (c1520g.m * 0.0254d));
            i2 = iRound2;
        }
        boolean z = W0(listI1, org.apache.commons.imaging.formats.png.b.PLTE).size() > 1;
        r30.C1518e c1518e3 = c1518e;
        int i5 = org.apache.commons.imaging.formats.png.k.a.a[c1518e3.o.ordinal()];
        if (i5 == 1) {
            aVar = Z20.f.a.GRAYSCALE;
        } else {
            if (i5 != 2 && i5 != 3) {
                if (i5 != 4) {
                    if (i5 != 5) {
                        throw new Z20.h("Png: Unknown ColorType: " + c1518e3.o);
                    }
                }
                aVar = Z20.f.a.GRAYSCALE;
            }
            aVar = Z20.f.a.RGB;
        }
        return new org.apache.commons.imaging.formats.png.j("Png", samplesPerPixel, arrayList, eVar, "PNG Portable Network Graphics", i, "image/png", 1, iRound, f2, i2, f3, i4, zIsProgressive, zHasAlpha, z, aVar, Z20.f.b.PNG_FILTER, arrayList2, fVar);
    }

    @Override // Z20.g
    /* renamed from: d1, reason: merged with bridge method [inline-methods] */
    public java.awt.Dimension K0(c30.AbstractC0542a abstractC0542a, org.apache.commons.imaging.formats.png.l lVar) throws Z20.h, java.io.IOException {
        java.util.List<r30.C1514a> listI1 = i1(abstractC0542a, new org.apache.commons.imaging.formats.png.b[]{org.apache.commons.imaging.formats.png.b.IHDR}, true);
        if (listI1.isEmpty()) {
            throw new Z20.h("Png: No chunks");
        }
        if (listI1.size() > 1) {
            throw new Z20.h("PNG contains more than one Header");
        }
        r30.C1518e c1518e = (r30.C1518e) listI1.get(0);
        return new java.awt.Dimension(c1518e.l, c1518e.m);
    }

    @Override // Z20.g
    /* renamed from: e1, reason: merged with bridge method [inline-methods] */
    public b30.k Q0(c30.AbstractC0542a abstractC0542a, org.apache.commons.imaging.formats.png.l lVar) throws Z20.h, java.io.IOException {
        java.util.List<r30.C1514a> listI1 = i1(abstractC0542a, new org.apache.commons.imaging.formats.png.b[]{org.apache.commons.imaging.formats.png.b.tEXt, org.apache.commons.imaging.formats.png.b.zTXt}, false);
        if (listI1.isEmpty()) {
            return null;
        }
        b30.i iVar = new b30.i();
        java.util.Iterator<r30.C1514a> it = listI1.iterator();
        while (it.hasNext()) {
            r30.AbstractC1525l abstractC1525l = (r30.AbstractC1525l) it.next();
            iVar.c(abstractC1525l.s(), abstractC1525l.u());
        }
        return iVar;
    }

    public final t30.AbstractC1587a f1(org.apache.commons.imaging.formats.png.g gVar, r30.C1514a c1514a) throws Z20.h, java.io.IOException {
        int i = org.apache.commons.imaging.formats.png.k.a.a[gVar.ordinal()];
        if (i == 1) {
            return new t30.C1588b(c1514a.o());
        }
        if (i == 2) {
            return new t30.C1590d(c1514a.o());
        }
        if (i == 3) {
            return new t30.C1589c(c1514a.o());
        }
        throw new Z20.h("Simple Transparency not compatible with ColorType: " + gVar);
    }

    public boolean g1(c30.AbstractC0542a abstractC0542a, org.apache.commons.imaging.formats.png.b bVar) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            k1(inputStreamF);
            boolean z = !j1(inputStreamF, new org.apache.commons.imaging.formats.png.b[]{bVar}, true).isEmpty();
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return z;
        } catch (java.lang.Throwable th) {
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // Z20.g
    public java.lang.String getName() {
        return "Png-Custom";
    }

    public final boolean h1(int i, org.apache.commons.imaging.formats.png.b[] bVarArr) {
        if (bVarArr == null) {
            return true;
        }
        for (org.apache.commons.imaging.formats.png.b bVar : bVarArr) {
            if (bVar.value == i) {
                return true;
            }
        }
        return false;
    }

    public final java.util.List<r30.C1514a> i1(c30.AbstractC0542a abstractC0542a, org.apache.commons.imaging.formats.png.b[] bVarArr, boolean z) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            k1(inputStreamF);
            java.util.List<r30.C1514a> listJ1 = j1(inputStreamF, bVarArr, z);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return listJ1;
        } catch (java.lang.Throwable th) {
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final java.util.List<r30.C1514a> j1(java.io.InputStream inputStream, org.apache.commons.imaging.formats.png.b[] bVarArr, boolean z) throws Z20.h, java.io.IOException {
        int iO;
        byte[] bArrU;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        do {
            int iO2 = b30.C0522d.o("Length", inputStream, "Not a Valid PNG File", j());
            if (iO2 < 0) {
                throw new Z20.h("Invalid PNG chunk length: " + iO2);
            }
            iO = b30.C0522d.o("ChunkType", inputStream, "Not a Valid PNG File", j());
            java.util.logging.Logger logger = d;
            java.util.logging.Level level = java.util.logging.Level.FINEST;
            if (logger.isLoggable(level)) {
                b30.C0522d.k("ChunkType", iO);
                f("Length", iO2, 4);
            }
            boolean zH1 = h1(iO, bVarArr);
            if (zH1) {
                bArrU = b30.C0522d.u("Chunk Data", inputStream, iO2, "Not a Valid PNG File: Couldn't read Chunk Data.");
            } else {
                b30.C0522d.y(inputStream, iO2, "Not a Valid PNG File");
                bArrU = null;
            }
            if (logger.isLoggable(level) && bArrU != null) {
                f("bytes", bArrU.length, 4);
            }
            int iO3 = b30.C0522d.o("CRC", inputStream, "Not a Valid PNG File", j());
            if (zH1) {
                if (iO == org.apache.commons.imaging.formats.png.b.iCCP.value) {
                    arrayList.add(new r30.C1516c(iO2, iO, iO3, bArrU));
                } else if (iO == org.apache.commons.imaging.formats.png.b.tEXt.value) {
                    arrayList.add(new r30.C1523j(iO2, iO, iO3, bArrU));
                } else if (iO == org.apache.commons.imaging.formats.png.b.zTXt.value) {
                    arrayList.add(new r30.C1524k(iO2, iO, iO3, bArrU));
                } else if (iO == org.apache.commons.imaging.formats.png.b.IHDR.value) {
                    arrayList.add(new r30.C1518e(iO2, iO, iO3, bArrU));
                } else if (iO == org.apache.commons.imaging.formats.png.b.PLTE.value) {
                    arrayList.add(new r30.C1521h(iO2, iO, iO3, bArrU));
                } else if (iO == org.apache.commons.imaging.formats.png.b.pHYs.value) {
                    arrayList.add(new r30.C1520g(iO2, iO, iO3, bArrU));
                } else if (iO == org.apache.commons.imaging.formats.png.b.sCAL.value) {
                    arrayList.add(new r30.C1522i(iO2, iO, iO3, bArrU));
                } else if (iO == org.apache.commons.imaging.formats.png.b.IDAT.value) {
                    arrayList.add(new r30.C1517d(iO2, iO, iO3, bArrU));
                } else if (iO == org.apache.commons.imaging.formats.png.b.gAMA.value) {
                    arrayList.add(new r30.C1515b(iO2, iO, iO3, bArrU));
                } else if (iO == org.apache.commons.imaging.formats.png.b.iTXt.value) {
                    arrayList.add(new r30.C1519f(iO2, iO, iO3, bArrU));
                } else {
                    arrayList.add(new r30.C1514a(iO2, iO, iO3, bArrU));
                }
                if (z) {
                    return arrayList;
                }
            }
        } while (iO != org.apache.commons.imaging.formats.png.b.IEND.value);
        return arrayList;
    }

    public void k1(java.io.InputStream inputStream) throws Z20.h, java.io.IOException {
        b30.C0522d.p(inputStream, org.apache.commons.imaging.formats.png.h.b, "Not a Valid PNG Segment: Incorrect Signature");
    }

    @Override // Z20.g
    /* renamed from: l1, reason: merged with bridge method [inline-methods] */
    public void V0(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, org.apache.commons.imaging.formats.png.l lVar) throws Z20.i, java.io.IOException {
        new org.apache.commons.imaging.formats.png.n().p(bufferedImage, outputStream, lVar);
    }

    @Override // Z20.g
    public boolean v(java.io.PrintWriter printWriter, c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        Z20.f fVarF0 = F0(abstractC0542a);
        if (fVarF0 == null) {
            return false;
        }
        fVarF0.s(printWriter, "");
        java.util.List<r30.C1514a> listI1 = i1(abstractC0542a, null, false);
        java.util.List<r30.C1514a> listW0 = W0(listI1, org.apache.commons.imaging.formats.png.b.IHDR);
        if (listW0.size() != 1) {
            java.util.logging.Logger logger = d;
            if (logger.isLoggable(java.util.logging.Level.FINEST)) {
                logger.finest("PNG contains more than one Header");
            }
            return false;
        }
        printWriter.println("Color: " + ((r30.C1518e) listW0.get(0)).o.name());
        printWriter.println("chunks: " + listI1.size());
        if (listI1.isEmpty()) {
            return false;
        }
        for (int i = 0; i < listI1.size(); i++) {
            b30.C0522d.j(printWriter, b60.C0535b.g + i + ": ", listI1.get(i).d);
        }
        printWriter.println("");
        printWriter.flush();
        return true;
    }

    @Override // Z20.g
    public java.lang.String[] w() {
        return (java.lang.String[]) f.clone();
    }

    @Override // Z20.g
    public Z20.d[] x() {
        return new Z20.d[]{Z20.e.PNG};
    }
}
