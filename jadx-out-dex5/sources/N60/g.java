package n60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g extends n60.k {
    public final n60.k f;

    public g(n60.k kVar) {
        this.f = kVar;
    }

    public static n60.k e(n60.k kVar) {
        return new n60.g(kVar);
    }

    @Override // n60.k
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public n60.k clone() {
        return new n60.g(this.f.clone());
    }

    @Override // n60.k
    public boolean b(m60.O o, m60.F f) throws java.io.IOException {
        return !this.f.b(o, f);
    }

    @Override // n60.k
    public n60.k c() {
        return this.f;
    }

    @Override // n60.k
    public boolean d() {
        return this.f.d();
    }

    @Override // n60.k
    public java.lang.String toString() {
        return "NOT " + this.f.toString();
    }
}
