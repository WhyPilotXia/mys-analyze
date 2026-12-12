package org.apache.commons.imaging.formats.png;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class o {
    public final int a;
    public final int b;
    public final java.io.InputStream c;
    public final java.awt.image.BufferedImage d;
    public final org.apache.commons.imaging.formats.png.g e;
    public final int f;
    public final int g;
    public final int h;
    public final r30.C1521h i;
    public final org.apache.commons.imaging.formats.png.d j;
    public final t30.AbstractC1587a k;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[org.apache.commons.imaging.formats.png.c.values().length];
            b = iArr;
            try {
                iArr[org.apache.commons.imaging.formats.png.c.NONE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                b[org.apache.commons.imaging.formats.png.c.SUB.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                b[org.apache.commons.imaging.formats.png.c.UP.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                b[org.apache.commons.imaging.formats.png.c.AVERAGE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                b[org.apache.commons.imaging.formats.png.c.PAETH.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[org.apache.commons.imaging.formats.png.g.values().length];
            a = iArr2;
            try {
                iArr2[org.apache.commons.imaging.formats.png.g.GREYSCALE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                a[org.apache.commons.imaging.formats.png.g.TRUE_COLOR.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                a[org.apache.commons.imaging.formats.png.g.INDEXED_COLOR.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                a[org.apache.commons.imaging.formats.png.g.GREYSCALE_WITH_ALPHA.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            try {
                a[org.apache.commons.imaging.formats.png.g.TRUE_COLOR_WITH_ALPHA.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
        }
    }

    public o(int i, int i2, java.io.InputStream inputStream, java.awt.image.BufferedImage bufferedImage, org.apache.commons.imaging.formats.png.g gVar, int i3, int i4, r30.C1521h c1521h, org.apache.commons.imaging.formats.png.d dVar, t30.AbstractC1587a abstractC1587a) {
        this.a = i;
        this.b = i2;
        this.c = inputStream;
        this.d = bufferedImage;
        this.e = gVar;
        this.f = i3;
        this.g = b(i4);
        this.h = i4;
        this.i = c1521h;
        this.j = dVar;
        this.k = abstractC1587a;
    }

    public abstract void a() throws Z20.h, java.io.IOException;

    public final int b(int i) {
        return (i + 7) / 8;
    }

    public byte[] c(java.io.InputStream inputStream, int i, byte[] bArr, int i2) throws Z20.h, java.io.IOException {
        int i3 = inputStream.read();
        if (i3 < 0) {
            throw new Z20.h("PNG: missing filter type");
        }
        if (i3 < org.apache.commons.imaging.formats.png.c.values().length) {
            return h(org.apache.commons.imaging.formats.png.c.values()[i3], b30.C0522d.u("scanline", inputStream, i, "PNG: missing image data"), bArr, i2);
        }
        throw new Z20.h("PNG: unknown filterType: " + i3);
    }

    public final int d(int i, int i2, int i3, int i4) {
        return ((i & 255) << 24) | ((i2 & 255) << 16) | ((i3 & 255) << 8) | (i4 & 255);
    }

    public final int e(int i, int i2, int i3) {
        return d(255, i, i2, i3);
    }

    public int f(org.apache.commons.imaging.formats.png.a aVar, int i) throws Z20.h, java.io.IOException {
        int i2 = org.apache.commons.imaging.formats.png.o.a.a[this.e.ordinal()];
        if (i2 == 1) {
            int iB = aVar.b(i, 0);
            org.apache.commons.imaging.formats.png.d dVar = this.j;
            if (dVar != null) {
                iB = dVar.b(iB);
            }
            int iE = e(iB, iB, iB);
            t30.AbstractC1587a abstractC1587a = this.k;
            return abstractC1587a != null ? abstractC1587a.o(iE, iB) : iE;
        }
        if (i2 == 2) {
            int iB2 = aVar.b(i, 0);
            int iB3 = aVar.b(i, 1);
            int iB4 = aVar.b(i, 2);
            int iE2 = e(iB2, iB3, iB4);
            t30.AbstractC1587a abstractC1587a2 = this.k;
            if (abstractC1587a2 != null) {
                iE2 = abstractC1587a2.o(iE2, -1);
            }
            org.apache.commons.imaging.formats.png.d dVar2 = this.j;
            return dVar2 != null ? d((iE2 & (-16777216)) >> 24, dVar2.b(iB2), this.j.b(iB3), this.j.b(iB4)) : iE2;
        }
        if (i2 == 3) {
            if (this.i == null) {
                throw new Z20.h("A PLTE chunk is required for an indexed color type.");
            }
            int iA = aVar.a(i, 0);
            int iS = this.i.s(iA);
            t30.AbstractC1587a abstractC1587a3 = this.k;
            return abstractC1587a3 != null ? abstractC1587a3.o(iS, iA) : iS;
        }
        if (i2 == 4) {
            int iB5 = aVar.b(i, 0);
            int iB6 = aVar.b(i, 1);
            org.apache.commons.imaging.formats.png.d dVar3 = this.j;
            if (dVar3 != null) {
                iB5 = dVar3.b(iB5);
            }
            return d(iB6, iB5, iB5, iB5);
        }
        if (i2 != 5) {
            throw new Z20.h("PNG: unknown color type: " + this.e);
        }
        int iB7 = aVar.b(i, 0);
        int iB8 = aVar.b(i, 1);
        int iB9 = aVar.b(i, 2);
        int iB10 = aVar.b(i, 3);
        org.apache.commons.imaging.formats.png.d dVar4 = this.j;
        if (dVar4 != null) {
            iB7 = dVar4.b(iB7);
            iB8 = this.j.b(iB8);
            iB9 = this.j.b(iB9);
        }
        return d(iB10, iB7, iB8, iB9);
    }

    public s30.InterfaceC1544a g(org.apache.commons.imaging.formats.png.c cVar, int i) {
        int i2 = org.apache.commons.imaging.formats.png.o.a.b[cVar.ordinal()];
        if (i2 == 1) {
            return new s30.C1546c();
        }
        if (i2 == 2) {
            return new s30.e(i);
        }
        if (i2 == 3) {
            return new s30.f();
        }
        if (i2 == 4) {
            return new s30.C1545b(i);
        }
        if (i2 != 5) {
            return null;
        }
        return new s30.d(i);
    }

    public byte[] h(org.apache.commons.imaging.formats.png.c cVar, byte[] bArr, byte[] bArr2, int i) throws Z20.h, java.io.IOException {
        s30.InterfaceC1544a interfaceC1544aG = g(cVar, i);
        byte[] bArr3 = new byte[bArr.length];
        interfaceC1544aG.a(bArr, bArr3, bArr2);
        return bArr3;
    }
}
