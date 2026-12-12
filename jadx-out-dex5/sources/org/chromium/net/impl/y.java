package org.chromium.net.impl;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class y extends org.chromium.net.E0 {
    public final java.util.List<java.lang.String> a;
    public final int b;
    public final java.lang.String c;
    public final boolean d;
    public final java.lang.String e;
    public final java.lang.String f;
    public final java.util.concurrent.atomic.AtomicLong g;
    public final org.chromium.net.impl.y.a h;

    public static final class a extends org.chromium.net.E0.a {
        public final java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> a;
        public java.util.Map<java.lang.String, java.util.List<java.lang.String>> b;

        public a(java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> allHeadersList) {
            this.a = allHeadersList;
        }

        @Override // org.chromium.net.E0.a
        public java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> a() {
            return this.a;
        }

        @Override // org.chromium.net.E0.a
        public java.util.Map<java.lang.String, java.util.List<java.lang.String>> b() {
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> map = this.b;
            if (map != null) {
                return map;
            }
            java.util.TreeMap treeMap = new java.util.TreeMap(java.lang.String.CASE_INSENSITIVE_ORDER);
            for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : this.a) {
                java.util.ArrayList arrayList = new java.util.ArrayList();
                if (treeMap.containsKey(entry.getKey())) {
                    arrayList.addAll((java.util.Collection) treeMap.get(entry.getKey()));
                }
                arrayList.add(entry.getValue());
                treeMap.put(entry.getKey(), java.util.Collections.unmodifiableList(arrayList));
            }
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> mapUnmodifiableMap = java.util.Collections.unmodifiableMap(treeMap);
            this.b = mapUnmodifiableMap;
            return mapUnmodifiableMap;
        }
    }

    public y(java.util.List<java.lang.String> urlChain, int httpStatusCode, java.lang.String httpStatusText, java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> allHeadersList, boolean wasCached, java.lang.String negotiatedProtocol, java.lang.String proxyServer, long receivedByteCount) {
        this.a = java.util.Collections.unmodifiableList(urlChain);
        this.b = httpStatusCode;
        this.c = httpStatusText;
        this.h = new org.chromium.net.impl.y.a(java.util.Collections.unmodifiableList(allHeadersList));
        this.d = wasCached;
        this.e = negotiatedProtocol;
        this.f = proxyServer;
        this.g = new java.util.concurrent.atomic.AtomicLong(receivedByteCount);
    }

    @Override // org.chromium.net.E0
    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> a() {
        return this.h.b();
    }

    @Override // org.chromium.net.E0
    public java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> b() {
        return this.h.a();
    }

    @Override // org.chromium.net.E0
    public int c() {
        return this.b;
    }

    @Override // org.chromium.net.E0
    public java.lang.String d() {
        return this.c;
    }

    @Override // org.chromium.net.E0
    public java.lang.String e() {
        return this.e;
    }

    @Override // org.chromium.net.E0
    public java.lang.String f() {
        return this.f;
    }

    @Override // org.chromium.net.E0
    public long g() {
        return this.g.get();
    }

    @Override // org.chromium.net.E0
    public java.lang.String h() {
        return this.a.get(r0.size() - 1);
    }

    @Override // org.chromium.net.E0
    public java.util.List<java.lang.String> i() {
        return this.a;
    }

    @Override // org.chromium.net.E0
    public boolean j() {
        return this.d;
    }

    public void k(long currentReceivedByteCount) {
        this.g.set(currentReceivedByteCount);
    }

    public java.lang.String toString() {
        return java.lang.String.format(java.util.Locale.ROOT, "UrlResponseInfo@[%s][%s]: urlChain = %s, httpStatus = %d %s, headers = %s, wasCached = %b, negotiatedProtocol = %s, proxyServer= %s, receivedByteCount = %d", java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)), h(), i().toString(), java.lang.Integer.valueOf(c()), d(), b().toString(), java.lang.Boolean.valueOf(j()), e(), f(), java.lang.Long.valueOf(g()));
    }

    @java.lang.Deprecated
    public y(java.util.List<java.lang.String> urlChain, int httpStatusCode, java.lang.String httpStatusText, java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> allHeadersList, boolean wasCached, java.lang.String negotiatedProtocol, java.lang.String proxyServer) {
        this(urlChain, httpStatusCode, httpStatusText, allHeadersList, wasCached, negotiatedProtocol, proxyServer, 0L);
    }
}
