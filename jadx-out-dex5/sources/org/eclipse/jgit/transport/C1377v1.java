package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.v1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1377v1 extends org.eclipse.jgit.transport.AbstractC1365r1 implements org.eclipse.jgit.transport.InterfaceC1371t1 {
    public java.io.InputStream A;

    public C1377v1(e60.n0 n0Var, org.eclipse.jgit.transport.G1 g1, java.io.InputStream inputStream) {
        super(n0Var, g1);
        this.A = inputStream;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1
    public org.eclipse.jgit.transport.B B1() throws H50.T {
        java.io.InputStream inputStream = this.A;
        if (inputStream == null) {
            throw new H50.T(this.b, P50.a.d().s8);
        }
        try {
            return new org.eclipse.jgit.transport.C1349m(this, inputStream);
        } finally {
            this.A = null;
        }
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1
    public org.eclipse.jgit.transport.J0 E1() throws H50.B {
        throw new H50.B(P50.a.d().p9);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1, java.lang.AutoCloseable
    public void close() {
        java.io.InputStream inputStream = this.A;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (java.io.IOException unused) {
            } catch (java.lang.Throwable th) {
                this.A = null;
                throw th;
            }
            this.A = null;
        }
    }
}
