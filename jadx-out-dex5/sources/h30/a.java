package H30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends Z20.g<H30.b> {
    public static final java.lang.String d;
    public static final java.lang.String[] e;

    /* renamed from: H30.a$a, reason: collision with other inner class name */
    public static class C0025a {
        public final int a;
        public final byte b;
        public final int c;
        public final int d;

        public C0025a(int i, byte b, int i2, int i3) {
            this.a = i;
            this.b = b;
            this.c = i2;
            this.d = i3;
        }

        public void a(java.io.PrintWriter printWriter) {
            printWriter.println("WbmpHeader");
            printWriter.println("TypeField: " + this.a);
            printWriter.println("FixHeaderField: 0x" + java.lang.Integer.toHexString(this.b & v60.C1740a.b));
            printWriter.println("Width: " + this.c);
            printWriter.println("Height: " + this.d);
        }
    }

    static {
        Z20.e eVar = Z20.e.WBMP;
        d = eVar.getDefaultExtension();
        e = eVar.getExtensions();
    }

    @Override // Z20.g
    public java.lang.String S() {
        return d;
    }

    @Override // Z20.g
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public final java.awt.image.BufferedImage C(c30.AbstractC0542a abstractC0542a, H30.b bVar) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            java.awt.image.BufferedImage bufferedImageC1 = c1(f1(inputStreamF), inputStreamF);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return bufferedImageC1;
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
    public H30.b V() {
        return new H30.b();
    }

    @Override // Z20.g
    /* renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public byte[] l0(c30.AbstractC0542a abstractC0542a, H30.b bVar) throws Z20.h, java.io.IOException {
        return null;
    }

    @Override // Z20.g
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public Z20.f H0(c30.AbstractC0542a abstractC0542a, H30.b bVar) throws Z20.h, java.io.IOException {
        H30.a.C0025a c0025aE1 = e1(abstractC0542a);
        return new Z20.f("WBMP", 1, new java.util.ArrayList(), Z20.e.WBMP, "Wireless Application Protocol Bitmap", c0025aE1.d, "image/vnd.wap.wbmp", 1, 0, 0.0f, 0, 0.0f, c0025aE1.c, false, false, false, Z20.f.a.BW, Z20.f.b.NONE);
    }

    @Override // Z20.g
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public java.awt.Dimension K0(c30.AbstractC0542a abstractC0542a, H30.b bVar) throws Z20.h, java.io.IOException {
        H30.a.C0025a c0025aE1 = e1(abstractC0542a);
        return new java.awt.Dimension(c0025aE1.c, c0025aE1.d);
    }

    @Override // Z20.g
    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public b30.k Q0(c30.AbstractC0542a abstractC0542a, H30.b bVar) throws Z20.h, java.io.IOException {
        return null;
    }

    public final java.awt.image.BufferedImage c1(H30.a.C0025a c0025a, java.io.InputStream inputStream) throws java.io.IOException {
        byte[] bArrU = b30.C0522d.u("Pixels", inputStream, ((c0025a.c + 7) / 8) * c0025a.d, "Error reading image pixels");
        java.awt.image.WritableRaster writableRasterCreatePackedRaster = java.awt.image.Raster.createPackedRaster(new java.awt.image.DataBufferByte(bArrU, bArrU.length), c0025a.c, c0025a.d, 1, (java.awt.Point) null);
        java.awt.image.IndexColorModel indexColorModel = new java.awt.image.IndexColorModel(1, 2, new int[]{0, X50.r.q}, 0, false, -1, 0);
        return new java.awt.image.BufferedImage(indexColorModel, writableRasterCreatePackedRaster, indexColorModel.isAlphaPremultiplied(), new java.util.Properties());
    }

    public final int d1(java.io.InputStream inputStream) throws Z20.h, java.io.IOException {
        byte bR;
        int i = 0;
        int i2 = 0;
        do {
            bR = b30.C0522d.r("Header", inputStream, "Error reading WBMP header");
            i = (i << 7) | (bR & 127);
            i2 += 7;
            if (i2 > 31) {
                throw new Z20.h("Overflow reading WBMP multi-byte field");
            }
        } while ((bR & org.apache.commons.compress.archivers.zip.X.y) != 0);
        return i;
    }

    public final H30.a.C0025a e1(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            H30.a.C0025a c0025aF1 = f1(inputStreamF);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return c0025aF1;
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

    public final H30.a.C0025a f1(java.io.InputStream inputStream) throws Z20.h, java.io.IOException {
        int iD1 = d1(inputStream);
        if (iD1 != 0) {
            throw new Z20.h("Invalid/unsupported WBMP type " + iD1);
        }
        byte bR = b30.C0522d.r("FixHeaderField", inputStream, "Invalid WBMP File");
        if ((bR & 159) == 0) {
            return new H30.a.C0025a(iD1, bR, d1(inputStream), d1(inputStream));
        }
        throw new Z20.h("Invalid/unsupported WBMP FixHeaderField 0x" + java.lang.Integer.toHexString(bR & v60.C1740a.b));
    }

    @Override // Z20.g
    /* renamed from: g1, reason: merged with bridge method [inline-methods] */
    public void V0(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, H30.b bVar) throws Z20.i, java.io.IOException {
        h1(outputStream, 0);
        outputStream.write(0);
        h1(outputStream, bufferedImage.getWidth());
        h1(outputStream, bufferedImage.getHeight());
        for (int i = 0; i < bufferedImage.getHeight(); i++) {
            int i2 = 0;
            int i3 = 128;
            for (int i4 = 0; i4 < bufferedImage.getWidth(); i4++) {
                int rgb = bufferedImage.getRGB(i4, i);
                if (((((rgb >> 16) & 255) + ((rgb >> 8) & 255)) + (rgb & 255)) / 3 > 127) {
                    i2 |= i3;
                }
                i3 >>>= 1;
                if (i3 == 0) {
                    outputStream.write(i2);
                    i2 = 0;
                    i3 = 128;
                }
            }
            if (i3 != 128) {
                outputStream.write(i2);
            }
        }
    }

    @Override // Z20.g
    public java.lang.String getName() {
        return "Wireless Application Protocol Bitmap Format";
    }

    public final void h1(java.io.OutputStream outputStream, int i) throws java.io.IOException {
        boolean z = false;
        for (int i2 = 28; i2 > 0; i2 -= 7) {
            int i3 = (i >>> i2) & 127;
            if (i3 != 0 || z) {
                outputStream.write(i3 | 128);
                z = true;
            }
        }
        outputStream.write(i & 127);
    }

    @Override // Z20.g
    public boolean v(java.io.PrintWriter printWriter, c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        e1(abstractC0542a).a(printWriter);
        return true;
    }

    @Override // Z20.g
    public java.lang.String[] w() {
        return e;
    }

    @Override // Z20.g
    public Z20.d[] x() {
        return new Z20.d[]{Z20.e.WBMP};
    }
}
