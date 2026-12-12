package y40;

@Q30.d
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class z implements P30.y {
    public static final y40.C1891g a = new y40.C1891g();

    @Override // P30.y
    public void g(P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        if (wVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP response may not be null.");
        }
        if (wVar.r().getStatusCode() < 200 || wVar.l("Date")) {
            return;
        }
        wVar.m("Date", a.a());
    }
}
