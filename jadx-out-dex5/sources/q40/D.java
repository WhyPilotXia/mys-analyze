package q40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class D extends q40.AbstractC1447a {
    @Override // q40.AbstractC1447a, g40.InterfaceC0961c
    public void a(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) throws g40.k {
        if (interfaceC0960b == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (interfaceC0960b.getVersion() < 0) {
            throw new g40.C0965g("Cookie version may not be negative");
        }
    }

    @Override // g40.InterfaceC0961c
    public void c(g40.n nVar, java.lang.String str) throws g40.k {
        if (nVar == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (str == null) {
            throw new g40.k("Missing value for version attribute");
        }
        if (str.trim().length() == 0) {
            throw new g40.k("Blank value for version attribute");
        }
        try {
            nVar.u(java.lang.Integer.parseInt(str));
        } catch (java.lang.NumberFormatException e) {
            throw new g40.k("Invalid version: " + e.getMessage());
        }
    }
}
