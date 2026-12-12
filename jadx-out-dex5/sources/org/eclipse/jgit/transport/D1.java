package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class D1 extends org.eclipse.jgit.transport.AbstractC1345k1 implements org.eclipse.jgit.transport.n2 {
    public static final org.eclipse.jgit.transport.C1 C = new org.eclipse.jgit.transport.D1.a();

    public class a extends org.eclipse.jgit.transport.C1 {
        @Override // org.eclipse.jgit.transport.C1
        public int d() {
            return 22;
        }

        @Override // org.eclipse.jgit.transport.C1
        public java.lang.String e() {
            return P50.a.d().lc;
        }

        @Override // org.eclipse.jgit.transport.C1
        public java.util.Set<org.eclipse.jgit.transport.C1.a> f() {
            return java.util.Collections.unmodifiableSet(java.util.EnumSet.of(org.eclipse.jgit.transport.C1.a.USER, org.eclipse.jgit.transport.C1.a.PASS, org.eclipse.jgit.transport.C1.a.PORT));
        }

        @Override // org.eclipse.jgit.transport.C1
        public java.util.Set<org.eclipse.jgit.transport.C1.a> g() {
            return java.util.Collections.unmodifiableSet(java.util.EnumSet.of(org.eclipse.jgit.transport.C1.a.HOST, org.eclipse.jgit.transport.C1.a.PATH));
        }

        @Override // org.eclipse.jgit.transport.C1
        public java.util.Set<java.lang.String> h() {
            return java.util.Collections.singleton(org.eclipse.jgit.transport.C1336h1.c);
        }

        @Override // org.eclipse.jgit.transport.C1
        public org.eclipse.jgit.transport.AbstractC1365r1 j(org.eclipse.jgit.transport.G1 g1, e60.n0 n0Var, java.lang.String str) throws H50.B {
            return new org.eclipse.jgit.transport.D1(n0Var, g1);
        }
    }

    public D1(e60.n0 n0Var, org.eclipse.jgit.transport.G1 g1) {
        super(n0Var, g1);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1
    public org.eclipse.jgit.transport.B B1() throws H50.T {
        org.eclipse.jgit.transport.D1.b bVar = new org.eclipse.jgit.transport.D1.b(this.b.h());
        org.eclipse.jgit.transport.k2 k2Var = new org.eclipse.jgit.transport.k2(this, bVar);
        k2Var.a(bVar.v());
        return k2Var;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1
    public org.eclipse.jgit.transport.J0 E1() throws H50.T {
        org.eclipse.jgit.transport.D1.b bVar = new org.eclipse.jgit.transport.D1.b(this.b.h());
        org.eclipse.jgit.transport.l2 l2Var = new org.eclipse.jgit.transport.l2(this, bVar);
        l2Var.a(bVar.v());
        return l2Var;
    }

    public org.eclipse.jgit.transport.J K2() throws java.io.IOException {
        org.eclipse.jgit.transport.J jA = H2().a();
        jA.g(a0(), java.util.concurrent.TimeUnit.SECONDS);
        return jA;
    }

    public class b extends org.eclipse.jgit.transport.m2 {
        public final java.lang.String d;
        public org.eclipse.jgit.transport.J e;

        public b(java.lang.String str) throws H50.T {
            str = str.startsWith("/~") ? str.substring(1) : str;
            str = str.startsWith("~/") ? str.substring(2) : str;
            try {
                org.eclipse.jgit.transport.J jK2 = org.eclipse.jgit.transport.D1.this.K2();
                this.e = jK2;
                jK2.a(str);
                this.e.a(e60.C0805v.J);
                this.d = this.e.e();
            } catch (org.eclipse.jgit.transport.J.b e) {
                throw new H50.T(java.text.MessageFormat.format(P50.a.d().t0, str, e.getMessage()), e);
            } catch (java.io.IOException e2) {
                a();
                throw new H50.T(org.eclipse.jgit.transport.D1.this.b, e2.getMessage(), e2);
            }
        }

        public static /* synthetic */ int s(java.util.HashMap map, java.lang.String str, java.lang.String str2) {
            return ((java.lang.Long) map.get(str2)).compareTo((java.lang.Long) map.get(str));
        }

        private e60.InterfaceC0783b0.a t(e60.InterfaceC0783b0 interfaceC0783b0) {
            return (interfaceC0783b0 == null || interfaceC0783b0.c() != e60.InterfaceC0783b0.a.PACKED) ? e60.InterfaceC0783b0.a.LOOSE : e60.InterfaceC0783b0.a.LOOSE_PACKED;
        }

        @Override // org.eclipse.jgit.transport.m2
        public void a() {
            org.eclipse.jgit.transport.J j = this.e;
            if (j != null) {
                try {
                    if (j.isConnected()) {
                        this.e.disconnect();
                    }
                } finally {
                    this.e = null;
                }
            }
        }

        @Override // org.eclipse.jgit.transport.m2
        public void b(java.lang.String str) throws java.io.IOException {
            try {
                this.e.delete(str);
                int iLastIndexOf = str.lastIndexOf(47);
                while (iLastIndexOf > 0) {
                    try {
                        str = str.substring(0, iLastIndexOf);
                        this.e.c(str);
                        iLastIndexOf = str.lastIndexOf(47);
                    } catch (java.io.IOException unused) {
                        return;
                    }
                }
            } catch (org.eclipse.jgit.transport.J.b e) {
                throw new H50.T(java.text.MessageFormat.format(P50.a.d().q0, this.d, str, e.getMessage()), e);
            }
        }

        @Override // org.eclipse.jgit.transport.m2
        public java.util.Collection<org.eclipse.jgit.transport.m2> e() throws java.io.IOException {
            try {
                return k(e60.C0805v.N);
            } catch (java.io.FileNotFoundException unused) {
                return null;
            }
        }

        @Override // org.eclipse.jgit.transport.m2
        public java.util.Collection<java.lang.String> f() throws java.io.IOException {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            try {
                java.util.Collection<org.eclipse.jgit.transport.J.a> collectionI = this.e.i(e60.C0802s.m);
                java.util.Set set = (java.util.Set) collectionI.stream().map(new java.util.function.Function() { // from class: org.eclipse.jgit.transport.E1
                    @Override // java.util.function.Function
                    public final java.lang.Object apply(java.lang.Object obj) {
                        return ((org.eclipse.jgit.transport.J.a) obj).a();
                    }
                }).collect(java.util.stream.Collectors.toSet());
                final java.util.HashMap map = new java.util.HashMap();
                for (org.eclipse.jgit.transport.J.a aVar : collectionI) {
                    java.lang.String strA = aVar.a();
                    if (strA.startsWith("pack-") && strA.endsWith(".pack")) {
                        if (set.contains(java.lang.String.valueOf(strA.substring(0, strA.length() - 5)) + ".idx")) {
                            map.put(strA, java.lang.Long.valueOf(aVar.b()));
                            arrayList.add(strA);
                        }
                    }
                }
                java.util.Collections.sort(arrayList, new java.util.Comparator() { // from class: org.eclipse.jgit.transport.F1
                    @Override // java.util.Comparator
                    public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                        return org.eclipse.jgit.transport.D1.b.s(map, (java.lang.String) obj, (java.lang.String) obj2);
                    }
                });
                return arrayList;
            } catch (org.eclipse.jgit.transport.J.b e) {
                throw new H50.T(java.text.MessageFormat.format(P50.a.d().A0, this.d, e.getMessage()), e);
            }
        }

        @Override // org.eclipse.jgit.transport.m2
        public org.eclipse.jgit.transport.G1 g() {
            return org.eclipse.jgit.transport.D1.this.b.r(this.d);
        }

        @Override // org.eclipse.jgit.transport.m2
        public org.eclipse.jgit.transport.m2.a h(java.lang.String str) throws java.io.IOException {
            try {
                return new org.eclipse.jgit.transport.m2.a(this.e.get(str));
            } catch (org.eclipse.jgit.transport.J.b e) {
                if (e.a() == 2) {
                    throw new java.io.FileNotFoundException(str);
                }
                throw new H50.T(java.text.MessageFormat.format(P50.a.d().y0, this.d, str, e.getMessage()), e);
            }
        }

        @Override // org.eclipse.jgit.transport.m2
        public org.eclipse.jgit.transport.m2 i(java.lang.String str) throws java.io.IOException {
            return org.eclipse.jgit.transport.D1.this.new b(this, str);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0019 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // org.eclipse.jgit.transport.m2
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public java.io.OutputStream n(java.lang.String str, e60.Y y, java.lang.String str2) throws java.io.IOException {
            java.io.IOException e;
            try {
                return this.e.d(str);
            } catch (java.io.FileNotFoundException unused) {
                u(str);
                e = null;
                if (e == null) {
                    try {
                        return this.e.d(str);
                    } catch (java.io.IOException e2) {
                        e = e2;
                        throw new H50.T(java.text.MessageFormat.format(P50.a.d().c1, this.d, str, e.getMessage()), e);
                    }
                }
                throw new H50.T(java.text.MessageFormat.format(P50.a.d().c1, this.d, str, e.getMessage()), e);
            } catch (org.eclipse.jgit.transport.J.b e3) {
                int iA = e3.a();
                e = e3;
                if (iA == 2) {
                    u(str);
                    e = null;
                }
                if (e == null) {
                }
                throw new H50.T(java.text.MessageFormat.format(P50.a.d().c1, this.d, str, e.getMessage()), e);
            }
        }

        @Override // org.eclipse.jgit.transport.m2
        public void o(java.lang.String str, byte[] bArr) throws java.io.IOException {
            java.lang.String str2 = java.lang.String.valueOf(str) + e60.C0805v.L0;
            try {
                super.o(str2, bArr);
                try {
                    this.e.h(str2, str);
                } catch (java.io.IOException e) {
                    throw new H50.T(java.text.MessageFormat.format(P50.a.d().c1, this.d, str, e.getMessage()), e);
                }
            } catch (java.io.IOException e2) {
                try {
                    this.e.b(str2);
                } catch (java.io.IOException unused) {
                }
                throw e2;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0026 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void u(java.lang.String str) throws java.io.IOException {
            java.io.IOException e;
            int iLastIndexOf = str.lastIndexOf(47);
            if (iLastIndexOf <= 0) {
                return;
            }
            java.lang.String strSubstring = str.substring(0, iLastIndexOf);
            try {
                this.e.f(strSubstring);
            } catch (java.io.FileNotFoundException unused) {
                u(strSubstring);
                e = null;
                if (e == null) {
                    try {
                        this.e.f(strSubstring);
                        return;
                    } catch (java.io.IOException e2) {
                        e = e2;
                        throw new H50.T(java.text.MessageFormat.format(P50.a.d().F0, this.d, strSubstring, e.getMessage()), e);
                    }
                }
                throw new H50.T(java.text.MessageFormat.format(P50.a.d().F0, this.d, strSubstring, e.getMessage()), e);
            } catch (org.eclipse.jgit.transport.J.b e3) {
                int iA = e3.a();
                e = e3;
                if (iA == 2) {
                    u(strSubstring);
                    e = null;
                }
                if (e == null) {
                }
                throw new H50.T(java.text.MessageFormat.format(P50.a.d().F0, this.d, strSubstring, e.getMessage()), e);
            }
        }

        public java.util.Map<java.lang.String, e60.InterfaceC0783b0> v() throws java.lang.Throwable {
            java.util.TreeMap<java.lang.String, e60.InterfaceC0783b0> treeMap = new java.util.TreeMap<>();
            l(treeMap);
            x(treeMap, "../HEAD", "HEAD");
            w(treeMap, "../refs", e60.C0805v.G);
            return treeMap;
        }

        public final void w(java.util.TreeMap<java.lang.String, e60.InterfaceC0783b0> treeMap, java.lang.String str, java.lang.String str2) throws java.lang.Throwable {
            try {
                for (org.eclipse.jgit.transport.J.a aVar : this.e.i(str)) {
                    java.lang.String strA = aVar.a();
                    if (!".".equals(strA) && !Y50.c.d.equals(strA)) {
                        java.lang.String str3 = java.lang.String.valueOf(str) + K50.c.r + strA;
                        if (aVar.isDirectory()) {
                            w(treeMap, str3, java.lang.String.valueOf(str2) + strA + K50.c.r);
                        } else {
                            x(treeMap, str3, java.lang.String.valueOf(str2) + strA);
                        }
                    }
                }
            } catch (java.io.IOException e) {
                throw new H50.T(java.text.MessageFormat.format(P50.a.d().z0, this.d, str, e.getMessage()), e);
            }
        }

        public final e60.InterfaceC0783b0 x(java.util.TreeMap<java.lang.String, e60.InterfaceC0783b0> treeMap, java.lang.String str, java.lang.String str2) throws java.lang.Throwable {
            java.lang.Throwable th;
            try {
                java.io.BufferedReader bufferedReaderJ = j(str);
                try {
                    java.lang.String line = bufferedReaderJ.readLine();
                    bufferedReaderJ.close();
                    if (line == null) {
                        throw new H50.T(java.text.MessageFormat.format(P50.a.d().F3, str2));
                    }
                    if (!line.startsWith(U50.H0.q)) {
                        if (!e60.M.L0(line)) {
                            throw new H50.T(java.text.MessageFormat.format(P50.a.d().G, str2, line));
                        }
                        e60.O.c cVar = new e60.O.c(t(treeMap.get(str2)), str2, e60.M.J0(line));
                        treeMap.put(cVar.getName(), cVar);
                        return cVar;
                    }
                    java.lang.String strSubstring = line.substring(5);
                    e60.InterfaceC0783b0 cVar2 = treeMap.get(strSubstring);
                    if (cVar2 == null) {
                        cVar2 = x(treeMap, org.eclipse.jgit.transport.m2.a + strSubstring, strSubstring);
                    }
                    if (cVar2 == null) {
                        cVar2 = new e60.O.c(e60.InterfaceC0783b0.a.NEW, strSubstring, null);
                    }
                    e60.w0 w0Var = new e60.w0(str2, cVar2);
                    treeMap.put(w0Var.getName(), w0Var);
                    return w0Var;
                } catch (java.lang.Throwable th2) {
                    if (bufferedReaderJ != null) {
                        try {
                            bufferedReaderJ.close();
                        } catch (java.lang.Throwable th3) {
                            th = th2;
                            th = th3;
                            if (th == null) {
                                throw th;
                            }
                            if (th != th) {
                                try {
                                    th.addSuppressed(th);
                                } catch (java.io.FileNotFoundException unused) {
                                    return null;
                                } catch (java.io.IOException e) {
                                    throw new H50.T(java.text.MessageFormat.format(P50.a.d().U0, this.d, str, e.getMessage()), e);
                                }
                            }
                            throw th;
                        }
                    }
                    throw th2;
                }
            } catch (java.lang.Throwable th4) {
                th = th4;
                th = null;
            }
        }

        public b(org.eclipse.jgit.transport.D1.b bVar, java.lang.String str) throws H50.T {
            try {
                org.eclipse.jgit.transport.J jK2 = org.eclipse.jgit.transport.D1.this.K2();
                this.e = jK2;
                jK2.a(bVar.d);
                this.e.a(str);
                this.d = this.e.e();
            } catch (org.eclipse.jgit.transport.J.b e) {
                throw new H50.T(java.text.MessageFormat.format(P50.a.d().u0, str, bVar.d, e.getMessage()), e);
            } catch (java.io.IOException e2) {
                a();
                throw new H50.T(org.eclipse.jgit.transport.D1.this.b, e2.getMessage(), e2);
            }
        }
    }
}
