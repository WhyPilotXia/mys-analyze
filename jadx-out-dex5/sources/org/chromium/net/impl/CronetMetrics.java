package org.chromium.net.impl;

@Mw.d("cronet")
@i.n0
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CronetMetrics extends org.chromium.net.t0.b {
    public static final /* synthetic */ boolean s = false;
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final long l;
    public final long m;
    public final boolean n;

    @i.Q
    public final java.lang.Long o;

    @i.Q
    public final java.lang.Long p;

    @i.Q
    public final java.lang.Long q;

    @i.Q
    public final java.lang.Long r;

    @internal.org.jni_zero.CalledByNative
    public CronetMetrics(long requestStartMs, long dnsStartMs, long dnsEndMs, long connectStartMs, long connectEndMs, long sslStartMs, long sslEndMs, long sendingStartMs, long sendingEndMs, long pushStartMs, long pushEndMs, long responseStartMs, long requestEndMs, boolean socketReused, long sentByteCount, long receivedByteCount) {
        this.a = requestStartMs;
        this.b = dnsStartMs;
        this.c = dnsEndMs;
        this.d = connectStartMs;
        this.e = connectEndMs;
        this.f = sslStartMs;
        this.g = sslEndMs;
        this.h = sendingStartMs;
        this.i = sendingEndMs;
        this.j = pushStartMs;
        this.k = pushEndMs;
        this.l = responseStartMs;
        this.m = requestEndMs;
        this.n = socketReused;
        this.q = java.lang.Long.valueOf(sentByteCount);
        this.r = java.lang.Long.valueOf(receivedByteCount);
        if (requestStartMs == -1 || responseStartMs == -1) {
            this.o = null;
        } else {
            this.o = java.lang.Long.valueOf(responseStartMs - requestStartMs);
        }
        if (requestStartMs == -1 || requestEndMs == -1) {
            this.p = null;
        } else {
            this.p = java.lang.Long.valueOf(requestEndMs - requestStartMs);
        }
    }

    public static boolean s(long start, long end) {
        return (end >= start && start != -1) || end == -1;
    }

    public static org.chromium.net.impl.CronetMetrics t() {
        return new org.chromium.net.impl.CronetMetrics(-1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, false, 0L, 0L);
    }

    public static long u(java.util.Date before, java.util.Date after, long defaultValue) {
        return (before == null || after == null) ? defaultValue : after.getTime() - before.getTime();
    }

    @i.Q
    public static java.util.Date v(long timestamp) {
        if (timestamp != -1) {
            return new java.util.Date(timestamp);
        }
        return null;
    }

    @Override // org.chromium.net.t0.b
    @i.Q
    public java.util.Date a() {
        return v(this.e);
    }

    @Override // org.chromium.net.t0.b
    @i.Q
    public java.util.Date b() {
        return v(this.d);
    }

    @Override // org.chromium.net.t0.b
    @i.Q
    public java.util.Date c() {
        return v(this.c);
    }

    @Override // org.chromium.net.t0.b
    @i.Q
    public java.util.Date d() {
        return v(this.b);
    }

    @Override // org.chromium.net.t0.b
    @i.Q
    public java.util.Date e() {
        return v(this.k);
    }

    @Override // org.chromium.net.t0.b
    @i.Q
    public java.util.Date f() {
        return v(this.j);
    }

    @Override // org.chromium.net.t0.b
    @i.Q
    public java.lang.Long g() {
        return this.r;
    }

    @Override // org.chromium.net.t0.b
    @i.Q
    public java.util.Date h() {
        return v(this.m);
    }

    @Override // org.chromium.net.t0.b
    @i.Q
    public java.util.Date i() {
        return v(this.a);
    }

    @Override // org.chromium.net.t0.b
    @i.Q
    public java.util.Date j() {
        return v(this.l);
    }

    @Override // org.chromium.net.t0.b
    @i.Q
    public java.util.Date k() {
        return v(this.i);
    }

    @Override // org.chromium.net.t0.b
    @i.Q
    public java.util.Date l() {
        return v(this.h);
    }

    @Override // org.chromium.net.t0.b
    @i.Q
    public java.lang.Long m() {
        return this.q;
    }

    @Override // org.chromium.net.t0.b
    public boolean n() {
        return this.n;
    }

    @Override // org.chromium.net.t0.b
    @i.Q
    public java.util.Date o() {
        return v(this.g);
    }

    @Override // org.chromium.net.t0.b
    @i.Q
    public java.util.Date p() {
        return v(this.f);
    }

    @Override // org.chromium.net.t0.b
    @i.Q
    public java.lang.Long q() {
        return this.p;
    }

    @Override // org.chromium.net.t0.b
    @i.Q
    public java.lang.Long r() {
        return this.o;
    }
}
