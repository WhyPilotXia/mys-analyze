package R50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m extends R50.g {
    public m(R50.d dVar, java.lang.String str, R50.u uVar) {
        super(dVar, str, uVar);
    }

    public static void K(java.util.List<java.lang.String> list, org.eclipse.jgit.transport.M0 m0) {
        if (m0 == null || m0.p() == org.eclipse.jgit.transport.M0.a.OK) {
            return;
        }
        list.add(m0.o());
    }

    @Override // R50.g
    public void G(final R50.w wVar) {
        q().e().execute(new java.lang.Runnable() { // from class: R50.l
            @Override // java.lang.Runnable
            public final void run() throws java.lang.Throwable {
                this.a.N(wVar);
            }
        });
    }

    public void L(e60.n0 n0Var) throws java.io.IOException {
        e60.g0 g0VarM0 = n0Var.m0();
        if (g0VarM0 instanceof Y50.e) {
            Y50.e eVar = (Y50.e) g0VarM0;
            java.lang.String strJ = q().j();
            if (!strJ.equals(eVar.J())) {
                throw new java.io.IOException(java.text.MessageFormat.format(R50.i.d().i, strJ, eVar.J()));
            }
            g0VarM0 = eVar.G();
        }
        t(g0VarM0.g(q().h(), q().i()));
    }

    public final boolean M(java.util.Collection<org.eclipse.jgit.transport.M0> collection) {
        java.lang.String strJ = q().j();
        for (org.eclipse.jgit.transport.M0 m0 : collection) {
            if (!m0.o().startsWith(strJ)) {
                m0.E(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, java.text.MessageFormat.format(R50.i.d().j, m0.o(), strJ));
                org.eclipse.jgit.transport.M0.c(collection);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022 A[Catch: all -> 0x0026, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0026, blocks: (B:4:0x0011, B:10:0x0022), top: B:51:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002b A[Catch: all -> 0x002f, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x002f, blocks: (B:3:0x0009, B:15:0x002b), top: B:61:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void N(R50.w wVar) throws java.lang.Throwable {
        java.lang.Throwable th;
        y60.a aVarD = q().d();
        try {
            e60.n0 n0VarP = n().p();
            try {
                y60.c cVarA = aVarD.a();
                try {
                    O(n0VarP, wVar, cVarA);
                    wVar.b(n0VarP);
                } finally {
                    try {
                        if (cVarA != null) {
                        }
                        if (n0VarP == null) {
                        }
                    } catch (java.lang.Throwable th2) {
                        if (cVarA != null) {
                            try {
                            } catch (java.lang.Throwable th3) {
                                if (th == null) {
                                    if (n0VarP != null) {
                                    }
                                    throw th;
                                }
                                if (th != th) {
                                    try {
                                        th.addSuppressed(th);
                                    } catch (java.lang.Throwable th4) {
                                        th = th4;
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (th != th) {
                                            try {
                                                th.addSuppressed(th);
                                            } catch (java.io.IOException e) {
                                                wVar.f(null, e);
                                                return;
                                            }
                                        }
                                        throw th;
                                    }
                                }
                                th = th;
                                if (n0VarP != null) {
                                    try {
                                        n0VarP.close();
                                    } catch (java.lang.Throwable th5) {
                                        th = th;
                                        th = th5;
                                        if (th == null) {
                                        }
                                    }
                                }
                                throw th;
                                if (th == null) {
                                }
                            }
                        }
                    }
                }
                if (cVarA != null) {
                    cVarA.close();
                }
                if (n0VarP == null) {
                    n0VarP.close();
                }
            } catch (java.lang.Throwable th6) {
                th = th6;
                th = null;
            }
        } catch (java.lang.Throwable th7) {
            th = th7;
            th = null;
        }
    }

    public final void O(e60.n0 n0Var, R50.w wVar, y60.c cVar) throws java.io.IOException {
        e60.g0 g0VarM0 = n0Var.m0();
        R50.g.a aVarK = k();
        if (g0VarM0 instanceof Y50.e) {
            if (!M(wVar.c())) {
                return;
            }
            g0VarM0 = ((Y50.e) g0VarM0).G();
            aVarK = R50.g.a.TXN_COMMITTED;
        }
        e60.C0792h c0792hZ = g0VarM0.z();
        c0792hZ.f(cVar);
        c0792hZ.I(q().m(cVar));
        c0792hZ.J(R50.C0317b.f, false);
        c0792hZ.D(true);
        org.eclipse.jgit.transport.M0 m0 = null;
        org.eclipse.jgit.transport.M0 m02 = null;
        for (org.eclipse.jgit.transport.M0 m03 : wVar.c()) {
            java.lang.String strO = m03.o();
            if (strO.equals(q().h())) {
                m02 = m03;
            } else if (strO.equals(q().i())) {
                m0 = m03;
            } else {
                c0792hZ.c(m03);
            }
        }
        if (m0 != null && aVarK == R50.g.a.ALL_REFS) {
            c0792hZ.b(u(n0Var, g0VarM0.o(""), m0.i()));
        }
        if (m02 != null) {
            c0792hZ.c(m02);
        }
        if (m0 != null) {
            c0792hZ.c(m0);
        }
        try {
            m60.O o = new m60.O(n0Var);
            try {
                c0792hZ.i(o, e60.J.b);
                o.close();
                java.util.ArrayList arrayList = new java.util.ArrayList(2);
                K(arrayList, m02);
                K(arrayList, m0);
                if (arrayList.isEmpty()) {
                    return;
                }
                wVar.g(g0VarM0.g((java.lang.String[]) arrayList.toArray(new java.lang.String[0])));
            } catch (java.lang.Throwable th) {
                o.close();
                throw th;
            }
        } finally {
        }
    }

    @Override // R50.g
    public void c(e60.n0 n0Var, R50.v vVar) throws java.io.IOException {
        throw new java.io.IOException(R50.i.d().d);
    }

    @Override // R50.g
    public java.lang.String h() {
        return java.lang.String.format("%s (leader)", o());
    }
}
