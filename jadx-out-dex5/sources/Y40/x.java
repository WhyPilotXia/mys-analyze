package y40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class x implements P30.y {
    @Override // P30.y
    public void g(P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        if (wVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP response may not be null");
        }
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null");
        }
        int statusCode = wVar.r().getStatusCode();
        if (statusCode == 400 || statusCode == 408 || statusCode == 411 || statusCode == 413 || statusCode == 414 || statusCode == 503 || statusCode == 501) {
            wVar.m("Connection", y40.C1889e.p);
            return;
        }
        P30.InterfaceC0306f interfaceC0306fB = wVar.B("Connection");
        if (interfaceC0306fB == null || !y40.C1889e.p.equalsIgnoreCase(interfaceC0306fB.getValue())) {
            P30.InterfaceC0313m interfaceC0313mC = wVar.c();
            if (interfaceC0313mC != null) {
                P30.I iA = wVar.r().a();
                if (interfaceC0313mC.b() < 0 && (!interfaceC0313mC.k() || iA.h(P30.B.h))) {
                    wVar.m("Connection", y40.C1889e.p);
                    return;
                }
            }
            P30.t tVar = (P30.t) interfaceC1890f.b(y40.InterfaceC1888d.b);
            if (tVar != null) {
                P30.InterfaceC0306f interfaceC0306fB2 = tVar.B("Connection");
                if (interfaceC0306fB2 != null) {
                    wVar.m("Connection", interfaceC0306fB2.getValue());
                } else if (tVar.a().h(P30.B.h)) {
                    wVar.m("Connection", y40.C1889e.p);
                }
            }
        }
    }
}
