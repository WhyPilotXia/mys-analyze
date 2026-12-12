package org.apache.commons.imaging.formats.png;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class q extends org.apache.commons.imaging.formats.png.o {
    public q(int i, int i2, java.io.InputStream inputStream, java.awt.image.BufferedImage bufferedImage, org.apache.commons.imaging.formats.png.g gVar, int i3, int i4, r30.C1521h c1521h, org.apache.commons.imaging.formats.png.d dVar, t30.AbstractC1587a abstractC1587a) {
        super(i, i2, inputStream, bufferedImage, gVar, i3, i4, c1521h, dVar, abstractC1587a);
    }

    @Override // org.apache.commons.imaging.formats.png.o
    public void a() throws Z20.h, java.io.IOException {
        int iB = b(this.h * this.a);
        byte[] bArrC = null;
        for (int i = 0; i < this.b; i++) {
            bArrC = c(this.c, iB, bArrC, this.g);
            org.apache.commons.imaging.formats.png.a aVar = new org.apache.commons.imaging.formats.png.a(bArrC, this.h, this.f);
            for (int i2 = 0; i2 < this.a; i2++) {
                this.d.setRGB(i2, i, f(aVar, i2));
            }
        }
    }
}
