package n60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e extends n60.k {
    public int f;
    public int g = 0;

    public e(int i) {
        this.f = i;
    }

    public static n60.k e(int i) {
        if (i >= 0) {
            return new n60.e(i);
        }
        throw new java.lang.IllegalArgumentException(P50.a.d().b7);
    }

    @Override // n60.k
    /* renamed from: a */
    public n60.k clone() {
        return new n60.e(this.f);
    }

    @Override // n60.k
    public boolean b(m60.O o, m60.F f) throws java.io.IOException, H50.K {
        int i = this.g + 1;
        this.g = i;
        if (i <= this.f) {
            return true;
        }
        throw H50.K.b;
    }
}
