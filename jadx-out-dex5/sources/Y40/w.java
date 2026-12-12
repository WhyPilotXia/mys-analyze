package y40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class w implements P30.v {
    @Override // P30.v
    public void process(P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        java.lang.String strE;
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (tVar.l("User-Agent") || (strE = w40.l.e(tVar.getParams())) == null) {
            return;
        }
        tVar.addHeader("User-Agent", strE);
    }
}
