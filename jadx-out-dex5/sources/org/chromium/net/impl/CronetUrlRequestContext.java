package org.chromium.net.impl;

@Mw.d("cronet")
@i.n0
@Lw.s("CronetEngine.java")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class CronetUrlRequestContext extends v50.AbstractC1679a1 {
    public static final java.lang.String S = "CronetUrlRequestContext";
    public static final int T = 1;
    public static final int U = 2;

    @javax.annotation.concurrent.GuardedBy("sInUseStoragePaths")
    public static final java.util.HashSet<java.lang.String> V = new java.util.HashSet<>();

    @i.n0
    public static final java.lang.String W = "Cronet_override_network_thread_priority";

    @i.n0
    public static final java.lang.String X = "Cronet_always_enable_brotli";
    public final boolean A;
    public final java.lang.Object B;
    public final java.lang.Object C;

    @javax.annotation.concurrent.GuardedBy("mNetworkQualityLock")
    public int D;

    @javax.annotation.concurrent.GuardedBy("mNetworkQualityLock")
    public int E;

    @javax.annotation.concurrent.GuardedBy("mNetworkQualityLock")
    public int F;

    @javax.annotation.concurrent.GuardedBy("mNetworkQualityLock")
    public int G;

    @javax.annotation.concurrent.GuardedBy("mNetworkQualityLock")
    public final org.chromium.base.j<org.chromium.net.impl.VersionSafeCallbacks.d> H;

    @javax.annotation.concurrent.GuardedBy("mNetworkQualityLock")
    public final org.chromium.base.j<org.chromium.net.impl.VersionSafeCallbacks.e> I;

    @javax.annotation.concurrent.GuardedBy("mFinishedListenerLock")
    public final java.util.Map<org.chromium.net.t0.a, org.chromium.net.impl.VersionSafeCallbacks.f> J;
    public final android.os.ConditionVariable K;
    public final java.lang.String L;

    @javax.annotation.concurrent.GuardedBy("mLock")
    public boolean M;

    @javax.annotation.concurrent.GuardedBy("mLock")
    public boolean N;
    public long O;
    public final long P;
    public final org.chromium.net.impl.k Q;
    public java.util.List<org.chromium.net.impl.z> R;
    public final java.lang.Object u;
    public final android.os.ConditionVariable v;
    public final java.util.concurrent.atomic.AtomicInteger w;
    public final java.util.concurrent.atomic.AtomicInteger x;

    @javax.annotation.concurrent.GuardedBy("mLock")
    public long y;
    public java.lang.Thread z;

    public class a implements java.lang.Runnable {
        public final /* synthetic */ org.chromium.net.impl.CronetUrlRequestContext.e a;

        public a(final org.chromium.net.impl.CronetUrlRequestContext.e val$cronetInitializedInfoLogger) {
            this.a = val$cronetInitializedInfoLogger;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (org.chromium.net.impl.CronetUrlRequestContext.this.u) {
                try {
                    i50.C1030i c1030iA = i50.C1030i.a("CronetUrlRequestContext#CronetUrlRequestContext initializing request context");
                    try {
                        org.chromium.net.impl.p.o().l(org.chromium.net.impl.CronetUrlRequestContext.this.y, org.chromium.net.impl.CronetUrlRequestContext.this);
                        if (c1030iA != null) {
                            c1030iA.close();
                        }
                    } finally {
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            org.chromium.net.impl.CronetUrlRequestContext.e eVar = this.a;
            if (eVar != null) {
                eVar.c();
            }
        }
    }

    public class b implements java.lang.Runnable {
        public final /* synthetic */ org.chromium.net.impl.VersionSafeCallbacks.d a;
        public final /* synthetic */ int b;
        public final /* synthetic */ long c;
        public final /* synthetic */ int d;

        public b(final org.chromium.net.impl.VersionSafeCallbacks.d val$listener, final int val$rttMs, final long val$whenMs, final int val$source) {
            this.a = val$listener;
            this.b = val$rttMs;
            this.c = val$whenMs;
            this.d = val$source;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b, this.c, this.d);
        }
    }

    public class c implements java.lang.Runnable {
        public final /* synthetic */ org.chromium.net.impl.VersionSafeCallbacks.e a;
        public final /* synthetic */ int b;
        public final /* synthetic */ long c;
        public final /* synthetic */ int d;

        public c(final org.chromium.net.impl.VersionSafeCallbacks.e val$listener, final int val$throughputKbps, final long val$whenMs, final int val$source) {
            this.a = val$listener;
            this.b = val$throughputKbps;
            this.c = val$whenMs;
            this.d = val$source;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b, this.c, this.d);
        }
    }

    public class d implements java.lang.Runnable {
        public final /* synthetic */ org.chromium.net.impl.VersionSafeCallbacks.f a;
        public final /* synthetic */ org.chromium.net.t0 b;

        public d(final org.chromium.net.impl.VersionSafeCallbacks.f val$listener, final org.chromium.net.t0 val$requestInfo) {
            this.a = val$listener;
            this.b = val$requestInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onRequestFinished(this.b);
        }
    }

    public static final class e {
        public static final /* synthetic */ boolean d = false;
        public final org.chromium.net.impl.k a;
        public final long b;
        public final org.chromium.net.impl.k.c c;

        public e(org.chromium.net.impl.k cronetLogger, long cronetInitializationRef, long startUptimeMillis) {
            org.chromium.net.impl.k.c cVar = new org.chromium.net.impl.k.c();
            this.c = cVar;
            this.a = cronetLogger;
            cVar.a = cronetInitializationRef;
            cVar.i = org.chromium.net.impl.u.j0();
            cVar.h = org.chromium.net.impl.ImplVersion.getCronetVersion();
            this.b = startUptimeMillis;
        }

        public final int a() {
            return (int) (android.os.SystemClock.uptimeMillis() - this.b);
        }

        public final void b() {
            org.chromium.net.impl.k.c cVar = this.c;
            if (cVar.b < 0 || cVar.c < 0) {
                return;
            }
            this.a.d(cVar);
        }

        public void c() {
            int iA = a();
            synchronized (this.c) {
                this.c.c = iA;
                b();
            }
        }

        public void d() {
            int iA = a();
            synchronized (this.c) {
                this.c.b = iA;
                b();
            }
        }
    }

    public interface f {
        @Mw.i("CronetContextAdapter")
        void a(long nativePtr);

        long b(long urlRequestContextConfig);

        @Mw.i("CronetContextAdapter")
        void c(long nativePtr, boolean useLocalHostRequests, boolean useSmallerResponses, boolean disableOfflineCheck);

        @Mw.i("CronetContextAdapter")
        boolean d(long nativePtr, java.lang.String fileName, boolean logAll);

        @Mw.i("CronetContextAdapter")
        void e(long nativePtr, boolean should);

        @Mw.i("CronetContextAdapter")
        void f(long nativePtr, boolean should);

        long g(byte[] serializedRequestContextConfigOptions);

        @Mw.i("CronetContextAdapter")
        void h(long nativePtr);

        void i(long urlRequestContextConfig, java.lang.String host, byte[][] hashes, boolean includeSubdomains, long expirationTime);

        @Mw.i("CronetContextAdapter")
        void j(long nativePtr, java.lang.String origin, int action);

        @Mw.i("CronetContextAdapter")
        void k(long nativePtr);

        @Mw.i("CronetContextAdapter")
        void l(long nativePtr, org.chromium.net.impl.CronetUrlRequestContext self);

        void m(long urlRequestContextConfig, java.lang.String host, int port, int alternatePort);

        @Mw.i("CronetContextAdapter")
        void n(long nativePtr, java.lang.String dirPath, boolean logAll, int maxSize);
    }

    @Lw.s("CronetEngine.java")
    public CronetUrlRequestContext(final org.chromium.net.impl.h builder, long startUptimeMillis) {
        java.lang.Object obj = new java.lang.Object();
        this.u = obj;
        this.v = new android.os.ConditionVariable(false);
        this.w = new java.util.concurrent.atomic.AtomicInteger(0);
        this.x = new java.util.concurrent.atomic.AtomicInteger(0);
        this.B = new java.lang.Object();
        this.C = new java.lang.Object();
        this.D = 0;
        this.E = -1;
        this.F = -1;
        this.G = -1;
        org.chromium.base.j<org.chromium.net.impl.VersionSafeCallbacks.d> jVar = new org.chromium.base.j<>();
        this.H = jVar;
        org.chromium.base.j<org.chromium.net.impl.VersionSafeCallbacks.e> jVar2 = new org.chromium.base.j<>();
        this.I = jVar2;
        this.J = new java.util.HashMap();
        this.K = new android.os.ConditionVariable();
        this.O = -1L;
        i50.C1030i c1030iA = i50.C1030i.a("CronetUrlRequestContext#CronetUrlRequestContext");
        try {
            jVar.q();
            jVar2.q();
            this.A = builder.S();
            boolean zB = org.chromium.net.impl.CronetLibraryLoader.b(builder.I(), builder);
            if (builder.O() == 1) {
                java.lang.String strF0 = builder.f0();
                this.L = strF0;
                java.util.HashSet<java.lang.String> hashSet = V;
                synchronized (hashSet) {
                    try {
                        if (!hashSet.add(strF0)) {
                            throw new java.lang.IllegalStateException("Disk cache storage path already in use");
                        }
                    } finally {
                    }
                }
            } else {
                this.L = null;
            }
            if (builder.K() != null) {
                this.R = builder.K().b();
            }
            synchronized (obj) {
                try {
                    i50.C1030i c1030iA2 = i50.C1030i.a("CronetUrlRequestContext#CronetUrlRequestContext creating adapter");
                    try {
                        this.y = org.chromium.net.impl.p.o().b(M(builder));
                        if (c1030iA2 != null) {
                            c1030iA2.close();
                        }
                        if (this.y == 0) {
                            throw new java.lang.NullPointerException("Context Adapter creation failed.");
                        }
                    } finally {
                    }
                } finally {
                }
            }
            org.chromium.net.impl.k.d dVarJ0 = org.chromium.net.impl.u.j0();
            org.chromium.net.impl.k kVarB = org.chromium.net.impl.l.b(builder.I(), dVarJ0);
            this.Q = kVarB;
            this.P = kVarB.a();
            org.chromium.net.impl.k.a aVarG0 = builder.g0();
            try {
                kVarB.c(Q(), aVarG0, J(), dVarJ0);
            } catch (java.lang.RuntimeException e2) {
                f50.C0909l0.G(S, "Error while trying to log CronetEngine creation: ", e2);
            }
            org.chromium.net.impl.CronetUrlRequestContext.e eVar = zB ? new org.chromium.net.impl.CronetUrlRequestContext.e(this.Q, aVarG0.a(), startUptimeMillis) : null;
            org.chromium.net.impl.CronetLibraryLoader.j(new org.chromium.net.impl.CronetUrlRequestContext.a(eVar));
            if (eVar != null) {
                eVar.d();
            }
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

    public static int L(int type) {
        if (type == 0) {
            return 0;
        }
        int i = 1;
        if (type != 1) {
            i = 2;
            if (type != 2) {
                i = 3;
                if (type != 3) {
                    i = 4;
                    if (type != 4) {
                        if (type == 5) {
                            return 5;
                        }
                        throw new java.lang.RuntimeException("Internal Error: Illegal EffectiveConnectionType value " + type);
                    }
                }
            }
        }
        return i;
    }

    @i.n0
    public static long M(org.chromium.net.impl.h builder) {
        long jG = org.chromium.net.impl.p.o().g(N(builder).toByteArray());
        if (jG == 0) {
            throw new java.lang.IllegalArgumentException("Experimental options parsing failed.");
        }
        for (org.chromium.net.impl.h.e eVar : builder.X()) {
            org.chromium.net.impl.p.o().m(jG, eVar.a, eVar.b, eVar.c);
        }
        for (org.chromium.net.impl.h.d dVar : builder.V()) {
            org.chromium.net.impl.p.o().i(jG, dVar.a, dVar.b, dVar.c, dVar.d.getTime());
        }
        return jG;
    }

    public static w50.C1789i N(org.chromium.net.impl.h engineBuilder) {
        java.util.Map<java.lang.String, u50.C1635q.b> mapB = org.chromium.net.impl.r.a(f50.C0869I.f(), org.chromium.net.impl.u.j0()).b();
        u50.C1635q.b bVar = mapB.get(W);
        u50.C1635q.b bVar2 = mapB.get(X);
        w50.C1789i.b bVarA2 = w50.C1789i.F2().f2(engineBuilder.W()).W1(engineBuilder.M()).Q1((bVar2 != null ? bVar2.d() : false) || engineBuilder.y()).S1(engineBuilder.z()).Y1(engineBuilder.O()).X1(engineBuilder.N()).Z1(engineBuilder.R()).T1(engineBuilder.S()).R1(engineBuilder.U()).a2(bVar != null ? (int) bVar.g() : 0);
        if (engineBuilder.K() != null) {
            bVarA2.c2(engineBuilder.K().c());
        }
        if (engineBuilder.L() != null) {
            bVarA2.i2(engineBuilder.L());
        }
        if (engineBuilder.f0() != null) {
            bVarA2.g2(engineBuilder.f0());
        }
        if (engineBuilder.J() != null) {
            bVarA2.d2(engineBuilder.J());
        }
        if (engineBuilder.H() != null) {
            bVarA2.U1(engineBuilder.H());
        }
        return (w50.C1789i) bVarA2.build();
    }

    public static /* synthetic */ void V(org.chromium.net.impl.CompletionOnceCallback completionOnceCallback, org.chromium.net.impl.z zVar, java.util.ArrayList arrayList, int i) {
        try {
            try {
                int i2 = zVar.d(java.util.Collections.unmodifiableList(arrayList), i) ? 0 : -100;
                completionOnceCallback.close();
            } finally {
                completionOnceCallback.a(-100);
            }
        } catch (java.lang.Throwable th) {
            if (completionOnceCallback != null) {
                try {
                    completionOnceCallback.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static /* synthetic */ void W(java.lang.String str, java.lang.Runnable runnable, v50.G1 g1) {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUrlRequestContext#postObservationTaskToExecutor " + str + " running callback");
        try {
            try {
                try {
                    runnable.run();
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
            } catch (java.lang.Exception e2) {
                f50.C0909l0.o(S, "Exception thrown from observation task", e2);
                if (g1 != null) {
                }
            }
            if (c1030iA != null) {
                c1030iA.close();
            }
        } finally {
            if (g1 != null) {
                g1.a();
            }
        }
    }

    public static /* synthetic */ void X(java.lang.String str, java.lang.Runnable runnable) {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUrlRequestContext#postTaskToExecutor " + str + " running callback");
        try {
            runnable.run();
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

    public static void c0(java.util.concurrent.Executor executor, java.lang.Runnable task, java.lang.String name) {
        d0(executor, task, null, name);
    }

    public static void d0(java.util.concurrent.Executor executor, final java.lang.Runnable task, final v50.G1 inflightCallbackCount, final java.lang.String name) {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUrlRequestContext#postObservationTaskToExecutor " + name);
        if (inflightCallbackCount != null) {
            try {
                inflightCallbackCount.b();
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
        try {
            executor.execute(new java.lang.Runnable() { // from class: v50.q1
                @Override // java.lang.Runnable
                public final void run() {
                    org.chromium.net.impl.CronetUrlRequestContext.W(name, task, inflightCallbackCount);
                }
            });
        } catch (java.util.concurrent.RejectedExecutionException e2) {
            if (inflightCallbackCount != null) {
                inflightCallbackCount.a();
            }
            f50.C0909l0.o(S, "Exception posting task to executor", e2);
        }
        if (c1030iA != null) {
            c1030iA.close();
        }
    }

    public static void e0(java.util.concurrent.Executor executor, final java.lang.Runnable task, final java.lang.String name) {
        executor.execute(new java.lang.Runnable() { // from class: v50.p1
            @Override // java.lang.Runnable
            public final void run() {
                org.chromium.net.impl.CronetUrlRequestContext.X(name, task);
            }
        });
    }

    @Override // v50.AbstractC1679a1
    public org.chromium.net.AbstractC1310x B(java.lang.String url, org.chromium.net.AbstractC1285d.b callback, java.util.concurrent.Executor executor, java.lang.String httpMethod, java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> requestHeaders, int priority, boolean delayRequestHeadersUntilFirstFlush, java.util.Collection<java.lang.Object> requestAnnotations, boolean trafficStatsTagSet, int trafficStatsTag, boolean trafficStatsUidSet, int trafficStatsUid, long networkHandle) throws java.lang.Throwable {
        long j = networkHandle == -1 ? this.O : networkHandle;
        synchronized (this.u) {
            try {
                try {
                    K();
                    return new org.chromium.net.impl.CronetBidirectionalStream(this, url, priority, callback, executor, httpMethod, requestHeaders, delayRequestHeadersUntilFirstFlush, requestAnnotations, trafficStatsTagSet, trafficStatsTag, trafficStatsUidSet, trafficStatsUid, j);
                } catch (java.lang.Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (java.lang.Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    @Override // v50.AbstractC1679a1
    public org.chromium.net.A C(java.lang.String url, org.chromium.net.D0.b callback, java.util.concurrent.Executor executor, int priority, java.util.Collection<java.lang.Object> requestAnnotations, boolean disableCache, boolean disableConnectionMigration, boolean allowDirectExecutor, boolean trafficStatsTagSet, int trafficStatsTag, boolean trafficStatsUidSet, int trafficStatsUid, org.chromium.net.t0.a requestFinishedListener, int idempotency, long networkHandle, java.lang.String method, java.util.ArrayList<java.util.Map.Entry<java.lang.String, java.lang.String>> requestHeaders, org.chromium.net.A0 uploadDataProvider, java.util.concurrent.Executor uploadDataProviderExecutor, byte[] sharedDictionaryHash, java.nio.ByteBuffer sharedDictionary, @i.O java.lang.String sharedDictionaryId, @i.Q java.lang.String h3StreamStallPathGroupOrPolicyId, int h3StreamStallPolicyFlags, boolean h3StreamStallSafeReplayAllowed, int h3StreamStallPolicyVersion, boolean h3StreamStallExclude, @i.O java.lang.String h3StreamStallExcludeReason) throws java.lang.Throwable {
        long j = networkHandle == -1 ? this.O : networkHandle;
        synchronized (this.u) {
            try {
                try {
                    K();
                    return new org.chromium.net.impl.CronetUrlRequest(this, url, priority, callback, executor, requestAnnotations, disableCache, disableConnectionMigration, allowDirectExecutor, trafficStatsTagSet, trafficStatsTag, trafficStatsUidSet, trafficStatsUid, requestFinishedListener, idempotency, j, method, requestHeaders, uploadDataProvider, uploadDataProviderExecutor, sharedDictionaryHash, sharedDictionary, sharedDictionaryId, h3StreamStallPathGroupOrPolicyId, h3StreamStallPolicyFlags, h3StreamStallSafeReplayAllowed, h3StreamStallPolicyVersion, h3StreamStallExclude, h3StreamStallExcludeReason);
                } catch (java.lang.Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (java.lang.Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    public final org.chromium.net.impl.k.f J() {
        return new org.chromium.net.impl.k.f(m().split(K50.c.r)[1].split("@")[0]);
    }

    @javax.annotation.concurrent.GuardedBy("mLock")
    public final void K() throws java.lang.IllegalStateException {
        if (!S()) {
            throw new java.lang.IllegalStateException("Engine is shut down.");
        }
    }

    public void O() {
        synchronized (this.u) {
            org.chromium.net.impl.p.o().h(this.y);
        }
    }

    public org.chromium.net.impl.k P() {
        return this.Q;
    }

    public long Q() {
        return this.P;
    }

    @i.n0
    public long R() {
        long j;
        synchronized (this.u) {
            K();
            j = this.y;
        }
        return j;
    }

    @javax.annotation.concurrent.GuardedBy("mLock")
    public final boolean S() {
        return this.y != 0;
    }

    public boolean T(java.lang.Thread thread) {
        return thread == this.z;
    }

    public void Y(@i.O java.lang.String origin, int action) {
        synchronized (this.u) {
            K();
            org.chromium.net.impl.p.o().j(this.y, origin, action);
        }
    }

    public void Z() {
        this.w.decrementAndGet();
    }

    @Override // org.chromium.net.AbstractC1305s
    public void a(org.chromium.net.t0.a listener) {
        synchronized (this.C) {
            this.J.put(listener, new org.chromium.net.impl.VersionSafeCallbacks.f(listener));
        }
    }

    public void a0() {
        this.x.decrementAndGet();
    }

    @Override // org.chromium.net.AbstractC1305s
    public void b(org.chromium.net.AbstractC1282b0 listener) {
        if (!this.A) {
            throw new java.lang.IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized (this.B) {
            try {
                if (this.H.isEmpty()) {
                    synchronized (this.u) {
                        K();
                        org.chromium.net.impl.p.o().e(this.y, true);
                    }
                }
                this.H.k(new org.chromium.net.impl.VersionSafeCallbacks.d(listener));
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public void b0() {
        this.x.incrementAndGet();
        this.w.incrementAndGet();
    }

    @Override // org.chromium.net.AbstractC1305s
    public void c(org.chromium.net.AbstractC1284c0 listener) {
        if (!this.A) {
            throw new java.lang.IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized (this.B) {
            try {
                if (this.I.isEmpty()) {
                    synchronized (this.u) {
                        K();
                        org.chromium.net.impl.p.o().f(this.y, true);
                    }
                }
                this.I.k(new org.chromium.net.impl.VersionSafeCallbacks.e(listener));
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.chromium.net.AbstractC1305s
    public void d(long networkHandle) {
        this.O = networkHandle;
    }

    @Override // org.chromium.net.AbstractC1305s
    @i.n0
    public void e(boolean useLocalHostRequests, boolean useSmallerResponses, boolean disableOfflineCheck) {
        if (!this.A) {
            throw new java.lang.IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized (this.u) {
            K();
            org.chromium.net.impl.p.o().c(this.y, useLocalHostRequests, useSmallerResponses, disableOfflineCheck);
        }
    }

    @Override // org.chromium.net.AbstractC1305s
    public java.net.URLStreamHandlerFactory f() {
        return new y50.k(this);
    }

    public void f0(final org.chromium.net.t0 requestInfo, v50.G1 inflightCallbackCount, org.chromium.net.impl.VersionSafeCallbacks.f extraRequestFinishedInfoListener) {
        java.util.ArrayList<org.chromium.net.impl.VersionSafeCallbacks.f> arrayList = new java.util.ArrayList();
        synchronized (this.C) {
            arrayList.addAll(this.J.values());
        }
        if (extraRequestFinishedInfoListener != null) {
            arrayList.add(extraRequestFinishedInfoListener);
        }
        for (org.chromium.net.impl.VersionSafeCallbacks.f fVar : arrayList) {
            d0(fVar.getExecutor(), new org.chromium.net.impl.CronetUrlRequestContext.d(fVar, requestInfo), inflightCallbackCount, "reportRequestFinished");
        }
    }

    @Override // org.chromium.net.AbstractC1305s
    public int g() {
        return this.x.get();
    }

    @Override // org.chromium.net.AbstractC1305s
    public int h() {
        int i;
        if (!this.A) {
            throw new java.lang.IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized (this.B) {
            i = this.G;
            if (i == -1) {
                i = -1;
            }
        }
        return i;
    }

    @Override // org.chromium.net.AbstractC1305s
    public int i() {
        int iL;
        if (!this.A) {
            throw new java.lang.IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized (this.B) {
            iL = L(this.D);
        }
        return iL;
    }

    @internal.org.jni_zero.CalledByNative
    public final void initNetworkThread() {
        this.z = java.lang.Thread.currentThread();
        this.v.open();
    }

    @Override // org.chromium.net.AbstractC1305s
    public byte[] j() {
        return new byte[0];
    }

    @Override // org.chromium.net.AbstractC1305s
    public int k() {
        int i;
        if (!this.A) {
            throw new java.lang.IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized (this.B) {
            i = this.E;
            if (i == -1) {
                i = -1;
            }
        }
        return i;
    }

    @Override // org.chromium.net.AbstractC1305s
    public int l() {
        int i;
        if (!this.A) {
            throw new java.lang.IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized (this.B) {
            i = this.F;
            if (i == -1) {
                i = -1;
            }
        }
        return i;
    }

    @Override // org.chromium.net.AbstractC1305s
    public java.lang.String m() {
        return "Cronet/" + org.chromium.net.impl.ImplVersion.getCronetVersionWithLastChange();
    }

    @Override // v50.AbstractC1679a1, org.chromium.net.AbstractC1311y, org.chromium.net.AbstractC1305s
    public /* bridge */ /* synthetic */ org.chromium.net.D0.a o(java.lang.String url, org.chromium.net.D0.b callback, java.util.concurrent.Executor executor) {
        return super.o(url, callback, executor);
    }

    @internal.org.jni_zero.CalledByNative
    public final void onBeforeTunnelRequest(int chainId, final org.chromium.net.impl.ProxyCallbackRequestImpl request) {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUrlRequestContext#onBeforeTunnelRequest");
        try {
            final org.chromium.net.impl.z zVar = this.R.get(chainId);
            e0(zVar.b(), new java.lang.Runnable() { // from class: v50.n1
                @Override // java.lang.Runnable
                public final void run() {
                    zVar.c(request);
                }
            }, "onBeforeTunnelRequest");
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

    @internal.org.jni_zero.CalledByNative
    public final void onEffectiveConnectionTypeChanged(int effectiveConnectionType) {
        synchronized (this.B) {
            this.D = effectiveConnectionType;
        }
    }

    @internal.org.jni_zero.CalledByNative
    public final void onRTTOrThroughputEstimatesComputed(final int httpRttMs, final int transportRttMs, final int downstreamThroughputKbps) {
        synchronized (this.B) {
            this.E = httpRttMs;
            this.F = transportRttMs;
            this.G = downstreamThroughputKbps;
        }
    }

    @internal.org.jni_zero.CalledByNative
    public final void onRttObservation(final int rttMs, final long whenMs, final int source) {
        synchronized (this.B) {
            try {
                java.util.Iterator<org.chromium.net.impl.VersionSafeCallbacks.d> it = this.H.iterator();
                while (it.hasNext()) {
                    org.chromium.net.impl.VersionSafeCallbacks.d next = it.next();
                    c0(next.a(), new org.chromium.net.impl.CronetUrlRequestContext.b(next, rttMs, whenMs, source), "onRttObservation");
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @internal.org.jni_zero.CalledByNative
    public final void onThroughputObservation(final int throughputKbps, final long whenMs, final int source) {
        synchronized (this.B) {
            try {
                java.util.Iterator<org.chromium.net.impl.VersionSafeCallbacks.e> it = this.I.iterator();
                while (it.hasNext()) {
                    org.chromium.net.impl.VersionSafeCallbacks.e next = it.next();
                    c0(next.a(), new org.chromium.net.impl.CronetUrlRequestContext.c(next, throughputKbps, whenMs, source), "onThroughputObservation");
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @internal.org.jni_zero.CalledByNative
    public final void onTunnelHeadersReceived(int chainId, java.lang.String[] headers, final int statusCode, @i.O final org.chromium.net.impl.CompletionOnceCallback callback) {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUrlRequestContext#onTunnelHeadersReceived");
        try {
            final java.util.ArrayList arrayList = new java.util.ArrayList();
            for (int i = 0; i < headers.length; i += 2) {
                arrayList.add(new java.util.AbstractMap.SimpleImmutableEntry(headers[i], headers[i + 1]));
            }
            final org.chromium.net.impl.z zVar = this.R.get(chainId);
            e0(zVar.b(), new java.lang.Runnable() { // from class: v50.o1
                @Override // java.lang.Runnable
                public final void run() {
                    org.chromium.net.impl.CronetUrlRequestContext.V(callback, zVar, arrayList, statusCode);
                }
            }, "onTunnelHeadersReceived");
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

    @Override // org.chromium.net.AbstractC1305s
    public java.net.URLConnection p(java.net.URL url) {
        return z(url, java.net.Proxy.NO_PROXY);
    }

    @Override // org.chromium.net.AbstractC1305s
    public void q(org.chromium.net.t0.a listener) {
        synchronized (this.C) {
            this.J.remove(listener);
        }
    }

    @Override // org.chromium.net.AbstractC1305s
    public void r(org.chromium.net.AbstractC1282b0 listener) {
        if (!this.A) {
            throw new java.lang.IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized (this.B) {
            try {
                if (this.H.v(new org.chromium.net.impl.VersionSafeCallbacks.d(listener)) && this.H.isEmpty()) {
                    synchronized (this.u) {
                        K();
                        org.chromium.net.impl.p.o().e(this.y, false);
                    }
                }
            } finally {
            }
        }
    }

    @Override // org.chromium.net.AbstractC1305s
    public void s(org.chromium.net.AbstractC1284c0 listener) {
        if (!this.A) {
            throw new java.lang.IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized (this.B) {
            try {
                if (this.I.v(new org.chromium.net.impl.VersionSafeCallbacks.e(listener)) && this.I.isEmpty()) {
                    synchronized (this.u) {
                        K();
                        org.chromium.net.impl.p.o().f(this.y, false);
                    }
                }
            } finally {
            }
        }
    }

    @internal.org.jni_zero.CalledByNative
    public void stopNetLogCompleted() {
        this.K.open();
    }

    @Override // org.chromium.net.AbstractC1305s
    public void t() {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUrlRequestContext#shutdown");
        try {
            if (this.L != null) {
                java.util.HashSet<java.lang.String> hashSet = V;
                synchronized (hashSet) {
                    hashSet.remove(this.L);
                }
            }
            synchronized (this.u) {
                K();
                if (this.w.get() != 0) {
                    throw new java.lang.IllegalStateException("Cannot shutdown with running requests.");
                }
                if (java.lang.Thread.currentThread() == this.z) {
                    throw new java.lang.IllegalThreadStateException("Cannot shutdown from network thread.");
                }
            }
            this.v.block();
            w();
            synchronized (this.u) {
                if (!S()) {
                    if (c1030iA != null) {
                        c1030iA.close();
                    }
                } else {
                    org.chromium.net.impl.p.o().a(this.y);
                    this.y = 0L;
                    if (c1030iA != null) {
                        c1030iA.close();
                    }
                }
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

    @Override // org.chromium.net.AbstractC1305s
    public void u(java.lang.String dirPath, boolean logAll, int maxSize) {
        synchronized (this.u) {
            try {
                K();
                if (this.M) {
                    return;
                }
                org.chromium.net.impl.p.o().n(this.y, dirPath, logAll, maxSize);
                this.M = true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.chromium.net.AbstractC1305s
    public void v(java.lang.String fileName, boolean logAll) {
        synchronized (this.u) {
            try {
                K();
                if (this.M) {
                    return;
                }
                if (!org.chromium.net.impl.p.o().d(this.y, fileName, logAll)) {
                    throw new java.lang.RuntimeException("Unable to start NetLog");
                }
                this.M = true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.chromium.net.AbstractC1305s
    public void w() {
        synchronized (this.u) {
            K();
            if (this.M && !this.N) {
                org.chromium.net.impl.p.o().k(this.y);
                this.N = true;
                this.K.block();
                this.K.close();
                synchronized (this.u) {
                    this.N = false;
                    this.M = false;
                }
            }
        }
    }

    @Override // v50.AbstractC1679a1, org.chromium.net.AbstractC1311y, org.chromium.net.AbstractC1305s
    /* renamed from: x */
    public org.chromium.net.AbstractC1310x.a n(java.lang.String url, org.chromium.net.AbstractC1285d.b callback, java.util.concurrent.Executor executor) {
        return new v50.Q0(url, callback, executor, this);
    }

    @Override // org.chromium.net.AbstractC1311y
    public java.net.URLConnection z(java.net.URL url, java.net.Proxy proxy) {
        if (proxy.type() != java.net.Proxy.Type.DIRECT) {
            throw new java.lang.UnsupportedOperationException();
        }
        java.lang.String protocol = url.getProtocol();
        if ("http".equals(protocol) || "https".equals(protocol)) {
            return new y50.C1904g(url, this);
        }
        throw new java.lang.UnsupportedOperationException("Unexpected protocol:" + protocol);
    }
}
