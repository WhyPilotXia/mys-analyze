package E30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c implements E30.a {
    public final float a;
    public final int b;
    public final java.awt.Color c;
    public final boolean d;

    public c(float f, java.awt.Color color) {
        if (color == null) {
            throw new java.lang.IllegalArgumentException("Null colors not allowed");
        }
        this.a = f;
        this.c = color;
        this.b = color.getRGB();
        this.d = java.lang.Float.isNaN(f);
    }

    @Override // E30.a
    public float a() {
        return this.a;
    }

    @Override // E30.a
    public int b(float f) {
        if ((this.d && java.lang.Float.isNaN(f)) || f == this.a) {
            return this.b;
        }
        return 0;
    }

    @Override // E30.a
    public boolean c() {
        return true;
    }

    @Override // E30.a
    public boolean d(float f) {
        return this.d ? java.lang.Float.isNaN(f) : f == this.a;
    }

    @Override // E30.a
    public float e() {
        return this.a;
    }

    @Override // E30.a
    public java.awt.Color f(float f) {
        if ((this.d && java.lang.Float.isNaN(f)) || f == this.a) {
            return this.c;
        }
        return null;
    }

    public java.lang.String toString() {
        return "PaletteEntry for single value" + this.a;
    }
}
