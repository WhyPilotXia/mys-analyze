package org.chromium.net;

/* renamed from: org.chromium.net.v, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1308v {

    @i.Q
    public final java.lang.Boolean a;

    @i.Q
    public final java.lang.Boolean b;

    @i.Q
    public final java.lang.Boolean c;

    @i.Q
    public final java.lang.Long d;

    @i.Q
    public final java.lang.Boolean e;

    @i.Q
    public final org.chromium.net.C1308v.c f;

    /* renamed from: org.chromium.net.v$a */
    public static final class a {

        @i.Q
        public java.lang.Boolean a;

        @i.Q
        public java.lang.Boolean b;

        @i.Q
        public org.chromium.net.C1308v.c c;

        @i.Q
        public java.lang.Boolean d;

        @i.Q
        public java.lang.Long e;

        @i.Q
        public java.lang.Boolean f;

        public org.chromium.net.C1308v g() {
            return new org.chromium.net.C1308v(this);
        }

        public org.chromium.net.C1308v.a h(boolean enable) {
            this.b = java.lang.Boolean.valueOf(enable);
            return this;
        }

        public org.chromium.net.C1308v.a i(boolean persistHostCache) {
            this.d = java.lang.Boolean.valueOf(persistHostCache);
            return this;
        }

        @org.chromium.net.C1308v.b
        public org.chromium.net.C1308v.a j(boolean enable) {
            this.f = java.lang.Boolean.valueOf(enable);
            return this;
        }

        @i.Y(api = 26)
        public org.chromium.net.C1308v.a k(@i.O java.time.Duration persistToDiskPeriod) {
            java.util.Objects.requireNonNull(persistToDiskPeriod);
            return l(persistToDiskPeriod.toMillis());
        }

        public org.chromium.net.C1308v.a l(long persistHostCachePeriodMillis) {
            this.e = java.lang.Long.valueOf(persistHostCachePeriodMillis);
            return this;
        }

        @org.chromium.net.C1308v.b
        public org.chromium.net.C1308v.a m(org.chromium.net.C1308v.c.a staleDnsOptionsBuilder) {
            return n(staleDnsOptionsBuilder.f());
        }

        public org.chromium.net.C1308v.a n(org.chromium.net.C1308v.c staleDnsOptions) {
            this.c = staleDnsOptions;
            return this;
        }

        public org.chromium.net.C1308v.a o(boolean enable) {
            this.a = java.lang.Boolean.valueOf(enable);
            return this;
        }
    }

    @i.b0
    /* renamed from: org.chromium.net.v$b */
    public @interface b {
    }

    /* renamed from: org.chromium.net.v$c */
    public static class c {

        @i.Q
        public final java.lang.Long a;

        @i.Q
        public final java.lang.Long b;

        @i.Q
        public final java.lang.Boolean c;

        @i.Q
        public final java.lang.Boolean d;

        /* renamed from: org.chromium.net.v$c$a */
        public static final class a {
            public java.lang.Long a;
            public java.lang.Long b;
            public java.lang.Boolean c;
            public java.lang.Boolean d;

            public org.chromium.net.C1308v.c.a e(boolean allowCrossNetworkUsage) {
                this.c = java.lang.Boolean.valueOf(allowCrossNetworkUsage);
                return this;
            }

            public org.chromium.net.C1308v.c f() {
                return new org.chromium.net.C1308v.c(this);
            }

            @i.Y(26)
            public org.chromium.net.C1308v.c.a g(@i.O java.time.Duration freshLookupTimeout) {
                java.util.Objects.requireNonNull(freshLookupTimeout);
                return h(freshLookupTimeout.toMillis());
            }

            public org.chromium.net.C1308v.c.a h(long freshLookupTimeoutMillis) {
                this.a = java.lang.Long.valueOf(freshLookupTimeoutMillis);
                return this;
            }

            @i.Y(26)
            public org.chromium.net.C1308v.c.a i(@i.O java.time.Duration maxExpiredDelay) {
                java.util.Objects.requireNonNull(maxExpiredDelay);
                return j(maxExpiredDelay.toMillis());
            }

            public org.chromium.net.C1308v.c.a j(long maxExpiredDelayMillis) {
                this.b = java.lang.Long.valueOf(maxExpiredDelayMillis);
                return this;
            }

            public org.chromium.net.C1308v.c.a k(boolean useStaleOnNameNotResolved) {
                this.d = java.lang.Boolean.valueOf(useStaleOnNameNotResolved);
                return this;
            }
        }

        public c(org.chromium.net.C1308v.c.a builder) {
            this.a = builder.a;
            this.b = builder.b;
            this.c = builder.c;
            this.d = builder.d;
        }

        public static org.chromium.net.C1308v.c.a a() {
            return new org.chromium.net.C1308v.c.a();
        }

        @i.Q
        public java.lang.Boolean b() {
            return this.c;
        }

        @i.Q
        public java.lang.Long c() {
            return this.a;
        }

        @i.Q
        public java.lang.Long d() {
            return this.b;
        }

        @i.Q
        public java.lang.Boolean e() {
            return this.d;
        }
    }

    public C1308v(org.chromium.net.C1308v.a builder) {
        this.c = builder.b;
        this.f = builder.c;
        this.d = builder.e;
        this.e = builder.f;
        this.a = builder.a;
        this.b = builder.d;
    }

    public static org.chromium.net.C1308v.a a() {
        return new org.chromium.net.C1308v.a();
    }

    @i.Q
    public java.lang.Boolean b() {
        return this.c;
    }

    @i.Q
    public java.lang.Boolean c() {
        return this.b;
    }

    @i.Q
    public java.lang.Long d() {
        return this.d;
    }

    @i.Q
    public java.lang.Boolean e() {
        return this.e;
    }

    @i.Q
    public org.chromium.net.C1308v.c f() {
        return this.f;
    }

    @i.Q
    public java.lang.Boolean g() {
        return this.a;
    }
}
