package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends T20.e {
    public int[] c;
    public java.lang.String[] d;
    public java.lang.String[] e;
    public T20.d f;
    public final java.lang.String[] g;

    public b(T20.q qVar) {
        super(qVar);
        this.g = qVar.f().d0();
    }

    public T20.d B() {
        return this.f;
    }

    public final void C() {
        U20.C0358a.l(this.a.f().P(T20.c.w));
        U20.C.o(this.a.f().P(T20.c.y));
        U20.E.l(this.a.f().P(T20.c.z));
        U20.F.l(this.a.f().P(T20.c.A));
        U20.G.l(this.a.f().P(T20.c.B));
        U20.I.m(this.a.f().P(T20.c.C));
        U20.J.n(this.a.f().P(T20.c.D));
        U20.K.n(this.a.f().P(T20.c.E));
        U20.L.n(this.a.f().P(T20.c.F));
        U20.M.n(this.a.f().P(T20.c.G));
        U20.S.l(this.a.f().P(T20.c.L));
        U20.T.l(this.a.f().P(T20.c.M));
        T20.n.h(this.a.f().P(T20.c.J));
        T20.n.f(this.a.f().P(T20.c.H));
        T20.n.i(this.a.f().P(T20.c.K));
        T20.n.g(this.a.f().P(T20.c.I));
    }

    @Override // T20.e
    public void y(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        int i;
        int iF = this.b.f();
        this.c = a("attr_definition_headers", inputStream, S20.u.d, iF);
        S20.C0320c c0320c = S20.u.j;
        this.e = w("attr_definition_name", inputStream, c0320c, iF, this.g);
        this.d = w("attr_definition_layout", inputStream, c0320c, iF, this.g);
        this.f = new T20.d();
        int i2 = this.a.h().z().d() ? 63 : 32;
        for (int i3 = 0; i3 < iF; i3++) {
            int i4 = this.c[i3];
            int i5 = i4 & 3;
            int i6 = (i4 >> 2) - 1;
            if (i6 == -1) {
                i = i2;
                i2++;
            } else {
                i = i6;
            }
            T20.c cVar = new T20.c(this.e[i3], i5, this.d[i3], i, false);
            this.f.b(cVar, new T20.o(this.a, cVar));
        }
        this.f.c();
        C();
    }

    @Override // T20.e
    public void z() throws S20.G, java.io.IOException {
    }
}
