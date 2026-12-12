package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i2 extends org.eclipse.jgit.transport.AbstractC1369t {
    public java.lang.String b;
    public char[] c;

    public i2(java.lang.String str, java.lang.String str2) {
        this(str, str2.toCharArray());
    }

    @Override // org.eclipse.jgit.transport.AbstractC1369t
    public boolean b(org.eclipse.jgit.transport.G1 g1, org.eclipse.jgit.transport.AbstractC1366s... abstractC1366sArr) throws H50.W {
        for (org.eclipse.jgit.transport.AbstractC1366s abstractC1366s : abstractC1366sArr) {
            if (abstractC1366s instanceof org.eclipse.jgit.transport.AbstractC1366s.e) {
                ((org.eclipse.jgit.transport.AbstractC1366s.e) abstractC1366s).e(this.b);
            } else if (abstractC1366s instanceof org.eclipse.jgit.transport.AbstractC1366s.c) {
                ((org.eclipse.jgit.transport.AbstractC1366s.c) abstractC1366s).e(this.c);
            } else {
                if (!(abstractC1366s instanceof org.eclipse.jgit.transport.AbstractC1366s.d) || !abstractC1366s.b().equals("Password: ")) {
                    throw new H50.W(g1, abstractC1366s.getClass().getName() + ":" + abstractC1366s.b());
                }
                ((org.eclipse.jgit.transport.AbstractC1366s.d) abstractC1366s).e(new java.lang.String(this.c));
            }
        }
        return true;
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

    public void i() {
        this.b = null;
        char[] cArr = this.c;
        if (cArr != null) {
            java.util.Arrays.fill(cArr, (char) 0);
            this.c = null;
        }
    }

    public i2(java.lang.String str, char[] cArr) {
        this.b = str;
        this.c = cArr;
    }
}
