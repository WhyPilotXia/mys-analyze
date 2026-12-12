package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.n1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1354n1<C> extends org.eclipse.jgit.transport.C1 {
    public static final java.lang.String e = "test";
    public static org.eclipse.jgit.transport.AbstractC1343k.c f;
    public final s60.i<C> b;
    public final s60.InterfaceC1569c<C> c;
    public final java.util.HashMap<org.eclipse.jgit.transport.G1, org.eclipse.jgit.transport.C1354n1<C>.a> d = new java.util.HashMap<>();

    /* renamed from: org.eclipse.jgit.transport.n1$a */
    public class a {
        public final C a;
        public final e60.n0 b;

        public a(C c, e60.n0 n0Var) {
            this.a = c;
            this.b = n0Var;
        }
    }

    /* renamed from: org.eclipse.jgit.transport.n1$b */
    public class b extends org.eclipse.jgit.transport.AbstractC1365r1 implements org.eclipse.jgit.transport.InterfaceC1317b0 {
        public final org.eclipse.jgit.transport.C1354n1<C>.a A;

        /* renamed from: org.eclipse.jgit.transport.n1$b$a */
        public class a extends org.eclipse.jgit.transport.Q<C> {
            public a(org.eclipse.jgit.transport.InterfaceC1317b0 interfaceC1317b0, s60.i iVar, java.lang.Object obj, e60.n0 n0Var) throws H50.T {
                super(interfaceC1317b0, iVar, obj, n0Var);
            }

            @Override // org.eclipse.jgit.transport.AbstractC1343k
            public org.eclipse.jgit.transport.AbstractC1343k.c a0() {
                return org.eclipse.jgit.transport.C1354n1.f != null ? org.eclipse.jgit.transport.C1354n1.f : super.a0();
            }
        }

        public b(e60.n0 n0Var, org.eclipse.jgit.transport.G1 g1, org.eclipse.jgit.transport.C1354n1<C>.a aVar) {
            super(n0Var, g1);
            this.A = aVar;
        }

        @Override // org.eclipse.jgit.transport.AbstractC1365r1
        public org.eclipse.jgit.transport.B B1() throws H50.T, H50.B {
            this.A.b.R0();
            s60.i<C> iVar = org.eclipse.jgit.transport.C1354n1.this.b;
            org.eclipse.jgit.transport.C1354n1<C>.a aVar = this.A;
            return new org.eclipse.jgit.transport.C1354n1.b.a(this, iVar, aVar.a, aVar.b);
        }

        @Override // org.eclipse.jgit.transport.AbstractC1365r1
        public org.eclipse.jgit.transport.J0 E1() throws H50.T, H50.B {
            this.A.b.R0();
            s60.InterfaceC1569c<C> interfaceC1569c = org.eclipse.jgit.transport.C1354n1.this.c;
            org.eclipse.jgit.transport.C1354n1<C>.a aVar = this.A;
            return new org.eclipse.jgit.transport.T(this, interfaceC1569c, aVar.a, aVar.b);
        }

        @Override // org.eclipse.jgit.transport.AbstractC1365r1, java.lang.AutoCloseable
        public void close() {
        }
    }

    public C1354n1(s60.i<C> iVar, s60.InterfaceC1569c<C> interfaceC1569c) {
        this.b = iVar;
        this.c = interfaceC1569c;
    }

    public static void m(org.eclipse.jgit.transport.AbstractC1343k.c cVar) {
        f = cVar;
    }

    @Override // org.eclipse.jgit.transport.C1
    public java.lang.String e() {
        return P50.a.d().nc;
    }

    @Override // org.eclipse.jgit.transport.C1
    public java.util.Set<org.eclipse.jgit.transport.C1.a> f() {
        return java.util.Collections.emptySet();
    }

    @Override // org.eclipse.jgit.transport.C1
    public java.util.Set<org.eclipse.jgit.transport.C1.a> g() {
        return java.util.EnumSet.of(org.eclipse.jgit.transport.C1.a.HOST, org.eclipse.jgit.transport.C1.a.PATH);
    }

    @Override // org.eclipse.jgit.transport.C1
    public java.util.Set<java.lang.String> h() {
        return java.util.Collections.singleton(e);
    }

    @Override // org.eclipse.jgit.transport.C1
    public org.eclipse.jgit.transport.AbstractC1365r1 j(org.eclipse.jgit.transport.G1 g1, e60.n0 n0Var, java.lang.String str) throws H50.T, H50.B {
        org.eclipse.jgit.transport.C1354n1<C>.a aVar = this.d.get(g1);
        if (aVar != null) {
            return new org.eclipse.jgit.transport.C1354n1.b(n0Var, g1, aVar);
        }
        throw new H50.B(java.text.MessageFormat.format(P50.a.d().Cd, g1));
    }

    public synchronized org.eclipse.jgit.transport.G1 l(C c, e60.n0 n0Var) {
        org.eclipse.jgit.transport.G1 g1;
        try {
            g1 = new org.eclipse.jgit.transport.G1("test://test/conn" + this.d.size());
            this.d.put(g1, new org.eclipse.jgit.transport.C1354n1.a(c, n0Var));
        } catch (java.net.URISyntaxException e2) {
            throw new java.lang.IllegalStateException(e2);
        }
        return g1;
    }
}
