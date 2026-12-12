package y40;

@Q30.b
/* renamed from: y40.A, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1882A implements P30.y {
    @Override // P30.y
    public void g(P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        java.lang.String str;
        if (wVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (wVar.l("Server") || (str = (java.lang.String) wVar.getParams().a(w40.InterfaceC1779d.M)) == null) {
            return;
        }
        wVar.addHeader("Server", str);
    }
}
