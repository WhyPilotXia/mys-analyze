package z30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class o extends z30.l {
    public final int[] f;

    public o(int i, int i2) {
        super(i, i2, 1);
        this.f = new int[this.d];
    }

    @Override // z30.l
    public float[] b() {
        float[] fArr = new float[this.d];
        for (int i = 0; i < this.d; i++) {
            fArr[i] = this.f[i];
        }
        return fArr;
    }

    @Override // z30.l
    public z30.p c() {
        return z30.p.INTEGER;
    }

    @Override // z30.l
    public int[] e() {
        return this.f;
    }

    @Override // z30.l
    public int f(int i, int i2) {
        return this.f[a(i, i2, 0)];
    }

    @Override // z30.l
    public int g(int i, int i2, int i3) {
        return this.f[a(i, i2, i3)];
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
        this.f[a(i, i2, i3)] = i4;
    }

    @Override // z30.l
    public void p(int i, int i2, float f) {
        this.f[a(i, i2, 0)] = (int) f;
    }

    @Override // z30.l
    public void q(int i, int i2, int i3, float f) {
        this.f[a(i, i2, i3)] = (int) f;
    }

    public o(int i, int i2, int i3) {
        super(i, i2, i3);
        this.f = new int[this.d];
    }

    public o(int i, int i2, int[] iArr) {
        super(i, i2, 1);
        if (iArr != null && iArr.length >= this.d) {
            this.f = iArr;
            return;
        }
        throw new java.lang.IllegalArgumentException("Specified data does not contain sufficient elements");
    }

    public o(int i, int i2, int i3, int[] iArr) {
        super(i, i2, i3);
        if (iArr != null && iArr.length >= this.d) {
            this.f = iArr;
            return;
        }
        throw new java.lang.IllegalArgumentException("Specified data does not contain sufficient elements");
    }
}
