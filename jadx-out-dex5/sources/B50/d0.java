package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d0 extends B50.C<G50.d> {
    public java.util.Collection<java.lang.String> c;
    public boolean d;

    public d0(e60.n0 n0Var) {
        super(n0Var);
        this.d = false;
        this.c = new java.util.LinkedList();
    }

    public B50.d0 e(java.lang.String str) {
        a();
        this.c.add(str);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public G50.d call() throws java.lang.Throwable {
        G50.d dVarG1;
        java.lang.Throwable th;
        if (this.c.isEmpty()) {
            throw new C50.r(P50.a.d().u);
        }
        a();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        try {
            t60.C1601g c1601g = new t60.C1601g(this.a);
            try {
                dVarG1 = this.a.g1();
                try {
                    G50.f fVarC = dVarG1.c();
                    c1601g.E1();
                    c1601g.f2(true);
                    c1601g.Q1(u60.i.c(this.c));
                    c1601g.b(new G50.e(fVarC));
                    while (c1601g.k1()) {
                        if (!this.d && c1601g.z(0).g() == 3) {
                            java.lang.String strM0 = c1601g.m0();
                            if (g(new java.io.File(this.a.I0(), strM0))) {
                                arrayList.add(strM0);
                            }
                        }
                    }
                    fVarC.b();
                    c(false);
                    try {
                        c1601g.close();
                        try {
                            dVarG1.O();
                            return dVarG1;
                        } finally {
                            if (!arrayList.isEmpty()) {
                                this.a.o(new I50.k(null, arrayList));
                            }
                        }
                    } catch (java.lang.Throwable th2) {
                        th = th2;
                        th = null;
                        try {
                            if (th != null) {
                                throw th;
                            }
                            if (th != th) {
                                try {
                                    th.addSuppressed(th);
                                } catch (java.io.IOException e) {
                                    throw new C50.p(P50.a.d().g4, e);
                                }
                            }
                            throw th;
                        } catch (java.lang.Throwable th3) {
                            if (dVarG1 != null) {
                                try {
                                    dVarG1.O();
                                } finally {
                                    if (!arrayList.isEmpty()) {
                                        this.a.o(new I50.k(null, arrayList));
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                this.a.o(new I50.k(null, arrayList));
                            }
                            throw th3;
                        }
                    }
                } catch (java.lang.Throwable th4) {
                    th = th4;
                    try {
                        c1601g.close();
                        throw th;
                    } catch (java.lang.Throwable th5) {
                        th = th5;
                        if (th != null) {
                        }
                    }
                }
            } catch (java.lang.Throwable th6) {
                th = th6;
                dVarG1 = null;
            }
        } catch (java.lang.Throwable th7) {
            th = th7;
            dVarG1 = null;
            th = null;
        }
    }

    public final boolean g(java.io.File file) {
        boolean z = false;
        while (file != null && !file.equals(this.a.I0()) && file.delete()) {
            file = file.getParentFile();
            z = true;
        }
        return z;
    }

    public B50.d0 h(boolean z) {
        a();
        this.d = z;
        return this;
    }
}
