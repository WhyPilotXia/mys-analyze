package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.k1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1345k1 extends org.eclipse.jgit.transport.AbstractC1351m1 {
    public org.eclipse.jgit.transport.AbstractC1342j1 A;
    public org.eclipse.jgit.transport.Y0 B;

    public AbstractC1345k1(e60.n0 n0Var, org.eclipse.jgit.transport.G1 g1) {
        super(n0Var, g1);
        this.A = org.eclipse.jgit.transport.AbstractC1342j1.b();
    }

    public org.eclipse.jgit.transport.Y0 H2() throws H50.T {
        org.eclipse.jgit.transport.Y0 y0 = this.B;
        if (y0 != null) {
            return y0;
        }
        int iA0 = a0() > 0 ? a0() * 1000 : 0;
        e60.n0 n0Var = this.a;
        org.eclipse.jgit.transport.Y0 y0D = this.A.d(this.b, w(), n0Var == null ? v60.AbstractC1745f.i() : n0Var.P(), iA0);
        this.B = y0D;
        return y0D;
    }

    public org.eclipse.jgit.transport.AbstractC1342j1 I2() {
        return this.A;
    }

    public void J2(org.eclipse.jgit.transport.AbstractC1342j1 abstractC1342j1) {
        if (abstractC1342j1 == null) {
            throw new java.lang.NullPointerException(P50.a.d().Sb);
        }
        if (this.B != null) {
            throw new java.lang.IllegalStateException(P50.a.d().n);
        }
        this.A = abstractC1342j1;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1365r1, java.lang.AutoCloseable
    public void close() {
        org.eclipse.jgit.transport.Y0 y0 = this.B;
        if (y0 != null) {
            try {
                this.A.h(y0);
            } finally {
                this.B = null;
            }
        }
    }

    public AbstractC1345k1(org.eclipse.jgit.transport.G1 g1) {
        super(g1);
        this.A = org.eclipse.jgit.transport.AbstractC1342j1.b();
    }
}
