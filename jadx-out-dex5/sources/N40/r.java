package n40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class r implements T30.k {
    public final int a;
    public final boolean b;

    public r(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public int a() {
        return this.a;
    }

    public boolean b(P30.t tVar) {
        return !(tVar instanceof P30.InterfaceC0314n);
    }

    public boolean c() {
        return this.b;
    }

    public boolean d(P30.t tVar) {
        if (tVar instanceof n40.C1191H) {
            tVar = ((n40.C1191H) tVar).E();
        }
        return (tVar instanceof V30.l) && ((V30.l) tVar).g();
    }

    @Override // T30.k
    public boolean retryRequest(java.io.IOException iOException, int i, y40.InterfaceC1890f interfaceC1890f) {
        java.lang.Boolean bool;
        if (iOException == null) {
            throw new java.lang.IllegalArgumentException("Exception parameter may not be null");
        }
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null");
        }
        if (i > this.a || (iOException instanceof java.io.InterruptedIOException) || (iOException instanceof java.net.UnknownHostException) || (iOException instanceof java.net.ConnectException) || (iOException instanceof javax.net.ssl.SSLException)) {
            return false;
        }
        P30.t tVar = (P30.t) interfaceC1890f.b(y40.InterfaceC1888d.b);
        if (d(tVar)) {
            return false;
        }
        return b(tVar) || (bool = (java.lang.Boolean) interfaceC1890f.b(y40.InterfaceC1888d.f)) == null || !bool.booleanValue() || this.b;
    }

    public r() {
        this(3, false);
    }
}
