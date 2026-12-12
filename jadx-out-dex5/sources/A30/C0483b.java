package a30;

/* renamed from: a30.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0483b {
    public static final a30.C0483b d = new a30.C0483b(0.0d, 0.0d, 0.0d);
    public static final a30.C0483b e = new a30.C0483b(100.0d, 0.0d, 297.0d);
    public static final a30.C0483b f = new a30.C0483b(53.0d, 80.0d, 67.0d);
    public static final a30.C0483b g = new a30.C0483b(88.0d, -86.0d, 83.0d);
    public static final a30.C0483b h = new a30.C0483b(32.0d, 79.0d, -108.0d);
    public final double a;
    public final double b;
    public final double c;

    public C0483b(double d2, double d3, double d4) {
        this.a = d2;
        this.b = d3;
        this.c = d4;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a30.C0483b.class != obj.getClass()) {
            return false;
        }
        a30.C0483b c0483b = (a30.C0483b) obj;
        return java.lang.Double.compare(c0483b.b, this.b) == 0 && java.lang.Double.compare(c0483b.c, this.c) == 0 && java.lang.Double.compare(c0483b.a, this.a) == 0;
    }

    public int hashCode() {
        long jDoubleToLongBits = java.lang.Double.doubleToLongBits(this.a);
        long jDoubleToLongBits2 = java.lang.Double.doubleToLongBits(this.b);
        int i = (((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = java.lang.Double.doubleToLongBits(this.c);
        return (i * 31) + ((int) ((jDoubleToLongBits3 >>> 32) ^ jDoubleToLongBits3));
    }

    public java.lang.String toString() {
        return "{L: " + this.a + ", C: " + this.b + ", h: " + this.c + "}";
    }
}
