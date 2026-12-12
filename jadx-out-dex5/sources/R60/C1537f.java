package r60;

/* renamed from: r60.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1537f implements r60.InterfaceC1532a {
    public java.net.HttpURLConnection k;

    /* renamed from: r60.f$a */
    public class a extends b60.AbstractC0534a {
        public a(javax.net.ssl.SSLSocketFactory sSLSocketFactory) {
            super(sSLSocketFactory);
        }

        @Override // b60.AbstractC0534a
        public void a(javax.net.ssl.SSLSocket sSLSocket) throws java.io.IOException {
            v60.C1764z.a(sSLSocket);
        }
    }

    public C1537f(java.net.HttpURLConnection httpURLConnection) {
        this.k = httpURLConnection;
    }

    public static java.util.List<java.lang.String> A(final java.lang.String str, java.util.Map<java.lang.String, java.util.List<java.lang.String>> map) {
        final java.util.LinkedList linkedList = new java.util.LinkedList();
        map.entrySet().stream().filter(new java.util.function.Predicate() { // from class: r60.c
            @Override // java.util.function.Predicate
            public final boolean test(java.lang.Object obj) {
                return r60.C1537f.x(str, (java.util.Map.Entry) obj);
            }
        }).filter(new java.util.function.Predicate() { // from class: r60.d
            @Override // java.util.function.Predicate
            public final boolean test(java.lang.Object obj) {
                return r60.C1537f.y((java.util.Map.Entry) obj);
            }
        }).forEach(new java.util.function.Consumer() { // from class: r60.e
            @Override // java.util.function.Consumer
            public final void accept(java.lang.Object obj) {
                r60.C1537f.z(linkedList, (java.util.Map.Entry) obj);
            }
        });
        return linkedList;
    }

    public static /* synthetic */ boolean x(java.lang.String str, java.util.Map.Entry entry) {
        return str.equalsIgnoreCase((java.lang.String) entry.getKey());
    }

    public static /* synthetic */ boolean y(java.util.Map.Entry entry) {
        return entry.getValue() != null;
    }

    public static /* synthetic */ void z(java.util.List list, java.util.Map.Entry entry) {
        list.addAll((java.util.Collection) entry.getValue());
    }

    @Override // r60.InterfaceC1532a
    public java.lang.String a() {
        return this.k.getContentType();
    }

    @Override // r60.InterfaceC1532a
    public int b() {
        return this.k.getContentLength();
    }

    @Override // r60.InterfaceC1532a
    public java.io.OutputStream c() throws java.io.IOException {
        return this.k.getOutputStream();
    }

    @Override // r60.InterfaceC1532a
    public void connect() throws java.io.IOException {
        this.k.connect();
    }

    @Override // r60.InterfaceC1532a
    public java.lang.String d() {
        return this.k.getRequestMethod();
    }

    @Override // r60.InterfaceC1532a
    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> e() {
        return this.k.getHeaderFields();
    }

    @Override // r60.InterfaceC1532a
    public java.util.List<java.lang.String> f(@A50.a java.lang.String str) {
        return A(str, this.k.getHeaderFields());
    }

    @Override // r60.InterfaceC1532a
    public java.net.URL g() {
        return this.k.getURL();
    }

    @Override // r60.InterfaceC1532a
    public java.io.InputStream getInputStream() throws java.io.IOException {
        return this.k.getInputStream();
    }

    @Override // r60.InterfaceC1532a
    public int getResponseCode() throws java.io.IOException {
        return this.k.getResponseCode();
    }

    @Override // r60.InterfaceC1532a
    public void h(int i) {
        this.k.setConnectTimeout(i);
    }

    @Override // r60.InterfaceC1532a
    public void i(boolean z) {
        this.k.setDoOutput(z);
    }

    @Override // r60.InterfaceC1532a
    public java.lang.String j(@A50.a java.lang.String str) {
        return this.k.getHeaderField(str);
    }

    @Override // r60.InterfaceC1532a
    public boolean k() {
        return this.k.usingProxy();
    }

    @Override // r60.InterfaceC1532a
    public void l(boolean z) {
        this.k.setUseCaches(z);
    }

    @Override // r60.InterfaceC1532a
    public void m(java.lang.String str) throws java.net.ProtocolException {
        this.k.setRequestMethod(str);
    }

    @Override // r60.InterfaceC1532a
    public void n(boolean z) {
        this.k.setInstanceFollowRedirects(z);
    }

    @Override // r60.InterfaceC1532a
    public void o(int i) {
        this.k.setFixedLengthStreamingMode(i);
    }

    @Override // r60.InterfaceC1532a
    public void p(javax.net.ssl.HostnameVerifier hostnameVerifier) {
        ((javax.net.ssl.HttpsURLConnection) this.k).setHostnameVerifier(hostnameVerifier);
    }

    @Override // r60.InterfaceC1532a
    public void q(javax.net.ssl.KeyManager[] keyManagerArr, javax.net.ssl.TrustManager[] trustManagerArr, java.security.SecureRandom secureRandom) throws java.security.NoSuchAlgorithmException, java.security.KeyManagementException {
        javax.net.ssl.SSLContext sSLContext = javax.net.ssl.SSLContext.getInstance(org.apache.http.conn.ssl.SSLSocketFactory.TLS);
        sSLContext.init(keyManagerArr, trustManagerArr, secureRandom);
        ((javax.net.ssl.HttpsURLConnection) this.k).setSSLSocketFactory(new r60.C1537f.a(sSLContext.getSocketFactory()));
    }

    @Override // r60.InterfaceC1532a
    public void r(int i) {
        this.k.setChunkedStreamingMode(i);
    }

    @Override // r60.InterfaceC1532a
    public void s(int i) {
        this.k.setReadTimeout(i);
    }

    @Override // r60.InterfaceC1532a
    public void setRequestProperty(java.lang.String str, java.lang.String str2) {
        this.k.setRequestProperty(str, str2);
    }

    @Override // r60.InterfaceC1532a
    public java.lang.String t() throws java.io.IOException {
        return this.k.getResponseMessage();
    }

    public C1537f(java.net.URL url) throws java.io.IOException {
        this.k = (java.net.HttpURLConnection) url.openConnection();
    }

    public C1537f(java.net.URL url, java.net.Proxy proxy) throws java.io.IOException {
        this.k = (java.net.HttpURLConnection) url.openConnection(proxy);
    }
}
