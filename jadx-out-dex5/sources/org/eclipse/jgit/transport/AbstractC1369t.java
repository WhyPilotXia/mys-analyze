package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.t, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1369t {
    public static volatile org.eclipse.jgit.transport.AbstractC1369t a;

    public static org.eclipse.jgit.transport.AbstractC1369t c() {
        return a;
    }

    public static boolean d(org.eclipse.jgit.transport.AbstractC1366s... abstractC1366sArr) {
        for (org.eclipse.jgit.transport.AbstractC1366s abstractC1366s : abstractC1366sArr) {
            if (abstractC1366s == null) {
                return true;
            }
        }
        return false;
    }

    public static void g(org.eclipse.jgit.transport.AbstractC1369t abstractC1369t) {
        a = abstractC1369t;
    }

    public boolean a(org.eclipse.jgit.transport.G1 g1, java.util.List<org.eclipse.jgit.transport.AbstractC1366s> list) throws H50.W {
        return b(g1, (org.eclipse.jgit.transport.AbstractC1366s[]) list.toArray(new org.eclipse.jgit.transport.AbstractC1366s[0]));
    }

    public abstract boolean b(org.eclipse.jgit.transport.G1 g1, org.eclipse.jgit.transport.AbstractC1366s... abstractC1366sArr) throws H50.W;

    public abstract boolean e();

    public void f(org.eclipse.jgit.transport.G1 g1) {
    }

    public abstract boolean h(org.eclipse.jgit.transport.AbstractC1366s... abstractC1366sArr);
}
