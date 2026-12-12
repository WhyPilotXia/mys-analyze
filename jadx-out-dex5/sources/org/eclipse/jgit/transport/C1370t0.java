package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.t0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1370t0 {
    public final org.eclipse.jgit.transport.C1363q1 a;

    public C1370t0(org.eclipse.jgit.transport.C1363q1 c1363q1) {
        this.a = c1363q1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00df, code lost:
    
        return r0.d();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public org.eclipse.jgit.transport.G a(org.eclipse.jgit.transport.C1323d0 c1323d0) throws java.io.IOException, java.lang.NumberFormatException {
        java.lang.String strJ;
        org.eclipse.jgit.transport.G.a aVar = new org.eclipse.jgit.transport.G.a();
        boolean z = true;
        boolean z2 = false;
        while (true) {
            try {
                strJ = c1323d0.j();
                if (org.eclipse.jgit.transport.C1323d0.g(strJ)) {
                    break;
                }
                if (strJ.startsWith("deepen ")) {
                    int i = java.lang.Integer.parseInt(strJ.substring(7));
                    if (i <= 0) {
                        throw new H50.F(java.text.MessageFormat.format(P50.a.d().E5, java.lang.Integer.valueOf(i)));
                    }
                    aVar.f(i);
                } else if (strJ.startsWith("shallow ")) {
                    aVar.b(e60.M.J0(strJ.substring(8)));
                } else if (this.a.e() && strJ.startsWith("filter ")) {
                    java.lang.String strSubstring = strJ.substring(7);
                    if (z2) {
                        throw new H50.F(P50.a.d().Xb);
                    }
                    aVar.g(org.eclipse.jgit.transport.I.c(strSubstring));
                    z2 = true;
                } else {
                    if (!strJ.startsWith("want ") || strJ.length() < 45) {
                        break;
                    }
                    if (z && strJ.length() > 45) {
                        c60.C0573b c0573bA = c60.C0573b.a(strJ);
                        aVar.a(c0573bA.c());
                        aVar.e(c0573bA.b());
                        strJ = c0573bA.d();
                    }
                    aVar.c(e60.M.J0(strJ.substring(5)));
                    z = false;
                }
            } catch (java.io.EOFException e) {
                if (!z) {
                    throw e;
                }
            }
        }
        throw new H50.F(java.text.MessageFormat.format(P50.a.d().t4, "want", strJ));
    }
}
