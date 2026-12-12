package E50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a implements java.lang.AutoCloseable {
    public final e60.n0 a;
    public final u60.h b;
    public m60.O d;
    public m60.H e;
    public e60.V f;
    public t60.C1601g g;
    public F50.s j;
    public E50.c k;
    public int l;
    public E50.c m;
    public E50.d n;
    public F50.b h = new F50.l();
    public F50.r i = F50.r.a;
    public final e60.I c = new e60.I();

    public a(e60.n0 n0Var, java.lang.String str) {
        this.a = n0Var;
        this.b = u60.h.g(str);
        w1(true);
        l0(false);
        this.l = -1;
    }

    public static byte[] f(java.lang.String str, java.io.InputStream inputStream, long j) throws java.io.IOException {
        if (j > 2147483647L) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().J4, str));
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        int iB = v60.A.b(inputStream, bArr, 0);
        if (iB == i) {
            return bArr;
        }
        byte[] bArr2 = new byte[iB];
        java.lang.System.arraycopy(bArr, 0, bArr2, 0, iB);
        return bArr2;
    }

    public static final boolean m0(int i) {
        return (i & 61440) == 32768;
    }

    public static boolean o0(F50.e eVar) {
        return eVar.e() == F50.e.a.RENAME || eVar.e() == F50.e.a.COPY;
    }

    public int B() {
        return this.n.b;
    }

    public E50.a B1(F50.r rVar) {
        this.i = rVar;
        return this;
    }

    public final boolean E1(E50.c cVar, E50.c cVar2) throws java.io.IOException {
        F50.h hVarD = this.h.d(this.i, cVar.e, cVar2.e);
        if (hVarD.isEmpty()) {
            cVar.f = cVar2.f;
            c1(cVar);
            return false;
        }
        cVar.r(hVarD, cVar2);
        if (cVar.f != null) {
            c1(cVar);
        }
        if (cVar2.f != null) {
            return cVar2 instanceof E50.c.C0017c ? m1(cVar, cVar2) : e1(cVar2);
        }
        return false;
    }

    public E50.a F0() throws H50.J, H50.A, java.io.IOException, C50.s {
        e60.n0 n0VarS = s();
        e60.M mA2 = n0VarS.A2("HEAD");
        if (mA2 == null) {
            throw new C50.s(java.text.MessageFormat.format(P50.a.d().U7, "HEAD"));
        }
        if (n0VarS.W0()) {
            return U0(null, mA2);
        }
        G50.d dVarF2 = n0VarS.f2();
        try {
            t60.C1601g c1601g = new t60.C1601g(n0VarS);
            try {
                c1601g.Y1(t60.C1601g.a.CHECKIN_OP);
                t60.C1598d c1598d = new t60.C1598d(n0VarS);
                int iB = c1601g.b(c1598d);
                int iB2 = c1601g.b(new G50.k(dVarF2));
                c1598d.I0(c1601g, iB2);
                c1601g.Q1(this.b);
                c1601g.f2(true);
                if (!c1601g.k1()) {
                    c1601g.close();
                    return this;
                }
                G50.k kVar = (G50.k) c1601g.v0(iB2, G50.k.class);
                if (kVar == null) {
                    c1601g.close();
                    return this;
                }
                t60.C1598d c1598d2 = (t60.C1598d) c1601g.v0(iB, t60.C1598d.class);
                if (c1598d2 != null && m0(c1598d2.r())) {
                    long jA0 = c1598d2.a0();
                    try {
                        java.io.InputStream inputStreamB0 = c1598d2.B0();
                        try {
                            F50.q qVar = new F50.q(f(c1598d2.O0().getPath(), inputStreamB0, jA0));
                            if (inputStreamB0 != null) {
                                inputStreamB0.close();
                            }
                            G50.j jVarL = kVar.L();
                            if (jVarL.s() == 0) {
                                U0(null, mA2);
                                U0(null, jVarL.o());
                                R0(null, qVar);
                            } else {
                                E50.c.b bVar = new E50.c.b(s(), this.b, g(n0VarS, mA2));
                                bVar.e = qVar;
                                bVar.f = new E50.d(0, 0, qVar.a());
                                this.l = qVar.a();
                                c1(bVar);
                            }
                            c1601g.close();
                            return this;
                        } finally {
                        }
                    } finally {
                    }
                }
                return this;
            } finally {
                c1601g.close();
            }
        } finally {
        }
    }

    public final boolean F1(E50.c cVar, m60.F f) throws java.io.IOException {
        E50.c cVarH = cVar.h(s(), f, cVar.c);
        cVarH.d = this.c.a0();
        cVarH.o(this.f);
        return E1(cVarH, cVar);
    }

    public final boolean I0(E50.c cVar) throws java.io.IOException {
        F50.e[] eVarArr;
        E50.c cVarH;
        F50.h hVarD;
        F50.e eVarE;
        int iL = cVar.l();
        E50.c cVar2 = null;
        e60.M[] mArr = null;
        for (int i = 0; i < iL; i++) {
            m60.F fK = cVar.k(i);
            this.d.E2(fK);
            if (d(fK, cVar.c)) {
                if (!(cVar instanceof E50.c.C0017c) && this.c.w(cVar.d)) {
                    return a(cVar, fK);
                }
                if (mArr == null) {
                    mArr = new e60.M[iL];
                }
                mArr[i] = this.c.a0();
            }
        }
        if (this.j != null) {
            F50.e[] eVarArr2 = new F50.e[iL];
            for (int i2 = 0; i2 < iL; i2++) {
                m60.F fK2 = cVar.k(i2);
                if ((mArr == null || mArr[i2] == null) && (eVarE = e(fK2, cVar.b, cVar.c)) != null) {
                    if (cVar instanceof E50.c.C0017c) {
                        if (mArr == null) {
                            mArr = new e60.M[iL];
                        }
                        mArr[iL] = eVarE.l().p();
                    } else if (eVarE.l().m(cVar.d) == 0) {
                        cVar.c = u60.h.g(eVarE.n());
                        return a(cVar, fK2);
                    }
                    eVarArr2[i2] = eVarE;
                }
            }
            eVarArr = eVarArr2;
        } else {
            eVarArr = null;
        }
        e60.M[] mArr2 = mArr;
        E50.c[] cVarArr = new E50.c[iL];
        int i3 = 0;
        while (true) {
            if (i3 >= iL) {
                break;
            }
            m60.F fK3 = cVar.k(i3);
            if (eVarArr != null && eVarArr[i3] != null) {
                cVarH = cVar.h(s(), fK3, u60.h.g(eVarArr[i3].n()));
                cVarH.g = eVarArr[i3].p();
                cVarH.d = eVarArr[i3].l().p();
            } else if (mArr2 == null || mArr2[i3] == null) {
                i3++;
            } else {
                cVarH = cVar.h(s(), fK3, cVar.c);
                cVarH.d = mArr2[i3];
            }
            boolean z = cVar instanceof E50.c.C0017c;
            if (z && cVarH.d.w(cVar.d)) {
                cVarH.e = cVar.e;
                hVarD = new F50.h(0);
            } else {
                cVarH.o(this.f);
                hVarD = this.h.d(this.i, cVarH.e, cVar.e);
            }
            if (!hVarD.isEmpty()) {
                cVarH.r(hVarD, cVar);
                E50.d dVar = cVarH.f;
                if (dVar != null) {
                    if (z) {
                        cVarH.f = cVar.f;
                        cVar.f = dVar;
                    }
                    cVarArr[i3] = cVarH;
                }
            } else {
                if (!z) {
                    cVarH.f = cVar.f;
                    cVar.f = null;
                    cVarArr[i3] = cVarH;
                    break;
                }
                cVarArr[i3] = cVarH;
            }
            i3++;
        }
        if (!(cVar instanceof E50.c.C0017c)) {
            for (int i4 = 0; i4 < iL; i4++) {
                E50.c cVar3 = cVarArr[i4];
                if (cVar3 != null) {
                    c1(cVar3);
                }
            }
            if (cVar.f != null) {
                return e1(cVar);
            }
            return false;
        }
        E50.c cVar4 = null;
        for (int i5 = 0; i5 < iL; i5++) {
            E50.c cVar5 = cVarArr[i5];
            if (cVar5 != null) {
                if (cVar5.f != null) {
                    E50.c cVarG = cVar5.g(cVar5.b);
                    if (cVar4 != null) {
                        cVar4.a = cVarG;
                        cVar4 = cVarG;
                    } else {
                        cVar2 = cVarG;
                        cVar4 = cVar2;
                    }
                }
                E50.d dVar2 = cVar.f;
                if (dVar2 != null) {
                    cVar5.f = dVar2.b();
                    c1(cVar5);
                }
            }
        }
        if (cVar2 != null) {
            return e1(cVar2);
        }
        return false;
    }

    public final boolean M0(E50.c cVar) throws java.io.IOException {
        F50.e eVarE;
        m60.F fK = cVar.k(0);
        if (fK == null) {
            return E1(cVar.j(0), cVar);
        }
        this.d.E2(fK);
        if (d(fK, cVar.c)) {
            return this.c.w(cVar.d) ? a(cVar, fK) : F1(cVar, fK);
        }
        m60.F f = cVar.b;
        if (f != null && (eVarE = e(fK, f, cVar.c)) != null) {
            if (eVarE.l().m(cVar.d) == 0) {
                cVar.b = fK;
                cVar.c = u60.h.g(eVarE.n());
                c1(cVar);
                return false;
            }
            E50.c cVarH = cVar.h(s(), fK, u60.h.g(eVarE.n()));
            cVarH.d = eVarE.l().p();
            cVarH.g = eVarE.p();
            cVarH.o(this.f);
            return E1(cVarH, cVar);
        }
        return e1(cVar);
    }

    public e60.X P() {
        return this.m.i();
    }

    public m60.F Q() {
        return this.m.b;
    }

    public e60.X R() {
        m60.F fQ = Q();
        if (fQ != null) {
            return fQ.m1();
        }
        return null;
    }

    public E50.a R0(java.lang.String str, F50.q qVar) throws java.io.IOException {
        if (str == null) {
            str = P50.a.d().N;
        }
        E50.c.a aVar = new E50.c.a(s(), str, this.b);
        aVar.e = qVar;
        aVar.f = new E50.d(0, 0, qVar.a());
        this.l = qVar.a();
        a1(aVar);
        return this;
    }

    public E50.a U0(java.lang.String str, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        e60.U uV = this.f.V(abstractC0782b);
        if (uV.h() == 3) {
            if (str == null) {
                str = P50.a.d().N;
            }
            E50.c.a aVar = new E50.c.a(s(), str, this.b);
            aVar.d = abstractC0782b.a0();
            F50.q qVar = new F50.q(uV.f(Integer.MAX_VALUE));
            aVar.e = qVar;
            aVar.f = new E50.d(0, 0, qVar.a());
            this.l = aVar.e.a();
            a1(aVar);
            return this;
        }
        m60.F fD2 = this.d.D2(abstractC0782b);
        if (!d(fD2, this.b)) {
            return this;
        }
        E50.c cVar = new E50.c(s(), fD2, this.b);
        cVar.d = this.c.a0();
        cVar.o(this.f);
        cVar.f = new E50.d(0, 0, cVar.e.a());
        this.l = cVar.e.a();
        c1(cVar);
        return this;
    }

    public F50.q V() {
        return this.m.e;
    }

    public E50.a W0(java.lang.String str, byte[] bArr) throws java.io.IOException {
        return R0(str, new F50.q(bArr));
    }

    public int X() {
        E50.d dVar = this.n;
        return dVar.c + dVar.d;
    }

    public final boolean a(E50.c cVar, m60.F f) {
        cVar.b = f;
        c1(cVar);
        return false;
    }

    public java.lang.String a0() {
        return this.m.c.h();
    }

    public final void a1(E50.c.a aVar) {
        E50.c cVar = this.k;
        if (cVar != null) {
            cVar.q(this.e);
            cVar.f = null;
            aVar.i = cVar;
        }
        this.k = aVar;
    }

    public E50.b b() throws java.io.IOException {
        try {
            E50.b bVarD = E50.b.d(this);
            if (bVarD != null) {
                bVarD.a();
            }
            return bVarD;
        } finally {
            close();
        }
    }

    public final boolean c() {
        close();
        return false;
    }

    public final void c1(E50.c cVar) {
        E50.c cVar2;
        if (cVar.n(this.e)) {
            for (E50.c cVar3 = this.k; cVar3 != null; cVar3 = cVar3.a) {
                if (cVar3.e(cVar)) {
                    cVar3.p(cVar);
                    return;
                }
            }
        }
        cVar.b(this.e);
        int iM = cVar.m();
        E50.c cVar4 = this.k;
        if (cVar4 == null || iM >= cVar4.m()) {
            cVar.a = cVar4;
            this.k = cVar;
            return;
        }
        while (true) {
            cVar2 = cVar4.a;
            if (cVar2 == null || iM >= cVar2.m()) {
                break;
            } else {
                cVar4 = cVar2;
            }
        }
        cVar.a = cVar2;
        cVar4.a = cVar;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.d.close();
        this.k = null;
        this.m = null;
        this.n = null;
    }

    public final boolean d(m60.F f, u60.h hVar) throws java.io.IOException {
        this.g.Q1(hVar);
        this.g.F1(f.z1());
        if (!this.g.k1() || !m0(this.g.o0(0))) {
            return false;
        }
        this.g.X(this.c, 0);
        return true;
    }

    public final F50.e e(m60.F f, m60.F f2, u60.h hVar) throws java.io.IOException {
        if (this.j == null) {
            return null;
        }
        this.g.Q1(u60.l.b);
        this.g.H1(f.z1(), f2.z1());
        this.j.y();
        this.j.c(F50.e.u(this.g));
        for (F50.e eVar : this.j.h()) {
            if (o0(eVar) && eVar.k().equals(hVar.h())) {
                return eVar;
            }
        }
        return null;
    }

    public final boolean e1(E50.c cVar) throws java.io.IOException {
        cVar.c(this.d);
        this.m = cVar;
        E50.d dVar = cVar.f;
        this.n = dVar;
        return dVar != null;
    }

    public final java.util.List<m60.F> g(e60.n0 n0Var, e60.M m) throws H50.A, java.io.IOException {
        java.util.List<e60.M> listU2 = n0Var.u2();
        if (listU2 == null || listU2.isEmpty()) {
            return java.util.Collections.singletonList(this.d.D2(m));
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(listU2.size() + 1);
        arrayList.add(this.d.D2(m));
        java.util.Iterator<e60.M> it = listU2.iterator();
        while (it.hasNext()) {
            arrayList.add(this.d.D2(it.next()));
        }
        return arrayList;
    }

    public E50.a g1(e60.AbstractC0782b abstractC0782b, e60.AbstractC0782b abstractC0782b2) throws java.io.IOException {
        return k1(abstractC0782b, java.util.Collections.singleton(abstractC0782b2.a0()));
    }

    public int j() {
        return this.n.d;
    }

    public int k0() {
        return this.n.c;
    }

    public E50.a k1(e60.AbstractC0782b abstractC0782b, java.util.Collection<? extends e60.M> collection) throws java.io.IOException {
        l0(true);
        E50.e.a aVar = (E50.e.a) this.d.D2(abstractC0782b);
        if (!d(aVar, this.b)) {
            return this;
        }
        this.d.w2(aVar);
        for (e60.M m : collection) {
            m60.O o = this.d;
            o.v2(o.D2(m));
        }
        while (this.d.y2() != null) {
        }
        E50.c c0017c = new E50.c.C0017c(s(), aVar, this.b);
        c0017c.d = this.c.a0();
        c0017c.o(this.f);
        c0017c.f = new E50.d(0, 0, c0017c.e.a());
        this.l = c0017c.e.a();
        c1(c0017c);
        return this;
    }

    public final void l0(boolean z) {
        if (this.k != null) {
            throw new java.lang.IllegalStateException();
        }
        m60.O o = this.d;
        if (o != null) {
            o.close();
        }
        if (z) {
            this.d = new E50.e(s());
        } else {
            this.d = new m60.O(s());
        }
        this.e = this.d.x2("SEEN");
        this.f = this.d.c1();
        t60.C1601g c1601g = new t60.C1601g(this.f);
        this.g = c1601g;
        c1601g.f2(true);
    }

    public final boolean m1(E50.c cVar, E50.c cVar2) throws java.io.IOException {
        E50.c cVarG = cVar.g(cVar.b);
        cVarG.f = cVar2.f;
        return e1(cVarG);
    }

    @A50.b
    public F50.s o() {
        return this.j;
    }

    public m60.H p0(java.lang.String str) {
        return this.d.x2(str);
    }

    public int r() {
        return this.m.g;
    }

    public e60.n0 s() {
        return this.a;
    }

    public E50.a u1(F50.b bVar) {
        this.h = bVar;
        return this;
    }

    public boolean v0() throws java.io.IOException {
        E50.d dVar = this.n;
        if (dVar != null) {
            this.l -= dVar.d;
            E50.d dVar2 = dVar.a;
            if (dVar2 != null) {
                this.n = dVar2;
                return true;
            }
            E50.c cVar = this.m.a;
            if (cVar != null) {
                return e1(cVar);
            }
            this.m = null;
            this.n = null;
        }
        if (this.l == 0) {
            return c();
        }
        while (true) {
            E50.c cVarW0 = w0();
            if (cVarW0 == null) {
                return c();
            }
            int iL = cVarW0.l();
            if (iL == 1) {
                if (M0(cVarW0)) {
                    return true;
                }
            } else if (1 < iL) {
                if (I0(cVarW0)) {
                    return true;
                }
            } else if (!(cVarW0 instanceof E50.c.C0017c)) {
                return e1(cVarW0);
            }
        }
    }

    public F50.q w() throws java.io.IOException {
        E50.c cVar = this.k;
        if (cVar != null) {
            return cVar.e;
        }
        return null;
    }

    public final E50.c w0() {
        E50.c cVar = this.k;
        if (cVar != null) {
            this.k = cVar.a;
            cVar.a = null;
        }
        return cVar;
    }

    public E50.a w1(boolean z) {
        if (z) {
            this.j = new F50.s(s());
        } else {
            this.j = null;
        }
        return this;
    }

    public int x() {
        E50.d dVar = this.n;
        return dVar.b + dVar.d;
    }

    public java.lang.String z() {
        return this.b.h();
    }
}
