package org.chromium.net.impl;

@Mw.d("cronet")
@i.n0
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CronetUrlRequest extends org.chromium.net.A {
    public static final /* synthetic */ boolean U = false;

    @i.Q
    public final java.lang.String A;
    public final int B;
    public final boolean C;
    public final int D;
    public final boolean E;
    public final java.lang.String F;
    public final long G;
    public final org.chromium.net.impl.k H;
    public final org.chromium.net.impl.CronetUploadDataStream I;
    public org.chromium.net.impl.y J;
    public int K;
    public org.chromium.net.AbstractC1306t L;
    public org.chromium.net.impl.CronetMetrics M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public boolean R;
    public org.chromium.net.impl.CronetUrlRequest.j S;

    @javax.annotation.concurrent.GuardedBy("mUrlRequestAdapterLock")
    public java.lang.Runnable T;
    public final boolean a;

    @javax.annotation.concurrent.GuardedBy("mUrlRequestAdapterLock")
    public long b;

    @javax.annotation.concurrent.GuardedBy("mUrlRequestAdapterLock")
    public boolean c;

    @javax.annotation.concurrent.GuardedBy("mUrlRequestAdapterLock")
    public boolean d;

    @javax.annotation.concurrent.GuardedBy("mUrlRequestAdapterLock")
    public boolean e;
    public final java.lang.Object f = new java.lang.Object();
    public final org.chromium.net.impl.CronetUrlRequestContext g;
    public final java.util.concurrent.Executor h;
    public final java.util.List<java.lang.String> i;
    public final org.chromium.net.impl.VersionSafeCallbacks.h j;
    public final java.lang.String k;
    public final int l;
    public final int m;
    public final java.lang.String n;
    public final java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> o;
    public final java.util.Collection<java.lang.Object> p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final int t;
    public final boolean u;
    public final int v;
    public final org.chromium.net.impl.VersionSafeCallbacks.f w;
    public final byte[] x;
    public final java.nio.ByteBuffer y;
    public final java.lang.String z;

    public class a implements java.lang.Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            org.chromium.net.impl.CronetUrlRequest.this.I.w();
            synchronized (org.chromium.net.impl.CronetUrlRequest.this.f) {
                try {
                    if (org.chromium.net.impl.CronetUrlRequest.this.F()) {
                        return;
                    }
                    org.chromium.net.impl.CronetUrlRequest.this.I.p(org.chromium.net.impl.CronetUrlRequest.this.b);
                    org.chromium.net.impl.CronetUrlRequest.this.R();
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public class b implements java.lang.Runnable {
        public final /* synthetic */ org.chromium.net.impl.VersionSafeCallbacks.UrlRequestStatusListener a;

        public b(final org.chromium.net.impl.VersionSafeCallbacks.UrlRequestStatusListener val$listener) {
            this.a = val$listener;
        }

        @Override // java.lang.Runnable
        public void run() {
            i50.C1030i c1030iA = i50.C1030i.a("CronetUrlRequest#getStatus running callback");
            try {
                this.a.a(-1);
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

    public class c implements java.lang.Runnable {
        public final /* synthetic */ org.chromium.net.impl.y a;
        public final /* synthetic */ java.lang.String b;

        public c(final org.chromium.net.impl.y val$responseInfo, final java.lang.String val$newLocation) {
            this.a = val$responseInfo;
            this.b = val$newLocation;
        }

        @Override // java.lang.Runnable
        public void run() {
            org.chromium.net.impl.CronetUrlRequest.this.x();
            synchronized (org.chromium.net.impl.CronetUrlRequest.this.f) {
                try {
                    if (org.chromium.net.impl.CronetUrlRequest.this.F()) {
                        return;
                    }
                    org.chromium.net.impl.CronetUrlRequest.this.d = true;
                    try {
                        org.chromium.net.impl.CronetUrlRequest.this.j.onRedirectReceived(org.chromium.net.impl.CronetUrlRequest.this, this.a, this.b);
                    } catch (java.lang.Exception e) {
                        org.chromium.net.impl.CronetUrlRequest.this.L(e);
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public class d implements java.lang.Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            org.chromium.net.impl.CronetUrlRequest.this.x();
            synchronized (org.chromium.net.impl.CronetUrlRequest.this.f) {
                try {
                    if (org.chromium.net.impl.CronetUrlRequest.this.F()) {
                        return;
                    }
                    org.chromium.net.impl.CronetUrlRequest.this.e = true;
                    try {
                        org.chromium.net.impl.VersionSafeCallbacks.h hVar = org.chromium.net.impl.CronetUrlRequest.this.j;
                        org.chromium.net.impl.CronetUrlRequest cronetUrlRequest = org.chromium.net.impl.CronetUrlRequest.this;
                        hVar.onResponseStarted(cronetUrlRequest, cronetUrlRequest.J);
                    } catch (java.lang.Exception e) {
                        org.chromium.net.impl.CronetUrlRequest.this.L(e);
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public class e implements java.lang.Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (org.chromium.net.impl.CronetUrlRequest.this.f) {
                try {
                    if (org.chromium.net.impl.CronetUrlRequest.this.F()) {
                        return;
                    }
                    org.chromium.net.impl.CronetUrlRequest.this.B(0);
                    try {
                        org.chromium.net.impl.VersionSafeCallbacks.h hVar = org.chromium.net.impl.CronetUrlRequest.this.j;
                        org.chromium.net.impl.CronetUrlRequest cronetUrlRequest = org.chromium.net.impl.CronetUrlRequest.this;
                        hVar.onSucceeded(cronetUrlRequest, cronetUrlRequest.J);
                    } catch (java.lang.Exception e) {
                        org.chromium.net.impl.CronetUrlRequest.this.K("onSucceeded", e);
                    }
                    org.chromium.net.impl.CronetUrlRequest.this.J();
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public class f implements java.lang.Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                org.chromium.net.impl.VersionSafeCallbacks.h hVar = org.chromium.net.impl.CronetUrlRequest.this.j;
                org.chromium.net.impl.CronetUrlRequest cronetUrlRequest = org.chromium.net.impl.CronetUrlRequest.this;
                hVar.onCanceled(cronetUrlRequest, cronetUrlRequest.J);
            } catch (java.lang.Exception e) {
                org.chromium.net.impl.CronetUrlRequest.this.K("onCanceled", e);
            }
            org.chromium.net.impl.CronetUrlRequest.this.J();
        }
    }

    public class g implements java.lang.Runnable {
        public final /* synthetic */ org.chromium.net.impl.VersionSafeCallbacks.UrlRequestStatusListener a;
        public final /* synthetic */ int b;

        public g(final org.chromium.net.impl.VersionSafeCallbacks.UrlRequestStatusListener val$listener, final int val$loadState) {
            this.a = val$listener;
            this.b = val$loadState;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(v50.K1.a(this.b));
        }
    }

    public class h implements java.lang.Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i50.C1030i c1030iA = i50.C1030i.a("CronetUrlRequest#onNativeAdapterDestroyed running callback");
            try {
                try {
                    org.chromium.net.impl.VersionSafeCallbacks.h hVar = org.chromium.net.impl.CronetUrlRequest.this.j;
                    org.chromium.net.impl.CronetUrlRequest cronetUrlRequest = org.chromium.net.impl.CronetUrlRequest.this;
                    hVar.onFailed(cronetUrlRequest, cronetUrlRequest.J, org.chromium.net.impl.CronetUrlRequest.this.L);
                } catch (java.lang.Exception e) {
                    org.chromium.net.impl.CronetUrlRequest.this.K("onFailed", e);
                }
                org.chromium.net.impl.CronetUrlRequest.this.J();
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

    public interface i {
        @Mw.i("CronetURLRequestAdapter")
        void a(long nativePtr);

        @Mw.i("CronetURLRequestAdapter")
        boolean b(long nativePtr, java.nio.ByteBuffer byteBuffer, int position, int capacity);

        @Mw.i("CronetURLRequestAdapter")
        void c(long nativePtr, org.chromium.net.impl.VersionSafeCallbacks.UrlRequestStatusListener listener);

        @Mw.i("CronetURLRequestAdapter")
        boolean d(long nativePtr, java.lang.String method);

        @Mw.i("CronetURLRequestAdapter")
        boolean e(long nativePtr, java.lang.String pathGroupOrPolicyId, int policyFlags, boolean safeReplayAllowed, int policyVersion, boolean excludeStreamStallDetector, java.lang.String excludeReason);

        long f(org.chromium.net.impl.CronetUrlRequest self, long urlRequestContextAdapter, java.lang.String url, int priority, boolean disableCache, boolean disableConnectionMigration, boolean trafficStatsTagSet, int trafficStatsTag, boolean trafficStatsUidSet, int trafficStatsUid, int idempotency, byte[] dictionarySha256Hash, java.nio.ByteBuffer dictionary, int dictionaryPosition, int dictionaryCapacity, java.lang.String dictionaryId, long networkHandle);

        @Mw.i("CronetURLRequestAdapter")
        boolean g(long nativePtr, java.lang.String name, java.lang.String value);

        @Mw.i("CronetURLRequestAdapter")
        void h(long nativePtr);

        @Mw.i("CronetURLRequestAdapter")
        void i(long nativePtr, boolean sendOnCanceled);
    }

    public final class j implements java.lang.Runnable {
        public java.nio.ByteBuffer a;

        @Override // java.lang.Runnable
        public void run() {
            org.chromium.net.impl.CronetUrlRequest.this.x();
            java.nio.ByteBuffer byteBuffer = this.a;
            this.a = null;
            try {
                synchronized (org.chromium.net.impl.CronetUrlRequest.this.f) {
                    try {
                        if (org.chromium.net.impl.CronetUrlRequest.this.F()) {
                            return;
                        }
                        org.chromium.net.impl.CronetUrlRequest.this.e = true;
                        org.chromium.net.impl.VersionSafeCallbacks.h hVar = org.chromium.net.impl.CronetUrlRequest.this.j;
                        org.chromium.net.impl.CronetUrlRequest cronetUrlRequest = org.chromium.net.impl.CronetUrlRequest.this;
                        hVar.onReadCompleted(cronetUrlRequest, cronetUrlRequest.J, byteBuffer);
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
            } catch (java.lang.Exception e) {
                org.chromium.net.impl.CronetUrlRequest.this.L(e);
            }
        }

        public j() {
        }
    }

    public CronetUrlRequest(org.chromium.net.impl.CronetUrlRequestContext requestContext, java.lang.String url, int priority, org.chromium.net.D0.b callback, java.util.concurrent.Executor executor, java.util.Collection<java.lang.Object> requestAnnotations, boolean disableCache, boolean disableConnectionMigration, boolean allowDirectExecutor, boolean trafficStatsTagSet, int trafficStatsTag, boolean trafficStatsUidSet, int trafficStatsUid, org.chromium.net.t0.a requestFinishedListener, int idempotency, long networkHandle, java.lang.String method, java.util.ArrayList<java.util.Map.Entry<java.lang.String, java.lang.String>> requestHeaders, org.chromium.net.A0 uploadDataProvider, java.util.concurrent.Executor uploadDataProviderExecutor, byte[] dictionarySha256Hash, java.nio.ByteBuffer dictionary, @i.O java.lang.String dictionaryId, @i.Q java.lang.String h3StreamStallPathGroupOrPolicyId, int h3StreamStallPolicyFlags, boolean h3StreamStallSafeReplayAllowed, int h3StreamStallPolicyVersion, boolean h3StreamStallExclude, @i.O java.lang.String h3StreamStallExcludeReason) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.i = arrayList;
        java.util.Objects.requireNonNull(url, "URL is required");
        java.util.Objects.requireNonNull(callback, "Listener is required");
        java.util.Objects.requireNonNull(executor, "Executor is required");
        java.util.Objects.requireNonNull(dictionaryId, "Dictionary ID is expect to be an empty string if not specified");
        this.a = allowDirectExecutor;
        this.g = requestContext;
        this.H = requestContext.P();
        this.k = url;
        arrayList.add(url);
        this.l = A(priority);
        this.j = new org.chromium.net.impl.VersionSafeCallbacks.h(callback);
        this.h = executor;
        this.p = requestAnnotations;
        this.q = disableCache;
        this.r = disableConnectionMigration;
        this.s = trafficStatsTagSet;
        this.t = trafficStatsTag;
        this.u = trafficStatsUidSet;
        this.v = trafficStatsUid;
        this.w = requestFinishedListener != null ? new org.chromium.net.impl.VersionSafeCallbacks.f(requestFinishedListener) : null;
        this.x = dictionarySha256Hash;
        this.y = dictionary;
        this.z = dictionaryId;
        this.A = h3StreamStallPathGroupOrPolicyId;
        this.B = h3StreamStallPolicyFlags;
        this.C = h3StreamStallSafeReplayAllowed;
        this.D = h3StreamStallPolicyVersion;
        this.E = h3StreamStallExclude;
        java.util.Objects.requireNonNull(h3StreamStallExcludeReason, "H3 stream stall exclude reason is required");
        this.F = h3StreamStallExcludeReason;
        this.m = z(idempotency);
        this.G = networkHandle;
        this.n = method;
        this.o = java.util.Collections.unmodifiableList(new java.util.ArrayList(requestHeaders));
        this.I = uploadDataProvider != null ? new org.chromium.net.impl.CronetUploadDataStream(uploadDataProvider, uploadDataProviderExecutor, this) : null;
    }

    public static int A(int priority) {
        if (priority == 0) {
            return 1;
        }
        if (priority == 1) {
            return 2;
        }
        if (priority != 2) {
            return priority != 4 ? 4 : 5;
        }
        return 3;
    }

    public static /* synthetic */ void H(java.lang.String str, java.lang.Runnable runnable) {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUrlRequest#postTaskToExecutor " + str + " running callback");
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

    public static int z(int idempotency) {
        int i2 = 1;
        if (idempotency != 1) {
            i2 = 2;
            if (idempotency != 2) {
                return 0;
            }
        }
        return i2;
    }

    @javax.annotation.concurrent.GuardedBy("mUrlRequestAdapterLock")
    public final void B(int finishedReason) {
        this.K = finishedReason;
        if (this.b == 0) {
            return;
        }
        this.g.Z();
        org.chromium.net.impl.q.j().i(this.b, finishedReason == 2);
        this.b = 0L;
    }

    public final void C(final org.chromium.net.AbstractC1306t exception) {
        synchronized (this.f) {
            try {
                if (F()) {
                    return;
                }
                this.L = exception;
                B(1);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public org.chromium.net.impl.CronetMetrics D() {
        return this.M;
    }

    public long E() {
        long j2;
        synchronized (this.f) {
            j2 = this.b;
        }
        return j2;
    }

    @javax.annotation.concurrent.GuardedBy("mUrlRequestAdapterLock")
    public final boolean F() {
        return this.c && this.b == 0;
    }

    public final /* synthetic */ void G() {
        this.g.a0();
    }

    public final int I(int errorCode) {
        switch (errorCode) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            case 9:
                return 9;
            case 10:
                return 10;
            case 11:
                return 11;
            default:
                f50.C0909l0.b(org.chromium.net.impl.CronetUrlRequestContext.S, "Unknown error code: " + errorCode);
                return errorCode;
        }
    }

    public final void J() {
        v50.G1 g1 = new v50.G1(new java.lang.Runnable() { // from class: v50.l1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.G();
            }
        });
        try {
            if (this.M == null) {
                throw new java.lang.IllegalStateException("The metrics should have been initialized.");
            }
            try {
                this.H.e(this.g.Q(), w());
            } catch (java.lang.RuntimeException e2) {
                f50.C0909l0.o(org.chromium.net.impl.CronetUrlRequestContext.S, "Error while trying to log CronetTrafficInfo: ", e2);
            }
            this.g.f0(new v50.H1(this.k, this.p, this.M, this.K, this.J, this.L), g1, this.w);
        } finally {
            g1.a();
        }
    }

    public final void K(java.lang.String method, java.lang.Exception e2) {
        this.R = true;
        f50.C0909l0.o(org.chromium.net.impl.CronetUrlRequestContext.S, "Exception in " + method + " method", e2);
    }

    public final void L(java.lang.Exception e2) {
        this.Q++;
        v50.S0 s0 = new v50.S0("Exception received from UrlRequest.Callback", e2);
        f50.C0909l0.o(org.chromium.net.impl.CronetUrlRequestContext.S, "Exception in CalledByNative method", e2);
        C(s0);
    }

    public void M(java.lang.Throwable e2) {
        v50.S0 s0 = new v50.S0("Exception received from UploadDataProvider", e2);
        f50.C0909l0.o(org.chromium.net.impl.CronetUrlRequestContext.S, "Exception in upload method", e2);
        C(s0);
    }

    public final void N(final java.lang.Runnable task, final java.lang.String name) {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUrlRequest#postTaskToExecutor " + name);
        try {
            try {
                this.h.execute(new java.lang.Runnable() { // from class: v50.k1
                    @Override // java.lang.Runnable
                    public final void run() {
                        org.chromium.net.impl.CronetUrlRequest.H(name, task);
                    }
                });
            } catch (java.util.concurrent.RejectedExecutionException e2) {
                f50.C0909l0.o(org.chromium.net.impl.CronetUrlRequestContext.S, "Exception posting task to executor", e2);
                C(new v50.C1682b1("Exception posting task to executor", e2));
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

    public final org.chromium.net.impl.y O(int httpStatusCode, java.lang.String httpStatusText, java.lang.String[] headers, boolean wasCached, java.lang.String negotiatedProtocol, java.lang.String proxyServer, long receivedByteCount) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i2 = 0; i2 < headers.length; i2 += 2) {
            arrayList.add(new java.util.AbstractMap.SimpleImmutableEntry(headers[i2], headers[i2 + 1]));
        }
        return new org.chromium.net.impl.y(new java.util.ArrayList(this.i), httpStatusCode, httpStatusText, arrayList, wasCached, negotiatedProtocol, proxyServer, receivedByteCount);
    }

    public void P(java.lang.Runnable onDestroyedCallbackForTesting) {
        synchronized (this.f) {
            this.T = onDestroyedCallbackForTesting;
        }
    }

    public void Q(java.lang.Runnable onDestroyedUploadCallbackForTesting) {
        this.I.A(onDestroyedUploadCallbackForTesting);
    }

    @javax.annotation.concurrent.GuardedBy("mUrlRequestAdapterLock")
    public final void R() {
        org.chromium.net.impl.q.j().a(this.b);
    }

    @Override // org.chromium.net.D0
    public void a() {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUrlRequest#cancel");
        try {
            synchronized (this.f) {
                if (!F() && this.c) {
                    B(2);
                    if (c1030iA != null) {
                        c1030iA.close();
                        return;
                    }
                    return;
                }
                if (c1030iA != null) {
                    c1030iA.close();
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

    @Override // org.chromium.net.D0
    public void b() {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUrlRequest#followRedirect");
        try {
            synchronized (this.f) {
                if (!this.d) {
                    throw new java.lang.IllegalStateException("No redirect to follow.");
                }
                this.d = false;
                if (F()) {
                    if (c1030iA != null) {
                        c1030iA.close();
                    }
                } else {
                    org.chromium.net.impl.q.j().h(this.b);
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

    @Override // org.chromium.net.D0
    public void c(org.chromium.net.D0.e unsafeListener) {
        org.chromium.net.impl.VersionSafeCallbacks.UrlRequestStatusListener urlRequestStatusListener = new org.chromium.net.impl.VersionSafeCallbacks.UrlRequestStatusListener(unsafeListener);
        synchronized (this.f) {
            try {
                if (this.b != 0) {
                    org.chromium.net.impl.q.j().c(this.b, urlRequestStatusListener);
                } else {
                    N(new org.chromium.net.impl.CronetUrlRequest.b(urlRequestStatusListener), "getStatus");
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.chromium.net.D0
    public boolean d() {
        boolean zF;
        synchronized (this.f) {
            zF = F();
        }
        return zF;
    }

    @Override // org.chromium.net.D0
    public void e(java.nio.ByteBuffer buffer) {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUrlRequest#read");
        try {
            v50.E1.b(buffer);
            v50.E1.a(buffer);
            synchronized (this.f) {
                if (!this.e) {
                    throw new java.lang.IllegalStateException("Unexpected read attempt.");
                }
                this.e = false;
                if (F()) {
                    if (c1030iA != null) {
                        c1030iA.close();
                    }
                } else {
                    if (!org.chromium.net.impl.q.j().b(this.b, buffer, buffer.position(), buffer.limit())) {
                        this.e = true;
                        throw new java.lang.IllegalArgumentException("Unable to call native read");
                    }
                    this.P++;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [org.chromium.net.impl.CronetUrlRequest$i] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [org.chromium.net.impl.CronetUrlRequest] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [org.chromium.net.impl.CronetUrlRequest] */
    @Override // org.chromium.net.D0
    public void f() throws java.lang.Throwable {
        java.lang.Object obj;
        ?? r2;
        i50.C1030i c1030iA = i50.C1030i.a("CronetUrlRequest#start");
        try {
            java.lang.Object obj2 = this.f;
            try {
                synchronized (obj2) {
                    try {
                        y();
                        try {
                            ?? J = org.chromium.net.impl.q.j();
                            long jR = this.g.R();
                            java.lang.String str = this.k;
                            int i2 = this.l;
                            boolean z = this.q;
                            boolean z2 = this.r;
                            boolean z3 = this.s;
                            int i3 = this.t;
                            boolean z4 = this.u;
                            int i4 = this.v;
                            int i5 = this.m;
                            byte[] bArr = this.x;
                            try {
                                java.nio.ByteBuffer byteBuffer = this.y;
                                int iPosition = byteBuffer != null ? byteBuffer.position() : 0;
                                java.nio.ByteBuffer byteBuffer2 = this.y;
                                r2 = this;
                                obj = obj2;
                                try {
                                    try {
                                        r2.b = J.f(r2, jR, str, i2, z, z2, z3, i3, z4, i4, i5, bArr, byteBuffer, iPosition, byteBuffer2 != null ? byteBuffer2.limit() : 0, this.z, this.G);
                                        r2.g.b0();
                                        try {
                                            if (!r2.E || r2.A != null) {
                                                if (!org.chromium.net.impl.q.j().e(r2.b, r2.A, r2.B, r2.C, r2.D, r2.E, r2.F)) {
                                                    throw new java.lang.IllegalArgumentException("Invalid H3 stream stalled request policy");
                                                }
                                            }
                                            if (!org.chromium.net.impl.q.j().d(r2.b, r2.n)) {
                                                throw new java.lang.IllegalArgumentException("Invalid http method " + r2.n);
                                            }
                                            boolean z5 = false;
                                            for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : r2.o) {
                                                if (entry.getKey().equalsIgnoreCase("Content-Type") && !entry.getValue().isEmpty()) {
                                                    z5 = true;
                                                }
                                                if (!org.chromium.net.impl.q.j().g(r2.b, entry.getKey(), entry.getValue())) {
                                                    throw new java.lang.IllegalArgumentException("Invalid header with headername: " + entry.getKey());
                                                }
                                            }
                                            org.chromium.net.impl.CronetUploadDataStream cronetUploadDataStream = r2.I;
                                            if (cronetUploadDataStream == null) {
                                                r2.c = true;
                                                R();
                                                if (c1030iA != null) {
                                                    c1030iA.close();
                                                    return;
                                                }
                                                return;
                                            }
                                            if (!z5) {
                                                throw new java.lang.IllegalArgumentException("Requests with upload data must have a Content-Type.");
                                            }
                                            r2.c = true;
                                            cronetUploadDataStream.z(new org.chromium.net.impl.CronetUrlRequest.a(), "CronetUrlRequest#start");
                                            if (c1030iA != null) {
                                                c1030iA.close();
                                            }
                                        } catch (java.lang.RuntimeException e2) {
                                            e = e2;
                                            r2.B(J);
                                            r2.g.a0();
                                            throw e;
                                        }
                                    } catch (java.lang.RuntimeException e3) {
                                        e = e3;
                                        r2 = r2;
                                        J = 1;
                                        r2.B(J);
                                        r2.g.a0();
                                        throw e;
                                    }
                                } catch (java.lang.RuntimeException e4) {
                                    e = e4;
                                    J = 1;
                                    r2 = this;
                                } catch (java.lang.Throwable th) {
                                    th = th;
                                    try {
                                        throw th;
                                    } catch (java.lang.Throwable th2) {
                                        th = th2;
                                        java.lang.Throwable th3 = th;
                                        if (c1030iA == null) {
                                            throw th3;
                                        }
                                        try {
                                            c1030iA.close();
                                            throw th3;
                                        } catch (java.lang.Throwable th4) {
                                            th3.addSuppressed(th4);
                                            throw th3;
                                        }
                                    }
                                }
                            } catch (java.lang.RuntimeException e5) {
                                e = e5;
                                r2 = this;
                            } catch (java.lang.Throwable th5) {
                                th = th5;
                                obj = obj2;
                            }
                        } catch (java.lang.RuntimeException e6) {
                            e = e6;
                            r2 = this;
                        }
                    } catch (java.lang.Throwable th6) {
                        th = th6;
                        obj = obj2;
                    }
                }
            } catch (java.lang.Throwable th7) {
                th = th7;
            }
        } catch (java.lang.Throwable th8) {
            th = th8;
        }
    }

    @internal.org.jni_zero.CalledByNative
    public final void onCanceled() {
        if (this.M == null) {
            this.M = org.chromium.net.impl.CronetMetrics.t();
        }
        N(new org.chromium.net.impl.CronetUrlRequest.f(), "onCanceled");
    }

    @internal.org.jni_zero.CalledByNative
    public final void onError(int errorCode, int nativeError, int nativeQuicError, int source, java.lang.String errorString, long receivedByteCount) {
        org.chromium.net.impl.y yVar = this.J;
        if (yVar != null) {
            yVar.k(receivedByteCount);
        }
        if (errorCode == 10 || nativeQuicError != 0) {
            C(new v50.F1("Exception in CronetUrlRequest: " + errorString, errorCode, nativeError, nativeQuicError, source));
            return;
        }
        C(new v50.D1("Exception in CronetUrlRequest: " + errorString, I(errorCode), nativeError));
    }

    @internal.org.jni_zero.CalledByNative
    public final void onMetricsCollected(long requestStartMs, long dnsStartMs, long dnsEndMs, long connectStartMs, long connectEndMs, long sslStartMs, long sslEndMs, long sendingStartMs, long sendingEndMs, long pushStartMs, long pushEndMs, long responseStartMs, long requestEndMs, boolean socketReused, long sentByteCount, long receivedByteCount, boolean quicConnectionMigrationAttempted, boolean quicConnectionMigrationSuccessful) {
        if (this.M != null) {
            throw new java.lang.IllegalStateException("Metrics collection should only happen once.");
        }
        this.M = new org.chromium.net.impl.CronetMetrics(requestStartMs, dnsStartMs, dnsEndMs, connectStartMs, connectEndMs, sslStartMs, sslEndMs, sendingStartMs, sendingEndMs, pushStartMs, pushEndMs, responseStartMs, requestEndMs, socketReused, sentByteCount, receivedByteCount);
        this.N = quicConnectionMigrationAttempted;
        this.O = quicConnectionMigrationSuccessful;
    }

    @internal.org.jni_zero.CalledByNative
    public final void onNativeAdapterDestroyed() {
        i50.C1030i c1030iA = i50.C1030i.a("CronetUrlRequest#onNativeAdapterDestroyed");
        try {
            synchronized (this.f) {
                try {
                    java.lang.Runnable runnable = this.T;
                    if (runnable != null) {
                        runnable.run();
                    }
                    if (this.L == null) {
                        if (c1030iA != null) {
                            c1030iA.close();
                            return;
                        }
                        return;
                    }
                    if (this.M == null) {
                        this.M = org.chromium.net.impl.CronetMetrics.t();
                    }
                    org.chromium.net.impl.CronetUrlRequest.h hVar = new org.chromium.net.impl.CronetUrlRequest.h();
                    i50.C1030i c1030iA2 = i50.C1030i.a("CronetUrlRequest#onNativeAdapterDestroyed scheduling callback");
                    try {
                        try {
                            this.h.execute(hVar);
                        } catch (java.util.concurrent.RejectedExecutionException e2) {
                            f50.C0909l0.o(org.chromium.net.impl.CronetUrlRequestContext.S, "Exception posting task to executor", e2);
                        }
                        if (c1030iA2 != null) {
                            c1030iA2.close();
                        }
                        if (c1030iA != null) {
                            c1030iA.close();
                        }
                    } finally {
                    }
                } finally {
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

    @internal.org.jni_zero.CalledByNative
    public final void onReadCompleted(final java.nio.ByteBuffer byteBuffer, int bytesRead, int initialPosition, int initialLimit, long receivedByteCount) {
        this.J.k(receivedByteCount);
        if (byteBuffer.position() != initialPosition || byteBuffer.limit() != initialLimit) {
            C(new v50.C1682b1("ByteBuffer modified externally during read", null));
            return;
        }
        if (this.S == null) {
            this.S = new org.chromium.net.impl.CronetUrlRequest.j();
        }
        org.chromium.net.impl.CronetUrlRequest.j jVar = this.S;
        jVar.a = byteBuffer;
        N(jVar, "onReadCompleted");
    }

    @internal.org.jni_zero.CalledByNative
    public final void onRedirectReceived(final java.lang.String newLocation, int httpStatusCode, java.lang.String httpStatusText, java.lang.String[] headers, boolean wasCached, java.lang.String negotiatedProtocol, java.lang.String proxyServer, long receivedByteCount) {
        org.chromium.net.impl.y yVarO = O(httpStatusCode, httpStatusText, headers, wasCached, negotiatedProtocol, proxyServer, receivedByteCount);
        this.i.add(newLocation);
        N(new org.chromium.net.impl.CronetUrlRequest.c(yVarO, newLocation), "onRedirectReceived");
    }

    @internal.org.jni_zero.CalledByNative
    public final void onResponseStarted(int httpStatusCode, java.lang.String httpStatusText, java.lang.String[] headers, boolean wasCached, java.lang.String negotiatedProtocol, java.lang.String proxyServer, long receivedByteCount) {
        this.J = O(httpStatusCode, httpStatusText, headers, wasCached, negotiatedProtocol, proxyServer, receivedByteCount);
        N(new org.chromium.net.impl.CronetUrlRequest.d(), "onResponseStarted");
    }

    @internal.org.jni_zero.CalledByNative
    public final void onStatus(final org.chromium.net.impl.VersionSafeCallbacks.UrlRequestStatusListener listener, final int loadState) {
        N(new org.chromium.net.impl.CronetUrlRequest.g(listener, loadState), "onStatus");
    }

    @internal.org.jni_zero.CalledByNative
    public final void onSucceeded(long receivedByteCount) {
        this.J.k(receivedByteCount);
        N(new org.chromium.net.impl.CronetUrlRequest.e(), "onSucceeded");
    }

    @i.Y(26)
    public final org.chromium.net.impl.k.e w() {
        java.util.Map<java.lang.String, java.util.List<java.lang.String>> mapEmptyMap;
        boolean zJ;
        int i2;
        java.lang.String str;
        long jA;
        long jMax;
        long jB;
        long jMax2;
        int iA;
        int i3;
        int iD;
        org.chromium.net.impl.k.e.a aVar;
        org.chromium.net.impl.y yVar = this.J;
        if (yVar != null) {
            mapEmptyMap = yVar.a();
            java.lang.String strE = this.J.e();
            int iC = this.J.c();
            zJ = this.J.j();
            str = strE;
            i2 = iC;
        } else {
            mapEmptyMap = java.util.Collections.emptyMap();
            zJ = false;
            i2 = 0;
            str = "";
        }
        long jLongValue = this.M.m().longValue();
        if (zJ && jLongValue == 0) {
            jA = 0;
            jMax = 0;
        } else {
            jA = org.chromium.net.impl.n.a(this.o);
            jMax = java.lang.Math.max(0L, jLongValue - jA);
        }
        long jLongValue2 = this.M.g().longValue();
        if (zJ && jLongValue2 == 0) {
            jB = 0;
            jMax2 = 0;
        } else {
            jB = org.chromium.net.impl.n.b(mapEmptyMap);
            jMax2 = java.lang.Math.max(0L, jLongValue2 - jB);
        }
        java.time.Duration durationOfSeconds = (this.M.i() == null || this.M.j() == null) ? java.time.Duration.ofSeconds(0L) : java.time.Duration.ofMillis(this.M.j().getTime() - this.M.i().getTime());
        java.time.Duration durationOfSeconds2 = (this.M.i() == null || this.M.h() == null) ? java.time.Duration.ofSeconds(0L) : java.time.Duration.ofMillis(this.M.h().getTime() - this.M.i().getTime());
        org.chromium.net.impl.k.e.a aVar2 = org.chromium.net.impl.k.e.a.UNKNOWN;
        org.chromium.net.AbstractC1306t abstractC1306t = this.L;
        if (abstractC1306t instanceof v50.D1) {
            i3 = 0;
            iD = 0;
            iA = ((v50.D1) abstractC1306t).a();
            aVar = org.chromium.net.impl.k.e.a.NETWORK;
        } else if (abstractC1306t instanceof v50.F1) {
            v50.F1 f1 = (v50.F1) abstractC1306t;
            int iA2 = f1.a();
            int iE = f1.e();
            iA = iA2;
            iD = f1.d();
            i3 = iE;
            aVar = org.chromium.net.impl.k.e.a.NETWORK;
        } else {
            if (abstractC1306t != null) {
                aVar2 = org.chromium.net.impl.k.e.a.OTHER;
            }
            iA = 0;
            i3 = 0;
            iD = 0;
            aVar = aVar2;
        }
        boolean z = this.N;
        boolean z2 = this.O;
        org.chromium.net.impl.k.e.b bVarD = org.chromium.net.impl.n.d(this.K);
        int i4 = this.Q;
        int i5 = this.P;
        org.chromium.net.impl.CronetUploadDataStream cronetUploadDataStream = this.I;
        return new org.chromium.net.impl.k.e(jA, jMax, jB, jMax2, i2, durationOfSeconds, durationOfSeconds2, str, z, z2, bVarD, i4, i5, cronetUploadDataStream != null ? cronetUploadDataStream.v() : 0, false, this.R, android.os.Process.myUid(), iA, i3, iD, aVar, this.M.n(), org.chromium.net.impl.ImplVersion.getCronetVersion(), org.chromium.net.impl.u.j0(), org.chromium.net.impl.CronetMetrics.u(this.M.d(), this.M.c(), -1L), org.chromium.net.impl.CronetMetrics.u(this.M.p(), this.M.o(), -1L), org.chromium.net.impl.CronetMetrics.u(this.M.b(), this.M.a(), -1L), org.chromium.net.impl.CronetMetrics.u(this.M.i(), this.M.l(), -1L));
    }

    public void x() {
        if (!this.a && this.g.T(java.lang.Thread.currentThread())) {
            throw new org.chromium.net.K();
        }
    }

    public final void y() {
        synchronized (this.f) {
            try {
                if (this.c || F()) {
                    throw new java.lang.IllegalStateException("Request is already started.");
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
