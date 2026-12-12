package X30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g implements P30.v {
    public static final java.lang.String b = "Proxy-Connection";
    public final N30.a a = N30.i.q(getClass());

    @Override // P30.v
    public void process(P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (tVar.z().getMethod().equalsIgnoreCase("CONNECT")) {
            tVar.m(b, y40.C1889e.q);
            return;
        }
        a40.p pVar = (a40.p) interfaceC1890f.b(y40.InterfaceC1888d.a);
        if (pVar == null) {
            this.a.o("HTTP connection not set in the context");
            return;
        }
        c40.C0547b c0547bN = pVar.n();
        if ((c0547bN.c() == 1 || c0547bN.a()) && !tVar.l("Connection")) {
            tVar.addHeader("Connection", y40.C1889e.q);
        }
        if (c0547bN.c() != 2 || c0547bN.a() || tVar.l(b)) {
            return;
        }
        tVar.addHeader(b, y40.C1889e.q);
    }
}
