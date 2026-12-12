package y40;

@Q30.d
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class t implements P30.v {
    public static final y40.C1891g a = new y40.C1891g();

    @Override // P30.v
    public void process(P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null.");
        }
        if (!(tVar instanceof P30.InterfaceC0314n) || tVar.l("Date")) {
            return;
        }
        tVar.m("Date", a.a());
    }
}
