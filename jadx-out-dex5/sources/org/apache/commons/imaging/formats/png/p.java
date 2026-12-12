package org.apache.commons.imaging.formats.png;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class p extends org.apache.commons.imaging.formats.png.o {
    public static final int[] l = {0, 0, 4, 0, 2, 0, 1};
    public static final int[] m = {0, 4, 0, 2, 0, 1, 0};
    public static final int[] n = {8, 8, 8, 4, 4, 2, 2};
    public static final int[] o = {8, 8, 4, 4, 2, 2, 1};

    public p(int i, int i2, java.io.InputStream inputStream, java.awt.image.BufferedImage bufferedImage, org.apache.commons.imaging.formats.png.g gVar, int i3, int i4, r30.C1521h c1521h, org.apache.commons.imaging.formats.png.d dVar, t30.AbstractC1587a abstractC1587a) {
        super(i, i2, inputStream, bufferedImage, gVar, i3, i4, c1521h, dVar, abstractC1587a);
    }

    @Override // org.apache.commons.imaging.formats.png.o
    public void a() throws Z20.h, java.io.IOException {
        for (int i = 1; i <= 7; i++) {
            int i2 = i - 1;
            byte[] bArrC = null;
            for (int i3 = l[i2]; i3 < this.b; i3 += n[i2]) {
                int i4 = m[i2];
                int i5 = this.a;
                if (i4 < i5) {
                    bArrC = c(this.c, b(this.h * ((((i5 - i4) - 1) / o[i2]) + 1)), bArrC, this.g);
                    org.apache.commons.imaging.formats.png.a aVar = new org.apache.commons.imaging.formats.png.a(bArrC, this.h, this.f);
                    int i6 = i4;
                    int i7 = 0;
                    while (i6 < this.a) {
                        i(i6, i3, this.d, aVar, i7);
                        i6 += o[i2];
                        i7++;
                    }
                }
            }
        }
    }

    public final void i(int i, int i2, java.awt.image.BufferedImage bufferedImage, org.apache.commons.imaging.formats.png.a aVar, int i3) throws Z20.h, java.io.IOException {
        bufferedImage.setRGB(i, i2, f(aVar, i3));
    }
}
