package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.w1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1380w1 extends org.eclipse.jgit.transport.AbstractC1351m1 implements org.eclipse.jgit.transport.InterfaceC1317b0 {
    public static final int A = 9418;
    public static final org.eclipse.jgit.transport.C1 B = new org.eclipse.jgit.transport.C1380w1.a();

    /* renamed from: org.eclipse.jgit.transport.w1$a */
    public class a extends org.eclipse.jgit.transport.C1 {
        @Override // org.eclipse.jgit.transport.C1
        public int d() {
            return 9418;
        }

        @Override // org.eclipse.jgit.transport.C1
        public java.lang.String e() {
            return P50.a.d().ic;
        }

        @Override // org.eclipse.jgit.transport.C1
        public java.util.Set<org.eclipse.jgit.transport.C1.a> f() {
            return java.util.Collections.unmodifiableSet(java.util.EnumSet.of(org.eclipse.jgit.transport.C1.a.PORT));
        }

        @Override // org.eclipse.jgit.transport.C1
        public java.util.Set<org.eclipse.jgit.transport.C1.a> g() {
            return java.util.Collections.unmodifiableSet(java.util.EnumSet.of(org.eclipse.jgit.transport.C1.a.HOST, org.eclipse.jgit.transport.C1.a.PATH));
        }

        @Override // org.eclipse.jgit.transport.C1
        public java.util.Set<java.lang.String> h() {
            return java.util.Collections.singleton("git");
        }

        @Override // org.eclipse.jgit.transport.C1
        public org.eclipse.jgit.transport.AbstractC1365r1 i(org.eclipse.jgit.transport.G1 g1) throws H50.T, H50.B {
            return new org.eclipse.jgit.transport.C1380w1(g1);
        }

        @Override // org.eclipse.jgit.transport.C1
        public org.eclipse.jgit.transport.AbstractC1365r1 j(org.eclipse.jgit.transport.G1 g1, e60.n0 n0Var, java.lang.String str) throws H50.B {
            return new org.eclipse.jgit.transport.C1380w1(n0Var, g1);
        }
    }

    /* renamed from: org.eclipse.jgit.transport.w1$b */
    public class b extends org.eclipse.jgit.transport.AbstractC1343k {
        public java.net.Socket L0;

        public b() throws java.io.IOException {
            super(org.eclipse.jgit.transport.C1380w1.this);
            java.net.Socket socketH2 = org.eclipse.jgit.transport.C1380w1.this.H2();
            this.L0 = socketH2;
            try {
                r(new java.io.BufferedInputStream(socketH2.getInputStream()), new java.io.BufferedOutputStream(this.L0.getOutputStream()));
                org.eclipse.jgit.transport.C1380w1.this.I2("git-upload-pack", this.n);
                z();
            } catch (java.io.IOException e) {
                close();
                throw new H50.T(this.f, P50.a.d().V9, e);
            }
        }

        @Override // org.eclipse.jgit.transport.AbstractC1343k, org.eclipse.jgit.transport.AbstractC1337i, org.eclipse.jgit.transport.AbstractC1331g, org.eclipse.jgit.transport.InterfaceC1361q, java.lang.AutoCloseable
        public void close() {
            super.close();
            java.net.Socket socket = this.L0;
            if (socket != null) {
                try {
                    socket.close();
                } catch (java.io.IOException unused) {
                } catch (java.lang.Throwable th) {
                    this.L0 = null;
                    throw th;
                }
                this.L0 = null;
            }
        }
    }

    /* renamed from: org.eclipse.jgit.transport.w1$c */
    public class c extends org.eclipse.jgit.transport.AbstractC1346l {
        public java.net.Socket K;

        public c() throws java.io.IOException {
            super(org.eclipse.jgit.transport.C1380w1.this);
            java.net.Socket socketH2 = org.eclipse.jgit.transport.C1380w1.this.H2();
            this.K = socketH2;
            try {
                r(new java.io.BufferedInputStream(socketH2.getInputStream()), new java.io.BufferedOutputStream(this.K.getOutputStream()));
                org.eclipse.jgit.transport.C1380w1.this.I2("git-receive-pack", this.n);
                z();
            } catch (java.io.IOException e) {
                close();
                throw new H50.T(this.f, P50.a.d().V9, e);
            }
        }

        @Override // org.eclipse.jgit.transport.AbstractC1346l, org.eclipse.jgit.transport.AbstractC1337i, org.eclipse.jgit.transport.AbstractC1331g, org.eclipse.jgit.transport.InterfaceC1361q, java.lang.AutoCloseable
        public void close() {
            super.close();
            java.net.Socket socket = this.K;
            if (socket != null) {
                try {
                    socket.close();
                } catch (java.io.IOException unused) {
                } catch (java.lang.Throwable th) {
                    this.K = null;
                    throw th;
                }
                this.K = null;
            }
        }
    }

    public C1380w1(e60.n0 n0Var, org.eclipse.jgit.transport.G1 g1) {
        super(n0Var, g1);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1
    public org.eclipse.jgit.transport.B B1() throws H50.T {
        return new org.eclipse.jgit.transport.C1380w1.b();
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1
    public org.eclipse.jgit.transport.J0 E1() throws H50.T {
        return new org.eclipse.jgit.transport.C1380w1.c();
    }

    public java.net.Socket H2() throws java.io.IOException {
        int iA0 = a0() > 0 ? a0() * 1000 : 0;
        int i = this.b.i() > 0 ? this.b.i() : 9418;
        java.net.Socket socket = new java.net.Socket();
        try {
            java.net.InetAddress byName = java.net.InetAddress.getByName(this.b.e());
            socket.bind(null);
            socket.connect(new java.net.InetSocketAddress(byName, i), iA0);
            return socket;
        } catch (java.io.IOException e) {
            try {
                socket.close();
            } catch (java.io.IOException unused) {
            }
            if (e instanceof java.net.UnknownHostException) {
                throw new H50.T(this.b, P50.a.d().Rc);
            }
            if (e instanceof java.net.ConnectException) {
                throw new H50.T(this.b, e.getMessage());
            }
            throw new H50.T(this.b, e.getMessage(), e);
        }
    }

    public void I2(java.lang.String str, org.eclipse.jgit.transport.C1326e0 c1326e0) throws java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(str);
        sb.append(' ');
        sb.append(this.b.h());
        sb.append((char) 0);
        sb.append("host=");
        sb.append(this.b.e());
        if (this.b.i() > 0 && this.b.i() != 9418) {
            sb.append(":");
            sb.append(this.b.i());
        }
        sb.append((char) 0);
        c1326e0.k(sb.toString());
        c1326e0.b();
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1, java.lang.AutoCloseable
    public void close() {
    }

    public C1380w1(org.eclipse.jgit.transport.G1 g1) {
        super(g1);
    }
}
