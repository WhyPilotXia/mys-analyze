package org.chromium.net;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class q0 {
    public final java.util.Set<java.lang.String> a;
    public final java.util.Set<java.lang.String> b;
    public final java.util.Set<java.lang.String> c;
    public final java.util.Set<java.lang.String> d;

    @i.Q
    public final java.lang.Integer e;

    @i.Q
    public final java.lang.String f;

    @i.Q
    public final java.lang.Boolean g;

    @i.Q
    public final java.lang.Boolean h;

    @i.Q
    public final java.lang.Long i;

    @i.Q
    public final java.lang.Long j;

    @i.Q
    public final java.lang.Long k;

    @i.Q
    public final java.lang.Long l;

    @i.Q
    public final java.lang.Boolean m;

    @i.Q
    public final java.lang.Boolean n;

    @i.Q
    public final java.lang.Long o;

    @i.Q
    public final java.lang.Boolean p;

    @i.Q
    public final java.lang.Boolean q;
    public final java.util.Set<java.lang.String> r;

    public static class a {

        @i.Q
        public java.lang.Integer e;

        @i.Q
        public java.lang.String f;

        @i.Q
        public java.lang.Boolean g;

        @i.Q
        public java.lang.Boolean h;

        @i.Q
        public java.lang.Long i;

        @i.Q
        public java.lang.Long j;

        @i.Q
        public java.lang.Long k;

        @i.Q
        public java.lang.Long l;

        @i.Q
        public java.lang.Boolean m;

        @i.Q
        public java.lang.Boolean n;

        @i.Q
        public java.lang.Long o;

        @i.Q
        public java.lang.Boolean p;

        @i.Q
        public java.lang.Boolean q;
        public final java.util.Set<java.lang.String> a = new java.util.LinkedHashSet();
        public final java.util.Set<java.lang.String> b = new java.util.LinkedHashSet();
        public final java.util.Set<java.lang.String> c = new java.util.LinkedHashSet();
        public final java.util.Set<java.lang.String> d = new java.util.LinkedHashSet();

        @i.Q
        public final java.util.Set<java.lang.String> r = new java.util.LinkedHashSet();

        @org.chromium.net.q0.b
        public org.chromium.net.q0.a A(boolean enableTlsZeroRtt) {
            this.h = java.lang.Boolean.valueOf(enableTlsZeroRtt);
            return this;
        }

        @org.chromium.net.q0.b
        public org.chromium.net.q0.a B(boolean goawaySessionsOnIpChange) {
            this.n = java.lang.Boolean.valueOf(goawaySessionsOnIpChange);
            return this;
        }

        @org.chromium.net.q0.b
        public org.chromium.net.q0.a C(boolean increaseBrokenServicePeriodExponentially) {
            this.p = java.lang.Boolean.valueOf(increaseBrokenServicePeriodExponentially);
            return this;
        }

        @org.chromium.net.q0.b
        public org.chromium.net.q0.a D(boolean retryWithoutAltSvcOnQuicErrors) {
            this.g = java.lang.Boolean.valueOf(retryWithoutAltSvcOnQuicErrors);
            return this;
        }

        @org.chromium.net.q0.b
        public org.chromium.net.q0.a E(long cryptoHandshakeTimeoutSeconds) {
            this.j = java.lang.Long.valueOf(cryptoHandshakeTimeoutSeconds);
            return this;
        }

        public org.chromium.net.q0.a F(java.lang.String handshakeUserAgent) {
            this.f = handshakeUserAgent;
            return this;
        }

        @i.Y(26)
        public org.chromium.net.q0.a G(@i.O java.time.Duration idleConnectionTimeout) {
            java.util.Objects.requireNonNull(idleConnectionTimeout);
            return H(idleConnectionTimeout.toSeconds());
        }

        public org.chromium.net.q0.a H(long idleConnectionTimeoutSeconds) {
            this.k = java.lang.Long.valueOf(idleConnectionTimeoutSeconds);
            return this;
        }

        public org.chromium.net.q0.a I(int inMemoryServerConfigsCacheSize) {
            this.e = java.lang.Integer.valueOf(inMemoryServerConfigsCacheSize);
            return this;
        }

        @org.chromium.net.q0.b
        public org.chromium.net.q0.a J(long initialBrokenServicePeriodSeconds) {
            this.o = java.lang.Long.valueOf(initialBrokenServicePeriodSeconds);
            return this;
        }

        @org.chromium.net.q0.b
        public org.chromium.net.q0.a K(long preCryptoHandshakeIdleTimeoutSeconds) {
            this.i = java.lang.Long.valueOf(preCryptoHandshakeIdleTimeoutSeconds);
            return this;
        }

        @org.chromium.net.q0.b
        public org.chromium.net.q0.a L(long retransmittableOnWireTimeoutMillis) {
            this.l = java.lang.Long.valueOf(retransmittableOnWireTimeoutMillis);
            return this;
        }

        public org.chromium.net.q0.a s(java.lang.String quicHost) {
            this.a.add(quicHost);
            return this;
        }

        @org.chromium.net.q0.c
        public org.chromium.net.q0.a t(java.lang.String clientConnectionOption) {
            this.d.add(clientConnectionOption);
            return this;
        }

        @org.chromium.net.q0.c
        public org.chromium.net.q0.a u(java.lang.String connectionOption) {
            this.c.add(connectionOption);
            return this;
        }

        @org.chromium.net.q0.c
        public org.chromium.net.q0.a v(java.lang.String enabledQuicVersion) {
            this.b.add(enabledQuicVersion);
            return this;
        }

        @org.chromium.net.q0.c
        public org.chromium.net.q0.a w(java.lang.String extraQuicheFlag) {
            this.r.add(extraQuicheFlag);
            return this;
        }

        public org.chromium.net.q0 x() {
            return new org.chromium.net.q0(this);
        }

        @org.chromium.net.q0.b
        public org.chromium.net.q0.a y(boolean closeSessionsOnIpChange) {
            this.m = java.lang.Boolean.valueOf(closeSessionsOnIpChange);
            return this;
        }

        @org.chromium.net.q0.b
        public org.chromium.net.q0.a z(boolean delayJobsWithAvailableSpdySession) {
            this.q = java.lang.Boolean.valueOf(delayJobsWithAvailableSpdySession);
            return this;
        }
    }

    @i.b0
    public @interface b {
    }

    @i.b0
    public @interface c {
    }

    public q0(org.chromium.net.q0.a builder) {
        this.a = java.util.Collections.unmodifiableSet(new java.util.LinkedHashSet(builder.a));
        this.b = java.util.Collections.unmodifiableSet(new java.util.LinkedHashSet(builder.b));
        this.c = java.util.Collections.unmodifiableSet(new java.util.LinkedHashSet(builder.c));
        this.d = java.util.Collections.unmodifiableSet(new java.util.LinkedHashSet(builder.d));
        this.e = builder.e;
        this.f = builder.f;
        this.g = builder.g;
        this.h = builder.h;
        this.i = builder.i;
        this.j = builder.j;
        this.k = builder.k;
        this.l = builder.l;
        this.m = builder.m;
        this.n = builder.n;
        this.o = builder.o;
        this.p = builder.p;
        this.q = builder.q;
        this.r = java.util.Collections.unmodifiableSet(new java.util.LinkedHashSet(builder.r));
    }

    public static org.chromium.net.q0.a a() {
        return new org.chromium.net.q0.a();
    }

    public java.util.Set<java.lang.String> b() {
        return this.d;
    }

    @i.Q
    public java.lang.Boolean c() {
        return this.m;
    }

    public java.util.Set<java.lang.String> d() {
        return this.c;
    }

    @i.Q
    public java.lang.Long e() {
        return this.j;
    }

    @i.Q
    public java.lang.Boolean f() {
        return this.q;
    }

    @i.Q
    public java.lang.Boolean g() {
        return this.h;
    }

    public java.util.Set<java.lang.String> h() {
        return this.b;
    }

    public java.util.Set<java.lang.String> i() {
        return this.r;
    }

    @i.Q
    public java.lang.Boolean j() {
        return this.n;
    }

    @i.Q
    public java.lang.String k() {
        return this.f;
    }

    @i.Q
    public java.lang.Long l() {
        return this.k;
    }

    @i.Q
    public java.lang.Integer m() {
        return this.e;
    }

    @i.Q
    public java.lang.Boolean n() {
        return this.p;
    }

    @i.Q
    public java.lang.Long o() {
        return this.o;
    }

    @i.Q
    public java.lang.Long p() {
        return this.i;
    }

    public java.util.Set<java.lang.String> q() {
        return this.a;
    }

    @i.Q
    public java.lang.Long r() {
        return this.l;
    }

    @i.Q
    public java.lang.Boolean s() {
        return this.g;
    }
}
