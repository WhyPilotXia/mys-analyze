package org.chromium.net;

/* renamed from: org.chromium.net.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1298k {

    @i.Q
    public final java.lang.Boolean a;

    @i.Q
    public final java.lang.Boolean b;

    @i.Q
    public final java.lang.Boolean c;

    @i.Q
    public final java.lang.Boolean d;

    @i.Q
    public final java.lang.Long e;

    @i.Q
    public final java.lang.Boolean f;

    @i.Q
    public final java.lang.Boolean g;

    @i.Q
    public final java.lang.Long h;

    @i.Q
    public final java.lang.Integer i;

    @i.Q
    public final java.lang.Integer j;

    /* renamed from: org.chromium.net.k$a */
    public static class a {

        @i.Q
        public java.lang.Boolean a;

        @i.Q
        public java.lang.Boolean b;

        @i.Q
        public java.lang.Boolean c;

        @i.Q
        public java.lang.Boolean d;

        @i.Q
        public java.lang.Long e;

        @i.Q
        public java.lang.Boolean f;

        @i.Q
        public java.lang.Boolean g;

        @i.Q
        public java.lang.Long h;

        @i.Q
        public java.lang.Integer i;

        @i.Q
        public java.lang.Integer j;

        @org.chromium.net.C1298k.b
        public org.chromium.net.C1298k.a k(boolean enable) {
            this.g = java.lang.Boolean.valueOf(enable);
            return this;
        }

        @org.chromium.net.C1298k.b
        public org.chromium.net.C1298k.a l(boolean allowServerMigration) {
            this.c = java.lang.Boolean.valueOf(allowServerMigration);
            return this;
        }

        public org.chromium.net.C1298k m() {
            return new org.chromium.net.C1298k(this);
        }

        public org.chromium.net.C1298k.a n(boolean enableDefaultNetworkConnectionMigration) {
            this.a = java.lang.Boolean.valueOf(enableDefaultNetworkConnectionMigration);
            return this;
        }

        public org.chromium.net.C1298k.a o(boolean enable) {
            this.b = java.lang.Boolean.valueOf(enable);
            return this;
        }

        @org.chromium.net.C1298k.b
        public org.chromium.net.C1298k.a p(boolean migrateIdleConnections) {
            this.d = java.lang.Boolean.valueOf(migrateIdleConnections);
            return this;
        }

        @org.chromium.net.C1298k.b
        public org.chromium.net.C1298k.a q(boolean retryPreHandshakeErrorsOnAlternateNetwork) {
            this.f = java.lang.Boolean.valueOf(retryPreHandshakeErrorsOnAlternateNetwork);
            return this;
        }

        @org.chromium.net.C1298k.b
        public org.chromium.net.C1298k.a r(long idleConnectionMigrationPeriodSeconds) {
            this.e = java.lang.Long.valueOf(idleConnectionMigrationPeriodSeconds);
            return this;
        }

        @org.chromium.net.C1298k.b
        public org.chromium.net.C1298k.a s(int maxPathDegradingEagerMigrationsCount) {
            this.j = java.lang.Integer.valueOf(maxPathDegradingEagerMigrationsCount);
            return this;
        }

        @org.chromium.net.C1298k.b
        public org.chromium.net.C1298k.a t(long maxTimeOnNonDefaultNetworkSeconds) {
            this.h = java.lang.Long.valueOf(maxTimeOnNonDefaultNetworkSeconds);
            return this;
        }

        @org.chromium.net.C1298k.b
        public org.chromium.net.C1298k.a u(int maxWriteErrorEagerMigrationsCount) {
            this.i = java.lang.Integer.valueOf(maxWriteErrorEagerMigrationsCount);
            return this;
        }

        public a() {
        }
    }

    @i.b0
    /* renamed from: org.chromium.net.k$b */
    public @interface b {
    }

    public static org.chromium.net.C1298k.a a() {
        return new org.chromium.net.C1298k.a();
    }

    @i.Q
    public java.lang.Boolean b() {
        return this.g;
    }

    @i.Q
    public java.lang.Boolean c() {
        return this.c;
    }

    @i.Q
    public java.lang.Boolean d() {
        return this.a;
    }

    @i.Q
    public java.lang.Boolean e() {
        return this.b;
    }

    @i.Q
    public java.lang.Long f() {
        return this.e;
    }

    @i.Q
    public java.lang.Integer g() {
        return this.j;
    }

    @i.Q
    public java.lang.Long h() {
        return this.h;
    }

    @i.Q
    public java.lang.Integer i() {
        return this.i;
    }

    @i.Q
    public java.lang.Boolean j() {
        return this.d;
    }

    @i.Q
    public java.lang.Boolean k() {
        return this.f;
    }

    public C1298k(org.chromium.net.C1298k.a builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.c = builder.c;
        this.d = builder.d;
        this.e = builder.e;
        this.f = builder.f;
        this.g = builder.g;
        this.h = builder.h;
        this.i = builder.i;
        this.j = builder.j;
    }
}
