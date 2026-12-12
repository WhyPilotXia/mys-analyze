package org.chromium.net;

/* renamed from: org.chromium.net.g0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1292g0 {
    public static final int f = 0;
    public static final int g = 1;
    public final int a;

    @i.O
    public final java.lang.String b;
    public final int c;

    @i.O
    public final java.util.concurrent.Executor d;

    @i.O
    public final org.chromium.net.C1292g0.a e;

    /* renamed from: org.chromium.net.g0$a */
    public static abstract class a {

        /* renamed from: org.chromium.net.g0$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC0156a implements java.lang.AutoCloseable {
            public abstract void a(@i.O java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> extraHeaders);

            @Override // java.lang.AutoCloseable
            public abstract void close();
        }

        @i.Q
        @java.lang.Deprecated
        public java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> a() {
            throw new java.lang.UnsupportedOperationException("At least one overload of onBeforeTunnelRequest must be overridden");
        }

        public void b(@i.O org.chromium.net.C1292g0.a.AbstractC0156a request) {
            try {
                java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> listA = a();
                if (listA != null) {
                    request.a(listA);
                }
                if (request != null) {
                    request.close();
                }
            } catch (java.lang.Throwable th) {
                if (request != null) {
                    try {
                        request.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        public abstract boolean c(@i.O java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> responseHeaders, int statusCode);
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    /* renamed from: org.chromium.net.g0$b */
    public @interface b {
    }

    public C1292g0(int scheme, @i.O java.lang.String host, int port, @i.O java.util.concurrent.Executor executor, @i.O org.chromium.net.C1292g0.a callback) {
        if (scheme != 0 && scheme != 1) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("Unknown scheme %s", java.lang.Integer.valueOf(scheme)));
        }
        this.a = scheme;
        java.util.Objects.requireNonNull(host);
        this.b = host;
        this.c = port;
        java.util.Objects.requireNonNull(executor);
        this.d = executor;
        java.util.Objects.requireNonNull(callback);
        this.e = callback;
    }

    @i.O
    public org.chromium.net.C1292g0.a b() {
        return this.e;
    }

    @i.O
    public java.util.concurrent.Executor c() {
        return this.d;
    }

    @i.O
    public java.lang.String d() {
        return this.b;
    }

    public int e() {
        return this.c;
    }

    public int f() {
        return this.a;
    }

    @java.lang.Deprecated
    public C1292g0(int scheme, @i.O java.lang.String host, int port, @i.O org.chromium.net.C1292g0.a callback) {
        this(scheme, host, port, new java.util.concurrent.Executor() { // from class: org.chromium.net.f0
            @Override // java.util.concurrent.Executor
            public final void execute(java.lang.Runnable runnable) {
                runnable.run();
            }
        }, callback);
    }
}
