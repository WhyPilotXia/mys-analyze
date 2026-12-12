package q30;

/* renamed from: q30.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1441b extends Z20.g<q30.C1442c> {
    public static final java.lang.String d;
    public static final java.lang.String[] e;

    /* renamed from: q30.b$a */
    public static class a {
        public static final int r = 0;
        public static final int s = 1;
        public static final int t = 1;
        public static final int u = 2;
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final int j;
        public final int[] k;
        public final int l;
        public final int m;
        public final int n;
        public final int o;
        public final int p;
        public final int q;

        public a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int[] iArr, int i11, int i12, int i13, int i14, int i15, int i16) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
            this.g = i7;
            this.h = i8;
            this.i = i9;
            this.j = i10;
            this.k = iArr;
            this.l = i11;
            this.m = i12;
            this.n = i13;
            this.o = i14;
            this.p = i15;
            this.q = i16;
        }

        public void a(java.io.PrintWriter printWriter) {
            printWriter.println("PcxHeader");
            printWriter.println("Manufacturer: " + this.a);
            printWriter.println("Version: " + this.b);
            printWriter.println("Encoding: " + this.c);
            printWriter.println("BitsPerPixel: " + this.d);
            printWriter.println("xMin: " + this.e);
            printWriter.println("yMin: " + this.f);
            printWriter.println("xMax: " + this.g);
            printWriter.println("yMax: " + this.h);
            printWriter.println("hDpi: " + this.i);
            printWriter.println("vDpi: " + this.j);
            printWriter.print("ColorMap: ");
            for (int i = 0; i < this.k.length; i++) {
                if (i > 0) {
                    printWriter.print(",");
                }
                printWriter.print("(" + ((this.k[i] >> 16) & 255) + "," + ((this.k[i] >> 8) & 255) + "," + (this.k[i] & 255) + ")");
            }
            printWriter.println();
            printWriter.println("Reserved: " + this.l);
            printWriter.println("nPlanes: " + this.m);
            printWriter.println("BytesPerLine: " + this.n);
            printWriter.println("PaletteInfo: " + this.o);
            printWriter.println("hScreenSize: " + this.p);
            printWriter.println("vScreenSize: " + this.q);
            printWriter.println();
        }
    }

    static {
        Z20.e eVar = Z20.e.PCX;
        d = eVar.getDefaultExtension();
        e = eVar.getExtensions();
    }

    public C1441b() {
        super.n(java.nio.ByteOrder.LITTLE_ENDIAN);
    }

    @Override // Z20.g
    public java.lang.String S() {
        return d;
    }

    @Override // Z20.g
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public final java.awt.image.BufferedImage C(c30.AbstractC0542a abstractC0542a, q30.C1442c c1442c) throws Z20.h, java.io.IOException {
        if (c1442c == null) {
            c1442c = new q30.C1442c();
        }
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            java.awt.image.BufferedImage bufferedImageE1 = e1(g1(inputStreamF, c1442c.d()), inputStreamF, abstractC0542a);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return bufferedImageE1;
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
    public q30.C1442c V() {
        return new q30.C1442c();
    }

    @Override // Z20.g
    /* renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public byte[] l0(c30.AbstractC0542a abstractC0542a, q30.C1442c c1442c) throws Z20.h, java.io.IOException {
        return null;
    }

    @Override // Z20.g
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public Z20.f H0(c30.AbstractC0542a abstractC0542a, q30.C1442c c1442c) throws Z20.h, java.io.IOException {
        q30.C1441b.a aVarF1 = f1(abstractC0542a);
        java.awt.Dimension dimensionK0 = K0(abstractC0542a, c1442c);
        return new Z20.f("PCX", aVarF1.m * aVarF1.d, new java.util.ArrayList(), Z20.e.PCX, "ZSoft PCX Image", dimensionK0.height, "image/x-pcx", 1, aVarF1.j, java.lang.Math.round(dimensionK0.getHeight() / aVarF1.j), aVarF1.i, java.lang.Math.round(dimensionK0.getWidth() / aVarF1.i), dimensionK0.width, false, false, (aVarF1.m == 3 && aVarF1.d == 8) ? false : true, Z20.f.a.RGB, aVarF1.c == 1 ? Z20.f.b.RLE : Z20.f.b.NONE);
    }

    @Override // Z20.g
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public java.awt.Dimension K0(c30.AbstractC0542a abstractC0542a, q30.C1442c c1442c) throws Z20.h, java.io.IOException {
        q30.C1441b.a aVarF1 = f1(abstractC0542a);
        int i = (aVarF1.g - aVarF1.e) + 1;
        if (i < 0) {
            throw new Z20.h("Image width is negative");
        }
        int i2 = (aVarF1.h - aVarF1.f) + 1;
        if (i2 >= 0) {
            return new java.awt.Dimension(i, i2);
        }
        throw new Z20.h("Image height is negative");
    }

    @Override // Z20.g
    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public b30.k Q0(c30.AbstractC0542a abstractC0542a, q30.C1442c c1442c) throws Z20.h, java.io.IOException {
        return null;
    }

    public final int[] c1(java.io.InputStream inputStream) throws java.io.IOException {
        byte[] bArrU = b30.C0522d.u("Palette", inputStream, 769, "Error reading palette");
        if (bArrU[0] != 12) {
            return null;
        }
        int[] iArr = new int[256];
        for (int i = 0; i < 256; i++) {
            int i2 = i * 3;
            iArr[i] = (bArrU[i2 + 3] & v60.C1740a.b) | ((bArrU[i2 + 1] & v60.C1740a.b) << 16) | ((bArrU[i2 + 2] & v60.C1740a.b) << 8);
        }
        return iArr;
    }

    public final int[] d1(c30.AbstractC0542a abstractC0542a) throws java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            b30.C0522d.x(inputStreamF, (int) (abstractC0542a.h() - 769));
            int[] iArrC1 = c1(inputStreamF);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return iArrC1;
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

    public final java.awt.image.BufferedImage e1(q30.C1441b.a aVar, java.io.InputStream inputStream, c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        q30.e eVar;
        int[] iArrC1;
        int i = (aVar.g - aVar.e) + 1;
        if (i < 0) {
            throw new Z20.h("Image width is negative");
        }
        int i2 = (aVar.h - aVar.f) + 1;
        if (i2 < 0) {
            throw new Z20.h("Image height is negative");
        }
        int i3 = aVar.m;
        if (i3 <= 0 || 4 < i3) {
            throw new Z20.h("Unsupported/invalid image with " + aVar.m + " planes");
        }
        int i4 = aVar.c;
        byte b = 0;
        if (i4 == 0) {
            eVar = new q30.e(false);
        } else {
            if (i4 != 1) {
                throw new Z20.h("Unsupported/invalid image encoding " + aVar.c);
            }
            eVar = new q30.e(true);
        }
        q30.e eVar2 = eVar;
        int i5 = aVar.n;
        int i6 = aVar.m;
        byte[] bArr = new byte[i5 * i6];
        int i7 = aVar.d;
        int i8 = 8;
        if ((i7 == 1 || i7 == 2 || i7 == 4 || i7 == 8) && i6 == 1) {
            int i9 = ((i7 * i) + 7) / 8;
            int i10 = i2 * i9;
            byte[] bArr2 = new byte[i10];
            for (int i11 = 0; i11 < i2; i11++) {
                eVar2.a(inputStream, bArr);
                java.lang.System.arraycopy(bArr, 0, bArr2, i11 * i9, i9);
            }
            java.awt.image.DataBufferByte dataBufferByte = new java.awt.image.DataBufferByte(bArr2, i10);
            int i12 = aVar.d;
            if (i12 == 1) {
                iArrC1 = new int[]{0, X50.r.q};
            } else if (i12 == 8) {
                iArrC1 = c1(inputStream);
                if (iArrC1 == null) {
                    iArrC1 = d1(abstractC0542a);
                }
                if (iArrC1 == null) {
                    throw new Z20.h("No 256 color palette found in image that needs it");
                }
            } else {
                iArrC1 = aVar.k;
            }
            int[] iArr = iArrC1;
            int i13 = aVar.d;
            java.awt.image.WritableRaster writableRasterCreateInterleavedRaster = i13 == 8 ? java.awt.image.Raster.createInterleavedRaster(dataBufferByte, i, i2, i9, 1, new int[]{0}, (java.awt.Point) null) : java.awt.image.Raster.createPackedRaster(dataBufferByte, i, i2, i13, (java.awt.Point) null);
            int i14 = aVar.d;
            java.awt.image.IndexColorModel indexColorModel = new java.awt.image.IndexColorModel(i14, 1 << i14, iArr, 0, false, -1, 0);
            return new java.awt.image.BufferedImage(indexColorModel, writableRasterCreateInterleavedRaster, indexColorModel.isAlphaPremultiplied(), new java.util.Properties());
        }
        if (i7 == 1 && 2 <= i6 && i6 <= 4) {
            int i15 = aVar.m;
            java.awt.image.BufferedImage bufferedImage = new java.awt.image.BufferedImage(i, i2, 12, new java.awt.image.IndexColorModel(i15, 1 << i15, aVar.k, 0, false, -1, 0));
            byte[] bArr3 = new byte[i];
            int i16 = 0;
            while (i16 < i2) {
                eVar2.a(inputStream, bArr);
                java.util.Arrays.fill(bArr3, b);
                int i17 = b;
                int i18 = i17;
                while (i17 < aVar.m) {
                    int i19 = b;
                    while (i19 < aVar.n) {
                        int i20 = i18 + 1;
                        int i21 = bArr[i18] & 255;
                        int i22 = 0;
                        while (i22 < i8) {
                            int i23 = (i19 * 8) + i22;
                            if (i23 < i) {
                                bArr3[i23] = (byte) (bArr3[i23] | ((byte) (((i21 >> (7 - i22)) & 1) << i17)));
                                i22++;
                                i8 = 8;
                            }
                        }
                        i19++;
                        i18 = i20;
                        i8 = 8;
                    }
                    i17++;
                    b = 0;
                    i8 = 8;
                }
                byte[] bArr4 = bArr3;
                bufferedImage.getRaster().setDataElements(0, i16, i, 1, bArr4);
                i16++;
                bufferedImage = bufferedImage;
                bArr3 = bArr4;
                b = 0;
                i8 = 8;
            }
            return bufferedImage;
        }
        if (i7 == 8 && i6 == 3) {
            int i24 = i * i2;
            byte[][] bArr5 = {new byte[i24], new byte[i24], new byte[i24]};
            for (int i25 = 0; i25 < i2; i25++) {
                eVar2.a(inputStream, bArr);
                int i26 = i25 * i;
                java.lang.System.arraycopy(bArr, 0, bArr5[0], i26, i);
                java.lang.System.arraycopy(bArr, aVar.n, bArr5[1], i26, i);
                java.lang.System.arraycopy(bArr, aVar.n * 2, bArr5[2], i26, i);
            }
            java.awt.image.WritableRaster writableRasterCreateBandedRaster = java.awt.image.Raster.createBandedRaster(new java.awt.image.DataBufferByte(bArr5, bArr5[0].length), i, i2, i, new int[]{0, 1, 2}, new int[]{0, 0, 0}, (java.awt.Point) null);
            java.awt.image.ComponentColorModel componentColorModel = new java.awt.image.ComponentColorModel(java.awt.color.ColorSpace.getInstance(1000), false, false, 1, 0);
            return new java.awt.image.BufferedImage(componentColorModel, writableRasterCreateBandedRaster, componentColorModel.isAlphaPremultiplied(), new java.util.Properties());
        }
        if ((i7 != 24 || i6 != 1) && (i7 != 32 || i6 != 1)) {
            throw new Z20.h("Invalid/unsupported image with bitsPerPixel " + aVar.d + " and planes " + aVar.m);
        }
        int i27 = i * 3;
        int i28 = i27 * i2;
        byte[] bArr6 = new byte[i28];
        for (int i29 = 0; i29 < i2; i29++) {
            eVar2.a(inputStream, bArr);
            if (aVar.d == 24) {
                java.lang.System.arraycopy(bArr, 0, bArr6, i29 * i27, i27);
            } else {
                for (int i31 = 0; i31 < i; i31++) {
                    int i32 = (i29 * i27) + (i31 * 3);
                    int i33 = i31 * 4;
                    bArr6[i32] = bArr[i33];
                    bArr6[i32 + 1] = bArr[i33 + 1];
                    bArr6[i32 + 2] = bArr[i33 + 2];
                }
            }
        }
        java.awt.image.WritableRaster writableRasterCreateInterleavedRaster2 = java.awt.image.Raster.createInterleavedRaster(new java.awt.image.DataBufferByte(bArr6, i28), i, i2, i27, 3, new int[]{2, 1, 0}, (java.awt.Point) null);
        java.awt.image.ComponentColorModel componentColorModel2 = new java.awt.image.ComponentColorModel(java.awt.color.ColorSpace.getInstance(1000), false, false, 1, 0);
        return new java.awt.image.BufferedImage(componentColorModel2, writableRasterCreateInterleavedRaster2, componentColorModel2.isAlphaPremultiplied(), new java.util.Properties());
    }

    public final q30.C1441b.a f1(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            q30.C1441b.a aVarG1 = g1(inputStreamF, false);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return aVarG1;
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

    public final q30.C1441b.a g1(java.io.InputStream inputStream, boolean z) throws Z20.h, java.io.IOException {
        byte[] bArrU = b30.C0522d.u("PcxHeader", inputStream, 128, "Not a Valid PCX File");
        int i = 0;
        int i2 = bArrU[0] & v60.C1740a.b;
        int i3 = bArrU[1] & v60.C1740a.b;
        int i4 = bArrU[2] & v60.C1740a.b;
        int i5 = bArrU[3] & v60.C1740a.b;
        int iO = b30.g.O(bArrU, 4, j());
        int iO2 = b30.g.O(bArrU, 6, j());
        int iO3 = b30.g.O(bArrU, 8, j());
        int iO4 = b30.g.O(bArrU, 10, j());
        int iO5 = b30.g.O(bArrU, 12, j());
        int iO6 = b30.g.O(bArrU, 14, j());
        int[] iArr = new int[16];
        for (int i6 = 16; i < i6; i6 = 16) {
            int i7 = i * 3;
            iArr[i] = ((bArrU[i7 + 16] & v60.C1740a.b) << i6) | (-16777216) | ((bArrU[i7 + 17] & v60.C1740a.b) << 8) | (bArrU[i7 + 18] & v60.C1740a.b);
            i++;
        }
        int i8 = bArrU[64] & v60.C1740a.b;
        int i9 = bArrU[65] & v60.C1740a.b;
        int iO7 = b30.g.O(bArrU, 66, j());
        int iO8 = b30.g.O(bArrU, 68, j());
        int iO9 = b30.g.O(bArrU, 70, j());
        int iO10 = b30.g.O(bArrU, 72, j());
        if (i2 == 10) {
            if (!z || iO7 % 2 == 0) {
                return new q30.C1441b.a(i2, i3, i4, i5, iO, iO2, iO3, iO4, iO5, iO6, iArr, i8, i9, iO7, iO8, iO9, iO10);
            }
            throw new Z20.h("Not a Valid PCX File: bytesPerLine is odd");
        }
        throw new Z20.h("Not a Valid PCX File: manufacturer is " + i2);
    }

    @Override // Z20.g
    public java.lang.String getName() {
        return "Pcx-Custom";
    }

    @Override // Z20.g
    /* renamed from: h1, reason: merged with bridge method [inline-methods] */
    public void V0(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, q30.C1442c c1442c) throws Z20.i, java.io.IOException {
        new q30.C1443d(c1442c).a(bufferedImage, outputStream);
    }

    @Override // Z20.g
    public boolean v(java.io.PrintWriter printWriter, c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        f1(abstractC0542a).a(printWriter);
        return true;
    }

    @Override // Z20.g
    public java.lang.String[] w() {
        return e;
    }

    @Override // Z20.g
    public Z20.d[] x() {
        return new Z20.d[]{Z20.e.PCX};
    }
}
