package B50;

/* renamed from: B50.m, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0207m extends B50.t0<B50.C0207m, B50.B> {
    public java.lang.String f;
    public java.io.File g;
    public java.io.File h;
    public boolean i;
    public v60.AbstractC1745f j;
    public java.lang.String k;
    public java.lang.String l;
    public e60.Y m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public java.util.Collection<java.lang.String> r;
    public B50.C0207m.a s;
    public boolean t;
    public boolean u;
    public B50.C0207m.b v;
    public org.eclipse.jgit.transport.EnumC1348l1 w;

    /* renamed from: B50.m$a */
    public interface a {
        void a(java.util.Collection<java.lang.String> collection);

        void b(e60.AbstractC0782b abstractC0782b, java.lang.String str);

        void c(java.lang.String str);
    }

    /* renamed from: B50.m$b */
    public enum b {
        MULTIPLE_BRANCHES,
        ALL_BRANCHES,
        MIRROR;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static B50.C0207m.b[] valuesCustom() {
            B50.C0207m.b[] bVarArrValuesCustom = values();
            int length = bVarArrValuesCustom.length;
            B50.C0207m.b[] bVarArr = new B50.C0207m.b[length];
            java.lang.System.arraycopy(bVarArrValuesCustom, 0, bVarArr, 0, length);
            return bVarArr;
        }
    }

    public C0207m() {
        super(null);
        this.k = e60.C0805v.j0;
        this.l = "HEAD";
        this.m = e60.J.b;
    }

    public static void Q(java.io.File file, java.io.File file2, boolean z) throws java.lang.IllegalStateException {
        if (file != null) {
            if (file.exists() && !file.isDirectory()) {
                throw new java.lang.IllegalStateException(java.text.MessageFormat.format(P50.a.d().o5, file));
            }
            if (file2 != null && file2.exists() && !file2.isDirectory()) {
                throw new java.lang.IllegalStateException(java.text.MessageFormat.format(P50.a.d().p5, file2));
            }
            if (z) {
                if (file2 != null && !file2.equals(file)) {
                    throw new java.lang.IllegalStateException(java.text.MessageFormat.format(P50.a.d().n5, file2, file));
                }
            } else if (file2 != null && file2.equals(file)) {
                throw new java.lang.IllegalStateException(java.text.MessageFormat.format(P50.a.d().q5, file2, file));
            }
        }
    }

    public static boolean w(java.io.File file) {
        java.io.File[] fileArrListFiles;
        return (file == null || !file.exists() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) ? false : true;
    }

    public B50.C0207m A(java.lang.String str) {
        if (str == null) {
            str = "HEAD";
        }
        this.l = str;
        return this;
    }

    public B50.C0207m B(java.util.Collection<java.lang.String> collection) {
        this.r = collection;
        return this;
    }

    public B50.C0207m C(B50.C0207m.a aVar) {
        this.s = aVar;
        return this;
    }

    public B50.C0207m D(boolean z) {
        this.n = z;
        return this;
    }

    public B50.C0207m E(boolean z) {
        this.p = z;
        return this;
    }

    public B50.C0207m F(java.io.File file) {
        Q(file, this.h, this.i);
        this.g = file;
        return this;
    }

    public final void G() throws java.lang.IllegalStateException {
        if (this.o) {
            this.v = B50.C0207m.b.MIRROR;
            z(true);
        } else {
            if (this.n) {
                this.v = B50.C0207m.b.ALL_BRANCHES;
                return;
            }
            java.util.Collection<java.lang.String> collection = this.r;
            if (collection == null || collection.isEmpty()) {
                this.v = B50.C0207m.b.ALL_BRANCHES;
            } else {
                this.v = B50.C0207m.b.MULTIPLE_BRANCHES;
            }
        }
    }

    public B50.C0207m H(v60.AbstractC1745f abstractC1745f) {
        this.j = abstractC1745f;
        return this;
    }

    public B50.C0207m I(java.io.File file) {
        Q(this.g, file, this.i);
        this.h = file;
        return this;
    }

    public B50.C0207m J(boolean z) {
        this.o = z;
        return this;
    }

    public B50.C0207m K(boolean z) {
        this.q = z;
        return this;
    }

    public B50.C0207m L() {
        return O(org.eclipse.jgit.transport.EnumC1348l1.NO_TAGS);
    }

    public B50.C0207m M(e60.Y y) {
        if (y == null) {
            y = e60.J.b;
        }
        this.m = y;
        return this;
    }

    public B50.C0207m N(java.lang.String str) {
        if (str == null) {
            str = e60.C0805v.j0;
        }
        this.k = str;
        return this;
    }

    public B50.C0207m O(org.eclipse.jgit.transport.EnumC1348l1 enumC1348l1) {
        this.w = enumC1348l1;
        return this;
    }

    public B50.C0207m P(java.lang.String str) {
        this.f = str;
        return this;
    }

    public void R(org.eclipse.jgit.transport.G1 g1) throws java.lang.IllegalStateException {
        if (this.g == null && this.h == null) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(g1.f()));
            sb.append(this.i ? ".git" : "");
            this.g = new java.io.File(sb.toString());
        }
        java.io.File file = this.g;
        boolean z = false;
        this.t = file != null && file.exists();
        java.io.File file2 = this.h;
        if (file2 != null && file2.exists()) {
            z = true;
        }
        this.u = z;
        Q(this.g, this.h, this.i);
        if (w(this.g)) {
            throw new C50.p(java.text.MessageFormat.format(P50.a.d().o1, this.g.getName()));
        }
        if (w(this.h)) {
            throw new C50.p(java.text.MessageFormat.format(P50.a.d().o1, this.h.getName()));
        }
    }

    public final void l(e60.n0 n0Var, e60.InterfaceC0783b0 interfaceC0783b0) throws java.io.IOException {
        java.lang.String strI2 = e60.n0.I2(interfaceC0783b0.getName());
        n0Var.z().Z(e60.C0802s.b, strI2, "remote", this.k);
        n0Var.z().Z(e60.C0802s.b, strI2, "merge", interfaceC0783b0.getName());
        java.lang.String strG = n0Var.z().G(e60.C0802s.b, null, e60.C0802s.c0);
        if (e60.C0802s.i0.equals(strG) || "remote".equals(strG)) {
            n0Var.z().W(e60.C0802s.b, strI2, "rebase", e60.C0798n.a.REBASE);
        }
        n0Var.z().j0();
    }

    public final java.util.List<org.eclipse.jgit.transport.V0> m(B50.C0207m.b bVar, java.lang.String str) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (bVar == B50.C0207m.b.MIRROR) {
            arrayList.add(new org.eclipse.jgit.transport.V0().v(true).x("refs/*", "refs/*"));
        } else {
            org.eclipse.jgit.transport.V0 v0X = new org.eclipse.jgit.transport.V0().v(true).x("refs/heads/*", java.lang.String.valueOf(this.i ? e60.C0805v.B : e60.C0805v.C + str + '/') + '*');
            if (bVar == B50.C0207m.b.MULTIPLE_BRANCHES) {
                org.eclipse.jgit.transport.V0 v0X2 = new org.eclipse.jgit.transport.V0().v(true).x("refs/tags/*", "refs/tags/*");
                for (java.lang.String str2 : this.r) {
                    if (v0X.t(str2)) {
                        arrayList.add(v0X.g(str2));
                    } else if (v0X2.t(str2)) {
                        arrayList.add(v0X2.g(str2));
                    }
                }
            } else {
                arrayList.add(v0X);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0058 A[Catch: all -> 0x0051, TRY_ENTER, TryCatch #2 {all -> 0x0051, blocks: (B:4:0x0022, B:25:0x0058, B:26:0x005b, B:27:0x005e, B:30:0x0062, B:31:0x0065, B:32:0x007d, B:35:0x0081, B:36:0x0084, B:37:0x0090), top: B:43:0x0022, inners: #7, #9, #7 }] */
    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public B50.B call() throws java.lang.Throwable {
        try {
            org.eclipse.jgit.transport.G1 g1 = new org.eclipse.jgit.transport.G1(this.f);
            R(g1);
            G();
            e60.n0 n0VarV = v();
            java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: B50.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.x();
                }
            });
            java.lang.Runtime.getRuntime().addShutdownHook(thread);
            try {
                try {
                    try {
                        org.eclipse.jgit.transport.F fS = s(n0VarV, g1);
                        java.lang.Runtime.getRuntime().removeShutdownHook(thread);
                        if (!this.q) {
                            try {
                                o(n0VarV, fS);
                            } catch (C50.AbstractC0228i e) {
                                e = e;
                                n0VarV.close();
                                throw e;
                            } catch (java.io.IOException e2) {
                                n0VarV.close();
                                throw new C50.p(e2.getMessage(), e2);
                            } catch (java.lang.RuntimeException e3) {
                                e = e3;
                                n0VarV.close();
                                throw e;
                            }
                        }
                        return new B50.B(n0VarV, true);
                    } catch (java.lang.Throwable th) {
                        java.lang.Runtime.getRuntime().removeShutdownHook(thread);
                        throw th;
                    }
                } catch (java.lang.RuntimeException e4) {
                    e = e4;
                    if (n0VarV != null) {
                        n0VarV.close();
                    }
                    x();
                    throw e;
                } catch (java.net.URISyntaxException e5) {
                    if (n0VarV != null) {
                        n0VarV.close();
                    }
                    x();
                    throw new C50.n(java.text.MessageFormat.format(P50.a.d().p6, this.k), e5);
                }
            } catch (C50.AbstractC0228i e6) {
                e = e6;
                if (n0VarV != null) {
                }
                x();
                throw e;
            } catch (java.io.IOException e7) {
                if (n0VarV != null) {
                    n0VarV.close();
                }
                x();
                throw new C50.p(e7.getMessage(), e7);
            }
        } catch (java.net.URISyntaxException e8) {
            throw new C50.n(java.text.MessageFormat.format(P50.a.d().z6, this.f), e8);
        }
    }

    public final void o(e60.n0 n0Var, org.eclipse.jgit.transport.F f) throws C50.AbstractC0228i, java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0C;
        if (!this.l.equals("HEAD") || (interfaceC0783b0C = t(f)) == null) {
            interfaceC0783b0C = null;
        }
        if (interfaceC0783b0C == null) {
            interfaceC0783b0C = f.c(this.l);
            if (interfaceC0783b0C == null) {
                interfaceC0783b0C = f.c(e60.C0805v.B + this.l);
            }
            if (interfaceC0783b0C == null) {
                interfaceC0783b0C = f.c(e60.C0805v.D + this.l);
            }
        }
        if (interfaceC0783b0C == null || interfaceC0783b0C.a() == null) {
            return;
        }
        if (interfaceC0783b0C.getName().startsWith(e60.C0805v.B)) {
            e60.i0 i0VarM2 = n0Var.M2("HEAD");
            i0VarM2.c();
            i0VarM2.w(interfaceC0783b0C.getName());
            l(n0Var, interfaceC0783b0C);
        }
        m60.F fY = y(n0Var, interfaceC0783b0C);
        e60.i0 i0VarN2 = n0Var.N2("HEAD", !interfaceC0783b0C.getName().startsWith(e60.C0805v.B));
        i0VarN2.F(fY.U0());
        i0VarN2.g();
        if (this.i) {
            return;
        }
        G50.g gVar = new G50.g(n0Var, n0Var.g1(), fY.z1());
        gVar.H(this.m);
        gVar.d();
        if (this.p) {
            q(n0Var);
        }
    }

    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void x() {
        try {
            java.io.File file = this.g;
            if (file != null) {
                if (this.t) {
                    r(file);
                } else {
                    v60.C1758t.h(file, 13);
                }
            }
            java.io.File file2 = this.h;
            if (file2 != null) {
                if (this.u) {
                    r(file2);
                } else {
                    v60.C1758t.h(file2, 13);
                }
            }
        } catch (java.io.IOException unused) {
        }
    }

    public final void q(e60.n0 n0Var) throws C50.AbstractC0228i, java.io.IOException {
        java.util.Collection<java.lang.String> collectionCall = new B50.o0(n0Var).call();
        if (collectionCall.isEmpty()) {
            return;
        }
        B50.C0207m.a aVar = this.s;
        if (aVar != null) {
            aVar.a(collectionCall);
        }
        B50.r0 r0Var = new B50.r0(n0Var);
        e(r0Var);
        r0Var.q(this.m);
        r0Var.n(this.s);
        if (r0Var.call().isEmpty()) {
            return;
        }
        q60.C1462d c1462dB = q60.C1462d.b(n0Var);
        while (c1462dB.F0()) {
            java.lang.Throwable th = null;
            try {
                e60.n0 n0VarV = c1462dB.V();
                if (n0VarV != null) {
                    try {
                        q(n0VarV);
                    } catch (java.lang.Throwable th2) {
                        th = th2;
                        n0VarV.close();
                        throw th;
                    }
                }
                if (n0VarV != null) {
                    n0VarV.close();
                }
            } finally {
            }
        }
    }

    public final void r(java.io.File file) throws java.io.IOException {
        java.io.File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (java.io.File file2 : fileArrListFiles) {
            v60.C1758t.h(file2, 13);
        }
    }

    public final org.eclipse.jgit.transport.F s(e60.n0 n0Var, org.eclipse.jgit.transport.G1 g1) throws C50.AbstractC0228i, java.net.URISyntaxException, java.io.IOException {
        org.eclipse.jgit.transport.W0 w0 = new org.eclipse.jgit.transport.W0(n0Var.z(), this.k);
        w0.d(g1);
        B50.C0207m.b bVar = this.v;
        boolean z = bVar == B50.C0207m.b.ALL_BRANCHES || bVar == B50.C0207m.b.MIRROR;
        w0.x(m(bVar, w0.getName()));
        w0.y(this.v == B50.C0207m.b.MIRROR);
        org.eclipse.jgit.transport.EnumC1348l1 enumC1348l1 = this.w;
        if (enumC1348l1 != null) {
            w0.A(enumC1348l1);
        }
        w0.D(n0Var.z());
        n0Var.z().j0();
        B50.C0219z c0219z = new B50.C0219z(n0Var);
        c0219z.G(this.k);
        c0219z.B(this.m);
        org.eclipse.jgit.transport.EnumC1348l1 enumC1348l12 = this.w;
        if (enumC1348l12 != null) {
            c0219z.I(enumC1348l12);
        } else {
            c0219z.I(z ? org.eclipse.jgit.transport.EnumC1348l1.FETCH_TAGS : org.eclipse.jgit.transport.EnumC1348l1.AUTO_FOLLOW);
        }
        e(c0219z);
        return c0219z.call();
    }

    public final e60.InterfaceC0783b0 t(org.eclipse.jgit.transport.F f) {
        e60.InterfaceC0783b0 interfaceC0783b0C = f.c("HEAD");
        e60.M mA = interfaceC0783b0C != null ? interfaceC0783b0C.a() : null;
        if (mA == null) {
            return null;
        }
        if (interfaceC0783b0C != null && interfaceC0783b0C.i()) {
            return interfaceC0783b0C.getTarget();
        }
        e60.InterfaceC0783b0 interfaceC0783b0C2 = f.c("refs/heads/master");
        if (mA.w(interfaceC0783b0C2 != null ? interfaceC0783b0C2.a() : null)) {
            return interfaceC0783b0C2;
        }
        for (e60.InterfaceC0783b0 interfaceC0783b0 : f.d()) {
            if (interfaceC0783b0.getName().startsWith(e60.C0805v.B) && mA.w(interfaceC0783b0.a())) {
                return interfaceC0783b0;
            }
        }
        return null;
    }

    @A50.b
    public java.io.File u() {
        return this.g;
    }

    public final e60.n0 v() throws java.lang.IllegalStateException, C50.AbstractC0228i {
        B50.D dV = B50.B.V();
        dV.b(this.i);
        v60.AbstractC1745f abstractC1745f = this.j;
        if (abstractC1745f != null) {
            dV.e(abstractC1745f);
        }
        java.io.File file = this.g;
        if (file != null) {
            dV.c(file);
        }
        java.io.File file2 = this.h;
        if (file2 != null) {
            dV.f(file2);
        }
        return dV.call().R();
    }

    public final m60.F y(e60.n0 n0Var, e60.InterfaceC0783b0 interfaceC0783b0) throws java.io.IOException {
        try {
            m60.O o = new m60.O(n0Var);
            try {
                return o.D2(interfaceC0783b0.a());
            } finally {
                o.close();
            }
        } finally {
        }
    }

    public B50.C0207m z(boolean z) throws java.lang.IllegalStateException {
        Q(this.g, this.h, z);
        this.i = z;
        return this;
    }
}
