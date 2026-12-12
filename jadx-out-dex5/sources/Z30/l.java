package z30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class l {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public l(int i, int i2, int i3) {
        if (i <= 0 || i2 <= 0) {
            throw new java.lang.IllegalArgumentException("Raster dimensions less than or equal to zero are not supported");
        }
        if (i3 <= 0) {
            throw new java.lang.IllegalArgumentException("Raster samples-per-pixel specification must be at least 1");
        }
        this.a = i;
        this.b = i2;
        this.c = i3;
        int i4 = i * i2;
        this.d = i3 * i4;
        this.e = i4;
    }

    public final int a(int i, int i2, int i3) {
        int i4;
        if (i < 0 || i >= (i4 = this.a) || i2 < 0 || i2 >= this.b) {
            throw new java.lang.IllegalArgumentException("Coordinates out of range (" + i + org.slf4j.helpers.c.f + i2 + ")");
        }
        if (i3 >= 0 && i3 < this.c) {
            return (i2 * i4) + i + (i3 * this.e);
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Sample index out of range, value ");
        sb.append(i3);
        sb.append(" where valid range is (0,");
        sb.append(this.c - 1);
        sb.append(")");
        throw new java.lang.IllegalArgumentException(sb.toString());
    }

    public abstract float[] b();

    public abstract z30.p c();

    public final int d() {
        return this.b;
    }

    public abstract int[] e();

    public abstract int f(int i, int i2);

    public abstract int g(int i, int i2, int i3);

    public final int h() {
        return this.c;
    }

    public abstract z30.q i();

    public abstract z30.q j(float f);

    public abstract float k(int i, int i2);

    public abstract float l(int i, int i2, int i3);

    public final int m() {
        return this.a;
    }

    public abstract void n(int i, int i2, int i3);

    public abstract void o(int i, int i2, int i3, int i4);

    public abstract void p(int i, int i2, float f);

    public abstract void q(int i, int i2, int i3, float f);
}
