package org.chromium.net;

@java.lang.Deprecated
/* renamed from: org.chromium.net.y, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1311y extends org.chromium.net.AbstractC1305s {
    public static final java.lang.String k = "Cronet_OverrideWithHttpEngine";
    public static final int l = -1;
    public static final int m = 0;
    public static final int n = 1;
    public static final int o = 2;
    public static final int p = 3;
    public static final int q = 4;
    public static final int r = 5;
    public static final long s = -1;

    /* renamed from: org.chromium.net.y$a */
    public static class a extends org.chromium.net.AbstractC1305s.a {
        public a(android.content.Context context) {
            super(context);
        }

        @Override // org.chromium.net.AbstractC1305s.a
        /* renamed from: L, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.AbstractC1311y.a d(java.lang.String hostName, java.util.Set<byte[]> pinsSha256, boolean includeSubdomains, java.util.Date expirationDate) {
            super.d(hostName, pinsSha256, includeSubdomains, expirationDate);
            return this;
        }

        @Override // org.chromium.net.AbstractC1305s.a
        /* renamed from: M, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.AbstractC1311y.a e(java.lang.String host, int port, int alternatePort) {
            super.e(host, port, alternatePort);
            return this;
        }

        @Override // org.chromium.net.AbstractC1305s.a
        /* renamed from: N, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.AbstractC1311y f() {
            return g();
        }

        @Override // org.chromium.net.AbstractC1305s.a
        /* renamed from: O, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.AbstractC1311y.a k(boolean value) {
            super.k(value);
            return this;
        }

        @Override // org.chromium.net.AbstractC1305s.a
        /* renamed from: P, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.AbstractC1311y.a l(int cacheMode, long maxSize) {
            super.l(cacheMode, maxSize);
            return this;
        }

        @Override // org.chromium.net.AbstractC1305s.a
        /* renamed from: Q, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.AbstractC1311y.a m(boolean value) {
            super.m(value);
            return this;
        }

        @Override // org.chromium.net.AbstractC1305s.a
        /* renamed from: R, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.AbstractC1311y.a n(boolean value) {
            super.n(value);
            return this;
        }

        @Override // org.chromium.net.AbstractC1305s.a
        /* renamed from: S, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.AbstractC1311y.a o(boolean value) {
            super.o(value);
            return this;
        }

        @Override // org.chromium.net.AbstractC1305s.a
        /* renamed from: T, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.AbstractC1311y.a p(boolean value) {
            return this;
        }

        @i.n0
        public org.chromium.net.I U() {
            return this.c;
        }

        @Override // org.chromium.net.AbstractC1305s.a
        @org.chromium.net.C1298k.b
        /* renamed from: V, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.AbstractC1311y.a B(org.chromium.net.C1298k options) {
            super.B(options);
            return this;
        }

        @Override // org.chromium.net.AbstractC1305s.a
        @org.chromium.net.C1308v.b
        /* renamed from: W, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.AbstractC1311y.a D(org.chromium.net.C1308v options) {
            super.D(options);
            return this;
        }

        public org.chromium.net.AbstractC1311y.a X(java.lang.String options) {
            this.a = org.chromium.net.C1312z.f(options);
            return this;
        }

        @Override // org.chromium.net.AbstractC1305s.a
        /* renamed from: Y, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.AbstractC1311y.a E(org.chromium.net.AbstractC1305s.a.b loader) {
            super.E(loader);
            return this;
        }

        @Override // org.chromium.net.AbstractC1305s.a
        @org.chromium.net.q0.b
        /* renamed from: Z, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.AbstractC1311y.a H(org.chromium.net.q0 options) {
            super.H(options);
            return this;
        }

        @Override // org.chromium.net.AbstractC1305s.a
        /* renamed from: a0, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.AbstractC1311y.a I(java.lang.String value) {
            super.I(value);
            return this;
        }

        @Override // org.chromium.net.AbstractC1305s.a
        /* renamed from: b0, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.AbstractC1311y.a J(int priority) {
            super.J(priority);
            return this;
        }

        @Override // org.chromium.net.AbstractC1305s.a
        /* renamed from: c0, reason: merged with bridge method [inline-methods] */
        public org.chromium.net.AbstractC1311y.a K(java.lang.String userAgent) {
            super.K(userAgent);
            return this;
        }

        public a(org.chromium.net.I builderDelegate) {
            super(builderDelegate);
        }
    }

    public static boolean A(android.content.Context context) {
        u50.C1635q.b bVar = org.chromium.net.D.a(context).b().get(k);
        return bVar != null && bVar.d();
    }

    @Override // org.chromium.net.AbstractC1305s
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public abstract org.chromium.net.AbstractC1310x.a n(java.lang.String url, org.chromium.net.AbstractC1285d.b callback, java.util.concurrent.Executor executor);

    @Override // org.chromium.net.AbstractC1305s
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public abstract org.chromium.net.A.a o(java.lang.String url, org.chromium.net.D0.b callback, java.util.concurrent.Executor executor);

    public java.net.URLConnection z(java.net.URL url, java.net.Proxy proxy) throws java.io.IOException {
        return url.openConnection(proxy);
    }
}
