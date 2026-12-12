package n40;

/* renamed from: n40.B, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1185B {
    public final N30.a a;

    /* renamed from: n40.B$a */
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
                a[R30.c.HANDSHAKE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[R30.c.SUCCESS.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                a[R30.c.FAILURE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                a[R30.c.UNCHALLENGED.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
        }
    }

    public C1185B(N30.a aVar) {
        this.a = aVar == null ? N30.i.q(getClass()) : aVar;
    }

    public boolean a(P30.q qVar, P30.w wVar, T30.c cVar, R30.h hVar, y40.InterfaceC1890f interfaceC1890f) {
        java.util.Queue<R30.b> queueB;
        try {
            if (this.a.f()) {
                this.a.o(qVar.d() + " requested authentication");
            }
            java.util.Map<java.lang.String, P30.InterfaceC0306f> mapD = cVar.d(qVar, wVar, interfaceC1890f);
            if (mapD.isEmpty()) {
                this.a.o("Response contains no authentication challenges");
                return false;
            }
            R30.d dVarB = hVar.b();
            int i = n40.C1185B.a.a[hVar.e().ordinal()];
            if (i != 1 && i != 2) {
                if (i == 3) {
                    hVar.i();
                } else {
                    if (i == 4) {
                        return false;
                    }
                    if (i != 5) {
                    }
                }
                queueB = cVar.b(mapD, qVar, wVar, interfaceC1890f);
                if (queueB != null || queueB.isEmpty()) {
                    return false;
                }
                if (this.a.f()) {
                    this.a.o("Selected authentication options: " + queueB);
                }
                hVar.m(R30.c.CHALLENGED);
                hVar.o(queueB);
                return true;
            }
            if (dVarB == null) {
                this.a.o("Auth scheme is null");
                cVar.c(qVar, null, interfaceC1890f);
                hVar.i();
                hVar.m(R30.c.FAILURE);
                return false;
            }
            if (dVarB != null) {
                P30.InterfaceC0306f interfaceC0306f = mapD.get(dVarB.d().toLowerCase(java.util.Locale.US));
                if (interfaceC0306f != null) {
                    this.a.o("Authorization challenge processed");
                    dVarB.c(interfaceC0306f);
                    if (!dVarB.b()) {
                        hVar.m(R30.c.HANDSHAKE);
                        return true;
                    }
                    this.a.o("Authentication failed");
                    cVar.c(qVar, hVar.b(), interfaceC1890f);
                    hVar.i();
                    hVar.m(R30.c.FAILURE);
                    return false;
                }
                hVar.i();
            }
            queueB = cVar.b(mapD, qVar, wVar, interfaceC1890f);
            if (queueB != null) {
            }
            return false;
        } catch (R30.o e) {
            if (this.a.e()) {
                this.a.n("Malformed challenge: " + e.getMessage());
            }
            hVar.i();
            return false;
        }
    }

    public boolean b(P30.q qVar, P30.w wVar, T30.c cVar, R30.h hVar, y40.InterfaceC1890f interfaceC1890f) {
        if (cVar.e(qVar, wVar, interfaceC1890f)) {
            if (hVar.e() == R30.c.SUCCESS) {
                cVar.c(qVar, hVar.b(), interfaceC1890f);
            }
            this.a.o("Authentication required");
            return true;
        }
        int i = n40.C1185B.a.a[hVar.e().ordinal()];
        if (i == 1 || i == 2) {
            this.a.o("Authentication succeeded");
            hVar.m(R30.c.SUCCESS);
            cVar.a(qVar, hVar.b(), interfaceC1890f);
            return false;
        }
        if (i == 3) {
            return false;
        }
        hVar.m(R30.c.UNCHALLENGED);
        return false;
    }

    public C1185B() {
        this(null);
    }
}
