package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class W extends org.eclipse.jgit.transport.AbstractC1369t {
    public org.eclipse.jgit.transport.V b = new org.eclipse.jgit.transport.V();

    public static void i() {
        org.eclipse.jgit.transport.AbstractC1369t.g(new org.eclipse.jgit.transport.W());
    }

    @Override // org.eclipse.jgit.transport.AbstractC1369t
    public boolean b(org.eclipse.jgit.transport.G1 g1, org.eclipse.jgit.transport.AbstractC1366s... abstractC1366sArr) throws H50.W {
        org.eclipse.jgit.transport.V.b bVarD = this.b.d(g1.e());
        if (bVarD == null) {
            return false;
        }
        for (org.eclipse.jgit.transport.AbstractC1366s abstractC1366s : abstractC1366sArr) {
            if (abstractC1366s instanceof org.eclipse.jgit.transport.AbstractC1366s.e) {
                ((org.eclipse.jgit.transport.AbstractC1366s.e) abstractC1366s).e(bVarD.a);
            } else if (abstractC1366s instanceof org.eclipse.jgit.transport.AbstractC1366s.c) {
                ((org.eclipse.jgit.transport.AbstractC1366s.c) abstractC1366s).e(bVarD.b);
            } else {
                if (!(abstractC1366s instanceof org.eclipse.jgit.transport.AbstractC1366s.d) || !abstractC1366s.b().equals("Password: ")) {
                    throw new H50.W(g1, abstractC1366s.getClass().getName() + ":" + abstractC1366s.b());
                }
                ((org.eclipse.jgit.transport.AbstractC1366s.d) abstractC1366s).e(new java.lang.String(bVarD.b));
            }
        }
        return !org.eclipse.jgit.transport.AbstractC1369t.d(abstractC1366sArr);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1369t
    public boolean e() {
        return false;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1369t
    public boolean h(org.eclipse.jgit.transport.AbstractC1366s... abstractC1366sArr) {
        for (org.eclipse.jgit.transport.AbstractC1366s abstractC1366s : abstractC1366sArr) {
            if (!(abstractC1366s instanceof org.eclipse.jgit.transport.AbstractC1366s.e) && !(abstractC1366s instanceof org.eclipse.jgit.transport.AbstractC1366s.c)) {
                return false;
            }
        }
        return true;
    }
}
