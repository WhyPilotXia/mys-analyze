package a30;

/* renamed from: a30.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0486e {
    public static final a30.C0486e e = new a30.C0486e(100.0d, 0.0d, 0.0d, 0.0d);
    public static final a30.C0486e f = new a30.C0486e(0.0d, 100.0d, 0.0d, 0.0d);
    public static final a30.C0486e g = new a30.C0486e(0.0d, 0.0d, 100.0d, 0.0d);
    public static final a30.C0486e h = new a30.C0486e(0.0d, 0.0d, 0.0d, 100.0d);
    public static final a30.C0486e i = new a30.C0486e(0.0d, 0.0d, 0.0d, 0.0d);
    public static final a30.C0486e j = new a30.C0486e(0.0d, 100.0d, 100.0d, 0.0d);
    public static final a30.C0486e k = new a30.C0486e(100.0d, 0.0d, 100.0d, 0.0d);
    public static final a30.C0486e l = new a30.C0486e(100.0d, 100.0d, 0.0d, 0.0d);
    public final double a;
    public final double b;
    public final double c;
    public final double d;

    public C0486e(double d, double d2, double d3, double d4) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a30.C0486e.class != obj.getClass()) {
            return false;
        }
        a30.C0486e c0486e = (a30.C0486e) obj;
        return java.lang.Double.compare(c0486e.a, this.a) == 0 && java.lang.Double.compare(c0486e.d, this.d) == 0 && java.lang.Double.compare(c0486e.b, this.b) == 0 && java.lang.Double.compare(c0486e.c, this.c) == 0;
    }

    public int hashCode() {
        long jDoubleToLongBits = java.lang.Double.doubleToLongBits(this.a);
        long jDoubleToLongBits2 = java.lang.Double.doubleToLongBits(this.b);
        int i2 = (((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = java.lang.Double.doubleToLongBits(this.c);
        int i3 = (i2 * 31) + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)));
        long jDoubleToLongBits4 = java.lang.Double.doubleToLongBits(this.d);
        return (i3 * 31) + ((int) ((jDoubleToLongBits4 >>> 32) ^ jDoubleToLongBits4));
    }

    public java.lang.String toString() {
        return "{C: " + this.a + ", M: " + this.b + ", Y: " + this.c + ", K: " + this.d + "}";
    }
}
