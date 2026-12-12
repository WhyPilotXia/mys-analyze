package q40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class G implements g40.InterfaceC0961c {
    @Override // g40.InterfaceC0961c
    public void a(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) throws g40.k {
        if (interfaceC0960b == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (c0963e == null) {
            throw new java.lang.IllegalArgumentException("Cookie origin may not be null");
        }
        java.lang.String strA = c0963e.a();
        java.util.Locale locale = java.util.Locale.ENGLISH;
        java.lang.String lowerCase = strA.toLowerCase(locale);
        if (interfaceC0960b.i() == null) {
            throw new g40.C0965g("Invalid cookie state: domain not specified");
        }
        java.lang.String lowerCase2 = interfaceC0960b.i().toLowerCase(locale);
        if (!(interfaceC0960b instanceof g40.InterfaceC0959a) || !((g40.InterfaceC0959a) interfaceC0960b).g("domain")) {
            if (interfaceC0960b.i().equals(lowerCase)) {
                return;
            }
            throw new g40.C0965g("Illegal domain attribute: \"" + interfaceC0960b.i() + "\".Domain of origin: \"" + lowerCase + q20.g.g);
        }
        if (!lowerCase2.startsWith(".")) {
            throw new g40.C0965g("Domain attribute \"" + interfaceC0960b.i() + "\" violates RFC 2109: domain must start with a dot");
        }
        int iIndexOf = lowerCase2.indexOf(46, 1);
        if ((iIndexOf < 0 || iIndexOf == lowerCase2.length() - 1) && !lowerCase2.equals(".local")) {
            throw new g40.C0965g("Domain attribute \"" + interfaceC0960b.i() + "\" violates RFC 2965: the value contains no embedded dots and the value is not .local");
        }
        if (!d(lowerCase, lowerCase2)) {
            throw new g40.C0965g("Domain attribute \"" + interfaceC0960b.i() + "\" violates RFC 2965: effective host name does not domain-match domain attribute.");
        }
        if (lowerCase.substring(0, lowerCase.length() - lowerCase2.length()).indexOf(46) == -1) {
            return;
        }
        throw new g40.C0965g("Domain attribute \"" + interfaceC0960b.i() + "\" violates RFC 2965: effective host minus domain may not contain any dots");
    }

    @Override // g40.InterfaceC0961c
    public boolean b(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) {
        if (interfaceC0960b == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (c0963e == null) {
            throw new java.lang.IllegalArgumentException("Cookie origin may not be null");
        }
        java.lang.String lowerCase = c0963e.a().toLowerCase(java.util.Locale.ENGLISH);
        java.lang.String strI = interfaceC0960b.i();
        return d(lowerCase, strI) && lowerCase.substring(0, lowerCase.length() - strI.length()).indexOf(46) == -1;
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
        java.lang.String lowerCase = str.toLowerCase(java.util.Locale.ENGLISH);
        if (!lowerCase.startsWith(".")) {
            lowerCase = '.' + lowerCase;
        }
        nVar.z(lowerCase);
    }

    public boolean d(java.lang.String str, java.lang.String str2) {
        return str.equals(str2) || (str2.startsWith(".") && str.endsWith(str2));
    }
}
