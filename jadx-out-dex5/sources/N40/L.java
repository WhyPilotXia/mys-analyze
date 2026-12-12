package n40;

@Q30.d
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class L extends n40.q {
    public L(w40.i iVar) {
        super(null, iVar);
    }

    @Override // n40.AbstractC1194c
    public a40.InterfaceC0495c createClientConnectionManager() throws java.lang.NumberFormatException {
        o40.r rVar = new o40.r(o40.t.b());
        if ("true".equalsIgnoreCase(java.lang.System.getProperty("http.keepAlive", "true"))) {
            int i = java.lang.Integer.parseInt(java.lang.System.getProperty("http.maxConnections", "5"));
            rVar.d(i);
            rVar.l(i * 2);
        }
        return rVar;
    }

    @Override // n40.AbstractC1194c
    public P30.InterfaceC0302b createConnectionReuseStrategy() {
        return "true".equalsIgnoreCase(java.lang.System.getProperty("http.keepAlive", "true")) ? new l40.C1104c() : new l40.j();
    }

    @Override // n40.AbstractC1194c
    public c40.InterfaceC0549d createHttpRoutePlanner() {
        return new o40.s(getConnectionManager().m(), java.net.ProxySelector.getDefault());
    }

    public L() {
        super(null, null);
    }
}
