package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class T<C> extends org.eclipse.jgit.transport.AbstractC1346l {
    public java.lang.Thread K;

    public class a extends java.lang.Thread {
        public final /* synthetic */ java.io.PipedInputStream b;
        public final /* synthetic */ java.io.PipedOutputStream c;
        public final /* synthetic */ e60.n0 d;
        public final /* synthetic */ s60.InterfaceC1569c e;
        public final /* synthetic */ java.lang.Object f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(java.lang.String str, java.io.PipedInputStream pipedInputStream, java.io.PipedOutputStream pipedOutputStream, e60.n0 n0Var, s60.InterfaceC1569c interfaceC1569c, java.lang.Object obj) {
            super(str);
            this.b = pipedInputStream;
            this.c = pipedOutputStream;
            this.d = n0Var;
            this.e = interfaceC1569c;
            this.f = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws java.io.IOException {
            java.io.PipedOutputStream pipedOutputStream;
            try {
                try {
                    try {
                        this.e.b(this.f, this.d).m0(this.b, this.c, java.lang.System.err);
                        try {
                            this.b.close();
                        } catch (java.io.IOException unused) {
                        }
                        pipedOutputStream = this.c;
                    } catch (java.lang.Throwable th) {
                        try {
                            this.b.close();
                        } catch (java.io.IOException unused2) {
                        }
                        try {
                            this.c.close();
                        } catch (java.io.IOException unused3) {
                        }
                        this.d.close();
                        throw th;
                    }
                } catch (java.io.IOException unused4) {
                    pipedOutputStream = this.c;
                    pipedOutputStream.close();
                    this.d.close();
                }
            } catch (java.io.IOException e) {
                throw new java.io.UncheckedIOException(e);
            } catch (s60.C1572f | s60.C1573g unused5) {
                this.b.close();
                pipedOutputStream = this.c;
                pipedOutputStream.close();
                this.d.close();
            }
            pipedOutputStream.close();
            this.d.close();
        }
    }

    public T(org.eclipse.jgit.transport.InterfaceC1317b0 interfaceC1317b0, s60.InterfaceC1569c<C> interfaceC1569c, C c, e60.n0 n0Var) throws H50.T {
        super(interfaceC1317b0);
        try {
            java.io.PipedInputStream pipedInputStream = new java.io.PipedInputStream();
            java.io.PipedOutputStream pipedOutputStream = new java.io.PipedOutputStream(pipedInputStream);
            java.io.PipedInputStream pipedInputStream2 = new java.io.PipedInputStream();
            java.io.PipedOutputStream pipedOutputStream2 = new java.io.PipedOutputStream(pipedInputStream2);
            org.eclipse.jgit.transport.T.a aVar = new org.eclipse.jgit.transport.T.a("JGit-Receive-Pack", pipedInputStream2, pipedOutputStream, n0Var, interfaceC1569c, c);
            this.K = aVar;
            aVar.start();
            r(pipedInputStream, pipedOutputStream2);
            z();
        } catch (java.io.IOException e) {
            n0Var.close();
            throw new H50.T(this.f, P50.a.d().h0, e);
        }
    }

    @Override // org.eclipse.jgit.transport.AbstractC1346l, org.eclipse.jgit.transport.AbstractC1337i, org.eclipse.jgit.transport.AbstractC1331g, org.eclipse.jgit.transport.InterfaceC1361q, java.lang.AutoCloseable
    public void close() {
        super.close();
        java.lang.Thread thread = this.K;
        if (thread != null) {
            try {
                thread.join();
            } catch (java.lang.InterruptedException unused) {
            } catch (java.lang.Throwable th) {
                this.K = null;
                throw th;
            }
            this.K = null;
        }
    }
}
