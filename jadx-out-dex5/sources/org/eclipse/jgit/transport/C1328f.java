package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1328f {
    public static final java.util.Set<java.lang.String> i;
    public static final java.lang.String j = "HmacSHA1";
    public static final java.lang.String k = "x-amz-acl";
    public static final java.lang.String l = "x-amz-meta-";
    public final java.lang.String a;
    public final javax.crypto.spec.SecretKeySpec b;
    public final java.net.ProxySelector c;
    public final java.lang.String d;
    public final int e;
    public final org.eclipse.jgit.transport.j2 f;
    public final java.io.File g;
    public final java.lang.String h;

    /* renamed from: org.eclipse.jgit.transport.f$a */
    public class a extends v60.h0.e {
        public final /* synthetic */ java.lang.String i;
        public final /* synthetic */ java.lang.String j;
        public final /* synthetic */ java.security.MessageDigest k;
        public final /* synthetic */ e60.Y l;
        public final /* synthetic */ java.lang.String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(java.io.File file, java.lang.String str, java.lang.String str2, java.security.MessageDigest messageDigest, e60.Y y, java.lang.String str3) {
            super(file);
            this.i = str;
            this.j = str2;
            this.k = messageDigest;
            this.l = y;
            this.m = str3;
        }

        @Override // v60.h0, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            super.close();
            try {
                org.eclipse.jgit.transport.C1328f.this.p(this.i, this.j, this.k.digest(), this, this.l, this.m);
            } finally {
                b();
            }
        }
    }

    /* renamed from: org.eclipse.jgit.transport.f$b */
    public static final class b {
        public final java.lang.String a;
        public final long b;

        public b(java.lang.String str, long j) {
            this.a = str;
            this.b = j;
        }

        public long a() {
            return this.b;
        }

        public java.lang.String b() {
            return this.a;
        }
    }

    /* renamed from: org.eclipse.jgit.transport.f$c */
    public interface c {
        public static final java.lang.String a = "accesskey";
        public static final java.lang.String b = "secretkey";
        public static final java.lang.String c = "password";
        public static final java.lang.String d = "crypto.algorithm";
        public static final java.lang.String e = "crypto.version";
        public static final java.lang.String f = "acl";
        public static final java.lang.String g = "domain";
        public static final java.lang.String h = "httpclient.retry-max";
        public static final java.lang.String i = "tmpdir";
    }

    /* renamed from: org.eclipse.jgit.transport.f$d */
    public final class d extends org.xml.sax.helpers.DefaultHandler {
        public final java.util.List<org.eclipse.jgit.transport.C1328f.b> a = new java.util.ArrayList();
        public final java.lang.String b;
        public final java.lang.String c;
        public boolean d;
        public java.lang.StringBuilder e;
        public java.lang.String f;
        public java.time.Instant g;

        public d(java.lang.String str, java.lang.String str2) {
            this.b = str;
            this.c = str2;
        }

        /* JADX WARN: Finally extract failed */
        public void a() throws java.security.NoSuchAlgorithmException, org.xml.sax.SAXException, java.io.IOException, java.security.InvalidKeyException {
            java.util.TreeMap treeMap = new java.util.TreeMap();
            if (this.c.length() > 0) {
                treeMap.put("prefix", this.c);
            }
            if (!this.a.isEmpty()) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(this.c));
                sb.append(this.a.get(r2.size() - 1).b());
                treeMap.put("marker", sb.toString());
            }
            int i = 0;
            while (true) {
                org.eclipse.jgit.transport.C1328f c1328f = org.eclipse.jgit.transport.C1328f.this;
                if (i >= c1328f.e) {
                    throw c1328f.j("Listing", this.c);
                }
                java.net.HttpURLConnection httpURLConnectionM = c1328f.m("GET", this.b, "", treeMap);
                org.eclipse.jgit.transport.C1328f.this.a(httpURLConnectionM);
                int iG = v60.C1764z.g(httpURLConnectionM);
                if (iG == 200) {
                    this.d = false;
                    java.lang.Throwable th = null;
                    this.e = null;
                    this.f = null;
                    this.g = null;
                    try {
                        org.xml.sax.XMLReader xMLReaderCreateXMLReader = org.xml.sax.helpers.XMLReaderFactory.createXMLReader();
                        xMLReaderCreateXMLReader.setContentHandler(this);
                        try {
                            java.io.InputStream inputStream = httpURLConnectionM.getInputStream();
                            try {
                                xMLReaderCreateXMLReader.parse(new org.xml.sax.InputSource(inputStream));
                                if (inputStream != null) {
                                    inputStream.close();
                                    return;
                                }
                                return;
                            } catch (java.lang.Throwable th2) {
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th2;
                            }
                        } catch (java.lang.Throwable th3) {
                            if (0 == 0) {
                                throw th3;
                            }
                            if (null == th3) {
                                throw null;
                            }
                            try {
                                th.addSuppressed(th3);
                                throw null;
                            } catch (org.xml.sax.SAXException e) {
                                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Q3, this.c), e);
                            }
                            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Q3, this.c), e);
                        }
                    } catch (org.xml.sax.SAXException e2) {
                        throw new java.io.IOException(P50.a.d().j8, e2);
                    }
                }
                if (iG != 500) {
                    throw org.eclipse.jgit.transport.C1328f.this.e("Listing", this.c, httpURLConnectionM);
                }
                i++;
            }
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i, int i2) throws org.xml.sax.SAXException {
            java.lang.StringBuilder sb = this.e;
            if (sb != null) {
                sb.append(cArr, i, i2);
            }
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(java.lang.String str, java.lang.String str2, java.lang.String str3) throws org.xml.sax.SAXException {
            if ("Key".equals(str2)) {
                this.f = this.e.toString().substring(this.c.length());
            } else if ("IsTruncated".equals(str2)) {
                this.d = v60.e0.d("true", this.e.toString());
            } else if ("LastModified".equals(str2)) {
                this.g = java.time.Instant.parse(this.e.toString());
            } else if ("Contents".equals(str2)) {
                this.a.add(new org.eclipse.jgit.transport.C1328f.b(this.f, this.g.getEpochSecond()));
            }
            this.e = null;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void ignorableWhitespace(char[] cArr, int i, int i2) throws org.xml.sax.SAXException {
            java.lang.StringBuilder sb = this.e;
            if (sb != null) {
                sb.append(cArr, i, i2);
            }
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(java.lang.String str, java.lang.String str2, java.lang.String str3, org.xml.sax.Attributes attributes) throws org.xml.sax.SAXException {
            if ("Key".equals(str2) || "IsTruncated".equals(str2) || "LastModified".equals(str2)) {
                this.e = new java.lang.StringBuilder();
            }
            if ("Contents".equals(str2)) {
                this.f = null;
                this.g = null;
            }
        }
    }

    static {
        java.util.HashSet hashSet = new java.util.HashSet();
        i = hashSet;
        hashSet.add("content-type");
        hashSet.add("content-md5");
        hashSet.add("date");
    }

    public C1328f(java.util.Properties properties) {
        this.h = properties.getProperty("domain", "s3.amazonaws.com");
        java.lang.String property = properties.getProperty(org.eclipse.jgit.transport.C1328f.c.a);
        this.a = property;
        if (property == null) {
            throw new java.lang.IllegalArgumentException(P50.a.d().n7);
        }
        java.lang.String property2 = properties.getProperty(org.eclipse.jgit.transport.C1328f.c.b);
        if (property2 == null) {
            throw new java.lang.IllegalArgumentException(P50.a.d().w7);
        }
        this.b = new javax.crypto.spec.SecretKeySpec(e60.C0805v.d(property2), j);
        java.lang.String property3 = properties.getProperty(org.eclipse.jgit.transport.C1328f.c.f, "PRIVATE");
        if (v60.e0.d("PRIVATE", property3)) {
            this.d = "private";
        } else {
            if (!v60.e0.d(H60.g.f, property3) && !v60.e0.d("PUBLIC-READ", property3) && !v60.e0.d("PUBLIC_READ", property3)) {
                throw new java.lang.IllegalArgumentException("Invalid acl: " + property3);
            }
            this.d = "public-read";
        }
        try {
            this.f = org.eclipse.jgit.transport.j2.d(properties);
            this.e = java.lang.Integer.parseInt(properties.getProperty(org.eclipse.jgit.transport.C1328f.c.h, "3"));
            this.c = java.net.ProxySelector.getDefault();
            java.lang.String property4 = properties.getProperty(org.eclipse.jgit.transport.C1328f.c.i);
            this.g = (property4 == null || property4.length() <= 0) ? null : new java.io.File(property4);
        } catch (java.security.GeneralSecurityException e) {
            throw new java.lang.IllegalArgumentException(P50.a.d().F5, e);
        }
    }

    public static java.lang.String g() {
        java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss", java.util.Locale.US);
        simpleDateFormat.setTimeZone(java.util.TimeZone.getTimeZone("GMT"));
        return java.lang.String.valueOf(simpleDateFormat.format(new java.util.Date())) + org.eclipse.jgit.transport.M.c + "GMT";
    }

    public static boolean h(java.lang.String str) {
        java.lang.String strL = v60.e0.l(str);
        return i.contains(strL) || strL.startsWith("x-amz-");
    }

    public static java.security.MessageDigest k() {
        try {
            return java.security.MessageDigest.getInstance("MD5");
        } catch (java.security.NoSuchAlgorithmException e) {
            throw new java.lang.RuntimeException(P50.a.d().F6, e);
        }
    }

    public static java.util.Properties n(java.io.File file) throws java.io.IOException {
        java.util.Properties properties = new java.util.Properties();
        try {
            java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
            try {
                properties.load(fileInputStream);
                return properties;
            } finally {
                fileInputStream.close();
            }
        } finally {
        }
    }

    public static java.lang.String q(java.util.Map<java.lang.String, java.lang.String> map, java.lang.String str) {
        java.lang.String strRemove = map.remove(str);
        return strRemove != null ? strRemove : "";
    }

    public static java.lang.String r(java.util.List<java.lang.String> list) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (java.lang.String str : list) {
            if (sb.length() > 0) {
                sb.append(v40.C1658g.c);
            }
            sb.append(str.replaceAll(b60.C0535b.h, "").trim());
        }
        return sb.toString();
    }

    public void a(java.net.HttpURLConnection httpURLConnection) throws java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.io.IOException {
        java.util.Map<java.lang.String, java.util.List<java.lang.String>> requestProperties = httpURLConnection.getRequestProperties();
        java.util.TreeMap treeMap = new java.util.TreeMap();
        for (java.util.Map.Entry<java.lang.String, java.util.List<java.lang.String>> entry : requestProperties.entrySet()) {
            java.lang.String key = entry.getKey();
            if (h(key)) {
                treeMap.put(v60.e0.l(key), r(entry.getValue()));
            }
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(httpURLConnection.getRequestMethod());
        sb.append('\n');
        sb.append(q(treeMap, "content-md5"));
        sb.append('\n');
        sb.append(q(treeMap, "content-type"));
        sb.append('\n');
        sb.append(q(treeMap, "date"));
        sb.append('\n');
        for (java.util.Map.Entry entry2 : treeMap.entrySet()) {
            sb.append((java.lang.String) entry2.getKey());
            sb.append(f40.C0860a.d);
            sb.append((java.lang.String) entry2.getValue());
            sb.append('\n');
        }
        java.lang.String host = httpURLConnection.getURL().getHost();
        sb.append('/');
        sb.append(host.substring(0, (host.length() - this.h.length()) - 1));
        sb.append(httpURLConnection.getURL().getPath());
        try {
            javax.crypto.Mac mac = javax.crypto.Mac.getInstance(j);
            mac.init(this.b);
            httpURLConnection.setRequestProperty("Authorization", "AWS " + this.a + ":" + v60.C1740a.e(mac.doFinal(sb.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8))));
        } catch (java.security.InvalidKeyException e) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().X5, e.getMessage()));
        } catch (java.security.NoSuchAlgorithmException e2) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().N7, j, e2.getMessage()));
        }
    }

    public java.io.OutputStream b(java.lang.String str, java.lang.String str2, e60.Y y, java.lang.String str3) throws java.io.IOException {
        java.security.MessageDigest messageDigestK = k();
        return this.f.b(new java.security.DigestOutputStream(new org.eclipse.jgit.transport.C1328f.a(this.g, str, str2, messageDigestK, y, str3), messageDigestK));
    }

    public java.io.InputStream c(java.net.URLConnection uRLConnection) throws java.io.IOException {
        return this.f.a(uRLConnection.getInputStream());
    }

    public void d(java.lang.String str, java.lang.String str2) throws java.security.NoSuchAlgorithmException, java.io.IOException, java.security.InvalidKeyException {
        for (int i2 = 0; i2 < this.e; i2++) {
            java.net.HttpURLConnection httpURLConnectionL = l(V30.b.h, str, str2);
            a(httpURLConnectionL);
            int iG = v60.C1764z.g(httpURLConnectionL);
            if (iG == 204) {
                return;
            }
            if (iG != 500) {
                throw e(P50.a.d().Ba, str2, httpURLConnectionL);
            }
        }
        throw j(P50.a.d().Ba, str2);
    }

    public java.io.IOException e(java.lang.String str, java.lang.String str2, java.net.HttpURLConnection httpURLConnection) throws java.io.IOException {
        java.io.IOException iOException = new java.io.IOException(java.text.MessageFormat.format(P50.a.d().i, str, str2, java.lang.Integer.valueOf(v60.C1764z.g(httpURLConnection)), httpURLConnection.getResponseMessage()));
        if (httpURLConnection.getErrorStream() == null) {
            return iOException;
        }
        java.lang.Throwable th = null;
        try {
            java.io.InputStream errorStream = httpURLConnection.getErrorStream();
            try {
                java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
                byte[] bArr = new byte[2048];
                while (true) {
                    int i2 = errorStream.read(bArr);
                    if (i2 < 0) {
                        break;
                    }
                    if (i2 > 0) {
                        byteArrayOutputStream.write(bArr, 0, i2);
                    }
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                if (byteArray.length > 0) {
                    iOException.initCause(new java.io.IOException(b60.C0535b.h + new java.lang.String(byteArray, java.nio.charset.StandardCharsets.UTF_8)));
                }
                errorStream.close();
                return iOException;
            } catch (java.lang.Throwable th2) {
                if (errorStream != null) {
                    errorStream.close();
                }
                throw th2;
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null == th3) {
                throw null;
            }
            th.addSuppressed(th3);
            throw null;
        }
    }

    public java.net.URLConnection f(java.lang.String str, java.lang.String str2) throws java.security.NoSuchAlgorithmException, java.io.IOException, java.security.InvalidKeyException {
        for (int i2 = 0; i2 < this.e; i2++) {
            java.net.HttpURLConnection httpURLConnectionL = l("GET", str, str2);
            a(httpURLConnectionL);
            int iG = v60.C1764z.g(httpURLConnectionL);
            if (iG == 200) {
                this.f.g(httpURLConnectionL, l);
                return httpURLConnectionL;
            }
            if (iG == 404) {
                throw new java.io.FileNotFoundException(str2);
            }
            if (iG != 500) {
                throw e(P50.a.d().Ca, str2, httpURLConnectionL);
            }
        }
        throw j(P50.a.d().Ca, str2);
    }

    public java.util.List<java.lang.String> i(java.lang.String str, java.lang.String str2) throws java.security.NoSuchAlgorithmException, org.xml.sax.SAXException, java.io.IOException, java.security.InvalidKeyException {
        if (str2.length() > 0 && !str2.endsWith(K50.c.r)) {
            str2 = str2 + K50.c.r;
        }
        org.eclipse.jgit.transport.C1328f.d dVar = new org.eclipse.jgit.transport.C1328f.d(str, str2);
        do {
            dVar.a();
        } while (dVar.d);
        return (java.util.List) dVar.a.stream().sorted(java.util.Comparator.comparingLong(new java.util.function.ToLongFunction() { // from class: org.eclipse.jgit.transport.d
            @Override // java.util.function.ToLongFunction
            public final long applyAsLong(java.lang.Object obj) {
                return ((org.eclipse.jgit.transport.C1328f.b) obj).a();
            }
        }).reversed()).map(new java.util.function.Function() { // from class: org.eclipse.jgit.transport.e
            @Override // java.util.function.Function
            public final java.lang.Object apply(java.lang.Object obj) {
                return ((org.eclipse.jgit.transport.C1328f.b) obj).b();
            }
        }).collect(java.util.stream.Collectors.toList());
    }

    public java.io.IOException j(java.lang.String str, java.lang.String str2) {
        return new java.io.IOException(java.text.MessageFormat.format(P50.a.d().j, str, str2, java.lang.Integer.valueOf(this.e)));
    }

    public final java.net.HttpURLConnection l(java.lang.String str, java.lang.String str2, java.lang.String str3) throws java.io.IOException {
        return m(str, str2, str3, java.util.Collections.emptyMap());
    }

    public java.net.HttpURLConnection m(java.lang.String str, java.lang.String str2, java.lang.String str3, java.util.Map<java.lang.String, java.lang.String> map) throws java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("http://");
        sb.append(str2);
        sb.append('.');
        sb.append(this.h);
        sb.append('/');
        if (str3.length() > 0) {
            v60.C1764z.c(sb, str3);
        }
        if (!map.isEmpty()) {
            sb.append('?');
            java.util.Iterator<java.util.Map.Entry<java.lang.String, java.lang.String>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                java.util.Map.Entry<java.lang.String, java.lang.String> next = it.next();
                sb.append(next.getKey());
                sb.append('=');
                v60.C1764z.c(sb, next.getValue());
                if (it.hasNext()) {
                    sb.append('&');
                }
            }
        }
        java.net.URL url = new java.net.URL(sb.toString());
        java.net.HttpURLConnection httpURLConnection = (java.net.HttpURLConnection) url.openConnection(v60.C1764z.f(this.c, url));
        httpURLConnection.setRequestMethod(str);
        httpURLConnection.setRequestProperty("User-Agent", "jgit/1.0");
        httpURLConnection.setRequestProperty("Date", g());
        return httpURLConnection;
    }

    public void o(java.lang.String str, java.lang.String str2, byte[] bArr) throws java.security.NoSuchAlgorithmException, java.io.IOException, java.security.InvalidKeyException {
        java.lang.Throwable th = null;
        if (this.f == org.eclipse.jgit.transport.j2.s) {
            java.lang.String strE = v60.C1740a.e(k().digest(bArr));
            java.lang.String strValueOf = java.lang.String.valueOf(bArr.length);
            for (int i2 = 0; i2 < this.e; i2++) {
                java.net.HttpURLConnection httpURLConnectionL = l("PUT", str, str2);
                httpURLConnectionL.setRequestProperty("Content-Length", strValueOf);
                httpURLConnectionL.setRequestProperty(P30.p.o, strE);
                httpURLConnectionL.setRequestProperty(k, this.d);
                a(httpURLConnectionL);
                httpURLConnectionL.setDoOutput(true);
                httpURLConnectionL.setFixedLengthStreamingMode(bArr.length);
                try {
                    java.io.OutputStream outputStream = httpURLConnectionL.getOutputStream();
                    try {
                        outputStream.write(bArr);
                        outputStream.close();
                        int iG = v60.C1764z.g(httpURLConnectionL);
                        if (iG == 200) {
                            return;
                        }
                        if (iG != 500) {
                            throw e(P50.a.d().Da, str2, httpURLConnectionL);
                        }
                    } catch (java.lang.Throwable th2) {
                        th = th2;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        throw th;
                    }
                } finally {
                }
            }
            throw j(P50.a.d().Da, str2);
        }
        try {
            java.io.OutputStream outputStreamB = b(str, str2, null, null);
            try {
                outputStreamB.write(bArr);
                outputStreamB.close();
            } catch (java.lang.Throwable th3) {
                if (outputStreamB != null) {
                    outputStreamB.close();
                }
                throw th3;
            }
        } finally {
        }
    }

    public void p(java.lang.String str, java.lang.String str2, byte[] bArr, v60.h0 h0Var, e60.Y y, java.lang.String str3) throws java.security.NoSuchAlgorithmException, java.io.IOException, java.security.InvalidKeyException {
        if (y == null) {
            y = e60.J.b;
        }
        if (str3 == null) {
            str3 = java.text.MessageFormat.format(P50.a.d().f9, str2);
        }
        java.lang.String strE = v60.C1740a.e(bArr);
        long jF = h0Var.f();
        for (int i2 = 0; i2 < this.e; i2++) {
            java.net.HttpURLConnection httpURLConnectionL = l("PUT", str, str2);
            httpURLConnectionL.setFixedLengthStreamingMode(jF);
            httpURLConnectionL.setRequestProperty(P30.p.o, strE);
            httpURLConnectionL.setRequestProperty(k, this.d);
            this.f.e(httpURLConnectionL, l);
            a(httpURLConnectionL);
            httpURLConnectionL.setDoOutput(true);
            y.b(str3, (int) (jF / e60.r.e));
            java.lang.Throwable th = null;
            try {
                java.io.OutputStream outputStream = httpURLConnectionL.getOutputStream();
                try {
                    h0Var.B(outputStream, y);
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    y.c();
                    int iG = v60.C1764z.g(httpURLConnectionL);
                    if (iG == 200) {
                        return;
                    }
                    if (iG != 500) {
                        throw e(P50.a.d().Da, str2, httpURLConnectionL);
                    }
                } catch (java.lang.Throwable th2) {
                    th = th2;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    throw th;
                }
            } finally {
            }
        }
        throw j(P50.a.d().Da, str2);
    }
}
