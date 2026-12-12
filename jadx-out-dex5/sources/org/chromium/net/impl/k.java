package org.chromium.net.impl;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class k {

    public static class a {
        public final boolean a;
        public final java.lang.String b;
        public final java.lang.String c;
        public final boolean d;
        public final boolean e;
        public final boolean f;
        public final int g;
        public final java.lang.String h;
        public final boolean i;
        public final int j;
        public final long k;

        public a(boolean publicKeyPinningBypassForLocalTrustAnchorsEnabled, java.lang.String userAgent, java.lang.String storagePath, boolean quicEnabled, boolean http2Enabled, boolean brotiEnabled, int httpCacheMode, java.lang.String experimentalOptions, boolean networkQualityEstimatorEnabled, int threadPriority, long cronetInitializationRef) {
            this.a = publicKeyPinningBypassForLocalTrustAnchorsEnabled;
            this.b = userAgent;
            this.c = storagePath;
            this.d = quicEnabled;
            this.e = http2Enabled;
            this.f = brotiEnabled;
            this.g = httpCacheMode;
            this.h = experimentalOptions;
            this.i = networkQualityEstimatorEnabled;
            this.j = threadPriority;
            this.k = cronetInitializationRef;
        }

        public long a() {
            return this.k;
        }

        public java.lang.String b() {
            return this.h;
        }

        public int c() {
            return this.g;
        }

        public java.lang.String d() {
            return this.c;
        }

        public int e() {
            return this.j;
        }

        public java.lang.String f() {
            return this.b;
        }

        public boolean g() {
            return this.f;
        }

        public boolean h() {
            return this.e;
        }

        public boolean i() {
            return this.i;
        }

        public boolean j() {
            return this.a;
        }

        public boolean k() {
            return this.d;
        }
    }

    public static final class b {
        public long a;
        public org.chromium.net.impl.k.b.a b;
        public int c = -1;
        public org.chromium.net.impl.k.d d = org.chromium.net.impl.k.d.CRONET_SOURCE_UNSPECIFIED;
        public java.lang.Boolean e;
        public org.chromium.net.impl.k.f f;
        public org.chromium.net.impl.k.f g;
        public int h;

        public enum a {
            API,
            IMPL
        }
    }

    public static final class c {
        public long a;
        public java.lang.Boolean e;
        public java.util.List<java.lang.Long> f;
        public java.util.List<java.lang.Long> g;
        public java.lang.String h;
        public int b = -1;
        public int c = -1;
        public int d = -1;
        public org.chromium.net.impl.k.d i = org.chromium.net.impl.k.d.CRONET_SOURCE_UNSPECIFIED;
    }

    public enum d {
        CRONET_SOURCE_UNSPECIFIED,
        CRONET_SOURCE_STATICALLY_LINKED,
        CRONET_SOURCE_PLAY_SERVICES,
        CRONET_SOURCE_FALLBACK,
        CRONET_SOURCE_PLATFORM,
        CRONET_SOURCE_FAKE
    }

    public static class e {
        public final long A;
        public final long B;
        public final long a;
        public final long b;
        public final long c;
        public final long d;
        public final int e;
        public final java.time.Duration f;
        public final java.time.Duration g;
        public final java.lang.String h;
        public final boolean i;
        public final boolean j;
        public final org.chromium.net.impl.k.e.b k;
        public final int l;
        public final int m;
        public final int n;
        public final boolean o;
        public final boolean p;
        public final int q;
        public final int r;
        public final int s;
        public final int t;
        public final org.chromium.net.impl.k.e.a u;
        public final boolean v;
        public final java.lang.String w;
        public final org.chromium.net.impl.k.d x;
        public final long y;
        public final long z;

        public enum a {
            UNKNOWN,
            NETWORK,
            OTHER
        }

        public enum b {
            SUCCEEDED,
            ERROR,
            CANCELLED
        }

        public e(long requestHeaderSizeInBytes, long requestBodySizeInBytes, long responseHeaderSizeInBytes, long responseBodySizeInBytes, int responseStatusCode, java.time.Duration headersLatency, java.time.Duration totalLatency, java.lang.String negotiatedProtocol, boolean wasConnectionMigrationAttempted, boolean didConnectionMigrationSucceed, org.chromium.net.impl.k.e.b terminalState, int nonfinalUserCallbackExceptionCount, int readCount, int uploadReadCount, boolean isBidiStream, boolean finalUserCallbackThrew, int uid, int networkInternalErrorCode, int quicErrorCode, int source, org.chromium.net.impl.k.e.a failureReason, boolean sockedReused, java.lang.String cronetVersion, org.chromium.net.impl.k.d cronetSource, long timeToEstablishDnsMillis, long timeToEstablishSSLMillis, long timeToConnectMillis, long timeToSendFirstByteMillis) {
            this.a = requestHeaderSizeInBytes;
            this.b = requestBodySizeInBytes;
            this.c = responseHeaderSizeInBytes;
            this.d = responseBodySizeInBytes;
            this.e = responseStatusCode;
            this.f = headersLatency;
            this.g = totalLatency;
            this.h = negotiatedProtocol;
            this.i = wasConnectionMigrationAttempted;
            this.j = didConnectionMigrationSucceed;
            this.k = terminalState;
            this.l = nonfinalUserCallbackExceptionCount;
            this.m = readCount;
            this.n = uploadReadCount;
            this.o = isBidiStream;
            this.p = finalUserCallbackThrew;
            this.q = uid;
            this.r = networkInternalErrorCode;
            this.s = quicErrorCode;
            this.t = source;
            this.u = failureReason;
            this.v = sockedReused;
            this.w = cronetVersion;
            this.x = cronetSource;
            this.y = timeToEstablishDnsMillis;
            this.z = timeToEstablishSSLMillis;
            this.A = timeToConnectMillis;
            this.B = timeToSendFirstByteMillis;
        }

        public int A() {
            return this.q;
        }

        public boolean B() {
            return this.i;
        }

        public boolean a() {
            return this.j;
        }

        public int b() {
            return this.t;
        }

        public org.chromium.net.impl.k.d c() {
            return this.x;
        }

        public java.lang.String d() {
            return this.w;
        }

        public org.chromium.net.impl.k.e.a e() {
            return this.u;
        }

        public boolean f() {
            return this.p;
        }

        public java.time.Duration g() {
            return this.f;
        }

        public boolean h() {
            return this.o;
        }

        public boolean i() {
            return this.v;
        }

        public java.lang.String j() {
            return this.h;
        }

        public int k() {
            return this.r;
        }

        public int l() {
            return this.l;
        }

        public int m() {
            return this.n;
        }

        public int n() {
            return this.s;
        }

        public int o() {
            return this.m;
        }

        public long p() {
            return this.b;
        }

        public long q() {
            return this.a;
        }

        public long r() {
            return this.d;
        }

        public long s() {
            return this.c;
        }

        public int t() {
            return this.e;
        }

        public org.chromium.net.impl.k.e.b u() {
            return this.k;
        }

        public long v() {
            return this.A;
        }

        public long w() {
            return this.y;
        }

        public long x() {
            return this.z;
        }

        public long y() {
            return this.B;
        }

        public java.time.Duration z() {
            return this.g;
        }
    }

    public static class f {
        public final int a;
        public final int b;
        public final int c;
        public final int d;

        public f(java.lang.String version) {
            java.lang.String[] strArrSplit = version.split("\\.");
            this.a = java.lang.Integer.parseInt(strArrSplit[0]);
            this.b = java.lang.Integer.parseInt(strArrSplit[1]);
            this.c = java.lang.Integer.parseInt(strArrSplit[2]);
            this.d = java.lang.Integer.parseInt(strArrSplit[3]);
        }

        public int a() {
            return this.c;
        }

        public int b() {
            return this.a;
        }

        public int c() {
            return this.b;
        }

        public int d() {
            return this.d;
        }

        public java.lang.String toString() {
            return this.a + "." + this.b + "." + this.c + "." + this.d;
        }
    }

    public abstract long a();

    public abstract void b(org.chromium.net.impl.k.b info);

    public abstract void c(long cronetEngineId, org.chromium.net.impl.k.a engineBuilderInfo, org.chromium.net.impl.k.f version, org.chromium.net.impl.k.d source);

    public abstract void d(org.chromium.net.impl.k.c info);

    public abstract void e(long cronetEngineId, org.chromium.net.impl.k.e trafficInfo);
}
