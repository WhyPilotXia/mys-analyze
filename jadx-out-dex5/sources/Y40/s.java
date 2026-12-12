package y40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class s implements P30.v {
    public final boolean a;

    public s() {
        this(false);
    }

    @Override // P30.v
    public void process(P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (tVar instanceof P30.InterfaceC0314n) {
            if (this.a) {
                tVar.A("Transfer-Encoding");
                tVar.A("Content-Length");
            } else {
                if (tVar.l("Transfer-Encoding")) {
                    throw new P30.H("Transfer-encoding header already present");
                }
                if (tVar.l("Content-Length")) {
                    throw new P30.H("Content-Length header already present");
                }
            }
            P30.I iA = tVar.z().a();
            P30.InterfaceC0313m interfaceC0313mC = ((P30.InterfaceC0314n) tVar).c();
            if (interfaceC0313mC == null) {
                tVar.addHeader("Content-Length", "0");
                return;
            }
            if (!interfaceC0313mC.k() && interfaceC0313mC.b() >= 0) {
                tVar.addHeader("Content-Length", java.lang.Long.toString(interfaceC0313mC.b()));
            } else {
                if (iA.h(P30.B.h)) {
                    throw new P30.H("Chunked transfer encoding not allowed for " + iA);
                }
                tVar.addHeader("Transfer-Encoding", y40.C1889e.r);
            }
            if (interfaceC0313mC.a() != null && !tVar.l("Content-Type")) {
                tVar.s(interfaceC0313mC.a());
            }
            if (interfaceC0313mC.i() == null || tVar.l("Content-Encoding")) {
                return;
            }
            tVar.s(interfaceC0313mC.i());
        }
    }

    public s(boolean z) {
        this.a = z;
    }
}
