package o40;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class s implements c40.InterfaceC0549d {
    public final d40.j a;
    public java.net.ProxySelector b;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[java.net.Proxy.Type.values().length];
            a = iArr;
            try {
                iArr[java.net.Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[java.net.Proxy.Type.HTTP.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[java.net.Proxy.Type.SOCKS.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
        }
    }

    public s(d40.j jVar, java.net.ProxySelector proxySelector) {
        if (jVar == null) {
            throw new java.lang.IllegalArgumentException("SchemeRegistry must not be null.");
        }
        this.a = jVar;
        this.b = proxySelector;
    }

    @Override // c40.InterfaceC0549d
    public c40.C0547b a(P30.q qVar, P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o {
        if (tVar == null) {
            throw new java.lang.IllegalStateException("Request must not be null.");
        }
        c40.C0547b c0547bB = b40.j.b(tVar.getParams());
        if (c0547bB != null) {
            return c0547bB;
        }
        if (qVar == null) {
            throw new java.lang.IllegalStateException("Target host must not be null.");
        }
        java.net.InetAddress inetAddressC = b40.j.c(tVar.getParams());
        P30.q qVarC = c(qVar, tVar, interfaceC1890f);
        boolean zE = this.a.c(qVar.c()).e();
        return qVarC == null ? new c40.C0547b(qVar, inetAddressC, zE) : new c40.C0547b(qVar, inetAddressC, qVarC, zE);
    }

    public java.net.Proxy b(java.util.List<java.net.Proxy> list, P30.q qVar, P30.t tVar, y40.InterfaceC1890f interfaceC1890f) {
        if (list == null || list.isEmpty()) {
            throw new java.lang.IllegalArgumentException("Proxy list must not be empty.");
        }
        java.net.Proxy proxy = null;
        for (int i = 0; proxy == null && i < list.size(); i++) {
            java.net.Proxy proxy2 = list.get(i);
            int i2 = o40.s.a.a[proxy2.type().ordinal()];
            if (i2 == 1 || i2 == 2) {
                proxy = proxy2;
            }
        }
        return proxy == null ? java.net.Proxy.NO_PROXY : proxy;
    }

    public P30.q c(P30.q qVar, P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o {
        java.net.ProxySelector proxySelector = this.b;
        if (proxySelector == null) {
            proxySelector = java.net.ProxySelector.getDefault();
        }
        if (proxySelector == null) {
            return null;
        }
        try {
            java.net.Proxy proxyB = b(proxySelector.select(new java.net.URI(qVar.e())), qVar, tVar, interfaceC1890f);
            if (proxyB.type() != java.net.Proxy.Type.HTTP) {
                return null;
            }
            if (proxyB.address() instanceof java.net.InetSocketAddress) {
                java.net.InetSocketAddress inetSocketAddress = (java.net.InetSocketAddress) proxyB.address();
                return new P30.q(d(inetSocketAddress), inetSocketAddress.getPort());
            }
            throw new P30.C0315o("Unable to handle non-Inet proxy address: " + proxyB.address());
        } catch (java.net.URISyntaxException e) {
            throw new P30.C0315o("Cannot convert host to URI: " + qVar, e);
        }
    }

    public java.lang.String d(java.net.InetSocketAddress inetSocketAddress) {
        return inetSocketAddress.isUnresolved() ? inetSocketAddress.getHostName() : inetSocketAddress.getAddress().getHostAddress();
    }

    public java.net.ProxySelector e() {
        return this.b;
    }

    public void f(java.net.ProxySelector proxySelector) {
        this.b = proxySelector;
    }
}
