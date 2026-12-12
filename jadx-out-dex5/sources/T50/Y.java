package T50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class Y extends e60.n0 {
    public final T50.C0343k l;
    public final T50.a0 m;

    public Y(T50.Z z) {
        super(z);
        this.l = new T50.C0343k();
        this.m = z.P();
    }

    @Override // e60.n0
    public void G2() throws java.io.IOException {
        m0().E();
        l0().l();
    }

    @Override // e60.n0
    public java.lang.String X() {
        return Z2().a();
    }

    public boolean Y2() throws java.io.IOException {
        if (m0() instanceof T50.P) {
            return ((T50.P) m0()).K();
        }
        return true;
    }

    public T50.a0 Z2() {
        return this.m;
    }

    @Override // e60.n0
    /* renamed from: a3, reason: merged with bridge method [inline-methods] */
    public abstract T50.AbstractC0348p l0();

    @Override // e60.n0
    public void d(boolean z) throws java.io.IOException {
        if (Y2()) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().ia, ""));
        }
        e60.i0.c cVarW = N2("HEAD", true).w("refs/heads/master");
        if (cVarW != e60.i0.c.NEW) {
            throw new java.io.IOException(cVarW.name());
        }
    }

    @Override // e60.n0
    public D50.e e() {
        return new T50.Y.a(null);
    }

    @Override // e60.n0
    public e60.l0 o0(java.lang.String str) throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // e60.n0
    public void w1(boolean z) {
    }

    @Override // e60.n0
    public e60.u0 z() {
        return this.l;
    }

    public static class a implements D50.e {
        public T50.Y.a.C0064a a;

        /* renamed from: T50.Y$a$a, reason: collision with other inner class name */
        public static class C0064a extends D50.d {
            public C0064a() {
                super(java.util.Collections.emptyList());
            }

            @Override // D50.d
            public void c(java.io.InputStream inputStream) throws java.io.IOException {
            }
        }

        public a() {
            this.a = new T50.Y.a.C0064a();
        }

        @Override // D50.e
        public D50.d a() throws java.io.IOException {
            return this.a;
        }

        @Override // D50.e
        public D50.d b() throws java.io.IOException {
            return this.a;
        }

        public /* synthetic */ a(T50.Y.a aVar) {
            this();
        }
    }
}
