package q40;

@Q30.b
/* renamed from: q40.A, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1444A implements g40.InterfaceC0961c {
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
        if (strI.equals(strA)) {
            return;
        }
        if (strI.indexOf(46) == -1) {
            throw new g40.C0965g("Domain attribute \"" + strI + "\" does not match the host \"" + strA + q20.g.g);
        }
        if (!strI.startsWith(".")) {
            throw new g40.C0965g("Domain attribute \"" + strI + "\" violates RFC 2109: domain must start with a dot");
        }
        int iIndexOf = strI.indexOf(46, 1);
        if (iIndexOf < 0 || iIndexOf == strI.length() - 1) {
            throw new g40.C0965g("Domain attribute \"" + strI + "\" violates RFC 2109: domain must contain an embedded dot");
        }
        java.lang.String lowerCase = strA.toLowerCase(java.util.Locale.ENGLISH);
        if (lowerCase.endsWith(strI)) {
            if (lowerCase.substring(0, lowerCase.length() - strI.length()).indexOf(46) == -1) {
                return;
            }
            throw new g40.C0965g("Domain attribute \"" + strI + "\" violates RFC 2109: host minus domain may not contain any dots");
        }
        throw new g40.C0965g("Illegal domain attribute \"" + strI + "\". Domain of origin: \"" + lowerCase + q20.g.g);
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
        return strA.equals(strI) || (strI.startsWith(".") && strA.endsWith(strI));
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
