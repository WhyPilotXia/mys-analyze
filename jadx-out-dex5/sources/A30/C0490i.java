package a30;

/* renamed from: a30.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0490i {
    public static final a30.C0490i d = new a30.C0490i(0.0d, 0.0d, 0.0d);
    public static final a30.C0490i e = new a30.C0490i(0.0d, 0.0d, 100.0d);
    public static final a30.C0490i f = new a30.C0490i(0.0d, 100.0d, 100.0d);
    public static final a30.C0490i g = new a30.C0490i(120.0d, 100.0d, 100.0d);
    public static final a30.C0490i h = new a30.C0490i(240.0d, 100.0d, 100.0d);
    public final double a;
    public final double b;
    public final double c;

    public C0490i(double d2, double d3, double d4) {
        this.a = d2;
        this.b = d3;
        this.c = d4;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a30.C0490i.class != obj.getClass()) {
            return false;
        }
        a30.C0490i c0490i = (a30.C0490i) obj;
        return java.lang.Double.compare(c0490i.a, this.a) == 0 && java.lang.Double.compare(c0490i.b, this.b) == 0 && java.lang.Double.compare(c0490i.c, this.c) == 0;
    }

    public int hashCode() {
        long jDoubleToLongBits = java.lang.Double.doubleToLongBits(this.a);
        long jDoubleToLongBits2 = java.lang.Double.doubleToLongBits(this.b);
        int i = (((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = java.lang.Double.doubleToLongBits(this.c);
        return (i * 31) + ((int) ((jDoubleToLongBits3 >>> 32) ^ jDoubleToLongBits3));
    }

    public java.lang.String toString() {
        return "{H: " + this.a + ", S: " + this.b + ", V: " + this.c + "}";
    }
}
