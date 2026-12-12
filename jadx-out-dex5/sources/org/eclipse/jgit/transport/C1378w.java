package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.w, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1378w {
    public static final int j = 9418;
    public static final int k = 5;
    public java.net.InetSocketAddress a;
    public final org.eclipse.jgit.transport.A[] b;
    public final java.lang.ThreadGroup c;
    public org.eclipse.jgit.transport.C1378w.d d;
    public int e;
    public p60.C1432a f;
    public volatile s60.InterfaceC1571e<org.eclipse.jgit.transport.C1384y> g;
    public volatile s60.i<org.eclipse.jgit.transport.C1384y> h;
    public volatile s60.InterfaceC1569c<org.eclipse.jgit.transport.C1384y> i;

    /* renamed from: org.eclipse.jgit.transport.w$a */
    public class a extends org.eclipse.jgit.transport.A {
        public a(java.lang.String str, java.lang.String str2) {
            super(str, str2);
            j(true);
        }

        @Override // org.eclipse.jgit.transport.A
        public void b(org.eclipse.jgit.transport.C1384y c1384y, e60.n0 n0Var, @A50.b java.util.Collection<java.lang.String> collection) throws s60.C1572f, java.io.IOException, s60.C1573g {
            org.eclipse.jgit.transport.f2 f2VarB = org.eclipse.jgit.transport.C1378w.this.h.b(c1384y, n0Var);
            java.io.InputStream inputStreamC = c1384y.c();
            java.io.OutputStream outputStreamD = c1384y.d();
            if (collection != null) {
                f2VarB.Q0(collection);
            }
            f2VarB.a1(inputStreamC, outputStreamD, null);
        }
    }

    /* renamed from: org.eclipse.jgit.transport.w$b */
    public class b extends org.eclipse.jgit.transport.A {
        public b(java.lang.String str, java.lang.String str2) {
            super(str, str2);
            j(false);
        }

        @Override // org.eclipse.jgit.transport.A
        public void b(org.eclipse.jgit.transport.C1384y c1384y, e60.n0 n0Var, @A50.b java.util.Collection<java.lang.String> collection) throws s60.C1572f, java.io.IOException, s60.C1573g {
            org.eclipse.jgit.transport.C1378w.this.i.b(c1384y, n0Var).m0(c1384y.c(), c1384y.d(), null);
        }
    }

    /* renamed from: org.eclipse.jgit.transport.w$c */
    public class c extends java.lang.Thread {
        public final /* synthetic */ java.net.Socket b;
        public final /* synthetic */ org.eclipse.jgit.transport.C1384y c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(java.lang.ThreadGroup threadGroup, java.lang.String str, java.net.Socket socket, org.eclipse.jgit.transport.C1384y c1384y) {
            super(threadGroup, str);
            this.b = socket;
            this.c = c1384y;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws java.io.IOException {
            java.net.Socket socket;
            try {
                try {
                    try {
                        try {
                            try {
                                this.c.a(this.b);
                                try {
                                    this.b.getInputStream().close();
                                } catch (java.io.IOException unused) {
                                }
                                socket = this.b;
                            } catch (java.io.IOException unused2) {
                                socket = this.b;
                                socket.getOutputStream().close();
                            }
                        } catch (java.io.IOException unused3) {
                            socket = this.b;
                            socket.getOutputStream().close();
                        }
                    } catch (java.io.IOException unused4) {
                        return;
                    }
                } catch (java.io.IOException unused5) {
                    socket = this.b;
                    socket.getOutputStream().close();
                }
            } catch (java.io.IOException unused6) {
                this.b.getInputStream().close();
                socket = this.b;
                socket.getOutputStream().close();
            } catch (s60.C1572f unused7) {
                this.b.getInputStream().close();
                socket = this.b;
                socket.getOutputStream().close();
            } catch (s60.C1573g unused8) {
                this.b.getInputStream().close();
                socket = this.b;
                socket.getOutputStream().close();
            } catch (java.lang.Throwable th) {
                try {
                    this.b.getInputStream().close();
                } catch (java.io.IOException unused9) {
                }
                try {
                    this.b.getOutputStream().close();
                    throw th;
                } catch (java.io.IOException unused10) {
                    throw th;
                }
            }
            socket.getOutputStream().close();
        }
    }

    /* renamed from: org.eclipse.jgit.transport.w$d */
    public class d extends java.lang.Thread {
        public final java.net.ServerSocket a;
        public final java.util.concurrent.atomic.AtomicBoolean b;

        public d(java.lang.ThreadGroup threadGroup, java.lang.String str, java.net.ServerSocket serverSocket) {
            super(threadGroup, str);
            this.b = new java.util.concurrent.atomic.AtomicBoolean(true);
            this.a = serverSocket;
        }

        public boolean c() {
            return this.b.get();
        }

        public final /* synthetic */ void d(java.lang.Thread thread, java.lang.Throwable th) {
            f();
        }

        public void e() throws java.io.IOException {
            this.b.set(false);
            try {
                this.a.close();
            } catch (java.io.IOException unused) {
            }
        }

        public final void f() {
            try {
                e();
            } finally {
                org.eclipse.jgit.transport.C1378w.this.d();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setUncaughtExceptionHandler(new java.lang.Thread.UncaughtExceptionHandler() { // from class: org.eclipse.jgit.transport.x
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(java.lang.Thread thread, java.lang.Throwable th) {
                    this.a.d(thread, th);
                }
            });
            while (c()) {
                try {
                    org.eclipse.jgit.transport.C1378w.this.u(this.a.accept());
                } catch (java.net.SocketException unused) {
                } catch (java.io.IOException unused2) {
                }
            }
            f();
        }
    }

    public C1378w() {
        this(null);
    }

    public final synchronized void d() {
        this.d = null;
    }

    public synchronized java.net.InetSocketAddress e() {
        return this.a;
    }

    public p60.C1432a f() {
        return this.f;
    }

    public s60.InterfaceC1569c<org.eclipse.jgit.transport.C1384y> g() {
        return this.i;
    }

    public synchronized org.eclipse.jgit.transport.A h(java.lang.String str) {
        try {
            if (!str.startsWith("git-")) {
                str = "git-" + str;
            }
            for (org.eclipse.jgit.transport.A a2 : this.b) {
                if (a2.d().equals(str)) {
                    return a2;
                }
            }
            return null;
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    public int i() {
        return this.e;
    }

    public synchronized boolean j() {
        org.eclipse.jgit.transport.C1378w.d dVar = this.d;
        if (dVar != null) {
            if (dVar.c()) {
                return true;
            }
        }
        return false;
    }

    public final /* synthetic */ org.eclipse.jgit.transport.f2 k(org.eclipse.jgit.transport.C1384y c1384y, e60.n0 n0Var) throws s60.C1572f, s60.C1573g {
        org.eclipse.jgit.transport.f2 f2Var = new org.eclipse.jgit.transport.f2(n0Var);
        f2Var.Y0(i());
        f2Var.R0(f());
        return f2Var;
    }

    public final /* synthetic */ org.eclipse.jgit.transport.P0 l(org.eclipse.jgit.transport.C1384y c1384y, e60.n0 n0Var) throws s60.C1572f, s60.C1573g {
        org.eclipse.jgit.transport.P0 p0 = new org.eclipse.jgit.transport.P0(n0Var);
        java.net.InetAddress inetAddressE = c1384y.e();
        java.lang.String canonicalHostName = inetAddressE.getCanonicalHostName();
        if (canonicalHostName == null) {
            canonicalHostName = inetAddressE.getHostAddress();
        }
        p0.W0(new e60.X("anonymous", "anonymous@" + canonicalHostName));
        p0.Y0(i());
        return p0;
    }

    public synchronized org.eclipse.jgit.transport.A m(java.lang.String str) {
        for (org.eclipse.jgit.transport.A a2 : this.b) {
            if (a2.e(str)) {
                return a2;
            }
        }
        return null;
    }

    public e60.n0 n(org.eclipse.jgit.transport.C1384y c1384y, java.lang.String str) throws org.eclipse.jgit.transport.C1315a1 {
        java.lang.String strReplace = str.replace('\\', '/');
        if (!strReplace.startsWith(K50.c.r)) {
            return null;
        }
        try {
            return this.g.c(c1384y, strReplace.substring(1));
        } catch (H50.H | s60.C1572f | s60.C1573g unused) {
            return null;
        }
    }

    public void o(p60.C1432a c1432a) {
        this.f = c1432a;
    }

    public void p(s60.InterfaceC1569c<org.eclipse.jgit.transport.C1384y> interfaceC1569c) {
        if (interfaceC1569c != null) {
            this.i = interfaceC1569c;
        } else {
            this.i = s60.InterfaceC1569c.a;
        }
    }

    public void q(s60.InterfaceC1571e<org.eclipse.jgit.transport.C1384y> interfaceC1571e) {
        this.g = interfaceC1571e;
    }

    public void r(int i) {
        this.e = i;
    }

    public void s(s60.i<org.eclipse.jgit.transport.C1384y> iVar) {
        if (iVar != null) {
            this.h = iVar;
        } else {
            this.h = s60.i.a;
        }
    }

    public synchronized void t() throws java.io.IOException {
        try {
            if (this.d != null) {
                throw new java.lang.IllegalStateException(P50.a.d().a3);
            }
            java.net.ServerSocket serverSocket = new java.net.ServerSocket();
            serverSocket.setReuseAddress(true);
            java.net.InetSocketAddress inetSocketAddress = this.a;
            if (inetSocketAddress != null) {
                serverSocket.bind(inetSocketAddress, 5);
            } else {
                serverSocket.bind(new java.net.InetSocketAddress((java.net.InetAddress) null, 0), 5);
            }
            this.a = (java.net.InetSocketAddress) serverSocket.getLocalSocketAddress();
            org.eclipse.jgit.transport.C1378w.d dVar = new org.eclipse.jgit.transport.C1378w.d(this.c, "Git-Daemon-Accept", serverSocket);
            this.d = dVar;
            dVar.start();
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    public void u(java.net.Socket socket) {
        org.eclipse.jgit.transport.C1384y c1384y = new org.eclipse.jgit.transport.C1384y(this);
        java.net.SocketAddress remoteSocketAddress = socket.getRemoteSocketAddress();
        if (remoteSocketAddress instanceof java.net.InetSocketAddress) {
            c1384y.f(((java.net.InetSocketAddress) remoteSocketAddress).getAddress());
        }
        new org.eclipse.jgit.transport.C1378w.c(this.c, "Git-Daemon-Client " + remoteSocketAddress.toString(), socket, c1384y).start();
    }

    public synchronized void v() {
        org.eclipse.jgit.transport.C1378w.d dVar = this.d;
        if (dVar != null) {
            dVar.e();
        }
    }

    public void w() throws java.lang.InterruptedException {
        org.eclipse.jgit.transport.C1378w.d dVar;
        synchronized (this) {
            dVar = this.d;
            v();
        }
        if (dVar != null) {
            dVar.join();
        }
    }

    public C1378w(java.net.InetSocketAddress inetSocketAddress) {
        this.a = inetSocketAddress;
        this.c = new java.lang.ThreadGroup("Git-Daemon");
        this.g = s60.InterfaceC1571e.a;
        this.h = new s60.i() { // from class: org.eclipse.jgit.transport.u
            @Override // s60.i
            public final org.eclipse.jgit.transport.f2 b(java.lang.Object obj, e60.n0 n0Var) {
                return this.b.k((org.eclipse.jgit.transport.C1384y) obj, n0Var);
            }
        };
        this.i = new s60.InterfaceC1569c() { // from class: org.eclipse.jgit.transport.v
            @Override // s60.InterfaceC1569c
            public final org.eclipse.jgit.transport.P0 b(java.lang.Object obj, e60.n0 n0Var) {
                return this.b.l((org.eclipse.jgit.transport.C1384y) obj, n0Var);
            }
        };
        this.b = new org.eclipse.jgit.transport.A[]{new org.eclipse.jgit.transport.C1378w.a("upload-pack", org.eclipse.jgit.transport.W0.q), new org.eclipse.jgit.transport.C1378w.b("receive-pack", org.eclipse.jgit.transport.W0.r)};
    }
}
