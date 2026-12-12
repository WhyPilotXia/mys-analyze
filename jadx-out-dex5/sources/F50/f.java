package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f implements java.lang.AutoCloseable {
    public static final int r = 52428800;
    public static final byte[] s = e60.C0805v.d("\\ No newline at end of file\n");
    public static final byte[] t = new byte[0];
    public static volatile /* synthetic */ int[] u;
    public static volatile /* synthetic */ int[] v;
    public final java.io.OutputStream a;
    public e60.V b;
    public boolean c;
    public F50.d d;
    public F50.b g;
    public F50.s m;
    public e60.Y n;
    public F50.a.b o;
    public e60.n0 p;
    public java.lang.Boolean q;
    public int e = 3;
    public int f = 7;
    public F50.r h = F50.r.a;
    public int i = 52428800;
    public java.lang.String j = "a/";
    public java.lang.String k = "b/";
    public u60.l l = u60.l.a;

    public static class a {
        public k60.d a;
        public F50.q b;
        public F50.q c;

        public a() {
        }

        public /* synthetic */ a(F50.f.a aVar) {
            this();
        }
    }

    public f(java.io.OutputStream outputStream) {
        this.a = outputStream;
    }

    public static boolean M0(F50.q qVar, int i) {
        return i + 1 == qVar.a() && qVar.o();
    }

    public static boolean R0(F50.e eVar) {
        return eVar.e() == F50.e.a.RENAME || eVar.e() == F50.e.a.COPY;
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = u;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[F50.e.a.valuesCustom().length];
        try {
            iArr2[F50.e.a.ADD.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[F50.e.a.COPY.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[F50.e.a.DELETE.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[F50.e.a.MODIFY.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[F50.e.a.RENAME.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        u = iArr2;
        return iArr2;
    }

    public static /* synthetic */ int[] b() {
        int[] iArr = v;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[F50.e.b.valuesCustom().length];
        try {
            iArr2[F50.e.b.NEW.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[F50.e.b.OLD.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        v = iArr2;
        return iArr2;
    }

    public static u60.l l0(t60.AbstractC1595a abstractC1595a, t60.AbstractC1595a abstractC1595a2) {
        if ((abstractC1595a instanceof G50.k) && (abstractC1595a2 instanceof t60.AbstractC1603i)) {
            return new u60.C1638c(0, 1);
        }
        boolean z = abstractC1595a instanceof t60.AbstractC1603i;
        if (z && (abstractC1595a2 instanceof G50.k)) {
            return new u60.C1638c(1, 0);
        }
        u60.l lVarG = u60.l.b;
        if (z) {
            lVarG = u60.AbstractC1636a.g(new u60.e(0), lVarG);
        }
        return abstractC1595a2 instanceof t60.AbstractC1603i ? u60.AbstractC1636a.g(new u60.e(1), lVarG) : lVarG;
    }

    public static boolean o(F50.g gVar, int i, int i2) {
        return gVar.g() <= i && gVar.h() <= i2;
    }

    public static byte[] y2(e60.C0780a c0780a) {
        if (e60.M.P0().w(c0780a.p())) {
            return t;
        }
        return e60.C0805v.d("Subproject commit " + c0780a.l() + b60.C0535b.h);
    }

    public void A2(char c, F50.q qVar, int i) throws java.io.IOException {
        this.a.write(c);
        qVar.q(this.a, i);
        this.a.write(10);
    }

    public void B(java.util.List<? extends F50.e> list) throws java.io.IOException {
        java.util.Iterator<? extends F50.e> it = list.iterator();
        while (it.hasNext()) {
            w(it.next());
        }
    }

    public void B1(F50.b bVar) {
        this.g = bVar;
    }

    public final void B2(char c, int i, int i2) throws java.io.IOException {
        this.a.write(32);
        this.a.write(c);
        if (i2 == 0) {
            this.a.write(e60.C0805v.c(i - 1));
            this.a.write(44);
            this.a.write(48);
        } else {
            if (i2 == 1) {
                this.a.write(e60.C0805v.c(i));
                return;
            }
            this.a.write(e60.C0805v.c(i));
            this.a.write(44);
            this.a.write(e60.C0805v.c(i2));
        }
    }

    public void C2(F50.q qVar, int i) throws java.io.IOException {
        A2(Y30.f.h, qVar, i);
    }

    public void E1(F50.r rVar) {
        this.h = rVar;
    }

    public final boolean F0(java.util.List<F50.e> list) {
        java.lang.String strG = ((m60.r) this.l).g();
        for (F50.e eVar : list) {
            if (eVar.e() == F50.e.a.ADD && eVar.k().equals(strG)) {
                return true;
            }
        }
        return false;
    }

    public void F1(java.lang.String str) {
        this.k = str;
    }

    public void H1(java.lang.String str) {
        this.j = str;
    }

    public boolean I0() {
        return this.m != null;
    }

    public void O1(u60.l lVar) {
        if (lVar == null) {
            lVar = u60.l.a;
        }
        this.l = lVar;
    }

    public void P(k60.d dVar, F50.q qVar, F50.q qVar2) throws java.io.IOException {
        int iK = dVar.K();
        int iB = dVar.B();
        if (!dVar.D().isEmpty()) {
            iB = dVar.D().get(0).k();
        }
        this.a.write(dVar.A(), iK, iB - iK);
        if (dVar.F() == k60.d.a.UNIFIED) {
            x(dVar.Y(), qVar, qVar2);
        }
    }

    public void Q(m60.N n, m60.N n2) throws java.io.IOException {
        B(e1(n, n2));
    }

    public void Q1(e60.Y y) {
        this.n = y;
    }

    public void R(t60.AbstractC1595a abstractC1595a, t60.AbstractC1595a abstractC1595a2) throws java.io.IOException {
        B(g1(abstractC1595a, abstractC1595a2));
    }

    public final t60.AbstractC1595a U0(m60.N n) throws java.io.IOException {
        if (n == null) {
            return new t60.C1597c();
        }
        t60.C1596b c1596b = new t60.C1596b();
        c1596b.V(this.b, n);
        return c1596b;
    }

    public void V(java.io.ByteArrayOutputStream byteArrayOutputStream, F50.e.a aVar, java.lang.String str, java.lang.String str2) throws java.io.IOException {
        byteArrayOutputStream.write(e60.C0805v.d("diff --git "));
        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(this.j));
        sb.append(aVar == F50.e.a.ADD ? str2 : str);
        byteArrayOutputStream.write(e60.C0805v.b(a1(sb.toString())));
        byteArrayOutputStream.write(32);
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder(java.lang.String.valueOf(this.k));
        if (aVar != F50.e.a.DELETE) {
            str = str2;
        }
        sb2.append(str);
        byteArrayOutputStream.write(e60.C0805v.b(a1(sb2.toString())));
        byteArrayOutputStream.write(10);
    }

    public final F50.q W0(F50.e.b bVar, F50.e eVar) throws H50.C0241b, java.io.IOException {
        if (eVar.h(bVar) != e60.AbstractC0773A.o && eVar.h(bVar).g() == 3) {
            e60.C0780a c0780aG = eVar.g(bVar);
            if (!c0780aG.g()) {
                java.util.Collection<e60.M> collectionA0 = this.b.a0(c0780aG);
                if (collectionA0.size() != 1) {
                    if (collectionA0.isEmpty()) {
                        throw new H50.C0260v(c0780aG, 3);
                    }
                    throw new H50.C0240a(c0780aG, collectionA0);
                }
                e60.C0780a c0780aB = e60.C0780a.b(collectionA0.iterator().next());
                int i = b()[bVar.ordinal()];
                if (i == 1) {
                    eVar.h = c0780aB;
                } else if (i == 2) {
                    eVar.i = c0780aB;
                }
            }
            return F50.q.p(v60.D.f().b(this.p, this.o.b(bVar, eVar), eVar.f()), this.i);
        }
        return F50.q.c;
    }

    public final void X(java.io.ByteArrayOutputStream byteArrayOutputStream, F50.e eVar) throws java.io.IOException {
        F50.e.a aVarE = eVar.e();
        java.lang.String strN = eVar.n();
        java.lang.String strK = eVar.k();
        e60.AbstractC0773A abstractC0773AM = eVar.m();
        e60.AbstractC0773A abstractC0773AJ = eVar.j();
        V(byteArrayOutputStream, aVarE, strN, strK);
        if ((aVarE == F50.e.a.MODIFY || aVarE == F50.e.a.COPY || aVarE == F50.e.a.RENAME) && !abstractC0773AM.equals(abstractC0773AJ)) {
            byteArrayOutputStream.write(e60.C0805v.d("old mode "));
            abstractC0773AM.a(byteArrayOutputStream);
            byteArrayOutputStream.write(10);
            byteArrayOutputStream.write(e60.C0805v.d("new mode "));
            abstractC0773AJ.a(byteArrayOutputStream);
            byteArrayOutputStream.write(10);
        }
        int i = a()[aVarE.ordinal()];
        if (i == 1) {
            byteArrayOutputStream.write(e60.C0805v.d("new file mode "));
            abstractC0773AJ.a(byteArrayOutputStream);
            byteArrayOutputStream.write(10);
        } else if (i != 2) {
            if (i == 3) {
                byteArrayOutputStream.write(e60.C0805v.d("deleted file mode "));
                abstractC0773AM.a(byteArrayOutputStream);
                byteArrayOutputStream.write(10);
            } else if (i == 4) {
                byteArrayOutputStream.write(e60.C0805v.d("similarity index " + eVar.p() + "%"));
                byteArrayOutputStream.write(10);
                byteArrayOutputStream.write(e60.C0805v.b("rename from " + a1(strN)));
                byteArrayOutputStream.write(10);
                byteArrayOutputStream.write(e60.C0805v.b("rename to " + a1(strK)));
                byteArrayOutputStream.write(10);
            } else if (i == 5) {
                byteArrayOutputStream.write(e60.C0805v.d("similarity index " + eVar.p() + "%"));
                byteArrayOutputStream.write(10);
                byteArrayOutputStream.write(e60.C0805v.b("copy from " + a1(strN)));
                byteArrayOutputStream.write(10);
                byteArrayOutputStream.write(e60.C0805v.b("copy to " + a1(strK)));
                byteArrayOutputStream.write(10);
            }
        } else if (eVar.p() > 0) {
            byteArrayOutputStream.write(e60.C0805v.d("dissimilarity index " + (100 - eVar.p()) + "%"));
            byteArrayOutputStream.write(10);
        }
        if (eVar.l() == null || eVar.l().equals(eVar.i())) {
            return;
        }
        a0(byteArrayOutputStream, eVar);
    }

    public void Y1(boolean z) {
        this.q = java.lang.Boolean.valueOf(z);
    }

    public void a0(java.io.OutputStream outputStream, F50.e eVar) throws java.io.IOException {
        outputStream.write(e60.C0805v.d("index " + s(eVar.l()) + Y50.c.d + s(eVar.i())));
        if (eVar.m().equals(eVar.j())) {
            outputStream.write(32);
            eVar.j().a(outputStream);
        }
        outputStream.write(10);
    }

    public final java.lang.String a1(java.lang.String str) {
        java.lang.Boolean bool = this.q;
        return (bool == null || bool.booleanValue()) ? v60.L.a.c(str) : v60.L.b.c(str);
    }

    public void b2(e60.V v2, e60.r rVar) {
        f2(v2, rVar, false);
    }

    public final void c() {
        if (this.b == null) {
            throw new java.lang.IllegalStateException(P50.a.d().v9);
        }
    }

    public java.util.List<F50.e> c1(e60.AbstractC0782b abstractC0782b, e60.AbstractC0782b abstractC0782b2) throws java.io.IOException {
        m60.N nH2;
        c();
        try {
            m60.O o = new m60.O(this.b);
            if (abstractC0782b != null) {
                try {
                    nH2 = o.H2(abstractC0782b);
                } catch (java.lang.Throwable th) {
                    o.close();
                    throw th;
                }
            } else {
                nH2 = null;
            }
            java.util.List<F50.e> listE1 = e1(nH2, abstractC0782b2 != null ? o.H2(abstractC0782b2) : null);
            o.close();
            return listE1;
        } finally {
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        e60.V v2 = this.b;
        if (v2 == null || !this.c) {
            return;
        }
        v2.close();
    }

    public final boolean d(java.util.List<F50.g> list, int i) {
        return list.get(i).e() - list.get(i - 1).g() <= this.e * 2;
    }

    public final boolean e(java.util.List<F50.g> list, int i) {
        return list.get(i).f() - list.get(i - 1).h() <= this.e * 2;
    }

    public java.util.List<F50.e> e1(m60.N n, m60.N n2) throws java.io.IOException {
        c();
        return g1(U0(n), U0(n2));
    }

    public final F50.f.a f(F50.e eVar) throws java.io.IOException {
        F50.q qVar;
        F50.q qVar2;
        F50.f.a aVar = new F50.f.a(null);
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        X(byteArrayOutputStream, eVar);
        if (eVar.l() == null || eVar.i() == null) {
            aVar.a = new k60.d(byteArrayOutputStream.toByteArray(), new F50.h(), k60.d.a.UNIFIED);
            return aVar;
        }
        c();
        e60.AbstractC0773A abstractC0773AM = eVar.m();
        e60.AbstractC0773A abstractC0773A = e60.AbstractC0773A.n;
        if (abstractC0773AM == abstractC0773A || eVar.j() == abstractC0773A) {
            qVar = new F50.q(y2(eVar.l()));
            qVar2 = new F50.q(y2(eVar.i()));
        } else {
            try {
                qVar = W0(F50.e.b.OLD, eVar);
                qVar2 = W0(F50.e.b.NEW, eVar);
            } catch (H50.C0241b unused) {
                k0(byteArrayOutputStream, eVar);
                byteArrayOutputStream.write(e60.C0805v.d("Binary files differ\n"));
                aVar.a = new k60.d(byteArrayOutputStream.toByteArray(), new F50.h(), k60.d.a.BINARY);
                return aVar;
            }
        }
        aVar.b = qVar;
        aVar.c = qVar2;
        F50.h hVarJ = j(qVar, qVar2);
        k60.d.a aVar2 = k60.d.a.UNIFIED;
        int i = a()[eVar.e().ordinal()];
        if ((i != 4 && i != 5) || !hVarJ.isEmpty()) {
            k0(byteArrayOutputStream, eVar);
        }
        aVar.a = new k60.d(byteArrayOutputStream.toByteArray(), hVarJ, aVar2);
        return aVar;
    }

    public final void f2(e60.V v2, e60.r rVar, boolean z) {
        close();
        this.c = z;
        this.b = v2;
        this.d = (F50.d) rVar.l(F50.d.d);
        if (this.q == null) {
            this.q = java.lang.Boolean.valueOf(rVar.p(e60.C0802s.a, e60.C0802s.y, true));
        }
        F50.a aVarA = F50.a.a(v2);
        this.o = new F50.a.b(aVarA, aVarA);
        if (this.d.d()) {
            H1("");
            F1("");
        }
        w1(this.d.e());
        this.g = F50.b.f((F50.b.a) rVar.q("diff", null, e60.C0802s.z, F50.b.a.HISTOGRAM));
    }

    public void flush() throws java.io.IOException {
        this.a.flush();
    }

    public final java.util.List<F50.e> g(java.util.List<F50.e> list) throws java.io.IOException {
        this.m.y();
        this.m.c(list);
        try {
            return this.m.j(this.b, this.n);
        } catch (H50.C0242c unused) {
            return java.util.Collections.emptyList();
        }
    }

    public java.util.List<F50.e> g1(t60.AbstractC1595a abstractC1595a, t60.AbstractC1595a abstractC1595a2) throws java.io.IOException {
        c();
        t60.C1601g c1601g = new t60.C1601g(this.p, this.b);
        int iB = c1601g.b(abstractC1595a);
        int iB2 = c1601g.b(abstractC1595a2);
        if (this.p != null) {
            if ((abstractC1595a instanceof t60.AbstractC1603i) && (abstractC1595a2 instanceof G50.k)) {
                ((t60.AbstractC1603i) abstractC1595a).I0(c1601g, iB2);
            } else if ((abstractC1595a2 instanceof t60.AbstractC1603i) && (abstractC1595a instanceof G50.k)) {
                ((t60.AbstractC1603i) abstractC1595a2).I0(c1601g, iB);
            }
        }
        c1601g.f2(true);
        u60.l lVarL0 = l0(abstractC1595a, abstractC1595a2);
        u60.l lVar = this.l;
        if (lVar instanceof m60.r) {
            c1601g.Q1(u60.AbstractC1636a.g(u60.h.g(((m60.r) lVar).g()), lVarL0));
        } else {
            c1601g.Q1(u60.AbstractC1636a.g(lVar, lVarL0));
        }
        this.o = new F50.a.b(k2(abstractC1595a), k2(abstractC1595a2));
        java.util.List<F50.e> listU = F50.e.u(c1601g);
        if (!(this.l instanceof m60.r) || !F0(listU)) {
            return this.m != null ? g(listU) : listU;
        }
        abstractC1595a.H();
        abstractC1595a2.H();
        c1601g.E1();
        c1601g.b(abstractC1595a);
        c1601g.b(abstractC1595a2);
        c1601g.Q1(lVarL0);
        if (this.m == null) {
            w1(true);
        }
        return v2(g(F50.e.u(c1601g)));
    }

    public void i2(e60.n0 n0Var) {
        this.p = n0Var;
        f2(n0Var.m1(), n0Var.z(), true);
    }

    public final F50.h j(F50.q qVar, F50.q qVar2) {
        return this.g.d(this.h, qVar, qVar2);
    }

    public final void k0(java.io.ByteArrayOutputStream byteArrayOutputStream, F50.e eVar) throws java.io.IOException {
        java.lang.String strA1;
        if (eVar.h.equals(eVar.i)) {
            return;
        }
        int i = a()[eVar.e().ordinal()];
        java.lang.String strA12 = F50.e.l;
        if (i == 1) {
            strA1 = a1(java.lang.String.valueOf(this.k) + eVar.k());
        } else if (i != 3) {
            strA12 = a1(java.lang.String.valueOf(this.j) + eVar.n());
            strA1 = a1(java.lang.String.valueOf(this.k) + eVar.k());
        } else {
            strA12 = a1(java.lang.String.valueOf(this.j) + eVar.n());
            strA1 = F50.e.l;
        }
        byteArrayOutputStream.write(e60.C0805v.b("--- " + strA12 + b60.C0535b.h));
        byteArrayOutputStream.write(e60.C0805v.b("+++ " + strA1 + b60.C0535b.h));
    }

    public void k1(int i) {
        if (i < 0) {
            throw new java.lang.IllegalArgumentException(P50.a.d().c);
        }
        this.f = i;
    }

    public final F50.a k2(t60.AbstractC1595a abstractC1595a) {
        return abstractC1595a instanceof t60.AbstractC1603i ? F50.a.b((t60.AbstractC1603i) abstractC1595a) : F50.a.a(this.b);
    }

    public java.lang.String m0() {
        return this.k;
    }

    public void m1(int i) {
        this.i = i;
    }

    public java.lang.String o0() {
        return this.j;
    }

    public java.io.OutputStream p0() {
        return this.a;
    }

    public final int r(java.util.List<F50.g> list, int i) {
        while (true) {
            i++;
            if (i >= list.size() || (!d(list, i) && !e(list, i))) {
                break;
            }
        }
        return i - 1;
    }

    public final java.lang.String s(e60.C0780a c0780a) {
        e60.V v2;
        if (c0780a.g() && (v2 = this.b) != null) {
            try {
                c0780a = v2.j(c0780a.p(), this.f);
            } catch (java.io.IOException unused) {
            }
        }
        return c0780a.l();
    }

    public void u1(int i) {
        if (i < 0) {
            throw new java.lang.IllegalArgumentException(P50.a.d().H1);
        }
        this.e = i;
    }

    public k60.d u2(F50.e eVar) throws java.io.IOException {
        return f(eVar).a;
    }

    public u60.l v0() {
        return this.l;
    }

    public final java.util.List<F50.e> v2(java.util.List<F50.e> list) {
        java.lang.String strG = ((m60.r) this.l).g();
        for (F50.e eVar : list) {
            if (R0(eVar) && eVar.k().equals(strG)) {
                this.l = m60.r.f(eVar.n(), this.d);
                return java.util.Collections.singletonList(eVar);
            }
        }
        return java.util.Collections.emptyList();
    }

    public void w(F50.e eVar) throws java.io.IOException {
        F50.f.a aVarF = f(eVar);
        P(aVarF.a, aVarF.b, aVarF.c);
    }

    public F50.s w0() {
        return this.m;
    }

    public void w1(boolean z) {
        if (z && this.m == null) {
            c();
            this.m = new F50.s(this.b, this.d);
        } else {
            if (z) {
                return;
            }
            this.m = null;
        }
    }

    public void w2(F50.q qVar, int i) throws java.io.IOException {
        A2('+', qVar, i);
    }

    public void x(F50.h hVar, F50.q qVar, F50.q qVar2) throws java.io.IOException {
        int i;
        for (int i2 = 0; i2 < hVar.size(); i2 = i) {
            F50.g gVar = hVar.get(i2);
            int iR = r(hVar, i2);
            F50.g gVar2 = hVar.get(iR);
            int iMax = (int) java.lang.Math.max(0L, gVar.e() - this.e);
            int iMax2 = (int) java.lang.Math.max(0L, gVar.f() - this.e);
            int iMin = (int) java.lang.Math.min(qVar.a(), gVar2.g() + this.e);
            i = i2;
            int iMin2 = (int) java.lang.Math.min(qVar2.a(), gVar2.h() + this.e);
            z2(iMax, iMin, iMax2, iMin2);
            F50.g gVar3 = gVar;
            while (true) {
                if (iMax < iMin || iMax2 < iMin2) {
                    if (iMax < gVar3.e() || iR + 1 < i) {
                        x2(qVar, iMax);
                        if (M0(qVar, iMax)) {
                            this.a.write(s);
                        }
                        iMax++;
                    } else {
                        if (iMax < gVar3.g()) {
                            C2(qVar, iMax);
                            if (M0(qVar, iMax)) {
                                this.a.write(s);
                            }
                            iMax++;
                        } else if (iMax2 < gVar3.h()) {
                            w2(qVar2, iMax2);
                            if (M0(qVar2, iMax2)) {
                                this.a.write(s);
                            }
                        }
                        if (!o(gVar3, iMax, iMax2) && (i = i + 1) < hVar.size()) {
                            gVar3 = hVar.get(i);
                        }
                    }
                    iMax2++;
                    if (!o(gVar3, iMax, iMax2)) {
                    }
                }
            }
        }
    }

    public void x2(F50.q qVar, int i) throws java.io.IOException {
        A2(' ', qVar, i);
    }

    public void z(e60.AbstractC0782b abstractC0782b, e60.AbstractC0782b abstractC0782b2) throws java.io.IOException {
        B(c1(abstractC0782b, abstractC0782b2));
    }

    public void z2(int i, int i2, int i3, int i4) throws java.io.IOException {
        this.a.write(64);
        this.a.write(64);
        B2(Y30.f.h, i + 1, i2 - i);
        B2('+', i3 + 1, i4 - i3);
        this.a.write(32);
        this.a.write(64);
        this.a.write(64);
        this.a.write(10);
    }
}
