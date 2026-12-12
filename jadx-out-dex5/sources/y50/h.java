package Y50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h extends e60.i0 {
    public static volatile /* synthetic */ int[] r;
    public final Y50.e n;
    public m60.O o;
    public Y50.d p;
    public e60.InterfaceC0783b0 q;

    public h(Y50.e eVar, e60.InterfaceC0783b0 interfaceC0783b0) {
        super(interfaceC0783b0);
        this.n = eVar;
        A(false);
    }

    public static /* synthetic */ int[] P() {
        int[] iArr = r;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[org.eclipse.jgit.transport.M0.a.valuesCustom().length];
        try {
            iArr2[org.eclipse.jgit.transport.M0.a.LOCK_FAILURE.ordinal()] = 8;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.a.OK.ordinal()] = 9;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.a.REJECTED_CURRENT_BRANCH.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.a.REJECTED_MISSING_OBJECT.ordinal()] = 6;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.a.REJECTED_NOCREATE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused6) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.a.REJECTED_NODELETE.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused7) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.a.REJECTED_NONFASTFORWARD.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused8) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON.ordinal()] = 7;
        } catch (java.lang.NoSuchFieldError unused9) {
        }
        r = iArr2;
        return iArr2;
    }

    public static e60.i0.c S(org.eclipse.jgit.transport.M0.a aVar, e60.i0.c cVar) {
        int i = P()[aVar.ordinal()];
        return i != 1 ? i != 5 ? i != 6 ? i != 8 ? i != 9 ? e60.i0.c.REJECTED : cVar : e60.i0.c.LOCK_FAILURE : e60.i0.c.IO_FAILURE : e60.i0.c.REJECTED_CURRENT_BRANCH : e60.i0.c.NOT_ATTEMPTED;
    }

    @Override // e60.i0
    public boolean K(boolean z) throws java.io.IOException {
        this.o = new m60.O(q());
        Y50.d dVar = new Y50.d(this.n);
        this.p = dVar;
        dVar.O(this.o);
        e60.InterfaceC0783b0 interfaceC0783b0M = this.p.M(this.o.c1(), i());
        this.q = interfaceC0783b0M;
        if (interfaceC0783b0M != null && interfaceC0783b0M.a() != null) {
            G(this.q.a());
            return true;
        }
        if (this.q != null || h() == null) {
            return true;
        }
        G(e60.M.P0());
        return true;
    }

    @Override // e60.i0
    public void L() {
        this.p = null;
        m60.O o = this.o;
        if (o != null) {
            o.close();
            this.o = null;
        }
    }

    public final e60.InterfaceC0783b0 Q(java.lang.String str, e60.M m) throws java.io.IOException {
        m60.J jB2 = this.o.B2(m);
        if (!(jB2 instanceof m60.M)) {
            return new e60.O.a(e60.InterfaceC0783b0.a.LOOSE, str, m);
        }
        return new e60.O.b(e60.InterfaceC0783b0.a.LOOSE, str, m, this.o.I2(jB2).e());
    }

    public final e60.i0.c R(@A50.b e60.InterfaceC0783b0 interfaceC0783b0, e60.i0.c cVar) throws java.io.IOException {
        Y50.b bVar = new Y50.b(this.q, interfaceC0783b0);
        this.p.I(o());
        this.p.J(p(), v());
        this.p.N(this.o, java.util.Collections.singletonList(bVar));
        return S(bVar.i(), cVar);
    }

    @Override // e60.i0
    public e60.i0.c d(e60.i0.c cVar) throws java.io.IOException {
        return R(null, cVar);
    }

    @Override // e60.i0
    public e60.i0.c e(java.lang.String str) throws java.io.IOException {
        e60.InterfaceC0783b0.a aVar = e60.InterfaceC0783b0.a.NEW;
        return R(new e60.w0(i(), new e60.O.c(aVar, str, null)), m().c() == aVar ? e60.i0.c.NEW : e60.i0.c.FORCED);
    }

    @Override // e60.i0
    public e60.i0.c f(e60.i0.c cVar) throws java.io.IOException {
        return R(Q(i(), j()), cVar);
    }

    @Override // e60.i0
    public e60.g0 n() {
        return this.n;
    }

    @Override // e60.i0
    public e60.n0 q() {
        return this.n.H();
    }
}
