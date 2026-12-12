package z30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class q {
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public q(z30.l lVar, float f) {
        this.f = f;
        float[] fArrB = lVar.b();
        int length = fArrB.length;
        float f2 = Float.POSITIVE_INFINITY;
        float f3 = Float.NEGATIVE_INFINITY;
        double d = 0.0d;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            float f4 = fArrB[i3];
            if (java.lang.Float.isNaN(f4)) {
                i2++;
            } else if (f4 != f) {
                i++;
                d += f4;
                f2 = f4 < f2 ? f4 : f2;
                if (f4 > f3) {
                    f3 = f4;
                }
            }
        }
        this.c = f2;
        this.d = f3;
        this.a = i;
        this.b = i2;
        if (i == 0) {
            this.e = 0.0f;
        } else {
            this.e = (float) (d / i);
        }
    }

    public int a() {
        return this.b;
    }

    public int b() {
        return this.a;
    }

    public float c() {
        return this.f;
    }

    public float d() {
        return this.d;
    }

    public float e() {
        return this.e;
    }

    public float f() {
        return this.c;
    }

    public boolean g() {
        return !java.lang.Float.isNaN(this.f);
    }
}
