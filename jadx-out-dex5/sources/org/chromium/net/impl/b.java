package org.chromium.net.impl;

@i.Z(extension = 31, version = 7)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends v50.AbstractC1679a1 {
    public static final java.lang.String w = "HttpEngineWrapper";
    public static boolean x;
    public static boolean y;
    public final android.net.http.HttpEngine u;
    public final java.util.Map<org.chromium.net.t0.a, org.chromium.net.impl.VersionSafeCallbacks.f> v = java.util.Collections.synchronizedMap(new java.util.HashMap());

    public b(android.net.http.HttpEngine backend) {
        this.u = backend;
    }

    public static /* synthetic */ void H(org.chromium.net.impl.VersionSafeCallbacks.f fVar, org.chromium.net.t0 t0Var) {
        try {
            fVar.onRequestFinished(t0Var);
        } catch (java.lang.Exception e) {
            android.util.Log.e(w, "Exception thrown from observation task", e);
        }
    }

    @Override // v50.AbstractC1679a1
    public org.chromium.net.AbstractC1310x B(java.lang.String url, org.chromium.net.AbstractC1285d.b callback, java.util.concurrent.Executor executor, java.lang.String httpMethod, java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> requestHeaders, int priority, boolean delayRequestHeadersUntilFirstFlush, java.util.Collection<java.lang.Object> requestAnnotations, boolean trafficStatsTagSet, int trafficStatsTag, boolean trafficStatsUidSet, int trafficStatsUid, long networkHandle) {
        v50.C1677a c1677a = new v50.C1677a(callback);
        android.net.http.BidirectionalStream.Builder builderNewBidirectionalStreamBuilder = this.u.newBidirectionalStreamBuilder(url, executor, c1677a);
        builderNewBidirectionalStreamBuilder.setHttpMethod(httpMethod);
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : requestHeaders) {
            builderNewBidirectionalStreamBuilder.addHeader(entry.getKey(), entry.getValue());
        }
        builderNewBidirectionalStreamBuilder.setPriority(priority);
        builderNewBidirectionalStreamBuilder.setDelayRequestHeadersUntilFirstFlushEnabled(delayRequestHeadersUntilFirstFlush);
        if (trafficStatsTagSet) {
            builderNewBidirectionalStreamBuilder.setTrafficStatsTag(trafficStatsTag);
        }
        if (trafficStatsUidSet) {
            builderNewBidirectionalStreamBuilder.setTrafficStatsUid(trafficStatsUid);
        }
        return org.chromium.net.impl.C1296a.g(builderNewBidirectionalStreamBuilder.build(), c1677a, this, url, requestAnnotations);
    }

    @Override // v50.AbstractC1679a1
    public org.chromium.net.A C(java.lang.String url, org.chromium.net.D0.b callback, java.util.concurrent.Executor executor, int priority, java.util.Collection<java.lang.Object> requestAnnotations, boolean disableCache, boolean disableConnectionMigration, boolean allowDirectExecutor, boolean trafficStatsTagSet, int trafficStatsTag, boolean trafficStatsUidSet, int trafficStatsUid, @i.Q org.chromium.net.t0.a requestFinishedListener, int idempotency, long networkHandle, java.lang.String method, java.util.ArrayList<java.util.Map.Entry<java.lang.String, java.lang.String>> requestHeaders, org.chromium.net.A0 uploadDataProvider, java.util.concurrent.Executor uploadDataProviderExecutor, byte[] dictionarySha256Hash, java.nio.ByteBuffer sharedDictionary, @i.O java.lang.String sharedDictionaryId, @i.Q java.lang.String h3StreamStallPathGroupOrPolicyId, int h3StreamStallPolicyFlags, boolean h3StreamStallSafeReplayAllowed, int h3StreamStallPolicyVersion, boolean h3StreamStallExclude, @i.O java.lang.String h3StreamStallExcludeReason) {
        org.chromium.net.impl.d dVar = new org.chromium.net.impl.d(callback);
        android.net.http.UrlRequest.Builder builderA = K3.I.a(this.u, url, executor, dVar);
        K3.J.a(builderA, priority);
        if (disableCache) {
            builderA.setCacheDisabled(disableCache);
        }
        if (allowDirectExecutor) {
            K3.K.a(builderA, allowDirectExecutor);
        }
        if (trafficStatsTagSet) {
            builderA.setTrafficStatsTag(trafficStatsTag);
        }
        if (trafficStatsUidSet) {
            builderA.setTrafficStatsTag(trafficStatsUid);
        }
        builderA.bindToNetwork(F(networkHandle));
        K3.M.a(builderA, method);
        java.util.Iterator<java.util.Map.Entry<java.lang.String, java.lang.String>> it = requestHeaders.iterator();
        while (it.hasNext()) {
            java.util.Map.Entry<java.lang.String, java.lang.String> next = it.next();
            K3.L.a(builderA, next.getKey(), next.getValue());
        }
        if (uploadDataProvider != null) {
            K3.z.a(builderA, new v50.C0(uploadDataProvider), uploadDataProviderExecutor);
        }
        return org.chromium.net.impl.e.g(K3.A.a(builderA), dVar, this, url, requestAnnotations, requestFinishedListener);
    }

    public final android.net.Network F(long networkHandle) {
        if (networkHandle == -1) {
            return null;
        }
        return android.net.Network.fromNetworkHandle(networkHandle);
    }

    public final /* synthetic */ java.net.URLConnection G(java.net.URL url) throws java.io.IOException {
        return this.u.openConnection(url);
    }

    public void I(final org.chromium.net.t0 requestInfo, org.chromium.net.impl.VersionSafeCallbacks.f extraRequestListener) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        synchronized (this.v) {
            arrayList.addAll(this.v.values());
        }
        if (extraRequestListener != null) {
            arrayList.add(extraRequestListener);
        }
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            final org.chromium.net.impl.VersionSafeCallbacks.f fVar = (org.chromium.net.impl.VersionSafeCallbacks.f) it.next();
            try {
                fVar.getExecutor().execute(new java.lang.Runnable() { // from class: v50.q0
                    @Override // java.lang.Runnable
                    public final void run() {
                        org.chromium.net.impl.b.H(fVar, requestInfo);
                    }
                });
            } catch (java.util.concurrent.RejectedExecutionException e) {
                android.util.Log.e(w, "Exception posting task to executor", e);
            }
        }
    }

    @Override // org.chromium.net.AbstractC1305s
    public void a(org.chromium.net.t0.a listener) {
        this.v.put(listener, new org.chromium.net.impl.VersionSafeCallbacks.f(listener));
    }

    @Override // org.chromium.net.AbstractC1305s
    public void d(long networkHandle) {
        this.u.bindToNetwork(F(networkHandle));
    }

    @Override // org.chromium.net.AbstractC1305s
    public java.net.URLStreamHandlerFactory f() {
        return this.u.createUrlStreamHandlerFactory();
    }

    @Override // org.chromium.net.AbstractC1305s
    public byte[] j() {
        if (!y) {
            android.util.Log.i(w, "GlobalMetricsDelta is unsupported when HttpEngineNativeProvider is used. An empty protobuf is returned.");
            y = true;
        }
        return new byte[0];
    }

    @Override // org.chromium.net.AbstractC1305s
    public java.lang.String m() {
        return android.net.http.HttpEngine.getVersionString();
    }

    @Override // v50.AbstractC1679a1, org.chromium.net.AbstractC1311y, org.chromium.net.AbstractC1305s
    public /* bridge */ /* synthetic */ org.chromium.net.D0.a o(java.lang.String url, org.chromium.net.D0.b callback, java.util.concurrent.Executor executor) {
        return super.o(url, callback, executor);
    }

    @Override // org.chromium.net.AbstractC1305s
    public java.net.URLConnection p(final java.net.URL url) throws java.io.IOException {
        return (java.net.URLConnection) org.chromium.net.impl.i.a(new org.chromium.net.impl.i.a() { // from class: v50.r0
            @Override // org.chromium.net.impl.i.a
            public final java.lang.Object run() {
                return this.a.G(url);
            }
        }, java.io.IOException.class);
    }

    @Override // org.chromium.net.AbstractC1305s
    public void q(org.chromium.net.t0.a listener) {
        this.v.remove(listener);
    }

    @Override // org.chromium.net.AbstractC1305s
    public void t() {
        this.u.shutdown();
    }

    @Override // org.chromium.net.AbstractC1305s
    public void v(java.lang.String fileName, boolean logAll) {
        if (x) {
            return;
        }
        android.util.Log.i(w, "Netlog is unsupported when HttpEngineNativeProvider is used.");
        x = true;
    }

    @Override // org.chromium.net.AbstractC1305s
    public void w() {
    }

    @Override // v50.AbstractC1679a1, org.chromium.net.AbstractC1311y, org.chromium.net.AbstractC1305s
    /* renamed from: x */
    public org.chromium.net.AbstractC1310x.a n(java.lang.String url, org.chromium.net.AbstractC1285d.b callback, java.util.concurrent.Executor executor) {
        return new v50.Q0(url, callback, executor, this);
    }

    @Override // org.chromium.net.AbstractC1311y
    public java.net.URLConnection z(java.net.URL url, java.net.Proxy proxy) throws java.io.IOException {
        if (proxy.type() != java.net.Proxy.Type.DIRECT) {
            throw new java.lang.UnsupportedOperationException();
        }
        java.lang.String protocol = url.getProtocol();
        if ("http".equals(protocol) || "https".equals(protocol)) {
            return p(url);
        }
        throw new java.lang.UnsupportedOperationException("Unexpected protocol:" + protocol);
    }
}
