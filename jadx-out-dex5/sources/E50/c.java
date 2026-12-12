package E50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {
    public E50.c a;
    public m60.F b;
    public u60.h c;
    public e60.M d;
    public F50.q e;
    public E50.d f;
    public int g;
    public e60.n0 h;

    public static final class a extends E50.c {
        public E50.c i;
        public java.lang.String j;

        public a(e60.n0 n0Var, java.lang.String str, u60.h hVar) {
            super(n0Var, null, hVar);
            this.j = str;
        }

        @Override // E50.c
        public void b(m60.H h) {
        }

        @Override // E50.c
        public void c(m60.O o) {
        }

        @Override // E50.c
        public e60.X i() {
            return new e60.X(this.j, "");
        }

        @Override // E50.c
        public E50.c j(int i) {
            return this.i;
        }

        @Override // E50.c
        public m60.F k(int i) {
            return null;
        }

        @Override // E50.c
        public int l() {
            return this.i != null ? 1 : 0;
        }

        @Override // E50.c
        public int m() {
            return Integer.MAX_VALUE;
        }

        @Override // E50.c
        public boolean n(m60.H h) {
            return true;
        }

        @Override // E50.c
        public void q(m60.H h) {
        }
    }

    public static final class b extends E50.c {
        public java.util.List<m60.F> i;

        public b(e60.n0 n0Var, u60.h hVar, java.util.List<m60.F> list) {
            super(n0Var, null, hVar);
            this.i = list;
        }

        @Override // E50.c
        public void b(m60.H h) {
        }

        @Override // E50.c
        public void c(m60.O o) {
        }

        @Override // E50.c
        public e60.X i() {
            return new e60.X(P50.a.d().N, "");
        }

        @Override // E50.c
        public m60.F k(int i) {
            return this.i.get(i);
        }

        @Override // E50.c
        public int l() {
            return this.i.size();
        }

        @Override // E50.c
        public int m() {
            return Integer.MAX_VALUE;
        }

        @Override // E50.c
        public boolean n(m60.H h) {
            return true;
        }

        @Override // E50.c
        public void q(m60.H h) {
        }
    }

    /* renamed from: E50.c$c, reason: collision with other inner class name */
    public static final class C0017c extends E50.c {
        public C0017c(e60.n0 n0Var, E50.e.a aVar, u60.h hVar) {
            super(n0Var, aVar, hVar);
        }

        @Override // E50.c
        public E50.c h(e60.n0 n0Var, m60.F f, u60.h hVar) {
            return new E50.c.C0017c(n0Var, (E50.e.a) f, hVar);
        }

        @Override // E50.c
        public m60.F k(int i) {
            return ((E50.e.a) this.b).I1(i);
        }

        @Override // E50.c
        public int l() {
            return ((E50.e.a) this.b).J1();
        }

        @Override // E50.c
        public int m() {
            return -this.b.l1();
        }

        @Override // E50.c
        public java.lang.String toString() {
            return "Reverse" + super.toString();
        }
    }

    public c(e60.n0 n0Var, m60.F f, u60.h hVar) {
        this.h = n0Var;
        this.b = f;
        this.c = hVar;
    }

    public static E50.d a(E50.d dVar, E50.c cVar, E50.d dVar2) {
        if (dVar == null) {
            cVar.f = dVar2;
            dVar2.a = null;
            return dVar2;
        }
        int i = dVar.b;
        int i2 = dVar.d;
        if (i + i2 == dVar2.b && dVar.c + i2 == dVar2.c) {
            dVar.d = i2 + dVar2.d;
            return dVar;
        }
        dVar.a = dVar2;
        dVar2.a = null;
        return dVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x004b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(F50.h hVar, E50.c cVar, E50.c cVar2) {
        E50.d dVar;
        E50.d dVarF = cVar2.f();
        E50.d dVarA = null;
        int i = 0;
        E50.d dVarA2 = null;
        while (i < hVar.size()) {
            if (dVarF == null) {
                return;
            }
            F50.g gVar = hVar.get(i);
            int iH = gVar.h();
            int i2 = dVarF.c;
            if (iH > i2) {
                if (i2 < gVar.f()) {
                    int iF = gVar.f() - dVarF.c;
                    if (dVarF.d <= iF) {
                        dVar = dVarF.a;
                        dVarF.c = gVar.e() - iF;
                        dVarA = a(dVarA, cVar, dVarF);
                        dVarF = dVar;
                    } else {
                        dVarA = a(dVarA, cVar, dVarF.d(gVar.e() - iF, iF));
                        dVarF.c(iF);
                        if (gVar.j() != 0) {
                        }
                    }
                } else if (gVar.j() != 0) {
                    int i3 = dVarF.c + dVarF.d;
                    if (i3 <= gVar.h()) {
                        dVar = dVarF.a;
                        dVarA2 = a(dVarA2, cVar2, dVarF);
                        if (i3 == gVar.h()) {
                            i++;
                        }
                        dVarF = dVar;
                    } else {
                        int iH2 = gVar.h();
                        int i4 = dVarF.c;
                        int i5 = iH2 - i4;
                        dVarA2 = a(dVarA2, cVar2, dVarF.d(i4, i5));
                        dVarF.c(i5);
                    }
                }
            }
            i++;
        }
        if (dVarF == null) {
            return;
        }
        F50.g gVar2 = hVar.get(hVar.size() - 1);
        int iH3 = gVar2.h();
        int iG = iH3 - gVar2.g();
        if (dVarA == null) {
            cVar.f = dVarF;
        } else {
            dVarA.a = dVarF;
        }
        do {
            int i6 = dVarF.c;
            if (iH3 <= i6) {
                dVarF.c = i6 - iG;
            }
            dVarF = dVarF.a;
        } while (dVarF != null);
    }

    public void b(m60.H h) {
        this.b.Q0(h);
    }

    public void c(m60.O o) throws java.io.IOException {
        o.C2(this.b);
    }

    public boolean e(E50.c cVar) {
        return this.b == cVar.b && this.c.h().equals(cVar.c.h());
    }

    public final E50.d f() {
        E50.d dVar = this.f;
        this.f = null;
        return dVar;
    }

    public E50.c g(m60.F f) {
        E50.c cVarH = h(this.h, f, this.c);
        cVarH.d = this.d;
        cVarH.e = this.e;
        cVarH.f = this.f;
        cVarH.g = this.g;
        return cVarH;
    }

    public E50.c h(e60.n0 n0Var, m60.F f, u60.h hVar) {
        return new E50.c(n0Var, f, hVar);
    }

    public e60.X i() {
        return this.b.k1();
    }

    public E50.c j(int i) {
        return null;
    }

    public m60.F k(int i) {
        return this.b.t1(i);
    }

    public int l() {
        return this.b.u1();
    }

    public int m() {
        return this.b.l1();
    }

    public boolean n(m60.H h) {
        return this.b.W0(h);
    }

    public void o(e60.V v) throws java.io.IOException {
        this.e = new F50.q(v60.D.f().b(this.h, v.X(this.d, 3), v60.D.d(this.h, this.c.h(), this.b).c("diff")).f(Integer.MAX_VALUE));
    }

    public void p(E50.c cVar) {
        E50.d dVarF = f();
        E50.d dVarF2 = cVar.f();
        E50.d dVarA = null;
        while (dVarF != null && dVarF2 != null) {
            if (dVarF.b < dVarF2.b) {
                E50.d dVar = dVarF.a;
                dVarA = a(dVarA, this, dVarF);
                dVarF = dVar;
            } else {
                E50.d dVar2 = dVarF2.a;
                dVarA = a(dVarA, this, dVarF2);
                dVarF2 = dVar2;
            }
        }
        if (dVarF != null) {
            a(dVarA, this, dVarF).a = dVarF.a;
        } else {
            a(dVarA, this, dVarF2).a = dVarF2.a;
        }
    }

    public void q(m60.H h) {
        this.b.b1(h);
    }

    public void r(F50.h hVar, E50.c cVar) {
        d(hVar, this, cVar);
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Candidate[");
        sb.append(this.c.h());
        if (this.b != null) {
            sb.append(" @ ");
            sb.append(this.b.a(6).l());
        }
        if (this.f != null) {
            sb.append(" regions:");
            sb.append(this.f);
        }
        sb.append("]");
        return sb.toString();
    }
}
