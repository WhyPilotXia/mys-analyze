package t60;

/* renamed from: t60.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1601g implements java.lang.AutoCloseable, D50.f {
    public static final t60.AbstractC1595a[] s = new t60.AbstractC1595a[0];
    public t60.C1601g.a a;
    public java.util.Map<java.lang.String, java.lang.String> b;
    public final e60.V c;
    public final boolean d;
    public final e60.I e;
    public u60.l f;
    public t60.AbstractC1595a[] g;
    public boolean h;
    public boolean i;
    public int j;
    public boolean k;
    public boolean l;
    public D50.e m;
    public t60.AbstractC1595a n;
    public D50.b o;
    public D50.c p;
    public e60.r q;
    public java.util.Set<java.lang.String> r;

    /* renamed from: t60.g$a */
    public enum a {
        CHECKOUT_OP,
        CHECKIN_OP;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static t60.C1601g.a[] valuesCustom() {
            t60.C1601g.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            t60.C1601g.a[] aVarArr = new t60.C1601g.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public C1601g(e60.n0 n0Var) {
        this(n0Var, n0Var.m1(), true);
    }

    public static t60.C1601g e(e60.V v, java.lang.String str, e60.AbstractC0782b... abstractC0782bArr) throws java.io.IOException {
        return f(null, v, str, abstractC0782bArr);
    }

    public static t60.C1601g f(@A50.b e60.n0 n0Var, e60.V v, java.lang.String str, e60.AbstractC0782b... abstractC0782bArr) throws java.io.IOException {
        t60.C1601g c1601g = new t60.C1601g(n0Var, v);
        u60.h hVarG = u60.h.g(str);
        c1601g.Q1(hVarG);
        c1601g.H1(abstractC0782bArr);
        c1601g.f2(false);
        while (c1601g.k1()) {
            if (hVarG.i(c1601g)) {
                return c1601g;
            }
            if (c1601g.e1()) {
                c1601g.c();
            }
        }
        return null;
    }

    public static t60.C1601g g(e60.n0 n0Var, java.lang.String str, m60.N n) throws java.io.IOException {
        return j(n0Var, str, n);
    }

    /* JADX WARN: Finally extract failed */
    public static t60.C1601g j(e60.n0 n0Var, java.lang.String str, e60.AbstractC0782b... abstractC0782bArr) throws java.io.IOException {
        try {
            e60.V vM1 = n0Var.m1();
            try {
                t60.C1601g c1601gF = f(n0Var, vM1, str, abstractC0782bArr);
                if (vM1 != null) {
                    vM1.close();
                }
                return c1601gF;
            } catch (java.lang.Throwable th) {
                if (vM1 != null) {
                    vM1.close();
                }
                throw th;
            }
        } finally {
        }
    }

    public static java.lang.String u1(t60.AbstractC1595a abstractC1595a) {
        return v60.O.g(java.nio.charset.StandardCharsets.UTF_8, abstractC1595a.f, 0, abstractC1595a.h);
    }

    public static java.lang.String w1(byte[] bArr, int i, int i2) {
        return v60.O.g(java.nio.charset.StandardCharsets.UTF_8, bArr, i, i2);
    }

    public u60.l B() {
        return this.f;
    }

    public void B1() throws H50.C0247h {
        t60.AbstractC1595a abstractC1595a = this.n;
        for (t60.AbstractC1595a abstractC1595a2 : this.g) {
            if (abstractC1595a2.b == abstractC1595a) {
                abstractC1595a2.C(1);
                abstractC1595a2.b = null;
            }
        }
    }

    public void E1() {
        this.o = null;
        this.p = null;
        this.g = s;
        this.k = false;
        this.j = 0;
    }

    public int F0() {
        return this.g.length;
    }

    public void F1(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        t60.AbstractC1595a[] abstractC1595aArr = this.g;
        if (abstractC1595aArr.length == 1) {
            t60.AbstractC1595a abstractC1595a = abstractC1595aArr[0];
            while (true) {
                t60.AbstractC1595a abstractC1595a2 = abstractC1595a.a;
                if (abstractC1595a2 == null) {
                    break;
                } else {
                    abstractC1595a = abstractC1595a2;
                }
            }
            if (abstractC1595a instanceof t60.C1596b) {
                abstractC1595a.b = null;
                abstractC1595a.d = 0;
                ((t60.C1596b) abstractC1595a).V(this.c, abstractC0782b);
                this.g[0] = abstractC1595a;
            } else {
                this.g[0] = m1(abstractC0782b);
            }
        } else {
            this.g = new t60.AbstractC1595a[]{m1(abstractC0782b)};
        }
        this.k = false;
        this.j = 0;
        this.o = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void H1(e60.AbstractC0782b... abstractC0782bArr) throws java.io.IOException {
        t60.AbstractC1595a[] abstractC1595aArr = this.g;
        int length = abstractC1595aArr.length;
        int length2 = abstractC0782bArr.length;
        if (length2 != length) {
            abstractC1595aArr = new t60.AbstractC1595a[length2];
        }
        for (int i = 0; i < length2; i++) {
            if (i < length) {
                t60.AbstractC1595a abstractC1595a = this.g[i];
                while (true) {
                    t60.AbstractC1595a abstractC1595a2 = abstractC1595a.a;
                    if (abstractC1595a2 == null) {
                        break;
                    } else {
                        abstractC1595a = abstractC1595a2;
                    }
                }
                if ((abstractC1595a instanceof t60.C1596b) && abstractC1595a.g == 0) {
                    abstractC1595a.b = null;
                    abstractC1595a.d = 0;
                    ((t60.C1596b) abstractC1595a).V(this.c, abstractC0782bArr[i]);
                    abstractC1595aArr[i] = abstractC1595a;
                } else {
                    abstractC1595aArr[i] = m1(abstractC0782bArr[i]);
                }
            }
        }
        this.g = abstractC1595aArr;
        this.k = false;
        this.j = 0;
        this.o = null;
    }

    public boolean I0(int i, int i2) {
        t60.AbstractC1595a abstractC1595a = this.n;
        t60.AbstractC1595a[] abstractC1595aArr = this.g;
        t60.AbstractC1595a abstractC1595a2 = abstractC1595aArr[i];
        t60.AbstractC1595a abstractC1595a3 = abstractC1595aArr[i2];
        if (abstractC1595a2.b != abstractC1595a && abstractC1595a3.b != abstractC1595a) {
            return true;
        }
        if (abstractC1595a2.w() && abstractC1595a3.w() && abstractC1595a2.b == abstractC1595a && abstractC1595a3.b == abstractC1595a) {
            return abstractC1595a2.y(abstractC1595a3);
        }
        return false;
    }

    public int M0(byte[] bArr, int i) {
        t60.AbstractC1595a abstractC1595a = this.n;
        byte[] bArr2 = abstractC1595a.f;
        int i2 = abstractC1595a.h;
        int i3 = 0;
        while (i3 < i2 && i3 < i) {
            if ((bArr2[i3] & v60.C1740a.b) - (bArr[i3] & v60.C1740a.b) != 0) {
                return 1;
            }
            i3++;
        }
        if (i3 < i2) {
            return bArr2[i3] == 47 ? 0 : 1;
        }
        if (i3 < i) {
            return (bArr[i3] == 47 && e60.AbstractC0773A.j.d(abstractC1595a.e)) ? -1 : 1;
        }
        return 0;
    }

    public void O1(D50.e eVar) {
        this.m = eVar;
    }

    public java.lang.String P(java.lang.String str) throws java.io.IOException {
        java.lang.String strD;
        java.lang.String strQ;
        D50.a aVarC = o().c("filter");
        if (aVarC == null || (strD = aVarC.d()) == null || (strQ = Q(strD, str)) == null) {
            return null;
        }
        return strQ.replaceAll("%f", java.util.regex.Matcher.quoteReplacement(v60.L.c.c(m0())));
    }

    public final java.lang.String Q(java.lang.String str, java.lang.String str2) {
        java.lang.String str3 = java.lang.String.valueOf(str) + "." + str2;
        java.lang.String str4 = this.b.get(str3);
        if (str4 != null) {
            return str4;
        }
        java.lang.String strG = this.q.G("filter", str, str2);
        if (this.q.o("filter", str, e60.C0802s.P0, false)) {
            java.lang.String str5 = e60.C0805v.s0 + str + '/' + str2;
            java.util.Set<java.lang.String> set = this.r;
            if (set != null && set.contains(str5)) {
                strG = str5;
            }
        }
        if (strG != null) {
            this.b.put(str3, strG);
        }
        return strG;
    }

    public void Q1(u60.l lVar) {
        if (lVar == null) {
            lVar = u60.l.a;
        }
        this.f = lVar;
    }

    public java.lang.String R() {
        t60.AbstractC1595a abstractC1595a = this.n;
        return v60.O.g(java.nio.charset.StandardCharsets.UTF_8, abstractC1595a.f, abstractC1595a.g, abstractC1595a.h);
    }

    public int R0(byte[] bArr, int i) {
        t60.AbstractC1595a abstractC1595a = this.n;
        byte[] bArr2 = abstractC1595a.f;
        int i2 = abstractC1595a.h;
        int i3 = 0;
        while (i3 < i2 && i3 < i) {
            int i4 = (bArr2[i3] & v60.C1740a.b) - (bArr[i3] & v60.C1740a.b);
            if (i4 != 0) {
                return i4;
            }
            i3++;
        }
        if (i3 < i2) {
            return bArr2[i3] == 47 ? 0 : -1;
        }
        if (i3 < i) {
            return (bArr[i3] == 47 && e60.AbstractC0773A.j.d(abstractC1595a.e)) ? 0 : -1;
        }
        return 0;
    }

    public boolean U0(byte[] bArr, int i) {
        t60.AbstractC1595a abstractC1595a = this.n;
        byte[] bArr2 = abstractC1595a.f;
        int i2 = abstractC1595a.h;
        for (int i3 = 1; i3 <= i; i3++) {
            if (i3 > i2 || bArr2[i2 - i3] != bArr[i - i3]) {
                return false;
            }
        }
        return true;
    }

    public e60.M V(int i) {
        t60.AbstractC1595a abstractC1595a = this.g[i];
        return abstractC1595a.b == this.n ? abstractC1595a.l() : e60.M.P0();
    }

    public boolean W0() {
        return this.l && e1();
    }

    public void X(e60.I i, int i2) {
        t60.AbstractC1595a abstractC1595a = this.g[i2];
        if (abstractC1595a.b == this.n) {
            abstractC1595a.m(i);
        } else {
            i.l0();
        }
    }

    public void Y1(t60.C1601g.a aVar) {
        this.a = aVar;
    }

    public int a(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        return b(m1(abstractC0782b));
    }

    public e60.V a0() {
        return this.c;
    }

    public boolean a1() {
        return this.i;
    }

    public int b(t60.AbstractC1595a abstractC1595a) {
        t60.AbstractC1595a[] abstractC1595aArr = this.g;
        int length = abstractC1595aArr.length;
        t60.AbstractC1595a[] abstractC1595aArr2 = new t60.AbstractC1595a[length + 1];
        java.lang.System.arraycopy(abstractC1595aArr, 0, abstractC1595aArr2, 0, length);
        abstractC1595aArr2[length] = abstractC1595a;
        abstractC1595a.b = null;
        abstractC1595a.d = 0;
        this.g = abstractC1595aArr2;
        return length;
    }

    public void b2(boolean z) {
        this.i = z;
    }

    public void c() throws java.io.IOException {
        this.o = null;
        t60.AbstractC1595a abstractC1595a = this.n;
        t60.AbstractC1595a[] abstractC1595aArr = new t60.AbstractC1595a[this.g.length];
        int i = 0;
        while (true) {
            t60.AbstractC1595a[] abstractC1595aArr2 = this.g;
            if (i >= abstractC1595aArr2.length) {
                this.j++;
                this.k = false;
                java.lang.System.arraycopy(abstractC1595aArr, 0, abstractC1595aArr2, 0, abstractC1595aArr2.length);
                return;
            } else {
                t60.AbstractC1595a abstractC1595a2 = abstractC1595aArr2[i];
                abstractC1595aArr[i] = (abstractC1595a2.b == abstractC1595a && !abstractC1595a2.g() && (e60.AbstractC0773A.j.d(abstractC1595a2.e) || (e60.AbstractC0773A.n.d(abstractC1595a2.e) && abstractC1595a2.A()))) ? abstractC1595a2.e(this.c, this.e) : abstractC1595a2.c();
                i++;
            }
        }
    }

    public boolean c1() {
        return this.h;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.d) {
            this.c.close();
        }
    }

    public void d() {
        t60.AbstractC1595a[] abstractC1595aArr;
        this.j--;
        int i = 0;
        while (true) {
            abstractC1595aArr = this.g;
            if (i >= abstractC1595aArr.length) {
                break;
            }
            abstractC1595aArr[i] = abstractC1595aArr[i].a;
            i++;
        }
        t60.AbstractC1595a abstractC1595a = null;
        for (t60.AbstractC1595a abstractC1595a2 : abstractC1595aArr) {
            if (abstractC1595a2.b == abstractC1595a2 && (abstractC1595a == null || abstractC1595a2.D(abstractC1595a) < 0)) {
                abstractC1595a = abstractC1595a2;
            }
        }
        this.n = abstractC1595a;
    }

    public boolean e1() {
        return e60.AbstractC0773A.j.d(this.n.e);
    }

    public void f2(boolean z) {
        this.h = z;
    }

    public t60.AbstractC1595a g1() throws H50.C0247h {
        int i = 0;
        t60.AbstractC1595a abstractC1595a = this.g[0];
        while (abstractC1595a.g()) {
            i++;
            t60.AbstractC1595a[] abstractC1595aArr = this.g;
            if (i >= abstractC1595aArr.length) {
                break;
            }
            abstractC1595a = abstractC1595aArr[i];
        }
        if (abstractC1595a.g()) {
            return abstractC1595a;
        }
        abstractC1595a.b = abstractC1595a;
        while (true) {
            i++;
            t60.AbstractC1595a[] abstractC1595aArr2 = this.g;
            if (i >= abstractC1595aArr2.length) {
                return abstractC1595a;
            }
            t60.AbstractC1595a abstractC1595a2 = abstractC1595aArr2[i];
            if (!abstractC1595a2.g()) {
                int iD = abstractC1595a2.D(abstractC1595a);
                if (iD < 0) {
                    abstractC1595a2.b = abstractC1595a2;
                    abstractC1595a = abstractC1595a2;
                } else if (iD == 0) {
                    abstractC1595a2.b = abstractC1595a;
                }
            }
        }
    }

    public void i2() throws H50.C0247h {
        t60.AbstractC1595a abstractC1595a = this.n;
        for (t60.AbstractC1595a abstractC1595a2 : this.g) {
            if (abstractC1595a2.b == abstractC1595a) {
                abstractC1595a2.J();
                abstractC1595a2.b = null;
            }
        }
    }

    public t60.C1601g.a k0() {
        return this.a;
    }

    public boolean k1() throws java.io.IOException {
        try {
            if (this.k) {
                this.k = false;
                this.l = false;
                B1();
            }
            while (true) {
                this.o = null;
                t60.AbstractC1595a abstractC1595aG1 = g1();
                if (!abstractC1595aG1.g()) {
                    this.n = abstractC1595aG1;
                    if (this.f.c(this) == 1) {
                        i2();
                    } else {
                        if (!this.h || !e60.AbstractC0773A.j.d(abstractC1595aG1.e)) {
                            break;
                        }
                        c();
                    }
                } else {
                    if (this.j <= 0) {
                        return false;
                    }
                    d();
                    if (this.i) {
                        this.k = true;
                        this.l = true;
                        return true;
                    }
                    B1();
                }
            }
            this.k = true;
            return true;
        } catch (H50.K unused) {
            k2();
            return false;
        }
    }

    public void k2() throws java.io.IOException {
        for (t60.AbstractC1595a abstractC1595a : this.g) {
            abstractC1595a.K();
        }
    }

    public int l0() {
        return this.n.h;
    }

    public java.lang.String m0() {
        return u1(this.n);
    }

    public final t60.C1596b m1(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        t60.C1596b c1596b = new t60.C1596b();
        c1596b.V(this.c, abstractC0782b);
        return c1596b;
    }

    @Override // D50.f
    public D50.b o() {
        D50.b bVar = this.o;
        if (bVar != null) {
            return bVar;
        }
        if (this.m == null) {
            throw new java.lang.IllegalStateException("The tree walk should have one AttributesNodeProvider set in order to compute the git attributes.");
        }
        try {
            if (this.p == null) {
                this.p = new D50.c(this);
            }
            D50.b bVarE = this.p.e();
            this.o = bVarE;
            return bVarE;
        } catch (java.io.IOException e) {
            throw new C50.p("Error while parsing attributes", e);
        }
    }

    public int o0(int i) {
        t60.AbstractC1595a abstractC1595a = this.g[i];
        if (abstractC1595a.b == this.n) {
            return abstractC1595a.e;
        }
        return 0;
    }

    public byte[] p0() {
        t60.AbstractC1595a abstractC1595a = this.n;
        int i = abstractC1595a.h;
        byte[] bArr = new byte[i];
        java.lang.System.arraycopy(abstractC1595a.f, 0, bArr, 0, i);
        return bArr;
    }

    public D50.e r() {
        return this.m;
    }

    public int s() {
        return this.j;
    }

    public <T extends t60.AbstractC1595a> T v0(int i, java.lang.Class<T> cls) {
        T t = (T) this.g[i];
        if (t.b == this.n) {
            return t;
        }
        return null;
    }

    @A50.b
    public e60.C0807x.d w(t60.C1601g.a aVar) {
        e60.r rVar;
        if (this.m == null || (rVar = this.q) == null) {
            return null;
        }
        if (aVar == null) {
            aVar = this.a;
        }
        return w60.g.g(aVar, (t60.k) rVar.l(t60.k.h), o());
    }

    public <T extends t60.AbstractC1595a> T w0(java.lang.Class<T> cls) {
        for (t60.AbstractC1595a abstractC1595a : this.g) {
            if (cls.isInstance(abstractC1595a)) {
                return cls.cast(abstractC1595a);
            }
        }
        return null;
    }

    public e60.AbstractC0773A x() {
        return e60.AbstractC0773A.e(this.n.e);
    }

    public e60.AbstractC0773A z(int i) {
        return e60.AbstractC0773A.e(o0(i));
    }

    public C1601g(@A50.b e60.n0 n0Var, e60.V v) {
        this(n0Var, v, false);
    }

    public C1601g(e60.V v) {
        this(null, v, false);
    }

    public C1601g(@A50.b e60.n0 n0Var, e60.V v, boolean z) {
        this.a = t60.C1601g.a.CHECKOUT_OP;
        this.b = new java.util.HashMap();
        this.e = new e60.I();
        this.o = null;
        if (n0Var != null) {
            this.q = n0Var.z();
            this.m = n0Var.e();
            this.r = D50.j.b();
        } else {
            this.q = null;
            this.m = null;
        }
        this.c = v;
        this.f = u60.l.a;
        this.g = s;
        this.d = z;
    }
}
