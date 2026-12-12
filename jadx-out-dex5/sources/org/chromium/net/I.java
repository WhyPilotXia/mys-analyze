package org.chromium.net;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class I {
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 3;
    public static final int d = 4;

    public abstract org.chromium.net.I a(java.lang.String hostName, java.util.Set<byte[]> pinsSha256, boolean includeSubdomains, java.util.Date expirationDate);

    public abstract org.chromium.net.I b(java.lang.String host, int port, int alternatePort);

    public abstract org.chromium.net.AbstractC1311y c();

    public org.chromium.net.I d(boolean value) {
        return this;
    }

    public abstract org.chromium.net.I e(boolean value);

    public abstract org.chromium.net.I f(int cacheMode, long maxSize);

    public org.chromium.net.I g(boolean value) {
        return this;
    }

    public abstract org.chromium.net.I h(boolean value);

    public abstract org.chromium.net.I i(boolean value);

    public abstract org.chromium.net.I j(boolean value);

    public abstract java.lang.String k();

    public long l() {
        return 0L;
    }

    public java.util.Set<java.lang.Integer> m() {
        return java.util.Collections.emptySet();
    }

    public org.chromium.net.I n(org.chromium.net.C1298k connectionMigrationOptions) {
        return this;
    }

    public org.chromium.net.I o(org.chromium.net.C1308v dnsOptions) {
        return this;
    }

    public abstract org.chromium.net.I p(java.lang.String options);

    public abstract org.chromium.net.I q(org.chromium.net.AbstractC1305s.a.b loader);

    public org.chromium.net.I r(@i.Q org.chromium.net.n0 proxyOptions) {
        throw new java.lang.UnsupportedOperationException("This Cronet implementation does not support ProxyOptions");
    }

    public org.chromium.net.I s(org.chromium.net.q0 quicOptions) {
        return this;
    }

    public abstract org.chromium.net.I t(java.lang.String value);

    public org.chromium.net.I u(int priority) {
        return this;
    }

    public abstract org.chromium.net.I v(java.lang.String userAgent);
}
