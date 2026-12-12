package y40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class v implements P30.v {
    @Override // P30.v
    public void process(P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null");
        }
        P30.I iA = tVar.z().a();
        if ((tVar.z().getMethod().equalsIgnoreCase("CONNECT") && iA.h(P30.B.h)) || tVar.l("Host")) {
            return;
        }
        P30.q qVar = (P30.q) interfaceC1890f.b(y40.InterfaceC1888d.d);
        if (qVar == null) {
            P30.InterfaceC0311k interfaceC0311k = (P30.InterfaceC0311k) interfaceC1890f.b(y40.InterfaceC1888d.a);
            if (interfaceC0311k instanceof P30.r) {
                P30.r rVar = (P30.r) interfaceC0311k;
                java.net.InetAddress inetAddressK = rVar.k();
                int iP = rVar.p();
                if (inetAddressK != null) {
                    qVar = new P30.q(inetAddressK.getHostName(), iP);
                }
            }
            if (qVar == null) {
                if (!iA.h(P30.B.h)) {
                    throw new P30.H("Target host missing");
                }
                return;
            }
        }
        tVar.addHeader("Host", qVar.d());
    }
}
