package h60;

/* renamed from: h60.q, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1005q extends h60.AbstractC1006r {
    @Override // h60.AbstractC0997i
    public java.lang.String c() {
        return "simple-two-way-in-core";
    }

    @Override // h60.AbstractC1006r, h60.AbstractC0997i
    /* renamed from: i */
    public h60.AbstractC1007s e(e60.n0 n0Var) {
        return new h60.C1005q.a(n0Var);
    }

    @Override // h60.AbstractC1006r, h60.AbstractC0997i
    /* renamed from: j */
    public h60.AbstractC1007s f(e60.n0 n0Var, boolean z) {
        return e(n0Var);
    }

    @Override // h60.AbstractC0997i
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public h60.AbstractC1007s d(e60.T t, e60.r rVar) {
        return new h60.C1005q.a(t);
    }

    /* renamed from: h60.q$a */
    public static class a extends h60.AbstractC1007s {
        public static final int o = 0;
        public static final int p = 1;
        public static final int q = 2;
        public final t60.C1600f k;
        public final G50.d l;
        public G50.f m;
        public e60.M n;

        public a(e60.n0 n0Var) {
            super(n0Var);
            this.k = new t60.C1600f(n0Var, this.b);
            this.l = G50.d.B();
        }

        private static boolean q(int i) {
            return (i == 0 || e60.AbstractC0773A.j.d(i)) ? false : true;
        }

        @Override // h60.AbstractC0998j
        public e60.M e() {
            return this.n;
        }

        @Override // h60.AbstractC0998j
        public boolean h() throws java.io.IOException {
            this.k.b(m());
            this.k.a(this.g[0]);
            this.k.a(this.g[1]);
            this.m = this.l.c();
            boolean z = false;
            while (this.k.k1()) {
                int iO0 = this.k.o0(1);
                int iO02 = this.k.o0(2);
                if (iO0 == iO02 && this.k.I0(1, 2)) {
                    o(1, 0);
                } else {
                    int iO03 = this.k.o0(0);
                    if (iO03 == iO0 && this.k.I0(0, 1)) {
                        o(2, 0);
                    } else if (iO03 == iO02 && this.k.I0(0, 2)) {
                        o(1, 0);
                    } else {
                        if (q(iO03)) {
                            o(0, 1);
                            z = true;
                        }
                        if (q(iO0)) {
                            o(1, 2);
                            z = true;
                        }
                        if (q(iO02)) {
                            o(2, 3);
                            z = true;
                        }
                        if (this.k.e1()) {
                            this.k.c();
                        }
                    }
                }
            }
            this.m.e();
            this.m = null;
            if (z) {
                return false;
            }
            try {
                e60.T tC = c();
                this.n = this.l.S(tC);
                tC.flush();
                return true;
            } catch (H50.U unused) {
                this.n = null;
                return false;
            }
        }

        public final void o(int i, int i2) throws java.io.IOException {
            t60.AbstractC1595a abstractC1595aP = p(i);
            if (abstractC1595aP != null) {
                if (e60.AbstractC0773A.j.d(this.k.o0(i))) {
                    this.m.l(this.k.p0(), i2, this.b, this.k.V(i));
                    return;
                }
                G50.j jVar = new G50.j(this.k.p0(), i2);
                jVar.O(abstractC1595aP.x(), abstractC1595aP.z());
                jVar.I(this.k.z(i));
                this.m.k(jVar);
            }
        }

        public final t60.AbstractC1595a p(int i) {
            return this.k.v0(i, t60.AbstractC1595a.class);
        }

        public a(e60.T t) {
            super(t);
            this.k = new t60.C1600f(null, this.b);
            this.l = G50.d.B();
        }
    }
}
