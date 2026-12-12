package h30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i extends Z20.g<h30.j> implements b30.p {
    public static final java.util.logging.Logger d = java.util.logging.Logger.getLogger(h30.i.class.getName());
    public static final java.lang.String e;
    public static final java.lang.String[] f;
    public static final byte[] g;
    public static final int h = 33;
    public static final int i = 44;
    public static final int j = 8697;
    public static final int k = 254;
    public static final int l = 1;
    public static final int m = 255;
    public static final int n = 59;
    public static final int o = 255;
    public static final int p = 8703;
    public static final int q = 128;
    public static final int r = 64;
    public static final int s = 32;
    public static final byte[] t;

    static {
        Z20.e eVar = Z20.e.GIF;
        e = eVar.getDefaultExtension();
        f = eVar.getExtensions();
        g = new byte[]{71, 73, 70};
        t = new byte[]{A20.i.e1, 77, 80, 32, 68, 97, 116, 97, A20.i.e1, 77, 80};
    }

    public i() {
        super.n(java.nio.ByteOrder.LITTLE_ENDIAN);
    }

    public static h30.EnumC0982a X0(int i2) throws Z20.h {
        switch (i2) {
            case 0:
                return h30.EnumC0982a.UNSPECIFIED;
            case 1:
                return h30.EnumC0982a.DO_NOT_DISPOSE;
            case 2:
                return h30.EnumC0982a.RESTORE_TO_BACKGROUND;
            case 3:
                return h30.EnumC0982a.RESTORE_TO_PREVIOUS;
            case 4:
                return h30.EnumC0982a.TO_BE_DEFINED_1;
            case 5:
                return h30.EnumC0982a.TO_BE_DEFINED_2;
            case 6:
                return h30.EnumC0982a.TO_BE_DEFINED_3;
            case 7:
                return h30.EnumC0982a.TO_BE_DEFINED_4;
            default:
                throw new Z20.h("GIF: Invalid parsing of disposal method");
        }
    }

    @Override // Z20.g
    public java.lang.String S() {
        return e;
    }

    public final int W0(int i2) {
        return v1(2, i2 + 1) * 3;
    }

    @Override // Z20.g
    public Z20.b X(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        Z20.b bVar = new Z20.b(abstractC0542a.d());
        o1(abstractC0542a, false, bVar);
        return bVar;
    }

    public final <T extends h30.c> java.util.List<T> Y0(java.util.List<h30.c> list, int i2) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (h30.c cVar : list) {
            if (cVar.a == i2) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    public final java.util.List<h30.f> Z0(h30.e eVar) throws Z20.h {
        java.util.List listY0 = Y0(eVar.b, 44);
        if (listY0.isEmpty()) {
            throw new Z20.h("GIF: Couldn't read Image Descriptor");
        }
        java.util.List listY02 = Y0(eVar.b, j);
        if (!listY02.isEmpty() && listY02.size() != listY0.size()) {
            throw new Z20.h("GIF: Invalid amount of Graphic Control Extensions");
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(listY0.size());
        for (int i2 = 0; i2 < listY0.size(); i2++) {
            h30.l lVar = (h30.l) listY0.get(i2);
            if (lVar == null) {
                throw new Z20.h(java.lang.String.format("GIF: Couldn't read Image Descriptor of image number %d", java.lang.Integer.valueOf(i2)));
            }
            arrayList.add(new h30.f(lVar, listY02.isEmpty() ? null : (h30.k) listY02.get(i2)));
        }
        return arrayList;
    }

    public final h30.c a1(java.util.List<h30.c> list, int i2) {
        for (h30.c cVar : list) {
            if (cVar.a == i2) {
                return cVar;
            }
        }
        return null;
    }

    @Override // b30.p
    public java.lang.String b(c30.AbstractC0542a abstractC0542a, b30.q qVar) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            h30.d dVarS1 = s1(inputStreamF, null);
            if (dVarS1.l) {
                m1(inputStreamF, dVarS1.o);
            }
            java.util.List<h30.c> listL1 = l1(dVarS1, inputStreamF, true, null);
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (h30.c cVar : listL1) {
                if (cVar.a == 8703) {
                    byte[] bArrB = ((h30.C0983b) cVar).b(true);
                    int length = bArrB.length;
                    byte[] bArr = t;
                    if (length >= bArr.length && b30.C0522d.b(bArrB, 0, bArr, 0, bArr.length)) {
                        byte[] bArr2 = new byte[256];
                        for (int i2 = 0; i2 <= 255; i2++) {
                            bArr2[i2] = (byte) (255 - i2);
                        }
                        int length2 = bArrB.length;
                        byte[] bArr3 = t;
                        if (length2 >= bArr3.length + 256) {
                            if (!b30.C0522d.b(bArrB, bArrB.length - 256, bArr2, 0, 256)) {
                                throw new Z20.h("XMP block in GIF missing magic trailer.");
                            }
                            arrayList.add(new java.lang.String(bArrB, bArr3.length, bArrB.length - (bArr3.length + 256), java.nio.charset.StandardCharsets.UTF_8));
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                if (inputStreamF != null) {
                    inputStreamF.close();
                }
                return null;
            }
            if (arrayList.size() > 1) {
                throw new Z20.h("More than one XMP Block in GIF.");
            }
            java.lang.String str = (java.lang.String) arrayList.get(0);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return str;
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

    public final h30.f b1(h30.e eVar) throws Z20.h {
        h30.l lVar = (h30.l) a1(eVar.b, 44);
        if (lVar != null) {
            return new h30.f(lVar, (h30.k) a1(eVar.b, j));
        }
        throw new Z20.h("GIF: Couldn't read Image Descriptor");
    }

    @Override // Z20.g
    /* renamed from: c1, reason: merged with bridge method [inline-methods] */
    public java.awt.image.BufferedImage C(c30.AbstractC0542a abstractC0542a, h30.j jVar) throws Z20.h, java.io.IOException {
        h30.e eVarN1 = n1(abstractC0542a, false);
        h30.d dVar = eVarN1.a;
        if (dVar != null) {
            return d1(dVar, b1(eVarN1), eVarN1.c);
        }
        throw new Z20.h("GIF: Couldn't read Header");
    }

    public final java.awt.image.BufferedImage d1(h30.d dVar, h30.f fVar, byte[] bArr) throws Z20.h {
        int[] iArrE1;
        int i2;
        h30.l lVar = fVar.a;
        h30.k kVar = fVar.b;
        int i3 = lVar.d;
        int i4 = lVar.e;
        int i5 = 1;
        boolean z = kVar != null && kVar.d;
        b30.j jVar = new b30.j(i3, i4, z);
        byte[] bArr2 = lVar.k;
        if (bArr2 != null) {
            iArrE1 = e1(bArr2);
        } else {
            if (bArr == null) {
                throw new Z20.h("Gif: No Color Table");
            }
            iArrE1 = e1(bArr);
        }
        int i6 = (kVar == null || !z) ? -1 : kVar.f;
        int i7 = (i4 + 7) / 8;
        int i8 = (i4 + 3) / 8;
        int i9 = (i4 + 1) / 4;
        int i10 = i4 / 2;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i4) {
            if (!lVar.h) {
                i2 = i11;
            } else if (i11 < i7) {
                i2 = i11 * 8;
            } else {
                int i13 = i11 - i7;
                if (i13 < i8) {
                    i2 = (i13 * 8) + 4;
                } else {
                    int i14 = i13 - i8;
                    if (i14 < i9) {
                        i2 = (i14 * 4) + 2;
                    } else {
                        int i15 = i14 - i9;
                        if (i15 >= i10) {
                            throw new Z20.h("Gif: Strange Row");
                        }
                        i2 = (i15 * 2) + i5;
                    }
                }
            }
            int i16 = 0;
            while (i16 < i3) {
                byte[] bArr3 = lVar.l;
                if (i12 >= bArr3.length) {
                    throw new Z20.h(java.lang.String.format("Invalid GIF image data length [%d], greater than the image data length [%d]", java.lang.Integer.valueOf(lVar.l.length), java.lang.Integer.valueOf(i3)));
                }
                int i17 = i12 + 1;
                int i18 = bArr3[i12] & v60.C1740a.b;
                if (i18 >= iArrE1.length) {
                    throw new Z20.h(java.lang.String.format("Invalid GIF color table index [%d], greater than the color table length [%d]", java.lang.Integer.valueOf(i18), java.lang.Integer.valueOf(iArrE1.length)));
                }
                int i19 = iArrE1[i18];
                if (i6 == i18) {
                    i19 = 0;
                }
                jVar.j(i16, i2, i19);
                i16++;
                i12 = i17;
            }
            i11++;
            i5 = 1;
        }
        return jVar.c();
    }

    public final int[] e1(byte[] bArr) throws Z20.h {
        if (bArr.length % 3 != 0) {
            throw new Z20.h("Bad Color Table Length: " + bArr.length);
        }
        int length = bArr.length / 3;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 3;
            iArr[i2] = (bArr[i3 + 2] & v60.C1740a.b) | ((bArr[i3] & v60.C1740a.b) << 16) | (-16777216) | ((bArr[i3 + 1] & v60.C1740a.b) << 8);
        }
        return iArr;
    }

    public final java.util.List<java.lang.String> f1(java.util.List<h30.c> list) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (h30.c cVar : list) {
            if (cVar.a == 8702) {
                arrayList.add(new java.lang.String(((h30.C0983b) cVar).a(), java.nio.charset.StandardCharsets.US_ASCII));
            }
        }
        return arrayList;
    }

    @Override // Z20.g
    /* renamed from: g1, reason: merged with bridge method [inline-methods] */
    public h30.j V() {
        return new h30.j();
    }

    @Override // Z20.g
    public java.lang.String getName() {
        return "Graphics Interchange Format";
    }

    @Override // Z20.g
    /* renamed from: h1, reason: merged with bridge method [inline-methods] */
    public byte[] l0(c30.AbstractC0542a abstractC0542a, h30.j jVar) throws Z20.h, java.io.IOException {
        return null;
    }

    @Override // Z20.g
    /* renamed from: i1, reason: merged with bridge method [inline-methods] */
    public Z20.f H0(c30.AbstractC0542a abstractC0542a, h30.j jVar) throws Z20.h, java.io.IOException {
        h30.e eVarN1 = n1(abstractC0542a, false);
        h30.d dVar = eVarN1.a;
        if (dVar == null) {
            throw new Z20.h("GIF: Couldn't read Header");
        }
        h30.l lVar = (h30.l) a1(eVarN1.b, 44);
        if (lVar == null) {
            throw new Z20.h("GIF: Couldn't read ImageDescriptor");
        }
        h30.k kVar = (h30.k) a1(eVarN1.b, j);
        int i2 = dVar.h;
        int i3 = dVar.g;
        java.util.List<java.lang.String> listF1 = f1(eVarN1.b);
        return new Z20.f("Gif " + ((char) eVarN1.a.d) + ((char) eVarN1.a.e) + ((char) eVarN1.a.f), dVar.m + 1, listF1, Z20.e.GIF, "GIF Graphics Interchange Format", i2, "image/gif", Y0(eVarN1.b, 44).size(), 72, (float) (i2 / 72.0d), 72, (float) (i3 / 72.0d), i3, lVar.h, kVar != null && kVar.d, true, Z20.f.a.RGB, Z20.f.b.LZW);
    }

    @Override // Z20.g
    /* renamed from: j1, reason: merged with bridge method [inline-methods] */
    public java.awt.Dimension K0(c30.AbstractC0542a abstractC0542a, h30.j jVar) throws Z20.h, java.io.IOException {
        h30.d dVar = n1(abstractC0542a, false).a;
        if (dVar != null) {
            return new java.awt.Dimension(dVar.g, dVar.h);
        }
        throw new Z20.h("GIF: Couldn't read Header");
    }

    @Override // Z20.g
    /* renamed from: k1, reason: merged with bridge method [inline-methods] */
    public b30.k Q0(c30.AbstractC0542a abstractC0542a, h30.j jVar) throws Z20.h, java.io.IOException {
        h30.e eVarN1 = n1(abstractC0542a, false);
        h30.d dVar = eVarN1.a;
        if (dVar == null) {
            throw new Z20.h("GIF: Couldn't read Header");
        }
        java.util.List<h30.f> listZ0 = Z0(eVarN1);
        java.util.ArrayList arrayList = new java.util.ArrayList(listZ0.size());
        for (h30.f fVar : listZ0) {
            h30.EnumC0982a enumC0982aX0 = X0(fVar.b.c);
            int i2 = fVar.b.e;
            h30.l lVar = fVar.a;
            arrayList.add(new h30.h(i2, lVar.b, lVar.c, enumC0982aX0));
        }
        return new h30.g(dVar.g, dVar.h, arrayList);
    }

    public final java.util.List<h30.c> l1(h30.d dVar, java.io.InputStream inputStream, boolean z, Z20.b bVar) throws Z20.h, java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        while (true) {
            int i2 = inputStream.read();
            if (i2 == -1) {
                throw new Z20.h("GIF: unexpected end of data");
            }
            if (i2 != 0) {
                if (i2 == 33) {
                    int i3 = inputStream.read();
                    int i4 = ((i2 & 255) << 8) | (i3 & 255);
                    if (i3 != 1) {
                        if (i3 == 249) {
                            arrayList.add(r1(i4, inputStream));
                        } else if (i3 != 254) {
                            if (i3 != 255) {
                                if (bVar != null) {
                                    bVar.b("Unknown block", i4);
                                }
                                arrayList.add(p1(inputStream, i4));
                            } else {
                                byte[] bArrU1 = u1(inputStream);
                                if (bVar != null) {
                                    bVar.b("Unknown Application Extension (" + new java.lang.String(bArrU1, java.nio.charset.StandardCharsets.US_ASCII) + ")", i4);
                                }
                                if (bArrU1.length > 0) {
                                    arrayList.add(q1(inputStream, i4, bArrU1));
                                }
                            }
                        }
                    }
                    arrayList.add(p1(inputStream, i4));
                } else {
                    if (i2 != 44) {
                        if (i2 == 59) {
                            return arrayList;
                        }
                        throw new Z20.h("GIF: unknown code: " + i2);
                    }
                    arrayList.add(t1(dVar, i2, inputStream, z, bVar));
                }
            }
        }
    }

    public final byte[] m1(java.io.InputStream inputStream, int i2) throws java.io.IOException {
        return b30.C0522d.u("block", inputStream, W0(i2), "GIF: corrupt Color Table");
    }

    public final h30.e n1(c30.AbstractC0542a abstractC0542a, boolean z) throws Z20.h, java.io.IOException {
        return o1(abstractC0542a, z, Z20.b.i());
    }

    public final h30.e o1(c30.AbstractC0542a abstractC0542a, boolean z, Z20.b bVar) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            h30.d dVarS1 = s1(inputStreamF, bVar);
            h30.e eVar = new h30.e(dVarS1, dVarS1.l ? m1(inputStreamF, dVarS1.o) : null, l1(dVarS1, inputStreamF, z, bVar));
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return eVar;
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

    public final h30.C0983b p1(java.io.InputStream inputStream, int i2) throws java.io.IOException {
        return q1(inputStream, i2, null);
    }

    public final h30.C0983b q1(java.io.InputStream inputStream, int i2, byte[] bArr) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (bArr != null) {
            arrayList.add(bArr);
        }
        while (true) {
            byte[] bArrU1 = u1(inputStream);
            if (bArrU1.length < 1) {
                return new h30.C0983b(i2, arrayList);
            }
            arrayList.add(bArrU1);
        }
    }

    public final h30.k r1(int i2, java.io.InputStream inputStream) throws java.io.IOException {
        b30.C0522d.r("block_size", inputStream, "GIF: corrupt GraphicControlExt");
        byte bR = b30.C0522d.r("packed fields", inputStream, "GIF: corrupt GraphicControlExt");
        int i3 = (bR & 28) >> 2;
        boolean z = (bR & 1) != 0;
        int iM = b30.C0522d.m("delay in milliseconds", inputStream, "GIF: corrupt GraphicControlExt", j());
        int iR = b30.C0522d.r("transparent color index", inputStream, "GIF: corrupt GraphicControlExt") & v60.C1740a.b;
        b30.C0522d.r("block terminator", inputStream, "GIF: corrupt GraphicControlExt");
        return new h30.k(i2, bR, i3, z, iM, iR);
    }

    public final h30.d s1(java.io.InputStream inputStream, Z20.b bVar) throws Z20.h, java.io.IOException {
        byte b;
        int i2;
        byte b2;
        byte bR = b30.C0522d.r("identifier1", inputStream, "Not a Valid GIF File");
        byte bR2 = b30.C0522d.r("identifier2", inputStream, "Not a Valid GIF File");
        byte bR3 = b30.C0522d.r("identifier3", inputStream, "Not a Valid GIF File");
        byte bR4 = b30.C0522d.r("version1", inputStream, "Not a Valid GIF File");
        byte bR5 = b30.C0522d.r("version2", inputStream, "Not a Valid GIF File");
        byte bR6 = b30.C0522d.r("version3", inputStream, "Not a Valid GIF File");
        if (bVar != null) {
            bVar.f(T20.c.L, g, new byte[]{bR, bR2, bR3});
            bVar.d("version", 56, bR4);
            bVar.e("version", new int[]{55, 57}, bR5);
            bVar.d("version", 97, bR6);
        }
        java.util.logging.Logger logger = d;
        java.util.logging.Level level = java.util.logging.Level.FINEST;
        if (logger.isLoggable(level)) {
            b30.C0522d.k("identifier: ", (bR << 16) | (bR2 << 8) | bR3);
            b30.C0522d.k("version: ", (bR4 << 16) | (bR5 << 8) | bR6);
        }
        int iM = b30.C0522d.m("Logical Screen Width", inputStream, "Not a Valid GIF File", j());
        int iM2 = b30.C0522d.m("Logical Screen Height", inputStream, "Not a Valid GIF File", j());
        if (bVar != null) {
            bVar.c("Width", 1, Integer.MAX_VALUE, iM);
            bVar.c("Height", 1, Integer.MAX_VALUE, iM2);
        }
        byte bR7 = b30.C0522d.r("Packed Fields", inputStream, "Not a Valid GIF File");
        byte bR8 = b30.C0522d.r("Background Color Index", inputStream, "Not a Valid GIF File");
        byte bR9 = b30.C0522d.r("Pixel Aspect Ratio", inputStream, "Not a Valid GIF File");
        if (logger.isLoggable(level)) {
            b30.C0522d.i("PackedFields bits", bR7);
        }
        boolean z = (bR7 & org.apache.commons.compress.archivers.zip.X.y) > 0;
        if (logger.isLoggable(level)) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            b = bR9;
            sb.append("GlobalColorTableFlag: ");
            sb.append(z);
            logger.finest(sb.toString());
        } else {
            b = bR9;
        }
        byte b3 = (byte) ((bR7 >> 4) & 7);
        if (logger.isLoggable(level)) {
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
            i2 = iM;
            sb2.append("ColorResolution: ");
            sb2.append((int) b3);
            logger.finest(sb2.toString());
        } else {
            i2 = iM;
        }
        boolean z2 = (bR7 & 8) > 0;
        if (logger.isLoggable(level)) {
            java.lang.StringBuilder sb3 = new java.lang.StringBuilder();
            b2 = b3;
            sb3.append("SortFlag: ");
            sb3.append(z2);
            logger.finest(sb3.toString());
        } else {
            b2 = b3;
        }
        byte b4 = (byte) (bR7 & 7);
        if (logger.isLoggable(level)) {
            logger.finest("SizeofGlobalColorTable: " + ((int) b4));
        }
        if (bVar != null && z && bR8 != -1) {
            bVar.c("Background Color Index", 0, W0(b4), bR8);
        }
        return new h30.d(bR, bR2, bR3, bR4, bR5, bR6, i2, iM2, bR7, bR8, b, z, b2, z2, b4);
    }

    public final h30.l t1(h30.d dVar, int i2, java.io.InputStream inputStream, boolean z, Z20.b bVar) throws Z20.h, java.io.IOException {
        byte[] bArrE;
        int iM = b30.C0522d.m("Image Left Position", inputStream, "Not a Valid GIF File", j());
        int iM2 = b30.C0522d.m("Image Top Position", inputStream, "Not a Valid GIF File", j());
        int iM3 = b30.C0522d.m("Image Width", inputStream, "Not a Valid GIF File", j());
        int iM4 = b30.C0522d.m("Image Height", inputStream, "Not a Valid GIF File", j());
        byte bR = b30.C0522d.r("Packed Fields", inputStream, "Not a Valid GIF File");
        if (bVar != null) {
            bVar.c("Width", 1, dVar.g, iM3);
            bVar.c("Height", 1, dVar.h, iM4);
            bVar.c("Left Position", 0, dVar.g - iM3, iM);
            bVar.c("Top Position", 0, dVar.h - iM4, iM2);
        }
        java.util.logging.Logger logger = d;
        java.util.logging.Level level = java.util.logging.Level.FINEST;
        if (logger.isLoggable(level)) {
            b30.C0522d.i("PackedFields bits", bR);
        }
        boolean z2 = ((bR >> 7) & 1) > 0;
        if (logger.isLoggable(level)) {
            logger.finest("LocalColorTableFlag: " + z2);
        }
        boolean z3 = ((bR >> 6) & 1) > 0;
        if (logger.isLoggable(level)) {
            logger.finest("Interlace Flag: " + z3);
        }
        boolean z4 = ((bR >> 5) & 1) > 0;
        if (logger.isLoggable(level)) {
            logger.finest("Sort Flag: " + z4);
        }
        byte b = (byte) (bR & 7);
        if (logger.isLoggable(level)) {
            logger.finest("SizeofLocalColorTable: " + ((int) b));
        }
        byte[] bArrM1 = z2 ? m1(inputStream, b) : null;
        if (z) {
            int i3 = inputStream.read();
            if (logger.isLoggable(level)) {
                logger.finest("LZWMinimumCodeSize: " + i3);
            }
            p1(inputStream, -1);
            bArrE = null;
        } else {
            bArrE = new e30.C0749e(inputStream.read(), java.nio.ByteOrder.LITTLE_ENDIAN).e(new java.io.ByteArrayInputStream(p1(inputStream, -1).a()), iM3 * iM4);
        }
        return new h30.l(i2, iM, iM2, iM3, iM4, bR, z2, z3, z4, b, bArrM1, bArrE);
    }

    public final byte[] u1(java.io.InputStream inputStream) throws java.io.IOException {
        return b30.C0522d.u("block", inputStream, b30.C0522d.r("block_size", inputStream, "GIF: corrupt block") & v60.C1740a.b, "GIF: corrupt block");
    }

    @Override // Z20.g
    public boolean v(java.io.PrintWriter printWriter, c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        printWriter.println("gif.dumpImageFile");
        Z20.f fVarF0 = F0(abstractC0542a);
        if (fVarF0 == null) {
            return false;
        }
        fVarF0.s(printWriter, "");
        h30.e eVarN1 = n1(abstractC0542a, false);
        printWriter.println("gif.blocks: " + eVarN1.b.size());
        for (int i2 = 0; i2 < eVarN1.b.size(); i2++) {
            h30.c cVar = eVarN1.b.get(i2);
            e(printWriter, b60.C0535b.g + i2 + " (" + cVar.getClass().getName() + ")", cVar.a, 4);
        }
        printWriter.println("");
        return true;
    }

    public final int v1(int i2, int i3) {
        int i4 = 1;
        for (int i5 = 0; i5 < i3; i5++) {
            i4 *= i2;
        }
        return i4;
    }

    @Override // Z20.g
    public java.lang.String[] w() {
        return f;
    }

    public final void w1(java.io.OutputStream outputStream, byte[] bArr) throws java.io.IOException {
        int i2 = 0;
        while (i2 < bArr.length) {
            int iMin = java.lang.Math.min(bArr.length - i2, 255);
            outputStream.write(iMin);
            outputStream.write(bArr, i2, iMin);
            i2 += iMin;
        }
        outputStream.write(0);
    }

    @Override // Z20.g
    public Z20.d[] x() {
        return new Z20.d[]{Z20.e.GIF};
    }

    @Override // Z20.g
    /* renamed from: x1, reason: merged with bridge method [inline-methods] */
    public void V0(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, h30.j jVar) throws Z20.i, java.io.IOException {
        java.lang.String strI = (jVar == null ? new h30.j() : jVar).i();
        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        boolean zH = new M30.o().h(bufferedImage);
        int i2 = zH ? 255 : 256;
        M30.n nVarL = new M30.o().l(bufferedImage, i2);
        if (nVarL == null) {
            nVarL = new M30.o().m(bufferedImage, i2);
            java.util.logging.Logger logger = d;
            if (logger.isLoggable(java.util.logging.Level.FINE)) {
                logger.fine("quantizing");
            }
        } else {
            java.util.logging.Logger logger2 = d;
            if (logger2.isLoggable(java.util.logging.Level.FINE)) {
                logger2.fine("exact palette");
            }
        }
        if (nVarL == null) {
            throw new Z20.i("Gif: can't write images with more than 256 colors");
        }
        int length = nVarL.length() + (zH ? 1 : 0);
        b30.e eVar = new b30.e(outputStream, java.nio.ByteOrder.LITTLE_ENDIAN);
        outputStream.write(71);
        outputStream.write(73);
        outputStream.write(70);
        outputStream.write(56);
        outputStream.write(57);
        outputStream.write(97);
        eVar.d(width);
        eVar.d(height);
        int i3 = length > 128 ? 7 : length > 64 ? 6 : length > 32 ? 5 : length > 16 ? 4 : length > 8 ? 3 : length > 4 ? 2 : length > 2 ? 1 : 0;
        int i4 = i3 + 1;
        int i5 = 1 << i4;
        eVar.write((((byte) i3) & 7) * 16);
        eVar.write(0);
        eVar.write(0);
        eVar.write(33);
        eVar.write(-7);
        eVar.write(4);
        eVar.write(zH ? (byte) 1 : (byte) 0);
        eVar.write(0);
        eVar.write(0);
        eVar.write((byte) (zH ? nVarL.length() : 0));
        eVar.write(0);
        if (strI != null) {
            eVar.write(33);
            eVar.write(255);
            byte[] bArr = t;
            eVar.write(bArr.length);
            eVar.write(bArr);
            eVar.write(strI.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            int i6 = 0;
            for (int i7 = 255; i6 <= i7; i7 = 255) {
                eVar.write(255 - i6);
                i6++;
            }
            eVar.write(0);
        }
        eVar.write(44);
        eVar.d(0);
        eVar.d(0);
        eVar.d(width);
        eVar.d(height);
        eVar.write((i3 & 7) | 128);
        for (int i8 = 0; i8 < i5; i8++) {
            if (i8 < nVarL.length()) {
                int entry = nVarL.getEntry(i8);
                eVar.write((entry >> 16) & 255);
                eVar.write((entry >> 8) & 255);
                eVar.write(entry & 255);
            } else {
                eVar.write(0);
                eVar.write(0);
                eVar.write(0);
            }
        }
        int i9 = i4 < 2 ? 2 : i4;
        eVar.write(i9);
        e30.C0748d c0748d = new e30.C0748d(i9, java.nio.ByteOrder.LITTLE_ENDIAN, false);
        byte[] bArr2 = new byte[width * height];
        for (int i10 = 0; i10 < height; i10++) {
            for (int i11 = 0; i11 < width; i11++) {
                int rgb = bufferedImage.getRGB(i11, i10);
                int i12 = 16777215 & rgb;
                bArr2[(i10 * width) + i11] = (byte) (zH ? ((rgb >> 24) & 255) < 255 ? nVarL.length() : nVarL.a(i12) : nVarL.a(i12));
            }
        }
        w1(eVar, c0748d.g(bArr2));
        eVar.write(59);
        eVar.close();
        outputStream.close();
    }

    @Override // Z20.g
    public java.util.List<java.awt.image.BufferedImage> y(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        h30.e eVarN1 = n1(abstractC0542a, false);
        h30.d dVar = eVarN1.a;
        if (dVar == null) {
            throw new Z20.h("GIF: Couldn't read Header");
        }
        java.util.List<h30.f> listZ0 = Z0(eVarN1);
        java.util.ArrayList arrayList = new java.util.ArrayList(listZ0.size());
        java.util.Iterator<h30.f> it = listZ0.iterator();
        while (it.hasNext()) {
            arrayList.add(d1(dVar, it.next(), eVarN1.c));
        }
        return arrayList;
    }
}
