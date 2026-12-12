package e60;

/* renamed from: e60.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0792h {
    public static final java.time.Duration l = java.time.Duration.ofSeconds(5);
    public static volatile /* synthetic */ int[] m;
    public final e60.g0 a;
    public final java.util.List<org.eclipse.jgit.transport.M0> b = new java.util.ArrayList();
    public boolean c;
    public e60.X d;
    public java.lang.String e;
    public boolean f;
    public boolean g;
    public org.eclipse.jgit.transport.C0 h;
    public boolean i;
    public java.util.List<java.lang.String> j;
    public java.util.List<y60.c> k;

    public C0792h(e60.g0 g0Var) {
        this.a = g0Var;
        this.i = g0Var.D();
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = m;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[org.eclipse.jgit.transport.M0.b.valuesCustom().length];
        try {
            iArr2[org.eclipse.jgit.transport.M0.b.CREATE.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.b.DELETE.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.b.UPDATE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.b.UPDATE_NONFASTFORWARD.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        m = iArr2;
        return iArr2;
    }

    public static void e(java.lang.String str, java.util.Collection<java.lang.String> collection) {
        int iIndexOf = str.indexOf(47);
        while (iIndexOf > 0) {
            collection.add(str.substring(0, iIndexOf));
            iIndexOf = str.indexOf(47, iIndexOf + 1);
        }
    }

    public static java.util.Collection<java.lang.String> l(java.lang.String str) {
        java.util.HashSet hashSet = new java.util.HashSet();
        e(str, hashSet);
        return hashSet;
    }

    public static java.util.Collection<java.lang.String> s(java.util.Collection<java.lang.String> collection) {
        java.util.HashSet hashSet = new java.util.HashSet();
        java.util.Iterator<java.lang.String> it = collection.iterator();
        while (it.hasNext()) {
            e(it.next(), hashSet);
        }
        return hashSet;
    }

    public static boolean x(m60.O o, e60.M m2) throws java.io.IOException {
        if (m2.w(e60.M.P0())) {
            return false;
        }
        try {
            o.B2(m2);
            return false;
        } catch (H50.C0260v unused) {
            return true;
        }
    }

    public boolean A() {
        return this.f;
    }

    public boolean B(org.eclipse.jgit.transport.M0 m0) {
        return m0.r() ? m0.u() : A();
    }

    public e60.i0 C(org.eclipse.jgit.transport.M0 m0) throws java.io.IOException {
        e60.i0 i0VarB = this.a.B(m0.o(), false);
        if (z(m0)) {
            i0VarB.c();
        } else {
            i0VarB.I(this.d);
            i0VarB.J(r(m0), B(m0));
            i0VarB.D(w(m0));
        }
        i0VarB.H(this.h);
        if (a()[m0.q().ordinal()] != 4) {
            i0VarB.E(t());
            i0VarB.C(m0.k());
            i0VarB.F(m0.i());
            return i0VarB;
        }
        if (!e60.M.P0().w(m0.k())) {
            i0VarB.C(m0.k());
        }
        i0VarB.E(true);
        return i0VarB;
    }

    public e60.C0792h D(boolean z) {
        this.c = z;
        return this;
    }

    public e60.C0792h E(boolean z) {
        this.i = z;
        return this;
    }

    public e60.C0792h F(boolean z) {
        this.g = z;
        return this;
    }

    public void G(org.eclipse.jgit.transport.C0 c0) {
        this.h = c0;
    }

    public void H(java.util.List<java.lang.String> list) {
        this.j = list;
    }

    public e60.C0792h I(e60.X x) {
        this.d = x;
        return this;
    }

    public e60.C0792h J(java.lang.String str, boolean z) {
        if (str == null && !z) {
            h();
        } else if (str == null && z) {
            this.e = "";
            this.f = true;
        } else {
            this.e = str;
            this.f = z;
        }
        return this;
    }

    public e60.C0792h b(java.util.Collection<org.eclipse.jgit.transport.M0> collection) {
        this.b.addAll(collection);
        return this;
    }

    public e60.C0792h c(org.eclipse.jgit.transport.M0 m0) {
        this.b.add(m0);
        return this;
    }

    public e60.C0792h d(org.eclipse.jgit.transport.M0... m0Arr) {
        return b(java.util.Arrays.asList(m0Arr));
    }

    public e60.C0792h f(y60.c cVar) {
        if (this.k == null) {
            this.k = new java.util.ArrayList(4);
        }
        this.k.add(cVar);
        return this;
    }

    public boolean g(java.time.Duration duration) {
        java.util.List<y60.c> list = this.k;
        if (list == null) {
            return true;
        }
        try {
            y60.c.a(list, duration);
            return true;
        } catch (java.lang.InterruptedException | java.util.concurrent.TimeoutException unused) {
            java.lang.String str = P50.a.d().Ub;
            for (org.eclipse.jgit.transport.M0 m0 : this.b) {
                if (m0.p() == org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED) {
                    m0.E(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, str);
                }
            }
            return false;
        }
    }

    public e60.C0792h h() {
        this.e = null;
        this.f = false;
        return this;
    }

    public void i(m60.O o, e60.Y y) throws java.io.IOException {
        j(o, y, null);
    }

    public void j(m60.O o, e60.Y y, java.util.List<java.lang.String> list) throws java.io.IOException {
        if (this.i && !this.a.D()) {
            for (org.eclipse.jgit.transport.M0 m0 : this.b) {
                if (m0.p() == org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED) {
                    m0.E(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, P50.a.d().x);
                }
            }
            return;
        }
        if (g(l)) {
            if (list != null) {
                H(list);
            }
            y.b(P50.a.d().wd, this.b.size());
            java.util.ArrayList<org.eclipse.jgit.transport.M0> arrayList = new java.util.ArrayList(this.b.size());
            for (org.eclipse.jgit.transport.M0 m02 : this.b) {
                try {
                    if (m02.p() == org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED) {
                        if (x(o, m02.k()) || x(o, m02.i())) {
                            m02.D(org.eclipse.jgit.transport.M0.a.REJECTED_MISSING_OBJECT);
                        } else {
                            m02.I(o);
                            int i = a()[m02.q().ordinal()];
                            if (i == 1) {
                                arrayList.add(m02);
                            } else if (i == 2 || i == 3) {
                                arrayList.add(m02);
                            } else if (i == 4) {
                                e60.i0 i0VarC = C(m02);
                                y.update(1);
                                m02.C(i0VarC.b(o));
                            }
                        }
                    }
                } catch (java.io.IOException e) {
                    m02.E(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, java.text.MessageFormat.format(P50.a.d().T6, e.getMessage()));
                }
            }
            if (!arrayList.isEmpty()) {
                java.util.Collection collection = (java.util.Collection) this.a.n().stream().map(new U50.E()).collect(java.util.stream.Collectors.toCollection(new java.util.function.Supplier() { // from class: e60.g
                    @Override // java.util.function.Supplier
                    public final java.lang.Object get() {
                        return new java.util.HashSet();
                    }
                }));
                java.util.Collection<java.lang.String> collectionS = s(collection);
                for (org.eclipse.jgit.transport.M0 m03 : arrayList) {
                    try {
                        try {
                            if (m03.p() == org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED) {
                                m03.I(o);
                                e60.i0 i0VarC2 = C(m03);
                                int i2 = a()[m03.q().ordinal()];
                                if (i2 == 1) {
                                    java.util.Iterator<java.lang.String> it = l(m03.o()).iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (collection.contains(it.next())) {
                                                m03.C(e60.i0.c.LOCK_FAILURE);
                                                break;
                                            }
                                        } else if (collectionS.contains(m03.o())) {
                                            m03.C(e60.i0.c.LOCK_FAILURE);
                                        } else {
                                            i0VarC2.A(false);
                                            collectionS.addAll(l(m03.o()));
                                            collection.add(m03.o());
                                            m03.C(i0VarC2.N(o));
                                        }
                                    }
                                } else if (i2 == 2 || i2 == 3) {
                                    m03.C(C(m03).N(o));
                                }
                            }
                        } catch (java.io.IOException e2) {
                            m03.E(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, java.text.MessageFormat.format(P50.a.d().T6, e2.getMessage()));
                        }
                        y.update(1);
                    } catch (java.lang.Throwable th) {
                        y.update(1);
                        throw th;
                    }
                }
            }
            y.c();
        }
    }

    public java.util.List<org.eclipse.jgit.transport.M0> k() {
        return java.util.Collections.unmodifiableList(this.b);
    }

    public java.util.List<y60.c> m() {
        java.util.List<y60.c> list = this.k;
        return list != null ? java.util.Collections.unmodifiableList(list) : java.util.Collections.emptyList();
    }

    public org.eclipse.jgit.transport.C0 n() {
        return this.h;
    }

    @A50.b
    public java.util.List<java.lang.String> o() {
        return this.j;
    }

    public e60.X p() {
        return this.d;
    }

    @A50.b
    public java.lang.String q() {
        return this.e;
    }

    public java.lang.String r(org.eclipse.jgit.transport.M0 m0) {
        return m0.r() ? m0.n() : q();
    }

    public boolean t() {
        return this.c;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        if (this.b.isEmpty()) {
            sb.append(']');
            return sb.toString();
        }
        sb.append('\n');
        for (org.eclipse.jgit.transport.M0 m0 : this.b) {
            sb.append("  ");
            sb.append(m0);
            sb.append("  (");
            sb.append(m0.p());
            if (m0.h() != null) {
                sb.append(": ");
                sb.append(m0.h());
            }
            sb.append(")\n");
        }
        sb.append(']');
        return sb.toString();
    }

    public boolean u() {
        return this.i;
    }

    public boolean v() {
        return this.g;
    }

    public boolean w(org.eclipse.jgit.transport.M0 m0) {
        java.lang.Boolean boolS = m0.s();
        return boolS != null ? boolS.booleanValue() : v();
    }

    public boolean y() {
        return this.e == null;
    }

    public boolean z(org.eclipse.jgit.transport.M0 m0) {
        return m0.r() ? m0.t() : y();
    }
}
