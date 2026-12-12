package B50;

/* renamed from: B50.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0195a extends B50.C<G50.d> {
    public java.util.Collection<java.lang.String> c;
    public t60.AbstractC1603i d;
    public boolean e;

    public C0195a(e60.n0 n0Var) {
        super(n0Var);
        this.e = false;
        this.c = new java.util.LinkedList();
    }

    public B50.C0195a e(java.lang.String str) {
        a();
        this.c.add(str);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x019c A[Catch: all -> 0x007a, TryCatch #4 {all -> 0x007a, blocks: (B:21:0x0073, B:114:0x019c, B:115:0x019f, B:112:0x0197), top: B:140:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[Catch: all -> 0x007a, SYNTHETIC, TRY_LEAVE, TryCatch #4 {all -> 0x007a, blocks: (B:21:0x0073, B:114:0x019c, B:115:0x019f, B:112:0x0197), top: B:140:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v3, types: [G50.d, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public G50.d call() throws java.lang.Throwable {
        if (this.c.isEmpty()) {
            throw new C50.r(P50.a.d().u);
        }
        a();
        boolean zContains = this.c.contains(".");
        ?? r1 = 0;
        th = null;
        th = null;
        java.lang.Throwable th = null;
        r1 = 0;
        try {
            try {
                e60.T tK1 = this.a.k1();
                try {
                    try {
                        t60.C1600f c1600f = new t60.C1600f(this.a);
                        try {
                            c1600f.Y1(t60.C1601g.a.CHECKIN_OP);
                            G50.d dVarG1 = this.a.g1();
                            try {
                                G50.f fVarC = dVarG1.c();
                                c1600f.b(new G50.e(fVarC));
                                if (this.d == null) {
                                    this.d = new t60.C1598d(this.a);
                                }
                                this.d.I0(c1600f, 0);
                                c1600f.b(this.d);
                                if (!zContains) {
                                    c1600f.Q1(u60.i.c(this.c));
                                }
                                byte[] bArrP0 = null;
                                while (c1600f.k1()) {
                                    G50.k kVar = (G50.k) c1600f.v0(0, G50.k.class);
                                    t60.AbstractC1603i abstractC1603i = (t60.AbstractC1603i) c1600f.v0(1, t60.AbstractC1603i.class);
                                    if (kVar != null || abstractC1603i == null || !abstractC1603i.v0()) {
                                        if (kVar != null || !this.e) {
                                            G50.j jVarL = kVar != null ? kVar.L() : null;
                                            if (jVarL == null || jVarL.s() <= 0 || bArrP0 == null || bArrP0.length != c1600f.l0() || c1600f.R0(bArrP0, bArrP0.length) != 0) {
                                                if (c1600f.e1() && !c1600f.w2()) {
                                                    c1600f.c();
                                                } else if (abstractC1603i == null) {
                                                    if (jVarL != null && (!this.e || e60.AbstractC0773A.n == jVarL.j())) {
                                                        fVarC.k(jVarL);
                                                    }
                                                } else if (jVarL != null && jVarL.v()) {
                                                    fVarC.k(jVarL);
                                                } else if ((abstractC1603i.r() != 16384 || abstractC1603i.h0(kVar) == e60.AbstractC0773A.n) && !(abstractC1603i.r() == 57344 && abstractC1603i.h0(kVar) == e60.AbstractC0773A.j)) {
                                                    bArrP0 = c1600f.p0();
                                                    if (jVarL == null || jVarL.s() > 0) {
                                                        jVarL = new G50.j(bArrP0);
                                                    }
                                                    e60.AbstractC0773A abstractC0773AH0 = abstractC1603i.h0(kVar);
                                                    jVarL.I(abstractC0773AH0);
                                                    if (e60.AbstractC0773A.n != abstractC0773AH0) {
                                                        jVarL.M(abstractC1603i.d0());
                                                        jVarL.K(abstractC1603i.c0());
                                                        long jA0 = abstractC1603i.a0();
                                                        try {
                                                            java.io.InputStream inputStreamB0 = abstractC1603i.B0();
                                                            try {
                                                                jVarL.N(tK1.g(3, jA0, inputStreamB0));
                                                                if (inputStreamB0 != null) {
                                                                    inputStreamB0.close();
                                                                }
                                                            } catch (java.lang.Throwable th2) {
                                                                th = th2;
                                                                if (inputStreamB0 == null) {
                                                                    throw th;
                                                                }
                                                                inputStreamB0.close();
                                                                throw th;
                                                            }
                                                        } finally {
                                                        }
                                                    } else {
                                                        jVarL.L(0);
                                                        jVarL.K(java.time.Instant.ofEpochSecond(0L));
                                                        jVarL.N(abstractC1603i.l());
                                                    }
                                                    fVarC.k(jVarL);
                                                } else {
                                                    c1600f.c();
                                                }
                                            }
                                        }
                                    }
                                }
                                tK1.flush();
                                fVarC.b();
                                c(false);
                                c1600f.close();
                                tK1.close();
                                dVarG1.O();
                                return dVarG1;
                            } catch (java.lang.Throwable th3) {
                                th = th3;
                                java.lang.Throwable th4 = th;
                                c1600f.close();
                                throw th4;
                            }
                        } catch (java.lang.Throwable th5) {
                            th = th5;
                        }
                    } catch (java.lang.Throwable th6) {
                        th = th6;
                        if (0 != 0) {
                            r1 = th;
                        } else if (null != th) {
                            r1.addSuppressed(th);
                        }
                        if (tK1 != null) {
                            throw r1;
                        }
                        tK1.close();
                        throw r1;
                    }
                } catch (java.lang.Throwable th7) {
                    th = th7;
                    if (0 != 0) {
                    }
                    if (tK1 != null) {
                    }
                }
            } catch (java.lang.Throwable th8) {
                th = th8;
                try {
                    if (0 != 0) {
                        throw th;
                    }
                    if (null != th) {
                        try {
                            r1.addSuppressed(th);
                        } catch (java.io.IOException e) {
                            java.lang.Throwable cause = e.getCause();
                            if (cause == null || !(cause instanceof C50.C0227h)) {
                                throw new C50.p(P50.a.d().U3, e);
                            }
                            throw ((C50.C0227h) cause);
                        }
                    }
                    throw null;
                } catch (java.lang.Throwable th9) {
                    if (0 != 0) {
                        r1.O();
                    }
                    throw th9;
                }
            }
        } catch (java.lang.Throwable th10) {
            th = th10;
            if (0 != 0) {
            }
        }
    }

    public boolean g() {
        return this.e;
    }

    public B50.C0195a h(boolean z) {
        this.e = z;
        return this;
    }

    public B50.C0195a i(t60.AbstractC1603i abstractC1603i) {
        this.d = abstractC1603i;
        return this;
    }
}
