package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.s1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1368s1 extends org.eclipse.jgit.transport.O implements org.eclipse.jgit.transport.n2 {
    public static final java.lang.String E = "amazon-s3";
    public static final org.eclipse.jgit.transport.C1 F = new org.eclipse.jgit.transport.C1368s1.a();
    public final org.eclipse.jgit.transport.C1328f B;
    public final java.lang.String C;
    public final java.lang.String D;

    /* renamed from: org.eclipse.jgit.transport.s1$a */
    public class a extends org.eclipse.jgit.transport.C1 {
        @Override // org.eclipse.jgit.transport.C1
        public java.lang.String e() {
            return "Amazon S3";
        }

        @Override // org.eclipse.jgit.transport.C1
        public java.util.Set<org.eclipse.jgit.transport.C1.a> f() {
            return java.util.Collections.unmodifiableSet(java.util.EnumSet.of(org.eclipse.jgit.transport.C1.a.PASS));
        }

        @Override // org.eclipse.jgit.transport.C1
        public java.util.Set<org.eclipse.jgit.transport.C1.a> g() {
            return java.util.Collections.unmodifiableSet(java.util.EnumSet.of(org.eclipse.jgit.transport.C1.a.USER, org.eclipse.jgit.transport.C1.a.HOST, org.eclipse.jgit.transport.C1.a.PATH));
        }

        @Override // org.eclipse.jgit.transport.C1
        public java.util.Set<java.lang.String> h() {
            return java.util.Collections.singleton(org.eclipse.jgit.transport.C1368s1.E);
        }

        @Override // org.eclipse.jgit.transport.C1
        public org.eclipse.jgit.transport.AbstractC1365r1 j(org.eclipse.jgit.transport.G1 g1, e60.n0 n0Var, java.lang.String str) throws H50.B {
            return new org.eclipse.jgit.transport.C1368s1(n0Var, g1);
        }
    }

    /* renamed from: org.eclipse.jgit.transport.s1$b */
    public class b extends org.eclipse.jgit.transport.m2 {
        public final java.lang.String d;
        public final java.lang.String e;

        public b(java.lang.String str, java.lang.String str2) {
            this.d = str;
            this.e = str2;
        }

        @Override // org.eclipse.jgit.transport.m2
        public void a() {
        }

        @Override // org.eclipse.jgit.transport.m2
        public void b(java.lang.String str) throws java.security.NoSuchAlgorithmException, java.io.IOException, java.security.InvalidKeyException {
            org.eclipse.jgit.transport.C1368s1 c1368s1 = org.eclipse.jgit.transport.C1368s1.this;
            c1368s1.B.d(c1368s1.C, v(str));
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
        public java.util.Collection<java.lang.String> f() throws java.security.NoSuchAlgorithmException, org.xml.sax.SAXException, java.io.IOException, java.security.InvalidKeyException {
            org.eclipse.jgit.transport.C1368s1 c1368s1 = org.eclipse.jgit.transport.C1368s1.this;
            java.util.List<java.lang.String> listI = c1368s1.B.i(c1368s1.C, v(e60.C0802s.m));
            java.util.HashSet hashSet = new java.util.HashSet();
            hashSet.addAll(listI);
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.lang.String str : listI) {
                if (str.startsWith("pack-") && str.endsWith(".pack")) {
                    if (hashSet.contains(java.lang.String.valueOf(str.substring(0, str.length() - 5)) + ".idx")) {
                        arrayList.add(str);
                    }
                }
            }
            return arrayList;
        }

        @Override // org.eclipse.jgit.transport.m2
        public org.eclipse.jgit.transport.G1 g() {
            return new org.eclipse.jgit.transport.G1().u(org.eclipse.jgit.transport.C1368s1.E).p(this.d).r(K50.c.r + this.e);
        }

        @Override // org.eclipse.jgit.transport.m2
        public org.eclipse.jgit.transport.m2.a h(java.lang.String str) throws java.security.NoSuchAlgorithmException, java.io.IOException, java.security.InvalidKeyException {
            org.eclipse.jgit.transport.C1368s1 c1368s1 = org.eclipse.jgit.transport.C1368s1.this;
            java.net.URLConnection uRLConnectionF = c1368s1.B.f(c1368s1.C, v(str));
            java.io.InputStream inputStream = uRLConnectionF.getInputStream();
            java.io.InputStream inputStreamC = org.eclipse.jgit.transport.C1368s1.this.B.c(uRLConnectionF);
            int contentLength = uRLConnectionF.getContentLength();
            if (inputStream != inputStreamC) {
                contentLength = -1;
            }
            return new org.eclipse.jgit.transport.m2.a(inputStreamC, contentLength);
        }

        @Override // org.eclipse.jgit.transport.m2
        public org.eclipse.jgit.transport.m2 i(java.lang.String str) throws java.io.IOException {
            return org.eclipse.jgit.transport.C1368s1.this.new b(this.d, v(str));
        }

        @Override // org.eclipse.jgit.transport.m2
        public java.io.OutputStream n(java.lang.String str, e60.Y y, java.lang.String str2) throws java.io.IOException {
            org.eclipse.jgit.transport.C1368s1 c1368s1 = org.eclipse.jgit.transport.C1368s1.this;
            return c1368s1.B.b(c1368s1.C, v(str), y, str2);
        }

        @Override // org.eclipse.jgit.transport.m2
        public void o(java.lang.String str, byte[] bArr) throws java.security.NoSuchAlgorithmException, java.io.IOException, java.security.InvalidKeyException {
            org.eclipse.jgit.transport.C1368s1 c1368s1 = org.eclipse.jgit.transport.C1368s1.this;
            c1368s1.B.o(c1368s1.C, v(str), bArr);
        }

        public final e60.InterfaceC0783b0.a r(e60.InterfaceC0783b0 interfaceC0783b0) {
            return (interfaceC0783b0 == null || interfaceC0783b0.c() != e60.InterfaceC0783b0.a.PACKED) ? e60.InterfaceC0783b0.a.LOOSE : e60.InterfaceC0783b0.a.LOOSE_PACKED;
        }

        public java.util.Map<java.lang.String, e60.InterfaceC0783b0> s() throws java.lang.Throwable {
            java.util.TreeMap<java.lang.String, e60.InterfaceC0783b0> treeMap = new java.util.TreeMap<>();
            l(treeMap);
            t(treeMap);
            u(treeMap, "HEAD");
            return treeMap;
        }

        public final void t(java.util.TreeMap<java.lang.String, e60.InterfaceC0783b0> treeMap) throws java.lang.Throwable {
            try {
                org.eclipse.jgit.transport.C1368s1 c1368s1 = org.eclipse.jgit.transport.C1368s1.this;
                java.util.Iterator<java.lang.String> it = c1368s1.B.i(c1368s1.C, v("../refs")).iterator();
                while (it.hasNext()) {
                    u(treeMap, e60.C0805v.G + it.next());
                }
            } catch (java.io.IOException e) {
                throw new H50.T(g(), P50.a.d().B0, e);
            }
        }

        public final e60.InterfaceC0783b0 u(java.util.TreeMap<java.lang.String, e60.InterfaceC0783b0> treeMap, java.lang.String str) throws java.lang.Throwable {
            java.lang.Throwable th;
            java.lang.String str2 = org.eclipse.jgit.transport.m2.a + str;
            try {
                java.io.BufferedReader bufferedReaderJ = j(str2);
                try {
                    java.lang.String line = bufferedReaderJ.readLine();
                    bufferedReaderJ.close();
                    if (line == null) {
                        throw new H50.T(g(), java.text.MessageFormat.format(P50.a.d().bc, str));
                    }
                    if (!line.startsWith(U50.H0.q)) {
                        if (!e60.M.L0(line)) {
                            throw new H50.T(g(), java.text.MessageFormat.format(P50.a.d().ac, str, line));
                        }
                        e60.O.c cVar = new e60.O.c(r(treeMap.get(str)), str, e60.M.J0(line));
                        treeMap.put(cVar.getName(), cVar);
                        return cVar;
                    }
                    java.lang.String strSubstring = line.substring(5);
                    e60.InterfaceC0783b0 cVar2 = treeMap.get(strSubstring);
                    if (cVar2 == null) {
                        cVar2 = u(treeMap, strSubstring);
                    }
                    if (cVar2 == null) {
                        cVar2 = new e60.O.c(e60.InterfaceC0783b0.a.NEW, strSubstring, null);
                    }
                    e60.w0 w0Var = new e60.w0(str, cVar2);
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
                                    throw new H50.T(g(), java.text.MessageFormat.format(P50.a.d().ec, str2), e);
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

        public final java.lang.String v(java.lang.String str) {
            if (str.endsWith(K50.c.r)) {
                str = str.substring(0, str.length() - 1);
            }
            java.lang.String strSubstring = this.e;
            while (str.startsWith(org.eclipse.jgit.transport.m2.a)) {
                strSubstring = strSubstring.substring(0, strSubstring.lastIndexOf(47));
                str = str.substring(3);
            }
            return java.lang.String.valueOf(strSubstring) + K50.c.r + str;
        }
    }

    public C1368s1(e60.n0 n0Var, org.eclipse.jgit.transport.G1 g1) throws H50.B {
        super(n0Var, g1);
        java.util.Properties propertiesJ2 = J2();
        java.io.File fileB = n0Var.B();
        if (!propertiesJ2.containsKey(org.eclipse.jgit.transport.C1328f.c.i) && fileB != null) {
            propertiesJ2.put(org.eclipse.jgit.transport.C1328f.c.i, fileB.getPath());
        }
        this.B = new org.eclipse.jgit.transport.C1328f(propertiesJ2);
        this.C = g1.e();
        java.lang.String strH = g1.h();
        strH = strH.startsWith(K50.c.r) ? strH.substring(1) : strH;
        this.D = strH.endsWith(K50.c.r) ? strH.substring(0, strH.length() - 1) : strH;
    }

    public static java.util.Properties K2(java.io.File file) throws H50.B {
        try {
            return org.eclipse.jgit.transport.C1328f.n(file);
        } catch (java.io.IOException e) {
            throw new H50.B(java.text.MessageFormat.format(P50.a.d().Q0, file), e);
        }
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1
    public org.eclipse.jgit.transport.B B1() throws H50.T {
        org.eclipse.jgit.transport.C1368s1.b bVar = new org.eclipse.jgit.transport.C1368s1.b(this.C, java.lang.String.valueOf(this.D) + "/objects");
        org.eclipse.jgit.transport.k2 k2Var = new org.eclipse.jgit.transport.k2(this, bVar);
        k2Var.a(bVar.s());
        return k2Var;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1
    public org.eclipse.jgit.transport.J0 E1() throws H50.T {
        org.eclipse.jgit.transport.C1368s1.b bVar = new org.eclipse.jgit.transport.C1368s1.b(this.C, java.lang.String.valueOf(this.D) + "/objects");
        org.eclipse.jgit.transport.l2 l2Var = new org.eclipse.jgit.transport.l2(this, bVar);
        l2Var.a(bVar.s());
        return l2Var;
    }

    public final java.util.Properties J2() throws H50.B {
        if (this.a.B() != null) {
            java.io.File file = new java.io.File(this.a.B(), this.b.l());
            if (file.isFile()) {
                return K2(file);
            }
        }
        java.io.File file2 = new java.io.File(this.a.P().l0(), this.b.l());
        if (file2.isFile()) {
            return K2(file2);
        }
        java.util.Properties properties = new java.util.Properties();
        java.lang.String strL = this.b.l();
        java.lang.String strG = this.b.g();
        if (strL == null || strG == null) {
            throw new H50.B(java.text.MessageFormat.format(P50.a.d().Q0, file2));
        }
        properties.setProperty(org.eclipse.jgit.transport.C1328f.c.a, strL);
        properties.setProperty(org.eclipse.jgit.transport.C1328f.c.b, strG);
        return properties;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1, java.lang.AutoCloseable
    public void close() {
    }
}
