package org.chromium.net.impl;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class z {
    public static final int c = 38;

    @i.O
    public final org.chromium.net.C1292g0.a a;

    @i.O
    public final java.util.concurrent.Executor b;

    public z(@i.O java.util.concurrent.Executor executor, @i.O org.chromium.net.C1292g0.a backend) {
        if (!a()) {
            throw new java.lang.AssertionError(java.lang.String.format("This should not have been created: the Cronet API being used has an ApiLevel of %s, but ProxyCallback was added in ApiLevel %s", java.lang.Integer.valueOf(org.chromium.net.impl.VersionSafeCallbacks.a.b()), 38));
        }
        java.util.Objects.requireNonNull(executor);
        this.b = executor;
        java.util.Objects.requireNonNull(backend);
        this.a = backend;
    }

    public final boolean a() {
        return org.chromium.net.impl.VersionSafeCallbacks.a.b() >= 38;
    }

    @i.O
    public java.util.concurrent.Executor b() {
        return this.b;
    }

    public void c(org.chromium.net.C1292g0.a.AbstractC0156a request) {
        this.a.b(request);
    }

    public boolean d(@i.O java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> responseHeaders, int statusCode) {
        return this.a.c(responseHeaders, statusCode);
    }
}
