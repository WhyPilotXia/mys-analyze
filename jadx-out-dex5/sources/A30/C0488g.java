package a30;

/* renamed from: a30.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0488g {
    public final double a;
    public final double b;
    public final double c;

    public C0488g(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a30.C0488g.class != obj.getClass()) {
            return false;
        }
        a30.C0488g c0488g = (a30.C0488g) obj;
        return java.lang.Double.compare(c0488g.a, this.a) == 0 && java.lang.Double.compare(c0488g.b, this.b) == 0 && java.lang.Double.compare(c0488g.c, this.c) == 0;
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
