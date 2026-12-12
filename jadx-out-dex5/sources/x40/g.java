package x40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public g(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public int a() {
        return this.c;
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.d;
    }

    public int d() {
        return this.b;
    }

    public java.lang.String toString() {
        return "[leased: " + this.a + "; pending: " + this.b + "; available: " + this.c + "; max: " + this.d + "]";
    }
}
