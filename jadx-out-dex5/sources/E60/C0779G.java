package e60;

/* renamed from: e60.G, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0779G {
    public static final int u = 0;
    public static final int v = 1;
    public static final int w = 2;
    public final e60.n0 a;
    public final e60.AbstractC0782b b;
    public u60.l c;
    public final t60.AbstractC1603i d;
    public java.util.Set<java.lang.String> e;
    public java.util.Set<java.lang.String> f;
    public java.util.Set<java.lang.String> g;
    public java.util.Set<java.lang.String> h;
    public java.util.Set<java.lang.String> i;
    public java.util.Set<java.lang.String> j;
    public java.util.Set<java.lang.String> k;
    public java.util.Map<java.lang.String, e60.C0779G.b> l;
    public java.util.Set<java.lang.String> m;
    public java.util.Set<java.lang.String> n;
    public G50.d o;
    public u60.C1638c p;
    public java.util.Map<java.lang.String, e60.C0779G> q;
    public q60.C1462d.a r;
    public java.util.Map<e60.AbstractC0773A, java.util.Set<java.lang.String>> s;
    public e60.C0779G.c t;

    /* renamed from: e60.G$b */
    public enum b {
        BOTH_DELETED(1),
        ADDED_BY_US(2),
        DELETED_BY_THEM(3),
        ADDED_BY_THEM(4),
        DELETED_BY_US(5),
        BOTH_ADDED(6),
        BOTH_MODIFIED(7);

        private final int stageMask;

        b(int i) {
            this.stageMask = i;
        }

        public static e60.C0779G.b fromMask(int i) {
            switch (i) {
                case 1:
                    return BOTH_DELETED;
                case 2:
                    return ADDED_BY_US;
                case 3:
                    return DELETED_BY_THEM;
                case 4:
                    return ADDED_BY_THEM;
                case 5:
                    return DELETED_BY_US;
                case 6:
                    return BOTH_ADDED;
                case 7:
                    return BOTH_MODIFIED;
                default:
                    return null;
            }
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static e60.C0779G.b[] valuesCustom() {
            e60.C0779G.b[] bVarArrValuesCustom = values();
            int length = bVarArrValuesCustom.length;
            e60.C0779G.b[] bVarArr = new e60.C0779G.b[length];
            java.lang.System.arraycopy(bVarArrValuesCustom, 0, bVarArr, 0, length);
            return bVarArr;
        }

        public int getStageMask() {
            return this.stageMask;
        }

        public boolean hasBase() {
            return (this.stageMask & 1) != 0;
        }

        public boolean hasOurs() {
            return (this.stageMask & 2) != 0;
        }

        public boolean hasTheirs() {
            return (this.stageMask & 4) != 0;
        }
    }

    /* renamed from: e60.G$c */
    public interface c {
        t60.AbstractC1603i a(e60.n0 n0Var);
    }

    public C0779G(e60.n0 n0Var, java.lang.String str, t60.AbstractC1603i abstractC1603i) throws java.io.IOException {
        this(n0Var, n0Var.A2(str), abstractC1603i);
    }

    public final void a(java.lang.String str, int i) {
        this.l.put(str, e60.C0779G.b.fromMask((byte) (((byte) (1 << (i - 1))) | (this.l.get(str) != null ? (byte) r0.getStageMask() : (byte) 0))));
    }

    public boolean b() throws java.io.IOException {
        return e(null);
    }

    public boolean c(e60.Y y, int i, int i2, java.lang.String str) throws java.io.IOException {
        return d(y, i, i2, str, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2, types: [e60.G$a, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [e60.G] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v10, types: [t60.a] */
    public boolean d(e60.Y y, int i, int i2, java.lang.String str, e60.p0 p0Var) throws java.io.IOException {
        q60.C1462d.a aVar;
        G50.j jVarL;
        int iS;
        this.o = this.a.f2();
        ?? r0 = 0;
        r0 = 0;
        r0 = 0;
        r0 = 0;
        r0 = 0;
        r0 = 0;
        r0 = 0;
        r0 = 0;
        r0 = 0;
        r0 = 0;
        try {
            t60.C1601g c1601g = new t60.C1601g(this.a);
            try {
                c1601g.Y1(t60.C1601g.a.CHECKIN_OP);
                c1601g.f2(true);
                e60.AbstractC0782b abstractC0782b = this.b;
                if (abstractC0782b != null) {
                    c1601g.a(abstractC0782b);
                } else {
                    c1601g.b(new t60.C1597c());
                }
                c1601g.b(new G50.k(this.o));
                c1601g.b(this.d);
                this.d.I0(c1601g, 1);
                java.util.ArrayList arrayList = new java.util.ArrayList(4);
                if (y != null) {
                    if (i2 == 0) {
                        i2 = this.o.r();
                    }
                    int iMax = java.lang.Math.max((i2 * 10) / 9, (i * 10) / 9);
                    y.b(str, iMax);
                    arrayList.add(new e60.C0779G.a(y, iMax, r0));
                }
                u60.l lVar = this.c;
                if (lVar != null) {
                    arrayList.add(lVar);
                }
                arrayList.add(new u60.k(1));
                u60.C1638c c1638c = new u60.C1638c(1, 2);
                this.p = c1638c;
                arrayList.add(c1638c);
                c1601g.Q1(u60.AbstractC1636a.f(arrayList));
                this.s.clear();
                while (true) {
                    if (!c1601g.k1()) {
                        break;
                    }
                    ?? V0 = c1601g.v0(0, t60.AbstractC1595a.class);
                    G50.k kVar = (G50.k) c1601g.v0(1, G50.k.class);
                    t60.AbstractC1603i abstractC1603i = (t60.AbstractC1603i) c1601g.v0(2, t60.AbstractC1603i.class);
                    if (kVar == null || (jVarL = kVar.L()) == null || (iS = jVarL.s()) <= 0) {
                        if (V0 != null) {
                            if (kVar == null) {
                                if (!t(V0) || this.r != q60.C1462d.a.ALL) {
                                    this.g.add(c1601g.m0());
                                }
                                if (abstractC1603i != null) {
                                    this.k.add(c1601g.m0());
                                }
                            } else if ((!V0.y(kVar) || V0.r() != kVar.r()) && (!t(V0) || !t(kVar) || this.r != q60.C1462d.a.ALL)) {
                                this.f.add(c1601g.m0());
                            }
                        } else if (kVar != null) {
                            if (!t(kVar) || this.r != q60.C1462d.a.ALL) {
                                this.e.add(c1601g.m0());
                            }
                        } else if (abstractC1603i != null && !abstractC1603i.v0()) {
                            this.k.add(c1601g.m0());
                        }
                        if (kVar != null) {
                            if (abstractC1603i == null) {
                                boolean zT = t(kVar);
                                if (!zT || this.r != q60.C1462d.a.ALL) {
                                    java.lang.String strM0 = c1601g.m0();
                                    this.h.add(strM0);
                                    if (zT) {
                                        this.i.add(strM0);
                                    }
                                }
                            } else if (abstractC1603i.z0(kVar.L(), true, c1601g.a0()) && (!t(kVar) || !t(abstractC1603i) || ((aVar = this.r) != q60.C1462d.a.ALL && aVar != q60.C1462d.a.DIRTY))) {
                                this.j.add(c1601g.m0());
                            }
                        }
                        java.lang.String strM02 = c1601g.m0();
                        if (strM02 != null) {
                            for (int i3 = 0; i3 < c1601g.F0(); i3++) {
                                u(strM02, c1601g.z(i3));
                            }
                        }
                    } else {
                        a(c1601g.m0(), iS);
                    }
                }
                c1601g.close();
                if (this.r != q60.C1462d.a.ALL) {
                    try {
                        q60.C1462d c1462d = new q60.C1462d(this.a);
                        try {
                            c1462d.e1(new G50.k(this.o));
                            c1462d.M0(p0Var);
                            while (c1462d.F0()) {
                                q60.C1462d.a aVarX = this.r;
                                if (aVarX == null) {
                                    try {
                                        aVarX = c1462d.x();
                                    } catch (H50.C0246g e) {
                                        throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().U5, c1462d.getPath()), e);
                                    }
                                }
                                if (!q60.C1462d.a.ALL.equals(aVarX)) {
                                    try {
                                        e60.n0 n0VarV = c1462d.V();
                                        try {
                                            java.lang.String path = c1462d.getPath();
                                            if (n0VarV != null) {
                                                e60.M mA2 = n0VarV.A2("HEAD");
                                                if (mA2 != null && !mA2.w(c1462d.Q())) {
                                                    this.j.add(path);
                                                    u(path, e60.AbstractC0773A.n);
                                                } else if (aVarX != q60.C1462d.a.DIRTY) {
                                                    e60.C0779G c0779g = this.q.get(c1462d.getPath());
                                                    if (c0779g == null) {
                                                        c0779g = new e60.C0779G(n0VarV, c1462d.Q(), this.t.a(n0VarV));
                                                        this.q.put(path, c0779g);
                                                    }
                                                    if (c0779g.e(p0Var)) {
                                                        if (aVarX == q60.C1462d.a.UNTRACKED && c0779g.f().isEmpty() && c0779g.h().isEmpty() && c0779g.i().isEmpty() && c0779g.m().isEmpty() && c0779g.n().isEmpty() && c0779g.p().isEmpty()) {
                                                            n0VarV.close();
                                                        } else {
                                                            this.j.add(path);
                                                            u(path, e60.AbstractC0773A.n);
                                                        }
                                                    }
                                                }
                                            } else if (this.i.remove(path) && !new java.io.File(new java.io.File(this.a.B(), e60.C0805v.x0), path).isDirectory()) {
                                                java.io.File fileX = q60.C1462d.X(this.a, path);
                                                if (fileX.isDirectory() && !s(fileX)) {
                                                    this.h.remove(path);
                                                }
                                            }
                                            if (n0VarV != null) {
                                                n0VarV.close();
                                            }
                                        } catch (java.lang.Throwable th) {
                                            r0 = th;
                                            if (n0VarV == null) {
                                                throw r0;
                                            }
                                            n0VarV.close();
                                            throw r0;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            c1462d.close();
                        } catch (java.lang.Throwable th2) {
                            c1462d.close();
                            throw th2;
                        }
                    } finally {
                    }
                }
                if (y != null) {
                    y.c();
                }
                this.m = this.p.g();
                return (this.e.isEmpty() && this.f.isEmpty() && this.g.isEmpty() && this.h.isEmpty() && this.j.isEmpty() && this.k.isEmpty()) ? false : true;
            } catch (java.lang.Throwable th3) {
                c1601g.close();
                throw th3;
            }
        } finally {
        }
    }

    public boolean e(e60.p0 p0Var) throws java.io.IOException {
        return d(null, 0, 0, "", p0Var);
    }

    public java.util.Set<java.lang.String> f() {
        return this.e;
    }

    public java.util.Set<java.lang.String> g() {
        if (this.n == null) {
            java.util.HashSet hashSet = new java.util.HashSet();
            for (int i = 0; i < this.o.r(); i++) {
                if (this.o.p(i).v()) {
                    hashSet.add(this.o.p(i).p());
                }
            }
            this.n = hashSet;
        }
        return this.n;
    }

    public java.util.Set<java.lang.String> h() {
        return this.f;
    }

    public java.util.Set<java.lang.String> i() {
        return this.l.keySet();
    }

    public java.util.Map<java.lang.String, e60.C0779G.b> j() {
        return this.l;
    }

    public java.util.Set<java.lang.String> k() {
        return this.m;
    }

    public e60.AbstractC0773A l(java.lang.String str) {
        G50.j jVarQ = this.o.q(str);
        return jVarQ != null ? jVarQ.j() : e60.AbstractC0773A.o;
    }

    public java.util.Set<java.lang.String> m() {
        return this.h;
    }

    public java.util.Set<java.lang.String> n() {
        return this.j;
    }

    public java.util.Set<java.lang.String> o(e60.AbstractC0773A abstractC0773A) {
        java.util.Set<java.lang.String> set = this.s.get(abstractC0773A);
        return set == null ? new java.util.HashSet() : set;
    }

    public java.util.Set<java.lang.String> p() {
        return this.g;
    }

    public java.util.Set<java.lang.String> q() {
        return this.k;
    }

    public java.util.Set<java.lang.String> r() {
        return this.p == null ? java.util.Collections.emptySet() : new java.util.HashSet(this.p.h());
    }

    public final boolean s(java.io.File file) {
        java.lang.Throwable th = null;
        try {
            java.nio.file.DirectoryStream<java.nio.file.Path> directoryStreamNewDirectoryStream = java.nio.file.Files.newDirectoryStream(file.toPath());
            try {
                boolean zHasNext = directoryStreamNewDirectoryStream.iterator().hasNext();
                directoryStreamNewDirectoryStream.close();
                return zHasNext;
            } catch (java.lang.Throwable th2) {
                if (directoryStreamNewDirectoryStream != null) {
                    directoryStreamNewDirectoryStream.close();
                }
                throw th2;
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null != th3) {
                try {
                    th.addSuppressed(th3);
                } catch (java.io.IOException | java.nio.file.DirectoryIteratorException unused) {
                    return false;
                }
            }
            throw null;
        }
    }

    public final boolean t(t60.AbstractC1595a abstractC1595a) {
        return abstractC1595a != null && abstractC1595a.r() == e60.AbstractC0773A.n.f();
    }

    public final void u(java.lang.String str, e60.AbstractC0773A abstractC0773A) {
        java.util.Set<java.lang.String> hashSet = this.s.get(abstractC0773A);
        if (str != null) {
            if (hashSet == null) {
                hashSet = new java.util.HashSet<>();
                this.s.put(abstractC0773A, hashSet);
            }
            hashSet.add(str);
        }
    }

    public void v(u60.l lVar) {
        this.c = lVar;
    }

    public void w(q60.C1462d.a aVar) {
        this.r = aVar;
    }

    public void x(e60.C0779G.c cVar) {
        this.t = cVar;
    }

    public C0779G(e60.n0 n0Var, e60.M m, t60.AbstractC1603i abstractC1603i) throws java.io.IOException {
        this.c = null;
        this.e = new java.util.HashSet();
        this.f = new java.util.HashSet();
        this.g = new java.util.HashSet();
        this.h = new java.util.HashSet();
        this.i = new java.util.HashSet();
        this.j = new java.util.HashSet();
        this.k = new java.util.HashSet();
        this.l = new java.util.HashMap();
        this.q = new java.util.HashMap();
        this.r = null;
        this.s = new java.util.HashMap();
        this.t = new e60.C0779G.c() { // from class: e60.F
            @Override // e60.C0779G.c
            public final t60.AbstractC1603i a(e60.n0 n0Var2) {
                return new t60.C1598d(n0Var2);
            }
        };
        this.a = n0Var;
        if (m != null) {
            try {
                m60.O o = new m60.O(n0Var);
                try {
                    this.b = o.H2(m);
                    o.close();
                } catch (java.lang.Throwable th) {
                    o.close();
                    throw th;
                }
            } finally {
            }
        } else {
            this.b = null;
        }
        this.d = abstractC1603i;
    }

    /* renamed from: e60.G$a */
    public static final class a extends u60.l {
        public final e60.Y c;
        public int d;
        public int e;
        public final int f;

        public a(e60.Y y, int i) {
            this.d = 0;
            this.c = y;
            this.f = i;
            int i2 = i / 100;
            this.e = i2;
            if (i2 == 0) {
                this.e = 1000;
            }
        }

        @Override // u60.l
        /* renamed from: a */
        public u60.l clone() {
            throw new java.lang.IllegalStateException("Do not clone this kind of filter: " + e60.C0779G.a.class.getName());
        }

        @Override // u60.l
        public boolean b(t60.C1601g c1601g) throws java.io.IOException {
            int i = this.d + 1;
            this.d = i;
            int i2 = this.e;
            if (i % i2 == 0) {
                if (i <= this.f) {
                    this.c.update(i2);
                }
                if (this.c.isCancelled()) {
                    throw H50.K.b;
                }
            }
            return true;
        }

        @Override // u60.l
        public boolean e() {
            return false;
        }

        public /* synthetic */ a(e60.Y y, int i, e60.C0779G.a aVar) {
            this(y, i);
        }
    }
}
