package T50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class S extends e60.i0 {
    public final T50.P n;
    public e60.InterfaceC0783b0 o;
    public m60.O p;

    public S(T50.P p, e60.InterfaceC0783b0 interfaceC0783b0) {
        super(interfaceC0783b0);
        this.n = p;
    }

    @Override // e60.i0
    public boolean K(boolean z) throws java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0M = m();
        this.o = interfaceC0783b0M;
        if (z) {
            this.o = interfaceC0783b0M.g();
        }
        if (this.o.i()) {
            G(null);
            return true;
        }
        G(this.o.a());
        return true;
    }

    @Override // e60.i0
    public void L() {
    }

    @Override // e60.i0
    public e60.i0.c N(m60.O o) throws java.io.IOException {
        try {
            this.p = o;
            return super.N(o);
        } finally {
            this.p = null;
        }
    }

    @Override // e60.i0
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public T50.P n() {
        return this.n;
    }

    @Override // e60.i0
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public T50.Y q() {
        return this.n.L();
    }

    @Override // e60.i0
    public e60.i0.c d(e60.i0.c cVar) throws java.io.IOException {
        if (!n().I(this.o)) {
            return e60.i0.c.LOCK_FAILURE;
        }
        n().O(this.o.getName());
        return cVar;
    }

    @Override // e60.i0
    public e60.i0.c e(java.lang.String str) throws java.io.IOException {
        java.lang.String name = this.o.getName();
        e60.InterfaceC0783b0.a aVar = e60.InterfaceC0783b0.a.NEW;
        e60.w0 w0Var = new e60.w0(name, new e60.O.c(aVar, str, null));
        if (!n().H(this.o, w0Var)) {
            return e60.i0.c.LOCK_FAILURE;
        }
        n().R(w0Var);
        return this.o.c() == aVar ? e60.i0.c.NEW : e60.i0.c.FORCED;
    }

    @Override // e60.i0
    public e60.i0.c f(e60.i0.c cVar) throws java.io.IOException {
        m60.J jB2 = this.p.B2(j());
        e60.InterfaceC0783b0 bVar = jB2 instanceof m60.M ? new e60.O.b(e60.InterfaceC0783b0.a.PACKED, this.o.getName(), j(), this.p.I2(jB2).e()) : new e60.O.a(e60.InterfaceC0783b0.a.PACKED, this.o.getName(), j());
        if (!n().H(this.o, bVar)) {
            return e60.i0.c.LOCK_FAILURE;
        }
        n().R(bVar);
        return cVar;
    }
}
