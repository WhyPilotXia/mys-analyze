package n40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class u implements T30.p {
    public static final java.lang.String b = "http.protocol.redirect-locations";
    public static final java.lang.String[] c = {"GET", "HEAD"};
    public final N30.a a = N30.i.q(getClass());

    @Override // T30.p
    public boolean a(P30.t tVar, P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws P30.H {
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (wVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP response may not be null");
        }
        int statusCode = wVar.r().getStatusCode();
        java.lang.String method = tVar.z().getMethod();
        P30.InterfaceC0306f interfaceC0306fB = wVar.B("location");
        if (statusCode != 307) {
            switch (statusCode) {
                case 301:
                    break;
                case 302:
                    return f(method) && interfaceC0306fB != null;
                case 303:
                    return true;
                default:
                    return false;
            }
        }
        return f(method);
    }

    @Override // T30.p
    public V30.l b(P30.t tVar, P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws P30.H {
        java.net.URI uriE = e(tVar, wVar, interfaceC1890f);
        java.lang.String method = tVar.z().getMethod();
        if (method.equalsIgnoreCase("HEAD")) {
            return new V30.e(uriE);
        }
        if (method.equalsIgnoreCase("GET")) {
            return new V30.d(uriE);
        }
        if (wVar.r().getStatusCode() == 307) {
            if (method.equalsIgnoreCase("POST")) {
                return c(new V30.h(uriE), tVar);
            }
            if (method.equalsIgnoreCase("PUT")) {
                return c(new V30.i(uriE), tVar);
            }
            if (method.equalsIgnoreCase(V30.b.h)) {
                return new V30.b(uriE);
            }
            if (method.equalsIgnoreCase(V30.k.h)) {
                return new V30.k(uriE);
            }
            if (method.equalsIgnoreCase(V30.f.h)) {
                return new V30.f(uriE);
            }
            if (method.equalsIgnoreCase(V30.g.i)) {
                return c(new V30.g(uriE), tVar);
            }
        }
        return new V30.d(uriE);
    }

    public final V30.l c(V30.c cVar, P30.t tVar) {
        if (tVar instanceof P30.InterfaceC0314n) {
            cVar.b(((P30.InterfaceC0314n) tVar).c());
        }
        return cVar;
    }

    public java.net.URI d(java.lang.String str) throws P30.H {
        try {
            return new java.net.URI(str).normalize();
        } catch (java.net.URISyntaxException e) {
            throw new P30.H("Invalid redirect URI: " + str, e);
        }
    }

    public java.net.URI e(P30.t tVar, P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws P30.H {
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (wVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP response may not be null");
        }
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null");
        }
        P30.InterfaceC0306f interfaceC0306fB = wVar.B("location");
        if (interfaceC0306fB == null) {
            throw new P30.H("Received redirect response " + wVar.r() + " but no location header");
        }
        java.lang.String value = interfaceC0306fB.getValue();
        if (this.a.f()) {
            this.a.o("Redirect requested to location '" + value + "'");
        }
        java.net.URI uriD = d(value);
        w40.i params = tVar.getParams();
        try {
            java.net.URI uriG = Y30.h.g(uriD);
            if (!uriG.isAbsolute()) {
                if (params.d(W30.c.f)) {
                    throw new P30.H("Relative redirect location '" + uriG + "' not allowed");
                }
                P30.q qVar = (P30.q) interfaceC1890f.b(y40.InterfaceC1888d.d);
                if (qVar == null) {
                    throw new java.lang.IllegalStateException("Target host not available in the HTTP context");
                }
                uriG = Y30.h.e(Y30.h.i(new java.net.URI(tVar.z().getUri()), qVar, true), uriG);
            }
            n40.C1190G c1190g = (n40.C1190G) interfaceC1890f.b(b);
            if (c1190g == null) {
                c1190g = new n40.C1190G();
                interfaceC1890f.a(b, c1190g);
            }
            if (!params.l(W30.c.h) || !c1190g.b(uriG)) {
                c1190g.a(uriG);
                return uriG;
            }
            throw new T30.e("Circular redirect to '" + uriG + "'");
        } catch (java.net.URISyntaxException e) {
            throw new P30.H(e.getMessage(), e);
        }
    }

    public boolean f(java.lang.String str) {
        for (java.lang.String str2 : c) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
