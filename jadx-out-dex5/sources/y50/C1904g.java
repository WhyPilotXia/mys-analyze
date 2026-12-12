package y50;

/* renamed from: y50.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1904g extends java.net.HttpURLConnection {
    public static final java.lang.String q = "g";
    public static final java.lang.String r = "Content-Length";
    public final org.chromium.net.AbstractC1305s a;
    public final y50.l b;
    public org.chromium.net.D0 c;
    public final java.util.List<android.util.Pair<java.lang.String, java.lang.String>> d;
    public boolean e;
    public int f;
    public boolean g;
    public int h;
    public final y50.C1906i i;
    public y50.j j;
    public org.chromium.net.E0 k;
    public java.io.IOException l;
    public boolean m;
    public boolean n;
    public java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> o;
    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> p;

    /* renamed from: y50.g$a */
    public class a extends org.chromium.net.D0.b {
        public a() {
        }

        public final void a(java.io.IOException exception) {
            y50.C1904g.this.l = exception;
            if (y50.C1904g.this.i != null) {
                y50.C1904g.this.i.c(exception);
            }
            if (y50.C1904g.this.j != null) {
                y50.C1904g.this.j.f(exception);
            }
            y50.C1904g.this.n = true;
            y50.C1904g.this.b.quit();
        }

        @Override // org.chromium.net.D0.b
        public void onCanceled(org.chromium.net.D0 request, org.chromium.net.E0 info) {
            i50.C1030i c1030iA = i50.C1030i.a("CronetHttpURLConnection.CronetUrlRequestCallback#onCanceled");
            try {
                y50.C1904g.this.k = info;
                a(new java.io.IOException("disconnect() called"));
                if (c1030iA != null) {
                    c1030iA.close();
                }
            } catch (java.lang.Throwable th) {
                if (c1030iA != null) {
                    try {
                        c1030iA.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // org.chromium.net.D0.b
        public void onFailed(org.chromium.net.D0 request, org.chromium.net.E0 info, org.chromium.net.AbstractC1306t exception) {
            i50.C1030i c1030iA = i50.C1030i.a("CronetHttpURLConnection.CronetUrlRequestCallback#onFailed");
            try {
                if (exception == null) {
                    throw new java.lang.IllegalStateException("Exception cannot be null in onFailed.");
                }
                y50.C1904g.this.k = info;
                a(exception);
                if (c1030iA != null) {
                    c1030iA.close();
                }
            } catch (java.lang.Throwable th) {
                if (c1030iA != null) {
                    try {
                        c1030iA.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // org.chromium.net.D0.b
        public void onReadCompleted(org.chromium.net.D0 request, org.chromium.net.E0 info, java.nio.ByteBuffer byteBuffer) {
            i50.C1030i c1030iA = i50.C1030i.a("CronetHttpURLConnection.CronetUrlRequestCallback#onReadCompleted");
            try {
                y50.C1904g.this.k = info;
                y50.C1904g.this.b.quit();
                if (c1030iA != null) {
                    c1030iA.close();
                }
            } catch (java.lang.Throwable th) {
                if (c1030iA != null) {
                    try {
                        c1030iA.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // org.chromium.net.D0.b
        public void onRedirectReceived(org.chromium.net.D0 request, org.chromium.net.E0 info, java.lang.String newLocationUrl) {
            i50.C1030i c1030iA = i50.C1030i.a("CronetHttpURLConnection.CronetUrlRequestCallback#onRedirectReceived");
            try {
                y50.C1904g.this.m = true;
                try {
                    java.net.URL url = new java.net.URL(newLocationUrl);
                    boolean zEquals = url.getProtocol().equals(((java.net.HttpURLConnection) y50.C1904g.this).url.getProtocol());
                    if (((java.net.HttpURLConnection) y50.C1904g.this).instanceFollowRedirects) {
                        ((java.net.HttpURLConnection) y50.C1904g.this).url = url;
                    }
                    if (((java.net.HttpURLConnection) y50.C1904g.this).instanceFollowRedirects && zEquals) {
                        y50.C1904g.this.c.b();
                        if (c1030iA != null) {
                            c1030iA.close();
                            return;
                        }
                        return;
                    }
                } catch (java.net.MalformedURLException unused) {
                }
                y50.C1904g.this.k = info;
                y50.C1904g.this.c.a();
                a(null);
                if (c1030iA != null) {
                    c1030iA.close();
                }
            } catch (java.lang.Throwable th) {
                if (c1030iA != null) {
                    try {
                        c1030iA.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // org.chromium.net.D0.b
        public void onResponseStarted(org.chromium.net.D0 request, org.chromium.net.E0 info) {
            i50.C1030i c1030iA = i50.C1030i.a("CronetHttpURLConnection.CronetUrlRequestCallback#onResponseStarted");
            try {
                y50.C1904g.this.k = info;
                y50.C1904g.this.n = true;
                y50.C1904g.this.b.quit();
                if (c1030iA != null) {
                    c1030iA.close();
                }
            } catch (java.lang.Throwable th) {
                if (c1030iA != null) {
                    try {
                        c1030iA.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // org.chromium.net.D0.b
        public void onSucceeded(org.chromium.net.D0 request, org.chromium.net.E0 info) {
            i50.C1030i c1030iA = i50.C1030i.a("CronetHttpURLConnection.CronetUrlRequestCallback#onSucceeded");
            try {
                y50.C1904g.this.k = info;
                a(null);
                if (c1030iA != null) {
                    c1030iA.close();
                }
            } catch (java.lang.Throwable th) {
                if (c1030iA != null) {
                    try {
                        c1030iA.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    public C1904g(java.net.URL url, org.chromium.net.AbstractC1305s cronetEngine) {
        super(url);
        i50.C1030i c1030iA = i50.C1030i.a("CronetHttpURLConnection#CronetHttpURLConnection");
        try {
            this.a = cronetEngine;
            this.b = new y50.l();
            this.i = new y50.C1906i(this);
            this.d = new java.util.ArrayList();
            if (c1030iA != null) {
                c1030iA.close();
            }
        } catch (java.lang.Throwable th) {
            if (c1030iA != null) {
                try {
                    c1030iA.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final void A() throws java.io.IOException {
        if (((java.net.HttpURLConnection) this).connected) {
            return;
        }
        y50.j jVar = this.j;
        if (jVar == null || jVar.d()) {
            i50.C1030i c1030iA = i50.C1030i.a("CronetHttpURLConnection#startRequest");
            try {
                org.chromium.net.A.a aVar = (org.chromium.net.A.a) this.a.o(getURL().toString(), new y50.C1904g.a(), this.b);
                if (((java.net.HttpURLConnection) this).doOutput) {
                    if (((java.net.HttpURLConnection) this).method.equals("GET")) {
                        ((java.net.HttpURLConnection) this).method = "POST";
                    }
                    y50.j jVar2 = this.j;
                    if (jVar2 != null) {
                        aVar.m(jVar2.e(), this.b);
                        if (getRequestProperty("Content-Length") == null && !w()) {
                            addRequestProperty("Content-Length", java.lang.Long.toString(this.j.e().getLength()));
                        }
                    } else if (getRequestProperty("Content-Length") == null) {
                        addRequestProperty("Content-Length", "0");
                    }
                    if (getRequestProperty("Content-Type") == null) {
                        addRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                    }
                }
                for (android.util.Pair<java.lang.String, java.lang.String> pair : this.d) {
                    aVar.a((java.lang.String) pair.first, (java.lang.String) pair.second);
                }
                if (!getUseCaches()) {
                    aVar.f();
                }
                aVar.g(((java.net.HttpURLConnection) this).method);
                if (n()) {
                    aVar.k(this.f);
                }
                if (o()) {
                    aVar.l(this.h);
                }
                org.chromium.net.A aE = aVar.e();
                this.c = aE;
                aE.f();
                ((java.net.HttpURLConnection) this).connected = true;
                if (c1030iA != null) {
                    c1030iA.close();
                }
            } catch (java.lang.Throwable th) {
                if (c1030iA != null) {
                    try {
                        c1030iA.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    @Override // java.net.URLConnection
    public final void addRequestProperty(java.lang.String key, java.lang.String value) {
        x(key, value, false);
    }

    @Override // java.net.URLConnection
    public void connect() throws java.io.IOException {
        getOutputStream();
        A();
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        if (((java.net.HttpURLConnection) this).connected) {
            this.c.a();
        }
    }

    @Override // java.net.HttpURLConnection
    public java.io.InputStream getErrorStream() {
        try {
            u();
            if (this.k.c() >= 400) {
                return this.i;
            }
            return null;
        } catch (java.io.IOException unused) {
            return null;
        }
    }

    @Override // java.net.URLConnection
    public final java.lang.String getHeaderField(java.lang.String fieldName) {
        try {
            u();
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> mapQ = q();
            if (!mapQ.containsKey(fieldName)) {
                return null;
            }
            return mapQ.get(fieldName).get(r4.size() - 1);
        } catch (java.io.IOException unused) {
            return null;
        }
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final java.lang.String getHeaderFieldKey(int pos) {
        java.util.Map.Entry<java.lang.String, java.lang.String> entryS = s(pos);
        if (entryS == null) {
            return null;
        }
        return entryS.getKey();
    }

    @Override // java.net.URLConnection
    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> getHeaderFields() {
        try {
            u();
            return q();
        } catch (java.io.IOException unused) {
            return java.util.Collections.emptyMap();
        }
    }

    @Override // java.net.URLConnection
    public java.io.InputStream getInputStream() throws java.io.IOException {
        u();
        if (!((java.net.HttpURLConnection) this).instanceFollowRedirects && this.m) {
            throw new java.io.IOException("Cannot read response body of a redirect.");
        }
        if (this.k.c() < 400) {
            return this.i;
        }
        throw new java.io.FileNotFoundException(((java.net.HttpURLConnection) this).url.toString());
    }

    @Override // java.net.URLConnection
    public java.io.OutputStream getOutputStream() throws java.io.IOException {
        if (this.j == null && ((java.net.HttpURLConnection) this).doOutput) {
            if (((java.net.HttpURLConnection) this).connected) {
                throw new java.net.ProtocolException("Cannot write to OutputStream after receiving response.");
            }
            if (w()) {
                this.j = new y50.C1901d(this, ((java.net.HttpURLConnection) this).chunkLength, this.b);
                A();
            } else {
                long jV = v();
                if (jV != -1) {
                    this.j = new y50.C1903f(this, jV, this.b);
                    A();
                } else {
                    java.lang.String str = q;
                    if (android.util.Log.isLoggable(str, 3)) {
                        android.util.Log.d(str, "Outputstream is being buffered in memory.");
                    }
                    java.lang.String requestProperty = getRequestProperty("Content-Length");
                    if (requestProperty == null) {
                        this.j = new y50.C1899b(this);
                    } else {
                        this.j = new y50.C1899b(this, java.lang.Long.parseLong(requestProperty));
                    }
                }
            }
        }
        return this.j;
    }

    @Override // java.net.URLConnection
    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> getRequestProperties() {
        if (((java.net.HttpURLConnection) this).connected) {
            throw new java.lang.IllegalStateException("Cannot access request headers after connection is set.");
        }
        java.util.TreeMap treeMap = new java.util.TreeMap(java.lang.String.CASE_INSENSITIVE_ORDER);
        for (android.util.Pair<java.lang.String, java.lang.String> pair : this.d) {
            if (treeMap.containsKey(pair.first)) {
                throw new java.lang.IllegalStateException("Should not have multiple values.");
            }
            java.util.ArrayList arrayList = new java.util.ArrayList();
            arrayList.add((java.lang.String) pair.second);
            treeMap.put((java.lang.String) pair.first, java.util.Collections.unmodifiableList(arrayList));
        }
        return java.util.Collections.unmodifiableMap(treeMap);
    }

    @Override // java.net.URLConnection
    public java.lang.String getRequestProperty(java.lang.String key) {
        int iP = p(key);
        if (iP >= 0) {
            return (java.lang.String) this.d.get(iP).second;
        }
        return null;
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() throws java.io.IOException {
        u();
        return this.k.c();
    }

    @Override // java.net.HttpURLConnection
    public java.lang.String getResponseMessage() throws java.io.IOException {
        u();
        return this.k.d();
    }

    public final void m() throws java.io.IOException {
        if (!this.n) {
            throw new java.lang.IllegalStateException("No response.");
        }
        java.io.IOException iOException = this.l;
        if (iOException != null) {
            throw iOException;
        }
        if (this.k == null) {
            throw new java.lang.NullPointerException("Response info is null when there is no exception.");
        }
    }

    public final boolean n() {
        if (this.e) {
            return true;
        }
        int threadStatsTag = android.net.TrafficStats.getThreadStatsTag();
        if (threadStatsTag != -1) {
            this.f = threadStatsTag;
            this.e = true;
        }
        return this.e;
    }

    public final boolean o() {
        if (this.g) {
            return true;
        }
        int threadStatsUid = android.net.TrafficStats.getThreadStatsUid();
        if (threadStatsUid != -1) {
            this.h = threadStatsUid;
            this.g = true;
        }
        return this.g;
    }

    public final int p(java.lang.String key) {
        for (int i = 0; i < this.d.size(); i++) {
            if (((java.lang.String) this.d.get(i).first).equalsIgnoreCase(key)) {
                return i;
            }
        }
        return -1;
    }

    public final java.util.Map<java.lang.String, java.util.List<java.lang.String>> q() {
        java.util.Map<java.lang.String, java.util.List<java.lang.String>> map = this.p;
        if (map != null) {
            return map;
        }
        java.util.TreeMap treeMap = new java.util.TreeMap(java.lang.String.CASE_INSENSITIVE_ORDER);
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : r()) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            if (treeMap.containsKey(entry.getKey())) {
                arrayList.addAll((java.util.Collection) treeMap.get(entry.getKey()));
            }
            arrayList.add(entry.getValue());
            treeMap.put(entry.getKey(), java.util.Collections.unmodifiableList(arrayList));
        }
        java.util.Map<java.lang.String, java.util.List<java.lang.String>> mapUnmodifiableMap = java.util.Collections.unmodifiableMap(treeMap);
        this.p = mapUnmodifiableMap;
        return mapUnmodifiableMap;
    }

    public final java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> r() {
        java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> list = this.o;
        if (list != null) {
            return list;
        }
        this.o = new java.util.ArrayList();
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : this.k.b()) {
            if (!entry.getKey().equalsIgnoreCase("Content-Encoding")) {
                this.o.add(new java.util.AbstractMap.SimpleImmutableEntry(entry));
            }
        }
        java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> listUnmodifiableList = java.util.Collections.unmodifiableList(this.o);
        this.o = listUnmodifiableList;
        return listUnmodifiableList;
    }

    public final java.util.Map.Entry<java.lang.String, java.lang.String> s(int pos) {
        try {
            u();
            java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> listR = r();
            if (pos >= listR.size()) {
                return null;
            }
            return listR.get(pos);
        } catch (java.io.IOException unused) {
            return null;
        }
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int timeout) {
        android.util.Log.d(q, "setConnectTimeout is not supported by CronetHttpURLConnection");
    }

    @Override // java.net.URLConnection
    public final void setRequestProperty(java.lang.String key, java.lang.String value) {
        x(key, value, true);
    }

    public void t(java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        i50.C1030i c1030iA = i50.C1030i.a("CronetHttpURLConnection#getMoreData");
        try {
            this.c.e(byteBuffer);
            this.b.e(getReadTimeout());
            if (c1030iA != null) {
                c1030iA.close();
            }
        } catch (java.lang.Throwable th) {
            if (c1030iA != null) {
                try {
                    c1030iA.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final void u() throws java.io.IOException {
        i50.C1030i c1030iA = i50.C1030i.a("CronetHttpURLConnection#getResponse");
        try {
            y50.j jVar = this.j;
            if (jVar != null) {
                jVar.c();
                this.j.close();
            }
            if (!this.n) {
                A();
                this.b.d();
            }
            m();
            if (c1030iA != null) {
                c1030iA.close();
            }
        } catch (java.lang.Throwable th) {
            if (c1030iA != null) {
                try {
                    c1030iA.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return false;
    }

    public final long v() {
        long j = ((java.net.HttpURLConnection) this).fixedContentLength;
        long j2 = ((java.net.HttpURLConnection) this).fixedContentLengthLong;
        return j2 != -1 ? j2 : j;
    }

    public final boolean w() {
        return ((java.net.HttpURLConnection) this).chunkLength > 0;
    }

    public final void x(java.lang.String key, java.lang.String value, boolean overwrite) {
        if (((java.net.HttpURLConnection) this).connected) {
            throw new java.lang.IllegalStateException("Cannot modify request property after connection is made.");
        }
        int iP = p(key);
        if (iP >= 0) {
            if (!overwrite) {
                throw new java.lang.UnsupportedOperationException("Cannot add multiple headers of the same key, " + key + ". crbug.com/432719.");
            }
            this.d.remove(iP);
        }
        this.d.add(android.util.Pair.create(key, value));
    }

    public void y(int tag) {
        if (((java.net.HttpURLConnection) this).connected) {
            throw new java.lang.IllegalStateException("Cannot modify traffic stats tag after connection is made.");
        }
        this.e = true;
        this.f = tag;
    }

    public void z(int uid) {
        if (((java.net.HttpURLConnection) this).connected) {
            throw new java.lang.IllegalStateException("Cannot modify traffic stats UID after connection is made.");
        }
        this.g = true;
        this.h = uid;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final java.lang.String getHeaderField(int pos) {
        java.util.Map.Entry<java.lang.String, java.lang.String> entryS = s(pos);
        if (entryS == null) {
            return null;
        }
        return entryS.getValue();
    }
}
