package X30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j extends X30.f {
    @Override // P30.v
    public void process(P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null");
        }
        if (tVar.z().getMethod().equalsIgnoreCase("CONNECT") || tVar.l("Authorization")) {
            return;
        }
        R30.h hVar = (R30.h) interfaceC1890f.b(X30.a.i);
        if (hVar == null) {
            this.a.o("Target auth state not set in the context");
            return;
        }
        if (this.a.f()) {
            this.a.o("Target auth state: " + hVar.e());
        }
        c(hVar, tVar, interfaceC1890f);
    }
}
