package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.u1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1374u1 extends org.eclipse.jgit.transport.AbstractC1365r1 implements org.eclipse.jgit.transport.InterfaceC1371t1 {
    public static final org.eclipse.jgit.transport.C1 B = new org.eclipse.jgit.transport.C1374u1.a();
    public final java.io.File A;

    /* renamed from: org.eclipse.jgit.transport.u1$a */
    public class a extends org.eclipse.jgit.transport.C1 {
        public final java.lang.String[] b;
        public final java.util.Set<java.lang.String> c;

        public a() {
            java.lang.String[] strArr = {"bundle", "file"};
            this.b = strArr;
            this.c = java.util.Collections.unmodifiableSet(new java.util.LinkedHashSet(java.util.Arrays.asList(strArr)));
        }

        @Override // org.eclipse.jgit.transport.C1
        public boolean c(org.eclipse.jgit.transport.G1 g1, e60.n0 n0Var, java.lang.String str) {
            if (g1.h() != null && g1.i() <= 0 && g1.l() == null && g1.g() == null && g1.e() == null) {
                return g1.k() == null || h().contains(g1.k());
            }
            return false;
        }

        @Override // org.eclipse.jgit.transport.C1
        public java.lang.String e() {
            return P50.a.d().gc;
        }

        @Override // org.eclipse.jgit.transport.C1
        public java.util.Set<java.lang.String> h() {
            return this.c;
        }

        @Override // org.eclipse.jgit.transport.C1
        public org.eclipse.jgit.transport.AbstractC1365r1 i(org.eclipse.jgit.transport.G1 g1) throws H50.T, H50.B {
            return "bundle".equals(g1.k()) ? new org.eclipse.jgit.transport.C1374u1(g1, v60.AbstractC1745f.f.P(new java.io.File("."), g1.h())) : org.eclipse.jgit.transport.B1.B.i(g1);
        }

        @Override // org.eclipse.jgit.transport.C1
        public org.eclipse.jgit.transport.AbstractC1365r1 j(org.eclipse.jgit.transport.G1 g1, e60.n0 n0Var, java.lang.String str) throws H50.T, H50.B {
            return "bundle".equals(g1.k()) ? new org.eclipse.jgit.transport.C1374u1(n0Var, g1, v60.AbstractC1745f.f.P(new java.io.File("."), g1.h())) : org.eclipse.jgit.transport.B1.B.j(g1, n0Var, str);
        }
    }

    public C1374u1(e60.n0 n0Var, org.eclipse.jgit.transport.G1 g1, java.io.File file) {
        super(n0Var, g1);
        this.A = file;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1
    public org.eclipse.jgit.transport.B B1() throws H50.T, H50.B {
        try {
            return new org.eclipse.jgit.transport.C1349m(this, new java.io.FileInputStream(this.A));
        } catch (java.io.FileNotFoundException e) {
            H50.T t = new H50.T(this.b, P50.a.d().f8);
            t.initCause(e);
            throw t;
        }
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1
    public org.eclipse.jgit.transport.J0 E1() throws H50.B {
        throw new H50.B(P50.a.d().p9);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1, java.lang.AutoCloseable
    public void close() {
    }

    public C1374u1(org.eclipse.jgit.transport.G1 g1, java.io.File file) {
        super(g1);
        this.A = file;
    }
}
