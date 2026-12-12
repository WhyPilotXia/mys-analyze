package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.j1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1342j1 {
    public static org.eclipse.jgit.transport.AbstractC1342j1 a = g();

    public static org.eclipse.jgit.transport.AbstractC1342j1 b() {
        return a;
    }

    public static java.lang.String c() {
        return (java.lang.String) java.security.AccessController.doPrivileged(new java.security.PrivilegedAction() { // from class: org.eclipse.jgit.transport.i1
            @Override // java.security.PrivilegedAction
            public final java.lang.Object run() {
                return org.eclipse.jgit.transport.AbstractC1342j1.f();
            }
        });
    }

    public static /* synthetic */ java.lang.String f() {
        return v60.g0.i().m(e60.C0805v.T);
    }

    public static org.eclipse.jgit.transport.AbstractC1342j1 g() {
        java.util.Iterator it = java.util.ServiceLoader.load(org.eclipse.jgit.transport.AbstractC1342j1.class).iterator();
        if (it.hasNext()) {
            return (org.eclipse.jgit.transport.AbstractC1342j1) it.next();
        }
        return null;
    }

    public static void i(org.eclipse.jgit.transport.AbstractC1342j1 abstractC1342j1) {
        if (abstractC1342j1 != null) {
            a = abstractC1342j1;
        } else {
            a = g();
        }
    }

    public abstract org.eclipse.jgit.transport.Y0 d(org.eclipse.jgit.transport.G1 g1, org.eclipse.jgit.transport.AbstractC1369t abstractC1369t, v60.AbstractC1745f abstractC1745f, int i) throws H50.T;

    public abstract java.lang.String e();

    public void h(org.eclipse.jgit.transport.Y0 y0) {
        y0.disconnect();
    }
}
