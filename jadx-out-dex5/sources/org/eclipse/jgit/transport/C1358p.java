package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.p, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1358p extends org.eclipse.jgit.transport.AbstractC1369t {
    public java.util.List<org.eclipse.jgit.transport.AbstractC1369t> b;

    public C1358p(org.eclipse.jgit.transport.AbstractC1369t... abstractC1369tArr) {
        this.b = new java.util.ArrayList(java.util.Arrays.asList(abstractC1369tArr));
    }

    @Override // org.eclipse.jgit.transport.AbstractC1369t
    public boolean b(org.eclipse.jgit.transport.G1 g1, org.eclipse.jgit.transport.AbstractC1366s... abstractC1366sArr) throws H50.W {
        for (org.eclipse.jgit.transport.AbstractC1369t abstractC1369t : this.b) {
            if (abstractC1369t.h(abstractC1366sArr)) {
                if (abstractC1369t.b(g1, abstractC1366sArr)) {
                    if (!org.eclipse.jgit.transport.AbstractC1369t.d(abstractC1366sArr)) {
                        return true;
                    }
                } else if (abstractC1369t.e()) {
                    return false;
                }
            }
        }
        return false;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1369t
    public boolean e() {
        java.util.Iterator<org.eclipse.jgit.transport.AbstractC1369t> it = this.b.iterator();
        while (it.hasNext()) {
            if (it.next().e()) {
                return true;
            }
        }
        return false;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1369t
    public boolean h(org.eclipse.jgit.transport.AbstractC1366s... abstractC1366sArr) {
        java.util.Iterator<org.eclipse.jgit.transport.AbstractC1369t> it = this.b.iterator();
        while (it.hasNext()) {
            if (it.next().h(abstractC1366sArr)) {
                return true;
            }
        }
        return false;
    }
}
