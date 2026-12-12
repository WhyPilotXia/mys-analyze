package q60;

/* renamed from: q60.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1462d implements java.lang.AutoCloseable {
    public final e60.n0 a;
    public final t60.C1601g b;
    public e60.u0 c;
    public t60.AbstractC1595a d;
    public e60.r e;
    public java.lang.String f;
    public java.util.Map<java.lang.String, java.lang.String> g;
    public e60.p0 h;

    /* renamed from: q60.d$a */
    public enum a {
        ALL,
        DIRTY,
        UNTRACKED,
        NONE;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static q60.C1462d.a[] valuesCustom() {
            q60.C1462d.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            q60.C1462d.a[] aVarArr = new q60.C1462d.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public C1462d(e60.n0 n0Var) throws java.io.IOException {
        this.a = n0Var;
        this.c = n0Var.z();
        t60.C1601g c1601g = new t60.C1601g(n0Var);
        this.b = c1601g;
        c1601g.f2(true);
    }

    public static java.io.File X(e60.n0 n0Var, java.lang.String str) {
        return new java.io.File(n0Var.I0(), str);
    }

    public static boolean a(e60.n0 n0Var) throws java.io.IOException {
        if (n0Var.W0()) {
            return false;
        }
        return new java.io.File(n0Var.I0(), e60.C0805v.u0).exists();
    }

    public static java.lang.String a0(e60.n0 n0Var, java.lang.String str) throws java.io.IOException {
        java.lang.String strG;
        if (!str.startsWith("./") && !str.startsWith(org.eclipse.jgit.transport.m2.a)) {
            return str;
        }
        e60.InterfaceC0783b0 interfaceC0783b0G = n0Var.g("HEAD");
        if (interfaceC0783b0G != null) {
            if (interfaceC0783b0G.i()) {
                interfaceC0783b0G = interfaceC0783b0G.g();
            }
            strG = n0Var.z().G(e60.C0802s.b, e60.n0.I2(interfaceC0783b0G.getName()), "remote");
        } else {
            strG = null;
        }
        if (strG == null) {
            strG = e60.C0805v.j0;
        }
        java.lang.String strG2 = n0Var.z().G("remote", strG, "url");
        if (strG2 == null) {
            strG2 = n0Var.I0().getAbsolutePath();
            if ('\\' == java.io.File.separatorChar) {
                strG2 = strG2.replace('\\', '/');
            }
        }
        if (strG2.charAt(strG2.length() - 1) == '/') {
            strG2 = strG2.substring(0, strG2.length() - 1);
        }
        char c = '/';
        while (str.length() > 0) {
            if (!str.startsWith("./")) {
                if (!str.startsWith(org.eclipse.jgit.transport.m2.a)) {
                    break;
                }
                int iLastIndexOf = strG2.lastIndexOf(47);
                if (iLastIndexOf < 1) {
                    c = f40.C0860a.d;
                    iLastIndexOf = strG2.lastIndexOf(58);
                }
                if (iLastIndexOf < 1) {
                    throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Ib, strG2));
                }
                strG2 = strG2.substring(0, iLastIndexOf);
                str = str.substring(3);
            } else {
                str = str.substring(2);
            }
        }
        return java.lang.String.valueOf(strG2) + c + str;
    }

    public static q60.C1462d b(e60.n0 n0Var) throws java.io.IOException {
        q60.C1462d c1462d = new q60.C1462d(n0Var);
        try {
            c1462d.e1(new G50.k(n0Var.f2()));
            return c1462d;
        } catch (java.io.IOException e) {
            c1462d.close();
            throw e;
        }
    }

    public static q60.C1462d c(e60.n0 n0Var, e60.AbstractC0782b abstractC0782b, java.lang.String str) throws java.io.IOException {
        q60.C1462d c1462d = new q60.C1462d(n0Var);
        try {
            c1462d.c1(abstractC0782b);
            u60.h hVarG = u60.h.g(str);
            c1462d.R0(hVarG);
            c1462d.W0(abstractC0782b);
            while (c1462d.F0()) {
                if (hVarG.i(c1462d.b)) {
                    return c1462d;
                }
            }
            c1462d.close();
            return null;
        } catch (java.io.IOException e) {
            c1462d.close();
            throw e;
        }
    }

    public static q60.C1462d d(e60.n0 n0Var, t60.AbstractC1595a abstractC1595a, java.lang.String str) throws java.io.IOException {
        q60.C1462d c1462d = new q60.C1462d(n0Var);
        try {
            c1462d.e1(abstractC1595a);
            u60.h hVarG = u60.h.g(str);
            c1462d.R0(hVarG);
            c1462d.a1(abstractC1595a);
            while (c1462d.F0()) {
                if (hVarG.i(c1462d.b)) {
                    return c1462d;
                }
            }
            c1462d.close();
            return null;
        } catch (java.io.IOException e) {
            c1462d.close();
            throw e;
        }
    }

    public static e60.n0 k0(e60.n0 n0Var, java.lang.String str) throws java.io.IOException {
        return m0(n0Var.I0(), str, n0Var.P());
    }

    public static e60.n0 l0(java.io.File file, java.lang.String str) throws java.io.IOException {
        return m0(file, str, v60.AbstractC1745f.f);
    }

    public static e60.n0 m0(java.io.File file, java.lang.String str, v60.AbstractC1745f abstractC1745f) throws java.io.IOException {
        return o0(file, str, abstractC1745f, new e60.o0());
    }

    public static e60.n0 o0(java.io.File file, java.lang.String str, v60.AbstractC1745f abstractC1745f, e60.C0790f<?, ? extends e60.n0> c0790f) throws java.io.IOException {
        java.io.File file2 = new java.io.File(file, str);
        if (!file2.isDirectory()) {
            return null;
        }
        try {
            return c0790f.F(true).C(abstractC1745f).H(file2).g();
        } catch (H50.H unused) {
            return null;
        }
    }

    public java.lang.String B() throws H50.C0246g, java.io.IOException {
        p0();
        return this.e.G(e60.C0802s.j, s(), e60.C0802s.o0);
    }

    public boolean F0() throws java.io.IOException {
        while (this.b.k1()) {
            if (e60.AbstractC0773A.n == this.b.z(0)) {
                this.f = this.b.m0();
                return true;
            }
        }
        this.f = null;
        return false;
    }

    public q60.C1462d I0() {
        this.c = this.a.z();
        this.e = null;
        this.g = null;
        this.b.E1();
        return this;
    }

    public void M0(e60.p0 p0Var) {
        this.h = p0Var;
    }

    public java.lang.String P() throws H50.C0246g, java.io.IOException {
        p0();
        return this.e.G(e60.C0802s.j, s(), "url");
    }

    public e60.M Q() {
        return this.b.V(0);
    }

    public java.lang.String R() throws H50.C0246g, java.io.IOException {
        java.lang.String strP = P();
        if (strP != null) {
            return a0(this.a, strP);
        }
        return null;
    }

    public q60.C1462d R0(u60.l lVar) {
        this.b.Q1(lVar);
        return this;
    }

    public q60.C1462d U0(e60.r rVar) {
        this.e = rVar;
        w0();
        return this;
    }

    public e60.n0 V() throws java.io.IOException {
        return o0(this.a.I0(), this.f, this.a.P(), e());
    }

    public q60.C1462d W0(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        t60.C1596b c1596b = new t60.C1596b();
        c1596b.V(this.b.a0(), abstractC0782b);
        this.d = c1596b;
        this.e = null;
        this.g = null;
        return this;
    }

    public q60.C1462d a1(t60.AbstractC1595a abstractC1595a) {
        this.d = abstractC1595a;
        this.e = null;
        this.g = null;
        return this;
    }

    public q60.C1462d c1(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        this.b.a(abstractC0782b);
        return this;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.b.close();
    }

    public final e60.C0790f<?, ? extends e60.n0> e() {
        e60.p0 p0Var = this.h;
        return p0Var != null ? p0Var.get() : new e60.o0();
    }

    public q60.C1462d e1(t60.AbstractC1595a abstractC1595a) throws H50.C0247h {
        this.b.b(abstractC1595a);
        return this;
    }

    public java.lang.String f() throws H50.C0246g, java.io.IOException {
        return this.c.G(e60.C0802s.j, s(), e60.C0802s.o0);
    }

    public java.lang.String g() throws H50.C0246g, java.io.IOException {
        return this.c.G(e60.C0802s.j, s(), "url");
    }

    public java.lang.String getPath() {
        return this.f;
    }

    public java.io.File j() {
        return X(this.a, this.f);
    }

    public e60.M o() throws java.io.IOException {
        java.lang.Throwable th = null;
        try {
            e60.n0 n0VarV = V();
            if (n0VarV == null) {
                if (n0VarV != null) {
                }
                return null;
            }
            try {
                return n0VarV.A2("HEAD");
            } finally {
                n0VarV.close();
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null == th2) {
                throw null;
            }
            th.addSuppressed(th2);
            throw null;
        }
    }

    public final void p0() throws H50.C0246g, java.io.IOException {
        if (this.e == null) {
            v0();
        }
    }

    public java.lang.String r() throws java.io.IOException {
        java.lang.Throwable th = null;
        try {
            e60.n0 n0VarV = V();
            if (n0VarV == null) {
                if (n0VarV != null) {
                }
                return null;
            }
            try {
                e60.InterfaceC0783b0 interfaceC0783b0G = n0VarV.g("HEAD");
                return interfaceC0783b0G != null ? interfaceC0783b0G.g().getName() : null;
            } finally {
                n0VarV.close();
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null == th2) {
                throw null;
            }
            th.addSuppressed(th2);
            throw null;
        }
    }

    public java.lang.String s() throws H50.C0246g, java.io.IOException {
        p0();
        return w(this.f);
    }

    public q60.C1462d v0() throws H50.C0246g, java.io.IOException {
        if (this.d == null) {
            o60.C1253a c1253a = new o60.C1253a(new java.io.File(this.a.I0(), e60.C0805v.u0), this.a.P());
            c1253a.i0();
            this.e = c1253a;
            w0();
        } else {
            java.lang.Throwable th = null;
            try {
                t60.C1601g c1601g = new t60.C1601g(this.a);
                try {
                    c1601g.b(this.d);
                    int i = 0;
                    while (!this.d.j()) {
                        this.d.b(1);
                        i++;
                    }
                    try {
                        c1601g.f2(false);
                        u60.h hVarG = u60.h.g(e60.C0805v.u0);
                        c1601g.Q1(hVarG);
                        while (c1601g.k1()) {
                            if (hVarG.i(c1601g)) {
                                this.e = new e60.C0796l(null, this.a, c1601g.V(0));
                                w0();
                                if (i > 0) {
                                    this.d.C(i);
                                }
                                return this;
                            }
                        }
                        this.e = new e60.r();
                        this.g = null;
                    } finally {
                        if (i > 0) {
                            this.d.C(i);
                        }
                    }
                } finally {
                    c1601g.close();
                }
            } catch (java.lang.Throwable th2) {
                if (0 == 0) {
                    throw th2;
                }
                if (null == th2) {
                    throw null;
                }
                th.addSuppressed(th2);
                throw null;
            }
        }
        return this;
    }

    public final java.lang.String w(java.lang.String str) {
        java.util.Map<java.lang.String, java.lang.String> map = this.g;
        java.lang.String str2 = map != null ? map.get(str) : null;
        return str2 != null ? str2 : str;
    }

    public final void w0() {
        this.g = null;
        if (this.e != null) {
            java.util.HashMap map = new java.util.HashMap();
            for (java.lang.String str : this.e.I(e60.C0802s.j)) {
                map.put(this.e.G(e60.C0802s.j, str, "path"), str);
            }
            this.g = map;
        }
    }

    public q60.C1462d.a x() throws H50.C0246g, java.io.IOException {
        q60.C1462d.a aVar = (q60.C1462d.a) this.c.r(q60.C1462d.a.valuesCustom(), e60.C0802s.j, s(), e60.C0802s.p0, null);
        if (aVar != null) {
            return aVar;
        }
        p0();
        return (q60.C1462d.a) this.e.r(q60.C1462d.a.valuesCustom(), e60.C0802s.j, s(), e60.C0802s.p0, q60.C1462d.a.NONE);
    }

    public java.lang.String z() throws H50.C0246g, java.io.IOException {
        p0();
        return this.e.G(e60.C0802s.j, s(), "path");
    }
}
