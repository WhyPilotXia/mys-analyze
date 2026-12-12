package a30;

/* renamed from: a30.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0489h {
    public static final a30.C0489h d = new a30.C0489h(0.0d, 0.0d, 0.0d);
    public static final a30.C0489h e = new a30.C0489h(0.0d, 0.0d, 100.0d);
    public static final a30.C0489h f = new a30.C0489h(0.0d, 100.0d, 100.0d);
    public static final a30.C0489h g = new a30.C0489h(120.0d, 100.0d, 100.0d);
    public static final a30.C0489h h = new a30.C0489h(240.0d, 100.0d, 100.0d);
    public final double a;
    public final double b;
    public final double c;

    public C0489h(double d2, double d3, double d4) {
        this.a = d2;
        this.b = d3;
        this.c = d4;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a30.C0489h.class != obj.getClass()) {
            return false;
        }
        a30.C0489h c0489h = (a30.C0489h) obj;
        return java.lang.Double.compare(c0489h.a, this.a) == 0 && java.lang.Double.compare(c0489h.c, this.c) == 0 && java.lang.Double.compare(c0489h.b, this.b) == 0;
    }

    public int hashCode() {
        long jDoubleToLongBits = java.lang.Double.doubleToLongBits(this.a);
        long jDoubleToLongBits2 = java.lang.Double.doubleToLongBits(this.b);
        int i = (((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = java.lang.Double.doubleToLongBits(this.c);
        return (i * 31) + ((int) ((jDoubleToLongBits3 >>> 32) ^ jDoubleToLongBits3));
    }

    public java.lang.String toString() {
        return "{H: " + this.a + ", S: " + this.b + ", L: " + this.c + "}";
    }
}
