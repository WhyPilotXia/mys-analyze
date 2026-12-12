package y40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class y implements P30.y {
    public final boolean a;

    public y() {
        this(false);
    }

    @Override // P30.y
    public void g(P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        if (wVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP response may not be null");
        }
        if (this.a) {
            wVar.A("Transfer-Encoding");
            wVar.A("Content-Length");
        } else {
            if (wVar.l("Transfer-Encoding")) {
                throw new P30.H("Transfer-encoding header already present");
            }
            if (wVar.l("Content-Length")) {
                throw new P30.H("Content-Length header already present");
            }
        }
        P30.I iA = wVar.r().a();
        P30.InterfaceC0313m interfaceC0313mC = wVar.c();
        if (interfaceC0313mC == null) {
            int statusCode = wVar.r().getStatusCode();
            if (statusCode == 204 || statusCode == 304 || statusCode == 205) {
                return;
            }
            wVar.addHeader("Content-Length", "0");
            return;
        }
        long jB = interfaceC0313mC.b();
        if (interfaceC0313mC.k() && !iA.h(P30.B.h)) {
            wVar.addHeader("Transfer-Encoding", y40.C1889e.r);
        } else if (jB >= 0) {
            wVar.addHeader("Content-Length", java.lang.Long.toString(interfaceC0313mC.b()));
        }
        if (interfaceC0313mC.a() != null && !wVar.l("Content-Type")) {
            wVar.s(interfaceC0313mC.a());
        }
        if (interfaceC0313mC.i() == null || wVar.l("Content-Encoding")) {
            return;
        }
        wVar.s(interfaceC0313mC.i());
    }

    public y(boolean z) {
        this.a = z;
    }
}
