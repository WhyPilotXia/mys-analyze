package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d0 {
    public int a = 0;
    public double b = 0.0d;
    public double c = 0.0d;
    public double d = 0.0d;
    public double e = 0.0d;

    public void a(double d) {
        int i = this.a + 1;
        this.a = i;
        this.c = i == 1 ? d : java.lang.Math.min(this.c, d);
        this.d = this.a == 1 ? d : java.lang.Math.max(this.d, d);
        double d2 = this.b;
        double d3 = d - d2;
        int i2 = this.a;
        this.b = d2 + (d3 / i2);
        this.e += ((d3 * d3) * (i2 - 1)) / i2;
    }

    public double b() {
        if (this.a < 1) {
            return Double.NaN;
        }
        return this.b;
    }

    public int c() {
        return this.a;
    }

    public double d() {
        if (this.a < 1) {
            return Double.NaN;
        }
        return this.d;
    }

    public double e() {
        if (this.a < 1) {
            return Double.NaN;
        }
        return this.c;
    }

    public double f() {
        return java.lang.Math.sqrt(g());
    }

    public double g() {
        if (this.a < 2) {
            return Double.NaN;
        }
        return this.e / (r0 - 1);
    }
}
