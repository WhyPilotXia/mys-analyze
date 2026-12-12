package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class F extends e60.n0 {
    public static final R60.c q = R60.e.l(U50.F.class);
    public static final java.lang.String r = "Unnamed repository; edit this file to name it for gitweb.";
    public final o60.C1253a l;
    public e60.g0 m;
    public final U50.C0388f0 n;
    public final java.lang.Object o;
    public U50.G p;

    public static class a implements D50.e {
        public D50.d a;
        public D50.d b;

        public a(e60.n0 n0Var) {
            this.a = new U50.X(n0Var);
            this.b = new U50.V(n0Var);
        }

        public static void c(D50.d dVar, java.io.File file) throws java.io.IOException {
            if (!file.exists()) {
                return;
            }
            try {
                java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
                try {
                    dVar.c(fileInputStream);
                    fileInputStream.close();
                } catch (java.lang.Throwable th) {
                    fileInputStream.close();
                    throw th;
                }
            } finally {
            }
        }

        @Override // D50.e
        public D50.d a() throws java.io.IOException {
            D50.d dVar = this.a;
            if (dVar instanceof U50.X) {
                this.a = ((U50.X) dVar).d();
            }
            return this.a;
        }

        @Override // D50.e
        public D50.d b() throws java.io.IOException {
            D50.d dVar = this.b;
            if (dVar instanceof U50.V) {
                this.b = ((U50.V) dVar).d();
            }
            return this.b;
        }
    }

    public F(java.io.File file) throws java.io.IOException {
        this(new o60.b().D(file).I());
    }

    @Override // e60.n0
    public void G2() throws H50.A, java.io.IOException {
        m0().n();
        c3();
    }

    @Override // e60.n0
    public void H2(@A50.b java.lang.String str) throws java.io.IOException {
        java.lang.String strTrim;
        if (java.util.Objects.equals(R(), str)) {
            return;
        }
        java.io.File fileB3 = b3();
        U50.C0386e0 c0386e0 = new U50.C0386e0(fileB3);
        if (!c0386e0.l()) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().T6, fileB3.getAbsolutePath()));
        }
        if (str != null) {
            try {
                strTrim = str.trim();
                if (!strTrim.isEmpty()) {
                    strTrim = strTrim + '\n';
                }
            } catch (java.lang.Throwable th) {
                c0386e0.s();
                throw th;
            }
        } else {
            strTrim = "";
        }
        c0386e0.w(e60.C0805v.b(strTrim));
        c0386e0.c();
        c0386e0.s();
    }

    @Override // e60.n0
    @A50.b
    public java.lang.String R() throws java.io.IOException {
        try {
            java.lang.String strH = v60.O.h(v60.A.d(b3()));
            if (strH != null) {
                strH = strH.trim();
                if (strH.isEmpty() || r.equals(strH)) {
                    return null;
                }
            }
            return strH;
        } catch (java.io.FileNotFoundException unused) {
            return null;
        }
    }

    @Override // e60.n0
    public java.lang.String X() {
        java.io.File fileB = B();
        if (fileB != null) {
            return fileB.getPath();
        }
        throw new java.lang.IllegalStateException();
    }

    public void Y2(java.lang.String str, boolean z, boolean z2) throws java.io.IOException {
        if (str.equals("reftable")) {
            if (this.m instanceof U50.H0) {
                a3(z, z2);
            }
        } else {
            if (!str.equals("refdir")) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Wc, str));
            }
            if (this.m instanceof U50.C0405o) {
                Z2(z, z2);
            }
        }
    }

    public void Z2(boolean z, boolean z2) throws java.io.IOException {
        java.util.List<e60.InterfaceC0783b0> listN = this.m.n();
        java.io.File file = new java.io.File(B(), e60.C0805v.P);
        if (file.exists()) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().H4, file.getName()));
        }
        java.io.File file2 = new java.io.File(B(), "refs");
        java.io.File file3 = new java.io.File(file2, "heads");
        java.io.File file4 = new java.io.File(B(), "HEAD");
        U50.C0405o c0405o = (U50.C0405o) this.m;
        file3.delete();
        file2.delete();
        file4.delete();
        U50.H0 h0 = new U50.H0(this);
        this.m = h0;
        h0.e();
        U50.M0 m0F0 = h0.f0(true);
        java.util.ArrayList<e60.InterfaceC0783b0> arrayList = new java.util.ArrayList();
        e60.C0792h c0792hZ = this.m.z();
        for (e60.InterfaceC0783b0 interfaceC0783b0 : listN) {
            if (interfaceC0783b0.i()) {
                arrayList.add(interfaceC0783b0);
            } else {
                c0792hZ.c(new org.eclipse.jgit.transport.M0(e60.M.P0(), interfaceC0783b0.a(), interfaceC0783b0.getName()));
            }
            if (z) {
                java.util.List<e60.k0> listD = c0405o.T(interfaceC0783b0.getName()).d();
                java.util.Collections.reverse(listD);
                java.util.Iterator<e60.k0> it = listD.iterator();
                while (it.hasNext()) {
                    m0F0.g(interfaceC0783b0.getName(), it.next());
                }
            }
        }
        java.lang.Throwable th = null;
        try {
            m60.O o = new m60.O(this);
            try {
                c0792hZ.i(o, e60.J.b);
                java.util.ArrayList arrayList2 = new java.util.ArrayList();
                for (org.eclipse.jgit.transport.M0 m0 : c0792hZ.k()) {
                    if (m0.p() != org.eclipse.jgit.transport.M0.a.OK) {
                        arrayList2.add(java.lang.String.valueOf(m0.o()) + ": " + m0.p());
                    }
                }
                if (!arrayList2.isEmpty()) {
                    throw new java.io.IOException(java.lang.String.format("%s: %s", P50.a.d().C4, v60.e0.f(arrayList2, org.slf4j.helpers.c.f)));
                }
                for (e60.InterfaceC0783b0 interfaceC0783b02 : arrayList) {
                    e60.i0 i0VarB = this.m.B(interfaceC0783b02.getName(), false);
                    i0VarB.E(true);
                    e60.i0.c cVarW = i0VarB.w(interfaceC0783b02.getTarget().getName());
                    if (cVarW != e60.i0.c.NEW && cVarW != e60.i0.c.NO_CHANGE) {
                        throw new java.io.IOException(java.lang.String.format("ref %s: %s", interfaceC0783b02.getName(), cVarW));
                    }
                }
                if (!z2) {
                    v60.C1758t.h(new java.io.File(B(), "reftable"), 9);
                }
                this.l.f0(e60.C0802s.a1, null, "refStorage");
                this.l.j0();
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
        }
    }

    public void a3(boolean z, boolean z2) throws java.io.IOException {
        java.io.File file = new java.io.File(B(), "reftable");
        java.io.File file2 = new java.io.File(B(), "HEAD");
        if (file.exists() && file.listFiles().length > 0) {
            throw new java.io.IOException(P50.a.d().P9);
        }
        U50.C0405o.Q(this, z);
        java.io.File file3 = new java.io.File(B(), "refs");
        java.io.File file4 = new java.io.File(B(), e60.C0805v.P);
        java.io.File file5 = new java.io.File(B(), e60.C0805v.I);
        java.util.List<java.lang.String> list = (java.util.List) m0().k().stream().map(new U50.E()).collect(java.util.stream.Collectors.toList());
        list.add("HEAD");
        if (z2) {
            v60.C1758t.H(file3, new java.io.File(B(), "refs.old"));
            if (file4.exists()) {
                v60.C1758t.H(file4, new java.io.File(B(), "packed-refs.old"));
            }
            if (file5.exists()) {
                v60.C1758t.H(file5, new java.io.File(B(), "logs.old"));
            }
            for (java.lang.String str : list) {
                v60.C1758t.H(new java.io.File(B(), str), new java.io.File(B(), java.lang.String.valueOf(str) + ".old"));
            }
        } else {
            v60.C1758t.h(file4, 4);
            v60.C1758t.g(file2);
            v60.C1758t.h(file5, 1);
            v60.C1758t.h(file3, 1);
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                new java.io.File(B(), (java.lang.String) it.next()).delete();
            }
        }
        v60.C1758t.x(file3, true);
        try {
            java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(file2);
            try {
                fileOutputStream.write(e60.C0805v.d("ref: refs/heads/.invalid"));
                fileOutputStream.close();
                v60.C1758t.c(new java.io.File(file3, "heads"));
                this.l.Z(e60.C0802s.a1, null, "refStorage", "reftable");
                this.l.Y(e60.C0802s.a, null, e60.C0802s.K, 1L);
                this.l.j0();
                this.m.d();
                this.m = new U50.C0405o(this);
            } catch (java.lang.Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } finally {
        }
    }

    @Override // e60.n0
    public void b(e60.Y y) {
        U50.T t = new U50.T(this);
        t.h0(new p60.C1432a(this));
        t.k0(y);
        t.c0(true);
        t.d0(j3());
        try {
            t.x();
        } catch (java.io.IOException | java.text.ParseException e) {
            throw new C50.p(P50.a.d().T4, e);
        }
    }

    public final java.io.File b3() {
        return new java.io.File(B(), "description");
    }

    public final void c3() throws H50.A {
        if (W0()) {
            return;
        }
        java.io.File fileA0 = a0();
        synchronized (this.o) {
            try {
                U50.G g = this.p;
                if (g == null) {
                    this.p = U50.G.n(fileA0);
                } else if (g.e(fileA0)) {
                    w1(false);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00be  */
    @Override // e60.n0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(boolean z) throws H50.A, java.io.IOException {
        boolean z2;
        o60.C1253a c1253aZ = z();
        if (c1253aZ.k0().exists()) {
            throw new java.lang.IllegalStateException(java.text.MessageFormat.format(P50.a.d().ia, B()));
        }
        v60.C1758t.z(B(), true);
        if (((e60.C0807x.e) z().q(e60.C0802s.a, null, e60.C0802s.s0, e60.C0807x.e.DOTGITONLY)) != e60.C0807x.e.FALSE && !W0() && B().getName().startsWith(".")) {
            P().c0(B(), true);
        }
        this.m.e();
        this.n.b();
        v60.C1758t.w(new java.io.File(B(), "branches"));
        v60.C1758t.w(new java.io.File(B(), e60.C0805v.y0));
        e60.i0 i0VarM2 = M2("HEAD");
        i0VarM2.c();
        i0VarM2.w("refs/heads/master");
        if (P().j0()) {
            java.io.File fileCreateTempFile = java.io.File.createTempFile("try", "execute", B());
            P().a0(fileCreateTempFile, true);
            boolean zC = P().c(fileCreateTempFile);
            P().a0(fileCreateTempFile, false);
            boolean zC2 = P().c(fileCreateTempFile);
            v60.C1758t.g(fileCreateTempFile);
            z2 = zC && !zC2;
        }
        e60.C0807x.g gVar = e60.C0807x.g.FALSE;
        if (P().k0()) {
            java.io.File file = new java.io.File(B(), "tmplink");
            try {
                P().f(file, "target");
                try {
                    v60.C1758t.g(file);
                } catch (java.io.IOException unused) {
                }
                gVar = null;
            } catch (java.io.IOException unused2) {
            }
        }
        if (gVar != null) {
            c1253aZ.Z(e60.C0802s.a, null, e60.C0802s.Q, gVar.name().toLowerCase(java.util.Locale.ROOT));
        }
        c1253aZ.X(e60.C0802s.a, null, e60.C0802s.K, 0);
        c1253aZ.V(e60.C0802s.a, null, e60.C0802s.I, z2);
        if (z) {
            c1253aZ.V(e60.C0802s.a, null, e60.C0802s.F, true);
        }
        c1253aZ.V(e60.C0802s.a, null, e60.C0802s.J, !z);
        if (v60.g0.i().v()) {
            c1253aZ.V(e60.C0802s.a, null, e60.C0802s.u0, true);
        }
        if (!z) {
            java.io.File fileI0 = I0();
            if (!B().getParentFile().equals(fileI0)) {
                c1253aZ.Z(e60.C0802s.a, null, e60.C0802s.L, I0().getAbsolutePath());
                U50.C0386e0 c0386e0 = new U50.C0386e0(new java.io.File(fileI0, ".git"));
                try {
                    if (c0386e0.l()) {
                        c0386e0.w(e60.C0805v.b(e60.C0805v.w0 + B().getAbsolutePath()));
                        c0386e0.c();
                    }
                } finally {
                    c0386e0.s();
                }
            }
        }
        c1253aZ.j0();
    }

    public final java.util.Set<e60.M> d3(java.util.Set<U50.C0388f0.a.C0068a> set) {
        java.util.HashSet hashSet = new java.util.HashSet();
        java.util.Set<U50.C0388f0.a.C0068a> setX = this.n.x(set);
        for (U50.C0388f0.a aVar : this.n.P()) {
            if ((aVar instanceof U50.C0388f0.b) && !setX.contains(aVar.b())) {
                U50.F f = ((U50.C0388f0.b) aVar).b;
                for (e60.InterfaceC0783b0 interfaceC0783b0 : f.s().values()) {
                    if (interfaceC0783b0.a() != null) {
                        hashSet.add(interfaceC0783b0.a());
                    }
                    if (interfaceC0783b0.d() != null) {
                        hashSet.add(interfaceC0783b0.d());
                    }
                }
                hashSet.addAll(f.d3(setX));
            }
        }
        return hashSet;
    }

    @Override // e60.n0
    public D50.e e() {
        return new U50.F.a(this);
    }

    @Override // e60.n0
    /* renamed from: e3, reason: merged with bridge method [inline-methods] */
    public o60.C1253a z() {
        try {
            v60.g0.i().s();
            if (this.l.m0()) {
                h3();
            }
            return this.l;
        } catch (H50.C0246g | java.io.IOException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    @Override // e60.n0
    /* renamed from: f3, reason: merged with bridge method [inline-methods] */
    public U50.C0388f0 l0() {
        return this.n;
    }

    public java.io.File g3() {
        return this.n.l();
    }

    public final void h3() throws java.io.IOException {
        try {
            this.l.i0();
        } catch (H50.C0246g e) {
            throw new java.io.IOException(P50.a.d().Xc, e);
        }
    }

    public void i3(java.io.File file) throws java.io.IOException {
        this.n.u(file);
    }

    public final boolean j3() {
        return z().p(e60.C0802s.l, e60.C0802s.y0, true);
    }

    @Override // e60.n0
    public e60.g0 m0() {
        return this.m;
    }

    @Override // e60.n0
    public e60.l0 o0(java.lang.String str) throws java.io.IOException {
        e60.g0 g0Var = this.m;
        if (g0Var instanceof U50.C0405o) {
            return ((U50.C0405o) g0Var).T(str);
        }
        e60.InterfaceC0783b0 interfaceC0783b0J = j(str);
        if (interfaceC0783b0J == null) {
            return null;
        }
        return new U50.L0(this, interfaceC0783b0J.getName());
    }

    @Override // e60.n0
    public java.util.Set<e60.M> r() {
        return d3(null);
    }

    @Override // e60.n0
    public void w1(boolean z) {
        synchronized (this.o) {
            this.p = U50.G.n(a0());
        }
        o(new I50.c(z));
    }

    public F(java.lang.String str) throws java.io.IOException {
        this(new java.io.File(str));
    }

    public F(e60.C0790f c0790f) throws java.io.IOException {
        super(c0790f);
        this.o = new java.lang.Object();
        try {
            o60.C1253a c1253a = new o60.C1253a(v60.g0.i().s(), P().P(B(), "config"), P());
            this.l = c1253a;
            h3();
            c1253a.a(new I50.b() { // from class: U50.D
                @Override // I50.b
                public final void d(I50.a aVar) {
                    this.a.o(aVar);
                }
            });
            long jV = z().v(e60.C0802s.a, null, e60.C0802s.K, 0L);
            java.lang.String strG = c1253a.G(e60.C0802s.a1, null, "refStorage");
            if (jV >= 1 && strG != null) {
                if (v60.e0.d(strG, "reftable")) {
                    this.m = new U50.C0405o(this);
                } else if (v60.e0.d(strG, e60.C0802s.d1)) {
                    this.m = new Y50.e(this, new U50.H0(this));
                } else {
                    throw new java.io.IOException(P50.a.d().Xc);
                }
            } else {
                this.m = new U50.H0(this);
            }
            U50.C0388f0 c0388f0 = new U50.C0388f0(c1253a, c0790f.o(), c0790f.j(), P(), new java.io.File(B(), "shallow"));
            this.n = c0388f0;
            if (c0388f0.c() && jV > 1) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Yc, java.lang.Long.valueOf(jV)));
            }
            if (W0()) {
                return;
            }
            this.p = U50.G.n(a0());
        } catch (H50.C0246g e) {
            q.b(e.getMessage(), e);
            throw new java.io.IOException(e.getMessage(), e);
        }
    }
}
