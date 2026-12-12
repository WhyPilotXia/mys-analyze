package q40;

@Q30.b
/* renamed from: q40.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1452f implements g40.InterfaceC0961c {
    @Override // g40.InterfaceC0961c
    public void a(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) throws g40.k {
        if (interfaceC0960b == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (c0963e == null) {
            throw new java.lang.IllegalArgumentException("Cookie origin may not be null");
        }
        java.lang.String strA = c0963e.a();
        java.lang.String strI = interfaceC0960b.i();
        if (strI == null) {
            throw new g40.C0965g("Cookie domain may not be null");
        }
        if (!strA.contains(".")) {
            if (strA.equals(strI)) {
                return;
            }
            throw new g40.C0965g("Illegal domain attribute \"" + strI + "\". Domain of origin: \"" + strA + q20.g.g);
        }
        if (strA.endsWith(strI)) {
            return;
        }
        if (strI.startsWith(".")) {
            strI = strI.substring(1, strI.length());
        }
        if (strA.equals(strI)) {
            return;
        }
        throw new g40.C0965g("Illegal domain attribute \"" + strI + "\". Domain of origin: \"" + strA + q20.g.g);
    }

    @Override // g40.InterfaceC0961c
    public boolean b(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) {
        if (interfaceC0960b == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (c0963e == null) {
            throw new java.lang.IllegalArgumentException("Cookie origin may not be null");
        }
        java.lang.String strA = c0963e.a();
        java.lang.String strI = interfaceC0960b.i();
        if (strI == null) {
            return false;
        }
        if (strA.equals(strI)) {
            return true;
        }
        if (!strI.startsWith(".")) {
            strI = '.' + strI;
        }
        return strA.endsWith(strI) || strA.equals(strI.substring(1));
    }

    @Override // g40.InterfaceC0961c
    public void c(g40.n nVar, java.lang.String str) throws g40.k {
        if (nVar == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (str == null) {
            throw new g40.k("Missing value for domain attribute");
        }
        if (str.trim().length() == 0) {
            throw new g40.k("Blank value for domain attribute");
        }
        nVar.z(str);
    }
}
