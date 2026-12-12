package K50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c extends B50.C<m60.F> {
    public static final java.lang.String r = "/";
    public static volatile /* synthetic */ int[] s;
    public static final /* synthetic */ boolean t = false;
    public java.lang.String c;
    public java.lang.String d;
    public java.net.URI e;
    public java.lang.String f;
    public java.lang.String g;
    public java.lang.String h;
    public boolean i;
    public boolean j;
    public boolean k;
    public e60.X l;
    public K50.c.d m;
    public java.io.InputStream n;
    public K50.b.a o;
    public boolean p;
    public e60.Y q;

    public static class a implements K50.c.d {
        @Override // K50.c.d
        public e60.M a(java.lang.String str, java.lang.String str2) throws C50.AbstractC0228i {
            e60.InterfaceC0783b0 interfaceC0783b0I = e60.g0.i(B50.B.k0().o(str).l(), str2);
            if (interfaceC0783b0I != null) {
                return interfaceC0783b0I.a();
            }
            return null;
        }

        @Override // K50.c.d
        public K50.c.C0045c c(java.lang.String str, java.lang.String str2, java.lang.String str3) throws C50.AbstractC0228i, java.io.IOException {
            java.lang.Throwable th = null;
            java.io.File fileE = v60.C1758t.e("jgit_", ".git", null);
            try {
                B50.B bCall = B50.B.w().z(true).F(fileE).P(str).call();
                try {
                    e60.n0 n0VarR = bCall.R();
                    e60.M mA = a(str, str2);
                    if (mA == null) {
                        throw new C50.m(java.text.MessageFormat.format(P50.a.d().O9, str2));
                    }
                    t60.C1601g c1601gG = t60.C1601g.g(n0VarR, str3, n0VarR.F1(mA).z1());
                    K50.c.C0045c c0045c = new K50.c.C0045c(c1601gG.a0().V(c1601gG.V(0)).f(Integer.MAX_VALUE), c1601gG.z(0));
                    bCall.close();
                    v60.C1758t.h(fileE, 1);
                    return c0045c;
                } finally {
                }
            } catch (java.lang.Throwable th2) {
                if (0 == 0) {
                    throw th2;
                }
                if (null != th2) {
                    try {
                        th.addSuppressed(th2);
                    } catch (java.lang.Throwable th3) {
                        v60.C1758t.h(fileE, 1);
                        throw th3;
                    }
                }
                throw null;
            }
        }
    }

    public static class b extends C50.AbstractC0228i {
        public b(java.lang.Throwable th) {
            super(L50.a.d().j, th);
        }
    }

    /* renamed from: K50.c$c, reason: collision with other inner class name */
    public static final class C0045c {

        @A50.a
        public final byte[] a;

        @A50.a
        public final e60.AbstractC0773A b;

        public C0045c(@A50.a byte[] bArr, @A50.a e60.AbstractC0773A abstractC0773A) {
            java.util.Objects.requireNonNull(bArr);
            this.a = bArr;
            java.util.Objects.requireNonNull(abstractC0773A);
            this.b = abstractC0773A;
        }

        @A50.a
        public byte[] a() {
            return this.a;
        }

        @A50.a
        public e60.AbstractC0773A b() {
            return this.b;
        }
    }

    public interface d {
        @A50.b
        e60.M a(java.lang.String str, java.lang.String str2) throws C50.AbstractC0228i;

        @java.lang.Deprecated
        default byte[] b(java.lang.String str, java.lang.String str2, java.lang.String str3) throws C50.AbstractC0228i, java.io.IOException {
            return c(str, str2, str3).a();
        }

        @A50.a
        K50.c.C0045c c(java.lang.String str, java.lang.String str2, java.lang.String str3) throws C50.AbstractC0228i, java.io.IOException;
    }

    public static class e extends C50.AbstractC0228i {
        public e(java.lang.String str) {
            super(java.text.MessageFormat.format(L50.a.d().i, str));
        }
    }

    public c(e60.n0 n0Var) {
        super(n0Var);
        this.h = "HEAD";
        this.i = true;
        this.j = true;
        this.k = true;
        this.p = false;
    }

    public static /* synthetic */ int[] e() {
        int[] iArr = s;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[e60.i0.c.valuesCustom().length];
        try {
            iArr2[e60.i0.c.FAST_FORWARD.ordinal()] = 6;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[e60.i0.c.FORCED.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[e60.i0.c.IO_FAILURE.ordinal()] = 9;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[e60.i0.c.LOCK_FAILURE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[e60.i0.c.NEW.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        try {
            iArr2[e60.i0.c.NOT_ATTEMPTED.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused6) {
        }
        try {
            iArr2[e60.i0.c.NO_CHANGE.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused7) {
        }
        try {
            iArr2[e60.i0.c.REJECTED.ordinal()] = 7;
        } catch (java.lang.NoSuchFieldError unused8) {
        }
        try {
            iArr2[e60.i0.c.REJECTED_CURRENT_BRANCH.ordinal()] = 8;
        } catch (java.lang.NoSuchFieldError unused9) {
        }
        try {
            iArr2[e60.i0.c.REJECTED_MISSING_OBJECT.ordinal()] = 11;
        } catch (java.lang.NoSuchFieldError unused10) {
        }
        try {
            iArr2[e60.i0.c.REJECTED_OTHER_REASON.ordinal()] = 12;
        } catch (java.lang.NoSuchFieldError unused11) {
        }
        try {
            iArr2[e60.i0.c.RENAMED.ordinal()] = 10;
        } catch (java.lang.NoSuchFieldError unused12) {
        }
        s = iArr2;
        return iArr2;
    }

    public static java.lang.String h(java.lang.String str, e60.n0 n0Var) throws java.io.IOException {
        if (e60.M.L0(str)) {
            return str;
        }
        e60.InterfaceC0783b0 interfaceC0783b0G = n0Var.g("refs/remotes/origin/" + str);
        return interfaceC0783b0G != null ? interfaceC0783b0G.getName() : str;
    }

    public static java.net.URI i(java.net.URI uri, java.net.URI uri2) {
        java.lang.String strSubstring;
        if (!java.util.Objects.equals(uri.getHost(), uri2.getHost())) {
            return uri2;
        }
        java.lang.String path = uri.normalize().getPath();
        java.lang.String path2 = uri2.normalize().getPath();
        if (path.startsWith(r) != path2.startsWith(r)) {
            return uri2;
        }
        while (path.startsWith(r)) {
            path = path.substring(1);
        }
        while (path2.startsWith(r)) {
            path2 = path2.substring(1);
        }
        if (path.indexOf(47) == -1 || path2.indexOf(47) == -1) {
            path = "prefix/" + path;
            path2 = "prefix/" + path2;
        }
        int i = 0;
        if (!path.endsWith(r)) {
            path = path.substring(0, path.lastIndexOf(47));
        }
        if (path2.endsWith(r)) {
            strSubstring = "";
        } else {
            strSubstring = path2.substring(path2.lastIndexOf(47) + 1, path2.length());
            path2 = path2.substring(0, path2.lastIndexOf(47));
        }
        java.lang.String str = strSubstring;
        java.lang.String[] strArrSplit = path.split(r);
        java.lang.String[] strArrSplit2 = path2.split(r);
        while (i < strArrSplit.length && i < strArrSplit2.length && strArrSplit[i].equals(strArrSplit2[i])) {
            i++;
        }
        java.util.StringJoiner stringJoiner = new java.util.StringJoiner(r);
        for (int i2 = i; i2 < strArrSplit.length; i2++) {
            stringJoiner.add(Y50.c.d);
        }
        while (i < strArrSplit2.length) {
            stringJoiner.add(strArrSplit2[i]);
            i++;
        }
        stringJoiner.add(str);
        return java.net.URI.create(stringJoiner.toString());
    }

    public final void f(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.util.List<K50.d.a> list, java.util.List<K50.d.b> list2, B50.B b2) throws java.lang.Throwable {
        if (!list2.isEmpty()) {
            throw new java.lang.UnsupportedOperationException(P50.a.d().Q7);
        }
        B50.l0 l0VarO = b2.O1().l(str).m(str3).o(str2);
        e60.Y y = this.q;
        if (y != null) {
            l0VarO.n(y);
        }
        e60.n0 n0VarCall = l0VarO.call();
        if (str4 != null) {
            try {
                B50.B b3 = new B50.B(n0VarCall);
                try {
                    b3.o().B(h(str4, n0VarCall)).call();
                    b3.close();
                    n0VarCall.close();
                    b2.a().e(str3).call();
                } catch (java.lang.Throwable th) {
                    b3.close();
                    throw th;
                }
            } finally {
            }
        }
        for (K50.d.a aVar : list) {
            aVar.a();
            b2.a().e(aVar.d).call();
        }
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public m60.F call() throws java.lang.Throwable {
        java.lang.Throwable th;
        java.lang.Throwable th2;
        e60.M mA;
        java.util.Iterator<K50.d> it;
        java.lang.String strE;
        a();
        if (this.d == null) {
            this.d = "";
        }
        if (this.n == null) {
            java.lang.String str = this.c;
            if (str == null || str.length() == 0) {
                throw new java.lang.IllegalArgumentException(P50.a.d().X8);
            }
            try {
                this.n = new java.io.FileInputStream(this.c);
            } catch (java.io.IOException e2) {
                throw new java.lang.IllegalArgumentException(P50.a.d().X8, e2);
            }
        }
        try {
            try {
                K50.b bVar = new K50.b(this.o, this.c, this.g, this.d, this.f, this.a);
                bVar.h(this.n);
                java.util.List<K50.d> listB = bVar.b();
                if (this.a.W0()) {
                    if (this.l == null) {
                        this.l = new e60.X(this.a);
                    }
                    if (this.m == null) {
                        this.m = new K50.c.a();
                    }
                    java.util.List<K50.d> listJ = j(listB);
                    G50.d dVarB = G50.d.B();
                    G50.f fVarC = dVarB.c();
                    e60.T tK1 = this.a.k1();
                    try {
                        m60.O o = new m60.O(this.a);
                        try {
                            e60.r rVar = new e60.r();
                            java.lang.StringBuilder sb = new java.lang.StringBuilder();
                            java.util.Iterator<K50.d> it2 = listJ.iterator();
                            while (it2.hasNext()) {
                                K50.d next = it2.next();
                                java.lang.String name = next.getName();
                                java.lang.String path = next.getPath();
                                java.lang.String strV = next.v();
                                if (e60.M.L0(next.u())) {
                                    mA = e60.M.J0(next.u());
                                } else {
                                    mA = this.m.a(strV, next.u());
                                    if (mA == null && !this.p) {
                                        throw new K50.c.e(strV);
                                    }
                                    if (this.i) {
                                        rVar.Z(e60.C0802s.j, name, e60.C0802s.b, next.u());
                                    }
                                    if (this.k && next.r() != null) {
                                        rVar.V(e60.C0802s.j, name, "shallow", true);
                                    }
                                }
                                if (this.j) {
                                    java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
                                    sb2.append(r);
                                    sb2.append(path);
                                    for (java.lang.String str2 : next.o()) {
                                        java.util.Iterator<K50.d> it3 = it2;
                                        sb2.append(org.eclipse.jgit.transport.M.c);
                                        sb2.append(str2);
                                        it2 = it3;
                                        dVarB = dVarB;
                                    }
                                    it = it2;
                                    sb2.append(b60.C0535b.h);
                                    sb.append(sb2.toString());
                                } else {
                                    it = it2;
                                }
                                G50.d dVar = dVarB;
                                java.net.URI uriCreate = java.net.URI.create(strV);
                                java.net.URI uri = this.e;
                                if (uri != null) {
                                    uriCreate = i(uri, uriCreate);
                                }
                                rVar.Z(e60.C0802s.j, name, "path", path);
                                rVar.Z(e60.C0802s.j, name, "url", uriCreate.toString());
                                if (mA != null) {
                                    G50.j jVar = new G50.j(path);
                                    jVar.N(mA);
                                    jVar.I(e60.AbstractC0773A.n);
                                    fVarC.k(jVar);
                                    for (K50.d.a aVar : next.n()) {
                                        K50.c.C0045c c0045cC = this.m.c(strV, next.u(), aVar.c);
                                        e60.M mJ = tK1.j(3, c0045cC.a());
                                        G50.j jVar2 = new G50.j(aVar.d);
                                        jVar2.N(mJ);
                                        jVar2.I(c0045cC.b());
                                        fVarC.k(jVar2);
                                    }
                                    for (K50.d.b bVar2 : next.p()) {
                                        if (bVar2.d.contains(r)) {
                                            java.lang.String str3 = bVar2.d;
                                            strE = v60.C1758t.E(str3.substring(0, str3.lastIndexOf(47)), java.lang.String.valueOf(next.getPath()) + r + bVar2.c);
                                        } else {
                                            strE = java.lang.String.valueOf(next.getPath()) + r + bVar2.c;
                                        }
                                        e60.M mJ2 = tK1.j(3, strE.getBytes(java.nio.charset.StandardCharsets.UTF_8));
                                        G50.j jVar3 = new G50.j(bVar2.d);
                                        jVar3.N(mJ2);
                                        jVar3.I(e60.AbstractC0773A.k);
                                        fVarC.k(jVar3);
                                    }
                                }
                                it2 = it;
                                dVarB = dVar;
                            }
                            java.lang.String strC0 = rVar.c0();
                            G50.j jVar4 = new G50.j(e60.C0805v.u0);
                            java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.UTF_8;
                            jVar4.N(tK1.j(3, strC0.getBytes(charset)));
                            e60.AbstractC0773A abstractC0773A = e60.AbstractC0773A.l;
                            jVar4.I(abstractC0773A);
                            fVarC.k(jVar4);
                            if (this.j) {
                                G50.j jVar5 = new G50.j(e60.C0805v.o0);
                                jVar5.N(tK1.j(3, sb.toString().getBytes(charset)));
                                jVar5.I(abstractC0773A);
                                fVarC.k(jVar5);
                            }
                            fVarC.e();
                            e60.M mS = dVarB.S(tK1);
                            e60.M mA2 = this.a.A2(java.lang.String.valueOf(this.h) + "^{commit}");
                            if (mA2 != null && o.D2(mA2).z1().U0().w(mS)) {
                                m60.F fD2 = o.D2(mA2);
                                o.close();
                                return fD2;
                            }
                            e60.C0801q c0801q = new e60.C0801q();
                            c0801q.t(mS);
                            if (mA2 != null) {
                                c0801q.s(mA2);
                            }
                            c0801q.j(this.l);
                            c0801q.k(this.l);
                            c0801q.o(L50.a.d().k);
                            e60.M mR = tK1.r(c0801q);
                            tK1.flush();
                            e60.i0 i0VarM2 = this.a.M2(this.h);
                            i0VarM2.F(mR);
                            if (mA2 == null) {
                                mA2 = e60.M.P0();
                            }
                            i0VarM2.C(mA2);
                            e60.i0.c cVarN = i0VarM2.N(o);
                            int i = e()[cVarN.ordinal()];
                            if (i != 2) {
                                if (i == 4 || i == 5 || i == 6) {
                                    m60.F fD22 = o.D2(mR);
                                    o.close();
                                    return fD22;
                                }
                                if (i != 7) {
                                    throw new C50.p(java.text.MessageFormat.format(P50.a.d().xd, this.h, mR.Q(), cVarN));
                                }
                            }
                            throw new C50.C0224e(java.text.MessageFormat.format(P50.a.d().C0, this.h), i0VarM2.m(), cVarN);
                        } catch (java.lang.Throwable th3) {
                            th2 = th3;
                            try {
                                o.close();
                                throw th2;
                            } catch (java.lang.Throwable th4) {
                                th = th4;
                                if (th2 == null) {
                                    throw th;
                                }
                                if (th2 == th) {
                                    throw th2;
                                }
                                try {
                                    th2.addSuppressed(th);
                                    throw th2;
                                } catch (C50.AbstractC0228i e3) {
                                    e = e3;
                                    throw new K50.c.b(e);
                                } catch (java.io.IOException e4) {
                                    e = e4;
                                    throw new K50.c.b(e);
                                }
                            }
                        }
                    } catch (java.lang.Throwable th5) {
                        th = th5;
                        th2 = null;
                    }
                } else {
                    try {
                        B50.B b2 = new B50.B(this.a);
                        try {
                            for (K50.d dVar2 : listB) {
                                f(dVar2.getName(), dVar2.v(), dVar2.getPath(), dVar2.u(), dVar2.n(), dVar2.p(), b2);
                            }
                            m60.F fCall = b2.x().B(L50.a.d().k).call();
                            b2.close();
                            return fCall;
                        } catch (java.lang.Throwable th6) {
                            try {
                                b2.close();
                                throw th6;
                            } catch (java.lang.Throwable th7) {
                                th = th7;
                                th = th6;
                                if (th == null) {
                                    throw th;
                                }
                                if (th == th) {
                                    throw th;
                                }
                                try {
                                    th.addSuppressed(th);
                                    throw th;
                                } catch (C50.AbstractC0228i e5) {
                                    e = e5;
                                    throw new K50.c.b(e);
                                } catch (java.io.IOException e6) {
                                    e = e6;
                                    throw new K50.c.b(e);
                                }
                            }
                        }
                    } catch (java.lang.Throwable th8) {
                        th = th8;
                        th = null;
                    }
                }
            } finally {
                try {
                    this.n.close();
                } catch (java.io.IOException unused) {
                }
            }
        } catch (java.io.IOException e7) {
            throw new K50.c.b(e7);
        }
    }

    public final java.util.List<K50.d> j(java.util.List<K50.d> list) {
        java.util.TreeMap treeMap = new java.util.TreeMap();
        for (K50.d dVar : list) {
            java.util.List arrayList = (java.util.List) treeMap.get(dVar.getName());
            if (arrayList == null) {
                arrayList = new java.util.ArrayList();
                treeMap.put(dVar.getName(), arrayList);
            }
            arrayList.add(dVar);
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        for (java.util.List<K50.d> list2 : treeMap.values()) {
            boolean z = list2.size() != 1;
            for (K50.d dVar2 : list2) {
                java.lang.String name = dVar2.getName();
                if (z) {
                    name = java.lang.String.valueOf(name) + r + dVar2.getPath();
                }
                K50.d dVar3 = new K50.d(name, dVar2.getPath(), dVar2.u(), null, dVar2.o(), dVar2.r());
                dVar3.C(dVar2.v());
                dVar3.b(dVar2.n());
                dVar3.d(dVar2.p());
                arrayList2.add(dVar3);
            }
        }
        return arrayList2;
    }

    public K50.c k(e60.X x) {
        this.l = x;
        return this;
    }

    public K50.c l(java.lang.String str) {
        this.g = str;
        return this;
    }

    public K50.c m(java.lang.String str) {
        this.f = str;
        return this;
    }

    public K50.c n(boolean z) {
        this.p = z;
        return this;
    }

    public K50.c o(K50.b.a aVar) {
        this.o = aVar;
        return this;
    }

    public K50.c p(java.io.InputStream inputStream) {
        this.n = inputStream;
        return this;
    }

    public K50.c q(java.lang.String str) {
        this.c = str;
        return this;
    }

    public K50.c r(e60.Y y) {
        this.q = y;
        return this;
    }

    public K50.c s(boolean z) {
        this.k = z;
        return this;
    }

    public K50.c t(boolean z) {
        this.i = z;
        return this;
    }

    public K50.c u(boolean z) {
        this.j = z;
        return this;
    }

    public K50.c v(K50.c.d dVar) {
        this.m = dVar;
        return this;
    }

    public K50.c w(java.lang.String str) {
        this.h = e60.C0805v.B + str;
        return this;
    }

    public K50.c x(java.lang.String str) {
        this.e = java.net.URI.create(java.lang.String.valueOf(str) + r);
        return this;
    }

    public K50.c y(java.lang.String str) {
        this.d = str;
        return this;
    }
}
