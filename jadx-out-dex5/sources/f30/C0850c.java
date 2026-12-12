package f30;

/* renamed from: f30.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0850c extends Z20.g<f30.C0851d> {
    public static final java.util.logging.Logger d = java.util.logging.Logger.getLogger(f30.C0850c.class.getName());
    public static final java.lang.String e;
    public static final java.lang.String[] f;
    public static final byte[] g;
    public static final int h = 0;
    public static final int i = 2;
    public static final int j = 1;
    public static final int k = 3;
    public static final int l = 14;
    public static final int m = 40;

    static {
        Z20.e eVar = Z20.e.BMP;
        e = eVar.getDefaultExtension();
        f = eVar.getExtensions();
        g = new byte[]{66, 77};
    }

    public C0850c() {
        super.n(java.nio.ByteOrder.LITTLE_ENDIAN);
    }

    @Override // Z20.g
    public java.lang.String S() {
        return e;
    }

    public final java.lang.String W0(int i2, int i3) {
        return (i2 == 66 && i3 == 77) ? "Windows 3.1x, 95, NT," : (i2 == 66 && i3 == 65) ? "OS/2 Bitmap Array" : (i2 == 67 && i3 == 73) ? "OS/2 Color Icon" : (i2 == 67 && i3 == 80) ? "OS/2 Color Pointer" : (i2 == 73 && i3 == 67) ? "OS/2 Icon" : (i2 == 80 && i3 == 84) ? "OS/2 Pointer" : "Unknown";
    }

    @Override // Z20.g
    public Z20.b X(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        Z20.b bVar = new Z20.b(abstractC0542a.d());
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            h1(inputStreamF, bVar);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return bVar;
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
    /* renamed from: X0, reason: merged with bridge method [inline-methods] */
    public java.awt.image.BufferedImage C(c30.AbstractC0542a abstractC0542a, f30.C0851d c0851d) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            java.awt.image.BufferedImage bufferedImageY0 = Y0(inputStreamF, c0851d);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return bufferedImageY0;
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

    public java.awt.image.BufferedImage Y0(java.io.InputStream inputStream, f30.C0851d c0851d) throws Z20.h, java.io.IOException {
        f30.C0849b c0849bH1 = h1(inputStream, Z20.b.i());
        f30.C0848a c0848a = c0849bH1.a;
        int i2 = c0848a.g;
        int i3 = c0848a.h;
        java.util.logging.Logger logger = d;
        if (logger.isLoggable(java.util.logging.Level.FINE)) {
            logger.fine("width: " + i2);
            logger.fine("height: " + i3);
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("width*height: ");
            int i4 = i2 * i3;
            sb.append(i4);
            logger.fine(sb.toString());
            logger.fine("width*height*4: " + (i4 * 4));
        }
        f30.AbstractC0855h abstractC0855h = c0849bH1.d;
        b30.j jVar = new b30.j(i2, i3, true);
        abstractC0855h.b(jVar);
        return jVar.c();
    }

    @Override // Z20.g
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public f30.C0851d V() {
        return new f30.C0851d();
    }

    @Override // Z20.g
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public byte[] l0(c30.AbstractC0542a abstractC0542a, f30.C0851d c0851d) throws Z20.h, java.io.IOException {
        return null;
    }

    @Override // Z20.g
    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public Z20.f H0(c30.AbstractC0542a abstractC0542a, f30.C0851d c0851d) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            f30.C0849b c0849bH1 = h1(inputStreamF, Z20.b.i());
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            f30.C0848a c0848a = c0849bH1.a;
            byte[] bArr = c0849bH1.b;
            if (c0848a == null) {
                throw new Z20.h("BMP: couldn't read header");
            }
            int i2 = c0848a.h;
            int i3 = c0848a.g;
            java.util.ArrayList arrayList = new java.util.ArrayList();
            int i4 = c0848a.j;
            Z20.e eVar = Z20.e.BMP;
            int iRound = (int) java.lang.Math.round(c0848a.m * 0.0254d);
            float f2 = (float) (i3 / iRound);
            int iRound2 = (int) java.lang.Math.round(c0848a.n * 0.0254d);
            return new Z20.f("Bmp (" + ((char) c0848a.a) + ((char) c0848a.b) + ": " + W0(c0848a.a, c0848a.b) + ")", i4, arrayList, eVar, "BMP Windows Bitmap", i2, "image/x-ms-bmp", -1, iRound2, (float) (i2 / iRound2), iRound, f2, i3, false, false, bArr != null, Z20.f.a.RGB, Z20.f.b.RLE);
        } catch (java.lang.Throwable th) {
            if (inputStreamF == null) {
                throw th;
            }
            try {
                inputStreamF.close();
                throw th;
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // Z20.g
    /* renamed from: c1, reason: merged with bridge method [inline-methods] */
    public java.awt.Dimension K0(c30.AbstractC0542a abstractC0542a, f30.C0851d c0851d) throws Z20.h, java.io.IOException {
        f30.C0848a c0848aF1 = f1(abstractC0542a);
        return new java.awt.Dimension(c0848aF1.g, c0848aF1.h);
    }

    @Override // Z20.g
    /* renamed from: d1, reason: merged with bridge method [inline-methods] */
    public b30.k Q0(c30.AbstractC0542a abstractC0542a, f30.C0851d c0851d) throws Z20.h, java.io.IOException {
        return null;
    }

    public final byte[] e1(java.io.InputStream inputStream, int i2) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        boolean z = false;
        while (!z) {
            int iR = b30.C0522d.r("RLE a", inputStream, "BMP: Bad RLE") & v60.C1740a.b;
            byteArrayOutputStream.write(iR);
            int iR2 = b30.C0522d.r("RLE b", inputStream, "BMP: Bad RLE") & v60.C1740a.b;
            byteArrayOutputStream.write(iR2);
            if (iR == 0 && iR2 != 0) {
                if (iR2 == 1) {
                    z = true;
                } else if (iR2 != 2) {
                    int i3 = iR2 / i2;
                    if (iR2 % i2 > 0) {
                        i3++;
                    }
                    if (i3 % 2 != 0) {
                        i3++;
                    }
                    byteArrayOutputStream.write(b30.C0522d.u("bytes", inputStream, i3, "RLE: Absolute Mode"));
                } else {
                    byteArrayOutputStream.write(b30.C0522d.r("RLE c", inputStream, "BMP: Bad RLE") & v60.C1740a.b);
                    byteArrayOutputStream.write(b30.C0522d.r("RLE d", inputStream, "BMP: Bad RLE") & v60.C1740a.b);
                }
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public final f30.C0848a f1(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            f30.C0848a c0848aG1 = g1(inputStreamF, null);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return c0848aG1;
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

    public final f30.C0848a g1(java.io.InputStream inputStream, Z20.b bVar) throws Z20.h, java.io.IOException {
        int iO;
        int i2;
        int i3;
        int i4;
        int iO2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int iO3;
        int i10;
        int i11;
        int i12;
        int i13;
        int iO4;
        f30.C0848a.C0129a c0129a;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        byte bR = b30.C0522d.r("Identifier1", inputStream, "Not a Valid BMP File");
        byte bR2 = b30.C0522d.r("Identifier2", inputStream, "Not a Valid BMP File");
        if (bVar != null) {
            bVar.f(T20.c.L, g, new byte[]{bR, bR2});
        }
        int iO5 = b30.C0522d.o("File Size", inputStream, "Not a Valid BMP File", j());
        int iO6 = b30.C0522d.o("Reserved", inputStream, "Not a Valid BMP File", j());
        int iO7 = b30.C0522d.o("Bitmap Data Offset", inputStream, "Not a Valid BMP File", j());
        int iO8 = b30.C0522d.o("Bitmap Header Size", inputStream, "Not a Valid BMP File", j());
        f30.C0848a.C0129a c0129a2 = new f30.C0848a.C0129a();
        c0129a2.a = new f30.C0848a.b();
        c0129a2.b = new f30.C0848a.b();
        c0129a2.c = new f30.C0848a.b();
        if (iO8 < 40) {
            throw new Z20.h("Invalid/unsupported BMP file");
        }
        int iO9 = b30.C0522d.o("Width", inputStream, "Not a Valid BMP File", j());
        int iO10 = b30.C0522d.o("Height", inputStream, "Not a Valid BMP File", j());
        int iM = b30.C0522d.m("Planes", inputStream, "Not a Valid BMP File", j());
        int iM2 = b30.C0522d.m("Bits Per Pixel", inputStream, "Not a Valid BMP File", j());
        int iO11 = b30.C0522d.o(org.eclipse.jgit.transport.C1336h1.k, inputStream, "Not a Valid BMP File", j());
        int iO12 = b30.C0522d.o("Bitmap Data Size", inputStream, "Not a Valid BMP File", j());
        int iO13 = b30.C0522d.o("HResolution", inputStream, "Not a Valid BMP File", j());
        int iO14 = b30.C0522d.o("VResolution", inputStream, "Not a Valid BMP File", j());
        int iO15 = b30.C0522d.o("ColorsUsed", inputStream, "Not a Valid BMP File", j());
        int iO16 = b30.C0522d.o("ColorsImportant", inputStream, "Not a Valid BMP File", j());
        if (iO8 >= 52 || iO11 == 3) {
            int iO17 = b30.C0522d.o("RedMask", inputStream, "Not a Valid BMP File", j());
            int iO18 = b30.C0522d.o("GreenMask", inputStream, "Not a Valid BMP File", j());
            iO = b30.C0522d.o("BlueMask", inputStream, "Not a Valid BMP File", j());
            i2 = iO17;
            i3 = iO18;
        } else {
            i2 = 0;
            i3 = 0;
            iO = 0;
        }
        if (iO8 >= 56) {
            i4 = i2;
            iO2 = b30.C0522d.o("AlphaMask", inputStream, "Not a Valid BMP File", j());
        } else {
            i4 = i2;
            iO2 = 0;
        }
        if (iO8 >= 108) {
            i6 = iO2;
            int iO19 = b30.C0522d.o("ColorSpaceType", inputStream, "Not a Valid BMP File", j());
            i5 = iO11;
            c0129a2.a.a = b30.C0522d.o("ColorSpaceRedX", inputStream, "Not a Valid BMP File", j());
            c0129a2.a.b = b30.C0522d.o("ColorSpaceRedY", inputStream, "Not a Valid BMP File", j());
            c0129a2.a.c = b30.C0522d.o("ColorSpaceRedZ", inputStream, "Not a Valid BMP File", j());
            c0129a2.b.a = b30.C0522d.o("ColorSpaceGreenX", inputStream, "Not a Valid BMP File", j());
            c0129a2.b.b = b30.C0522d.o("ColorSpaceGreenY", inputStream, "Not a Valid BMP File", j());
            c0129a2.b.c = b30.C0522d.o("ColorSpaceGreenZ", inputStream, "Not a Valid BMP File", j());
            c0129a2.c.a = b30.C0522d.o("ColorSpaceBlueX", inputStream, "Not a Valid BMP File", j());
            c0129a2.c.b = b30.C0522d.o("ColorSpaceBlueY", inputStream, "Not a Valid BMP File", j());
            c0129a2.c.c = b30.C0522d.o("ColorSpaceBlueZ", inputStream, "Not a Valid BMP File", j());
            int iO20 = b30.C0522d.o("GammaRed", inputStream, "Not a Valid BMP File", j());
            int iO21 = b30.C0522d.o("GammaGreen", inputStream, "Not a Valid BMP File", j());
            iO3 = b30.C0522d.o("GammaBlue", inputStream, "Not a Valid BMP File", j());
            i7 = iO19;
            i9 = iO21;
            i8 = iO20;
        } else {
            i5 = iO11;
            i6 = iO2;
            i7 = 0;
            i8 = 0;
            i9 = 0;
            iO3 = 0;
        }
        if (iO8 >= 124) {
            i10 = i8;
            int iO22 = b30.C0522d.o("Intent", inputStream, "Not a Valid BMP File", j());
            int iO23 = b30.C0522d.o("ProfileData", inputStream, "Not a Valid BMP File", j());
            int iO24 = b30.C0522d.o("ProfileSize", inputStream, "Not a Valid BMP File", j());
            iO4 = b30.C0522d.o("Reserved", inputStream, "Not a Valid BMP File", j());
            i13 = iO24;
            i11 = iO22;
            i12 = iO23;
        } else {
            i10 = i8;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            iO4 = 0;
        }
        int i25 = iO4;
        if (d.isLoggable(java.util.logging.Level.FINE)) {
            f("identifier1", bR, 1);
            f("identifier2", bR2, 1);
            f("fileSize", iO5, 4);
            f("reserved", iO6, 4);
            f("bitmapDataOffset", iO7, 4);
            f("bitmapHeaderSize", iO8, 4);
            f("width", iO9, 4);
            f("height", iO10, 4);
            i14 = iO10;
            f("planes", iM, 2);
            i16 = iO9;
            f("bitsPerPixel", iM2, 2);
            int i26 = i5;
            int i27 = 4;
            f(e60.C0802s.q0, i26, 4);
            f("bitmapDataSize", iO12, 4);
            f("hResolution", iO13, 4);
            f("vResolution", iO14, 4);
            f("colorsUsed", iO15, 4);
            f("colorsImportant", iO16, 4);
            if (iO8 >= 52 || i26 == 3) {
                i5 = i26;
                f("redMask", i4, 4);
                iO16 = iO16;
                i23 = i3;
                f("greenMask", i23, 4);
                i24 = iO;
                f("blueMask", i24, 4);
            } else {
                i5 = i26;
                iO16 = iO16;
                i23 = i3;
                i24 = iO;
            }
            if (iO8 >= 56) {
                i21 = i24;
                i18 = i6;
                f("alphaMask", i18, 4);
            } else {
                i21 = i24;
                i18 = i6;
            }
            if (iO8 >= 108) {
                f("colorSpaceType", i7, 4);
                i17 = i23;
                f("colorSpace.red.x", c0129a2.a.a, 1);
                f("colorSpace.red.y", c0129a2.a.b, 1);
                f("colorSpace.red.z", c0129a2.a.c, 1);
                f("colorSpace.green.x", c0129a2.b.a, 1);
                f("colorSpace.green.y", c0129a2.b.b, 1);
                f("colorSpace.green.z", c0129a2.b.c, 1);
                f("colorSpace.blue.x", c0129a2.c.a, 1);
                f("colorSpace.blue.y", c0129a2.c.b, 1);
                f("colorSpace.blue.z", c0129a2.c.c, 1);
                i27 = 4;
                f("gammaRed", i10, 4);
                i19 = i9;
                f("gammaGreen", i19, 4);
                c0129a = c0129a2;
                i22 = iO3;
                f("gammaBlue", i22, 4);
            } else {
                c0129a = c0129a2;
                i17 = i23;
                i19 = i9;
                i22 = iO3;
            }
            if (iO8 >= 124) {
                f("intent", i11, i27);
                f("profileData", i12, i27);
                f("profileSize", i13, i27);
                i15 = i13;
                i20 = i25;
                f("reservedV5", i20, i27);
            } else {
                i15 = i13;
                i20 = i25;
            }
        } else {
            c0129a = c0129a2;
            i14 = iO10;
            i15 = i13;
            i16 = iO9;
            i17 = i3;
            i18 = i6;
            i19 = i9;
            i20 = i25;
            i21 = iO;
            i22 = iO3;
        }
        return new f30.C0848a(bR, bR2, iO5, iO6, iO7, iO8, i16, i14, iM, iM2, i5, iO12, iO13, iO14, iO15, iO16, i4, i17, i21, i18, i7, c0129a, i10, i19, i22, i11, i12, i15, i20);
    }

    @Override // Z20.g
    public java.lang.String getName() {
        return "Bmp-Custom";
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final f30.C0849b h1(java.io.InputStream inputStream, Z20.b bVar) throws Z20.h, java.io.IOException {
        int i2;
        boolean z;
        int i3;
        int i4;
        f30.AbstractC0855h c0857j;
        f30.C0848a c0848aG1 = g1(inputStream, bVar);
        int i5 = c0848aG1.o;
        if (i5 == 0) {
            i5 = 1 << c0848aG1.j;
        }
        java.util.logging.Logger logger = d;
        java.util.logging.Level level = java.util.logging.Level.FINE;
        if (logger.isLoggable(level)) {
            f("ColorsUsed", c0848aG1.o, 4);
            f("BitsPerPixel", c0848aG1.j, 4);
            f("ColorTableSize", i5, 4);
            f("bhi.colorsUsed", c0848aG1.o, 4);
            f(org.eclipse.jgit.transport.C1336h1.k, c0848aG1.k, 4);
        }
        int i6 = c0848aG1.k;
        if (i6 != 0) {
            if (i6 == 1) {
                if (logger.isLoggable(level)) {
                    logger.fine("Compression: BI_RLE8");
                }
                i3 = i5 * 4;
                z = true;
                i2 = 1;
            } else if (i6 == 2) {
                if (logger.isLoggable(level)) {
                    logger.fine("Compression: BI_RLE4");
                }
                i3 = i5 * 4;
                z = true;
                i2 = 2;
            } else {
                if (i6 != 3) {
                    throw new Z20.h("BMP: Unknown Compression: " + c0848aG1.k);
                }
                if (logger.isLoggable(level)) {
                    logger.fine("Compression: BI_BITFIELDS");
                }
                i3 = c0848aG1.j <= 8 ? i5 * 4 : 0;
            }
            if (i3 >= 0) {
                throw new Z20.h("BMP: Invalid negative palette length: " + i3);
            }
            byte[] bArrU = i3 > 0 ? b30.C0522d.u("ColorTable", inputStream, i3, "Not a Valid BMP File") : null;
            if (logger.isLoggable(level)) {
                f("paletteLength", i3, 4);
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                sb.append("ColorTable: ");
                sb.append(bArrU == null ? "null" : java.lang.Integer.toString(bArrU.length));
                logger.fine(sb.toString());
            }
            int i7 = ((c0848aG1.j * c0848aG1.g) + 7) / 8;
            if (logger.isLoggable(level)) {
                int i8 = c0848aG1.g;
                int i9 = c0848aG1.h * i8;
                f("bhi.Width", i8, 4);
                f("bhi.Height", c0848aG1.h, 4);
                f("ImageLineLength", i7, 4);
                f("PixelCount", i9, 4);
            }
            while (i7 % 4 != 0) {
                i7++;
            }
            int i10 = c0848aG1.f;
            int i11 = i10 + 14 + ((i10 == 40 && c0848aG1.k == 3) ? 12 : 0);
            int i12 = i11 + i3;
            java.util.logging.Logger logger2 = d;
            java.util.logging.Level level2 = java.util.logging.Level.FINE;
            if (logger2.isLoggable(level2)) {
                i4 = i11;
                f("bhi.BitmapDataOffset", c0848aG1.e, 4);
                f("expectedDataOffset", i12, 4);
            } else {
                i4 = i11;
            }
            int i13 = c0848aG1.e - i12;
            if (i13 < 0) {
                throw new Z20.h("BMP has invalid image data offset: " + c0848aG1.e + " (expected: " + i12 + ", paletteLength: " + i3 + ", headerSize: " + i4 + ")");
            }
            if (i13 > 0) {
                b30.C0522d.u("BitmapDataOffset", inputStream, i13, "Not a Valid BMP File");
            }
            int i14 = c0848aG1.h * i7;
            if (logger2.isLoggable(level2)) {
                f("imageDataSize", i14, 4);
            }
            byte[] bArrE1 = z ? e1(inputStream, i2) : b30.C0522d.u("ImageData", inputStream, i14, "Not a Valid BMP File");
            if (logger2.isLoggable(level2)) {
                f("ImageData.length", bArrE1.length, 4);
            }
            int i15 = c0848aG1.k;
            if (i15 == 0) {
                c0857j = new f30.C0857j(c0848aG1, bArrU, bArrE1);
            } else if (i15 == 1 || i15 == 2) {
                c0857j = new f30.C0858k(c0848aG1, bArrU, bArrE1);
            } else {
                if (i15 != 3) {
                    throw new Z20.h("BMP: Unknown Compression: " + c0848aG1.k);
                }
                c0857j = new f30.C0856i(c0848aG1, bArrU, bArrE1);
            }
            return new f30.C0849b(c0848aG1, bArrU, bArrE1, c0857j);
        }
        if (logger.isLoggable(level)) {
            logger.fine("Compression: BI_RGB");
        }
        if (c0848aG1.j <= 8) {
        }
        z = false;
        i2 = 0;
        if (i3 >= 0) {
        }
    }

    @Override // Z20.g
    /* renamed from: i1, reason: merged with bridge method [inline-methods] */
    public void V0(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, f30.C0851d c0851d) throws Z20.i, java.io.IOException {
        if (c0851d == null) {
            c0851d = new f30.C0851d();
        }
        Z20.p pVarC = c0851d.c();
        M30.q qVarL = new M30.o().l(bufferedImage, 256);
        f30.InterfaceC0852e c0854g = qVarL == null ? new f30.C0854g() : new f30.C0853f(qVarL);
        byte[] bArrA = c0854g.a(bufferedImage);
        b30.e eVar = new b30.e(outputStream, java.nio.ByteOrder.LITTLE_ENDIAN);
        outputStream.write(66);
        outputStream.write(77);
        eVar.f((c0854g.b() * 4) + 54 + bArrA.length);
        eVar.f(0);
        eVar.f((c0854g.b() * 4) + 54);
        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        eVar.f(40);
        eVar.f(width);
        eVar.f(height);
        eVar.d(1);
        eVar.d(c0854g.d());
        eVar.f(0);
        eVar.f(bArrA.length);
        eVar.f(pVarC != null ? (int) java.lang.Math.round(pVarC.i()) : 0);
        eVar.f(pVarC != null ? (int) java.lang.Math.round(pVarC.p()) : 0);
        if (qVarL == null) {
            eVar.f(0);
        } else {
            eVar.f(qVarL.length());
        }
        eVar.f(0);
        c0854g.c(eVar);
        eVar.write(bArrA);
    }

    @Override // Z20.g
    public boolean v(java.io.PrintWriter printWriter, c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        printWriter.println("bmp.dumpImageFile");
        H0(abstractC0542a, null).s(printWriter, "");
        printWriter.println("");
        return true;
    }

    @Override // Z20.g
    public java.lang.String[] w() {
        return f;
    }

    @Override // Z20.g
    public Z20.d[] x() {
        return new Z20.d[]{Z20.e.BMP};
    }
}
