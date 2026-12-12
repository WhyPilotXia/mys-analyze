package a30;

/* renamed from: a30.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0484c {
    public static final a30.C0484c d = new a30.C0484c(0.0d, 0.0d, 0.0d);
    public static final a30.C0484c e = new a30.C0484c(100.0d, 0.0d, -0.017d);
    public static final a30.C0484c f = new a30.C0484c(53.233d, 175.053d, 37.751d);
    public static final a30.C0484c g = new a30.C0484c(87.737d, -83.08d, 107.401d);
    public static final a30.C0484c h = new a30.C0484c(32.303d, -9.4d, -130.358d);
    public final double a;
    public final double b;
    public final double c;

    public C0484c(double d2, double d3, double d4) {
        this.a = d2;
        this.b = d3;
        this.c = d4;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a30.C0484c.class != obj.getClass()) {
            return false;
        }
        a30.C0484c c0484c = (a30.C0484c) obj;
        return java.lang.Double.compare(c0484c.a, this.a) == 0 && java.lang.Double.compare(c0484c.b, this.b) == 0 && java.lang.Double.compare(c0484c.c, this.c) == 0;
    }

    public int hashCode() {
        long jDoubleToLongBits = java.lang.Double.doubleToLongBits(this.a);
        long jDoubleToLongBits2 = java.lang.Double.doubleToLongBits(this.b);
        int i = (((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = java.lang.Double.doubleToLongBits(this.c);
        return (i * 31) + ((int) ((jDoubleToLongBits3 >>> 32) ^ jDoubleToLongBits3));
    }

    public java.lang.String toString() {
        return "{L: " + this.a + ", u: " + this.b + ", v: " + this.c + "}";
    }
}
