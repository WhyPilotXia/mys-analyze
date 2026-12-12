package Y50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e extends e60.g0 {
    public final e60.n0 d;
    public final e60.g0 e;
    public final java.lang.String f;

    @A50.b
    public final java.lang.String g;
    public volatile Y50.i.a h;

    public e(e60.n0 n0Var, e60.g0 g0Var) {
        java.lang.String strG = n0Var.z().G(e60.C0802s.d1, null, "committedRef");
        strG = (strG == null || strG.isEmpty()) ? "refs/txn/committed" : strG;
        this.d = n0Var;
        this.e = g0Var;
        this.g = L(strG);
        this.f = strG;
    }

    public static e60.M K(@A50.b e60.InterfaceC0783b0 interfaceC0783b0) {
        return (interfaceC0783b0 == null || interfaceC0783b0.a() == null) ? e60.M.P0() : interfaceC0783b0.a();
    }

    public static java.lang.String L(java.lang.String str) {
        int iLastIndexOf = str.lastIndexOf(47);
        if (iLastIndexOf < 0) {
            return null;
        }
        return str.substring(0, iLastIndexOf + 1);
    }

    public static java.lang.String M(java.lang.String str) {
        int iLastIndexOf = str.lastIndexOf(47);
        return iLastIndexOf >= 0 ? str.substring(0, iLastIndexOf) : "";
    }

    public static e60.InterfaceC0783b0 N(e60.InterfaceC0783b0 interfaceC0783b0, e60.InterfaceC0783b0 interfaceC0783b02) {
        if (!interfaceC0783b0.i()) {
            return interfaceC0783b02;
        }
        return new e60.w0(interfaceC0783b0.getName(), N(interfaceC0783b0.getTarget(), interfaceC0783b02));
    }

    @Override // e60.g0
    public e60.h0 A(java.lang.String str, java.lang.String str2) throws java.io.IOException {
        return new Y50.g(this, B(str, true), B(str2, true));
    }

    @Override // e60.g0
    public e60.i0 B(java.lang.String str, boolean z) throws java.io.IOException {
        if (!this.d.W0() && str.indexOf(47) < 0 && !"HEAD".equals(str)) {
            return this.e.B(str, z);
        }
        if (F(str)) {
            return new Y50.a(this, str);
        }
        e60.InterfaceC0783b0 interfaceC0783b0F = f(str);
        if (interfaceC0783b0F == null) {
            interfaceC0783b0F = new e60.O.c(e60.InterfaceC0783b0.a.NEW, str, null);
        }
        boolean z2 = z && interfaceC0783b0F.i();
        if (z2) {
            interfaceC0783b0F = new e60.O.c(e60.InterfaceC0783b0.a.LOOSE, str, interfaceC0783b0F.a());
        }
        Y50.h hVar = new Y50.h(this, interfaceC0783b0F);
        if (z2) {
            hVar.B();
        }
        return hVar;
    }

    @Override // e60.g0
    public e60.InterfaceC0783b0 C(e60.InterfaceC0783b0 interfaceC0783b0) throws java.io.IOException {
        e60.InterfaceC0783b0 aVar;
        e60.InterfaceC0783b0 interfaceC0783b0G = interfaceC0783b0.g();
        e60.M mA = interfaceC0783b0G.a();
        if (interfaceC0783b0G.e() || mA == null) {
            return interfaceC0783b0;
        }
        try {
            m60.O o = new m60.O(this.d);
            try {
                m60.J jB2 = o.B2(mA);
                if (jB2 instanceof m60.M) {
                    aVar = new e60.O.b(e60.InterfaceC0783b0.a.PACKED, interfaceC0783b0G.getName(), mA, o.I2(jB2).e());
                } else {
                    aVar = new e60.O.a(e60.InterfaceC0783b0.a.PACKED, interfaceC0783b0G.getName(), mA);
                }
                o.close();
                return N(interfaceC0783b0, aVar);
            } catch (java.lang.Throwable th) {
                o.close();
                throw th;
            }
        } finally {
        }
    }

    @Override // e60.g0
    public boolean D() {
        return true;
    }

    @Override // e60.g0
    public void E() {
        this.e.E();
    }

    public boolean F(java.lang.String str) {
        java.lang.String str2 = this.g;
        if ((str2 != null && str.startsWith(str2)) || this.f.equals(str)) {
            return true;
        }
        if (str.indexOf(47) >= 0 || "HEAD".equals(str)) {
            return str.length() > this.f.length() && str.charAt(this.f.length()) == '/' && str.startsWith(this.f);
        }
        return true;
    }

    public e60.g0 G() {
        return this.e;
    }

    public e60.n0 H() {
        return this.d;
    }

    public java.lang.String I() {
        return this.f;
    }

    @A50.b
    public java.lang.String J() {
        return this.g;
    }

    @Override // e60.g0
    public void d() {
        this.h = null;
        this.e.d();
    }

    @Override // e60.g0
    public void e() throws java.io.IOException {
        this.e.e();
    }

    @Override // e60.g0
    public e60.InterfaceC0783b0 f(java.lang.String str) throws java.io.IOException {
        if (!this.d.W0() && str.indexOf(47) < 0 && !"HEAD".equals(str)) {
            return this.e.f(str);
        }
        if (F(str)) {
            return null;
        }
        e60.InterfaceC0783b0 interfaceC0783b0F = this.e.f(this.f);
        Y50.i.a aVarG = this.h;
        boolean z = false;
        if (aVarG == null || !aVarG.a.w(K(interfaceC0783b0F))) {
            aVarG = Y50.i.g(this.d, interfaceC0783b0F, M(str), false);
            z = true;
        }
        e60.InterfaceC0783b0 interfaceC0783b0Q = aVarG.b.q(str);
        if (interfaceC0783b0Q != null && interfaceC0783b0Q.i()) {
            interfaceC0783b0Q = aVarG.c.q(str);
            if (z && interfaceC0783b0Q.a() == null) {
                return o("").get(str);
            }
        }
        return interfaceC0783b0Q;
    }

    @Override // e60.g0
    public java.util.List<e60.InterfaceC0783b0> k() throws java.io.IOException {
        java.util.Collection collectionEmptyList;
        java.lang.String str = this.g;
        if (str != null) {
            collectionEmptyList = this.e.p(str);
        } else {
            e60.InterfaceC0783b0 interfaceC0783b0F = this.e.f(this.f);
            collectionEmptyList = (interfaceC0783b0F == null || interfaceC0783b0F.a() == null) ? java.util.Collections.emptyList() : java.util.Collections.singleton(interfaceC0783b0F);
        }
        java.util.List<e60.InterfaceC0783b0> listK = this.e.k();
        java.util.ArrayList arrayList = new java.util.ArrayList(collectionEmptyList.size() + listK.size());
        arrayList.addAll(collectionEmptyList);
        arrayList.addAll(listK);
        return arrayList;
    }

    @Override // e60.g0
    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> o(java.lang.String str) throws java.io.IOException {
        if (!str.isEmpty() && str.charAt(str.length() - 1) != '/') {
            return new java.util.HashMap(0);
        }
        e60.InterfaceC0783b0 interfaceC0783b0F = this.e.f(this.f);
        Y50.i.a aVarG = this.h;
        if (aVarG == null || !aVarG.a.w(K(interfaceC0783b0F))) {
            aVarG = Y50.i.g(this.d, interfaceC0783b0F, str, true);
            if (str.isEmpty()) {
                this.h = aVarG;
            }
        }
        return new v60.X(str, v60.V.m(), aVarG.b, aVarG.c);
    }

    @Override // e60.g0
    public boolean v(java.lang.String str) throws java.io.IOException {
        return F(str) || !l(str).isEmpty();
    }

    @Override // e60.g0
    public e60.C0792h z() {
        return new Y50.d(this);
    }

    public e(e60.n0 n0Var, e60.g0 g0Var, java.lang.String str) {
        this.d = n0Var;
        this.e = g0Var;
        this.g = L(str);
        this.f = str;
    }
}
