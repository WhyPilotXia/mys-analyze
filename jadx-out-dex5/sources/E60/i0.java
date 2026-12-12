package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class i0 {
    public e60.M a;
    public boolean b;
    public e60.X c;
    public boolean e;
    public boolean f;
    public e60.M g;
    public e60.M h;
    public org.eclipse.jgit.transport.C0 j;
    public final e60.InterfaceC0783b0 k;
    public boolean l;
    public e60.i0.c i = e60.i0.c.NOT_ATTEMPTED;
    public boolean m = true;
    public java.lang.String d = "";

    public class a extends e60.i0.d {
        public a() {
            super(null);
        }

        @Override // e60.i0.d
        public e60.i0.c a(e60.i0.c cVar) throws java.io.IOException {
            return cVar == e60.i0.c.NO_CHANGE ? cVar : e60.i0.this.f(cVar);
        }
    }

    public class b extends e60.i0.d {
        public b() {
            super(null);
        }

        @Override // e60.i0.d
        public e60.i0.c a(e60.i0.c cVar) throws java.io.IOException {
            return e60.i0.this.d(cVar);
        }
    }

    public enum c {
        NOT_ATTEMPTED,
        LOCK_FAILURE,
        NO_CHANGE,
        NEW,
        FORCED,
        FAST_FORWARD,
        REJECTED,
        REJECTED_CURRENT_BRANCH,
        IO_FAILURE,
        RENAMED,
        REJECTED_MISSING_OBJECT,
        REJECTED_OTHER_REASON;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static e60.i0.c[] valuesCustom() {
            e60.i0.c[] cVarArrValuesCustom = values();
            int length = cVarArrValuesCustom.length;
            e60.i0.c[] cVarArr = new e60.i0.c[length];
            java.lang.System.arraycopy(cVarArrValuesCustom, 0, cVarArr, 0, length);
            return cVarArr;
        }
    }

    public static abstract class d {
        public d() {
        }

        public abstract e60.i0.c a(e60.i0.c cVar) throws java.io.IOException;

        public /* synthetic */ d(e60.i0.d dVar) {
            this();
        }
    }

    public i0(e60.InterfaceC0783b0 interfaceC0783b0) {
        this.k = interfaceC0783b0;
        this.g = interfaceC0783b0.a();
    }

    public static m60.J y(m60.O o, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        if (abstractC0782b == null || e60.M.P0().w(abstractC0782b)) {
            return null;
        }
        return o.B2(abstractC0782b);
    }

    public static m60.J z(m60.O o, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        if (abstractC0782b == null) {
            return null;
        }
        try {
            return o.B2(abstractC0782b);
        } catch (H50.C0260v unused) {
            return null;
        }
    }

    public void A(boolean z) {
        this.m = z;
    }

    public void B() {
        this.l = true;
    }

    public void C(e60.AbstractC0782b abstractC0782b) {
        this.h = abstractC0782b != null ? abstractC0782b.a0() : null;
    }

    public void D(boolean z) {
        this.f = z;
    }

    public void E(boolean z) {
        this.b = z;
    }

    public void F(e60.AbstractC0782b abstractC0782b) {
        this.a = abstractC0782b.e();
    }

    public void G(e60.M m) {
        this.g = m;
    }

    public void H(org.eclipse.jgit.transport.C0 c0) {
        this.j = c0;
    }

    public void I(e60.X x) {
        this.c = x;
    }

    public void J(java.lang.String str, boolean z) {
        if (str == null && !z) {
            c();
            return;
        }
        if (str == null && z) {
            this.d = "";
            this.e = true;
        } else {
            this.d = str;
            this.e = z;
        }
    }

    public abstract boolean K(boolean z) throws java.io.IOException;

    public abstract void L();

    public e60.i0.c M() throws java.io.IOException {
        java.lang.Throwable th = null;
        try {
            m60.O o = new m60.O(q());
            try {
                o.Q2(false);
                return N(o);
            } finally {
                o.close();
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

    public e60.i0.c N(m60.O o) throws java.io.IOException {
        x();
        try {
            e60.i0.c cVarO = O(o, new e60.i0.a());
            this.i = cVarO;
            return cVarO;
        } catch (java.io.IOException e) {
            this.i = e60.i0.c.IO_FAILURE;
            throw e;
        }
    }

    public final e60.i0.c O(m60.O o, e60.i0.d dVar) throws java.io.IOException {
        if (this.g == null && this.m && n().v(i())) {
            return e60.i0.c.LOCK_FAILURE;
        }
        try {
            if (!K(!this.l)) {
                return e60.i0.c.LOCK_FAILURE;
            }
            if (this.h != null) {
                e60.M mP0 = this.g;
                if (mP0 == null) {
                    mP0 = e60.M.P0();
                }
                if (!e60.AbstractC0782b.C(this.h, mP0)) {
                    return e60.i0.c.LOCK_FAILURE;
                }
            }
            m60.J jY = y(o, this.a);
            e60.M m = this.g;
            if (m == null) {
                return dVar.a(e60.i0.c.NEW);
            }
            m60.J jZ = z(o, m);
            return (!v60.Y.a(jY, jZ) || this.l) ? u() ? dVar.a(e60.i0.c.FORCED) : ((jY instanceof m60.F) && (jZ instanceof m60.F) && o.F1((m60.F) jZ, (m60.F) jY)) ? dVar.a(e60.i0.c.FAST_FORWARD) : e60.i0.c.REJECTED : dVar.a(e60.i0.c.NO_CHANGE);
        } catch (H50.C0260v unused) {
            return e60.i0.c.REJECTED_MISSING_OBJECT;
        } finally {
            L();
        }
    }

    public e60.i0.c a() throws java.io.IOException {
        java.lang.Throwable th = null;
        try {
            m60.O o = new m60.O(q());
            try {
                o.Q2(false);
                return b(o);
            } finally {
                o.close();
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

    public e60.i0.c b(m60.O o) throws java.io.IOException {
        java.lang.String name = this.l ? m().getName() : m().g().getName();
        if (name.startsWith(e60.C0805v.B) && !q().W0()) {
            e60.InterfaceC0783b0 interfaceC0783b0F = n().f("HEAD");
            while (interfaceC0783b0F != null && interfaceC0783b0F.i()) {
                interfaceC0783b0F = interfaceC0783b0F.getTarget();
                if (name.equals(interfaceC0783b0F.getName())) {
                    e60.i0.c cVar = e60.i0.c.REJECTED_CURRENT_BRANCH;
                    this.i = cVar;
                    return cVar;
                }
            }
        }
        try {
            e60.i0.c cVarO = O(o, new e60.i0.b());
            this.i = cVarO;
            return cVarO;
        } catch (java.io.IOException e) {
            this.i = e60.i0.c.IO_FAILURE;
            throw e;
        }
    }

    public void c() {
        this.d = null;
        this.e = false;
    }

    public abstract e60.i0.c d(e60.i0.c cVar) throws java.io.IOException;

    public abstract e60.i0.c e(java.lang.String str) throws java.io.IOException;

    public abstract e60.i0.c f(e60.i0.c cVar) throws java.io.IOException;

    public e60.i0.c g() throws java.io.IOException {
        this.b = true;
        return M();
    }

    public e60.M h() {
        return this.h;
    }

    public java.lang.String i() {
        return m().getName();
    }

    public e60.M j() {
        return this.a;
    }

    public e60.M k() {
        return this.g;
    }

    public org.eclipse.jgit.transport.C0 l() {
        return this.j;
    }

    public e60.InterfaceC0783b0 m() {
        return this.k;
    }

    public abstract e60.g0 n();

    public e60.X o() {
        return this.c;
    }

    public java.lang.String p() {
        return this.d;
    }

    public abstract e60.n0 q();

    public e60.i0.c r() {
        return this.i;
    }

    public boolean s() {
        return this.l;
    }

    public boolean t() {
        return this.f;
    }

    public boolean u() {
        return this.b;
    }

    public boolean v() {
        return this.e;
    }

    public e60.i0.c w(java.lang.String str) throws java.io.IOException {
        if (!str.startsWith(e60.C0805v.G)) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().d5, e60.C0805v.G));
        }
        if (this.m && n().v(i())) {
            return e60.i0.c.LOCK_FAILURE;
        }
        try {
            try {
                if (!K(false)) {
                    return e60.i0.c.LOCK_FAILURE;
                }
                e60.InterfaceC0783b0 interfaceC0783b0F = n().f(i());
                if (interfaceC0783b0F != null && interfaceC0783b0F.i() && str.equals(interfaceC0783b0F.getTarget().getName())) {
                    e60.i0.c cVar = e60.i0.c.NO_CHANGE;
                    this.i = cVar;
                    return cVar;
                }
                if (interfaceC0783b0F != null && interfaceC0783b0F.a() != null) {
                    G(interfaceC0783b0F.a());
                }
                e60.InterfaceC0783b0 interfaceC0783b0F2 = n().f(str);
                if (interfaceC0783b0F2 != null && interfaceC0783b0F2.a() != null) {
                    F(interfaceC0783b0F2.a());
                }
                e60.i0.c cVarE = e(str);
                this.i = cVarE;
                return cVarE;
            } catch (java.io.IOException e) {
                this.i = e60.i0.c.IO_FAILURE;
                throw e;
            }
        } finally {
            L();
        }
    }

    public final void x() {
        if (this.a == null) {
            throw new java.lang.IllegalStateException(P50.a.d().l);
        }
    }
}
