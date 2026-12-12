package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class l2 extends org.eclipse.jgit.transport.AbstractC1331g implements org.eclipse.jgit.transport.J0 {
    public final e60.n0 e;
    public final org.eclipse.jgit.transport.G1 f;
    public final org.eclipse.jgit.transport.m2 g;
    public final org.eclipse.jgit.transport.AbstractC1365r1 h;
    public java.util.LinkedHashMap<java.lang.String, java.lang.String> i;
    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> j;
    public java.util.Collection<org.eclipse.jgit.transport.X0> k;

    public class a extends e60.j0 {
        public a(java.util.Collection collection) {
            super((java.util.Collection<e60.InterfaceC0783b0>) collection);
        }

        @Override // e60.j0
        public void a(java.lang.String str, byte[] bArr) throws java.io.IOException {
            org.eclipse.jgit.transport.l2.this.g.o(org.eclipse.jgit.transport.m2.a + str, bArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l2(org.eclipse.jgit.transport.n2 n2Var, org.eclipse.jgit.transport.m2 m2Var) {
        org.eclipse.jgit.transport.AbstractC1365r1 abstractC1365r1 = (org.eclipse.jgit.transport.AbstractC1365r1) n2Var;
        this.h = abstractC1365r1;
        this.e = abstractC1365r1.a;
        this.f = abstractC1365r1.l0();
        this.g = m2Var;
    }

    public static java.lang.String o(java.util.List<org.eclipse.jgit.transport.X0> list) {
        java.util.Iterator<org.eclipse.jgit.transport.X0> it = list.iterator();
        while (it.hasNext()) {
            java.lang.String strD = it.next().d();
            if (strD.equals("refs/heads/master")) {
                return strD;
            }
        }
        java.util.Iterator<org.eclipse.jgit.transport.X0> it2 = list.iterator();
        while (it2.hasNext()) {
            java.lang.String strD2 = it2.next().d();
            if (strD2.startsWith(e60.C0805v.B)) {
                return strD2;
            }
        }
        return list.get(0).d();
    }

    @Override // org.eclipse.jgit.transport.J0
    public void Q0(e60.Y y, java.util.Map<java.lang.String, org.eclipse.jgit.transport.X0> map, java.io.OutputStream outputStream) throws java.lang.Throwable {
        c();
        this.i = null;
        this.j = new java.util.TreeMap(O());
        this.k = new java.util.ArrayList(map.size());
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (org.eclipse.jgit.transport.X0 x0 : map.values()) {
            java.lang.String strD = x0.d();
            if (!strD.startsWith(e60.C0805v.G) || !e60.n0.c1(strD)) {
                x0.p(org.eclipse.jgit.transport.X0.a.REJECTED_OTHER_REASON);
                x0.o(P50.a.d().S4);
            } else if (e60.AbstractC0782b.C(e60.M.P0(), x0.c())) {
                g(x0);
            } else {
                arrayList.add(x0);
            }
        }
        if (!arrayList.isEmpty()) {
            s(arrayList, y);
        }
        java.util.Iterator<org.eclipse.jgit.transport.X0> it = arrayList.iterator();
        while (it.hasNext()) {
            w(it.next());
        }
        if (!arrayList.isEmpty() && j()) {
            f(arrayList);
        }
        org.eclipse.jgit.transport.l2.a aVar = new org.eclipse.jgit.transport.l2.a(this.j.values());
        if (!this.k.isEmpty()) {
            try {
                aVar.c();
                java.util.Iterator<org.eclipse.jgit.transport.X0> it2 = this.k.iterator();
                while (it2.hasNext()) {
                    it2.next().p(org.eclipse.jgit.transport.X0.a.OK);
                }
            } catch (java.io.IOException e) {
                for (org.eclipse.jgit.transport.X0 x02 : this.k) {
                    x02.p(org.eclipse.jgit.transport.X0.a.REJECTED_OTHER_REASON);
                    x02.o(e.getMessage());
                }
                throw new H50.T(this.f, P50.a.d().D4, e);
            }
        }
        try {
            aVar.b();
        } catch (java.io.IOException e2) {
            throw new H50.T(this.f, P50.a.d().D4, e2);
        }
    }

    @Override // org.eclipse.jgit.transport.AbstractC1331g, org.eclipse.jgit.transport.InterfaceC1361q, java.lang.AutoCloseable
    public void close() {
        this.g.a();
    }

    public final void f(java.util.List<org.eclipse.jgit.transport.X0> list) throws H50.T {
        try {
            this.g.o("../HEAD", e60.C0805v.b(U50.H0.q + o(list) + b60.C0535b.h));
            try {
                this.g.o("../config", e60.C0805v.b("[core]\n\trepositoryformatversion = 0\n"));
            } catch (java.io.IOException e) {
                throw new H50.T(this.f, P50.a.d().j0, e);
            }
        } catch (java.io.IOException e2) {
            throw new H50.T(this.f, P50.a.d().l0, e2);
        }
    }

    public final void g(org.eclipse.jgit.transport.X0 x0) {
        e60.InterfaceC0783b0 interfaceC0783b0Remove = this.j.remove(x0.d());
        if (interfaceC0783b0Remove == null) {
            x0.p(org.eclipse.jgit.transport.X0.a.OK);
            return;
        }
        if (interfaceC0783b0Remove.c().isPacked()) {
            this.k.add(x0);
        }
        if (interfaceC0783b0Remove.c().isLoose()) {
            try {
                this.g.c(x0.d());
                x0.p(org.eclipse.jgit.transport.X0.a.OK);
            } catch (java.io.IOException e) {
                x0.p(org.eclipse.jgit.transport.X0.a.REJECTED_OTHER_REASON);
                x0.o(e.getMessage());
            }
        }
        try {
            this.g.d(x0.d());
        } catch (java.io.IOException e2) {
            x0.p(org.eclipse.jgit.transport.X0.a.REJECTED_OTHER_REASON);
            x0.o(e2.getMessage());
        }
    }

    public final boolean j() {
        java.util.LinkedHashMap<java.lang.String, java.lang.String> linkedHashMap;
        return O().isEmpty() && (linkedHashMap = this.i) != null && linkedHashMap.isEmpty();
    }

    @Override // org.eclipse.jgit.transport.J0
    public void j2(e60.Y y, java.util.Map<java.lang.String, org.eclipse.jgit.transport.X0> map) throws java.lang.Throwable {
        Q0(y, map, null);
    }

    public final void r(java.lang.String str) {
        if (str != null) {
            try {
                this.g.b(str);
            } catch (java.io.IOException unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(java.util.List<org.eclipse.jgit.transport.X0> list, e60.Y y) throws java.lang.Throwable {
        java.lang.String str = "pack/";
        java.lang.Throwable th = null;
        try {
            try {
                W50.v vVar = new W50.v(this.h.R(), this.e.m1());
                try {
                    java.util.HashSet hashSet = new java.util.HashSet();
                    java.util.HashSet hashSet2 = new java.util.HashSet();
                    java.util.Iterator<org.eclipse.jgit.transport.X0> it = list.iterator();
                    while (it.hasNext()) {
                        hashSet.add(it.next().c());
                    }
                    for (e60.InterfaceC0783b0 interfaceC0783b0 : b1()) {
                        hashSet2.add(interfaceC0783b0.a());
                        if (interfaceC0783b0.d() != null) {
                            hashSet2.add(interfaceC0783b0.d());
                        }
                    }
                    vVar.O1(y, hashSet, hashSet2);
                    if (vVar.v0() == 0) {
                        vVar.close();
                        return;
                    }
                    this.i = new java.util.LinkedHashMap<>();
                    for (java.lang.String str2 : this.g.f()) {
                        this.i.put(str2, str2);
                    }
                    java.lang.String str3 = "pack-" + vVar.w().Q();
                    java.lang.String str4 = java.lang.String.valueOf(str3) + ".pack";
                    java.lang.String str5 = "pack/" + str4;
                    try {
                        java.lang.String str6 = "pack/" + str3 + ".idx";
                        try {
                            if (this.i.remove(str4) != null) {
                                this.g.p(this.i.keySet());
                                this.g.b(str6);
                            }
                            java.lang.String str7 = "Put " + str3.substring(0, 12);
                            try {
                                try {
                                    vVar.c3(y, y, new java.io.BufferedOutputStream(this.g.n(str5, y, java.lang.String.valueOf(str7) + "..pack")));
                                    try {
                                        try {
                                            vVar.X2(new java.io.BufferedOutputStream(this.g.n(str6, y, java.lang.String.valueOf(str7) + "..idx")));
                                            java.util.ArrayList arrayList = new java.util.ArrayList();
                                            arrayList.add(str4);
                                            arrayList.addAll(this.i.keySet());
                                            this.g.p(arrayList);
                                            vVar.close();
                                        } finally {
                                        }
                                    } finally {
                                    }
                                } finally {
                                }
                            } finally {
                            }
                        } catch (java.lang.Throwable th2) {
                            th = th2;
                            java.lang.Throwable th3 = th;
                            vVar.close();
                            throw th3;
                        }
                    } catch (java.lang.Throwable th4) {
                        th = th4;
                    }
                } catch (java.lang.Throwable th5) {
                    th = th5;
                }
            } catch (java.lang.Throwable th6) {
                th = th6;
                str = null;
                if (0 != 0) {
                    throw th;
                }
                if (null != th) {
                    try {
                        th.addSuppressed(th);
                    } catch (java.io.IOException e) {
                        r(str);
                        r(null);
                        throw new H50.T(this.f, P50.a.d().Z0, e);
                    }
                }
                throw null;
            }
        } catch (java.lang.Throwable th7) {
            th = th7;
            if (0 != 0) {
            }
        }
    }

    public final void w(org.eclipse.jgit.transport.X0 x0) {
        try {
            this.g.q(x0.d(), x0.c());
            this.j.put(x0.d(), new e60.O.c(e60.InterfaceC0783b0.a.LOOSE, x0.d(), x0.c()));
            x0.p(org.eclipse.jgit.transport.X0.a.OK);
        } catch (java.io.IOException e) {
            x0.p(org.eclipse.jgit.transport.X0.a.REJECTED_OTHER_REASON);
            x0.o(e.getMessage());
        }
    }
}
