package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.y1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1386y1 extends org.eclipse.jgit.transport.O implements org.eclipse.jgit.transport.n2, org.eclipse.jgit.transport.InterfaceC1317b0 {
    public static final java.lang.String O = "git-upload-pack";
    public static final java.lang.String P = "git-receive-pack";
    public org.eclipse.jgit.transport.G1 B;
    public java.net.URL C;
    public java.net.URL D;
    public final org.eclipse.jgit.transport.N E;
    public final java.net.ProxySelector F;
    public boolean G;
    public org.eclipse.jgit.transport.M H;
    public java.util.Map<java.lang.String, java.lang.String> I;
    public boolean J;
    public boolean K;
    public final b60.C0535b L;
    public final java.util.Set<java.net.HttpCookie> M;
    public static final R60.c N = R60.e.l(org.eclipse.jgit.transport.C1386y1.class);
    public static final org.eclipse.jgit.transport.C1 Q = new org.eclipse.jgit.transport.C1386y1.a();
    public static final org.eclipse.jgit.transport.C1 R = new org.eclipse.jgit.transport.C1386y1.b();

    /* renamed from: org.eclipse.jgit.transport.y1$a */
    public class a extends org.eclipse.jgit.transport.C1 {
        public final java.lang.String[] b;
        public final java.util.Set<java.lang.String> c;

        public a() {
            java.lang.String[] strArr = {"http", "https"};
            this.b = strArr;
            this.c = java.util.Collections.unmodifiableSet(new java.util.LinkedHashSet(java.util.Arrays.asList(strArr)));
        }

        @Override // org.eclipse.jgit.transport.C1
        public int d() {
            return 80;
        }

        @Override // org.eclipse.jgit.transport.C1
        public java.lang.String e() {
            return P50.a.d().jc;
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
            return this.c;
        }

        @Override // org.eclipse.jgit.transport.C1
        public org.eclipse.jgit.transport.AbstractC1365r1 i(org.eclipse.jgit.transport.G1 g1) throws H50.B {
            return new org.eclipse.jgit.transport.C1386y1(g1);
        }

        @Override // org.eclipse.jgit.transport.C1
        public org.eclipse.jgit.transport.AbstractC1365r1 j(org.eclipse.jgit.transport.G1 g1, e60.n0 n0Var, java.lang.String str) throws H50.B {
            return new org.eclipse.jgit.transport.C1386y1(n0Var, g1);
        }
    }

    /* renamed from: org.eclipse.jgit.transport.y1$b */
    public class b extends org.eclipse.jgit.transport.C1 {
        @Override // org.eclipse.jgit.transport.C1
        public int d() {
            return 21;
        }

        @Override // org.eclipse.jgit.transport.C1
        public java.lang.String e() {
            return P50.a.d().hc;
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
            return java.util.Collections.singleton(org.eclipse.jgit.transport.N.k);
        }

        @Override // org.eclipse.jgit.transport.C1
        public org.eclipse.jgit.transport.AbstractC1365r1 j(org.eclipse.jgit.transport.G1 g1, e60.n0 n0Var, java.lang.String str) throws H50.B {
            return new org.eclipse.jgit.transport.C1386y1(n0Var, g1);
        }
    }

    /* renamed from: org.eclipse.jgit.transport.y1$c */
    public enum c {
        UNSPECIFIED,
        GZIP;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static org.eclipse.jgit.transport.C1386y1.c[] valuesCustom() {
            org.eclipse.jgit.transport.C1386y1.c[] cVarArrValuesCustom = values();
            int length = cVarArrValuesCustom.length;
            org.eclipse.jgit.transport.C1386y1.c[] cVarArr = new org.eclipse.jgit.transport.C1386y1.c[length];
            java.lang.System.arraycopy(cVarArrValuesCustom, 0, cVarArr, 0, length);
            return cVarArr;
        }
    }

    /* renamed from: org.eclipse.jgit.transport.y1$d */
    public static class d {
        public org.eclipse.jgit.transport.AbstractC1366s.b a;
        public org.eclipse.jgit.transport.AbstractC1366s.f b;
        public org.eclipse.jgit.transport.AbstractC1366s.f c;
        public org.eclipse.jgit.transport.AbstractC1366s.f d;

        public d() {
        }

        public org.eclipse.jgit.transport.AbstractC1366s[] a() {
            org.eclipse.jgit.transport.AbstractC1366s.f fVar = this.c;
            return fVar == null ? new org.eclipse.jgit.transport.AbstractC1366s[]{this.a, this.b, this.d} : new org.eclipse.jgit.transport.AbstractC1366s[]{this.a, this.b, fVar, this.d};
        }

        public /* synthetic */ d(org.eclipse.jgit.transport.C1386y1.d dVar) {
            this();
        }
    }

    /* renamed from: org.eclipse.jgit.transport.y1$e */
    public class e extends org.eclipse.jgit.transport.m2 {
        public final java.net.URL d;

        public e(java.net.URL url) {
            this.d = url;
        }

        @Override // org.eclipse.jgit.transport.m2
        public void a() {
        }

        @Override // org.eclipse.jgit.transport.m2
        public java.util.Collection<org.eclipse.jgit.transport.m2> e() throws java.io.IOException {
            try {
                try {
                    return k(e60.C0805v.O);
                } catch (java.io.FileNotFoundException unused) {
                    return null;
                }
            } catch (java.io.FileNotFoundException unused2) {
                return k(e60.C0805v.N);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
        
            r2.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
        
            return r0;
         */
        @Override // org.eclipse.jgit.transport.m2
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public java.util.Collection<java.lang.String> f() throws java.io.IOException {
            java.lang.String line;
            java.util.ArrayList arrayList = new java.util.ArrayList();
            H50.F fS = null;
            try {
                java.io.BufferedReader bufferedReaderJ = j(org.eclipse.jgit.transport.m2.b);
                while (true) {
                    try {
                        line = bufferedReaderJ.readLine();
                        if (line == null || line.length() == 0) {
                            break;
                        }
                        if (!line.startsWith("P pack-") || !line.endsWith(".pack")) {
                            break;
                        }
                        arrayList.add(line.substring(2));
                    } catch (java.lang.Throwable th) {
                        if (bufferedReaderJ != null) {
                            bufferedReaderJ.close();
                        }
                        throw th;
                    }
                }
                fS = s(line);
                throw fS;
            } catch (java.lang.Throwable th2) {
                if (fS == null) {
                    throw th2;
                }
                if (fS == th2) {
                    throw fS;
                }
                try {
                    fS.addSuppressed(th2);
                    throw fS;
                } catch (java.io.FileNotFoundException unused) {
                    return arrayList;
                }
                return arrayList;
            }
        }

        @Override // org.eclipse.jgit.transport.m2
        public org.eclipse.jgit.transport.G1 g() {
            return new org.eclipse.jgit.transport.G1(this.d);
        }

        @Override // org.eclipse.jgit.transport.m2
        public org.eclipse.jgit.transport.m2.a h(java.lang.String str) throws java.io.IOException {
            return t(str, org.eclipse.jgit.transport.C1386y1.c.UNSPECIFIED);
        }

        @Override // org.eclipse.jgit.transport.m2
        public org.eclipse.jgit.transport.m2 i(java.lang.String str) throws java.io.IOException {
            return org.eclipse.jgit.transport.C1386y1.this.new e(new java.net.URL(this.d, str));
        }

        @Override // org.eclipse.jgit.transport.m2
        public java.io.BufferedReader j(java.lang.String str) throws java.io.IOException {
            return new java.io.BufferedReader(new java.io.InputStreamReader(t(str, org.eclipse.jgit.transport.C1386y1.c.GZIP).a, java.nio.charset.StandardCharsets.UTF_8));
        }

        public final H50.F r(java.lang.String str) {
            return new H50.F(java.text.MessageFormat.format(P50.a.d().y3, str));
        }

        public final H50.F s(java.lang.String str) {
            return new H50.F(java.text.MessageFormat.format(P50.a.d().z5, str));
        }

        public org.eclipse.jgit.transport.m2.a t(java.lang.String str, org.eclipse.jgit.transport.C1386y1.c cVar) throws java.io.IOException {
            java.net.URL url = new java.net.URL(this.d, str);
            r60.InterfaceC1532a interfaceC1532aG3 = org.eclipse.jgit.transport.C1386y1.this.g3("GET", url, cVar);
            int iH = v60.C1764z.h(interfaceC1532aG3);
            if (iH == 200) {
                java.io.InputStream inputStreamN3 = org.eclipse.jgit.transport.C1386y1.this.n3(interfaceC1532aG3);
                return !org.eclipse.jgit.transport.C1386y1.this.h3(interfaceC1532aG3) ? new org.eclipse.jgit.transport.m2.a(inputStreamN3, interfaceC1532aG3.b()) : new org.eclipse.jgit.transport.m2.a(inputStreamN3);
            }
            if (iH == 404) {
                throw new java.io.FileNotFoundException(url.toString());
            }
            throw new java.io.IOException(java.lang.String.valueOf(url.toString()) + ": " + v60.C1764z.h(interfaceC1532aG3) + org.eclipse.jgit.transport.M.c + interfaceC1532aG3.t());
        }

        public final H50.F u(java.lang.String str) {
            return new H50.F(java.text.MessageFormat.format(P50.a.d().h, str, str));
        }

        public java.util.Map<java.lang.String, e60.InterfaceC0783b0> v(java.io.BufferedReader bufferedReader) throws java.io.IOException {
            java.util.TreeMap treeMap = new java.util.TreeMap();
            while (true) {
                java.lang.String line = bufferedReader.readLine();
                if (line == null) {
                    return treeMap;
                }
                int iIndexOf = line.indexOf(9);
                if (iIndexOf < 0) {
                    throw s(line);
                }
                java.lang.String strSubstring = line.substring(iIndexOf + 1);
                e60.M mJ0 = e60.M.J0(line.substring(0, iIndexOf));
                if (strSubstring.endsWith("^{}")) {
                    java.lang.String strSubstring2 = strSubstring.substring(0, strSubstring.length() - 3);
                    e60.InterfaceC0783b0 interfaceC0783b0 = (e60.InterfaceC0783b0) treeMap.get(strSubstring2);
                    if (interfaceC0783b0 == null) {
                        throw u(strSubstring2);
                    }
                    if (interfaceC0783b0.d() != null) {
                        throw r(java.lang.String.valueOf(strSubstring2) + "^{}");
                    }
                    treeMap.put(strSubstring2, new e60.O.b(e60.InterfaceC0783b0.a.NETWORK, strSubstring2, interfaceC0783b0.a(), mJ0));
                } else if (((e60.InterfaceC0783b0) treeMap.put(strSubstring, new e60.O.a(e60.InterfaceC0783b0.a.NETWORK, strSubstring, mJ0))) != null) {
                    throw r(strSubstring);
                }
            }
        }
    }

    /* renamed from: org.eclipse.jgit.transport.y1$f */
    public class f extends org.eclipse.jgit.transport.C1386y1.h {
        public f(java.lang.String str) {
            super(str);
        }

        @Override // org.eclipse.jgit.transport.C1386y1.h
        public void c() throws java.lang.Throwable {
            this.e.close();
            if (this.d == null) {
                h();
            }
            f();
            this.g.a(org.eclipse.jgit.transport.C1386y1.this.n3(this.d));
        }
    }

    /* renamed from: org.eclipse.jgit.transport.y1$g */
    public class g extends org.eclipse.jgit.transport.C1386y1.h {
        public boolean j;

        public g(java.lang.String str) {
            super(str);
        }

        @Override // org.eclipse.jgit.transport.C1386y1.h
        public void c() throws java.lang.Throwable {
            this.e.close();
            if (this.d == null) {
                if (this.e.f() == 0) {
                    if (!this.j) {
                        throw new H50.T(org.eclipse.jgit.transport.C1386y1.this.b, P50.a.d().qb);
                    }
                    return;
                }
                h();
            }
            this.e.s();
            f();
            this.g.a(org.eclipse.jgit.transport.C1386y1.this.n3(this.d));
            if (!this.j) {
                this.g.a(this.f);
            }
            this.d = null;
        }
    }

    /* renamed from: org.eclipse.jgit.transport.y1$h */
    public abstract class h {
        public static volatile /* synthetic */ int[] i;
        public final java.lang.String a;
        public final java.lang.String b;
        public final java.lang.String c;
        public r60.InterfaceC1532a d;
        public org.eclipse.jgit.transport.C1386y1.h.b e = new org.eclipse.jgit.transport.C1386y1.h.b();
        public final org.eclipse.jgit.transport.C1386y1.h.a f;
        public final w60.y g;

        /* renamed from: org.eclipse.jgit.transport.y1$h$a */
        public class a extends java.io.InputStream {
            public a() {
            }

            @Override // java.io.InputStream
            public int read() throws java.io.IOException {
                org.eclipse.jgit.transport.C1386y1.h.this.c();
                return -1;
            }

            @Override // java.io.InputStream
            public long skip(long j) throws java.io.IOException {
                org.eclipse.jgit.transport.C1386y1.h.this.c();
                return 0L;
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
                org.eclipse.jgit.transport.C1386y1.h.this.c();
                return -1;
            }
        }

        /* renamed from: org.eclipse.jgit.transport.y1$h$b */
        public class b extends v60.h0 {
            public b() {
                super(org.eclipse.jgit.transport.C1386y1.this.E.k());
            }

            @Override // v60.h0
            public java.io.OutputStream o() throws java.io.IOException {
                org.eclipse.jgit.transport.C1386y1.h.this.g();
                org.eclipse.jgit.transport.C1386y1.h.this.d.r(0);
                return org.eclipse.jgit.transport.C1386y1.h.this.d.c();
            }
        }

        public h(java.lang.String str) {
            this.a = str;
            this.b = "application/x-" + str + "-request";
            this.c = "application/x-" + str + "-result";
            org.eclipse.jgit.transport.C1386y1.h.a aVar = new org.eclipse.jgit.transport.C1386y1.h.a();
            this.f = aVar;
            this.g = new w60.y(aVar);
        }

        public static /* synthetic */ int[] a() {
            int[] iArr = i;
            if (iArr != null) {
                return iArr;
            }
            int[] iArr2 = new int[org.eclipse.jgit.transport.M.e.values().length];
            try {
                iArr2[org.eclipse.jgit.transport.M.e.BASIC.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.M.e.DIGEST.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.M.e.NEGOTIATE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.M.e.NONE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            i = iArr2;
            return iArr2;
        }

        public abstract void c() throws java.io.IOException;

        public java.io.InputStream d() {
            return this.g;
        }

        public org.eclipse.jgit.transport.C1386y1.h.b e() {
            return this.e;
        }

        public void f() throws java.io.IOException {
            int iH = v60.C1764z.h(this.d);
            if (iH == 200) {
                java.lang.String strA = this.d.a();
                if (this.c.equals(strA)) {
                    return;
                }
                this.d.getInputStream().close();
                throw org.eclipse.jgit.transport.C1386y1.this.B3(this.c, strA);
            }
            throw new H50.T(org.eclipse.jgit.transport.C1386y1.this.b, java.lang.String.valueOf(iH) + org.eclipse.jgit.transport.M.c + this.d.t());
        }

        public void g() throws java.io.IOException {
            r60.InterfaceC1532a interfaceC1532aG3 = org.eclipse.jgit.transport.C1386y1.this.g3("POST", new java.net.URL(org.eclipse.jgit.transport.C1386y1.this.C, this.a), org.eclipse.jgit.transport.C1386y1.c.GZIP);
            this.d = interfaceC1532aG3;
            interfaceC1532aG3.n(false);
            this.d.i(true);
            this.d.setRequestProperty("Content-Type", this.b);
            this.d.setRequestProperty("Accept", this.c);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(7:66|(6:68|(1:(1:73))|78|154|79|(3:(1:82)|87|(1:159)(3:91|174|171))(3:157|94|95))(2:75|(1:77))|74|78|154|79|(0)(0)) */
        /* JADX WARN: Code restructure failed: missing block: B:83:0x0140, code lost:
        
            r6 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x0141, code lost:
        
            r5 = r7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:85:0x0144, code lost:
        
            r5 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x0145, code lost:
        
            r7 = r5;
            r5 = r7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:93:0x0173, code lost:
        
            throw new H50.T(r14.h.b, P50.a.d().d8);
         */
        /* JADX WARN: Removed duplicated region for block: B:131:0x024d  */
        /* JADX WARN: Removed duplicated region for block: B:157:0x0174 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:164:0x025a A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:81:0x0134  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void h() throws java.lang.Throwable {
            java.lang.Throwable th;
            java.lang.Throwable th2;
            int iH;
            org.eclipse.jgit.transport.AbstractC1369t abstractC1369tW;
            v60.h0 dVar = new v60.h0.d(org.eclipse.jgit.transport.C1386y1.this.E.k());
            try {
                java.util.zip.GZIPOutputStream gZIPOutputStream = new java.util.zip.GZIPOutputStream(dVar);
                try {
                    this.e.B(gZIPOutputStream, null);
                    if (this.e.f() < dVar.f()) {
                        dVar = this.e;
                    }
                    gZIPOutputStream.close();
                    java.util.EnumSet enumSetNoneOf = java.util.EnumSet.noneOf(org.eclipse.jgit.transport.M.e.class);
                    int i2 = 0;
                    org.eclipse.jgit.transport.M m = null;
                    loop0: while (true) {
                        int i3 = 1;
                        while (true) {
                            try {
                                try {
                                    g();
                                    if (dVar != this.e) {
                                        this.d.setRequestProperty("Content-Encoding", v60.C1764z.z);
                                    }
                                    this.d.o((int) dVar.f());
                                    try {
                                        java.io.OutputStream outputStreamC = this.d.c();
                                        try {
                                            dVar.B(outputStreamC, null);
                                            if (outputStreamC != null) {
                                                outputStreamC.close();
                                            }
                                            iH = v60.C1764z.h(this.d);
                                        } catch (java.lang.Throwable th3) {
                                            th2 = th3;
                                            if (outputStreamC != null) {
                                                try {
                                                    outputStreamC.close();
                                                } catch (java.lang.Throwable th4) {
                                                    th = th4;
                                                    if (th2 == null) {
                                                        throw th;
                                                    }
                                                    if (th2 != th) {
                                                        th2.addSuppressed(th);
                                                    }
                                                    throw th2;
                                                }
                                            }
                                            throw th2;
                                        }
                                    } catch (java.lang.Throwable th5) {
                                        th = th5;
                                        th2 = null;
                                    }
                                } catch (java.io.InterruptedIOException e) {
                                    throw e;
                                } catch (java.net.SocketException e2) {
                                    throw e2;
                                }
                            } catch (javax.net.ssl.SSLHandshakeException e3) {
                                e = e3;
                            } catch (java.io.IOException e4) {
                                e = e4;
                            }
                            if (iH == 301 || iH == 302 || iH == 307 || iH == 308) {
                                if (org.eclipse.jgit.transport.C1386y1.this.E.i() != org.eclipse.jgit.transport.N.b.TRUE) {
                                    return;
                                }
                                org.eclipse.jgit.transport.C1386y1 c1386y1 = org.eclipse.jgit.transport.C1386y1.this;
                                int i4 = i2 + 1;
                                try {
                                    c1386y1.B = c1386y1.q3(this.d.g(), this.d.j("Location"), java.lang.String.valueOf('/') + this.a, i2);
                                    try {
                                        org.eclipse.jgit.transport.C1386y1 c1386y12 = org.eclipse.jgit.transport.C1386y1.this;
                                        c1386y12.C = c1386y12.x3(c1386y12.B);
                                        i2 = i4;
                                    } catch (java.net.MalformedURLException e5) {
                                        throw new H50.T(org.eclipse.jgit.transport.C1386y1.this.b, java.text.MessageFormat.format(P50.a.d().i6, org.eclipse.jgit.transport.C1386y1.this.C, org.eclipse.jgit.transport.C1386y1.this.B), e5);
                                    }
                                } catch (javax.net.ssl.SSLHandshakeException e6) {
                                    e = e6;
                                    i2 = i4;
                                    org.eclipse.jgit.transport.C1386y1.this.f3(e);
                                } catch (java.io.IOException e7) {
                                    e = e7;
                                    i2 = i4;
                                    if (m == null && org.eclipse.jgit.transport.C1386y1.this.H.d() == org.eclipse.jgit.transport.M.e.NONE) {
                                        throw e;
                                    }
                                    org.eclipse.jgit.transport.M.e eVarD = org.eclipse.jgit.transport.C1386y1.this.H.d();
                                    org.eclipse.jgit.transport.M.e eVar = org.eclipse.jgit.transport.M.e.NONE;
                                    if (eVarD == eVar) {
                                        enumSetNoneOf.add(org.eclipse.jgit.transport.C1386y1.this.H.d());
                                    }
                                    org.eclipse.jgit.transport.C1386y1.this.H = eVar.method(null);
                                    m = org.eclipse.jgit.transport.C1386y1.this.H;
                                }
                            } else {
                                if (iH != 401) {
                                    if (iH == 403) {
                                        throw new H50.T(org.eclipse.jgit.transport.C1386y1.this.b, java.text.MessageFormat.format(P50.a.d().Ma, org.eclipse.jgit.transport.C1386y1.this.C, this.a));
                                    }
                                    if (iH != 404) {
                                        return;
                                    }
                                    org.eclipse.jgit.transport.C1386y1 c1386y13 = org.eclipse.jgit.transport.C1386y1.this;
                                    throw c1386y13.Y2(c1386y13.b, this.d.g(), this.d.t());
                                }
                                org.eclipse.jgit.transport.M mE = org.eclipse.jgit.transport.M.e(this.d, enumSetNoneOf);
                                int i5 = a()[mE.d().ordinal()];
                                if (i5 == 1) {
                                    throw new H50.T(org.eclipse.jgit.transport.C1386y1.this.b, java.text.MessageFormat.format(P50.a.d().z, this.d.g()));
                                }
                                if (i5 != 4) {
                                    enumSetNoneOf.add(org.eclipse.jgit.transport.M.e.NEGOTIATE);
                                    if (m == null || m.d() != mE.d()) {
                                        if (m != null) {
                                            enumSetNoneOf.add(m.d());
                                        }
                                    }
                                    org.eclipse.jgit.transport.C1386y1.this.H = mE;
                                    abstractC1369tW = org.eclipse.jgit.transport.C1386y1.this.w();
                                    if (abstractC1369tW != null) {
                                        throw new H50.T(org.eclipse.jgit.transport.C1386y1.this.b, P50.a.d().L7);
                                    }
                                    if (i3 > 1) {
                                        abstractC1369tW.f(org.eclipse.jgit.transport.C1386y1.this.B);
                                    }
                                    if (3 < i3 || !org.eclipse.jgit.transport.C1386y1.this.H.b(org.eclipse.jgit.transport.C1386y1.this.B, abstractC1369tW)) {
                                        break loop0;
                                    }
                                    i3++;
                                    m = mE;
                                } else {
                                    enumSetNoneOf.add(org.eclipse.jgit.transport.M.e.NEGOTIATE);
                                    if (m != null) {
                                        enumSetNoneOf.add(m.d());
                                    }
                                }
                                i3 = 1;
                                org.eclipse.jgit.transport.C1386y1.this.H = mE;
                                abstractC1369tW = org.eclipse.jgit.transport.C1386y1.this.w();
                                if (abstractC1369tW != null) {
                                }
                            }
                        }
                        org.eclipse.jgit.transport.C1386y1.this.H = eVar.method(null);
                        m = org.eclipse.jgit.transport.C1386y1.this.H;
                    }
                } catch (java.lang.Throwable th6) {
                    try {
                        gZIPOutputStream.close();
                        throw th6;
                    } catch (java.lang.Throwable th7) {
                        th = th6;
                        th = th7;
                        if (th == null) {
                            throw th;
                        }
                        if (th != th) {
                            try {
                                th.addSuppressed(th);
                            } catch (java.io.IOException unused) {
                                dVar = this.e;
                            }
                        }
                        throw th;
                    }
                }
            } catch (java.lang.Throwable th8) {
                th = th8;
                th = null;
            }
        }
    }

    /* renamed from: org.eclipse.jgit.transport.y1$i */
    public class i extends org.eclipse.jgit.transport.AbstractC1343k {
        public org.eclipse.jgit.transport.C1386y1.g L0;

        public i(java.io.InputStream inputStream) throws H50.T {
            super(org.eclipse.jgit.transport.C1386y1.this);
            this.p = true;
            r(inputStream, w60.f.a);
            this.o = false;
            z();
        }

        @Override // org.eclipse.jgit.transport.AbstractC1343k
        public void F0() {
            this.L0.j = true;
        }

        @Override // org.eclipse.jgit.transport.AbstractC1343k
        public void V(e60.Y y, java.util.Collection<e60.InterfaceC0783b0> collection, java.util.Set<e60.M> set, java.io.OutputStream outputStream) throws H50.T {
            try {
                org.eclipse.jgit.transport.C1386y1.g gVar = org.eclipse.jgit.transport.C1386y1.this.new g("git-upload-pack");
                this.L0 = gVar;
                r(gVar.d(), this.L0.e());
                super.V(y, collection, set, outputStream);
            } finally {
                this.L0 = null;
            }
        }
    }

    /* renamed from: org.eclipse.jgit.transport.y1$j */
    public class j extends org.eclipse.jgit.transport.AbstractC1346l {
        public j(java.io.InputStream inputStream) throws H50.T {
            super(org.eclipse.jgit.transport.C1386y1.this);
            this.p = true;
            r(inputStream, w60.f.a);
            this.o = false;
            z();
        }

        @Override // org.eclipse.jgit.transport.AbstractC1346l
        public void R(e60.Y y, java.util.Map<java.lang.String, org.eclipse.jgit.transport.X0> map, java.io.OutputStream outputStream) throws H50.T {
            org.eclipse.jgit.transport.C1386y1.g gVar = org.eclipse.jgit.transport.C1386y1.this.new g("git-receive-pack");
            r(gVar.d(), gVar.e());
            super.R(y, map, outputStream);
        }
    }

    public C1386y1(e60.n0 n0Var, org.eclipse.jgit.transport.G1 g1) throws H50.B {
        super(n0Var, g1);
        this.G = true;
        this.H = org.eclipse.jgit.transport.M.e.NONE.method(null);
        this.K = false;
        t3(g1);
        org.eclipse.jgit.transport.N n = new org.eclipse.jgit.transport.N(n0Var.z(), g1);
        this.E = n;
        this.F = java.net.ProxySelector.getDefault();
        this.J = n.o();
        b60.C0535b c0535bD3 = d3(n);
        this.L = c0535bD3;
        this.M = a3(c0535bD3, this.C);
    }

    public static void V2(r60.InterfaceC1532a interfaceC1532a, java.util.List<java.lang.String> list) {
        for (java.lang.String str : list) {
            int iIndexOf = str.indexOf(58);
            java.lang.String strTrim = iIndexOf > 0 ? str.substring(0, iIndexOf).trim() : null;
            if (strTrim == null || strTrim.isEmpty()) {
                N.i(java.text.MessageFormat.format(P50.a.d().L5, str));
            } else if (v60.C1764z.j(strTrim, 0) != strTrim.length()) {
                N.i(java.text.MessageFormat.format(P50.a.d().M5, str));
            } else {
                java.lang.String strTrim2 = str.substring(iIndexOf + 1).trim();
                if (java.nio.charset.StandardCharsets.US_ASCII.newEncoder().canEncode(strTrim2)) {
                    interfaceC1532a.setRequestProperty(strTrim, strTrim2);
                } else {
                    N.i(java.text.MessageFormat.format(P50.a.d().N5, str));
                }
            }
        }
    }

    public static java.util.Set<java.net.HttpCookie> a3(b60.C0535b c0535b, java.net.URL url) {
        return c0535b != null ? b3(c0535b.a(true), url) : java.util.Collections.emptySet();
    }

    public static java.util.Set<java.net.HttpCookie> b3(java.util.Set<java.net.HttpCookie> set, java.net.URL url) {
        java.util.HashSet hashSet = new java.util.HashSet();
        for (java.net.HttpCookie httpCookie : set) {
            if (!httpCookie.hasExpired() && k3(url.getHost(), httpCookie.getDomain()) && l3(url.getPath(), httpCookie.getPath()) && (!httpCookie.getSecure() || "https".equals(url.getProtocol()))) {
                hashSet.add(httpCookie);
            }
        }
        return hashSet;
    }

    public static b60.C0535b d3(org.eclipse.jgit.transport.N n) {
        if (v60.e0.e(n.f())) {
            return null;
        }
        try {
            return b60.C0536c.b(n).a(java.nio.file.Paths.get(n.f(), new java.lang.String[0]));
        } catch (java.nio.file.InvalidPathException e2) {
            N.s(java.text.MessageFormat.format(P50.a.d().N2, n.f()), e2);
            return null;
        }
    }

    public static boolean k3(java.lang.String str, java.lang.String str2) {
        java.util.Locale locale = java.util.Locale.ROOT;
        java.lang.String lowerCase = str2.toLowerCase(locale);
        java.lang.String lowerCase2 = str.toLowerCase(locale);
        if (lowerCase2.equals(lowerCase)) {
            return true;
        }
        return lowerCase2.endsWith(lowerCase) && lowerCase2.charAt((lowerCase2.length() - lowerCase.length()) - 1) == '.';
    }

    public static boolean l3(java.lang.String str, java.lang.String str2) {
        if (str2.equals(str)) {
            return true;
        }
        if (!str2.endsWith(K50.c.r)) {
            str2 = str2 + K50.c.r;
        }
        return str.startsWith(str2);
    }

    public final void A3(boolean z) {
        try {
            z3(v60.g0.i().s(), z);
        } catch (H50.C0246g | java.io.IOException e2) {
            N.b(e2.getMessage(), e2);
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // org.eclipse.jgit.transport.AbstractC1365r1
    public org.eclipse.jgit.transport.B B1() throws H50.T, H50.B {
        try {
            r60.InterfaceC1532a interfaceC1532aW2 = W2("git-upload-pack");
            java.lang.Throwable th = null;
            try {
                java.io.InputStream inputStreamN3 = n3(interfaceC1532aW2);
                try {
                    org.eclipse.jgit.transport.B bC3 = c3(interfaceC1532aW2, inputStreamN3, "git-upload-pack");
                    if (inputStreamN3 != null) {
                        inputStreamN3.close();
                    }
                    return bC3;
                } catch (java.lang.Throwable th2) {
                    if (inputStreamN3 != null) {
                        inputStreamN3.close();
                    }
                    throw th2;
                }
            } catch (java.lang.Throwable th3) {
                if (0 == 0) {
                    throw th3;
                }
                if (null != th3) {
                    th.addSuppressed(th3);
                }
                throw null;
            }
        } catch (H50.B e2) {
            throw e2;
        } catch (H50.T e3) {
            throw e3;
        } catch (java.io.IOException e4) {
            throw new H50.T(this.b, P50.a.d().S3, e4);
        }
    }

    public java.io.IOException B3(java.lang.String str, java.lang.String str2) {
        return new H50.T(this.b, java.text.MessageFormat.format(P50.a.d().w4, str, str2));
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1
    public org.eclipse.jgit.transport.J0 E1() throws H50.T, H50.B {
        try {
            r60.InterfaceC1532a interfaceC1532aW2 = W2("git-receive-pack");
            java.lang.Throwable th = null;
            try {
                java.io.InputStream inputStreamN3 = n3(interfaceC1532aW2);
                try {
                    if (!i3(interfaceC1532aW2, "git-receive-pack")) {
                        if (this.G) {
                            throw new H50.B(P50.a.d().U9);
                        }
                        throw new H50.B(P50.a.d().Za);
                    }
                    org.eclipse.jgit.transport.J0 j0V3 = v3("git-receive-pack", interfaceC1532aW2, inputStreamN3);
                    if (inputStreamN3 != null) {
                        inputStreamN3.close();
                    }
                    return j0V3;
                } finally {
                }
            } catch (java.lang.Throwable th2) {
                if (0 == 0) {
                    throw th2;
                }
                if (null != th2) {
                    th.addSuppressed(th2);
                }
                throw null;
            }
        } catch (H50.B e2) {
            throw e2;
        } catch (H50.T e3) {
            throw e3;
        } catch (java.io.IOException e4) {
            throw new H50.T(this.b, P50.a.d().S3, e4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x013b, code lost:
    
        throw new H50.T(r10.b, P50.a.d().d8);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final r60.InterfaceC1532a W2(java.lang.String str) throws H50.T, H50.B {
        r60.InterfaceC1532a interfaceC1532aG3;
        int iH;
        java.net.URL urlE3 = e3(str);
        int i2 = 0;
        int i3 = 1;
        java.util.HashSet hashSet = null;
        while (true) {
            try {
                try {
                    interfaceC1532aG3 = g3("GET", urlE3, org.eclipse.jgit.transport.C1386y1.c.GZIP);
                    if (this.G) {
                        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf("application/x-" + str + "-advertisement"));
                        sb.append(", */*");
                        interfaceC1532aG3.setRequestProperty("Accept", sb.toString());
                    } else {
                        interfaceC1532aG3.setRequestProperty("Accept", "*/*");
                    }
                    iH = v60.C1764z.h(interfaceC1532aG3);
                    o3(interfaceC1532aG3);
                } catch (javax.net.ssl.SSLHandshakeException e2) {
                    e = e2;
                } catch (java.io.IOException e3) {
                    e = e3;
                }
                if (iH == 200) {
                    if (this.H.d() == org.eclipse.jgit.transport.M.e.NONE && interfaceC1532aG3.j("WWW-Authenticate") != null) {
                        this.H = org.eclipse.jgit.transport.M.e(interfaceC1532aG3, hashSet);
                    }
                    return interfaceC1532aG3;
                }
                if (iH != 401) {
                    if (iH != 307 && iH != 308) {
                        if (iH == 403) {
                            throw new H50.T(this.b, java.text.MessageFormat.format(P50.a.d().Ma, this.C, str));
                        }
                        if (iH == 404) {
                            throw Y2(this.b, urlE3, interfaceC1532aG3.t());
                        }
                        switch (iH) {
                            case 301:
                            case 302:
                            case 303:
                                break;
                            default:
                                throw new H50.T(this.b, java.lang.String.valueOf(iH) + org.eclipse.jgit.transport.M.c + interfaceC1532aG3.t());
                        }
                    }
                    if (this.E.i() == org.eclipse.jgit.transport.N.b.FALSE) {
                        throw new H50.T(this.b, java.text.MessageFormat.format(P50.a.d().K9, java.lang.Integer.valueOf(iH)));
                    }
                    int i4 = i2 + 1;
                    try {
                        t3(q3(urlE3, interfaceC1532aG3.j("Location"), e60.C0805v.M, i2));
                        urlE3 = e3(str);
                        i3 = 1;
                        i2 = i4;
                    } catch (javax.net.ssl.SSLHandshakeException e4) {
                        e = e4;
                        i2 = i4;
                        f3(e);
                    } catch (java.io.IOException e5) {
                        e = e5;
                        i2 = i4;
                        org.eclipse.jgit.transport.M.e eVarD = this.H.d();
                        org.eclipse.jgit.transport.M.e eVar = org.eclipse.jgit.transport.M.e.NONE;
                        if (eVarD == eVar) {
                            throw new H50.T(this.b, java.text.MessageFormat.format(P50.a.d().I0, str), e);
                        }
                        if (hashSet == null) {
                            hashSet = new java.util.HashSet();
                        }
                        hashSet.add(this.H.d());
                        this.H = eVar.method(null);
                        i3 = 1;
                    }
                } else {
                    org.eclipse.jgit.transport.M mE = org.eclipse.jgit.transport.M.e(interfaceC1532aG3, hashSet);
                    this.H = mE;
                    if (mE.d() == org.eclipse.jgit.transport.M.e.NONE) {
                        throw new H50.T(this.b, java.text.MessageFormat.format(P50.a.d().z, this.b));
                    }
                    org.eclipse.jgit.transport.AbstractC1369t abstractC1369tW = w();
                    if (abstractC1369tW == null) {
                        throw new H50.T(this.b, P50.a.d().L7);
                    }
                    if (i3 > 1) {
                        abstractC1369tW.f(this.B);
                    }
                    if (3 >= i3 && this.H.b(this.B, abstractC1369tW)) {
                        i3++;
                    }
                }
            } catch (H50.B e6) {
                throw e6;
            } catch (H50.T e7) {
                throw e7;
            } catch (java.io.InterruptedIOException e8) {
                throw new H50.T(this.b, java.text.MessageFormat.format(P50.a.d().G1, urlE3.getHost()), e8);
            } catch (java.net.SocketException e9) {
                throw new H50.T(this.b, P50.a.d().F1, e9);
            }
        }
    }

    public final org.eclipse.jgit.transport.C1386y1.d X2(java.lang.Throwable th) {
        org.eclipse.jgit.transport.C1386y1.d dVar = new org.eclipse.jgit.transport.C1386y1.d(null);
        java.lang.String str = java.text.MessageFormat.format(P50.a.d().ib, this.B.q(null));
        java.lang.String localizedMessage = th.getLocalizedMessage();
        if (localizedMessage == null) {
            localizedMessage = th.toString();
        }
        dVar.a = new org.eclipse.jgit.transport.AbstractC1366s.b(java.lang.String.valueOf(str) + '\n' + java.text.MessageFormat.format(P50.a.d().jb, localizedMessage) + '\n' + P50.a.d().kb);
        dVar.b = new org.eclipse.jgit.transport.AbstractC1366s.f(P50.a.d().nb);
        if (this.a != null) {
            dVar.c = new org.eclipse.jgit.transport.AbstractC1366s.f(java.text.MessageFormat.format(P50.a.d().mb, this.a.B()));
        }
        dVar.d = new org.eclipse.jgit.transport.AbstractC1366s.f(P50.a.d().lb);
        return dVar;
    }

    public final H50.C0264z Y2(org.eclipse.jgit.transport.G1 g1, java.net.URL url, java.lang.String str) {
        return new H50.C0264z(g1, (str == null || str.isEmpty()) ? java.text.MessageFormat.format(P50.a.d().Ad, url) : java.text.MessageFormat.format(P50.a.d().Bd, url, str));
    }

    public final java.util.List<java.net.HttpCookie> Z2(java.lang.String str, java.util.List<java.lang.String> list) {
        java.util.LinkedList<java.net.HttpCookie> linkedList = new java.util.LinkedList();
        java.util.Iterator<java.lang.String> it = list.iterator();
        while (it.hasNext()) {
            linkedList.addAll(java.net.HttpCookie.parse(java.lang.String.valueOf(str) + f40.C0860a.d + it.next()));
        }
        for (java.net.HttpCookie httpCookie : linkedList) {
            java.lang.String domain = httpCookie.getDomain();
            if (domain != null && domain.startsWith(".")) {
                httpCookie.setDomain(domain.substring(1));
            }
        }
        return linkedList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [org.eclipse.jgit.transport.y1$i] */
    public final org.eclipse.jgit.transport.B c3(r60.InterfaceC1532a interfaceC1532a, java.io.InputStream inputStream, java.lang.String str) throws java.io.IOException {
        org.eclipse.jgit.transport.k2 k2VarM3;
        if (i3(interfaceC1532a, str)) {
            p3(inputStream, str);
            k2VarM3 = new org.eclipse.jgit.transport.C1386y1.i(inputStream);
        } else {
            k2VarM3 = m3(inputStream);
        }
        k2VarM3.e(interfaceC1532a.j("Server"));
        return k2VarM3;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1, java.lang.AutoCloseable
    public void close() {
    }

    public final java.net.URL e3(java.lang.String str) throws H50.B {
        try {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append(this.C);
            if (sb.charAt(sb.length() - 1) != '/') {
                sb.append('/');
            }
            sb.append(e60.C0805v.M);
            if (this.G) {
                sb.append(sb.indexOf("?") < 0 ? '?' : '&');
                sb.append("service=");
                sb.append(str);
            }
            return new java.net.URL(sb.toString());
        } catch (java.net.MalformedURLException e2) {
            throw new H50.B(java.text.MessageFormat.format(P50.a.d().z6, this.b), e2);
        }
    }

    public final void f3(java.lang.Throwable th) throws H50.T {
        if (this.K || !y3(th.getCause())) {
            throw new H50.T(this.b, java.text.MessageFormat.format(P50.a.d().hb, this.B.q(null)), th);
        }
        this.K = true;
    }

    public r60.InterfaceC1532a g3(java.lang.String str, java.net.URL url, org.eclipse.jgit.transport.C1386y1.c cVar) throws java.io.IOException {
        if (str == null || url == null || cVar == null) {
            throw null;
        }
        r60.InterfaceC1532a interfaceC1532aA = org.eclipse.jgit.transport.O.A.a(url, v60.C1764z.f(this.F, url));
        if (!this.J && "https".equals(url.getProtocol())) {
            v60.C1764z.b(interfaceC1532aA);
        }
        interfaceC1532aA.n(false);
        interfaceC1532aA.m(str);
        interfaceC1532aA.l(false);
        if (cVar == org.eclipse.jgit.transport.C1386y1.c.GZIP) {
            interfaceC1532aA.setRequestProperty("Accept-Encoding", v60.C1764z.z);
        }
        interfaceC1532aA.setRequestProperty("Pragma", "no-cache");
        if (this.E.m() != null) {
            interfaceC1532aA.setRequestProperty("User-Agent", this.E.m());
        } else if (org.eclipse.jgit.transport.h2.d() != null) {
            interfaceC1532aA.setRequestProperty("User-Agent", org.eclipse.jgit.transport.h2.d());
        }
        int iA0 = a0();
        if (iA0 != -1) {
            int i2 = iA0 * 1000;
            interfaceC1532aA.h(i2);
            interfaceC1532aA.s(i2);
        }
        V2(interfaceC1532aA, this.E.h());
        if (!this.M.isEmpty()) {
            s3(interfaceC1532aA);
        }
        java.util.Map<java.lang.String, java.lang.String> map = this.I;
        if (map != null && !map.isEmpty()) {
            for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : this.I.entrySet()) {
                interfaceC1532aA.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        this.H.c(interfaceC1532aA);
        return interfaceC1532aA;
    }

    public final boolean h3(r60.InterfaceC1532a interfaceC1532a) {
        return v60.C1764z.z.equals(interfaceC1532a.j("Content-Encoding")) || v60.C1764z.A.equals(interfaceC1532a.j("Content-Encoding"));
    }

    public final boolean i3(r60.InterfaceC1532a interfaceC1532a, java.lang.String str) {
        return ("application/x-" + str + "-advertisement").equals(interfaceC1532a.a());
    }

    public final boolean j3(java.net.URL url, java.lang.String str, java.lang.String str2) {
        java.lang.String protocol = url.getProtocol();
        java.util.Locale locale = java.util.Locale.ROOT;
        java.lang.String lowerCase = protocol.toLowerCase(locale);
        int iIndexOf = str.indexOf("://");
        if (iIndexOf < 0) {
            return false;
        }
        java.lang.String lowerCase2 = str.substring(0, iIndexOf).toLowerCase(locale);
        return (lowerCase.equals(lowerCase2) || "https".equals(lowerCase2)) && str.contains(str2);
    }

    public final org.eclipse.jgit.transport.k2 m3(java.io.InputStream inputStream) throws java.io.IOException {
        org.eclipse.jgit.transport.C1386y1.e eVar = new org.eclipse.jgit.transport.C1386y1.e(this.D);
        java.lang.Throwable th = null;
        try {
            java.io.BufferedReader bufferedReaderW3 = w3(inputStream);
            try {
                java.util.Map<java.lang.String, e60.InterfaceC0783b0> mapV = eVar.v(bufferedReaderW3);
                if (!mapV.containsKey("HEAD")) {
                    r60.InterfaceC1532a interfaceC1532aG3 = g3("GET", new java.net.URL(this.C, "HEAD"), org.eclipse.jgit.transport.C1386y1.c.GZIP);
                    int iH = v60.C1764z.h(interfaceC1532aG3);
                    if (iH == 200) {
                        try {
                            java.io.BufferedReader bufferedReaderW32 = w3(n3(interfaceC1532aG3));
                            try {
                                java.lang.String line = bufferedReaderW32.readLine();
                                if (line != null && line.startsWith(U50.H0.q)) {
                                    java.lang.String strSubstring = line.substring(5);
                                    e60.InterfaceC0783b0 cVar = mapV.get(strSubstring);
                                    if (cVar == null) {
                                        cVar = new e60.O.c(e60.InterfaceC0783b0.a.NEW, strSubstring, null);
                                    }
                                    e60.w0 w0Var = new e60.w0("HEAD", cVar);
                                    mapV.put(w0Var.getName(), w0Var);
                                } else if (line != null && e60.M.L0(line)) {
                                    e60.O.c cVar2 = new e60.O.c(e60.InterfaceC0783b0.a.NETWORK, "HEAD", e60.M.J0(line));
                                    mapV.put(cVar2.getName(), cVar2);
                                }
                                bufferedReaderW32.close();
                            } finally {
                            }
                        } finally {
                        }
                    } else if (iH != 404) {
                        throw new H50.T(this.b, java.text.MessageFormat.format(P50.a.d().R0, java.lang.Integer.valueOf(iH), interfaceC1532aG3.t()));
                    }
                }
                org.eclipse.jgit.transport.k2 k2Var = new org.eclipse.jgit.transport.k2(this, eVar);
                k2Var.a(mapV);
                return k2Var;
            } finally {
                if (bufferedReaderW3 != null) {
                    bufferedReaderW3.close();
                }
            }
        } finally {
            if (0 == 0) {
                throw th;
            }
            if (null != th) {
                th.addSuppressed(th);
            }
        }
    }

    public final java.io.InputStream n3(r60.InterfaceC1532a interfaceC1532a) throws java.io.IOException {
        java.io.InputStream inputStream = interfaceC1532a.getInputStream();
        return h3(interfaceC1532a) ? new java.util.zip.GZIPInputStream(inputStream) : inputStream;
    }

    public void o3(r60.InterfaceC1532a interfaceC1532a) {
        if (this.L == null || !this.E.l()) {
            return;
        }
        java.util.LinkedList linkedList = new java.util.LinkedList();
        java.util.List<java.lang.String> listF = interfaceC1532a.f("Set-Cookie");
        if (!listF.isEmpty()) {
            linkedList.addAll(Z2("Set-Cookie", listF));
        }
        java.util.List<java.lang.String> listF2 = interfaceC1532a.f("Set-Cookie2");
        if (!listF2.isEmpty()) {
            linkedList.addAll(Z2("Set-Cookie2", listF2));
        }
        if (linkedList.isEmpty()) {
            return;
        }
        try {
            this.L.a(false).addAll(linkedList);
            this.L.i(this.C);
            this.M.addAll(linkedList);
        } catch (java.io.IOException | java.lang.IllegalArgumentException | java.lang.InterruptedException e2) {
            N.s(java.text.MessageFormat.format(P50.a.d().M2, this.L.c()), e2);
        }
    }

    public final void p3(java.io.InputStream inputStream, java.lang.String str) throws java.io.IOException {
        byte[] bArr = new byte[5];
        v60.A.c(inputStream, bArr, 0, 5);
        if (bArr[4] != 35) {
            throw new H50.T(this.b, java.text.MessageFormat.format(P50.a.d().v4, v60.O.h(bArr)));
        }
        org.eclipse.jgit.transport.C1323d0 c1323d0 = new org.eclipse.jgit.transport.C1323d0(new w60.y(new java.io.ByteArrayInputStream(bArr), inputStream));
        java.lang.String str2 = "# service=" + str;
        java.lang.String strJ = c1323d0.j();
        if (!str2.equals(strJ)) {
            throw new H50.T(this.b, java.text.MessageFormat.format(P50.a.d().t4, str2, strJ));
        }
        while (!org.eclipse.jgit.transport.C1323d0.g(c1323d0.j())) {
        }
    }

    public final org.eclipse.jgit.transport.G1 q3(java.net.URL url, java.lang.String str, java.lang.String str2, int i2) throws H50.T {
        if (str == null || str.isEmpty()) {
            throw new H50.T(this.b, java.text.MessageFormat.format(P50.a.d().J9, this.C));
        }
        if (i2 >= this.E.j()) {
            throw new H50.T(this.b, java.text.MessageFormat.format(P50.a.d().I9, java.lang.Integer.valueOf(this.E.j()), this.C, str));
        }
        try {
            java.lang.String aSCIIString = url.toURI().resolve(new java.net.URI(str)).toASCIIString();
            if (!j3(this.C, aSCIIString, str2)) {
                throw new H50.T(this.b, java.text.MessageFormat.format(P50.a.d().G9, this.C, aSCIIString));
            }
            org.eclipse.jgit.transport.G1 g1 = new org.eclipse.jgit.transport.G1(aSCIIString.substring(0, aSCIIString.indexOf(str2)));
            R60.c cVar = N;
            if (cVar.a()) {
                cVar.M(java.text.MessageFormat.format(P50.a.d().H9, this.b.q(null), java.lang.Integer.valueOf(i2), this.C, g1));
            }
            return g1;
        } catch (java.net.URISyntaxException e2) {
            throw new H50.T(this.b, java.text.MessageFormat.format(P50.a.d().i6, this.C, str), e2);
        }
    }

    public void r3(java.util.Map<java.lang.String, java.lang.String> map) {
        this.I = map;
    }

    public final void s3(r60.InterfaceC1532a interfaceC1532a) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (java.net.HttpCookie httpCookie : this.M) {
            if (!httpCookie.hasExpired()) {
                if (sb.length() > 0) {
                    sb.append(v40.C1658g.b);
                }
                sb.append(httpCookie.toString());
            }
        }
        if (sb.length() > 0) {
            interfaceC1532a.setRequestProperty("Cookie", sb.toString());
        }
    }

    public void t3(org.eclipse.jgit.transport.G1 g1) throws H50.B {
        try {
            this.B = g1;
            this.C = x3(g1);
            this.D = new java.net.URL(this.C, "objects/");
        } catch (java.net.MalformedURLException e2) {
            throw new H50.B(java.text.MessageFormat.format(P50.a.d().z6, g1), e2);
        }
    }

    public void u3(boolean z) {
        this.G = z;
    }

    public final org.eclipse.jgit.transport.J0 v3(java.lang.String str, r60.InterfaceC1532a interfaceC1532a, java.io.InputStream inputStream) throws java.io.IOException {
        p3(inputStream, str);
        org.eclipse.jgit.transport.C1386y1.j jVar = new org.eclipse.jgit.transport.C1386y1.j(inputStream);
        jVar.e(interfaceC1532a.j("Server"));
        return jVar;
    }

    public final java.io.BufferedReader w3(java.io.InputStream inputStream) {
        return new java.io.BufferedReader(new java.io.InputStreamReader(inputStream, java.nio.charset.StandardCharsets.UTF_8));
    }

    public final java.net.URL x3(org.eclipse.jgit.transport.G1 g1) throws java.net.MalformedURLException {
        java.lang.String string = g1.toString();
        if (!string.endsWith(K50.c.r)) {
            string = string + '/';
        }
        return new java.net.URL(string);
    }

    public final boolean y3(java.lang.Throwable th) {
        org.eclipse.jgit.transport.AbstractC1369t abstractC1369tW;
        if (((th instanceof java.security.cert.CertificateException) || (th instanceof java.security.cert.CertPathBuilderException) || (th instanceof java.security.cert.CertPathValidatorException)) && (abstractC1369tW = w()) != null) {
            org.eclipse.jgit.transport.C1386y1.d dVarX2 = X2(th);
            org.eclipse.jgit.transport.AbstractC1366s[] abstractC1366sArrA = dVarX2.a();
            if (abstractC1369tW.h(abstractC1366sArrA) && abstractC1369tW.b(this.b, abstractC1366sArrA)) {
                boolean zD = dVarX2.b.d();
                org.eclipse.jgit.transport.AbstractC1366s.f fVar = dVarX2.c;
                boolean z = fVar != null && fVar.d();
                boolean zD2 = dVarX2.d.d();
                if (zD || z || zD2) {
                    this.J = false;
                    if (zD2) {
                        A3(false);
                    } else if (z) {
                        z3(this.a.z(), false);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final void z3(e60.u0 u0Var, boolean z) {
        java.lang.String str = java.lang.String.valueOf(this.b.k()) + "://" + this.b.e();
        int i2 = this.b.i();
        if (i2 > 0) {
            str = java.lang.String.valueOf(str) + ":" + i2;
        }
        u0Var.V("http", str, org.eclipse.jgit.transport.N.p, z);
        try {
            u0Var.j0();
        } catch (java.io.IOException e2) {
            N.b(P50.a.d().ob, e2);
        }
    }

    public C1386y1(org.eclipse.jgit.transport.G1 g1) throws H50.B {
        super(g1);
        this.G = true;
        this.H = org.eclipse.jgit.transport.M.e.NONE.method(null);
        this.K = false;
        t3(g1);
        org.eclipse.jgit.transport.N n = new org.eclipse.jgit.transport.N(g1);
        this.E = n;
        this.F = java.net.ProxySelector.getDefault();
        this.J = n.o();
        b60.C0535b c0535bD3 = d3(n);
        this.L = c0535bD3;
        this.M = a3(c0535bD3, this.C);
    }
}
