package a30;

/* renamed from: a30.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0492k {
    public static final a30.C0492k d = new a30.C0492k(0.0d, 0.0d, 0.0d);
    public static final a30.C0492k e = new a30.C0492k(95.05d, 100.0d, 108.9d);
    public static final a30.C0492k f = new a30.C0492k(41.24d, 21.26d, 1.93d);
    public static final a30.C0492k g = new a30.C0492k(35.76d, 71.52d, 11.92d);
    public static final a30.C0492k h = new a30.C0492k(18.05d, 7.22d, 95.05d);
    public final double a;
    public final double b;
    public final double c;

    public C0492k(double d2, double d3, double d4) {
        this.a = d2;
        this.b = d3;
        this.c = d4;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a30.C0492k.class != obj.getClass()) {
            return false;
        }
        a30.C0492k c0492k = (a30.C0492k) obj;
        return java.lang.Double.compare(c0492k.a, this.a) == 0 && java.lang.Double.compare(c0492k.b, this.b) == 0 && java.lang.Double.compare(c0492k.c, this.c) == 0;
    }

    public int hashCode() {
        long jDoubleToLongBits = java.lang.Double.doubleToLongBits(this.a);
        long jDoubleToLongBits2 = java.lang.Double.doubleToLongBits(this.b);
        int i = (((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = java.lang.Double.doubleToLongBits(this.c);
        return (i * 31) + ((int) ((jDoubleToLongBits3 >>> 32) ^ jDoubleToLongBits3));
    }

    public java.lang.String toString() {
        return "{X: " + this.a + ", Y: " + this.b + ", Z: " + this.c + "}";
    }
}
