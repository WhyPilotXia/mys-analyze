package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Q<C> extends org.eclipse.jgit.transport.AbstractC1343k {
    public java.lang.Thread L0;

    public class a extends java.io.PipedInputStream {
        public a() {
            ((java.io.PipedInputStream) this).buffer = new byte[org.eclipse.jgit.transport.AbstractC1343k.N];
        }
    }

    public class b extends java.lang.Thread {
        public final /* synthetic */ java.io.PipedInputStream b;
        public final /* synthetic */ java.io.PipedOutputStream c;
        public final /* synthetic */ e60.n0 d;
        public final /* synthetic */ s60.i e;
        public final /* synthetic */ java.lang.Object f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(java.lang.String str, java.io.PipedInputStream pipedInputStream, java.io.PipedOutputStream pipedOutputStream, e60.n0 n0Var, s60.i iVar, java.lang.Object obj) {
            super(str);
            this.b = pipedInputStream;
            this.c = pipedOutputStream;
            this.d = n0Var;
            this.e = iVar;
            this.f = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws java.io.IOException {
            java.io.PipedOutputStream pipedOutputStream;
            try {
                try {
                    try {
                        this.e.b(this.f, this.d).a1(this.b, this.c, null);
                        try {
                            this.b.close();
                        } catch (java.io.IOException unused) {
                        }
                        pipedOutputStream = this.c;
                    } catch (java.io.IOException unused2) {
                        pipedOutputStream = this.c;
                        pipedOutputStream.close();
                        this.d.close();
                    }
                } catch (java.lang.Throwable th) {
                    try {
                        this.b.close();
                    } catch (java.io.IOException unused3) {
                    }
                    try {
                        this.c.close();
                    } catch (java.io.IOException unused4) {
                    }
                    this.d.close();
                    throw th;
                }
            } catch (java.io.IOException e) {
                e = e;
                e.printStackTrace();
                try {
                    this.b.close();
                } catch (java.io.IOException unused5) {
                }
                pipedOutputStream = this.c;
                pipedOutputStream.close();
                this.d.close();
            } catch (java.lang.RuntimeException e2) {
                e = e2;
                e.printStackTrace();
                this.b.close();
                pipedOutputStream = this.c;
                pipedOutputStream.close();
                this.d.close();
            } catch (s60.C1572f | s60.C1573g unused6) {
                this.b.close();
                pipedOutputStream = this.c;
                pipedOutputStream.close();
                this.d.close();
            }
            pipedOutputStream.close();
            this.d.close();
        }
    }

    public Q(org.eclipse.jgit.transport.InterfaceC1317b0 interfaceC1317b0, s60.i<C> iVar, C c, e60.n0 n0Var) throws H50.T {
        super(interfaceC1317b0);
        try {
            java.io.PipedInputStream pipedInputStream = new java.io.PipedInputStream();
            java.io.PipedOutputStream pipedOutputStream = new java.io.PipedOutputStream(pipedInputStream);
            org.eclipse.jgit.transport.Q.a aVar = new org.eclipse.jgit.transport.Q.a();
            java.io.PipedOutputStream pipedOutputStream2 = new java.io.PipedOutputStream(aVar);
            org.eclipse.jgit.transport.Q.b bVar = new org.eclipse.jgit.transport.Q.b("JGit-Upload-Pack", aVar, pipedOutputStream, n0Var, iVar, c);
            this.L0 = bVar;
            bVar.start();
            r(pipedInputStream, pipedOutputStream2);
            z();
        } catch (java.io.IOException e) {
            n0Var.close();
            throw new H50.T(this.f, P50.a.d().h0, e);
        }
    }

    @Override // org.eclipse.jgit.transport.AbstractC1343k, org.eclipse.jgit.transport.AbstractC1337i, org.eclipse.jgit.transport.AbstractC1331g, org.eclipse.jgit.transport.InterfaceC1361q, java.lang.AutoCloseable
    public void close() {
        super.close();
        try {
            java.lang.Thread thread = this.L0;
            if (thread != null) {
                thread.join();
            }
        } catch (java.lang.InterruptedException unused) {
        } catch (java.lang.Throwable th) {
            this.L0 = null;
            throw th;
        }
        this.L0 = null;
    }
}
