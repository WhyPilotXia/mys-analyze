package org.apache.commons.imaging.formats.png;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class n {

    public static class a {
        public final int a;
        public final int b;
        public final byte c;
        public final org.apache.commons.imaging.formats.png.g d;
        public final byte e;
        public final byte f;
        public final org.apache.commons.imaging.formats.png.e g;

        public a(int i, int i2, byte b, org.apache.commons.imaging.formats.png.g gVar, byte b2, byte b3, org.apache.commons.imaging.formats.png.e eVar) {
            this.a = i;
            this.b = i2;
            this.c = b;
            this.d = gVar;
            this.e = b2;
            this.f = b3;
            this.g = eVar;
        }
    }

    public final byte[] a(byte[] bArr) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        try {
            java.util.zip.DeflaterOutputStream deflaterOutputStream = new java.util.zip.DeflaterOutputStream(byteArrayOutputStream);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            } finally {
            }
        } catch (java.lang.Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final byte b(org.apache.commons.imaging.formats.png.g gVar, org.apache.commons.imaging.formats.png.l lVar) {
        byte bK = lVar.k();
        if (gVar.isBitDepthAllowed(bK)) {
            return bK;
        }
        return (byte) 8;
    }

    public final boolean c(java.lang.String str) {
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.ISO_8859_1;
        return str.equals(new java.lang.String(str.getBytes(charset), charset));
    }

    public final void d(java.io.OutputStream outputStream, org.apache.commons.imaging.formats.png.b bVar, byte[] bArr) throws java.io.IOException {
        q(outputStream, bArr == null ? 0 : bArr.length);
        outputStream.write(bVar.array);
        if (bArr != null) {
            outputStream.write(bArr);
        }
        org.apache.commons.imaging.formats.png.i iVar = new org.apache.commons.imaging.formats.png.i();
        byte[] bArr2 = bVar.array;
        long jE = iVar.e(bArr2, bArr2.length);
        if (bArr != null) {
            jE = iVar.a(jE, bArr, bArr.length);
        }
        q(outputStream, (int) iVar.c(jE));
    }

    public final void e(java.io.OutputStream outputStream, byte[] bArr) throws java.io.IOException {
        d(outputStream, org.apache.commons.imaging.formats.png.b.IDAT, bArr);
    }

    public final void f(java.io.OutputStream outputStream) throws java.io.IOException {
        d(outputStream, org.apache.commons.imaging.formats.png.b.IEND, null);
    }

    public final void g(java.io.OutputStream outputStream, org.apache.commons.imaging.formats.png.n.a aVar) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        q(byteArrayOutputStream, aVar.a);
        q(byteArrayOutputStream, aVar.b);
        byteArrayOutputStream.write(aVar.c & v60.C1740a.b);
        byteArrayOutputStream.write(aVar.d.getValue() & 255);
        byteArrayOutputStream.write(aVar.e & v60.C1740a.b);
        byteArrayOutputStream.write(aVar.f & v60.C1740a.b);
        byteArrayOutputStream.write(aVar.g.ordinal() & 255);
        d(outputStream, org.apache.commons.imaging.formats.png.b.IHDR, byteArrayOutputStream.toByteArray());
    }

    public final void h(java.io.OutputStream outputStream, int i, int i2, byte b) throws java.io.IOException {
        d(outputStream, org.apache.commons.imaging.formats.png.b.pHYs, new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255), (byte) ((i2 >> 24) & 255), (byte) ((i2 >> 16) & 255), (byte) ((i2 >> 8) & 255), (byte) (i2 & 255), b});
    }

    public final void i(java.io.OutputStream outputStream, M30.n nVar) throws java.io.IOException {
        int length = nVar.length();
        byte[] bArr = new byte[length * 3];
        for (int i = 0; i < length; i++) {
            int entry = nVar.getEntry(i);
            int i2 = i * 3;
            bArr[i2] = (byte) ((entry >> 16) & 255);
            bArr[i2 + 1] = (byte) ((entry >> 8) & 255);
            bArr[i2 + 2] = (byte) (entry & 255);
        }
        d(outputStream, org.apache.commons.imaging.formats.png.b.PLTE, bArr);
    }

    public final void j(java.io.OutputStream outputStream, double d, double d2, byte b) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        byteArrayOutputStream.write(b);
        java.lang.String strValueOf = java.lang.String.valueOf(d);
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.ISO_8859_1;
        byteArrayOutputStream.write(strValueOf.getBytes(charset));
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(java.lang.String.valueOf(d2).getBytes(charset));
        d(outputStream, org.apache.commons.imaging.formats.png.b.sCAL, byteArrayOutputStream.toByteArray());
    }

    public final void k(java.io.OutputStream outputStream, M30.n nVar) throws java.io.IOException {
        int length = nVar.length();
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) ((nVar.getEntry(i) >> 24) & 255);
        }
        d(outputStream, org.apache.commons.imaging.formats.png.b.tRNS, bArr);
    }

    public final void l(java.io.OutputStream outputStream, java.lang.String str) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        byteArrayOutputStream.write(org.apache.commons.imaging.formats.png.h.e.getBytes(java.nio.charset.StandardCharsets.ISO_8859_1));
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.UTF_8;
        byteArrayOutputStream.write(org.apache.commons.imaging.formats.png.h.e.getBytes(charset));
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(a(str.getBytes(charset)));
        d(outputStream, org.apache.commons.imaging.formats.png.b.iTXt, byteArrayOutputStream.toByteArray());
    }

    public final void m(java.io.OutputStream outputStream, org.apache.commons.imaging.formats.png.m.a aVar) throws Z20.i, java.io.IOException {
        if (!c(aVar.a)) {
            throw new Z20.i("Png tEXt chunk keyword is not ISO-8859-1: " + aVar.a);
        }
        if (!c(aVar.c)) {
            throw new Z20.i("Png tEXt chunk language tag is not ISO-8859-1: " + aVar.c);
        }
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        java.lang.String str = aVar.a;
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.ISO_8859_1;
        byteArrayOutputStream.write(str.getBytes(charset));
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(aVar.c.getBytes(charset));
        byteArrayOutputStream.write(0);
        java.lang.String str2 = aVar.d;
        java.nio.charset.Charset charset2 = java.nio.charset.StandardCharsets.UTF_8;
        byteArrayOutputStream.write(str2.getBytes(charset2));
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(a(aVar.b.getBytes(charset2)));
        d(outputStream, org.apache.commons.imaging.formats.png.b.iTXt, byteArrayOutputStream.toByteArray());
    }

    public final void n(java.io.OutputStream outputStream, org.apache.commons.imaging.formats.png.m.b bVar) throws Z20.i, java.io.IOException {
        if (!c(bVar.a)) {
            throw new Z20.i("Png tEXt chunk keyword is not ISO-8859-1: " + bVar.a);
        }
        if (!c(bVar.b)) {
            throw new Z20.i("Png tEXt chunk text is not ISO-8859-1: " + bVar.b);
        }
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        java.lang.String str = bVar.a;
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.ISO_8859_1;
        byteArrayOutputStream.write(str.getBytes(charset));
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(bVar.b.getBytes(charset));
        d(outputStream, org.apache.commons.imaging.formats.png.b.tEXt, byteArrayOutputStream.toByteArray());
    }

    public final void o(java.io.OutputStream outputStream, org.apache.commons.imaging.formats.png.m.c cVar) throws Z20.i, java.io.IOException {
        if (!c(cVar.a)) {
            throw new Z20.i("Png zTXt chunk keyword is not ISO-8859-1: " + cVar.a);
        }
        if (!c(cVar.b)) {
            throw new Z20.i("Png zTXt chunk text is not ISO-8859-1: " + cVar.b);
        }
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        java.lang.String str = cVar.a;
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.ISO_8859_1;
        byteArrayOutputStream.write(str.getBytes(charset));
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(a(cVar.b.getBytes(charset)));
        d(outputStream, org.apache.commons.imaging.formats.png.b.zTXt, byteArrayOutputStream.toByteArray());
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void p(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, org.apache.commons.imaging.formats.png.l lVar) throws Z20.i, java.io.IOException {
        org.apache.commons.imaging.formats.png.g colorType;
        org.apache.commons.imaging.formats.png.g gVar;
        boolean z;
        org.apache.commons.imaging.formats.png.g gVar2;
        M30.n nVarM;
        Z20.p pVarC;
        org.apache.commons.imaging.formats.png.f fVarL;
        boolean z2;
        java.lang.String strI;
        java.util.List<? extends org.apache.commons.imaging.formats.png.m> listM;
        int i;
        byte[] byteArray;
        int i2;
        byte[] byteArray2;
        org.apache.commons.imaging.formats.png.l lVar2 = lVar == null ? new org.apache.commons.imaging.formats.png.l() : lVar;
        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        boolean zH = new M30.o().h(bufferedImage);
        L30.a.c("hasAlpha: " + zH);
        boolean zJ = new M30.o().j(bufferedImage);
        L30.a.c("isGrayscale: " + zJ);
        boolean zN = lVar2.n();
        boolean zO = lVar2.o();
        if (zN && zO) {
            throw new Z20.i("Params: Cannot force both indexed and true color modes");
        }
        boolean z3 = false;
        if (zN) {
            colorType = org.apache.commons.imaging.formats.png.g.INDEXED_COLOR;
        } else {
            if (zO) {
                gVar = zH ? org.apache.commons.imaging.formats.png.g.TRUE_COLOR_WITH_ALPHA : org.apache.commons.imaging.formats.png.g.TRUE_COLOR;
                z = false;
                L30.a.c("colorType: " + gVar);
                byte b = b(gVar, lVar2);
                L30.a.c("bitDepth: " + ((int) b));
                gVar2 = org.apache.commons.imaging.formats.png.g.INDEXED_COLOR;
                L30.a.c("sampleDepth: " + ((int) (gVar != gVar2 ? (byte) 8 : b)));
                org.apache.commons.imaging.formats.png.h.b.f(outputStream);
                g(outputStream, new org.apache.commons.imaging.formats.png.n.a(width, height, b, gVar, (byte) 0, (byte) 0, org.apache.commons.imaging.formats.png.e.NONE));
                if (gVar != gVar2) {
                    M30.o oVar = new M30.o();
                    if (zH) {
                        nVarM = oVar.n(bufferedImage, zH, 256);
                        i(outputStream, nVarM);
                        k(outputStream, nVarM);
                    } else {
                        nVarM = oVar.m(bufferedImage, 256);
                        i(outputStream, nVarM);
                    }
                } else {
                    nVarM = null;
                }
                M30.n nVar = nVarM;
                pVarC = lVar2.c();
                if (pVarC != null) {
                    if (pVarC.m()) {
                        h(outputStream, (int) java.lang.Math.round(pVarC.e()), (int) java.lang.Math.round(pVarC.f()), (byte) 0);
                    } else {
                        h(outputStream, (int) java.lang.Math.round(pVarC.i()), (int) java.lang.Math.round(pVarC.p()), (byte) 1);
                    }
                }
                fVarL = lVar2.l();
                if (fVarL == null) {
                    z2 = true;
                    j(outputStream, fVarL.c(), fVarL.d(), fVarL.e() ? (byte) 1 : (byte) 2);
                } else {
                    z2 = true;
                }
                strI = lVar2.i();
                if (strI != null) {
                    l(outputStream, strI);
                }
                listM = lVar2.m();
                if (listM != null) {
                    for (org.apache.commons.imaging.formats.png.m mVar : listM) {
                        if (mVar instanceof org.apache.commons.imaging.formats.png.m.b) {
                            n(outputStream, (org.apache.commons.imaging.formats.png.m.b) mVar);
                        } else if (mVar instanceof org.apache.commons.imaging.formats.png.m.c) {
                            o(outputStream, (org.apache.commons.imaging.formats.png.m.c) mVar);
                        } else {
                            if (!(mVar instanceof org.apache.commons.imaging.formats.png.m.a)) {
                                throw new Z20.i("Unknown text to embed in PNG: " + mVar);
                            }
                            m(outputStream, (org.apache.commons.imaging.formats.png.m.a) mVar);
                        }
                    }
                }
                if (lVar2.p() || z || nVar != null) {
                    java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
                    if (gVar != org.apache.commons.imaging.formats.png.g.GREYSCALE_WITH_ALPHA && gVar != org.apache.commons.imaging.formats.png.g.TRUE_COLOR_WITH_ALPHA) {
                        z2 = false;
                    }
                    int[] iArr = new int[width];
                    i = 0;
                    while (i < height) {
                        M30.n nVar2 = nVar;
                        bufferedImage.getRGB(0, i, width, 1, iArr, 0, width);
                        byteArrayOutputStream.write(org.apache.commons.imaging.formats.png.c.NONE.ordinal());
                        for (int i3 = 0; i3 < width; i3++) {
                            int i4 = iArr[i3];
                            if (nVar2 != null) {
                                byteArrayOutputStream.write(nVar2.a(i4) & 255);
                            } else {
                                int i5 = (i4 >> 24) & 255;
                                int i6 = (i4 >> 16) & 255;
                                int i7 = (i4 >> 8) & 255;
                                int i8 = i4 & 255;
                                if (z) {
                                    byteArrayOutputStream.write(((i6 + i7) + i8) / 3);
                                } else {
                                    byteArrayOutputStream.write(i6);
                                    byteArrayOutputStream.write(i7);
                                    byteArrayOutputStream.write(i8);
                                }
                                if (z2) {
                                    byteArrayOutputStream.write(i5);
                                }
                            }
                        }
                        i++;
                        nVar = nVar2;
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                } else {
                    java.io.ByteArrayOutputStream byteArrayOutputStream2 = new java.io.ByteArrayOutputStream();
                    boolean z4 = (gVar == org.apache.commons.imaging.formats.png.g.GREYSCALE_WITH_ALPHA || gVar == org.apache.commons.imaging.formats.png.g.TRUE_COLOR_WITH_ALPHA) ? z2 : false;
                    int[] iArr2 = new int[width];
                    int i9 = 0;
                    while (i9 < height) {
                        int i10 = height;
                        int i11 = width;
                        bufferedImage.getRGB(0, i9, width, 1, iArr2, 0, i11);
                        byteArrayOutputStream2.write(org.apache.commons.imaging.formats.png.c.SUB.ordinal());
                        int i12 = 0;
                        int i13 = 0;
                        int i14 = 0;
                        int i15 = 0;
                        int i16 = 0;
                        while (i16 < i11) {
                            int i17 = iArr2[i16];
                            int i18 = (i17 >> 24) & 255;
                            int i19 = (i17 >> 16) & 255;
                            int i20 = (i17 >> 8) & 255;
                            int i21 = i17 & 255;
                            byteArrayOutputStream2.write(i19 - i12);
                            byteArrayOutputStream2.write(i20 - i13);
                            byteArrayOutputStream2.write(i21 - i14);
                            if (z4) {
                                byteArrayOutputStream2.write(i18 - i15);
                                i15 = i18;
                            }
                            i16++;
                            i14 = i21;
                            i12 = i19;
                            i13 = i20;
                        }
                        i9++;
                        width = i11;
                        height = i10;
                        z3 = false;
                    }
                    byteArray = byteArrayOutputStream2.toByteArray();
                }
                java.io.ByteArrayOutputStream byteArrayOutputStream3 = new java.io.ByteArrayOutputStream();
                java.util.zip.DeflaterOutputStream deflaterOutputStream = new java.util.zip.DeflaterOutputStream(byteArrayOutputStream3, new java.util.zip.Deflater(-1), x60.c.s);
                i2 = 0;
                while (i2 < byteArray.length) {
                    int length = byteArray.length;
                    int i22 = i2 + x60.c.s;
                    deflaterOutputStream.write(byteArray, i2, java.lang.Math.min(length, i22) - i2);
                    deflaterOutputStream.flush();
                    byteArrayOutputStream3.flush();
                    byte[] byteArray3 = byteArrayOutputStream3.toByteArray();
                    byteArrayOutputStream3.reset();
                    if (byteArray3.length > 0) {
                        e(outputStream, byteArray3);
                    }
                    i2 = i22;
                }
                deflaterOutputStream.finish();
                byteArray2 = byteArrayOutputStream3.toByteArray();
                if (byteArray2.length > 0) {
                    e(outputStream, byteArray2);
                }
                f(outputStream);
                outputStream.close();
            }
            colorType = org.apache.commons.imaging.formats.png.g.getColorType(zH, zJ);
        }
        z = zJ;
        gVar = colorType;
        L30.a.c("colorType: " + gVar);
        byte b2 = b(gVar, lVar2);
        L30.a.c("bitDepth: " + ((int) b2));
        gVar2 = org.apache.commons.imaging.formats.png.g.INDEXED_COLOR;
        if (gVar != gVar2) {
        }
        L30.a.c("sampleDepth: " + ((int) (gVar != gVar2 ? (byte) 8 : b2)));
        org.apache.commons.imaging.formats.png.h.b.f(outputStream);
        g(outputStream, new org.apache.commons.imaging.formats.png.n.a(width, height, b2, gVar, (byte) 0, (byte) 0, org.apache.commons.imaging.formats.png.e.NONE));
        if (gVar != gVar2) {
        }
        M30.n nVar3 = nVarM;
        pVarC = lVar2.c();
        if (pVarC != null) {
        }
        fVarL = lVar2.l();
        if (fVarL == null) {
        }
        strI = lVar2.i();
        if (strI != null) {
        }
        listM = lVar2.m();
        if (listM != null) {
        }
        if (lVar2.p()) {
            java.io.ByteArrayOutputStream byteArrayOutputStream4 = new java.io.ByteArrayOutputStream();
            if (gVar != org.apache.commons.imaging.formats.png.g.GREYSCALE_WITH_ALPHA) {
                z2 = false;
            }
            int[] iArr3 = new int[width];
            i = 0;
            while (i < height) {
            }
            byteArray = byteArrayOutputStream4.toByteArray();
        }
        java.io.ByteArrayOutputStream byteArrayOutputStream32 = new java.io.ByteArrayOutputStream();
        java.util.zip.DeflaterOutputStream deflaterOutputStream2 = new java.util.zip.DeflaterOutputStream(byteArrayOutputStream32, new java.util.zip.Deflater(-1), x60.c.s);
        i2 = 0;
        while (i2 < byteArray.length) {
        }
        deflaterOutputStream2.finish();
        byteArray2 = byteArrayOutputStream32.toByteArray();
        if (byteArray2.length > 0) {
        }
        f(outputStream);
        outputStream.close();
    }

    public final void q(java.io.OutputStream outputStream, int i) throws java.io.IOException {
        outputStream.write((i >> 24) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write(i & 255);
    }
}
