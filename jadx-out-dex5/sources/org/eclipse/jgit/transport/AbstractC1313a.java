package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1313a implements org.eclipse.jgit.transport.InterfaceC1316b {
    @Override // org.eclipse.jgit.transport.InterfaceC1316b
    public void a(org.eclipse.jgit.transport.f2 f2Var) throws org.eclipse.jgit.transport.C1315a1 {
        f2Var.N0(d(f2Var.S(), f2Var.U()));
    }

    @Override // org.eclipse.jgit.transport.InterfaceC1316b
    public void b(org.eclipse.jgit.transport.P0 p0) throws org.eclipse.jgit.transport.C1315a1 {
        p0.y0(d(p0.K(), p0.L()), c(p0.K(), p0.L()));
    }

    public java.util.Set<e60.M> c(e60.n0 n0Var, m60.O o) throws org.eclipse.jgit.transport.C1315a1 {
        return null;
    }

    public abstract java.util.Map<java.lang.String, e60.InterfaceC0783b0> d(e60.n0 n0Var, m60.O o) throws org.eclipse.jgit.transport.C1315a1;
}
