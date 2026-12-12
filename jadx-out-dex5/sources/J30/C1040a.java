package j30;

/* renamed from: j30.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1040a extends Z20.g<j30.C1041b> {
    public static final java.lang.String d;
    public static final java.lang.String[] e;

    /* renamed from: j30.a$a, reason: collision with other inner class name */
    public static class C0137a {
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
        public final int k;

        public C0137a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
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
            this.k = i11;
        }

        public void a(java.io.PrintWriter printWriter) {
            printWriter.println("BitmapHeader");
            printWriter.println("Size: " + this.a);
            printWriter.println("Width: " + this.b);
            printWriter.println("Height: " + this.c);
            printWriter.println("Planes: " + this.d);
            printWriter.println("BitCount: " + this.e);
            printWriter.println("Compression: " + this.f);
            printWriter.println("SizeImage: " + this.g);
            printWriter.println("XPelsPerMeter: " + this.h);
            printWriter.println("YPelsPerMeter: " + this.i);
            printWriter.println("ColorsUsed: " + this.j);
            printWriter.println("ColorsImportant: " + this.k);
        }
    }

    /* renamed from: j30.a$b */
    public static class b extends j30.C1040a.d {
        public final j30.C1040a.C0137a b;
        public final java.awt.image.BufferedImage c;

        public b(j30.C1040a.e eVar, j30.C1040a.C0137a c0137a, java.awt.image.BufferedImage bufferedImage) {
            super(eVar);
            this.b = c0137a;
            this.c = bufferedImage;
        }

        @Override // j30.C1040a.d
        public void b(java.io.PrintWriter printWriter) {
            printWriter.println("BitmapIconData");
            this.b.a(printWriter);
            printWriter.println();
        }

        @Override // j30.C1040a.d
        public java.awt.image.BufferedImage c() throws Z20.h {
            return this.c;
        }
    }

    /* renamed from: j30.a$c */
    public static class c {
        public final int a;
        public final int b;
        public final int c;

        public c(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        public void a(java.io.PrintWriter printWriter) {
            printWriter.println("FileHeader");
            printWriter.println("Reserved: " + this.a);
            printWriter.println("IconType: " + this.b);
            printWriter.println("IconCount: " + this.c);
            printWriter.println();
        }
    }

    /* renamed from: j30.a$d */
    public static abstract class d {
        public final j30.C1040a.e a;

        public d(j30.C1040a.e eVar) {
            this.a = eVar;
        }

        public void a(java.io.PrintWriter printWriter) {
            this.a.a(printWriter);
            printWriter.println();
            b(printWriter);
        }

        public abstract void b(java.io.PrintWriter printWriter);

        public abstract java.awt.image.BufferedImage c() throws Z20.h;
    }

    /* renamed from: j30.a$e */
    public static class e {
        public final byte a;
        public final byte b;
        public final byte c;
        public final byte d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;

        public e(byte b, byte b2, byte b3, byte b4, int i, int i2, int i3, int i4) {
            this.a = b;
            this.b = b2;
            this.c = b3;
            this.d = b4;
            this.e = i;
            this.f = i2;
            this.g = i3;
            this.h = i4;
        }

        public void a(java.io.PrintWriter printWriter) {
            printWriter.println("IconInfo");
            printWriter.println("Width: " + ((int) this.a));
            printWriter.println("Height: " + ((int) this.b));
            printWriter.println("ColorCount: " + ((int) this.c));
            printWriter.println("Reserved: " + ((int) this.d));
            printWriter.println("Planes: " + this.e);
            printWriter.println("BitCount: " + this.f);
            printWriter.println("ImageSize: " + this.g);
            printWriter.println("ImageOffset: " + this.h);
        }
    }

    /* renamed from: j30.a$f */
    public static class f {
        public final j30.C1040a.c a;
        public final j30.C1040a.d[] b;

        public f(j30.C1040a.c cVar, j30.C1040a.d[] dVarArr) {
            this.a = cVar;
            this.b = dVarArr;
        }
    }

    /* renamed from: j30.a$g */
    public static class g extends j30.C1040a.d {
        public final java.awt.image.BufferedImage b;

        public g(j30.C1040a.e eVar, java.awt.image.BufferedImage bufferedImage) {
            super(eVar);
            this.b = bufferedImage;
        }

        @Override // j30.C1040a.d
        public void b(java.io.PrintWriter printWriter) {
            printWriter.println("PNGIconData");
            printWriter.println();
        }

        @Override // j30.C1040a.d
        public java.awt.image.BufferedImage c() {
            return this.b;
        }
    }

    static {
        Z20.e eVar = Z20.e.ICO;
        d = eVar.getDefaultExtension();
        e = eVar.getExtensions();
    }

    public C1040a() {
        super.n(java.nio.ByteOrder.LITTLE_ENDIAN);
    }

    @Override // Z20.g
    public java.lang.String S() {
        return d;
    }

    @Override // Z20.g
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public final java.awt.image.BufferedImage C(c30.AbstractC0542a abstractC0542a, j30.C1041b c1041b) throws Z20.h, java.io.IOException {
        j30.C1040a.f fVarG1 = g1(abstractC0542a);
        if (fVarG1.a.c > 0) {
            return fVarG1.b[0].c();
        }
        throw new Z20.h("No icons in ICO file");
    }

    @Override // Z20.g
    /* renamed from: X0, reason: merged with bridge method [inline-methods] */
    public j30.C1041b V() {
        return new j30.C1041b();
    }

    @Override // Z20.g
    /* renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public byte[] l0(c30.AbstractC0542a abstractC0542a, j30.C1041b c1041b) throws Z20.h, java.io.IOException {
        return null;
    }

    @Override // Z20.g
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public Z20.f H0(c30.AbstractC0542a abstractC0542a, j30.C1041b c1041b) throws Z20.h, java.io.IOException {
        return null;
    }

    @Override // Z20.g
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public java.awt.Dimension K0(c30.AbstractC0542a abstractC0542a, j30.C1041b c1041b) throws Z20.h, java.io.IOException {
        return null;
    }

    @Override // Z20.g
    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public b30.k Q0(c30.AbstractC0542a abstractC0542a, j30.C1041b c1041b) throws Z20.h, java.io.IOException {
        return null;
    }

    public final j30.C1040a.d c1(byte[] bArr, j30.C1040a.e eVar) throws Z20.h, java.io.IOException {
        int iO;
        int iO2;
        int iO3;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        int i8;
        java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bArr);
        int iO4 = b30.C0522d.o("size", byteArrayInputStream, "Not a Valid ICO File", j());
        int iO5 = b30.C0522d.o("width", byteArrayInputStream, "Not a Valid ICO File", j());
        int iO6 = b30.C0522d.o("height", byteArrayInputStream, "Not a Valid ICO File", j());
        int iM = b30.C0522d.m("planes", byteArrayInputStream, "Not a Valid ICO File", j());
        int iM2 = b30.C0522d.m("bitCount", byteArrayInputStream, "Not a Valid ICO File", j());
        int iO7 = b30.C0522d.o(e60.C0802s.q0, byteArrayInputStream, "Not a Valid ICO File", j());
        int iO8 = b30.C0522d.o("sizeImage", byteArrayInputStream, "Not a Valid ICO File", j());
        int iO9 = b30.C0522d.o("xPelsPerMeter", byteArrayInputStream, "Not a Valid ICO File", j());
        int iO10 = b30.C0522d.o("yPelsPerMeter", byteArrayInputStream, "Not a Valid ICO File", j());
        int iO11 = b30.C0522d.o("colorsUsed", byteArrayInputStream, "Not a Valid ICO File", j());
        int iO12 = b30.C0522d.o("ColorsImportant", byteArrayInputStream, "Not a Valid ICO File", j());
        if (iO7 == 3) {
            iO3 = b30.C0522d.o("redMask", byteArrayInputStream, "Not a Valid ICO File", j());
            iO2 = b30.C0522d.o("greenMask", byteArrayInputStream, "Not a Valid ICO File", j());
            iO = b30.C0522d.o("blueMask", byteArrayInputStream, "Not a Valid ICO File", j());
        } else {
            iO = 0;
            iO2 = 0;
            iO3 = 0;
        }
        int i9 = iO;
        byte[] bArrT = b30.C0522d.t("RestOfFile", byteArrayInputStream, byteArrayInputStream.available());
        if (iO4 != 40) {
            throw new Z20.h("Not a Valid ICO File: Wrong bitmap header size " + iO4);
        }
        if (iM != 1) {
            throw new Z20.h("Not a Valid ICO File: Planes can't be " + iM);
        }
        if (iO7 == 0 && iM2 == 32) {
            i3 = org.apache.commons.compress.archivers.zip.X.g;
            i5 = 65280;
            i = -16777216;
            i2 = 3;
            i4 = 255;
        } else {
            i = 0;
            int i10 = iO2;
            i2 = iO7;
            i3 = iO3;
            i4 = i9;
            i5 = i10;
        }
        int i11 = i3;
        int i12 = i2;
        j30.C1040a.C0137a c0137a = new j30.C1040a.C0137a(iO4, iO5, iO6, iM, iM2, i12, iO8, iO9, iO10, iO11, iO12);
        int i13 = (((iO11 != 0 || iM2 > 8) ? iO11 : 1 << iM2) * 4) + 70;
        int length = bArrT.length + 70;
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream(length);
        b30.e eVar2 = new b30.e(byteArrayOutputStream, java.nio.ByteOrder.LITTLE_ENDIAN);
        try {
            eVar2.write(66);
            eVar2.write(77);
            eVar2.f(length);
            eVar2.f(0);
            eVar2.f(i13);
            eVar2.f(56);
            eVar2.f(iO5);
            eVar2.f(iO6 / 2);
            eVar2.d(iM);
            eVar2.d(iM2);
            eVar2.f(i12);
            eVar2.f(iO8);
            eVar2.f(iO9);
            eVar2.f(iO10);
            eVar2.f(iO11);
            eVar2.f(iO12);
            eVar2.f(i11);
            eVar2.f(i5);
            eVar2.f(i4);
            eVar2.f(i);
            eVar2.write(bArrT);
            eVar2.flush();
            eVar2.close();
            java.io.ByteArrayInputStream byteArrayInputStream2 = new java.io.ByteArrayInputStream(byteArrayOutputStream.toByteArray());
            byte[] bArrU = null;
            java.awt.image.BufferedImage bufferedImageY0 = new f30.C0850c().Y0(byteArrayInputStream2, null);
            int i14 = (iO5 + 7) / 8;
            int i15 = i14 % 4;
            if (i15 != 0) {
                i14 += 4 - i15;
            }
            try {
                bArrU = b30.C0522d.u("transparency_map", byteArrayInputStream2, (iO6 / 2) * i14, "Not a Valid ICO File");
                i6 = 32;
            } catch (java.io.IOException e2) {
                i6 = 32;
                if (iM2 != 32) {
                    throw e2;
                }
            }
            if (iM2 == i6) {
                z = true;
                for (int i16 = 0; z && i16 < bufferedImageY0.getHeight(); i16++) {
                    int i17 = 0;
                    while (true) {
                        if (i17 >= bufferedImageY0.getWidth()) {
                            break;
                        }
                        if ((bufferedImageY0.getRGB(i17, i16) & (-16777216)) != 0) {
                            z = false;
                            break;
                        }
                        i17++;
                    }
                }
            } else {
                z = true;
            }
            if (z) {
                java.awt.image.BufferedImage bufferedImage = new java.awt.image.BufferedImage(bufferedImageY0.getWidth(), bufferedImageY0.getHeight(), 2);
                for (int i18 = 0; i18 < bufferedImage.getHeight(); i18++) {
                    for (int i19 = 0; i19 < bufferedImage.getWidth(); i19++) {
                        if (bArrU != null) {
                            i7 = 255;
                            if ((((bArrU[(((bufferedImageY0.getHeight() - i18) - 1) * i14) + (i19 / 8)] & v60.C1740a.b) >> (7 - (i19 % 8))) & 1) != 0) {
                                i8 = 0;
                            }
                            bufferedImage.setRGB(i19, i18, (i8 << 24) | (16777215 & bufferedImageY0.getRGB(i19, i18)));
                        } else {
                            i7 = 255;
                        }
                        i8 = i7;
                        bufferedImage.setRGB(i19, i18, (i8 << 24) | (16777215 & bufferedImageY0.getRGB(i19, i18)));
                    }
                }
                bufferedImageY0 = bufferedImage;
            }
            return new j30.C1040a.b(eVar, c0137a, bufferedImageY0);
        } finally {
        }
    }

    public final j30.C1040a.c d1(java.io.InputStream inputStream) throws Z20.h, java.io.IOException {
        int iM = b30.C0522d.m("Reserved", inputStream, "Not a Valid ICO File", j());
        int iM2 = b30.C0522d.m("IconType", inputStream, "Not a Valid ICO File", j());
        int iM3 = b30.C0522d.m("IconCount", inputStream, "Not a Valid ICO File", j());
        if (iM != 0) {
            throw new Z20.h("Not a Valid ICO File: reserved is " + iM);
        }
        if (iM2 == 1 || iM2 == 2) {
            return new j30.C1040a.c(iM, iM2, iM3);
        }
        throw new Z20.h("Not a Valid ICO File: icon type is " + iM2);
    }

    public final j30.C1040a.d e1(byte[] bArr, j30.C1040a.e eVar) throws Z20.h, java.io.IOException {
        return Z20.l.S(bArr).equals(Z20.e.PNG) ? new j30.C1040a.g(eVar, Z20.l.o(bArr)) : c1(bArr, eVar);
    }

    public final j30.C1040a.e f1(java.io.InputStream inputStream) throws java.io.IOException {
        return new j30.C1040a.e(b30.C0522d.r("Width", inputStream, "Not a Valid ICO File"), b30.C0522d.r("Height", inputStream, "Not a Valid ICO File"), b30.C0522d.r("ColorCount", inputStream, "Not a Valid ICO File"), b30.C0522d.r("Reserved", inputStream, "Not a Valid ICO File"), b30.C0522d.m("Planes", inputStream, "Not a Valid ICO File", j()), b30.C0522d.m("BitCount", inputStream, "Not a Valid ICO File", j()), b30.C0522d.o("ImageSize", inputStream, "Not a Valid ICO File", j()), b30.C0522d.o("ImageOffset", inputStream, "Not a Valid ICO File", j()));
    }

    public final j30.C1040a.f g1(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        int i;
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            j30.C1040a.c cVarD1 = d1(inputStreamF);
            j30.C1040a.e[] eVarArr = new j30.C1040a.e[cVarD1.c];
            int i2 = 0;
            while (true) {
                i = cVarD1.c;
                if (i2 >= i) {
                    break;
                }
                eVarArr[i2] = f1(inputStreamF);
                i2++;
            }
            j30.C1040a.d[] dVarArr = new j30.C1040a.d[i];
            for (int i3 = 0; i3 < cVarD1.c; i3++) {
                j30.C1040a.e eVar = eVarArr[i3];
                dVarArr[i3] = e1(abstractC0542a.b(eVar.h, eVar.g), eVarArr[i3]);
            }
            j30.C1040a.f fVar = new j30.C1040a.f(cVarD1, dVarArr);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return fVar;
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
        return "ico-Custom";
    }

    @Override // Z20.g
    /* renamed from: h1, reason: merged with bridge method [inline-methods] */
    public void V0(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, j30.C1041b c1041b) throws Z20.i, java.io.IOException {
        Z20.p pVarC = (c1041b == null ? new j30.C1041b() : c1041b).c();
        M30.o oVar = new M30.o();
        M30.q qVarL = oVar.l(bufferedImage, 256);
        int i = qVarL == null ? oVar.h(bufferedImage) ? 32 : 24 : qVarL.length() <= 2 ? 1 : qVarL.length() <= 16 ? 4 : 8;
        b30.e eVar = new b30.e(outputStream, java.nio.ByteOrder.LITTLE_ENDIAN);
        int width = ((bufferedImage.getWidth() * i) + 7) / 8;
        int i2 = width % 4;
        if (i2 != 0) {
            width += 4 - i2;
        }
        int width2 = (bufferedImage.getWidth() + 7) / 8;
        int i3 = width2 % 4;
        if (i3 != 0) {
            width2 += 4 - i3;
        }
        int height = ((i <= 8 ? 1 << i : 0) * 4) + 40 + (bufferedImage.getHeight() * width) + (bufferedImage.getHeight() * width2);
        eVar.d(0);
        eVar.d(1);
        eVar.d(1);
        int width3 = bufferedImage.getWidth();
        int height2 = bufferedImage.getHeight();
        if (width3 > 255 || height2 > 255) {
            height2 = 0;
            width3 = 0;
        }
        eVar.write(width3);
        eVar.write(height2);
        eVar.write(i >= 8 ? 0 : 1 << i);
        eVar.write(0);
        eVar.d(1);
        eVar.d(i);
        eVar.f(height);
        eVar.f(22);
        eVar.f(40);
        eVar.f(bufferedImage.getWidth());
        eVar.f(bufferedImage.getHeight() * 2);
        eVar.d(1);
        eVar.d(i);
        eVar.f(0);
        eVar.f(0);
        eVar.f(pVarC == null ? 0 : (int) java.lang.Math.round(pVarC.i()));
        eVar.f(pVarC == null ? 0 : (int) java.lang.Math.round(pVarC.i()));
        eVar.f(0);
        eVar.f(0);
        if (qVarL != null) {
            for (int i4 = 0; i4 < (1 << i); i4++) {
                if (i4 < qVarL.length()) {
                    eVar.e(qVarL.getEntry(i4));
                    eVar.write(0);
                } else {
                    eVar.f(0);
                }
            }
        }
        int width4 = width - (((bufferedImage.getWidth() * i) + 7) / 8);
        int iA = 0;
        int i5 = 0;
        for (int height3 = bufferedImage.getHeight() - 1; height3 >= 0; height3--) {
            for (int i6 = 0; i6 < bufferedImage.getWidth(); i6++) {
                int rgb = bufferedImage.getRGB(i6, height3);
                if (qVarL == null) {
                    if (i == 24) {
                        eVar.e(rgb);
                    } else if (i == 32) {
                        eVar.f(rgb);
                    }
                } else if (i < 8) {
                    iA = (iA << i) | qVarL.a(rgb & X50.r.q);
                    i5 += i;
                    if (i5 >= 8) {
                        eVar.write(iA & 255);
                        iA = 0;
                        i5 = 0;
                    }
                } else if (i == 8) {
                    eVar.write(qVarL.a(rgb & X50.r.q) & 255);
                }
            }
            if (i5 > 0) {
                eVar.write((iA << (8 - i5)) & 255);
                iA = 0;
                i5 = 0;
            }
            for (int i7 = 0; i7 < width4; i7++) {
                eVar.write(0);
            }
        }
        int width5 = width2 - ((bufferedImage.getWidth() + 7) / 8);
        for (int height4 = bufferedImage.getHeight() - 1; height4 >= 0; height4--) {
            for (int i8 = 0; i8 < bufferedImage.getWidth(); i8++) {
                iA <<= 1;
                if (((bufferedImage.getRGB(i8, height4) >> 24) & 255) == 0) {
                    iA |= 1;
                }
                i5++;
                if (i5 >= 8) {
                    eVar.write(iA & 255);
                    iA = 0;
                    i5 = 0;
                }
            }
            if (i5 > 0) {
                eVar.write((iA << (8 - i5)) & 255);
                iA = 0;
                i5 = 0;
            }
            for (int i9 = 0; i9 < width5; i9++) {
                eVar.write(0);
            }
        }
        eVar.close();
    }

    @Override // Z20.g
    public boolean v(java.io.PrintWriter printWriter, c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        j30.C1040a.f fVarG1 = g1(abstractC0542a);
        fVarG1.a.a(printWriter);
        for (j30.C1040a.d dVar : fVarG1.b) {
            dVar.a(printWriter);
        }
        return true;
    }

    @Override // Z20.g
    public java.lang.String[] w() {
        return e;
    }

    @Override // Z20.g
    public Z20.d[] x() {
        return new Z20.d[]{Z20.e.ICO};
    }

    @Override // Z20.g
    public java.util.List<java.awt.image.BufferedImage> y(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        j30.C1040a.f fVarG1 = g1(abstractC0542a);
        j30.C1040a.c cVar = fVarG1.a;
        java.util.ArrayList arrayList = new java.util.ArrayList(cVar.c);
        for (int i = 0; i < cVar.c; i++) {
            arrayList.add(fVarG1.b[i].c());
        }
        return arrayList;
    }
}
