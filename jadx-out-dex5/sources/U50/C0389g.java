package U50;

/* renamed from: U50.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0389g extends U50.AbstractC0395j {
    public static volatile /* synthetic */ int[] d;
    public e60.N<U50.C0389g.a> a = C();
    public final U50.C0388f0 b;
    public U50.C0389g[] c;

    /* renamed from: U50.g$a */
    public static class a extends e60.N.b {
        public a(e60.AbstractC0782b abstractC0782b) {
            super(abstractC0782b);
        }
    }

    public C0389g(U50.C0388f0 c0388f0) {
        this.b = c0388f0;
    }

    public static /* synthetic */ int[] x() {
        int[] iArr = d;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[U50.AbstractC0395j.a.valuesCustom().length];
        try {
            iArr2[U50.AbstractC0395j.a.EXISTS_LOOSE.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[U50.AbstractC0395j.a.EXISTS_PACKED.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[U50.AbstractC0395j.a.FAILURE.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[U50.AbstractC0395j.a.INSERTED.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        d = iArr2;
        return iArr2;
    }

    private U50.C0388f0.a.C0068a y() {
        return this.b.A();
    }

    public final U50.C0389g[] A() {
        if (this.c == null) {
            U50.C0388f0.a[] aVarArrP = this.b.P();
            this.c = new U50.C0389g[aVarArrP.length];
            int i = 0;
            while (true) {
                U50.C0389g[] c0389gArr = this.c;
                if (i >= c0389gArr.length) {
                    break;
                }
                c0389gArr[i] = aVarArrP[i].a.Q();
                i++;
            }
        }
        return this.c;
    }

    public final e60.U B(U50.X0 x0, e60.AbstractC0782b abstractC0782b, java.util.Set<U50.C0388f0.a.C0068a> set) throws java.io.IOException {
        e60.U uB;
        e60.U uS = s(x0, abstractC0782b);
        if (uS != null) {
            return uS;
        }
        e60.U uX = this.b.X(x0, abstractC0782b);
        if (uX != null) {
            return uX;
        }
        java.util.Set<U50.C0388f0.a.C0068a> setD = D(set);
        for (U50.C0389g c0389g : A()) {
            if (!setD.contains(c0389g.y()) && (uB = c0389g.B(x0, abstractC0782b, setD)) != null) {
                return uB;
            }
        }
        return null;
    }

    public final e60.N<U50.C0389g.a> C() {
        java.lang.String[] list;
        e60.N<U50.C0389g.a> n = new e60.N<>();
        java.io.File fileL = this.b.l();
        java.lang.String[] list2 = fileL.list();
        if (list2 == null) {
            return n;
        }
        for (java.lang.String str : list2) {
            if (str.length() == 2 && (list = new java.io.File(fileL, str).list()) != null) {
                for (java.lang.String str2 : list) {
                    if (str2.length() == 38) {
                        try {
                            n.c(new U50.C0389g.a(e60.M.J0(str + str2)));
                        } catch (java.lang.IllegalArgumentException unused) {
                        }
                    }
                }
            }
        }
        return n;
    }

    public final java.util.Set<U50.C0388f0.a.C0068a> D(java.util.Set<U50.C0388f0.a.C0068a> set) {
        java.util.HashSet hashSet = new java.util.HashSet();
        if (set != null) {
            hashSet.addAll(set);
        }
        hashSet.add(y());
        return hashSet;
    }

    @Override // e60.L
    public void a() {
    }

    @Override // e60.L
    public boolean d(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        return z(abstractC0782b, null);
    }

    @Override // e60.L
    public e60.L e() {
        return this;
    }

    @Override // U50.AbstractC0395j
    public java.io.File j(e60.AbstractC0782b abstractC0782b) {
        return this.b.j(abstractC0782b);
    }

    @Override // U50.AbstractC0395j
    public e60.r k() {
        return this.b.k();
    }

    @Override // U50.AbstractC0395j
    public java.io.File l() {
        return this.b.l();
    }

    @Override // U50.AbstractC0395j
    public v60.AbstractC1745f m() {
        return this.b.m();
    }

    @Override // U50.AbstractC0395j
    public long n(U50.X0 x0, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        return this.b.n(x0, abstractC0782b);
    }

    @Override // U50.AbstractC0395j
    public java.util.Collection<U50.C0408p0> o() {
        return this.b.o();
    }

    @Override // U50.AbstractC0395j
    public java.util.Set<e60.M> p() throws java.io.IOException {
        return this.b.p();
    }

    @Override // U50.AbstractC0395j
    public U50.AbstractC0395j.a q(java.io.File file, e60.M m, boolean z) throws java.io.IOException {
        U50.AbstractC0395j.a aVarQ = this.b.q(file, m, z);
        int i = x()[aVarQ.ordinal()];
        if (i == 1 || i == 3) {
            this.a.d(new U50.C0389g.a(m));
        }
        return aVarQ;
    }

    @Override // U50.AbstractC0395j
    public e60.U s(U50.X0 x0, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        if (!this.a.o(abstractC0782b)) {
            return null;
        }
        e60.U uS = this.b.s(x0, abstractC0782b);
        if (uS != null) {
            return uS;
        }
        this.a = C();
        return null;
    }

    @Override // U50.AbstractC0395j
    public e60.U t(U50.X0 x0, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        return B(x0, abstractC0782b, null);
    }

    @Override // U50.AbstractC0395j
    public U50.C0408p0 u(java.io.File file) throws java.io.IOException {
        return this.b.u(file);
    }

    @Override // U50.AbstractC0395j
    public void v(java.util.Set<e60.M> set, e60.C0780a c0780a) throws java.io.IOException {
        this.b.v(set, c0780a);
    }

    @Override // U50.AbstractC0395j
    public void w(W50.v vVar, W50.p pVar, U50.X0 x0) throws java.io.IOException {
        this.b.w(vVar, pVar, x0);
    }

    public final boolean z(e60.AbstractC0782b abstractC0782b, java.util.Set<U50.C0388f0.a.C0068a> set) throws java.io.IOException {
        if (this.a.o(abstractC0782b) || this.b.K(abstractC0782b)) {
            return true;
        }
        java.util.Set<U50.C0388f0.a.C0068a> setD = D(set);
        for (U50.C0389g c0389g : A()) {
            if (!setD.contains(c0389g.y()) && c0389g.z(abstractC0782b, setD)) {
                return true;
            }
        }
        return false;
    }
}
