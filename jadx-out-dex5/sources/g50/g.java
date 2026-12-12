package G50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g {
    public static final R60.c r = R60.e.l(G50.g.class);
    public static final int s = 10240;
    public e60.n0 a;
    public java.util.HashMap<java.lang.String, G50.g.a> b;
    public java.util.ArrayList<java.lang.String> c;
    public java.util.ArrayList<java.lang.String> d;
    public java.util.ArrayList<java.lang.String> e;
    public e60.M f;
    public G50.d g;
    public G50.f h;
    public t60.C1600f i;
    public e60.M j;
    public t60.AbstractC1603i k;
    public boolean l;
    public boolean m;
    public java.util.ArrayList<java.lang.String> n;
    public boolean o;
    public boolean p;
    public e60.Y q;

    public static class a {
        public static G50.g.a c = new G50.g.a(e60.C0807x.d.DIRECT, null);
        public final e60.C0807x.d a;
        public final java.lang.String b;

        public a(e60.C0807x.d dVar, java.lang.String str) {
            this.a = dVar;
            this.b = str;
        }
    }

    public g(e60.n0 n0Var, e60.M m, G50.d dVar, e60.M m2, t60.AbstractC1603i abstractC1603i) throws java.io.IOException {
        this.b = new java.util.HashMap<>();
        this.c = new java.util.ArrayList<>();
        this.d = new java.util.ArrayList<>();
        this.e = new java.util.ArrayList<>();
        this.l = true;
        this.m = false;
        this.n = new java.util.ArrayList<>();
        this.q = e60.J.b;
        this.a = n0Var;
        this.g = dVar;
        this.j = m;
        this.f = m2;
        this.k = abstractC1603i;
        this.o = (n0Var.W0() || n0Var.a0().exists()) ? false : true;
    }

    public static void D(e60.n0 n0Var, G50.g.a aVar, e60.U u, java.io.OutputStream outputStream) throws java.io.IOException {
        D50.h hVarA;
        boolean zO = n0Var.z().o("filter", e60.C0802s.T0, e60.C0802s.S0, false);
        try {
            hVarA = D50.j.a(aVar.b, n0Var, u.j(), outputStream);
        } catch (java.io.IOException e) {
            r.b(P50.a.d().B4, e);
            if (zO) {
                throw e;
            }
            u.b(outputStream);
            hVarA = null;
        }
        if (hVarA != null) {
            while (hVarA.a() != -1) {
            }
        }
    }

    public static void E(e60.n0 n0Var, java.lang.String str, G50.g.a aVar, e60.U u, java.io.OutputStream outputStream) throws java.io.IOException {
        v60.AbstractC1745f abstractC1745fP = n0Var.P();
        java.lang.ProcessBuilder processBuilderU = abstractC1745fP.U(aVar.b, new java.lang.String[0]);
        processBuilderU.directory(n0Var.I0());
        processBuilderU.environment().put(e60.C0805v.b0, n0Var.B().getAbsolutePath());
        try {
            v60.AbstractC1745f.b bVarN = abstractC1745fP.n(processBuilderU, u.j());
            int iA = bVarN.a();
            if (iA == 0) {
                bVarN.c().B(outputStream, e60.J.b);
            }
            if (iA != 0) {
                throw new java.io.IOException(new C50.C0227h(iA, aVar.b, str, bVarN.c().z(10240), v60.O.h(bVarN.b().z(10240))));
            }
        } catch (java.io.IOException | java.lang.InterruptedException e) {
            throw new java.io.IOException(new C50.C0227h(e, aVar.b, str));
        }
    }

    public static void b(t60.C1596b c1596b) throws G50.n {
        e60.K kP = new e60.K().Q(v60.g0.i().w()).P(v60.g0.i().v());
        while (c1596b != null) {
            c(kP, c1596b);
            c1596b = c1596b.Q();
        }
    }

    public static void c(e60.K k, t60.C1596b c1596b) throws G50.n {
        try {
            int iU = c1596b.u();
            k.j(c1596b.n(), iU, c1596b.t() + iU);
        } catch (H50.C0247h e) {
            G50.n nVar = new G50.n(c1596b.q());
            nVar.initCause(e);
            throw nVar;
        }
    }

    @java.lang.Deprecated
    public static void e(e60.n0 n0Var, G50.j jVar, e60.V v) throws java.io.IOException {
        f(n0Var, jVar, v, false, null);
    }

    public static void f(e60.n0 n0Var, G50.j jVar, e60.V v, boolean z, G50.g.a aVar) throws java.io.IOException {
        G50.g.a aVar2 = aVar == null ? G50.g.a.c : aVar;
        e60.U uV = v.V(jVar.o());
        java.io.File file = new java.io.File(n0Var.I0(), jVar.p());
        java.io.File parentFile = file.getParentFile();
        if (parentFile.isFile()) {
            v60.C1758t.g(parentFile);
        }
        v60.C1758t.z(parentFile, true);
        v60.AbstractC1745f abstractC1745fP = n0Var.P();
        t60.k kVar = (t60.k) n0Var.z().l(t60.k.h);
        if (jVar.j() == e60.AbstractC0773A.k && kVar.f() == e60.C0807x.g.TRUE) {
            byte[] bArrC = uV.c();
            java.lang.String strH = v60.O.h(bArrC);
            if (z && file.isDirectory()) {
                v60.C1758t.h(file, 1);
            }
            abstractC1745fP.f(file, strH);
            jVar.L(bArrC.length);
            jVar.K(abstractC1745fP.E(file));
            return;
        }
        java.lang.String name = file.getName();
        if (name.length() > 200) {
            name = name.substring(0, 200);
        }
        java.io.File fileCreateTempFile = java.io.File.createTempFile("._" + name, null, parentFile);
        n(n0Var, jVar.p(), aVar2, uV, kVar, new java.io.FileOutputStream(fileCreateTempFile));
        if (aVar2.a == e60.C0807x.d.DIRECT && aVar2.b == null) {
            jVar.M(uV.g());
        } else {
            jVar.M(fileCreateTempFile.length());
        }
        if (kVar.h() && abstractC1745fP.j0()) {
            if (e60.AbstractC0773A.m.d(jVar.q())) {
                if (!abstractC1745fP.c(fileCreateTempFile)) {
                    abstractC1745fP.a0(fileCreateTempFile, true);
                }
            } else if (abstractC1745fP.c(fileCreateTempFile)) {
                abstractC1745fP.a0(fileCreateTempFile, false);
            }
        }
        if (z) {
            try {
                try {
                    if (file.isDirectory()) {
                        v60.C1758t.h(file, 1);
                    }
                } catch (java.io.IOException e) {
                    throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().ca, fileCreateTempFile.getPath(), file.getPath()), e);
                }
            } catch (java.lang.Throwable th) {
                if (fileCreateTempFile.exists()) {
                    v60.C1758t.g(fileCreateTempFile);
                }
                throw th;
            }
        }
        v60.C1758t.I(fileCreateTempFile, file, java.nio.file.StandardCopyOption.ATOMIC_MOVE);
        if (fileCreateTempFile.exists()) {
            v60.C1758t.g(fileCreateTempFile);
        }
        jVar.K(abstractC1745fP.E(file));
    }

    public static java.util.ArrayList<java.lang.String> l(java.util.ArrayList<java.lang.String> arrayList, v60.B b) {
        int iH = b.h();
        if (iH == arrayList.size()) {
            return new java.util.ArrayList<>(0);
        }
        if (iH != 0) {
            if (iH != 1) {
                int size = arrayList.size();
                java.util.ArrayList<java.lang.String> arrayList2 = new java.util.ArrayList<>(size - iH);
                int i = iH - 1;
                int iE = b.e(i);
                for (int i2 = 0; i2 < size; i2++) {
                    if (i2 == iE) {
                        i--;
                        iE = i >= 0 ? b.e(i) : -1;
                    } else {
                        arrayList2.add(arrayList.get(i2));
                    }
                }
                return arrayList2;
            }
            arrayList.remove(b.e(0));
        }
        return arrayList;
    }

    public static void n(e60.n0 n0Var, java.lang.String str, G50.g.a aVar, e60.U u, t60.k kVar, java.io.OutputStream outputStream) throws java.io.IOException {
        e60.C0807x.d dVar = aVar.a;
        if (dVar == null) {
            dVar = kVar.b() == e60.C0807x.a.TRUE ? e60.C0807x.d.AUTO_CRLF : e60.C0807x.d.DIRECT;
        }
        try {
            java.io.OutputStream outputStreamK = w60.g.k(outputStream, dVar);
            try {
                java.lang.String str2 = aVar.b;
                if (str2 == null) {
                    u.b(outputStreamK);
                } else if (D50.j.c(str2)) {
                    D(n0Var, aVar, u, outputStreamK);
                } else {
                    E(n0Var, str, aVar, u, outputStreamK);
                }
                if (outputStreamK != null) {
                    outputStreamK.close();
                }
            } finally {
            }
        } finally {
        }
    }

    public static boolean r(t60.AbstractC1595a abstractC1595a, t60.AbstractC1595a abstractC1595a2) {
        if (abstractC1595a == abstractC1595a2) {
            return true;
        }
        if (abstractC1595a == null || abstractC1595a2 == null) {
            return false;
        }
        return abstractC1595a.l().w(abstractC1595a2.l());
    }

    public static boolean v(java.lang.String str, java.lang.String str2) {
        return str.substring(0, str.lastIndexOf(47) + 1).equals(str2.substring(0, str2.lastIndexOf(47) + 1));
    }

    public void A(t60.C1596b c1596b, t60.C1596b c1596b2, G50.e eVar, t60.AbstractC1603i abstractC1603i) throws G50.n, java.io.IOException {
        e60.AbstractC0773A abstractC0773A;
        e60.AbstractC0773A abstractC0773A2;
        boolean z;
        G50.j jVarL = eVar != null ? eVar.L() : null;
        java.lang.String strM0 = this.i.m0();
        if (c1596b2 != null) {
            b(c1596b2);
        }
        if (eVar == null && c1596b2 == null && c1596b == null) {
            if (this.i.w2()) {
                i(strM0, null, null, null);
                return;
            }
            return;
        }
        e60.M mL = eVar == null ? null : eVar.l();
        e60.M mL2 = c1596b2 == null ? null : c1596b2.l();
        e60.M mL3 = c1596b == null ? null : c1596b.l();
        e60.AbstractC0773A abstractC0773AK = eVar == null ? null : eVar.k();
        e60.AbstractC0773A abstractC0773AK2 = c1596b2 == null ? null : c1596b2.k();
        e60.AbstractC0773A abstractC0773AK3 = c1596b == null ? null : c1596b.k();
        int i = c1596b != null ? e60.AbstractC0773A.j.equals(abstractC0773AK3) ? 3328 : 3840 : 0;
        if (eVar != null) {
            i |= e60.AbstractC0773A.j.equals(abstractC0773AK) ? 208 : 240;
        }
        if (c1596b2 != null) {
            i |= e60.AbstractC0773A.j.equals(abstractC0773AK2) ? 13 : 15;
        }
        int i2 = i & 546;
        if (i2 != 0 && ((i & 15) == 13 || (i & 240) == 208 || (i & 3840) == 3328)) {
            switch (i) {
                case 223:
                    if (!t(strM0)) {
                        I(strM0, mL2, abstractC0773AK2);
                        break;
                    } else {
                        i(strM0, jVarL, c1596b, c1596b2);
                        break;
                    }
                case N20.b.v /* 253 */:
                case 3568:
                    i(strM0, jVarL, c1596b, c1596b2);
                    break;
                case 3343:
                    I(strM0, mL2, abstractC0773AK2);
                    break;
                case 3551:
                    if (abstractC1603i != null && t(strM0)) {
                        i(strM0, jVarL, c1596b, c1596b2);
                        break;
                    } else {
                        I(strM0, mL2, abstractC0773AK2);
                        break;
                    }
                    break;
                case 3581:
                    w(strM0, jVarL, abstractC1603i);
                    break;
                case 3583:
                    if (!k(mL, abstractC0773AK, mL2, abstractC0773AK2)) {
                        i(strM0, jVarL, c1596b, c1596b2);
                        break;
                    } else {
                        w(strM0, jVarL, abstractC1603i);
                        break;
                    }
                case 3853:
                    B(strM0);
                    break;
                case 4048:
                    w(strM0, jVarL, abstractC1603i);
                    break;
                case 4061:
                    break;
                case 4063:
                    if (!k(mL3, abstractC0773AK3, mL2, abstractC0773AK2)) {
                        i(strM0, jVarL, c1596b, c1596b2);
                        break;
                    } else if (!t(strM0)) {
                        I(strM0, mL2, abstractC0773AK2);
                        break;
                    } else {
                        i(strM0, jVarL, c1596b, c1596b2);
                        break;
                    }
                case 4093:
                    if (!k(mL3, abstractC0773AK3, mL, abstractC0773AK)) {
                        i(strM0, jVarL, c1596b, c1596b2);
                        break;
                    } else if (abstractC1603i != null && abstractC1603i.z0(jVarL, true, this.i.a0())) {
                        i(strM0, jVarL, c1596b, c1596b2);
                        break;
                    } else {
                        B(strM0);
                        break;
                    }
                    break;
                default:
                    w(strM0, jVarL, abstractC1603i);
                    break;
            }
            return;
        }
        if (i2 == 0) {
            if (abstractC1603i == null || e60.AbstractC0773A.j.equals(abstractC1603i.k()) || r(c1596b, c1596b2)) {
                return;
            }
            i(strM0, null, null, null);
            return;
        }
        if (i == 15 && abstractC1603i != null && e60.AbstractC0773A.j.equals(abstractC1603i.k())) {
            i(strM0, null, c1596b, c1596b2);
            return;
        }
        if (eVar == null) {
            if (abstractC1603i != null && !abstractC1603i.v0() && !e60.AbstractC0773A.n.equals(abstractC0773AK2) && (mL2 == null || !k(mL2, abstractC0773AK2, abstractC1603i.l(), abstractC1603i.k()))) {
                i(strM0, null, c1596b, c1596b2);
                return;
            }
            if (c1596b == null) {
                I(strM0, mL2, abstractC0773AK2);
                return;
            }
            if (c1596b2 == null) {
                B(strM0);
                return;
            }
            if (!k(mL3, abstractC0773AK3, mL2, abstractC0773AK2)) {
                i(strM0, jVarL, c1596b, c1596b2);
                return;
            } else if (this.o) {
                I(strM0, mL2, abstractC0773AK2);
                return;
            } else {
                w(strM0, jVarL, abstractC1603i);
                return;
            }
        }
        if (c1596b == null) {
            if (c1596b2 != null) {
                e60.M m = mL;
                z = true;
                if (u(strM0, m, abstractC0773AK, mL2, abstractC0773AK2, this.f)) {
                    i(strM0, jVarL, c1596b, c1596b2);
                    return;
                }
            } else {
                z = true;
            }
            if (c1596b2 != null || !this.i.w2()) {
                w(strM0, jVarL, abstractC1603i);
                return;
            } else if (jVarL == null || !(abstractC1603i == null || abstractC1603i.z0(jVarL, z, this.i.a0()))) {
                B(strM0);
                return;
            } else {
                i(strM0, jVarL, c1596b, c1596b2);
                return;
            }
        }
        if (c1596b2 == null) {
            if (abstractC0773AK == e60.AbstractC0773A.n) {
                B(strM0);
                return;
            }
            e60.AbstractC0773A abstractC0773A3 = abstractC0773AK3;
            e60.M m2 = mL3;
            e60.AbstractC0773A abstractC0773A4 = abstractC0773AK;
            if (u(strM0, mL, abstractC0773AK, m2, abstractC0773A3, this.j)) {
                i(strM0, jVarL, c1596b, c1596b2);
                return;
            }
            if (abstractC1603i == null || !abstractC1603i.z0(jVarL, true, this.i.a0())) {
                B(strM0);
                return;
            }
            e60.AbstractC0773A abstractC0773A5 = e60.AbstractC0773A.j;
            if (abstractC0773A5.equals(abstractC1603i.k()) || !abstractC0773A5.equals(abstractC0773A4)) {
                i(strM0, jVarL, c1596b, c1596b2);
                return;
            }
            return;
        }
        e60.AbstractC0773A abstractC0773A6 = abstractC0773AK;
        e60.AbstractC0773A abstractC0773A7 = abstractC0773AK3;
        if (k(mL3, abstractC0773A7, mL2, abstractC0773AK2)) {
            abstractC0773A = abstractC0773AK2;
            abstractC0773A2 = abstractC0773A7;
        } else {
            abstractC0773A = abstractC0773AK2;
            abstractC0773A2 = abstractC0773A7;
            if (u(strM0, mL, abstractC0773A6, mL3, abstractC0773A7, this.j)) {
                if (u(strM0, mL, abstractC0773A6, mL2, abstractC0773A, this.f)) {
                    i(strM0, jVarL, c1596b, c1596b2);
                    return;
                }
            }
        }
        if (!u(strM0, mL, abstractC0773A6, mL3, abstractC0773A2, this.j)) {
            if (u(strM0, mL, abstractC0773A6, mL2, abstractC0773A, this.f)) {
                if (jVarL != null && e60.AbstractC0773A.n.equals(jVarL.j())) {
                    I(strM0, mL2, abstractC0773A);
                    return;
                }
                e60.AbstractC0773A abstractC0773A8 = abstractC0773A;
                if (jVarL == null || abstractC1603i == null || !abstractC1603i.z0(jVarL, true, this.i.a0())) {
                    I(strM0, mL2, abstractC0773A8);
                    return;
                } else {
                    i(strM0, jVarL, c1596b, c1596b2);
                    return;
                }
            }
        }
        w(strM0, jVarL, abstractC1603i);
    }

    public final void B(java.lang.String str) {
        this.d.add(str);
    }

    public final void C(java.io.File file) {
        for (java.io.File parentFile = file.getParentFile(); parentFile != null && !parentFile.equals(this.a.I0()) && parentFile.delete(); parentFile = parentFile.getParentFile()) {
        }
    }

    public void F(boolean z) {
        this.l = z;
    }

    public void G(boolean z) {
        this.m = z;
    }

    public void H(e60.Y y) {
        if (y == null) {
            y = e60.J.b;
        }
        this.q = y;
    }

    public final void I(java.lang.String str, e60.M m, e60.AbstractC0773A abstractC0773A) throws java.io.IOException {
        if (e60.AbstractC0773A.j.equals(abstractC0773A)) {
            return;
        }
        this.b.put(str, new G50.g.a(this.i.w(t60.C1601g.a.CHECKOUT_OP), this.i.P(e60.C0805v.r0)));
        G50.j jVar = new G50.j(str, 0);
        jVar.N(m);
        jVar.I(abstractC0773A);
        this.h.k(jVar);
    }

    public final void a(t60.C1601g c1601g, e60.M m) throws java.io.IOException {
        if (m == null) {
            c1601g.b(new t60.C1597c());
        } else {
            c1601g.a(m);
        }
    }

    public boolean d() throws java.io.IOException {
        try {
            try {
                boolean zJ = j();
                try {
                    this.g.O();
                    return zJ;
                } finally {
                    if (this.p) {
                        java.util.HashSet hashSet = new java.util.HashSet(this.c);
                        hashSet.addAll(q().keySet());
                        hashSet.addAll(this.e);
                        I50.k kVar = new I50.k(hashSet, o());
                        if (!kVar.h()) {
                            this.a.o(kVar);
                        }
                    }
                }
            } catch (C50.C0221b e) {
                throw new java.io.IOException(e);
            }
        } catch (java.lang.Throwable th) {
            try {
                this.g.O();
                if (this.p) {
                    java.util.HashSet hashSet2 = new java.util.HashSet(this.c);
                    hashSet2.addAll(q().keySet());
                    hashSet2.addAll(this.e);
                    I50.k kVar2 = new I50.k(hashSet2, o());
                    if (!kVar2.h()) {
                        this.a.o(kVar2);
                    }
                }
                throw th;
            } finally {
                if (this.p) {
                    java.util.HashSet hashSet3 = new java.util.HashSet(this.c);
                    hashSet3.addAll(q().keySet());
                    hashSet3.addAll(this.e);
                    I50.k kVar3 = new I50.k(hashSet3, o());
                    if (!kVar3.h()) {
                        this.a.o(kVar3);
                    }
                }
            }
        }
    }

    public final void g(java.lang.String str, G50.j jVar) throws java.io.IOException {
        java.io.File file = new java.io.File(this.a.I0(), str);
        v60.C1758t.z(file, true);
        jVar.K(this.a.P().E(file));
    }

    public final void h() throws H50.C0243d {
        java.util.Iterator<java.lang.String> it = this.c.iterator();
        while (it.hasNext()) {
            java.lang.String next = it.next();
            java.io.File file = new java.io.File(this.a.I0(), next);
            if (!file.delete()) {
                throw new H50.C0243d(java.text.MessageFormat.format(P50.a.d().p0, next));
            }
            C(file);
        }
    }

    public final void i(java.lang.String str, G50.j jVar, t60.AbstractC1595a abstractC1595a, t60.AbstractC1595a abstractC1595a2) {
        this.c.add(str);
        if (jVar != null) {
            G50.j jVar2 = new G50.j(jVar.p(), 1);
            jVar2.c(jVar, true);
            this.h.k(jVar2);
        }
        if (abstractC1595a != null && !e60.AbstractC0773A.j.equals(abstractC1595a.k())) {
            G50.j jVar3 = new G50.j(abstractC1595a.q(), 2);
            jVar3.I(abstractC1595a.k());
            jVar3.N(abstractC1595a.l());
            this.h.k(jVar3);
        }
        if (abstractC1595a2 == null || e60.AbstractC0773A.j.equals(abstractC1595a2.k())) {
            return;
        }
        G50.j jVar4 = new G50.j(abstractC1595a2.q(), 3);
        jVar4.I(abstractC1595a2.k());
        jVar4.N(abstractC1595a2.l());
        this.h.k(jVar4);
    }

    public final boolean j() throws java.io.IOException, C50.C0221b {
        java.util.Map.Entry<java.lang.String, G50.g.a> next;
        java.lang.Exception e;
        this.n.clear();
        java.lang.Throwable th = null;
        try {
            e60.V vG = this.a.l0().g();
            try {
                if (this.j != null) {
                    x();
                } else {
                    y();
                }
                if (!this.c.isEmpty()) {
                    if (this.l) {
                        throw new H50.C0243d((java.lang.String[]) this.c.toArray(new java.lang.String[0]));
                    }
                    h();
                }
                this.h.e();
                this.q.b(P50.a.d().j1, this.d.size() + this.b.size() + this.c.size());
                this.p = true;
                v60.B b = new v60.B();
                int size = this.d.size() - 1;
                java.io.File file = null;
                java.lang.String str = null;
                while (size >= 0) {
                    java.lang.String str2 = this.d.get(size);
                    java.io.File file2 = new java.io.File(this.a.I0(), str2);
                    if (file2.delete() || !this.a.P().o(file2)) {
                        if (str != null && !v(str2, str)) {
                            C(new java.io.File(this.a.I0(), str));
                        }
                        str = str2;
                    } else if (!this.a.P().y(file2)) {
                        b.a(size);
                        this.n.add(str2);
                    }
                    this.q.update(1);
                    if (this.q.isCancelled()) {
                        throw new C50.C0221b(java.text.MessageFormat.format(P50.a.d().x8, P50.a.d().j1));
                    }
                    size--;
                    file = file2;
                }
                if (file != null) {
                    C(file);
                }
                this.d = l(this.d, b);
                java.util.Iterator<java.util.Map.Entry<java.lang.String, G50.g.a>> it = this.b.entrySet().iterator();
                while (it.hasNext()) {
                    try {
                        next = it.next();
                        try {
                            java.lang.String key = next.getKey();
                            G50.g.a value = next.getValue();
                            G50.j jVarQ = this.g.q(key);
                            if (e60.AbstractC0773A.n.d(jVarQ.q())) {
                                g(key, jVarQ);
                            } else {
                                f(this.a, jVarQ, vG, false, value);
                            }
                            this.q.update(1);
                            if (this.q.isCancelled()) {
                                throw new C50.C0221b(java.text.MessageFormat.format(P50.a.d().x8, P50.a.d().j1));
                            }
                        } catch (java.lang.Exception e2) {
                            e = e2;
                            if (next != null) {
                                it.remove();
                            }
                            while (it.hasNext()) {
                                it.next();
                                it.remove();
                            }
                            throw e;
                        }
                    } catch (java.lang.Exception e3) {
                        next = null;
                        e = e3;
                    }
                }
                java.util.Iterator<java.lang.String> it2 = this.c.iterator();
                while (it2.hasNext()) {
                    java.lang.String next2 = it2.next();
                    int iK = this.g.k(next2);
                    if (iK >= 0) {
                        while (true) {
                            if (iK < this.g.r()) {
                                G50.j jVarP = this.g.p(iK);
                                if (!jVarP.p().equals(next2)) {
                                    break;
                                }
                                if (jVarP.s() == 3) {
                                    f(this.a, jVarP, vG, false, null);
                                    break;
                                }
                                iK++;
                            } else {
                                break;
                            }
                        }
                    }
                    this.q.update(1);
                    if (this.q.isCancelled()) {
                        throw new C50.C0221b(java.text.MessageFormat.format(P50.a.d().x8, P50.a.d().j1));
                    }
                }
                this.q.c();
                if (!this.h.b()) {
                    throw new H50.C0255p();
                }
                if (vG != null) {
                    vG.close();
                }
                return this.n.isEmpty();
            } catch (java.lang.Throwable th2) {
                if (vG != null) {
                    vG.close();
                }
                throw th2;
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null == th3) {
                throw null;
            }
            th.addSuppressed(th3);
            throw null;
        }
    }

    public final boolean k(e60.M m, e60.AbstractC0773A abstractC0773A, e60.M m2, e60.AbstractC0773A abstractC0773A2) {
        if (abstractC0773A.equals(abstractC0773A2)) {
            return m != null ? m.w(m2) : m2 == null;
        }
        return false;
    }

    public java.util.List<java.lang.String> m() {
        return this.c;
    }

    public java.util.List<java.lang.String> o() {
        return this.d;
    }

    public java.util.List<java.lang.String> p() {
        return this.n;
    }

    public java.util.Map<java.lang.String, G50.g.a> q() {
        return this.b;
    }

    public final boolean s(java.lang.String str, e60.M m) throws java.io.IOException {
        t60.AbstractC1595a abstractC1595aV0;
        t60.AbstractC1595a abstractC1595aV02;
        try {
            t60.C1600f c1600f = new t60.C1600f(this.a);
            try {
                c1600f.b(new G50.k(this.g));
                c1600f.a(m);
                c1600f.f2(true);
                c1600f.Q1(u60.h.g(str));
                do {
                    if (!c1600f.k1()) {
                        c1600f.close();
                        return false;
                    }
                    abstractC1595aV0 = c1600f.v0(0, G50.k.class);
                    abstractC1595aV02 = c1600f.v0(1, t60.AbstractC1595a.class);
                    if (abstractC1595aV0 != null && abstractC1595aV02 != null) {
                        if (abstractC1595aV0.r() != abstractC1595aV02.r()) {
                            c1600f.close();
                            return true;
                        }
                    }
                    return true;
                } while (abstractC1595aV0.l().w(abstractC1595aV02.l()));
                c1600f.close();
                return true;
            } finally {
                c1600f.close();
            }
        } finally {
        }
    }

    public final boolean t(java.lang.String str) throws java.io.IOException {
        G50.k kVar;
        t60.AbstractC1603i abstractC1603i;
        try {
            t60.C1601g c1600f = new t60.C1600f(this.a);
            try {
                int iB = c1600f.b(new G50.k(this.g));
                t60.C1598d c1598d = new t60.C1598d(this.a);
                c1600f.b(c1598d);
                c1598d.I0(c1600f, iB);
                c1600f.f2(true);
                c1600f.Q1(u60.h.g(str));
                do {
                    if (!c1600f.k1()) {
                        c1600f.close();
                        return false;
                    }
                    kVar = (G50.k) c1600f.v0(0, G50.k.class);
                    abstractC1603i = (t60.AbstractC1603i) c1600f.v0(1, t60.AbstractC1603i.class);
                    if (kVar != null && abstractC1603i != null) {
                    }
                    return true;
                } while (!abstractC1603i.z0(kVar.L(), true, this.i.a0()));
                c1600f.close();
                return true;
            } finally {
                c1600f.close();
            }
        } finally {
        }
    }

    public final boolean u(java.lang.String str, e60.M m, e60.AbstractC0773A abstractC0773A, e60.M m2, e60.AbstractC0773A abstractC0773A2, e60.M m3) throws java.io.IOException {
        if (abstractC0773A != abstractC0773A2) {
            return true;
        }
        return (e60.AbstractC0773A.j.equals(abstractC0773A) && (m == null || e60.M.P0().w(m))) ? s(str, m3) : !k(m, abstractC0773A, m2, abstractC0773A2);
    }

    public final void w(java.lang.String str, G50.j jVar, t60.AbstractC1603i abstractC1603i) throws java.io.IOException {
        if (jVar != null && !e60.AbstractC0773A.j.equals(jVar.j())) {
            this.h.k(jVar);
        }
        if (this.m) {
            if (abstractC1603i == null || abstractC1603i.z0(jVar, true, this.i.a0())) {
                this.e.add(str);
                f(this.a, jVar, this.i.a0(), false, new G50.g.a(this.i.w(t60.C1601g.a.CHECKOUT_OP), this.i.P(e60.C0805v.r0)));
            }
        }
    }

    public void x() throws G50.n, java.io.IOException {
        this.d.clear();
        this.b.clear();
        this.c.clear();
        this.i = new t60.C1600f(this.a);
        this.h = this.g.c();
        a(this.i, this.j);
        a(this.i, this.f);
        int iB = this.i.b(new G50.e(this.h));
        this.i.b(this.k);
        this.k.I0(this.i, iB);
        while (this.i.k1()) {
            A((t60.C1596b) this.i.v0(0, t60.C1596b.class), (t60.C1596b) this.i.v0(1, t60.C1596b.class), (G50.e) this.i.v0(2, G50.e.class), (t60.AbstractC1603i) this.i.v0(3, t60.AbstractC1603i.class));
            if (this.i.e1()) {
                this.i.c();
            }
        }
    }

    public void y() throws G50.n, java.io.IOException {
        this.d.clear();
        this.b.clear();
        this.c.clear();
        this.h = this.g.c();
        t60.C1600f c1600f = new t60.C1600f(this.a);
        this.i = c1600f;
        a(c1600f, this.f);
        int iB = this.i.b(new G50.e(this.h));
        this.i.b(this.k);
        this.k.I0(this.i, iB);
        while (this.i.k1()) {
            z((t60.C1596b) this.i.v0(0, t60.C1596b.class), (G50.e) this.i.v0(1, G50.e.class), (t60.AbstractC1603i) this.i.v0(2, t60.AbstractC1603i.class));
            if (this.i.e1()) {
                this.i.c();
            }
        }
        this.c.removeAll(this.d);
    }

    public void z(t60.C1596b c1596b, G50.e eVar, t60.AbstractC1603i abstractC1603i) throws G50.n, java.io.IOException {
        if (c1596b == null) {
            if (abstractC1603i != null) {
                if (this.i.w2()) {
                    this.c.add(this.i.m0());
                    return;
                } else {
                    if (eVar != null) {
                        B(eVar.q());
                        this.c.remove(eVar.q());
                        return;
                    }
                    return;
                }
            }
            return;
        }
        b(c1596b);
        if (eVar == null) {
            if (abstractC1603i == null || e60.AbstractC0773A.j.equals(abstractC1603i.k()) || abstractC1603i.v0()) {
                I(c1596b.q(), c1596b.l(), c1596b.k());
                return;
            } else if (this.l) {
                this.c.add(this.i.m0());
                return;
            } else {
                I(c1596b.q(), c1596b.l(), c1596b.k());
                return;
            }
        }
        if (abstractC1603i == null || !c1596b.y(eVar)) {
            I(c1596b.q(), c1596b.l(), c1596b.k());
            return;
        }
        if (eVar.L() == null) {
            w(eVar.q(), eVar.L(), abstractC1603i);
            return;
        }
        if (abstractC1603i.z0(eVar.L(), true, this.i.a0()) || eVar.L().s() != 0) {
            I(c1596b.q(), c1596b.l(), c1596b.k());
            return;
        }
        G50.j jVarL = eVar.L();
        java.time.Instant instantL = jVarL.l();
        if (instantL == null || instantL.equals(java.time.Instant.EPOCH)) {
            jVarL.K(abstractC1603i.c0());
        }
        w(eVar.q(), jVarL, abstractC1603i);
    }

    public g(e60.n0 n0Var, e60.M m, G50.d dVar, e60.M m2) throws java.io.IOException {
        this(n0Var, m, dVar, m2, new t60.C1598d(n0Var));
    }

    public g(e60.n0 n0Var, G50.d dVar, e60.M m, t60.AbstractC1603i abstractC1603i) throws java.io.IOException {
        this(n0Var, null, dVar, m, abstractC1603i);
    }

    public g(e60.n0 n0Var, G50.d dVar, e60.M m) throws java.io.IOException {
        this(n0Var, null, dVar, m, new t60.C1598d(n0Var));
    }
}
