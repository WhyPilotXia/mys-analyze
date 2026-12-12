package E30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b implements E30.a {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;

    public b(float f, float f2, java.awt.Color color, java.awt.Color color2) {
        this.a = f;
        this.b = f2;
        float f3 = f2 - f;
        if (f3 <= 0.0f || java.lang.Float.isNaN(f3)) {
            throw new java.lang.IllegalArgumentException("Specified values must be v0<v1");
        }
        if (color == null || color2 == null) {
            throw new java.lang.IllegalArgumentException("Null colors not allowed");
        }
        int rgb = color.getRGB();
        this.i = (rgb >> 24) & 255;
        this.c = (rgb >> 16) & 255;
        this.e = (rgb >> 8) & 255;
        this.g = rgb & 255;
        int rgb2 = color2.getRGB();
        this.j = (rgb2 >> 24) & 255;
        this.d = (rgb2 >> 16) & 255;
        this.f = (rgb2 >> 8) & 255;
        this.h = rgb2 & 255;
    }

    @Override // E30.a
    public float a() {
        return this.b;
    }

    @Override // E30.a
    public int b(float f) {
        float f2 = this.a;
        if (f2 > f) {
            return 0;
        }
        float f3 = this.b;
        if (f > f3) {
            return 0;
        }
        float f4 = (f - f2) / (f3 - f2);
        float f5 = this.j;
        float f6 = this.i;
        int i = (int) (((f5 - f6) * f4) + f6 + 0.5d);
        float f7 = this.d;
        float f8 = this.c;
        int i2 = (int) (((f7 - f8) * f4) + f8 + 0.5d);
        float f9 = this.f;
        float f10 = this.e;
        int i3 = (int) (((f9 - f10) * f4) + f10 + 0.5d);
        float f11 = this.h;
        float f12 = this.g;
        return ((int) ((f4 * (f11 - f12)) + f12 + 0.5d)) | (((((i << 8) | i2) << 8) | i3) << 8);
    }

    @Override // E30.a
    public boolean c() {
        return false;
    }

    @Override // E30.a
    public boolean d(float f) {
        return this.a <= f && f < this.b;
    }

    @Override // E30.a
    public float e() {
        return this.a;
    }

    @Override // E30.a
    public java.awt.Color f(float f) {
        float f2 = this.a;
        if (f2 > f) {
            return null;
        }
        float f3 = this.b;
        if (f > f3) {
            return null;
        }
        float f4 = (f - f2) / (f3 - f2);
        float f5 = this.j;
        float f6 = this.i;
        int i = (int) (((f5 - f6) * f4) + f6 + 0.5d);
        float f7 = this.d;
        float f8 = this.c;
        int i2 = (int) (((f7 - f8) * f4) + f8 + 0.5d);
        float f9 = this.f;
        float f10 = this.e;
        int i3 = (int) (((f9 - f10) * f4) + f10 + 0.5d);
        float f11 = this.h;
        float f12 = this.g;
        return new java.awt.Color(i2, i3, (int) ((f4 * (f11 - f12)) + f12 + 0.5d), i);
    }

    public java.lang.String toString() {
        return "PaletteEntry for range " + this.a + org.slf4j.helpers.c.f + this.b;
    }

    public b(float f, float f2, java.awt.Color color) {
        this.a = f;
        this.b = f2;
        float f3 = f2 - f;
        if (f3 <= 0.0f || java.lang.Float.isNaN(f3)) {
            throw new java.lang.IllegalArgumentException("Specified values must be v0<v1");
        }
        if (color != null) {
            int rgb = color.getRGB();
            this.i = (rgb >> 24) & 255;
            this.c = (rgb >> 16) & 255;
            this.e = (rgb >> 8) & 255;
            this.g = rgb & 255;
            int rgb2 = color.getRGB();
            this.j = (rgb2 >> 24) & 255;
            this.d = (rgb2 >> 16) & 255;
            this.f = (rgb2 >> 8) & 255;
            this.h = rgb2 & 255;
            return;
        }
        throw new java.lang.IllegalArgumentException("Null colors not allowed");
    }
}
