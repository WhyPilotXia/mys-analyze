package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class B1 extends org.eclipse.jgit.transport.AbstractC1365r1 implements org.eclipse.jgit.transport.InterfaceC1317b0 {
    public static final org.eclipse.jgit.transport.C1 B = new org.eclipse.jgit.transport.B1.a();
    public final java.io.File A;

    public class a extends org.eclipse.jgit.transport.C1 {
        @Override // org.eclipse.jgit.transport.C1
        public boolean c(org.eclipse.jgit.transport.G1 g1, e60.n0 n0Var, java.lang.String str) {
            if (g1.h() != null && g1.i() <= 0 && g1.l() == null && g1.g() == null && g1.e() == null) {
                return g1.k() == null || h().contains(g1.k());
            }
            return false;
        }

        @Override // org.eclipse.jgit.transport.C1
        public java.lang.String e() {
            return P50.a.d().kc;
        }

        @Override // org.eclipse.jgit.transport.C1
        public java.util.Set<java.lang.String> h() {
            return java.util.Collections.singleton("file");
        }

        @Override // org.eclipse.jgit.transport.C1
        public org.eclipse.jgit.transport.AbstractC1365r1 i(org.eclipse.jgit.transport.G1 g1) throws H50.T, H50.B {
            v60.AbstractC1745f abstractC1745f = v60.AbstractC1745f.f;
            java.io.File fileP = abstractC1745f.P(new java.io.File("."), g1.h());
            if (fileP.isFile()) {
                return new org.eclipse.jgit.transport.C1374u1(g1, fileP);
            }
            java.io.File fileI = e60.r0.a.i(fileP, abstractC1745f);
            if (fileI != null) {
                return new org.eclipse.jgit.transport.B1(g1, fileI);
            }
            throw new H50.C0264z(g1, P50.a.d().f8);
        }

        @Override // org.eclipse.jgit.transport.C1
        public org.eclipse.jgit.transport.AbstractC1365r1 j(org.eclipse.jgit.transport.G1 g1, e60.n0 n0Var, java.lang.String str) throws H50.C0264z {
            java.io.File fileP = n0Var.P().P(n0Var.W0() ? n0Var.B() : n0Var.I0(), g1.h());
            if (fileP.isFile()) {
                return new org.eclipse.jgit.transport.C1374u1(n0Var, g1, fileP);
            }
            java.io.File fileI = e60.r0.a.i(fileP, n0Var.P());
            if (fileI != null) {
                return new org.eclipse.jgit.transport.B1(n0Var, g1, fileI);
            }
            throw new H50.C0264z(g1, P50.a.d().f8);
        }
    }

    public class b extends org.eclipse.jgit.transport.AbstractC1343k {
        public java.lang.Process L0;
        public java.lang.Thread P0;

        public b() throws H50.T {
            super(org.eclipse.jgit.transport.B1.this);
            w60.o oVar = new w60.o();
            d(oVar);
            java.lang.Process processO2 = org.eclipse.jgit.transport.B1.this.O2(org.eclipse.jgit.transport.B1.this.Q());
            this.L0 = processO2;
            w60.r rVar = new w60.r(processO2.getErrorStream(), oVar.a());
            this.P0 = rVar;
            rVar.start();
            r(new java.io.BufferedInputStream(this.L0.getInputStream()), new java.io.BufferedOutputStream(this.L0.getOutputStream()));
            z();
        }

        @Override // org.eclipse.jgit.transport.AbstractC1343k, org.eclipse.jgit.transport.AbstractC1337i, org.eclipse.jgit.transport.AbstractC1331g, org.eclipse.jgit.transport.InterfaceC1361q, java.lang.AutoCloseable
        public void close() {
            super.close();
            java.lang.Process process = this.L0;
            if (process != null) {
                try {
                    process.waitFor();
                } catch (java.lang.InterruptedException unused) {
                } catch (java.lang.Throwable th) {
                    this.L0 = null;
                    throw th;
                }
                this.L0 = null;
            }
            java.lang.Thread thread = this.P0;
            if (thread != null) {
                try {
                    thread.join();
                } catch (java.lang.InterruptedException unused2) {
                } catch (java.lang.Throwable th2) {
                    this.P0 = null;
                    throw th2;
                }
                this.P0 = null;
            }
        }
    }

    public class c extends org.eclipse.jgit.transport.AbstractC1346l {
        public java.lang.Process K;
        public java.lang.Thread L;

        public c() throws H50.T {
            super(org.eclipse.jgit.transport.B1.this);
            w60.o oVar = new w60.o();
            d(oVar);
            java.lang.Process processO2 = org.eclipse.jgit.transport.B1.this.O2(org.eclipse.jgit.transport.B1.this.P());
            this.K = processO2;
            w60.r rVar = new w60.r(processO2.getErrorStream(), oVar.a());
            this.L = rVar;
            rVar.start();
            r(new java.io.BufferedInputStream(this.K.getInputStream()), new java.io.BufferedOutputStream(this.K.getOutputStream()));
            z();
        }

        @Override // org.eclipse.jgit.transport.AbstractC1346l, org.eclipse.jgit.transport.AbstractC1337i, org.eclipse.jgit.transport.AbstractC1331g, org.eclipse.jgit.transport.InterfaceC1361q, java.lang.AutoCloseable
        public void close() {
            super.close();
            java.lang.Process process = this.K;
            if (process != null) {
                try {
                    process.waitFor();
                } catch (java.lang.InterruptedException unused) {
                } catch (java.lang.Throwable th) {
                    this.K = null;
                    throw th;
                }
                this.K = null;
            }
            java.lang.Thread thread = this.L;
            if (thread != null) {
                try {
                    thread.join();
                } catch (java.lang.InterruptedException unused2) {
                } catch (java.lang.Throwable th2) {
                    this.L = null;
                    throw th2;
                }
                this.L = null;
            }
        }
    }

    public B1(e60.n0 n0Var, org.eclipse.jgit.transport.G1 g1, java.io.File file) {
        super(n0Var, g1);
        this.A = file;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1
    public org.eclipse.jgit.transport.B B1() throws H50.T {
        java.lang.String strQ = Q();
        return ("git-upload-pack".equals(strQ) || "git upload-pack".equals(strQ)) ? new org.eclipse.jgit.transport.Q(this, new s60.i() { // from class: org.eclipse.jgit.transport.A1
            @Override // s60.i
            public final org.eclipse.jgit.transport.f2 b(java.lang.Object obj, e60.n0 n0Var) {
                return this.b.L2((java.lang.Void) obj, n0Var);
            }
        }, null, N2()) : new org.eclipse.jgit.transport.B1.b();
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1
    public org.eclipse.jgit.transport.J0 E1() throws H50.T {
        java.lang.String strP = P();
        return ("git-receive-pack".equals(strP) || "git receive-pack".equals(strP)) ? new org.eclipse.jgit.transport.T(this, new s60.InterfaceC1569c() { // from class: org.eclipse.jgit.transport.z1
            @Override // s60.InterfaceC1569c
            public final org.eclipse.jgit.transport.P0 b(java.lang.Object obj, e60.n0 n0Var) {
                return this.b.M2((java.lang.Void) obj, n0Var);
            }
        }, null, N2()) : new org.eclipse.jgit.transport.B1.c();
    }

    public org.eclipse.jgit.transport.P0 J2(e60.n0 n0Var) {
        return new org.eclipse.jgit.transport.P0(n0Var);
    }

    public org.eclipse.jgit.transport.f2 K2(e60.n0 n0Var) {
        return new org.eclipse.jgit.transport.f2(n0Var);
    }

    public final /* synthetic */ org.eclipse.jgit.transport.f2 L2(java.lang.Void r1, e60.n0 n0Var) throws s60.C1572f, s60.C1573g {
        return K2(n0Var);
    }

    public final /* synthetic */ org.eclipse.jgit.transport.P0 M2(java.lang.Void r1, e60.n0 n0Var) throws s60.C1572f, s60.C1573g {
        return J2(n0Var);
    }

    public final e60.n0 N2() throws H50.T {
        try {
            e60.o0 o0Var = new e60.o0();
            e60.n0 n0Var = this.a;
            return o0Var.C(n0Var != null ? n0Var.P() : v60.AbstractC1745f.f).D(this.A).g();
        } catch (java.io.IOException e) {
            H50.T t = new H50.T(this.b, P50.a.d().Z7);
            t.initCause(e);
            throw t;
        }
    }

    public java.lang.Process O2(java.lang.String str) throws H50.T {
        try {
            java.lang.ProcessBuilder processBuilderU = this.a.P().U(str, new java.lang.String[]{"."});
            processBuilderU.directory(this.A);
            java.util.Map<java.lang.String, java.lang.String> mapEnvironment = processBuilderU.environment();
            mapEnvironment.remove(e60.C0805v.f0);
            mapEnvironment.remove("GIT_CONFIG");
            mapEnvironment.remove("GIT_CONFIG_PARAMETERS");
            mapEnvironment.remove(e60.C0805v.b0);
            mapEnvironment.remove(e60.C0805v.c0);
            mapEnvironment.remove("GIT_GRAFT_FILE");
            mapEnvironment.remove(e60.C0805v.d0);
            mapEnvironment.remove("GIT_NO_REPLACE_OBJECTS");
            return processBuilderU.start();
        } catch (java.io.IOException e) {
            throw new H50.T(this.b, e.getMessage(), e);
        }
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1, java.lang.AutoCloseable
    public void close() {
    }

    public B1(org.eclipse.jgit.transport.G1 g1, java.io.File file) {
        super(g1);
        this.A = file;
    }
}
