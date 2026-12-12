package X30;

@Q30.b
@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k implements P30.y {
    public final N30.a a = N30.i.q(getClass());

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[R30.c.values().length];
            a = iArr;
            try {
                iArr[R30.c.CHALLENGED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[R30.c.FAILURE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
        }
    }

    public final void a(T30.a aVar, P30.q qVar, R30.d dVar) {
        if (this.a.f()) {
            this.a.o("Caching '" + dVar.d() + "' auth scheme for " + qVar);
        }
        aVar.c(qVar, dVar);
    }

    public final boolean b(R30.h hVar) {
        R30.d dVarB = hVar.b();
        if (dVarB == null || !dVarB.b()) {
            return false;
        }
        java.lang.String strD = dVarB.d();
        return strD.equalsIgnoreCase(W30.b.c) || strD.equalsIgnoreCase(W30.b.b);
    }

    public final void c(T30.a aVar, P30.q qVar, R30.d dVar) {
        if (this.a.f()) {
            this.a.o("Removing from cache '" + dVar.d() + "' auth scheme for " + qVar);
        }
        aVar.a(qVar);
    }

    @Override // P30.y
    public void g(P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        if (wVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null");
        }
        T30.a c1198g = (T30.a) interfaceC1890f.b(X30.a.h);
        P30.q qVar = (P30.q) interfaceC1890f.b(y40.InterfaceC1888d.d);
        R30.h hVar = (R30.h) interfaceC1890f.b(X30.a.i);
        if (qVar != null && hVar != null) {
            if (this.a.f()) {
                this.a.o("Target auth state: " + hVar.e());
            }
            if (b(hVar)) {
                d40.j jVar = (d40.j) interfaceC1890f.b(X30.a.a);
                if (qVar.b() < 0) {
                    qVar = new P30.q(qVar.a(), jVar.b(qVar).f(qVar.b()), qVar.c());
                }
                if (c1198g == null) {
                    c1198g = new n40.C1198g();
                    interfaceC1890f.a(X30.a.h, c1198g);
                }
                int i = X30.k.a.a[hVar.e().ordinal()];
                if (i == 1) {
                    a(c1198g, qVar, hVar.b());
                } else if (i == 2) {
                    c(c1198g, qVar, hVar.b());
                }
            }
        }
        P30.q qVar2 = (P30.q) interfaceC1890f.b(y40.InterfaceC1888d.e);
        R30.h hVar2 = (R30.h) interfaceC1890f.b(X30.a.j);
        if (qVar2 == null || hVar2 == null) {
            return;
        }
        if (this.a.f()) {
            this.a.o("Proxy auth state: " + hVar2.e());
        }
        if (b(hVar2)) {
            if (c1198g == null) {
                c1198g = new n40.C1198g();
                interfaceC1890f.a(X30.a.h, c1198g);
            }
            int i2 = X30.k.a.a[hVar2.e().ordinal()];
            if (i2 == 1) {
                a(c1198g, qVar2, hVar2.b());
            } else {
                if (i2 != 2) {
                    return;
                }
                c(c1198g, qVar2, hVar2.b());
            }
        }
    }
}
