package a30;

/* renamed from: a30.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0491j {
    public static final a30.C0491j d = new a30.C0491j(0.0d, 0.0d, 0.0d);
    public static final a30.C0491j e = new a30.C0491j(100.0d, -5.336d, 5.433d);
    public static final a30.C0491j f = new a30.C0491j(46.109d, 78.962d, 29.794d);
    public static final a30.C0491j g = new a30.C0491j(84.569d, -72.518d, 50.842d);
    public static final a30.C0491j h = new a30.C0491j(26.87d, 72.885d, -190.923d);
    public final double a;
    public final double b;
    public final double c;

    public C0491j(double d2, double d3, double d4) {
        this.a = d2;
        this.b = d3;
        this.c = d4;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a30.C0491j.class != obj.getClass()) {
            return false;
        }
        a30.C0491j c0491j = (a30.C0491j) obj;
        return java.lang.Double.compare(c0491j.a, this.a) == 0 && java.lang.Double.compare(c0491j.b, this.b) == 0 && java.lang.Double.compare(c0491j.c, this.c) == 0;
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
