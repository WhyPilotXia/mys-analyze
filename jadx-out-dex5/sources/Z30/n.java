package z30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class n extends z30.l {
    public final float[] f;

    public n(int i, int i2) {
        super(i, i2, 1);
        this.f = new float[this.d];
    }

    @Override // z30.l
    public float[] b() {
        return this.f;
    }

    @Override // z30.l
    public z30.p c() {
        return z30.p.FLOAT;
    }

    @Override // z30.l
    public int[] e() {
        return java.util.stream.IntStream.range(0, this.d).map(new java.util.function.IntUnaryOperator() { // from class: z30.m
            @Override // java.util.function.IntUnaryOperator
            public final int applyAsInt(int i) {
                return this.a.s(i);
            }
        }).toArray();
    }

    @Override // z30.l
    public int f(int i, int i2) {
        return (int) this.f[a(i, i2, 0)];
    }

    @Override // z30.l
    public int g(int i, int i2, int i3) {
        return (int) this.f[a(i, i2, 0)];
    }

    @Override // z30.l
    public z30.q i() {
        return new z30.q(this, Float.NaN);
    }

    @Override // z30.l
    public z30.q j(float f) {
        return new z30.q(this, f);
    }

    @Override // z30.l
    public float k(int i, int i2) {
        return this.f[a(i, i2, 0)];
    }

    @Override // z30.l
    public float l(int i, int i2, int i3) {
        return this.f[a(i, i2, i3)];
    }

    @Override // z30.l
    public void n(int i, int i2, int i3) {
        this.f[a(i, i2, 0)] = i3;
    }

    @Override // z30.l
    public void o(int i, int i2, int i3, int i4) {
        this.f[a(i, i2, 0)] = i4;
    }

    @Override // z30.l
    public void p(int i, int i2, float f) {
        this.f[a(i, i2, 0)] = f;
    }

    @Override // z30.l
    public void q(int i, int i2, int i3, float f) {
        this.f[a(i, i2, i3)] = f;
    }

    public final /* synthetic */ int s(int i) {
        return (int) this.f[i];
    }

    public n(int i, int i2, int i3) {
        super(i, i2, i3);
        this.f = new float[this.d];
    }

    public n(int i, int i2, float[] fArr) {
        super(i, i2, 1);
        if (fArr != null && fArr.length >= this.d) {
            this.f = fArr;
            return;
        }
        throw new java.lang.IllegalArgumentException("Specified data does not contain sufficient elements");
    }

    public n(int i, int i2, int i3, float[] fArr) {
        super(i, i2, i3);
        if (fArr != null && fArr.length >= this.d) {
            this.f = fArr;
            return;
        }
        throw new java.lang.IllegalArgumentException("Specified data does not contain sufficient elements");
    }
}
