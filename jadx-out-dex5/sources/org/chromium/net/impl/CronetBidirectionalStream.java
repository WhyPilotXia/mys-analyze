package org.chromium.net.impl;

@Mw.d("cronet")
@i.n0
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class CronetBidirectionalStream extends org.chromium.net.AbstractC1310x {
    public static final /* synthetic */ boolean K = false;

    @javax.annotation.concurrent.GuardedBy("mNativeStreamLock")
    public boolean A;
    public org.chromium.net.impl.CronetMetrics B;
    public boolean C;
    public boolean D;

    @javax.annotation.concurrent.GuardedBy("mNativeStreamLock")
    public long E;
    public org.chromium.net.impl.y H;
    public org.chromium.net.impl.CronetBidirectionalStream.f I;
    public java.lang.Runnable J;
    public java.lang.Runnable a;
    public final org.chromium.net.impl.CronetUrlRequestContext b;
    public final java.util.concurrent.Executor c;
    public final org.chromium.net.impl.VersionSafeCallbacks.b d;
    public final java.lang.String e;
    public final int f;
    public final java.lang.String g;
    public final java.lang.String[] h;
    public final boolean i;
    public final java.util.Collection<java.lang.Object> j;
    public final boolean k;
    public final int l;
    public final boolean m;
    public final int n;
    public final long o;
    public final org.chromium.net.impl.k p;
    public v50.G1 q;
    public org.chromium.net.AbstractC1306t r;
    public int s;
    public int t;
    public int u;
    public boolean v;

    @javax.annotation.concurrent.GuardedBy("mNativeStreamLock")
    public boolean z;
    public final java.lang.Object w = new java.lang.Object();

    @javax.annotation.concurrent.GuardedBy("mNativeStreamLock")
    public int F = 0;

    @javax.annotation.concurrent.GuardedBy("mNativeStreamLock")
    public int G = 0;

    @javax.annotation.concurrent.GuardedBy("mNativeStreamLock")
    public final java.util.ArrayList<java.nio.ByteBuffer> x = new java.util.ArrayList<>();

    @javax.annotation.concurrent.GuardedBy("mNativeStreamLock")
    public final java.util.ArrayDeque<java.nio.ByteBuffer> y = new java.util.ArrayDeque<>();

    public class a implements java.lang.Runnable {
        public final /* synthetic */ boolean a;

        public a(final boolean val$requestHeadersSent) {
            this.a = val$requestHeadersSent;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (org.chromium.net.impl.CronetBidirectionalStream.this.w) {
                try {
                    if (org.chromium.net.impl.CronetBidirectionalStream.this.N()) {
                        return;
                    }
                    org.chromium.net.impl.CronetBidirectionalStream.this.A = this.a;
                    org.chromium.net.impl.CronetBidirectionalStream.this.F = 2;
                    if (org.chromium.net.impl.CronetBidirectionalStream.E(org.chromium.net.impl.CronetBidirectionalStream.this.g) || !org.chromium.net.impl.CronetBidirectionalStream.this.A) {
                        org.chromium.net.impl.CronetBidirectionalStream.this.G = 8;
                    } else {
                        org.chromium.net.impl.CronetBidirectionalStream.this.G = 10;
                    }
                    try {
                        org.chromium.net.impl.CronetBidirectionalStream.this.d.f(org.chromium.net.impl.CronetBidirectionalStream.this);
                    } catch (java.lang.Exception e) {
                        org.chromium.net.impl.CronetBidirectionalStream.this.W(e);
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public class b implements java.lang.Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (org.chromium.net.impl.CronetBidirectionalStream.this.w) {
                try {
                    if (org.chromium.net.impl.CronetBidirectionalStream.this.N()) {
                        return;
                    }
                    org.chromium.net.impl.CronetBidirectionalStream.this.F = 2;
                    try {
                        org.chromium.net.impl.VersionSafeCallbacks.b bVar = org.chromium.net.impl.CronetBidirectionalStream.this.d;
                        org.chromium.net.impl.CronetBidirectionalStream cronetBidirectionalStream = org.chromium.net.impl.CronetBidirectionalStream.this;
                        bVar.d(cronetBidirectionalStream, cronetBidirectionalStream.H);
                    } catch (java.lang.Exception e) {
                        org.chromium.net.impl.CronetBidirectionalStream.this.W(e);
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public class c implements java.lang.Runnable {
        public final /* synthetic */ org.chromium.net.E0.a a;

        public c(final org.chromium.net.E0.a val$trailersBlock) {
            this.a = val$trailersBlock;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (org.chromium.net.impl.CronetBidirectionalStream.this.w) {
                try {
                    if (org.chromium.net.impl.CronetBidirectionalStream.this.N()) {
                        return;
                    }
                    try {
                        org.chromium.net.impl.VersionSafeCallbacks.b bVar = org.chromium.net.impl.CronetBidirectionalStream.this.d;
                        org.chromium.net.impl.CronetBidirectionalStream cronetBidirectionalStream = org.chromium.net.impl.CronetBidirectionalStream.this;
                        bVar.e(cronetBidirectionalStream, cronetBidirectionalStream.H, this.a);
                    } catch (java.lang.Exception e) {
                        org.chromium.net.impl.CronetBidirectionalStream.this.W(e);
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public class d implements java.lang.Runnable {
        public final /* synthetic */ org.chromium.net.AbstractC1306t a;

        public d(final org.chromium.net.AbstractC1306t val$exception) {
            this.a = val$exception;
        }

        @Override // java.lang.Runnable
        public void run() {
            org.chromium.net.impl.CronetBidirectionalStream.this.G(this.a);
        }
    }

    public interface e {
        @Mw.i("CronetBidirectionalStreamAdapter")
        void a(long nativePtr);

        @Mw.i("CronetBidirectionalStreamAdapter")
        boolean b(long nativePtr, java.nio.ByteBuffer byteBuffer, int position, int limit);

        @Mw.i("CronetBidirectionalStreamAdapter")
        boolean c(long nativePtr, java.nio.ByteBuffer[] buffers, int[] positions, int[] limits, boolean endOfStream);

        @Mw.i("CronetBidirectionalStreamAdapter")
        int d(long nativePtr, java.lang.String url, int priority, java.lang.String method, java.lang.String[] headers, boolean endOfStream);

        long e(org.chromium.net.impl.CronetBidirectionalStream self, long urlRequestContextAdapter, boolean sendRequestHeadersAutomatically, boolean trafficStatsTagSet, int trafficStatsTag, boolean trafficStatsUidSet, int trafficStatsUid, long networkHandle);

        @Mw.i("CronetBidirectionalStreamAdapter")
        void f(long nativePtr);
    }

    public final class f implements java.lang.Runnable {
        public java.nio.ByteBuffer a;
        public boolean b;

        @Override // java.lang.Runnable
        public void run() {
            try {
                java.nio.ByteBuffer byteBuffer = this.a;
                this.a = null;
                synchronized (org.chromium.net.impl.CronetBidirectionalStream.this.w) {
                    try {
                        if (org.chromium.net.impl.CronetBidirectionalStream.this.N()) {
                            return;
                        }
                        boolean z = false;
                        if (this.b) {
                            org.chromium.net.impl.CronetBidirectionalStream.this.F = 4;
                            if (org.chromium.net.impl.CronetBidirectionalStream.this.G == 10) {
                                z = true;
                            }
                        } else {
                            org.chromium.net.impl.CronetBidirectionalStream.this.F = 2;
                        }
                        org.chromium.net.impl.VersionSafeCallbacks.b bVar = org.chromium.net.impl.CronetBidirectionalStream.this.d;
                        org.chromium.net.impl.CronetBidirectionalStream cronetBidirectionalStream = org.chromium.net.impl.CronetBidirectionalStream.this;
                        bVar.c(cronetBidirectionalStream, cronetBidirectionalStream.H, byteBuffer, this.b);
                        if (z) {
                            org.chromium.net.impl.CronetBidirectionalStream.this.U();
                        }
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
            } catch (java.lang.Exception e) {
                org.chromium.net.impl.CronetBidirectionalStream.this.W(e);
            }
        }

        public f() {
        }
    }

    public final class g implements java.lang.Runnable {
        public java.nio.ByteBuffer a;
        public final boolean b;

        public g(java.nio.ByteBuffer buffer, boolean endOfStream) {
            this.a = buffer;
            this.b = endOfStream;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                java.nio.ByteBuffer byteBuffer = this.a;
                this.a = null;
                synchronized (org.chromium.net.impl.CronetBidirectionalStream.this.w) {
                    try {
                        if (org.chromium.net.impl.CronetBidirectionalStream.this.N()) {
                            return;
                        }
                        boolean z = false;
                        if (this.b) {
                            org.chromium.net.impl.CronetBidirectionalStream.this.G = 10;
                            if (org.chromium.net.impl.CronetBidirectionalStream.this.F == 4) {
                                z = true;
                            }
                        }
                        org.chromium.net.impl.VersionSafeCallbacks.b bVar = org.chromium.net.impl.CronetBidirectionalStream.this.d;
                        org.chromium.net.impl.CronetBidirectionalStream cronetBidirectionalStream = org.chromium.net.impl.CronetBidirectionalStream.this;
                        bVar.h(cronetBidirectionalStream, cronetBidirectionalStream.H, byteBuffer, this.b);
                        if (z) {
                            org.chromium.net.impl.CronetBidirectionalStream.this.U();
                        }
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
            } catch (java.lang.Exception e) {
                org.chromium.net.impl.CronetBidirectionalStream.this.W(e);
            }
        }
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface h {
        public static final int X8 = 0;
        public static final int Y8 = 1;
        public static final int Z8 = 2;
        public static final int a9 = 3;
        public static final int b9 = 4;
        public static final int c9 = 5;
        public static final int d9 = 6;
        public static final int e9 = 7;
        public static final int f9 = 8;
        public static final int g9 = 9;
        public static final int h9 = 10;
        public static final int i9 = 11;
    }

    public CronetBidirectionalStream(org.chromium.net.impl.CronetUrlRequestContext requestContext, java.lang.String url, int priority, org.chromium.net.AbstractC1285d.b callback, java.util.concurrent.Executor executor, java.lang.String httpMethod, java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> requestHeaders, boolean delayRequestHeadersUntilNextFlush, java.util.Collection<java.lang.Object> requestAnnotations, boolean trafficStatsTagSet, int trafficStatsTag, boolean trafficStatsUidSet, int trafficStatsUid, long networkHandle) {
        this.b = requestContext;
        this.e = url;
        this.f = C(priority);
        this.d = new org.chromium.net.impl.VersionSafeCallbacks.b(callback);
        this.c = executor;
        this.g = httpMethod;
        this.h = c0(requestHeaders);
        this.i = delayRequestHeadersUntilNextFlush;
        this.j = requestAnnotations;
        this.k = trafficStatsTagSet;
        this.l = trafficStatsTag;
        this.m = trafficStatsUidSet;
        this.n = trafficStatsUid;
        this.o = networkHandle;
        this.p = requestContext.P();
    }

    public static int C(int priority) {
        if (priority == 0) {
            return 1;
        }
        if (priority == 1) {
            return 2;
        }
        if (priority == 2) {
            return 3;
        }
        if (priority == 3) {
            return 4;
        }
        if (priority == 4) {
            return 5;
        }
        throw new java.lang.IllegalArgumentException("Invalid stream priority.");
    }

    public static boolean E(java.lang.String methodName) {
        return (methodName.equals("GET") || methodName.equals("HEAD")) ? false : true;
    }

    public static java.util.ArrayList<java.util.Map.Entry<java.lang.String, java.lang.String>> M(java.lang.String[] headers) {
        java.util.ArrayList<java.util.Map.Entry<java.lang.String, java.lang.String>> arrayList = new java.util.ArrayList<>(headers.length / 2);
        for (int i = 0; i < headers.length; i += 2) {
            arrayList.add(new java.util.AbstractMap.SimpleImmutableEntry(headers[i], headers[i + 1]));
        }
        return arrayList;
    }

    public static /* synthetic */ void T(java.lang.String str, java.lang.Runnable runnable) {
        i50.C1030i c1030iA = i50.C1030i.a("CronetBidirectionalStream#postTaskToExecutor " + str + " running callback");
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

    public static java.lang.String[] c0(java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> headersList) {
        java.lang.String[] strArr = new java.lang.String[headersList.size() * 2];
        int i = 0;
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : headersList) {
            int i2 = i + 1;
            strArr[i] = entry.getKey();
            i += 2;
            strArr[i2] = entry.getValue();
        }
        return strArr;
    }

    public final org.chromium.net.impl.k.e B(int finishedReason, boolean quicConnectionMigrationAttempted, boolean quicConnectionMigrationSuccessful) {
        java.util.Map<java.lang.String, java.util.List<java.lang.String>> mapEmptyMap;
        boolean zJ;
        int i;
        java.lang.String str;
        long jC;
        long jMax;
        long jB;
        long jMax2;
        int iE;
        int iD;
        org.chromium.net.impl.k.e.a aVar;
        org.chromium.net.impl.y yVar = this.H;
        int iA = 0;
        if (yVar != null) {
            mapEmptyMap = yVar.a();
            java.lang.String strE = this.H.e();
            int iC = this.H.c();
            zJ = this.H.j();
            str = strE;
            i = iC;
        } else {
            mapEmptyMap = java.util.Collections.emptyMap();
            zJ = false;
            i = 0;
            str = "";
        }
        long jLongValue = this.B.m().longValue();
        if (zJ && jLongValue == 0) {
            jC = 0;
            jMax = 0;
        } else {
            jC = org.chromium.net.impl.n.c(this.h);
            jMax = java.lang.Math.max(0L, jLongValue - jC);
        }
        long jLongValue2 = this.B.g().longValue();
        if (zJ && jLongValue2 == 0) {
            jB = 0;
            jMax2 = 0;
        } else {
            jB = org.chromium.net.impl.n.b(mapEmptyMap);
            jMax2 = java.lang.Math.max(0L, jLongValue2 - jB);
        }
        java.time.Duration durationOfSeconds = (this.B.i() == null || this.B.j() == null) ? java.time.Duration.ofSeconds(0L) : java.time.Duration.ofMillis(this.B.j().getTime() - this.B.i().getTime());
        java.time.Duration durationOfSeconds2 = (this.B.i() == null || this.B.h() == null) ? java.time.Duration.ofSeconds(0L) : java.time.Duration.ofMillis(this.B.h().getTime() - this.B.i().getTime());
        org.chromium.net.impl.k.e.a aVar2 = org.chromium.net.impl.k.e.a.UNKNOWN;
        org.chromium.net.AbstractC1306t abstractC1306t = this.r;
        if (abstractC1306t instanceof v50.D1) {
            iE = 0;
            iD = 0;
            iA = ((v50.D1) abstractC1306t).a();
            aVar = org.chromium.net.impl.k.e.a.NETWORK;
        } else if (abstractC1306t instanceof v50.F1) {
            v50.F1 f1 = (v50.F1) abstractC1306t;
            iA = f1.a();
            iE = f1.e();
            iD = f1.d();
            aVar = org.chromium.net.impl.k.e.a.NETWORK;
        } else {
            if (abstractC1306t != null) {
                aVar2 = org.chromium.net.impl.k.e.a.OTHER;
            }
            iE = 0;
            iD = 0;
            aVar = aVar2;
        }
        return new org.chromium.net.impl.k.e(jC, jMax, jB, jMax2, i, durationOfSeconds, durationOfSeconds2, str, quicConnectionMigrationAttempted, quicConnectionMigrationSuccessful, org.chromium.net.impl.n.d(finishedReason), this.s, this.t, this.u, true, this.v, android.os.Process.myUid(), iA, iE, iD, aVar, this.B.n(), org.chromium.net.impl.ImplVersion.getCronetVersion(), org.chromium.net.impl.u.j0(), org.chromium.net.impl.CronetMetrics.u(this.B.d(), this.B.c(), -1L), org.chromium.net.impl.CronetMetrics.u(this.B.p(), this.B.o(), -1L), org.chromium.net.impl.CronetMetrics.u(this.B.b(), this.B.a(), -1L), org.chromium.net.impl.CronetMetrics.u(this.B.i(), this.B.l(), -1L));
    }

    @javax.annotation.concurrent.GuardedBy("mNativeStreamLock")
    public final void D() {
        i50.C1030i c1030iA = i50.C1030i.a("CronetBidirectionalStream#destroyNativeStreamLocked");
        try {
            f50.C0909l0.t(org.chromium.net.impl.CronetUrlRequestContext.S, "destroyNativeStreamLocked " + toString());
            if (this.E == 0) {
                if (c1030iA != null) {
                    c1030iA.close();
                    return;
                }
                return;
            }
            org.chromium.net.impl.g.g().a(this.E);
            if (this.F != 0) {
                this.b.Z();
            }
            this.E = 0L;
            java.lang.Runnable runnable = this.J;
            if (runnable != null) {
                runnable.run();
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

    public final void F(final org.chromium.net.AbstractC1306t exception) {
        Y(new org.chromium.net.impl.CronetBidirectionalStream.d(exception), "failWithException");
    }

    public final void G(org.chromium.net.AbstractC1306t e2) {
        this.r = e2;
        synchronized (this.w) {
            try {
                if (N()) {
                    return;
                }
                this.G = 6;
                this.F = 6;
                this.a = new java.lang.Runnable() { // from class: v50.U0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.Q();
                    }
                };
                D();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final int H() {
        d0();
        int i = this.F;
        if (i == 5) {
            return 2;
        }
        if (i == 6) {
            return 1;
        }
        if (i == 7) {
            return 0;
        }
        if (i == 11) {
            return 1;
        }
        throw new java.lang.IllegalStateException("Cronet bidirectional stream read state is " + this.F + " which is not a valid finished state!");
    }

    public org.chromium.net.impl.CronetMetrics I() {
        if (!O()) {
            throw new java.lang.IllegalStateException("getFinishedRequestTimings can be only called when the request has finished.");
        }
        org.chromium.net.impl.CronetMetrics cronetMetrics = this.B;
        if (cronetMetrics != null) {
            return cronetMetrics;
        }
        throw new java.lang.IllegalStateException(java.lang.String.format("Metrics should not be null as the request has reached the terminal state of: %s", L()));
    }

    public java.util.List<java.nio.ByteBuffer> J() {
        java.util.ArrayList arrayList;
        synchronized (this.w) {
            try {
                arrayList = new java.util.ArrayList();
                java.util.Iterator<java.nio.ByteBuffer> it = this.y.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().asReadOnlyBuffer());
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public java.util.List<java.nio.ByteBuffer> K() {
        java.util.ArrayList arrayList;
        synchronized (this.w) {
            try {
                arrayList = new java.util.ArrayList();
                java.util.Iterator<java.nio.ByteBuffer> it = this.x.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().asReadOnlyBuffer());
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public final java.lang.String L() {
        d0();
        int i = this.F;
        if (i == 5) {
            return "CANCELED";
        }
        if (i == 6) {
            return "ERROR";
        }
        if (i == 7) {
            return "SUCCESS";
        }
        if (i == 11) {
            return "ERROR_POSTING_TO_EXECUTOR";
        }
        throw new java.lang.IllegalStateException(java.lang.String.format("Unknown callback type to execute: %d", java.lang.Integer.valueOf(this.F)));
    }

    @javax.annotation.concurrent.GuardedBy("mNativeStreamLock")
    public final boolean N() {
        return this.F != 0 && this.E == 0;
    }

    public final boolean O() {
        int i = this.F;
        if (i != this.G) {
            return false;
        }
        return i == 5 || i == 6 || i == 7 || i == 11;
    }

    public final /* synthetic */ void P() {
        this.d.a(this, this.H);
    }

    public final /* synthetic */ void Q() {
        this.d.b(this, this.H, this.r);
    }

    public final /* synthetic */ void R() {
        this.d.g(this, this.H);
    }

    public final /* synthetic */ void S() {
        try {
            try {
                this.a.run();
            } catch (java.lang.Exception e2) {
                V(L(), e2);
            }
        } finally {
            this.q.a();
        }
    }

    public final void U() {
        i50.C1030i c1030iA = i50.C1030i.a("CronetBidirectionalStream#maybeOnSucceededOnExecutor");
        try {
            synchronized (this.w) {
                if (N()) {
                    if (c1030iA != null) {
                        c1030iA.close();
                        return;
                    }
                    return;
                }
                if (this.G == 10 && this.F == 4) {
                    this.G = 7;
                    this.F = 7;
                    this.a = new java.lang.Runnable() { // from class: v50.X0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.R();
                        }
                    };
                    D();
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

    public final void V(java.lang.String method, java.lang.Exception e2) {
        this.v = true;
        f50.C0909l0.o(org.chromium.net.impl.CronetUrlRequestContext.S, "Exception in " + method + " method", e2);
    }

    public final void W(java.lang.Exception e2) {
        this.s++;
        v50.S0 s0 = new v50.S0("CalledByNative method has thrown an exception", e2);
        f50.C0909l0.o(org.chromium.net.impl.CronetUrlRequestContext.S, "Exception in CalledByNative method", e2);
        G(s0);
    }

    public final void X() {
        this.p.e(this.b.Q(), B(H(), this.C, this.D));
        this.b.a0();
    }

    public final void Y(final java.lang.Runnable task, final java.lang.String name) {
        i50.C1030i c1030iA = i50.C1030i.a("CronetBidirectionalStream#postTaskToExecutor " + name);
        try {
            try {
                this.c.execute(new java.lang.Runnable() { // from class: v50.T0
                    @Override // java.lang.Runnable
                    public final void run() {
                        org.chromium.net.impl.CronetBidirectionalStream.T(name, task);
                    }
                });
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
        } catch (java.util.concurrent.RejectedExecutionException e2) {
            f50.C0909l0.o(org.chromium.net.impl.CronetUrlRequestContext.S, "Exception posting task to executor", e2);
            synchronized (this.w) {
                this.G = 11;
                this.F = 11;
                D();
            }
        }
        if (c1030iA != null) {
            c1030iA.close();
        }
    }

    public final org.chromium.net.impl.y Z(int httpStatusCode, java.lang.String negotiatedProtocol, java.lang.String[] headers, long receivedByteCount) {
        return new org.chromium.net.impl.y(java.util.Arrays.asList(this.e), httpStatusCode, "", M(headers), false, negotiatedProtocol, null, receivedByteCount);
    }

    @Override // org.chromium.net.AbstractC1285d
    public void a() {
        i50.C1030i c1030iA = i50.C1030i.a("CronetBidirectionalStream#cancel");
        try {
            synchronized (this.w) {
                if (!N() && this.F != 0) {
                    this.G = 5;
                    this.F = 5;
                    this.a = new java.lang.Runnable() { // from class: v50.W0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.P();
                        }
                    };
                    D();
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

    public final void a0() {
        int size = this.y.size();
        java.nio.ByteBuffer[] byteBufferArr = new java.nio.ByteBuffer[size];
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        for (int i = 0; i < size; i++) {
            java.nio.ByteBuffer byteBufferPoll = this.y.poll();
            byteBufferArr[i] = byteBufferPoll;
            iArr[i] = byteBufferPoll.position();
            iArr2[i] = byteBufferPoll.limit();
        }
        this.G = 9;
        this.A = true;
        if (org.chromium.net.impl.g.g().c(this.E, byteBufferArr, iArr, iArr2, this.z && this.x.isEmpty())) {
            return;
        }
        this.G = 8;
        throw new java.lang.IllegalArgumentException("Unable to call native writev.");
    }

    @Override // org.chromium.net.AbstractC1285d
    public void b() {
        int i;
        i50.C1030i c1030iA = i50.C1030i.a("CronetBidirectionalStream#flush");
        try {
            synchronized (this.w) {
                try {
                    if (!N() && ((i = this.G) == 8 || i == 9)) {
                        if (this.x.isEmpty() && this.y.isEmpty()) {
                            if (!this.A) {
                                this.A = true;
                                org.chromium.net.impl.g.g().f(this.E);
                                if (!E(this.g)) {
                                    this.G = 10;
                                }
                            }
                            if (c1030iA != null) {
                                c1030iA.close();
                                return;
                            }
                            return;
                        }
                        if (!this.x.isEmpty()) {
                            this.y.addAll(this.x);
                            this.x.clear();
                        }
                        if (this.G == 9) {
                            if (c1030iA != null) {
                                c1030iA.close();
                                return;
                            }
                            return;
                        } else {
                            a0();
                            this.u++;
                            if (c1030iA != null) {
                                c1030iA.close();
                                return;
                            }
                            return;
                        }
                    }
                    if (c1030iA != null) {
                        c1030iA.close();
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        } catch (java.lang.Throwable th2) {
            if (c1030iA != null) {
                try {
                    c1030iA.close();
                } catch (java.lang.Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public void b0(java.lang.Runnable onDestroyedCallbackForTesting) {
        this.J = onDestroyedCallbackForTesting;
    }

    @Override // org.chromium.net.AbstractC1285d
    public boolean c() {
        boolean zN;
        synchronized (this.w) {
            zN = N();
        }
        return zN;
    }

    @Override // org.chromium.net.AbstractC1285d
    public void d(java.nio.ByteBuffer buffer) {
        i50.C1030i c1030iA = i50.C1030i.a("CronetBidirectionalStream#read");
        try {
            synchronized (this.w) {
                v50.E1.b(buffer);
                v50.E1.a(buffer);
                if (this.F != 2) {
                    throw new java.lang.IllegalStateException("Unexpected read attempt.");
                }
                if (N()) {
                    if (c1030iA != null) {
                        c1030iA.close();
                        return;
                    }
                    return;
                }
                if (this.I == null) {
                    this.I = new org.chromium.net.impl.CronetBidirectionalStream.f();
                }
                this.F = 3;
                if (!org.chromium.net.impl.g.g().b(this.E, buffer, buffer.position(), buffer.limit())) {
                    this.F = 2;
                    throw new java.lang.IllegalArgumentException("Unable to call native read");
                }
                this.t++;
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

    public final void d0() {
        if (!O()) {
            throw new java.lang.IllegalStateException(java.lang.String.format("Expected the bidirectional stream to be in a terminal state! readState = %d, writeState = %d", java.lang.Integer.valueOf(this.F), java.lang.Integer.valueOf(this.G)));
        }
    }

    @Override // org.chromium.net.AbstractC1285d
    public void e() {
        i50.C1030i c1030iA = i50.C1030i.a("CronetBidirectionalStream#start");
        try {
            synchronized (this.w) {
                if (this.F != 0) {
                    throw new java.lang.IllegalStateException("Stream is already started.");
                }
                try {
                    this.E = org.chromium.net.impl.g.g().e(this, this.b.R(), !this.i, this.k, this.l, this.m, this.n, this.o);
                    int iD = org.chromium.net.impl.g.g().d(this.E, this.e, this.f, this.g, this.h, !E(r9));
                    if (iD == -1) {
                        throw new java.lang.IllegalArgumentException("Invalid http method " + this.g);
                    }
                    if (iD > 0) {
                        throw new java.lang.IllegalArgumentException("Invalid header with headername: " + this.h[iD - 1]);
                    }
                    this.b.b0();
                    v50.G1 g1 = new v50.G1(new java.lang.Runnable() { // from class: v50.V0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.X();
                        }
                    });
                    this.q = g1;
                    g1.b();
                    this.G = 1;
                    this.F = 1;
                } catch (java.lang.RuntimeException e2) {
                    D();
                    throw e2;
                }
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

    @Override // org.chromium.net.AbstractC1285d
    public void f(java.nio.ByteBuffer buffer, boolean endOfStream) {
        i50.C1030i c1030iA = i50.C1030i.a("CronetBidirectionalStream#write");
        try {
            synchronized (this.w) {
                try {
                    v50.E1.a(buffer);
                    if (!buffer.hasRemaining() && !endOfStream) {
                        throw new java.lang.IllegalArgumentException("Empty buffer before end of stream.");
                    }
                    if (this.z) {
                        throw new java.lang.IllegalArgumentException("Write after writing end of stream.");
                    }
                    if (N()) {
                        if (c1030iA != null) {
                            c1030iA.close();
                        }
                    } else {
                        this.x.add(buffer);
                        if (endOfStream) {
                            this.z = true;
                        }
                        if (c1030iA != null) {
                            c1030iA.close();
                        }
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        } catch (java.lang.Throwable th2) {
            if (c1030iA != null) {
                try {
                    c1030iA.close();
                } catch (java.lang.Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @internal.org.jni_zero.CalledByNative
    public final void onError(int errorCode, int nativeError, int nativeQuicError, int source, java.lang.String errorString, long receivedByteCount) {
        org.chromium.net.impl.y yVar = this.H;
        if (yVar != null) {
            yVar.k(receivedByteCount);
        }
        if (errorCode == 10 || nativeQuicError != 0) {
            F(new v50.F1("Exception in BidirectionalStream: " + errorString, errorCode, nativeError, nativeQuicError, source));
            return;
        }
        F(new v50.R0("Exception in BidirectionalStream: " + errorString, errorCode, nativeError));
    }

    @internal.org.jni_zero.CalledByNative
    public final void onNativeStreamAdapterDestroyed(org.chromium.net.impl.CronetMetrics metrics, boolean quicConnectionMigrationAttempted, boolean quicConnectionMigrationSuccessful) {
        if (this.F == 0) {
            return;
        }
        d0();
        if (this.a == null) {
            if (this.F != 11) {
                throw new java.lang.IllegalStateException("Expected a terminal runnable, but found none.");
            }
            return;
        }
        this.B = metrics;
        if (metrics == null) {
            this.B = org.chromium.net.impl.CronetMetrics.t();
        }
        this.C = quicConnectionMigrationAttempted;
        this.D = quicConnectionMigrationSuccessful;
        Y(new java.lang.Runnable() { // from class: v50.Y0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.S();
            }
        }, java.lang.String.format("executeTerminalCallback[%s]", L()));
        try {
            this.b.f0(new v50.H1(this.e, this.j, this.B, H(), this.H, this.r), this.q, null);
        } finally {
            this.q.a();
        }
    }

    @internal.org.jni_zero.CalledByNative
    public final void onReadCompleted(final java.nio.ByteBuffer byteBuffer, int bytesRead, int initialPosition, int initialLimit, long receivedByteCount) {
        int i;
        this.H.k(receivedByteCount);
        if (byteBuffer.position() != initialPosition || byteBuffer.limit() != initialLimit) {
            F(new v50.C1682b1("ByteBuffer modified externally during read", null));
            return;
        }
        if (bytesRead < 0 || (i = initialPosition + bytesRead) > initialLimit) {
            F(new v50.C1682b1("Invalid number of bytes read", null));
            return;
        }
        org.chromium.net.impl.CronetBidirectionalStream.f fVar = this.I;
        fVar.a = byteBuffer;
        fVar.b = bytesRead == 0;
        Y(fVar, "onReadCompleted");
    }

    @internal.org.jni_zero.CalledByNative
    public final void onResponseHeadersReceived(int httpStatusCode, java.lang.String negotiatedProtocol, java.lang.String[] headers, long receivedByteCount) {
        try {
            this.H = Z(httpStatusCode, negotiatedProtocol, headers, receivedByteCount);
            Y(new org.chromium.net.impl.CronetBidirectionalStream.b(), "onResponseHeadersReceived");
        } catch (java.lang.Exception unused) {
            F(new v50.C1682b1("Cannot prepare ResponseInfo", null));
        }
    }

    @internal.org.jni_zero.CalledByNative
    public final void onResponseTrailersReceived(java.lang.String[] trailers) {
        Y(new org.chromium.net.impl.CronetBidirectionalStream.c(new org.chromium.net.impl.y.a(M(trailers))), "onResponseTrailersReceived");
    }

    @internal.org.jni_zero.CalledByNative
    public final void onStreamReady(final boolean requestHeadersSent) {
        Y(new org.chromium.net.impl.CronetBidirectionalStream.a(requestHeadersSent), "onStreamReady");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0049  */
    @internal.org.jni_zero.CalledByNative
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onWritevCompleted(final java.nio.ByteBuffer[] byteBuffers, int[] initialPositions, int[] initialLimits, boolean endOfStream) {
        boolean z;
        synchronized (this.w) {
            try {
                if (N()) {
                    return;
                }
                this.G = 8;
                if (!this.y.isEmpty()) {
                    a0();
                }
                for (int i = 0; i < byteBuffers.length; i++) {
                    java.nio.ByteBuffer byteBuffer = byteBuffers[i];
                    if (byteBuffer.position() != initialPositions[i] || byteBuffer.limit() != initialLimits[i]) {
                        F(new v50.C1682b1("ByteBuffer modified externally during write", null));
                        return;
                    }
                    if (endOfStream) {
                        z = true;
                        if (i != byteBuffers.length - 1) {
                            z = false;
                        }
                    }
                    Y(new org.chromium.net.impl.CronetBidirectionalStream.g(byteBuffer, z), "onWritevCompleted");
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
