package o60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends e60.C0790f<o60.b, e60.n0> {
    public static e60.n0 M(java.io.File file) throws java.io.IOException {
        return new o60.b().D(file).w().g();
    }

    @Override // e60.C0790f
    public e60.n0 g() throws java.io.IOException {
        U50.F f = new U50.F(I());
        if (!t() || f.l0().c()) {
            return f;
        }
        throw new H50.H(m());
    }
}
