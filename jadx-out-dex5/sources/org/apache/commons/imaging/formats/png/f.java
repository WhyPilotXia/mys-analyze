package org.apache.commons.imaging.formats.png;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f {
    public static final int d = 1;
    public static final int e = 2;
    public static final org.apache.commons.imaging.formats.png.f f = a(-1.0d, -1.0d);
    public final int a;
    public final double b;
    public final double c;

    public f(int i, double d2, double d3) {
        this.a = i;
        this.b = d2;
        this.c = d3;
    }

    public static org.apache.commons.imaging.formats.png.f a(double d2, double d3) {
        return new org.apache.commons.imaging.formats.png.f(1, d2, d3);
    }

    public static org.apache.commons.imaging.formats.png.f b(double d2, double d3) {
        return new org.apache.commons.imaging.formats.png.f(2, d2, d3);
    }

    public double c() {
        return this.b;
    }

    public double d() {
        return this.c;
    }

    public boolean e() {
        return 1 == this.a;
    }

    public boolean f() {
        return 2 == this.a;
    }
}
