package M30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d {
    public M30.e a;
    public int b = -1;
    public final java.util.List<M30.b> c;
    public final boolean d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;

    public d(java.util.List<M30.b> list, boolean z) throws Z20.i {
        this.e = Integer.MAX_VALUE;
        this.f = Integer.MIN_VALUE;
        this.g = Integer.MAX_VALUE;
        this.h = Integer.MIN_VALUE;
        this.i = Integer.MAX_VALUE;
        this.j = Integer.MIN_VALUE;
        this.k = Integer.MAX_VALUE;
        this.l = Integer.MIN_VALUE;
        this.c = list;
        this.d = z;
        if (list.isEmpty()) {
            throw new Z20.i("empty color_group");
        }
        int i = 0;
        for (M30.b bVar : list) {
            i += bVar.b;
            this.k = java.lang.Math.min(this.k, bVar.c);
            this.l = java.lang.Math.max(this.l, bVar.c);
            this.e = java.lang.Math.min(this.e, bVar.d);
            this.f = java.lang.Math.max(this.f, bVar.d);
            this.g = java.lang.Math.min(this.g, bVar.e);
            this.h = java.lang.Math.max(this.h, bVar.e);
            this.i = java.lang.Math.min(this.i, bVar.f);
            this.j = java.lang.Math.max(this.j, bVar.f);
        }
        this.s = i;
        int i2 = this.l - this.k;
        this.m = i2;
        int i3 = this.f - this.e;
        this.n = i3;
        int i4 = this.h - this.g;
        this.o = i4;
        int i5 = this.j - this.i;
        this.p = i5;
        this.q = java.lang.Math.max(z ? i3 : java.lang.Math.max(i2, i3), java.lang.Math.max(i4, i5));
        this.r = (z ? 0 : i2) + i3 + i4 + i5;
    }

    public boolean a(int i) {
        int i2 = (i >> 24) & 255;
        int i3 = (i >> 16) & 255;
        int i4 = (i >> 8) & 255;
        int i5 = i & 255;
        return (this.d || (i2 >= this.k && i2 <= this.l)) && i3 >= this.e && i3 <= this.f && i4 >= this.g && i4 <= this.h && i5 >= this.i && i5 <= this.j;
    }

    public java.util.List<M30.b> b() {
        return new java.util.ArrayList(this.c);
    }

    public int c() {
        java.util.Iterator<M30.b> it = this.c.iterator();
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        while (it.hasNext()) {
            j += it.next().b;
            j2 += r11.c * r12;
            j3 += r11.d * r12;
            j4 += r11.e * r12;
            j5 += r12 * r11.f;
        }
        int iRound = this.d ? 255 : (int) java.lang.Math.round(j2 / j);
        double d = j;
        return (iRound << 24) | (((int) java.lang.Math.round(j3 / d)) << 16) | (((int) java.lang.Math.round(j4 / d)) << 8) | ((int) java.lang.Math.round(j5 / d));
    }

    public java.lang.String toString() {
        return "{ColorGroup. minRed: " + java.lang.Integer.toHexString(this.e) + ", maxRed: " + java.lang.Integer.toHexString(this.f) + ", minGreen: " + java.lang.Integer.toHexString(this.g) + ", maxGreen: " + java.lang.Integer.toHexString(this.h) + ", minBlue: " + java.lang.Integer.toHexString(this.i) + ", maxBlue: " + java.lang.Integer.toHexString(this.j) + ", minAlpha: " + java.lang.Integer.toHexString(this.k) + ", maxAlpha: " + java.lang.Integer.toHexString(this.l) + ", maxDiff: " + java.lang.Integer.toHexString(this.q) + ", diffTotal: " + this.r + "}";
    }
}
