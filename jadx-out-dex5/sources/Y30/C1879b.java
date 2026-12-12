package y30;

/* renamed from: y30.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1879b extends Z20.g<y30.C1880c> {
    public C1879b() {
        n(java.nio.ByteOrder.BIG_ENDIAN);
    }

    @Override // Z20.g
    public java.lang.String S() {
        return Z20.e.RGBE.getDefaultExtension();
    }

    @Override // Z20.g
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public java.awt.image.BufferedImage C(c30.AbstractC0542a abstractC0542a, y30.C1880c c1880c) throws Z20.h, java.io.IOException {
        y30.C1881d c1881d = new y30.C1881d(abstractC0542a);
        try {
            java.awt.image.DataBufferFloat dataBufferFloat = new java.awt.image.DataBufferFloat(c1881d.c(), c1881d.getWidth() * c1881d.getHeight());
            java.awt.image.BufferedImage bufferedImage = new java.awt.image.BufferedImage(new java.awt.image.ComponentColorModel(java.awt.color.ColorSpace.getInstance(1000), false, false, 1, dataBufferFloat.getDataType()), java.awt.image.Raster.createWritableRaster(new java.awt.image.BandedSampleModel(dataBufferFloat.getDataType(), c1881d.getWidth(), c1881d.getHeight(), 3), dataBufferFloat, new java.awt.Point()), false, (java.util.Hashtable) null);
            c1881d.close();
            return bufferedImage;
        } catch (java.lang.Throwable th) {
            try {
                c1881d.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // Z20.g
    /* renamed from: X0, reason: merged with bridge method [inline-methods] */
    public y30.C1880c V() {
        return new y30.C1880c();
    }

    @Override // Z20.g
    /* renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public byte[] l0(c30.AbstractC0542a abstractC0542a, y30.C1880c c1880c) throws Z20.h, java.io.IOException {
        return null;
    }

    @Override // Z20.g
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public Z20.f H0(c30.AbstractC0542a abstractC0542a, y30.C1880c c1880c) throws Z20.h, java.io.IOException {
        y30.C1881d c1881d = new y30.C1881d(abstractC0542a);
        try {
            Z20.f fVar = new Z20.f(getName(), 32, new java.util.ArrayList(), Z20.e.RGBE, getName(), c1881d.getHeight(), "image/vnd.radiance", 1, -1, -1.0f, -1, -1.0f, c1881d.getWidth(), false, false, false, Z20.f.a.RGB, Z20.f.b.ADAPTIVE_RLE);
            c1881d.close();
            return fVar;
        } finally {
        }
    }

    @Override // Z20.g
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public java.awt.Dimension K0(c30.AbstractC0542a abstractC0542a, y30.C1880c c1880c) throws Z20.h, java.io.IOException {
        y30.C1881d c1881d = new y30.C1881d(abstractC0542a);
        try {
            java.awt.Dimension dimension = new java.awt.Dimension(c1881d.getWidth(), c1881d.getHeight());
            c1881d.close();
            return dimension;
        } catch (java.lang.Throwable th) {
            try {
                c1881d.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // Z20.g
    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public b30.k Q0(c30.AbstractC0542a abstractC0542a, y30.C1880c c1880c) throws Z20.h, java.io.IOException {
        y30.C1881d c1881d = new y30.C1881d(abstractC0542a);
        try {
            b30.k kVarB = c1881d.b();
            c1881d.close();
            return kVarB;
        } catch (java.lang.Throwable th) {
            try {
                c1881d.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // Z20.g
    public java.lang.String getName() {
        return "Radiance HDR";
    }

    @Override // Z20.g
    public java.lang.String[] w() {
        return Z20.e.RGBE.getExtensions();
    }

    @Override // Z20.g
    public Z20.d[] x() {
        return new Z20.d[]{Z20.e.RGBE};
    }
}
