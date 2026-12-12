package T50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class P extends e60.g0 {
    public final T50.Y d;
    public final java.util.concurrent.atomic.AtomicReference<T50.P.a> e = new java.util.concurrent.atomic.AtomicReference<>();

    public P(T50.Y y) {
        this.d = y;
    }

    public static e60.InterfaceC0783b0 N(e60.InterfaceC0783b0 interfaceC0783b0, e60.InterfaceC0783b0 interfaceC0783b02, boolean z) {
        if (!interfaceC0783b0.i()) {
            return interfaceC0783b02;
        }
        return new e60.w0(interfaceC0783b0.getName(), N(interfaceC0783b0.getTarget(), interfaceC0783b02, z), z ? interfaceC0783b0.h() : -1L);
    }

    @Override // e60.g0
    public e60.h0 A(java.lang.String str, java.lang.String str2) throws java.io.IOException {
        return new T50.Q(B(str, true), B(str2, true));
    }

    @Override // e60.g0
    public e60.i0 B(java.lang.String str, boolean z) throws java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0F = f(str);
        boolean z2 = false;
        if (interfaceC0783b0F == null) {
            interfaceC0783b0F = new e60.O.c(e60.InterfaceC0783b0.a.NEW, str, null);
        } else if (z && interfaceC0783b0F.i()) {
            z2 = true;
        }
        T50.S s = new T50.S(this, interfaceC0783b0F);
        if (z2) {
            s.B();
        }
        return s;
    }

    @Override // e60.g0
    public e60.InterfaceC0783b0 C(e60.InterfaceC0783b0 interfaceC0783b0) throws java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0G = interfaceC0783b0.g();
        if (interfaceC0783b0G.e() || interfaceC0783b0G.a() == null) {
            return interfaceC0783b0;
        }
        e60.InterfaceC0783b0 interfaceC0783b0J = J(interfaceC0783b0G);
        T50.P.a aVarM = M();
        int iN = aVarM.a.n(interfaceC0783b0G.getName());
        if (iN >= 0 && aVarM.a.p(iN) == interfaceC0783b0G) {
            B.s0.a(this.e, aVarM, new T50.P.a(aVarM.a.y(iN, interfaceC0783b0J), aVarM));
            F(interfaceC0783b0G, interfaceC0783b0J);
        }
        return N(interfaceC0783b0, interfaceC0783b0J, u());
    }

    @Override // e60.g0
    public void E() {
        G();
    }

    public void F(e60.InterfaceC0783b0 interfaceC0783b0, e60.InterfaceC0783b0 interfaceC0783b02) {
        try {
            H(interfaceC0783b0, interfaceC0783b02);
        } catch (java.io.IOException unused) {
        }
    }

    public void G() {
        this.e.set(null);
    }

    public abstract boolean H(e60.InterfaceC0783b0 interfaceC0783b0, e60.InterfaceC0783b0 interfaceC0783b02) throws java.io.IOException;

    public abstract boolean I(e60.InterfaceC0783b0 interfaceC0783b0) throws java.io.IOException;

    public e60.InterfaceC0783b0 J(e60.InterfaceC0783b0 interfaceC0783b0) throws java.io.IOException {
        try {
            m60.O o = new m60.O(this.d);
            try {
                m60.J jB2 = o.B2(interfaceC0783b0.a());
                if (jB2 instanceof m60.M) {
                    e60.O.b bVar = new e60.O.b(interfaceC0783b0.c(), interfaceC0783b0.getName(), interfaceC0783b0.a(), o.I2(jB2).e(), u() ? interfaceC0783b0.h() : -1L);
                    o.close();
                    return bVar;
                }
                e60.O.a aVar = new e60.O.a(interfaceC0783b0.c(), interfaceC0783b0.getName(), interfaceC0783b0.a(), u() ? interfaceC0783b0.h() : -1L);
                o.close();
                return aVar;
            } catch (java.lang.Throwable th) {
                o.close();
                throw th;
            }
        } finally {
        }
    }

    public boolean K() throws java.io.IOException {
        return M().d() > 0;
    }

    public T50.Y L() {
        return this.d;
    }

    public final T50.P.a M() throws java.io.IOException {
        T50.P.a aVar = this.e.get();
        if (aVar != null) {
            return aVar;
        }
        T50.P.a aVarQ = Q();
        this.e.set(aVarQ);
        return aVarQ;
    }

    public void O(java.lang.String str) {
        T50.P.a aVar;
        do {
            aVar = this.e.get();
            if (aVar == null) {
                return;
            }
        } while (!B.s0.a(this.e, aVar, aVar.c(str)));
    }

    public final e60.InterfaceC0783b0 P(e60.InterfaceC0783b0 interfaceC0783b0, int i, v60.V<e60.InterfaceC0783b0> v) throws java.io.IOException {
        if (!interfaceC0783b0.i()) {
            return interfaceC0783b0;
        }
        e60.InterfaceC0783b0 target = interfaceC0783b0.getTarget();
        if (5 <= i) {
            return null;
        }
        e60.InterfaceC0783b0 interfaceC0783b0Q = v.q(target.getName());
        if (interfaceC0783b0Q == null) {
            return interfaceC0783b0;
        }
        e60.InterfaceC0783b0 interfaceC0783b0P = P(interfaceC0783b0Q, i + 1, v);
        if (interfaceC0783b0P == null) {
            return null;
        }
        return new e60.w0(interfaceC0783b0.getName(), interfaceC0783b0P);
    }

    public abstract T50.P.a Q() throws java.io.IOException;

    public void R(e60.InterfaceC0783b0 interfaceC0783b0) {
        T50.P.a aVar;
        do {
            aVar = this.e.get();
            if (aVar == null) {
                return;
            }
        } while (!B.s0.a(this.e, aVar, aVar.b(interfaceC0783b0)));
    }

    @Override // e60.g0
    public void d() {
        G();
    }

    @Override // e60.g0
    public void e() {
    }

    @Override // e60.g0
    public e60.InterfaceC0783b0 f(java.lang.String str) throws java.io.IOException {
        T50.P.a aVarM = M();
        e60.InterfaceC0783b0 interfaceC0783b0Q = aVarM.a.q(str);
        if (interfaceC0783b0Q != null) {
            return P(interfaceC0783b0Q, 0, aVarM.a);
        }
        return null;
    }

    @Override // e60.g0
    public java.util.List<e60.InterfaceC0783b0> k() {
        return java.util.Collections.emptyList();
    }

    @Override // e60.g0
    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> o(java.lang.String str) throws java.io.IOException {
        T50.P.a aVarM = M();
        v60.V vM = v60.V.m();
        v60.V<e60.InterfaceC0783b0> vW = aVarM.a;
        v60.V.b bVar = new v60.V.b(aVarM.b.size());
        for (int i = 0; i < aVarM.b.size(); i++) {
            e60.InterfaceC0783b0 interfaceC0783b0P = aVarM.b.p(i);
            java.lang.String name = interfaceC0783b0P.getName();
            e60.InterfaceC0783b0 interfaceC0783b0P2 = P(interfaceC0783b0P, 0, vW);
            if (interfaceC0783b0P2 == null || interfaceC0783b0P2.a() == null) {
                int iN = vW.n(name);
                if (iN >= 0) {
                    vW = vW.w(iN);
                }
            } else {
                bVar.a(interfaceC0783b0P2);
            }
        }
        return new v60.X(str, vM, vW, bVar.j());
    }

    @Override // e60.g0
    public boolean v(java.lang.String str) throws java.io.IOException {
        v60.V<e60.InterfaceC0783b0> v = M().a;
        int iLastIndexOf = str.lastIndexOf(47);
        while (iLastIndexOf > 0) {
            if (v.k(str.substring(0, iLastIndexOf))) {
                return true;
            }
            iLastIndexOf = str.lastIndexOf(47, iLastIndexOf - 1);
        }
        java.lang.String str2 = str + '/';
        int i = -(v.n(str2) + 1);
        return i < v.size() && v.p(i).getName().startsWith(str2);
    }

    public static class a {
        public final v60.V<e60.InterfaceC0783b0> a;
        public final v60.V<e60.InterfaceC0783b0> b;

        public a(v60.V<e60.InterfaceC0783b0> v, v60.V<e60.InterfaceC0783b0> v2) {
            this.a = v;
            this.b = v2;
        }

        public e60.InterfaceC0783b0 a(java.lang.String str) {
            return this.a.q(str);
        }

        public T50.P.a b(e60.InterfaceC0783b0 interfaceC0783b0) {
            v60.V<T> v = this.a.v(interfaceC0783b0);
            v60.V<e60.InterfaceC0783b0> vW = this.b;
            if (interfaceC0783b0.i()) {
                vW = vW.v(interfaceC0783b0);
            } else {
                int iN = vW.n(interfaceC0783b0.getName());
                if (iN >= 0) {
                    vW = vW.w(iN);
                }
            }
            return new T50.P.a(v, vW);
        }

        public T50.P.a c(java.lang.String str) {
            v60.V<e60.InterfaceC0783b0> vW = this.a;
            int iN = vW.n(str);
            if (iN >= 0) {
                vW = vW.w(iN);
            }
            v60.V<e60.InterfaceC0783b0> vW2 = this.b;
            int iN2 = vW2.n(str);
            if (iN2 >= 0) {
                vW2 = vW2.w(iN2);
            }
            return new T50.P.a(vW, vW2);
        }

        public int d() {
            return this.a.size();
        }

        public a(v60.V<e60.InterfaceC0783b0> v, T50.P.a aVar) {
            this(v, aVar.b);
        }
    }
}
