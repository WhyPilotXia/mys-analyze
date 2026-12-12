package b30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j {
    public final int[] a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;

    public j(int i, int i2, boolean z) throws java.awt.image.RasterFormatException {
        b(i, i2);
        this.a = new int[i * i2];
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.awt.image.RasterFormatException */
    public final void a(int i, int i2, int i3, int i4) throws java.awt.image.RasterFormatException {
        int i5;
        int i6;
        if (i3 <= 0) {
            throw new java.awt.image.RasterFormatException("negative or zero subimage width");
        }
        if (i4 <= 0) {
            throw new java.awt.image.RasterFormatException("negative or zero subimage height");
        }
        if (i < 0 || i >= (i5 = this.b)) {
            throw new java.awt.image.RasterFormatException("subimage x is outside raster");
        }
        if (i + i3 > i5) {
            throw new java.awt.image.RasterFormatException("subimage (x+width) is outside raster");
        }
        if (i2 < 0 || i2 >= (i6 = this.c)) {
            throw new java.awt.image.RasterFormatException("subimage y is outside raster");
        }
        if (i2 + i4 > i6) {
            throw new java.awt.image.RasterFormatException("subimage (y+height) is outside raster");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.awt.image.RasterFormatException */
    public final void b(int i, int i2) throws java.awt.image.RasterFormatException {
        if (i <= 0) {
            throw new java.awt.image.RasterFormatException("zero or negative width value");
        }
        if (i2 <= 0) {
            throw new java.awt.image.RasterFormatException("zero or negative height value");
        }
    }

    public java.awt.image.BufferedImage c() {
        return i(this.a, this.b, this.c, this.d);
    }

    public int d() {
        return this.c;
    }

    public int e(int i, int i2) {
        return this.a[(i2 * this.b) + i];
    }

    public java.awt.image.BufferedImage f(int i, int i2, int i3, int i4) throws java.awt.image.RasterFormatException {
        a(i, i2, i3, i4);
        int[] iArr = new int[i3 * i4];
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            java.lang.System.arraycopy(this.a, ((i6 + i2) * this.b) + i, iArr, i5, i3);
            i5 += i3;
        }
        return i(iArr, i3, i4, this.d);
    }

    public b30.j g(int i, int i2, int i3, int i4) throws java.awt.image.RasterFormatException {
        a(i, i2, i3, i4);
        b30.j jVar = new b30.j(i3, i4, this.d, this.e);
        for (int i5 = 0; i5 < i4; i5++) {
            java.lang.System.arraycopy(this.a, ((i5 + i2) * this.b) + i, jVar.a, i5 * i3, i3);
        }
        return jVar;
    }

    public int h() {
        return this.b;
    }

    public final java.awt.image.BufferedImage i(int[] iArr, int i, int i2, boolean z) {
        java.awt.image.DirectColorModel directColorModel;
        java.awt.image.WritableRaster writableRasterCreatePackedRaster;
        java.awt.image.DataBufferInt dataBufferInt = new java.awt.image.DataBufferInt(iArr, i * i2);
        if (z) {
            directColorModel = new java.awt.image.DirectColorModel(java.awt.color.ColorSpace.getInstance(1000), 32, org.apache.commons.compress.archivers.zip.X.g, org.apache.commons.compress.archivers.zip.X.d, 255, -16777216, this.e, 3);
            writableRasterCreatePackedRaster = java.awt.image.Raster.createPackedRaster(dataBufferInt, i, i2, i, new int[]{org.apache.commons.compress.archivers.zip.X.g, org.apache.commons.compress.archivers.zip.X.d, 255, -16777216}, (java.awt.Point) null);
        } else {
            directColorModel = new java.awt.image.DirectColorModel(24, org.apache.commons.compress.archivers.zip.X.g, org.apache.commons.compress.archivers.zip.X.d, 255);
            writableRasterCreatePackedRaster = java.awt.image.Raster.createPackedRaster(dataBufferInt, i, i2, i, new int[]{org.apache.commons.compress.archivers.zip.X.g, org.apache.commons.compress.archivers.zip.X.d, 255}, (java.awt.Point) null);
        }
        return new java.awt.image.BufferedImage(directColorModel, writableRasterCreatePackedRaster, directColorModel.isAlphaPremultiplied(), new java.util.Properties());
    }

    public void j(int i, int i2, int i3) {
        this.a[(i2 * this.b) + i] = i3;
    }

    public j(int i, int i2, boolean z, boolean z2) throws java.awt.image.RasterFormatException {
        b(i, i2);
        this.a = new int[i * i2];
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }
}
