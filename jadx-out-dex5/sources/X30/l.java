package X30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class l implements P30.y {
    public static final java.lang.String a = "http.client.response.uncompressed";

    @Override // P30.y
    public void g(P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, P30.G, java.io.IOException {
        P30.InterfaceC0306f interfaceC0306fI;
        P30.InterfaceC0313m interfaceC0313mC = wVar.c();
        if (interfaceC0313mC == null || interfaceC0313mC.b() == 0 || (interfaceC0306fI = interfaceC0313mC.i()) == null) {
            return;
        }
        P30.InterfaceC0307g[] interfaceC0307gArrA = interfaceC0306fI.a();
        if (interfaceC0307gArrA.length > 0) {
            P30.InterfaceC0307g interfaceC0307g = interfaceC0307gArrA[0];
            java.lang.String lowerCase = interfaceC0307g.getName().toLowerCase(java.util.Locale.US);
            if (v60.C1764z.z.equals(lowerCase) || v60.C1764z.A.equals(lowerCase)) {
                wVar.b(new U30.c(wVar.c()));
                if (interfaceC1890f != null) {
                    interfaceC1890f.a(a, java.lang.Boolean.TRUE);
                    return;
                }
                return;
            }
            if (C20.f.p.equals(lowerCase)) {
                wVar.b(new U30.b(wVar.c()));
                if (interfaceC1890f != null) {
                    interfaceC1890f.a(a, java.lang.Boolean.TRUE);
                    return;
                }
                return;
            }
            if (y40.C1889e.s.equals(lowerCase)) {
                return;
            }
            throw new P30.C0315o("Unsupported Content-Coding: " + interfaceC0307g.getName());
        }
    }
}
