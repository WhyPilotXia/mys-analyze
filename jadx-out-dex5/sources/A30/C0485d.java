package a30;

/* renamed from: a30.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0485d {
    public static final a30.C0485d d = new a30.C0485d(100.0d, 0.0d, 0.0d);
    public static final a30.C0485d e = new a30.C0485d(0.0d, 100.0d, 0.0d);
    public static final a30.C0485d f = new a30.C0485d(0.0d, 0.0d, 100.0d);
    public static final a30.C0485d g = new a30.C0485d(100.0d, 100.0d, 100.0d);
    public static final a30.C0485d h = new a30.C0485d(0.0d, 0.0d, 0.0d);
    public static final a30.C0485d i = new a30.C0485d(0.0d, 100.0d, 100.0d);
    public static final a30.C0485d j = new a30.C0485d(100.0d, 0.0d, 100.0d);
    public static final a30.C0485d k = new a30.C0485d(100.0d, 100.0d, 0.0d);
    public final double a;
    public final double b;
    public final double c;

    public C0485d(double d2, double d3, double d4) {
        this.a = d2;
        this.b = d3;
        this.c = d4;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a30.C0485d.class != obj.getClass()) {
            return false;
        }
        a30.C0485d c0485d = (a30.C0485d) obj;
        return java.lang.Double.compare(c0485d.a, this.a) == 0 && java.lang.Double.compare(c0485d.b, this.b) == 0 && java.lang.Double.compare(c0485d.c, this.c) == 0;
    }

    public int hashCode() {
        long jDoubleToLongBits = java.lang.Double.doubleToLongBits(this.a);
        long jDoubleToLongBits2 = java.lang.Double.doubleToLongBits(this.b);
        int i2 = (((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = java.lang.Double.doubleToLongBits(this.c);
        return (i2 * 31) + ((int) ((jDoubleToLongBits3 >>> 32) ^ jDoubleToLongBits3));
    }

    public java.lang.String toString() {
        return "{C: " + this.a + ", M: " + this.b + ", Y: " + this.c + "}";
    }
}
