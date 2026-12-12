package y40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class u implements P30.v {
    @Override // P30.v
    public void process(P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        P30.InterfaceC0313m interfaceC0313mC;
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (!(tVar instanceof P30.InterfaceC0314n) || (interfaceC0313mC = ((P30.InterfaceC0314n) tVar).c()) == null || interfaceC0313mC.b() == 0) {
            return;
        }
        P30.I iA = tVar.z().a();
        if (!w40.l.n(tVar.getParams()) || iA.h(P30.B.h)) {
            return;
        }
        tVar.addHeader("Expect", y40.C1889e.o);
    }
}
