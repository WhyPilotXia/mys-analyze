package org.chromium.net.impl;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class u extends org.chromium.net.impl.h {
    public static final java.util.concurrent.atomic.AtomicLong x = new java.util.concurrent.atomic.AtomicLong(0);
    public static final org.chromium.net.impl.k.d y = i0();

    public u(android.content.Context context) {
        super(context, y);
    }

    public static org.chromium.net.impl.k.d i0() {
        return Kw.a.j ? org.chromium.net.impl.k.d.CRONET_SOURCE_PLATFORM : !org.chromium.net.AbstractC1311y.class.getClassLoader().equals(org.chromium.net.impl.h.class.getClassLoader()) ? org.chromium.net.impl.k.d.CRONET_SOURCE_PLAY_SERVICES : org.chromium.net.impl.k.d.CRONET_SOURCE_STATICALLY_LINKED;
    }

    public static org.chromium.net.impl.k.d j0() {
        return y;
    }

    @Override // org.chromium.net.impl.h, org.chromium.net.I
    public /* bridge */ /* synthetic */ org.chromium.net.I a(java.lang.String hostName, java.util.Set pinsSha256, boolean includeSubdomains, java.util.Date expirationDate) {
        return super.a(hostName, pinsSha256, includeSubdomains, expirationDate);
    }

    @Override // org.chromium.net.impl.h, org.chromium.net.I
    public /* bridge */ /* synthetic */ org.chromium.net.I b(java.lang.String host, int port, int alternatePort) {
        return super.b(host, port, alternatePort);
    }

    @Override // org.chromium.net.I
    public org.chromium.net.AbstractC1311y c() {
        long jUptimeMillis = android.os.SystemClock.uptimeMillis();
        if (L() == null) {
            v(k());
        }
        org.chromium.net.impl.CronetUrlRequestContext cronetUrlRequestContext = new org.chromium.net.impl.CronetUrlRequestContext(this, jUptimeMillis);
        this.r = 0L;
        return cronetUrlRequestContext;
    }

    @Override // org.chromium.net.impl.h, org.chromium.net.I
    public /* bridge */ /* synthetic */ org.chromium.net.I d(boolean value) {
        return super.d(value);
    }

    @Override // org.chromium.net.impl.h, org.chromium.net.I
    public /* bridge */ /* synthetic */ org.chromium.net.I e(boolean value) {
        return super.e(value);
    }

    @Override // org.chromium.net.impl.h, org.chromium.net.I
    public /* bridge */ /* synthetic */ org.chromium.net.I f(int cacheMode, long maxSize) {
        return super.f(cacheMode, maxSize);
    }

    @Override // org.chromium.net.impl.h, org.chromium.net.I
    public /* bridge */ /* synthetic */ org.chromium.net.I g(boolean value) {
        return super.g(value);
    }

    @Override // org.chromium.net.impl.h, org.chromium.net.I
    public /* bridge */ /* synthetic */ org.chromium.net.I h(boolean value) {
        return super.h(value);
    }

    @Override // org.chromium.net.impl.h, org.chromium.net.I
    public /* bridge */ /* synthetic */ org.chromium.net.I i(boolean value) {
        return super.i(value);
    }

    @Override // org.chromium.net.impl.h, org.chromium.net.I
    public /* bridge */ /* synthetic */ org.chromium.net.I j(boolean value) {
        return super.j(value);
    }

    @Override // org.chromium.net.impl.h, org.chromium.net.I
    public long l() {
        java.util.concurrent.atomic.AtomicLong atomicLong = x;
        atomicLong.compareAndSet(0L, this.e.a());
        return atomicLong.get();
    }

    @Override // org.chromium.net.impl.h, org.chromium.net.I
    public /* bridge */ /* synthetic */ org.chromium.net.I p(java.lang.String options) {
        return super.p(options);
    }

    @Override // org.chromium.net.impl.h, org.chromium.net.I
    public /* bridge */ /* synthetic */ org.chromium.net.I q(org.chromium.net.AbstractC1305s.a.b loader) {
        return super.q(loader);
    }

    @Override // org.chromium.net.impl.h, org.chromium.net.I
    public /* bridge */ /* synthetic */ org.chromium.net.I r(@i.Q org.chromium.net.n0 proxyOptions) {
        return super.r(proxyOptions);
    }

    @Override // org.chromium.net.impl.h, org.chromium.net.I
    public /* bridge */ /* synthetic */ org.chromium.net.I t(java.lang.String value) {
        return super.t(value);
    }

    @Override // org.chromium.net.impl.h, org.chromium.net.I
    public /* bridge */ /* synthetic */ org.chromium.net.I u(int priority) {
        return super.u(priority);
    }

    @Override // org.chromium.net.impl.h, org.chromium.net.I
    public /* bridge */ /* synthetic */ org.chromium.net.I v(java.lang.String userAgent) {
        return super.v(userAgent);
    }
}
