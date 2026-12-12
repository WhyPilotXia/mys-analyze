package n60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m extends n60.k {
    public final int f;
    public int g;

    public m(int i) {
        this.f = i;
    }

    public static n60.k e(int i) {
        if (i >= 0) {
            return new n60.m(i);
        }
        throw new java.lang.IllegalArgumentException(P50.a.d().Xa);
    }

    @Override // n60.k
    /* renamed from: a */
    public n60.k clone() {
        return new n60.m(this.f);
    }

    @Override // n60.k
    public boolean b(m60.O o, m60.F f) throws java.io.IOException, H50.K {
        int i = this.f;
        int i2 = this.g;
        this.g = i2 + 1;
        return i <= i2;
    }
}
