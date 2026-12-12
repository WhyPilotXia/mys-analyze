package n40;

@Q30.d
/* renamed from: n40.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1197f implements T30.j {
    public final T30.j a;
    public final T30.s b;
    public final N30.a c;

    public C1197f(T30.j jVar, T30.s sVar) {
        this.c = N30.i.q(getClass());
        if (jVar == null) {
            throw new java.lang.IllegalArgumentException("HttpClient may not be null");
        }
        if (sVar == null) {
            throw new java.lang.IllegalArgumentException("ServiceUnavailableRetryStrategy may not be null");
        }
        this.a = jVar;
        this.b = sVar;
    }

    @Override // T30.j
    public P30.w execute(P30.q qVar, P30.t tVar) throws java.io.IOException {
        return execute(qVar, tVar, (y40.InterfaceC1890f) null);
    }

    @Override // T30.j
    public a40.InterfaceC0495c getConnectionManager() {
        return this.a.getConnectionManager();
    }

    @Override // T30.j
    public w40.i getParams() {
        return this.a.getParams();
    }

    @Override // T30.j
    public <T> T execute(P30.q qVar, P30.t tVar, T30.r<? extends T> rVar) throws java.io.IOException {
        return (T) execute(qVar, tVar, rVar, null);
    }

    @Override // T30.j
    public <T> T execute(P30.q qVar, P30.t tVar, T30.r<? extends T> rVar, y40.InterfaceC1890f interfaceC1890f) throws java.io.IOException {
        return rVar.a(execute(qVar, tVar, interfaceC1890f));
    }

    @Override // T30.j
    public P30.w execute(V30.l lVar) throws java.io.IOException {
        return execute(lVar, (y40.InterfaceC1890f) null);
    }

    @Override // T30.j
    public P30.w execute(V30.l lVar, y40.InterfaceC1890f interfaceC1890f) throws java.io.IOException {
        java.net.URI uriK = lVar.k();
        return execute(new P30.q(uriK.getHost(), uriK.getPort(), uriK.getScheme()), lVar, interfaceC1890f);
    }

    public C1197f() {
        this(new n40.q(), new n40.x());
    }

    public C1197f(T30.s sVar) {
        this(new n40.q(), sVar);
    }

    public C1197f(T30.j jVar) {
        this(jVar, new n40.x());
    }

    @Override // T30.j
    public <T> T execute(V30.l lVar, T30.r<? extends T> rVar) throws java.io.IOException {
        return (T) execute(lVar, rVar, (y40.InterfaceC1890f) null);
    }

    @Override // T30.j
    public <T> T execute(V30.l lVar, T30.r<? extends T> rVar, y40.InterfaceC1890f interfaceC1890f) throws java.io.IOException {
        return rVar.a(execute(lVar, interfaceC1890f));
    }

    @Override // T30.j
    public P30.w execute(P30.q qVar, P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws java.lang.InterruptedException, java.io.IOException {
        int i = 1;
        while (true) {
            P30.w wVarExecute = this.a.execute(qVar, tVar, interfaceC1890f);
            try {
                if (!this.b.b(wVarExecute, i, interfaceC1890f)) {
                    return wVarExecute;
                }
                z40.d.a(wVarExecute.c());
                long jA = this.b.a();
                try {
                    this.c.s("Wait for " + jA);
                    java.lang.Thread.sleep(jA);
                    i++;
                } catch (java.lang.InterruptedException unused) {
                    java.lang.Thread.currentThread().interrupt();
                    throw new java.io.InterruptedIOException();
                }
            } catch (java.lang.RuntimeException e) {
                try {
                    z40.d.a(wVarExecute.c());
                } catch (java.io.IOException e2) {
                    this.c.l("I/O error consuming response content", e2);
                }
                throw e;
            }
        }
    }
}
