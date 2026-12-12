package R50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f implements org.eclipse.jgit.transport.InterfaceC1353n0 {
    public static final R60.c c = R60.e.l(R50.f.class);
    public static volatile /* synthetic */ int[] d;
    public final R50.d b;

    public f(R50.d dVar) {
        this.b = dVar;
    }

    public static /* synthetic */ int[] d() {
        int[] iArr = d;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[R50.o.a.valuesCustom().length];
        try {
            iArr2[R50.o.a.ABORTED.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[R50.o.a.EXECUTED.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[R50.o.a.NEW.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[R50.o.a.QUEUED.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[R50.o.a.RUNNING.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        d = iArr2;
        return iArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
    @Override // org.eclipse.jgit.transport.InterfaceC1353n0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(org.eclipse.jgit.transport.P0 p0, java.util.Collection<org.eclipse.jgit.transport.M0> collection) {
        java.util.List<org.eclipse.jgit.transport.M0> listF = org.eclipse.jgit.transport.M0.f(collection, org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED);
        if (listF.isEmpty()) {
            return;
        }
        try {
            R50.o oVarR = new R50.o(p0.L(), listF).s(p0.E()).q(p0.J()).r(org.eclipse.jgit.transport.W0.p);
            this.b.q(oVarR);
            if (oVarR.o()) {
                return;
            }
            org.eclipse.jgit.transport.C1367s0 c1367s0 = new org.eclipse.jgit.transport.C1367s0(p0.z());
            if (oVarR.n() == R50.o.a.QUEUED) {
                f(oVarR, c1367s0);
            }
            if (oVarR.o()) {
                return;
            }
            e(oVarR, c1367s0);
        } catch (java.io.IOException e) {
            e = e;
            java.lang.String str = P50.a.d().Rb;
            for (org.eclipse.jgit.transport.M0 m0 : listF) {
                if (m0.p() == org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED) {
                    m0.E(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, str);
                }
            }
            c.b(str, e);
        } catch (java.lang.InterruptedException e2) {
            e = e2;
            java.lang.String str2 = P50.a.d().Rb;
            while (r6.hasNext()) {
            }
            c.b(str2, e);
        }
    }

    public final void e(R50.o oVar, org.eclipse.jgit.transport.C1367s0 c1367s0) throws java.lang.InterruptedException, java.io.IOException {
        c1367s0.a(R50.i.d().k, 2L, java.util.concurrent.TimeUnit.SECONDS);
        while (!oVar.f(250L, java.util.concurrent.TimeUnit.MILLISECONDS)) {
            c1367s0.d();
        }
        c1367s0.b(oVar.n() == R50.o.a.EXECUTED ? R50.i.d().c : R50.i.d().e);
    }

    public final void f(R50.o oVar, org.eclipse.jgit.transport.C1367s0 c1367s0) throws java.lang.InterruptedException, java.io.IOException {
        c1367s0.a(R50.i.d().o, 1L, java.util.concurrent.TimeUnit.SECONDS);
        while (!oVar.g(R50.o.a.QUEUED, 250L, java.util.concurrent.TimeUnit.MILLISECONDS)) {
            c1367s0.d();
        }
        int i = d()[oVar.n().ordinal()];
        if (i == 4) {
            c1367s0.b(R50.i.d().c);
        } else if (i != 5) {
            c1367s0.b(R50.i.d().m);
        } else {
            c1367s0.b(R50.i.d().e);
        }
    }
}
