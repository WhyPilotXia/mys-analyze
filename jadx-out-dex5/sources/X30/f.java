package X30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class f implements P30.v {
    public final N30.a a = N30.i.q(getClass());

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[R30.c.values().length];
            a = iArr;
            try {
                iArr[R30.c.FAILURE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[R30.c.SUCCESS.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[R30.c.CHALLENGED.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
        }
    }

    public final P30.InterfaceC0306f a(R30.d dVar, R30.m mVar, P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws R30.i {
        if (dVar != null) {
            return dVar instanceof R30.l ? ((R30.l) dVar).f(mVar, tVar, interfaceC1890f) : dVar.e(mVar, tVar);
        }
        throw new java.lang.IllegalStateException("Auth state object is null");
    }

    public final void b(R30.d dVar) {
        if (dVar == null) {
            throw new java.lang.IllegalStateException("Auth scheme is not set");
        }
    }

    public void c(R30.h hVar, P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        R30.d dVarB = hVar.b();
        R30.m mVarD = hVar.d();
        int i = X30.f.a.a[hVar.e().ordinal()];
        if (i != 1) {
            if (i == 2) {
                b(dVarB);
                if (dVarB.g()) {
                    return;
                }
            } else if (i == 3) {
                java.util.Queue<R30.b> queueA = hVar.a();
                if (queueA != null) {
                    while (!queueA.isEmpty()) {
                        R30.b bVarRemove = queueA.remove();
                        R30.d dVarA = bVarRemove.a();
                        R30.m mVarB = bVarRemove.b();
                        hVar.n(dVarA, mVarB);
                        if (this.a.f()) {
                            this.a.o("Generating response to an authentication challenge using " + dVarA.d() + " scheme");
                        }
                        try {
                            tVar.s(a(dVarA, mVarB, tVar, interfaceC1890f));
                            return;
                        } catch (R30.i e) {
                            if (this.a.e()) {
                                this.a.n(dVarA + " authentication error: " + e.getMessage());
                            }
                        }
                    }
                    return;
                }
                b(dVarB);
            }
            if (dVarB != null) {
                try {
                    tVar.s(a(dVarB, mVarD, tVar, interfaceC1890f));
                } catch (R30.i e2) {
                    if (this.a.c()) {
                        this.a.error(dVarB + " authentication error: " + e2.getMessage());
                    }
                }
            }
        }
    }
}
