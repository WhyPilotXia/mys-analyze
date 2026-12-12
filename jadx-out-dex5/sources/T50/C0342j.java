package T50;

/* renamed from: T50.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0342j extends W50.d {
    public final T50.G a;

    public C0342j(T50.G g) {
        this.a = g;
    }

    @Override // W50.d
    public long a() throws java.io.IOException {
        return e().h();
    }

    @Override // W50.d
    public long b() throws java.io.IOException {
        return e().p();
    }

    @Override // W50.d
    public boolean c(W50.p pVar, W50.y yVar) {
        return ((T50.r) yVar).e == this.a;
    }

    public void d(W50.r rVar, T50.M m) throws java.io.IOException {
        this.a.p(rVar, m);
    }

    public T50.B e() {
        return this.a.C();
    }

    public T50.G f() {
        return this.a;
    }
}
