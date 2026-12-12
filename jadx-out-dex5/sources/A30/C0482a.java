package a30;

/* renamed from: a30.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0482a {
    public static final a30.C0482a d = new a30.C0482a(0.0d, 0.0d, 0.0d);
    public static final a30.C0482a e = new a30.C0482a(100.0d, 0.0d, 0.0d);
    public static final a30.C0482a f = new a30.C0482a(53.0d, 80.0d, 67.0d);
    public static final a30.C0482a g = new a30.C0482a(88.0d, -86.0d, 83.0d);
    public static final a30.C0482a h = new a30.C0482a(32.0d, 79.0d, -108.0d);
    public final double a;
    public final double b;
    public final double c;

    public C0482a(double d2, double d3, double d4) {
        this.a = d2;
        this.b = d3;
        this.c = d4;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a30.C0482a.class != obj.getClass()) {
            return false;
        }
        a30.C0482a c0482a = (a30.C0482a) obj;
        return java.lang.Double.compare(c0482a.a, this.a) == 0 && java.lang.Double.compare(c0482a.b, this.b) == 0 && java.lang.Double.compare(c0482a.c, this.c) == 0;
    }

    public int hashCode() {
        long jDoubleToLongBits = java.lang.Double.doubleToLongBits(this.a);
        long jDoubleToLongBits2 = java.lang.Double.doubleToLongBits(this.b);
        int i = (((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = java.lang.Double.doubleToLongBits(this.c);
        return (i * 31) + ((int) ((jDoubleToLongBits3 >>> 32) ^ jDoubleToLongBits3));
    }

    public java.lang.String toString() {
        return "{L: " + this.a + ", a: " + this.b + ", b: " + this.c + "}";
    }
}
