package X30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i extends X30.f {
    @Override // P30.v
    public void process(P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null");
        }
        if (tVar.l("Proxy-Authorization")) {
            return;
        }
        a40.p pVar = (a40.p) interfaceC1890f.b(y40.InterfaceC1888d.a);
        if (pVar == null) {
            this.a.o("HTTP connection not set in the context");
            return;
        }
        if (pVar.n().a()) {
            return;
        }
        R30.h hVar = (R30.h) interfaceC1890f.b(X30.a.j);
        if (hVar == null) {
            this.a.o("Proxy auth state not set in the context");
            return;
        }
        if (this.a.f()) {
            this.a.o("Proxy auth state: " + hVar.e());
        }
        c(hVar, tVar, interfaceC1890f);
    }
}
