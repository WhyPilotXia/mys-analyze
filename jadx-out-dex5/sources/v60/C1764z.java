package v60;

/* renamed from: v60.z, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1764z {
    public static final java.lang.String A = "x-gzip";
    public static final java.lang.String B = "text/plain";
    public static final java.lang.String C = "Authorization";
    public static final java.lang.String D = "WWW-Authenticate";
    public static final java.lang.String E = "Cookie";
    public static final java.lang.String F = "Set-Cookie";
    public static final java.lang.String G = "Set-Cookie2";
    public static java.util.Set<java.lang.String> H = null;
    public static final R60.c a = R60.e.l(v60.C1764z.class);
    public static final java.lang.String b = "GET";
    public static final java.lang.String c = "HEAD";
    public static final java.lang.String d = "PUT";
    public static final java.lang.String e = "POST";
    public static final java.lang.String f = "Cache-Control";
    public static final java.lang.String g = "Pragma";
    public static final java.lang.String h = "User-Agent";
    public static final java.lang.String i = "Server";
    public static final java.lang.String j = "Date";
    public static final java.lang.String k = "Expires";
    public static final java.lang.String l = "ETag";
    public static final java.lang.String m = "If-None-Match";
    public static final java.lang.String n = "Last-Modified";
    public static final java.lang.String o = "If-Modified-Since";
    public static final java.lang.String p = "Accept";
    public static final java.lang.String q = "Content-Type";
    public static final java.lang.String r = "Content-Length";
    public static final java.lang.String s = "Content-Encoding";
    public static final java.lang.String t = "Content-Range";
    public static final java.lang.String u = "Accept-Ranges";
    public static final java.lang.String v = "If-Range";
    public static final java.lang.String w = "Range";
    public static final java.lang.String x = "Accept-Encoding";
    public static final java.lang.String y = "Location";
    public static final java.lang.String z = "gzip";

    /* renamed from: v60.z$a */
    public static class a implements javax.net.ssl.HostnameVerifier {
        public a() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(java.lang.String str, javax.net.ssl.SSLSession sSLSession) {
            return true;
        }

        public /* synthetic */ a(v60.C1764z.a aVar) {
            this();
        }
    }

    /* renamed from: v60.z$b */
    public static class b implements javax.net.ssl.X509TrustManager {
        public b() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(java.security.cert.X509Certificate[] x509CertificateArr, java.lang.String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(java.security.cert.X509Certificate[] x509CertificateArr, java.lang.String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public java.security.cert.X509Certificate[] getAcceptedIssuers() {
            return null;
        }

        public /* synthetic */ b(v60.C1764z.b bVar) {
            this();
        }
    }

    public static void a(javax.net.ssl.SSLSocket sSLSocket) {
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet(java.util.Arrays.asList(sSLSocket.getEnabledProtocols()));
        for (java.lang.String str : sSLSocket.getSupportedProtocols()) {
            if (str.startsWith(org.apache.http.conn.ssl.SSLSocketFactory.TLS)) {
                linkedHashSet.add(str);
            }
        }
        java.util.Set<java.lang.String> setD = d();
        if (!setD.isEmpty()) {
            linkedHashSet.retainAll(setD);
        }
        if (linkedHashSet.isEmpty()) {
            return;
        }
        sSLSocket.setEnabledProtocols((java.lang.String[]) linkedHashSet.toArray(new java.lang.String[0]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(r60.InterfaceC1532a interfaceC1532a) throws java.io.IOException {
        java.lang.Object[] objArr = 0;
        try {
            interfaceC1532a.q(null, new javax.net.ssl.TrustManager[]{new v60.C1764z.b(null)}, null);
            interfaceC1532a.p(new v60.C1764z.a(objArr == true ? 1 : 0));
        } catch (java.security.KeyManagementException | java.security.NoSuchAlgorithmException e2) {
            throw new java.io.IOException(e2.getMessage());
        }
    }

    public static void c(java.lang.StringBuilder sb, java.lang.String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            sb.append(java.net.URLEncoder.encode(str, java.nio.charset.StandardCharsets.UTF_8.name()));
        } catch (java.io.UnsupportedEncodingException e2) {
            throw new java.lang.RuntimeException(P50.a.d().R2, e2);
        }
    }

    public static java.util.Set<java.lang.String> d() {
        java.util.Set<java.lang.String> setEmptySet = H;
        if (setEmptySet == null) {
            java.lang.String strE = e("https.protocols");
            setEmptySet = v60.e0.e(strE) ? java.util.Collections.emptySet() : new java.util.LinkedHashSet(java.util.Arrays.asList(strE.split("\\s*,\\s*")));
            H = setEmptySet;
        }
        return setEmptySet;
    }

    public static java.lang.String e(java.lang.String str) {
        try {
            return v60.g0.i().m(str);
        } catch (java.lang.SecurityException e2) {
            a.s(P50.a.d().A4, e2);
            return null;
        }
    }

    public static java.net.Proxy f(java.net.ProxySelector proxySelector, java.net.URL url) throws java.net.ConnectException {
        try {
            return proxySelector.select(new java.net.URI(url.getProtocol(), null, url.getHost(), url.getPort(), null, null, null)).get(0);
        } catch (java.net.URISyntaxException e2) {
            java.net.ConnectException connectException = new java.net.ConnectException(java.text.MessageFormat.format(P50.a.d().r0, url));
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public static int g(java.net.HttpURLConnection httpURLConnection) throws java.io.IOException {
        try {
            return httpURLConnection.getResponseCode();
        } catch (java.net.ConnectException e2) {
            java.net.URL url = httpURLConnection.getURL();
            java.lang.String host = url == null ? "<null>" : url.getHost();
            if ("Connection timed out: connect".equals(e2.getMessage())) {
                throw new java.net.ConnectException(java.text.MessageFormat.format(P50.a.d().G1, host));
            }
            throw new java.net.ConnectException(java.lang.String.valueOf(e2.getMessage()) + org.eclipse.jgit.transport.M.c + host);
        }
    }

    public static int h(r60.InterfaceC1532a interfaceC1532a) throws java.io.IOException {
        try {
            return interfaceC1532a.getResponseCode();
        } catch (java.net.ConnectException e2) {
            java.net.URL urlG = interfaceC1532a.g();
            java.lang.String host = urlG == null ? "<null>" : urlG.getHost();
            if ("Connection timed out: connect".equals(e2.getMessage())) {
                throw new java.net.ConnectException(java.text.MessageFormat.format(P50.a.d().G1, host));
            }
            throw new java.net.ConnectException(java.lang.String.valueOf(e2.getMessage()) + org.eclipse.jgit.transport.M.c + host);
        }
    }

    public static java.lang.String i(r60.InterfaceC1532a interfaceC1532a, java.lang.String str) throws java.io.IOException {
        return interfaceC1532a.j(str);
    }

    public static int j(java.lang.String str, int i2) {
        int length = str.length();
        if (i2 < 0 || i2 > length) {
            throw new java.lang.IndexOutOfBoundsException();
        }
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '!' && cCharAt != '|' && cCharAt != '~' && cCharAt != '*' && cCharAt != '+' && cCharAt != '-' && cCharAt != '.') {
                switch (cCharAt) {
                    case '#':
                    case '$':
                    case '%':
                    case '&':
                    case '\'':
                        continue;
                    default:
                        switch (cCharAt) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                continue;
                            default:
                                switch (cCharAt) {
                                    case F20.a.g /* 94 */:
                                    case A30.f.A1 /* 95 */:
                                    case '`':
                                        continue;
                                    default:
                                        if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                                            break;
                                        } else {
                                            return i2;
                                        }
                                }
                        }
                }
            }
            i2++;
        }
        return i2;
    }
}
