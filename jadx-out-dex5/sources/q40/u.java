package q40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class u extends q40.C1452f {
    public static boolean d(java.lang.String str) {
        java.lang.String upperCase = str.toUpperCase(java.util.Locale.ENGLISH);
        return upperCase.endsWith(".COM") || upperCase.endsWith(".EDU") || upperCase.endsWith(".NET") || upperCase.endsWith(".GOV") || upperCase.endsWith(".MIL") || upperCase.endsWith(".ORG") || upperCase.endsWith(".INT");
    }

    @Override // q40.C1452f, g40.InterfaceC0961c
    public void a(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) throws g40.k {
        super.a(interfaceC0960b, c0963e);
        java.lang.String strA = c0963e.a();
        java.lang.String strI = interfaceC0960b.i();
        if (strA.contains(".")) {
            int iCountTokens = new java.util.StringTokenizer(strI, ".").countTokens();
            if (!d(strI)) {
                if (iCountTokens >= 3) {
                    return;
                }
                throw new g40.C0965g("Domain attribute \"" + strI + "\" violates the Netscape cookie specification");
            }
            if (iCountTokens >= 2) {
                return;
            }
            throw new g40.C0965g("Domain attribute \"" + strI + "\" violates the Netscape cookie specification for special domains");
        }
    }

    @Override // q40.C1452f, g40.InterfaceC0961c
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
        return strA.endsWith(strI);
    }
}
