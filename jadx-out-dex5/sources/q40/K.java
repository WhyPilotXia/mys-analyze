package q40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class K implements g40.InterfaceC0961c {
    @Override // g40.InterfaceC0961c
    public void a(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) throws g40.k {
        if (interfaceC0960b == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if ((interfaceC0960b instanceof g40.m) && (interfaceC0960b instanceof g40.InterfaceC0959a) && !((g40.InterfaceC0959a) interfaceC0960b).g("version")) {
            throw new g40.C0965g("Violates RFC 2965. Version attribute is required.");
        }
    }

    @Override // g40.InterfaceC0961c
    public boolean b(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) {
        return true;
    }

    @Override // g40.InterfaceC0961c
    public void c(g40.n nVar, java.lang.String str) throws g40.k, java.lang.NumberFormatException {
        int i;
        if (nVar == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (str == null) {
            throw new g40.k("Missing value for version attribute");
        }
        try {
            i = java.lang.Integer.parseInt(str);
        } catch (java.lang.NumberFormatException unused) {
            i = -1;
        }
        if (i < 0) {
            throw new g40.k("Invalid cookie version.");
        }
        nVar.u(i);
    }
}
