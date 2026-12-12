package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.x1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1383x1 extends org.eclipse.jgit.transport.AbstractC1345k1 implements org.eclipse.jgit.transport.InterfaceC1317b0 {
    public static final java.lang.String C = "ext";
    public static final org.eclipse.jgit.transport.C1 D = new org.eclipse.jgit.transport.C1383x1.a();

    /* renamed from: org.eclipse.jgit.transport.x1$a */
    public class a extends org.eclipse.jgit.transport.C1 {
        public final java.lang.String[] b;
        public final java.util.Set<java.lang.String> c;

        public a() {
            java.lang.String[] strArr = {org.eclipse.jgit.transport.C1336h1.b, "ssh+git", "git+ssh"};
            this.b = strArr;
            this.c = java.util.Collections.unmodifiableSet(new java.util.LinkedHashSet(java.util.Arrays.asList(strArr)));
        }

        @Override // org.eclipse.jgit.transport.C1
        public boolean c(org.eclipse.jgit.transport.G1 g1, e60.n0 n0Var, java.lang.String str) {
            return g1.k() == null ? (g1.e() == null || g1.h() == null || g1.e().length() == 0 || g1.h().length() == 0) ? false : true : super.c(g1, n0Var, str);
        }

        @Override // org.eclipse.jgit.transport.C1
        public int d() {
            return 22;
        }

        @Override // org.eclipse.jgit.transport.C1
        public java.lang.String e() {
            return P50.a.d().mc;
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
        public org.eclipse.jgit.transport.AbstractC1365r1 i(org.eclipse.jgit.transport.G1 g1) throws H50.T, H50.B {
            return new org.eclipse.jgit.transport.C1383x1(g1);
        }

        @Override // org.eclipse.jgit.transport.C1
        public org.eclipse.jgit.transport.AbstractC1365r1 j(org.eclipse.jgit.transport.G1 g1, e60.n0 n0Var, java.lang.String str) throws H50.B {
            return new org.eclipse.jgit.transport.C1383x1(n0Var, g1);
        }
    }

    /* renamed from: org.eclipse.jgit.transport.x1$b */
    public class b extends org.eclipse.jgit.transport.AbstractC1342j1 {
        public b() {
        }

        @Override // org.eclipse.jgit.transport.AbstractC1342j1
        public org.eclipse.jgit.transport.Y0 d(org.eclipse.jgit.transport.G1 g1, org.eclipse.jgit.transport.AbstractC1369t abstractC1369t, v60.AbstractC1745f abstractC1745f, int i) throws H50.T {
            return new org.eclipse.jgit.transport.C1383x1.c(org.eclipse.jgit.transport.C1383x1.this, null);
        }

        @Override // org.eclipse.jgit.transport.AbstractC1342j1
        public java.lang.String e() {
            return org.eclipse.jgit.transport.C1383x1.C;
        }
    }

    /* renamed from: org.eclipse.jgit.transport.x1$c */
    public class c implements org.eclipse.jgit.transport.Y0 {
        public c() {
        }

        @Override // org.eclipse.jgit.transport.Y0
        public java.lang.Process b(java.lang.String str, int i) throws H50.T {
            java.lang.String strT = v60.g0.i().t("GIT_SSH");
            java.util.Locale locale = java.util.Locale.ROOT;
            boolean zContains = strT.toLowerCase(locale).contains("plink");
            java.util.ArrayList arrayList = new java.util.ArrayList();
            arrayList.add(strT);
            if (zContains && !strT.toLowerCase(locale).contains("tortoiseplink")) {
                arrayList.add("-batch");
            }
            if (org.eclipse.jgit.transport.C1383x1.this.l0().i() > 0) {
                arrayList.add(zContains ? "-P" : "-p");
                arrayList.add(java.lang.String.valueOf(org.eclipse.jgit.transport.C1383x1.this.l0().i()));
            }
            if (org.eclipse.jgit.transport.C1383x1.this.l0().l() != null) {
                arrayList.add(java.lang.String.valueOf(org.eclipse.jgit.transport.C1383x1.this.l0().l()) + "@" + org.eclipse.jgit.transport.C1383x1.this.l0().e());
            } else {
                arrayList.add(org.eclipse.jgit.transport.C1383x1.this.l0().e());
            }
            arrayList.add(str);
            try {
                return c(arrayList).start();
            } catch (java.io.IOException e) {
                throw new H50.T(e.getMessage(), e);
            }
        }

        public final java.lang.ProcessBuilder c(java.util.List<java.lang.String> list) {
            java.lang.ProcessBuilder processBuilder = new java.lang.ProcessBuilder(new java.lang.String[0]);
            processBuilder.command(list);
            e60.n0 n0Var = org.eclipse.jgit.transport.C1383x1.this.a;
            java.io.File fileB = n0Var != null ? n0Var.B() : null;
            if (fileB != null) {
                processBuilder.environment().put(e60.C0805v.b0, fileB.getPath());
            }
            return processBuilder;
        }

        @Override // org.eclipse.jgit.transport.Y0
        public void disconnect() {
        }

        public /* synthetic */ c(org.eclipse.jgit.transport.C1383x1 c1383x1, org.eclipse.jgit.transport.C1383x1.c cVar) {
            this();
        }
    }

    /* renamed from: org.eclipse.jgit.transport.x1$d */
    public class d extends org.eclipse.jgit.transport.AbstractC1343k {
        public final java.lang.Process L0;
        public w60.r P0;

        public d() throws H50.T {
            super(org.eclipse.jgit.transport.C1383x1.this);
            try {
                java.lang.Process processB = org.eclipse.jgit.transport.C1383x1.this.H2().b(org.eclipse.jgit.transport.C1383x1.this.M2(org.eclipse.jgit.transport.C1383x1.this.Q()), org.eclipse.jgit.transport.C1383x1.this.a0());
                this.L0 = processB;
                w60.o oVar = new w60.o();
                d(oVar);
                w60.r rVar = new w60.r(processB.getErrorStream(), oVar.a());
                this.P0 = rVar;
                rVar.start();
                r(processB.getInputStream(), processB.getOutputStream());
                try {
                    z();
                } catch (H50.C0264z e) {
                    java.lang.String strL = l();
                    org.eclipse.jgit.transport.C1383x1.this.K2(this.L0.exitValue(), org.eclipse.jgit.transport.C1383x1.this.Q(), strL);
                    throw org.eclipse.jgit.transport.C1383x1.this.L2(e, strL);
                }
            } catch (H50.T e2) {
                close();
                throw e2;
            } catch (java.lang.Throwable th) {
                close();
                throw new H50.T(this.f, P50.a.d().V9, th);
            }
        }

        @Override // org.eclipse.jgit.transport.AbstractC1343k, org.eclipse.jgit.transport.AbstractC1337i, org.eclipse.jgit.transport.AbstractC1331g, org.eclipse.jgit.transport.InterfaceC1361q, java.lang.AutoCloseable
        public void close() {
            j();
            java.lang.Process process = this.L0;
            if (process != null) {
                process.destroy();
            }
            w60.r rVar = this.P0;
            if (rVar != null) {
                try {
                    rVar.c();
                } catch (java.lang.InterruptedException unused) {
                } catch (java.lang.Throwable th) {
                    this.P0 = null;
                    throw th;
                }
                this.P0 = null;
            }
            super.close();
        }
    }

    /* renamed from: org.eclipse.jgit.transport.x1$e */
    public class e extends org.eclipse.jgit.transport.AbstractC1346l {
        public final java.lang.Process K;
        public w60.r L;

        public e() throws H50.T {
            super(org.eclipse.jgit.transport.C1383x1.this);
            try {
                java.lang.Process processB = org.eclipse.jgit.transport.C1383x1.this.H2().b(org.eclipse.jgit.transport.C1383x1.this.M2(org.eclipse.jgit.transport.C1383x1.this.P()), org.eclipse.jgit.transport.C1383x1.this.a0());
                this.K = processB;
                w60.o oVar = new w60.o();
                d(oVar);
                w60.r rVar = new w60.r(processB.getErrorStream(), oVar.a());
                this.L = rVar;
                rVar.start();
                r(processB.getInputStream(), processB.getOutputStream());
                try {
                    z();
                } catch (H50.C0264z e) {
                    java.lang.String strL = l();
                    org.eclipse.jgit.transport.C1383x1.this.K2(this.K.exitValue(), org.eclipse.jgit.transport.C1383x1.this.P(), strL);
                    throw org.eclipse.jgit.transport.C1383x1.this.L2(e, strL);
                }
            } catch (H50.T e2) {
                try {
                    close();
                } catch (java.lang.Exception unused) {
                }
                throw e2;
            } catch (java.lang.Throwable th) {
                try {
                    close();
                } catch (java.lang.Exception unused2) {
                }
                throw new H50.T(this.f, P50.a.d().V9, th);
            }
        }

        @Override // org.eclipse.jgit.transport.AbstractC1346l, org.eclipse.jgit.transport.AbstractC1337i, org.eclipse.jgit.transport.AbstractC1331g, org.eclipse.jgit.transport.InterfaceC1361q, java.lang.AutoCloseable
        public void close() {
            j();
            java.lang.Process process = this.K;
            if (process != null) {
                process.destroy();
            }
            w60.r rVar = this.L;
            if (rVar != null) {
                try {
                    rVar.c();
                } catch (java.lang.InterruptedException unused) {
                } catch (java.lang.Throwable th) {
                    this.L = null;
                    throw th;
                }
                this.L = null;
            }
            super.close();
        }
    }

    public C1383x1(e60.n0 n0Var, org.eclipse.jgit.transport.G1 g1) {
        super(n0Var, g1);
        N2();
    }

    public static boolean O2() {
        return v60.g0.i().t("GIT_SSH") != null;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1
    public org.eclipse.jgit.transport.B B1() throws H50.T {
        return new org.eclipse.jgit.transport.C1383x1.d();
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1
    public org.eclipse.jgit.transport.J0 E1() throws H50.T {
        return new org.eclipse.jgit.transport.C1383x1.e();
    }

    public void K2(int i, java.lang.String str, java.lang.String str2) throws H50.T {
        if (i == 127) {
            throw new H50.T(this.b, java.text.MessageFormat.format(P50.a.d().v0, M2(str)), (str2 == null || str2.length() <= 0) ? null : new java.io.IOException(str2));
        }
    }

    public H50.C0264z L2(H50.C0264z c0264z, java.lang.String str) {
        if (str == null || str.length() == 0) {
            return c0264z;
        }
        java.lang.String strH = this.b.h();
        if (this.b.k() != null && this.b.h().startsWith("/~")) {
            strH = this.b.h().substring(1);
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("fatal: ");
        sb.append(v60.L.c.c(strH));
        sb.append(": ");
        if (str.startsWith(sb.toString())) {
            str = str.substring(sb.length());
        }
        return new H50.C0264z(this.b, str);
    }

    public java.lang.String M2(java.lang.String str) {
        java.lang.String strH = this.b.h();
        if (this.b.k() != null && this.b.h().startsWith("/~")) {
            strH = this.b.h().substring(1);
        }
        return str + ' ' + v60.L.c.c(strH);
    }

    public final void N2() {
        if (O2()) {
            J2(new org.eclipse.jgit.transport.C1383x1.b());
        }
    }

    public C1383x1(org.eclipse.jgit.transport.G1 g1) {
        super(g1);
        N2();
    }
}
