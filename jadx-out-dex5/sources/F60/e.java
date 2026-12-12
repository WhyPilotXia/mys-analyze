package F60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e implements E60.a {
    public static final java.lang.String c = "Content-Encoding";
    public static final java.lang.String d = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/79.0.3945.130 Safari/537.36";
    public static final java.lang.String e = "User-Agent";
    public static final java.lang.String f = "Content-Type";
    public static final java.lang.String g = "multipart/form-data";
    public static final java.lang.String h = "application/x-www-form-urlencoded";
    public static final int i = 307;
    public static final java.lang.String j = "application/octet-stream";
    public static final java.nio.charset.Charset k = java.nio.charset.Charset.forName("UTF-8");
    public static final java.nio.charset.Charset l = java.nio.charset.Charset.forName("ISO-8859-1");
    public F60.e.d a;

    @javax.annotation.Nullable
    public E60.a.e b;

    public static class c implements E60.a.b {
        public java.lang.String a;
        public java.lang.String b;

        @javax.annotation.Nullable
        public java.io.InputStream c;

        @javax.annotation.Nullable
        public java.lang.String d;

        public c(java.lang.String str, java.lang.String str2) {
            F60.f.l(str, "key");
            F60.f.o(str2, "value");
            this.a = str;
            this.b = str2;
        }

        public static F60.e.c f(java.lang.String str, java.lang.String str2) {
            return new F60.e.c(str, str2);
        }

        public static F60.e.c g(java.lang.String str, java.lang.String str2, java.io.InputStream inputStream) {
            return new F60.e.c(str, str2).d(inputStream);
        }

        @Override // E60.a.b
        public E60.a.b b(java.lang.String str) {
            F60.f.j(str);
            this.d = str;
            return this;
        }

        @Override // E60.a.b
        public java.lang.String contentType() {
            return this.d;
        }

        @Override // E60.a.b
        public boolean e() {
            return this.c != null;
        }

        @Override // E60.a.b
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public F60.e.c d(java.io.InputStream inputStream) {
            F60.f.o(this.b, "inputStream");
            this.c = inputStream;
            return this;
        }

        @Override // E60.a.b
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public F60.e.c c(java.lang.String str) {
            F60.f.l(str, "key");
            this.a = str;
            return this;
        }

        @Override // E60.a.b
        public java.io.InputStream inputStream() {
            return this.c;
        }

        @Override // E60.a.b
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public F60.e.c a(java.lang.String str) {
            F60.f.o(str, "value");
            this.b = str;
            return this;
        }

        @Override // E60.a.b
        public java.lang.String key() {
            return this.a;
        }

        public java.lang.String toString() {
            return this.a + "=" + this.b;
        }

        @Override // E60.a.b
        public java.lang.String value() {
            return this.b;
        }
    }

    public static E60.a N(java.lang.String str) {
        F60.e eVar = new F60.e();
        eVar.s(str);
        return eVar;
    }

    public static E60.a O(java.net.URL url) {
        F60.e eVar = new F60.e();
        eVar.j(url);
        return eVar;
    }

    public static java.lang.String P(java.lang.String str) {
        return str.replace(q20.g.g, "%22");
    }

    public static java.lang.String Q(java.lang.String str) {
        try {
            return R(new java.net.URL(str)).toExternalForm();
        } catch (java.lang.Exception unused) {
            return str;
        }
    }

    public static java.net.URL R(java.net.URL url) {
        java.net.URL urlT = T(url);
        try {
            return new java.net.URL(new java.net.URI(urlT.toExternalForm().replace(org.eclipse.jgit.transport.M.c, "%20")).toASCIIString());
        } catch (java.net.MalformedURLException | java.net.URISyntaxException unused) {
            return urlT;
        }
    }

    public static boolean S(E60.a.d dVar) {
        java.util.Iterator<E60.a.b> it = dVar.e().iterator();
        while (it.hasNext()) {
            if (it.next().e()) {
                return true;
            }
        }
        return false;
    }

    public static java.net.URL T(java.net.URL url) {
        if (G60.f.f(url.getHost())) {
            return url;
        }
        try {
            return new java.net.URL(url.getProtocol(), java.net.IDN.toASCII(url.getHost()), url.getPort(), url.getFile());
        } catch (java.net.MalformedURLException e2) {
            throw new java.lang.IllegalArgumentException(e2);
        }
    }

    @Override // E60.a
    public E60.a A(java.util.Map<java.lang.String, java.lang.String> map) {
        F60.f.o(map, "data");
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : map.entrySet()) {
            this.a.J(F60.e.c.f(entry.getKey(), entry.getValue()));
        }
        return this;
    }

    @Override // E60.a
    public E60.a B(java.util.Collection<E60.a.b> collection) {
        F60.f.o(collection, "data");
        java.util.Iterator<E60.a.b> it = collection.iterator();
        while (it.hasNext()) {
            this.a.J(it.next());
        }
        return this;
    }

    @Override // E60.a
    public E60.a C() {
        return new F60.e(this.a);
    }

    @Override // E60.a
    public H60.f D() throws java.io.IOException {
        this.a.h(E60.a.c.POST);
        execute();
        F60.f.m(this.b);
        return this.b.m();
    }

    @Override // E60.a
    public E60.a E(java.lang.String str) {
        F60.f.o(str, org.eclipse.jgit.transport.N.q);
        this.a.o("User-Agent", str);
        return this;
    }

    @Override // E60.a
    public E60.a F(E60.a.e eVar) {
        this.b = eVar;
        return this;
    }

    @Override // E60.a
    public E60.a G(E60.a.d dVar) {
        this.a = (F60.e.d) dVar;
        return this;
    }

    @Override // E60.a
    public E60.a.b H(java.lang.String str) {
        F60.f.l(str, "key");
        for (E60.a.b bVar : request().e()) {
            if (bVar.key().equals(str)) {
                return bVar;
            }
        }
        return null;
    }

    @Override // E60.a
    public E60.a a(boolean z) {
        this.a.a(z);
        return this;
    }

    @Override // E60.a
    public E60.a b(java.lang.String str) {
        this.a.b(str);
        return this;
    }

    @Override // E60.a
    public E60.a c(java.lang.String str, java.lang.String str2) {
        this.a.c(str, str2);
        return this;
    }

    @Override // E60.a
    public E60.a d(int i2) {
        this.a.d(i2);
        return this;
    }

    @Override // E60.a
    public E60.a e(java.util.Map<java.lang.String, java.lang.String> map) {
        F60.f.o(map, "headers");
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : map.entrySet()) {
            this.a.o(entry.getKey(), entry.getValue());
        }
        return this;
    }

    @Override // E60.a
    public E60.a.e execute() throws java.io.IOException {
        F60.e.C0023e c0023eB0 = F60.e.C0023e.b0(this.a);
        this.b = c0023eB0;
        return c0023eB0;
    }

    @Override // E60.a
    public E60.a f(javax.net.ssl.SSLSocketFactory sSLSocketFactory) {
        this.a.f(sSLSocketFactory);
        return this;
    }

    @Override // E60.a
    public E60.a g(@javax.annotation.Nullable java.net.Proxy proxy) {
        this.a.g(proxy);
        return this;
    }

    @Override // E60.a
    public H60.f get() throws java.io.IOException {
        this.a.h(E60.a.c.GET);
        execute();
        F60.f.m(this.b);
        return this.b.m();
    }

    @Override // E60.a
    public E60.a h(E60.a.c cVar) {
        this.a.h(cVar);
        return this;
    }

    @Override // E60.a
    public E60.a i(org.jsoup.parser.g gVar) {
        this.a.i(gVar);
        return this;
    }

    @Override // E60.a
    public E60.a j(java.net.URL url) {
        this.a.j(url);
        return this;
    }

    @Override // E60.a
    public E60.a k(int i2) {
        this.a.k(i2);
        return this;
    }

    @Override // E60.a
    public E60.a l(boolean z) {
        this.a.l(z);
        return this;
    }

    @Override // E60.a
    public E60.a m(java.lang.String str, java.lang.String str2, java.io.InputStream inputStream, java.lang.String str3) {
        this.a.J(F60.e.c.g(str, str2, inputStream).b(str3));
        return this;
    }

    @Override // E60.a
    public E60.a n(java.lang.String str) {
        this.a.n(str);
        return this;
    }

    @Override // E60.a
    public E60.a o(java.lang.String str, java.lang.String str2) {
        this.a.o(str, str2);
        return this;
    }

    @Override // E60.a
    public E60.a p(java.lang.String str, int i2) {
        this.a.p(str, i2);
        return this;
    }

    @Override // E60.a
    public E60.a q(boolean z) {
        this.a.q(z);
        return this;
    }

    @Override // E60.a
    public E60.a r(java.lang.String str, java.lang.String str2) {
        this.a.J(F60.e.c.f(str, str2));
        return this;
    }

    @Override // E60.a
    public E60.a.d request() {
        return this.a;
    }

    @Override // E60.a
    public E60.a s(java.lang.String str) {
        F60.f.l(str, "url");
        try {
            this.a.j(new java.net.URL(Q(str)));
            return this;
        } catch (java.net.MalformedURLException e2) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("The supplied URL, '%s', is malformed. Make sure it is an absolute URL, and starts with 'http://' or 'https://'. See https://jsoup.org/cookbook/extracting-data/working-with-urls", str), e2);
        }
    }

    @Override // E60.a
    public E60.a.e t() {
        E60.a.e eVar = this.b;
        if (eVar != null) {
            return eVar;
        }
        throw new java.lang.IllegalArgumentException("You must execute the request before getting a response.");
    }

    @Override // E60.a
    public E60.a u(java.net.CookieStore cookieStore) {
        this.a.r = new java.net.CookieManager(cookieStore, null);
        return this;
    }

    @Override // E60.a
    public java.net.CookieStore v() {
        return this.a.r.getCookieStore();
    }

    @Override // E60.a
    public E60.a w(java.lang.String str) {
        F60.f.o(str, "referrer");
        this.a.o(P30.p.P, str);
        return this;
    }

    @Override // E60.a
    public E60.a x(java.util.Map<java.lang.String, java.lang.String> map) {
        F60.f.o(map, "cookies");
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : map.entrySet()) {
            this.a.c(entry.getKey(), entry.getValue());
        }
        return this;
    }

    @Override // E60.a
    public E60.a y(java.lang.String str, java.lang.String str2, java.io.InputStream inputStream) {
        this.a.J(F60.e.c.g(str, str2, inputStream));
        return this;
    }

    @Override // E60.a
    public E60.a z(java.lang.String... strArr) {
        F60.f.o(strArr, "keyvals");
        F60.f.g(strArr.length % 2 == 0, "Must supply an even number of key value pairs");
        for (int i2 = 0; i2 < strArr.length; i2 += 2) {
            java.lang.String str = strArr[i2];
            java.lang.String str2 = strArr[i2 + 1];
            F60.f.k(str, "Data key must not be empty");
            F60.f.n(str2, "Data value must not be null");
            this.a.J(F60.e.c.f(str, str2));
        }
        return this;
    }

    public static abstract class b<T extends E60.a.InterfaceC0018a<T>> implements E60.a.InterfaceC0018a<T> {
        public static final java.net.URL e;
        public java.net.URL a;
        public E60.a.c b;
        public java.util.Map<java.lang.String, java.util.List<java.lang.String>> c;
        public java.util.Map<java.lang.String, java.lang.String> d;

        static {
            try {
                e = new java.net.URL("http://undefined/");
            } catch (java.net.MalformedURLException e2) {
                throw new java.lang.IllegalStateException(e2);
            }
        }

        public static java.lang.String U(java.lang.String str) {
            byte[] bytes = str.getBytes(F60.e.l);
            return !W(bytes) ? str : new java.lang.String(bytes, F60.e.k);
        }

        public static boolean W(byte[] bArr) {
            int i;
            int i2 = (bArr.length >= 3 && (bArr[0] & v60.C1740a.b) == 239 && (bArr[1] & v60.C1740a.b) == 187 && (bArr[2] & v60.C1740a.b) == 191) ? 3 : 0;
            int length = bArr.length;
            while (i2 < length) {
                byte b = bArr[i2];
                if ((b & org.apache.commons.compress.archivers.zip.X.y) != 0) {
                    if ((b & 224) == 192) {
                        i = i2 + 1;
                    } else if ((b & 240) == 224) {
                        i = i2 + 2;
                    } else {
                        if ((b & 248) != 240) {
                            return false;
                        }
                        i = i2 + 3;
                    }
                    if (i >= bArr.length) {
                        return false;
                    }
                    while (i2 < i) {
                        i2++;
                        if ((bArr[i2] & 192) != 128) {
                            return false;
                        }
                    }
                }
                i2++;
            }
            return true;
        }

        @Override // E60.a.InterfaceC0018a
        public boolean D(java.lang.String str, java.lang.String str2) {
            F60.f.j(str);
            F60.f.j(str2);
            java.util.Iterator<java.lang.String> it = x(str).iterator();
            while (it.hasNext()) {
                if (str2.equalsIgnoreCase(it.next())) {
                    return true;
                }
            }
            return false;
        }

        @Override // E60.a.InterfaceC0018a
        public java.util.Map<java.lang.String, java.lang.String> G() {
            return this.d;
        }

        @Override // E60.a.InterfaceC0018a
        public boolean H(java.lang.String str) {
            F60.f.l(str, "name");
            return this.d.containsKey(str);
        }

        @Override // E60.a.InterfaceC0018a
        public T I(java.lang.String str) {
            F60.f.l(str, "name");
            java.util.Map.Entry<java.lang.String, java.util.List<java.lang.String>> entryX = X(str);
            if (entryX != null) {
                this.c.remove(entryX.getKey());
            }
            return this;
        }

        @Override // E60.a.InterfaceC0018a
        public boolean K(java.lang.String str) {
            F60.f.l(str, "name");
            return !V(str).isEmpty();
        }

        @Override // E60.a.InterfaceC0018a
        public T N(java.lang.String str) {
            F60.f.l(str, "name");
            this.d.remove(str);
            return this;
        }

        @Override // E60.a.InterfaceC0018a
        public java.util.Map<java.lang.String, java.util.List<java.lang.String>> O() {
            return this.c;
        }

        @Override // E60.a.InterfaceC0018a
        public java.util.Map<java.lang.String, java.lang.String> Q() {
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(this.c.size());
            for (java.util.Map.Entry<java.lang.String, java.util.List<java.lang.String>> entry : this.c.entrySet()) {
                java.lang.String key = entry.getKey();
                java.util.List<java.lang.String> value = entry.getValue();
                if (value.size() > 0) {
                    linkedHashMap.put(key, value.get(0));
                }
            }
            return linkedHashMap;
        }

        public final java.util.List<java.lang.String> V(java.lang.String str) {
            F60.f.m(str);
            for (java.util.Map.Entry<java.lang.String, java.util.List<java.lang.String>> entry : this.c.entrySet()) {
                if (str.equalsIgnoreCase(entry.getKey())) {
                    return entry.getValue();
                }
            }
            return java.util.Collections.emptyList();
        }

        @javax.annotation.Nullable
        public final java.util.Map.Entry<java.lang.String, java.util.List<java.lang.String>> X(java.lang.String str) {
            java.lang.String strA = G60.d.a(str);
            for (java.util.Map.Entry<java.lang.String, java.util.List<java.lang.String>> entry : this.c.entrySet()) {
                if (G60.d.a(entry.getKey()).equals(strA)) {
                    return entry;
                }
            }
            return null;
        }

        @Override // E60.a.InterfaceC0018a
        public T addHeader(java.lang.String str, java.lang.String str2) {
            F60.f.l(str, "name");
            if (str2 == null) {
                str2 = "";
            }
            java.util.List<java.lang.String> listX = x(str);
            if (listX.isEmpty()) {
                listX = new java.util.ArrayList<>();
                this.c.put(str, listX);
            }
            listX.add(U(str2));
            return this;
        }

        @Override // E60.a.InterfaceC0018a
        public T c(java.lang.String str, java.lang.String str2) {
            F60.f.l(str, "name");
            F60.f.o(str2, "value");
            this.d.put(str, str2);
            return this;
        }

        @Override // E60.a.InterfaceC0018a
        public T h(E60.a.c cVar) {
            F60.f.o(cVar, "method");
            this.b = cVar;
            return this;
        }

        @Override // E60.a.InterfaceC0018a
        public T j(java.net.URL url) {
            F60.f.o(url, "url");
            this.a = F60.e.T(url);
            return this;
        }

        @Override // E60.a.InterfaceC0018a
        public E60.a.c method() {
            return this.b;
        }

        @Override // E60.a.InterfaceC0018a
        public T o(java.lang.String str, java.lang.String str2) {
            F60.f.l(str, "name");
            I(str);
            addHeader(str, str2);
            return this;
        }

        @Override // E60.a.InterfaceC0018a
        public java.net.URL s() {
            java.net.URL url = this.a;
            if (url != e) {
                return url;
            }
            throw new java.lang.IllegalArgumentException("URL not set. Make sure to call #url(...) before executing the request.");
        }

        @Override // E60.a.InterfaceC0018a
        public java.lang.String t(java.lang.String str) {
            F60.f.l(str, "name");
            return this.d.get(str);
        }

        @Override // E60.a.InterfaceC0018a
        public java.lang.String v(java.lang.String str) {
            F60.f.o(str, "name");
            java.util.List<java.lang.String> listV = V(str);
            if (listV.size() > 0) {
                return G60.f.k(listV, org.slf4j.helpers.c.f);
            }
            return null;
        }

        @Override // E60.a.InterfaceC0018a
        public java.util.List<java.lang.String> x(java.lang.String str) {
            F60.f.l(str, "name");
            return V(str);
        }

        public b() {
            this.a = e;
            this.b = E60.a.c.GET;
            this.c = new java.util.LinkedHashMap();
            this.d = new java.util.LinkedHashMap();
        }

        public b(F60.e.b<T> bVar) {
            this.a = e;
            this.b = E60.a.c.GET;
            this.a = bVar.a;
            this.b = bVar.b;
            this.c = new java.util.LinkedHashMap();
            for (java.util.Map.Entry<java.lang.String, java.util.List<java.lang.String>> entry : bVar.c.entrySet()) {
                this.c.put(entry.getKey(), new java.util.ArrayList(entry.getValue()));
            }
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
            this.d = linkedHashMap;
            linkedHashMap.putAll(bVar.d);
        }
    }

    public e() {
        this.a = new F60.e.d();
    }

    public e(F60.e.d dVar) {
        this.a = new F60.e.d(dVar);
    }

    public e(F60.e.d dVar, F60.e.C0023e c0023e) {
        this.a = dVar;
        this.b = c0023e;
    }

    /* renamed from: F60.e$e, reason: collision with other inner class name */
    public static class C0023e extends F60.e.b<E60.a.e> implements E60.a.e {
        public static final int q = 20;
        public static final java.lang.String r = "Location";
        public static final java.util.regex.Pattern s = java.util.regex.Pattern.compile("(application|text)/\\w*\\+?xml.*");
        public final int f;
        public final java.lang.String g;

        @javax.annotation.Nullable
        public java.nio.ByteBuffer h;

        @javax.annotation.Nullable
        public java.io.InputStream i;

        @javax.annotation.Nullable
        public java.net.HttpURLConnection j;

        @javax.annotation.Nullable
        public java.lang.String k;

        @javax.annotation.Nullable
        public final java.lang.String l;
        public boolean m;
        public boolean n;
        public int o;
        public final F60.e.d p;

        public C0023e() {
            super();
            this.m = false;
            this.n = false;
            this.o = 0;
            this.f = P30.A.s;
            this.g = "Request not made";
            this.p = new F60.e.d();
            this.l = null;
        }

        public static java.net.HttpURLConnection Z(F60.e.d dVar) throws java.io.IOException {
            java.net.Proxy proxyF = dVar.F();
            java.net.HttpURLConnection httpURLConnection = (java.net.HttpURLConnection) (proxyF == null ? dVar.s().openConnection() : dVar.s().openConnection(proxyF));
            httpURLConnection.setRequestMethod(dVar.method().name());
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setConnectTimeout(dVar.timeout());
            httpURLConnection.setReadTimeout(dVar.timeout() / 2);
            if (dVar.E() != null && (httpURLConnection instanceof javax.net.ssl.HttpsURLConnection)) {
                ((javax.net.ssl.HttpsURLConnection) httpURLConnection).setSSLSocketFactory(dVar.E());
            }
            if (dVar.method().hasBody()) {
                httpURLConnection.setDoOutput(true);
            }
            F60.c.a(dVar, httpURLConnection);
            for (java.util.Map.Entry entry : dVar.O().entrySet()) {
                java.util.Iterator it = ((java.util.List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    httpURLConnection.addRequestProperty((java.lang.String) entry.getKey(), (java.lang.String) it.next());
                }
            }
            return httpURLConnection;
        }

        public static java.util.LinkedHashMap<java.lang.String, java.util.List<java.lang.String>> a0(java.net.HttpURLConnection httpURLConnection) {
            java.util.LinkedHashMap<java.lang.String, java.util.List<java.lang.String>> linkedHashMap = new java.util.LinkedHashMap<>();
            int i = 0;
            while (true) {
                java.lang.String headerFieldKey = httpURLConnection.getHeaderFieldKey(i);
                java.lang.String headerField = httpURLConnection.getHeaderField(i);
                if (headerFieldKey == null && headerField == null) {
                    return linkedHashMap;
                }
                i++;
                if (headerFieldKey != null && headerField != null) {
                    if (linkedHashMap.containsKey(headerFieldKey)) {
                        linkedHashMap.get(headerFieldKey).add(headerField);
                    } else {
                        java.util.ArrayList arrayList = new java.util.ArrayList();
                        arrayList.add(headerField);
                        linkedHashMap.put(headerFieldKey, arrayList);
                    }
                }
            }
        }

        public static F60.e.C0023e b0(F60.e.d dVar) throws java.io.IOException {
            return c0(dVar, null);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(5:(13:(9:(1:24)|26|117|27|(4:29|113|30|31)|44|118|45|(2:62|(2:103|104)(7:68|(2:77|78)|(1:84)|85|(1:100)(5:89|(1:91)(1:92)|93|(1:95)(2:96|(1:98))|99)|101|102))(7:49|(1:51)|54|(1:58)|59|60|61))(1:22)|118|45|(1:47)|62|(4:64|66|103|104)(3:66|103|104)|68|(5:70|72|74|77|78)|(3:80|82|84)|85|(2:87|100)(0)|101|102)|117|27|(0)|44) */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00a0, code lost:
        
            r9 = e;
         */
        /* JADX WARN: Removed duplicated region for block: B:100:0x01e3 A[Catch: all -> 0x009d, IOException -> 0x00de, TRY_LEAVE, TryCatch #4 {IOException -> 0x00de, blocks: (B:45:0x00b7, B:47:0x00bf, B:51:0x00c9, B:54:0x00e2, B:56:0x00f3, B:58:0x00fc, B:59:0x0100, B:68:0x0128, B:70:0x012e, B:72:0x0134, B:74:0x013c, B:77:0x0149, B:78:0x0158, B:80:0x015b, B:82:0x0167, B:84:0x016d, B:85:0x0174, B:87:0x0182, B:89:0x018a, B:91:0x0190, B:93:0x0199, B:95:0x01a8, B:99:0x01ca, B:96:0x01b2, B:98:0x01bc, B:92:0x0195, B:100:0x01e3, B:66:0x0122, B:103:0x01ef, B:104:0x01fe), top: B:118:0x00b7 }] */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0092 A[Catch: all -> 0x009d, IOException -> 0x00a0, TRY_LEAVE, TryCatch #3 {IOException -> 0x00a0, blocks: (B:27:0x0089, B:29:0x0092, B:31:0x0099, B:42:0x00aa, B:43:0x00ad, B:44:0x00ae), top: B:117:0x0089 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static F60.e.C0023e c0(F60.e.d dVar, @javax.annotation.Nullable F60.e.C0023e c0023e) throws java.io.IOException {
            java.lang.String strH0;
            java.net.HttpURLConnection httpURLConnectionZ;
            int responseCode;
            F60.e.C0023e c0023e2;
            java.lang.String strContentType;
            synchronized (dVar) {
                F60.f.e(dVar.s, "Multiple threads were detected trying to execute the same request concurrently. Make sure to use Connection#newRequest() and do not share an executing request between threads.");
                dVar.s = true;
            }
            F60.f.o(dVar, "req");
            java.net.URL urlS = dVar.s();
            F60.f.n(urlS, "URL must be specified to connect");
            java.lang.String protocol = urlS.getProtocol();
            if (!protocol.equals("http") && !protocol.equals("https")) {
                throw new java.net.MalformedURLException("Only http & https protocols supported");
            }
            boolean zHasBody = dVar.method().hasBody();
            boolean z = dVar.z() != null;
            if (!zHasBody) {
                F60.f.e(z, "Cannot set a request body for HTTP method " + dVar.method());
            }
            F60.e.C0023e c0023e3 = null;
            try {
                try {
                    if (dVar.e().size() <= 0 || (zHasBody && !z)) {
                        if (zHasBody) {
                            strH0 = h0(dVar);
                        }
                        long jNanoTime = java.lang.System.nanoTime();
                        httpURLConnectionZ = Z(dVar);
                        httpURLConnectionZ.connect();
                        if (httpURLConnectionZ.getDoOutput()) {
                            java.io.OutputStream outputStream = httpURLConnectionZ.getOutputStream();
                            try {
                                try {
                                    i0(dVar, outputStream, strH0);
                                } catch (java.io.IOException e) {
                                    httpURLConnectionZ.disconnect();
                                    throw e;
                                }
                            } finally {
                                outputStream.close();
                            }
                        }
                        responseCode = httpURLConnectionZ.getResponseCode();
                        c0023e2 = new F60.e.C0023e(httpURLConnectionZ, dVar, c0023e);
                        if (!c0023e2.K("Location") && dVar.u()) {
                            if (responseCode != 307) {
                                dVar.h(E60.a.c.GET);
                                dVar.e().clear();
                                dVar.b(null);
                                dVar.I("Content-Type");
                            }
                            java.lang.String strV = c0023e2.v("Location");
                            F60.f.m(strV);
                            if (strV.startsWith("http:/") && strV.charAt(6) != '/') {
                                strV = strV.substring(6);
                            }
                            dVar.j(F60.e.R(G60.f.s(dVar.s(), strV)));
                            dVar.s = false;
                            return c0(dVar, c0023e2);
                        }
                        if ((responseCode >= 200 || responseCode >= 400) && !dVar.B()) {
                            throw new E60.b("HTTP error fetching URL", responseCode, dVar.s().toString());
                        }
                        strContentType = c0023e2.contentType();
                        if (strContentType != null && !dVar.M() && !strContentType.startsWith("text/") && !s.matcher(strContentType).matches()) {
                            throw new E60.f("Unhandled content type. Must be text/*, application/xml, or application/*+xml", strContentType, dVar.s().toString());
                        }
                        if (strContentType != null && s.matcher(strContentType).matches() && !dVar.o) {
                            dVar.i(org.jsoup.parser.g.v());
                        }
                        c0023e2.k = F60.d.d(c0023e2.l);
                        if (httpURLConnectionZ.getContentLength() != 0 || dVar.method() == E60.a.c.HEAD) {
                            c0023e2.h = F60.d.c();
                        } else {
                            java.io.InputStream errorStream = httpURLConnectionZ.getErrorStream() != null ? httpURLConnectionZ.getErrorStream() : httpURLConnectionZ.getInputStream();
                            c0023e2.i = errorStream;
                            F60.f.m(errorStream);
                            if (c0023e2.D("Content-Encoding", v60.C1764z.z)) {
                                c0023e2.i = new java.util.zip.GZIPInputStream(c0023e2.i);
                            } else if (c0023e2.D("Content-Encoding", C20.f.p)) {
                                c0023e2.i = new java.util.zip.InflaterInputStream(c0023e2.i, new java.util.zip.Inflater(true));
                            }
                            c0023e2.i = G60.a.d(c0023e2.i, 32768, dVar.A()).c(jNanoTime, dVar.timeout());
                        }
                        dVar.s = false;
                        c0023e2.m = true;
                        return c0023e2;
                    }
                    g0(dVar);
                    if (!c0023e2.K("Location")) {
                    }
                    if (responseCode >= 200) {
                        throw new E60.b("HTTP error fetching URL", responseCode, dVar.s().toString());
                    }
                    throw new E60.b("HTTP error fetching URL", responseCode, dVar.s().toString());
                    strContentType = c0023e2.contentType();
                    if (strContentType != null) {
                        throw new E60.f("Unhandled content type. Must be text/*, application/xml, or application/*+xml", strContentType, dVar.s().toString());
                    }
                    if (strContentType != null) {
                        dVar.i(org.jsoup.parser.g.v());
                    }
                    c0023e2.k = F60.d.d(c0023e2.l);
                    if (httpURLConnectionZ.getContentLength() != 0) {
                        c0023e2.h = F60.d.c();
                    }
                    dVar.s = false;
                    c0023e2.m = true;
                    return c0023e2;
                } catch (java.io.IOException e2) {
                    e = e2;
                    c0023e3 = c0023e2;
                    if (c0023e3 != null) {
                        c0023e3.f0();
                    }
                    throw e;
                }
                httpURLConnectionZ.connect();
                if (httpURLConnectionZ.getDoOutput()) {
                }
                responseCode = httpURLConnectionZ.getResponseCode();
                c0023e2 = new F60.e.C0023e(httpURLConnectionZ, dVar, c0023e);
            } finally {
                dVar.s = false;
            }
            strH0 = null;
            long jNanoTime2 = java.lang.System.nanoTime();
            httpURLConnectionZ = Z(dVar);
        }

        public static void g0(E60.a.d dVar) throws java.io.IOException {
            boolean z;
            java.net.URL urlS = dVar.s();
            java.lang.StringBuilder sbB = G60.f.b();
            sbB.append(urlS.getProtocol());
            sbB.append("://");
            sbB.append(urlS.getAuthority());
            sbB.append(urlS.getPath());
            sbB.append("?");
            if (urlS.getQuery() != null) {
                sbB.append(urlS.getQuery());
                z = false;
            } else {
                z = true;
            }
            for (E60.a.b bVar : dVar.e()) {
                F60.f.e(bVar.e(), "InputStream data not supported in URL query string.");
                if (z) {
                    z = false;
                } else {
                    sbB.append('&');
                }
                java.lang.String strKey = bVar.key();
                java.lang.String str = F60.d.c;
                sbB.append(java.net.URLEncoder.encode(strKey, str));
                sbB.append('=');
                sbB.append(java.net.URLEncoder.encode(bVar.value(), str));
            }
            dVar.j(new java.net.URL(G60.f.q(sbB)));
            dVar.e().clear();
        }

        @javax.annotation.Nullable
        public static java.lang.String h0(E60.a.d dVar) {
            java.lang.String strV = dVar.v("Content-Type");
            if (strV != null) {
                if (strV.contains(F60.e.g) && !strV.contains("boundary")) {
                    java.lang.String strI = F60.d.i();
                    dVar.o("Content-Type", "multipart/form-data; boundary=" + strI);
                    return strI;
                }
            } else {
                if (F60.e.S(dVar)) {
                    java.lang.String strI2 = F60.d.i();
                    dVar.o("Content-Type", "multipart/form-data; boundary=" + strI2);
                    return strI2;
                }
                dVar.o("Content-Type", "application/x-www-form-urlencoded; charset=" + dVar.C());
            }
            return null;
        }

        public static void i0(E60.a.d dVar, java.io.OutputStream outputStream, @javax.annotation.Nullable java.lang.String str) throws java.io.IOException {
            java.util.Collection<E60.a.b> collectionE = dVar.e();
            java.io.BufferedWriter bufferedWriter = new java.io.BufferedWriter(new java.io.OutputStreamWriter(outputStream, java.nio.charset.Charset.forName(dVar.C())));
            if (str != null) {
                for (E60.a.b bVar : collectionE) {
                    bufferedWriter.write("--");
                    bufferedWriter.write(str);
                    bufferedWriter.write(L30.a.b);
                    bufferedWriter.write("Content-Disposition: form-data; name=\"");
                    bufferedWriter.write(F60.e.P(bVar.key()));
                    bufferedWriter.write(q20.g.g);
                    java.io.InputStream inputStream = bVar.inputStream();
                    if (inputStream != null) {
                        bufferedWriter.write("; filename=\"");
                        bufferedWriter.write(F60.e.P(bVar.value()));
                        bufferedWriter.write("\"\r\nContent-Type: ");
                        java.lang.String strContentType = bVar.contentType();
                        if (strContentType == null) {
                            strContentType = "application/octet-stream";
                        }
                        bufferedWriter.write(strContentType);
                        bufferedWriter.write("\r\n\r\n");
                        bufferedWriter.flush();
                        F60.d.a(inputStream, outputStream);
                        outputStream.flush();
                    } else {
                        bufferedWriter.write("\r\n\r\n");
                        bufferedWriter.write(bVar.value());
                    }
                    bufferedWriter.write(L30.a.b);
                }
                bufferedWriter.write("--");
                bufferedWriter.write(str);
                bufferedWriter.write("--");
            } else {
                java.lang.String strZ = dVar.z();
                if (strZ != null) {
                    bufferedWriter.write(strZ);
                } else {
                    boolean z = true;
                    for (E60.a.b bVar2 : collectionE) {
                        if (z) {
                            z = false;
                        } else {
                            bufferedWriter.append('&');
                        }
                        bufferedWriter.write(java.net.URLEncoder.encode(bVar2.key(), dVar.C()));
                        bufferedWriter.write(61);
                        bufferedWriter.write(java.net.URLEncoder.encode(bVar2.value(), dVar.C()));
                    }
                }
            }
            bufferedWriter.close();
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ boolean D(java.lang.String str, java.lang.String str2) {
            return super.D(str, str2);
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ java.util.Map G() {
            return super.G();
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ boolean H(java.lang.String str) {
            return super.H(str);
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ E60.a.InterfaceC0018a I(java.lang.String str) {
            return super.I(str);
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ boolean K(java.lang.String str) {
            return super.K(str);
        }

        @Override // E60.a.e
        public java.lang.String L() {
            return this.k;
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ E60.a.InterfaceC0018a N(java.lang.String str) {
            return super.N(str);
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ java.util.Map O() {
            return super.O();
        }

        @Override // E60.a.e
        public E60.a.e P() {
            d0();
            return this;
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ java.util.Map Q() {
            return super.Q();
        }

        @Override // E60.a.e
        public java.lang.String R() {
            return this.g;
        }

        @Override // E60.a.e
        public byte[] S() {
            d0();
            F60.f.m(this.h);
            return this.h.array();
        }

        @Override // E60.a.e
        /* renamed from: Y, reason: merged with bridge method [inline-methods] */
        public F60.e.C0023e w(java.lang.String str) {
            this.k = str;
            return this;
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ E60.a.InterfaceC0018a addHeader(java.lang.String str, java.lang.String str2) {
            return super.addHeader(str, str2);
        }

        @Override // E60.a.e
        public java.lang.String body() {
            d0();
            F60.f.m(this.h);
            java.lang.String str = this.k;
            java.lang.String string = (str == null ? F60.d.b : java.nio.charset.Charset.forName(str)).decode(this.h).toString();
            this.h.rewind();
            return string;
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ E60.a.InterfaceC0018a c(java.lang.String str, java.lang.String str2) {
            return super.c(str, str2);
        }

        @Override // E60.a.e
        public java.lang.String contentType() {
            return this.l;
        }

        public final void d0() {
            F60.f.g(this.m, "Request must be executed (with .execute(), .get(), or .post() before getting response body");
            if (this.i == null || this.h != null) {
                return;
            }
            F60.f.e(this.n, "Request has already been read (with .parse())");
            try {
                try {
                    this.h = F60.d.k(this.i, this.p.A());
                } catch (java.io.IOException e) {
                    throw new E60.e(e);
                }
            } finally {
                this.n = true;
                f0();
            }
        }

        public void e0(java.util.Map<java.lang.String, java.util.List<java.lang.String>> map) {
            for (java.util.Map.Entry<java.lang.String, java.util.List<java.lang.String>> entry : map.entrySet()) {
                java.lang.String key = entry.getKey();
                if (key != null) {
                    java.util.List<java.lang.String> value = entry.getValue();
                    if (key.equalsIgnoreCase("Set-Cookie")) {
                        for (java.lang.String str : value) {
                            if (str != null) {
                                org.jsoup.parser.j jVar = new org.jsoup.parser.j(str);
                                java.lang.String strTrim = jVar.d("=").trim();
                                java.lang.String strTrim2 = jVar.j(";").trim();
                                if (strTrim.length() > 0 && !this.d.containsKey(strTrim)) {
                                    c(strTrim, strTrim2);
                                }
                            }
                        }
                    }
                    java.util.Iterator<java.lang.String> it = value.iterator();
                    while (it.hasNext()) {
                        addHeader(key, it.next());
                    }
                }
            }
        }

        public final void f0() {
            java.io.InputStream inputStream = this.i;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (java.io.IOException unused) {
                } catch (java.lang.Throwable th) {
                    this.i = null;
                    throw th;
                }
                this.i = null;
            }
            java.net.HttpURLConnection httpURLConnection = this.j;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
                this.j = null;
            }
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ E60.a.InterfaceC0018a h(E60.a.c cVar) {
            return super.h(cVar);
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ E60.a.InterfaceC0018a j(java.net.URL url) {
            return super.j(url);
        }

        @Override // E60.a.e
        public H60.f m() throws java.io.IOException {
            F60.f.g(this.m, "Request must be executed (with .execute(), .get(), or .post() before parsing response");
            if (this.h != null) {
                this.i = new java.io.ByteArrayInputStream(this.h.array());
                this.n = false;
            }
            F60.f.e(this.n, "Input stream already read and parsed, cannot re-read.");
            H60.f fVarJ = F60.d.j(this.i, this.k, this.a.toExternalForm(), this.p.T());
            fVarJ.V2(new F60.e(this.p, this));
            this.k = fVarJ.g3().c().name();
            this.n = true;
            f0();
            return fVarJ;
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ E60.a.c method() {
            return super.method();
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ E60.a.InterfaceC0018a o(java.lang.String str, java.lang.String str2) {
            return super.o(str, str2);
        }

        @Override // E60.a.e
        public java.io.BufferedInputStream r() {
            F60.f.g(this.m, "Request must be executed (with .execute(), .get(), or .post() before getting response body");
            F60.f.e(this.n, "Request has already been read");
            this.n = true;
            return G60.a.d(this.i, 32768, this.p.A());
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ java.net.URL s() {
            return super.s();
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ java.lang.String t(java.lang.String str) {
            return super.t(str);
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ java.lang.String v(java.lang.String str) {
            return super.v(str);
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ java.util.List x(java.lang.String str) {
            return super.x(str);
        }

        @Override // E60.a.e
        public int y() {
            return this.f;
        }

        public C0023e(java.net.HttpURLConnection httpURLConnection, F60.e.d dVar, @javax.annotation.Nullable F60.e.C0023e c0023e) throws java.io.IOException {
            super();
            this.m = false;
            this.n = false;
            this.o = 0;
            this.j = httpURLConnection;
            this.p = dVar;
            this.b = E60.a.c.valueOf(httpURLConnection.getRequestMethod());
            this.a = httpURLConnection.getURL();
            this.f = httpURLConnection.getResponseCode();
            this.g = httpURLConnection.getResponseMessage();
            this.l = httpURLConnection.getContentType();
            java.util.LinkedHashMap<java.lang.String, java.util.List<java.lang.String>> linkedHashMapA0 = a0(httpURLConnection);
            e0(linkedHashMapA0);
            F60.c.d(dVar, this.a, linkedHashMapA0);
            if (c0023e != null) {
                for (java.util.Map.Entry entry : c0023e.G().entrySet()) {
                    if (!H((java.lang.String) entry.getKey())) {
                        c((java.lang.String) entry.getKey(), (java.lang.String) entry.getValue());
                    }
                }
                c0023e.f0();
                int i = c0023e.o + 1;
                this.o = i;
                if (i >= 20) {
                    throw new java.io.IOException(java.lang.String.format("Too many redirects occurred trying to load URL %s", c0023e.s()));
                }
            }
        }
    }

    public static class d extends F60.e.b<E60.a.d> implements E60.a.d {

        @javax.annotation.Nullable
        public java.net.Proxy f;
        public int g;
        public int h;
        public boolean i;
        public final java.util.Collection<E60.a.b> j;

        @javax.annotation.Nullable
        public java.lang.String k;
        public boolean l;
        public boolean m;
        public org.jsoup.parser.g n;
        public boolean o;
        public java.lang.String p;

        @javax.annotation.Nullable
        public javax.net.ssl.SSLSocketFactory q;
        public java.net.CookieManager r;
        public volatile boolean s;

        static {
            java.lang.System.setProperty("sun.net.http.allowRestrictedHeaders", "true");
        }

        public d() {
            super();
            this.k = null;
            this.l = false;
            this.m = false;
            this.o = false;
            this.p = F60.d.c;
            this.s = false;
            this.g = 30000;
            this.h = 2097152;
            this.i = true;
            this.j = new java.util.ArrayList();
            this.b = E60.a.c.GET;
            addHeader("Accept-Encoding", v60.C1764z.z);
            addHeader("User-Agent", F60.e.d);
            this.n = org.jsoup.parser.g.c();
            this.r = new java.net.CookieManager();
        }

        @Override // E60.a.d
        public int A() {
            return this.h;
        }

        @Override // E60.a.d
        public boolean B() {
            return this.l;
        }

        @Override // E60.a.d
        public java.lang.String C() {
            return this.p;
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ boolean D(java.lang.String str, java.lang.String str2) {
            return super.D(str, str2);
        }

        @Override // E60.a.d
        public javax.net.ssl.SSLSocketFactory E() {
            return this.q;
        }

        @Override // E60.a.d
        public java.net.Proxy F() {
            return this.f;
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ java.util.Map G() {
            return super.G();
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ boolean H(java.lang.String str) {
            return super.H(str);
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ E60.a.InterfaceC0018a I(java.lang.String str) {
            return super.I(str);
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ boolean K(java.lang.String str) {
            return super.K(str);
        }

        @Override // E60.a.d
        public boolean M() {
            return this.m;
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ E60.a.InterfaceC0018a N(java.lang.String str) {
            return super.N(str);
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ java.util.Map O() {
            return super.O();
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ java.util.Map Q() {
            return super.Q();
        }

        @Override // E60.a.d
        public org.jsoup.parser.g T() {
            return this.n;
        }

        @Override // E60.a.d
        public E60.a.d a(boolean z) {
            this.i = z;
            return this;
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ E60.a.InterfaceC0018a addHeader(java.lang.String str, java.lang.String str2) {
            return super.addHeader(str, str2);
        }

        @Override // E60.a.d
        public E60.a.d b(@javax.annotation.Nullable java.lang.String str) {
            this.k = str;
            return this;
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ E60.a.InterfaceC0018a c(java.lang.String str, java.lang.String str2) {
            return super.c(str, str2);
        }

        public java.net.CookieManager d0() {
            return this.r;
        }

        @Override // E60.a.d
        public java.util.Collection<E60.a.b> e() {
            return this.j;
        }

        @Override // E60.a.d
        /* renamed from: e0, reason: merged with bridge method [inline-methods] */
        public F60.e.d J(E60.a.b bVar) {
            F60.f.o(bVar, "keyval");
            this.j.add(bVar);
            return this;
        }

        @Override // E60.a.d
        public void f(javax.net.ssl.SSLSocketFactory sSLSocketFactory) {
            this.q = sSLSocketFactory;
        }

        @Override // E60.a.d
        /* renamed from: f0, reason: merged with bridge method [inline-methods] */
        public F60.e.d i(org.jsoup.parser.g gVar) {
            this.n = gVar;
            this.o = true;
            return this;
        }

        @Override // E60.a.d
        /* renamed from: g0, reason: merged with bridge method [inline-methods] */
        public F60.e.d p(java.lang.String str, int i) {
            this.f = new java.net.Proxy(java.net.Proxy.Type.HTTP, java.net.InetSocketAddress.createUnresolved(str, i));
            return this;
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ E60.a.InterfaceC0018a h(E60.a.c cVar) {
            return super.h(cVar);
        }

        @Override // E60.a.d
        /* renamed from: h0, reason: merged with bridge method [inline-methods] */
        public F60.e.d g(@javax.annotation.Nullable java.net.Proxy proxy) {
            this.f = proxy;
            return this;
        }

        @Override // E60.a.d
        /* renamed from: i0, reason: merged with bridge method [inline-methods] */
        public F60.e.d d(int i) {
            F60.f.g(i >= 0, "Timeout milliseconds must be 0 (infinite) or greater");
            this.g = i;
            return this;
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ E60.a.InterfaceC0018a j(java.net.URL url) {
            return super.j(url);
        }

        @Override // E60.a.d
        public E60.a.d k(int i) {
            F60.f.g(i >= 0, "maxSize must be 0 (unlimited) or larger");
            this.h = i;
            return this;
        }

        @Override // E60.a.d
        public E60.a.d l(boolean z) {
            this.l = z;
            return this;
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ E60.a.c method() {
            return super.method();
        }

        @Override // E60.a.d
        public E60.a.d n(java.lang.String str) {
            F60.f.o(str, "charset");
            if (!java.nio.charset.Charset.isSupported(str)) {
                throw new java.nio.charset.IllegalCharsetNameException(str);
            }
            this.p = str;
            return this;
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ E60.a.InterfaceC0018a o(java.lang.String str, java.lang.String str2) {
            return super.o(str, str2);
        }

        @Override // E60.a.d
        public E60.a.d q(boolean z) {
            this.m = z;
            return this;
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ java.net.URL s() {
            return super.s();
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ java.lang.String t(java.lang.String str) {
            return super.t(str);
        }

        @Override // E60.a.d
        public int timeout() {
            return this.g;
        }

        @Override // E60.a.d
        public boolean u() {
            return this.i;
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ java.lang.String v(java.lang.String str) {
            return super.v(str);
        }

        @Override // F60.e.b, E60.a.InterfaceC0018a
        public /* bridge */ /* synthetic */ java.util.List x(java.lang.String str) {
            return super.x(str);
        }

        @Override // E60.a.d
        public java.lang.String z() {
            return this.k;
        }

        public d(F60.e.d dVar) {
            super(dVar);
            this.k = null;
            this.l = false;
            this.m = false;
            this.o = false;
            this.p = F60.d.c;
            this.s = false;
            this.f = dVar.f;
            this.p = dVar.p;
            this.g = dVar.g;
            this.h = dVar.h;
            this.i = dVar.i;
            java.util.ArrayList arrayList = new java.util.ArrayList();
            this.j = arrayList;
            arrayList.addAll(dVar.e());
            this.k = dVar.k;
            this.l = dVar.l;
            this.m = dVar.m;
            this.n = dVar.n.g();
            this.o = dVar.o;
            this.q = dVar.q;
            this.r = dVar.r;
            this.s = false;
        }
    }
}
