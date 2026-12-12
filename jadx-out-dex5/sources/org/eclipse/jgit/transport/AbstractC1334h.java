package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1334h extends org.eclipse.jgit.transport.AbstractC1331g implements org.eclipse.jgit.transport.B {
    @Override // org.eclipse.jgit.transport.B
    public final void A1(e60.Y y, java.util.Collection<e60.InterfaceC0783b0> collection, java.util.Set<e60.M> set, java.io.OutputStream outputStream) throws H50.T {
        c();
        f(y, collection, set);
    }

    @Override // org.eclipse.jgit.transport.B
    public boolean W1() {
        return false;
    }

    public abstract void f(e60.Y y, java.util.Collection<e60.InterfaceC0783b0> collection, java.util.Set<e60.M> set) throws H50.T;

    @Override // org.eclipse.jgit.transport.B
    public final void r1(e60.Y y, java.util.Collection<e60.InterfaceC0783b0> collection, java.util.Set<e60.M> set) throws H50.T {
        A1(y, collection, set, null);
    }
}
