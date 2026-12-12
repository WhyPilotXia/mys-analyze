package n40;

@Q30.b
@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class t implements T30.o {
    private static final java.lang.String REDIRECT_LOCATIONS = "http.protocol.redirect-locations";
    private final N30.a log = N30.i.q(getClass());

    @Override // T30.o
    public java.net.URI getLocationURI(P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws P30.H {
        java.net.URI uriI;
        if (wVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP response may not be null");
        }
        P30.InterfaceC0306f interfaceC0306fB = wVar.B("location");
        if (interfaceC0306fB == null) {
            throw new P30.H("Received redirect response " + wVar.r() + " but no location header");
        }
        java.lang.String value = interfaceC0306fB.getValue();
        if (this.log.f()) {
            this.log.o("Redirect requested to location '" + value + "'");
        }
        try {
            java.net.URI uri = new java.net.URI(value);
            w40.i params = wVar.getParams();
            if (!uri.isAbsolute()) {
                if (params.d(W30.c.f)) {
                    throw new P30.H("Relative redirect location '" + uri + "' not allowed");
                }
                P30.q qVar = (P30.q) interfaceC1890f.b(y40.InterfaceC1888d.d);
                if (qVar == null) {
                    throw new java.lang.IllegalStateException("Target host not available in the HTTP context");
                }
                try {
                    uri = Y30.h.e(Y30.h.i(new java.net.URI(((P30.t) interfaceC1890f.b(y40.InterfaceC1888d.b)).z().getUri()), qVar, true), uri);
                } catch (java.net.URISyntaxException e) {
                    throw new P30.H(e.getMessage(), e);
                }
            }
            if (params.l(W30.c.h)) {
                n40.C1190G c1190g = (n40.C1190G) interfaceC1890f.b("http.protocol.redirect-locations");
                if (c1190g == null) {
                    c1190g = new n40.C1190G();
                    interfaceC1890f.a("http.protocol.redirect-locations", c1190g);
                }
                if (uri.getFragment() != null) {
                    try {
                        uriI = Y30.h.i(uri, new P30.q(uri.getHost(), uri.getPort(), uri.getScheme()), true);
                    } catch (java.net.URISyntaxException e2) {
                        throw new P30.H(e2.getMessage(), e2);
                    }
                } else {
                    uriI = uri;
                }
                if (c1190g.b(uriI)) {
                    throw new T30.e("Circular redirect to '" + uriI + "'");
                }
                c1190g.a(uriI);
            }
            return uri;
        } catch (java.net.URISyntaxException e3) {
            throw new P30.H("Invalid redirect URI: " + value, e3);
        }
    }

    @Override // T30.o
    public boolean isRedirectRequested(P30.w wVar, y40.InterfaceC1890f interfaceC1890f) {
        if (wVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP response may not be null");
        }
        int statusCode = wVar.r().getStatusCode();
        if (statusCode != 307) {
            switch (statusCode) {
                case 301:
                case 302:
                    break;
                case 303:
                    return true;
                default:
                    return false;
            }
        }
        java.lang.String method = ((P30.t) interfaceC1890f.b(y40.InterfaceC1888d.b)).z().getMethod();
        return method.equalsIgnoreCase("GET") || method.equalsIgnoreCase("HEAD");
    }
}
