package org.chromium.net;

/* renamed from: org.chromium.net.s, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1305s {
    public static final java.lang.String a = "s";
    public static final int b = -1;
    public static final int c = -1;
    public static final int d = 0;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 3;
    public static final int h = 4;
    public static final int i = 5;
    public static final long j = -1;

    /* renamed from: org.chromium.net.s$a */
    public static class a {
        public static final java.lang.String d = "CronetEngine.Builder";
        public static final int e = 0;
        public static final int f = 1;
        public static final int g = 2;
        public static final int h = 3;
        public org.json.JSONObject a;
        public final java.util.List<org.chromium.net.C1312z.a> b;
        public final org.chromium.net.I c;

        /* renamed from: org.chromium.net.s$a$a, reason: collision with other inner class name */
        public class C0157a implements java.util.Comparator<org.chromium.net.AbstractC1307u.a> {
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(org.chromium.net.AbstractC1307u.a p1, org.chromium.net.AbstractC1307u.a p2) {
                if (org.chromium.net.AbstractC1307u.c.equals(p1.a.f())) {
                    return 1;
                }
                if (org.chromium.net.AbstractC1307u.c.equals(p2.a.f())) {
                    return -1;
                }
                return -org.chromium.net.AbstractC1305s.a.h(p1.a.g(), p2.a.g());
            }
        }

        /* renamed from: org.chromium.net.s$a$b */
        public static abstract class b {
            public abstract void a(java.lang.String libName);
        }

        public a(android.content.Context context) {
            this(i(context));
        }

        @i.n0
        public static int h(java.lang.String s1, java.lang.String s2) throws java.lang.NumberFormatException {
            if (s1 == null || s2 == null) {
                throw new java.lang.IllegalArgumentException("The input values cannot be null");
            }
            java.lang.String[] strArrSplit = s1.split("\\.");
            java.lang.String[] strArrSplit2 = s2.split("\\.");
            for (int i = 0; i < strArrSplit.length && i < strArrSplit2.length; i++) {
                try {
                    int i2 = java.lang.Integer.parseInt(strArrSplit[i]);
                    int i3 = java.lang.Integer.parseInt(strArrSplit2[i]);
                    if (i2 != i3) {
                        return java.lang.Integer.signum(i2 - i3);
                    }
                } catch (java.lang.NumberFormatException e2) {
                    throw new java.lang.IllegalArgumentException("Unable to convert version segments into integers: " + strArrSplit[i] + " & " + strArrSplit2[i], e2);
                }
            }
            return java.lang.Integer.signum(strArrSplit.length - strArrSplit2.length);
        }

        public static org.chromium.net.I i(android.content.Context context) {
            i50.C1030i c1030iA = i50.C1030i.a("CronetEngine#createBuilderDelegate");
            try {
                long jUptimeMillis = android.os.SystemClock.uptimeMillis();
                org.chromium.net.AbstractC1307u.a aVar = r(context, new java.util.ArrayList(org.chromium.net.AbstractC1307u.d(context))).get(0);
                org.chromium.net.impl.k kVarB = org.chromium.net.impl.l.b(context, aVar.b);
                org.chromium.net.impl.k.b bVar = new org.chromium.net.impl.k.b();
                try {
                    bVar.e = java.lang.Boolean.FALSE;
                    bVar.b = org.chromium.net.impl.k.b.a.API;
                    bVar.d = aVar.b;
                    bVar.h = android.os.Process.myUid();
                    bVar.f = new org.chromium.net.impl.k.f(org.chromium.net.C1283c.b());
                    if (android.util.Log.isLoggable(d, 3)) {
                        android.util.Log.d(d, java.lang.String.format("Using '%s' provider for creating CronetEngine.Builder.", aVar.a));
                    }
                    org.chromium.net.I i = aVar.a.c().c;
                    java.lang.String strT = t(i);
                    if (strT != null) {
                        bVar.g = new org.chromium.net.impl.k.f(strT);
                    }
                    bVar.a = i.l();
                    bVar.e = java.lang.Boolean.TRUE;
                    bVar.c = (int) (android.os.SystemClock.uptimeMillis() - jUptimeMillis);
                    kVarB.b(bVar);
                    if (c1030iA != null) {
                        c1030iA.close();
                    }
                    return i;
                } catch (java.lang.Throwable th) {
                    bVar.c = (int) (android.os.SystemClock.uptimeMillis() - jUptimeMillis);
                    kVarB.b(bVar);
                    throw th;
                }
            } catch (java.lang.Throwable th2) {
                if (c1030iA != null) {
                    try {
                        c1030iA.close();
                    } catch (java.lang.Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }

        @i.n0
        public static java.util.List<org.chromium.net.AbstractC1307u.a> r(android.content.Context context, java.util.List<org.chromium.net.AbstractC1307u.a> providers) {
            if (providers.isEmpty()) {
                throw new java.lang.RuntimeException("Unable to find any Cronet provider. Have you included all necessary jars?");
            }
            java.util.Iterator<org.chromium.net.AbstractC1307u.a> it = providers.iterator();
            while (it.hasNext()) {
                if (!it.next().a.h()) {
                    it.remove();
                }
            }
            if (providers.isEmpty()) {
                throw new java.lang.RuntimeException("All available Cronet providers are disabled. A provider should be enabled before it can be used.");
            }
            java.util.Collections.sort(providers, new org.chromium.net.AbstractC1305s.a.C0157a());
            return providers;
        }

        public static int s(org.chromium.net.I builderDelegate) {
            try {
                java.lang.reflect.Method methodU = u(builderDelegate, "getApiLevel");
                if (methodU == null) {
                    return -1;
                }
                return ((java.lang.Integer) methodU.invoke(null, null)).intValue();
            } catch (java.lang.ReflectiveOperationException e2) {
                throw new java.lang.RuntimeException("Failed to retrieve Cronet impl API level", e2);
            }
        }

        public static java.lang.String t(org.chromium.net.I builderDelegate) {
            try {
                java.lang.reflect.Method methodU = u(builderDelegate, "getCronetVersion");
                if (methodU == null) {
                    return null;
                }
                return (java.lang.String) methodU.invoke(null, null);
            } catch (java.lang.ReflectiveOperationException e2) {
                throw new java.lang.RuntimeException("Failed to retrieve Cronet impl version", e2);
            }
        }

        public static java.lang.reflect.Method u(org.chromium.net.I builderDelegate, java.lang.String method) {
            try {
                return builderDelegate.getClass().getClassLoader().loadClass("org.chromium.net.impl.ImplVersion").getMethod(method, null);
            } catch (java.lang.ClassNotFoundException | java.lang.NoSuchMethodException unused) {
                return null;
            }
        }

        @org.chromium.net.C1298k.b
        public org.chromium.net.AbstractC1305s.a A(org.chromium.net.C1298k.a connectionMigrationOptionsBuilder) {
            return B(connectionMigrationOptionsBuilder.m());
        }

        @org.chromium.net.C1298k.b
        public org.chromium.net.AbstractC1305s.a B(final org.chromium.net.C1298k connectionMigrationOptions) {
            if (this.c.m().contains(1)) {
                this.c.n(connectionMigrationOptions);
                return this;
            }
            this.b.add(new org.chromium.net.C1312z.a() { // from class: org.chromium.net.q
                @Override // org.chromium.net.C1312z.a
                public final void a(org.json.JSONObject jSONObject) throws org.json.JSONException {
                    org.chromium.net.C1312z.b(jSONObject, connectionMigrationOptions);
                }
            });
            return this;
        }

        @org.chromium.net.C1308v.b
        public org.chromium.net.AbstractC1305s.a C(org.chromium.net.C1308v.a dnsOptions) {
            return D(dnsOptions.g());
        }

        @org.chromium.net.C1308v.b
        public org.chromium.net.AbstractC1305s.a D(final org.chromium.net.C1308v dnsOptions) {
            if (this.c.m().contains(2)) {
                this.c.o(dnsOptions);
                return this;
            }
            this.b.add(new org.chromium.net.C1312z.a() { // from class: org.chromium.net.r
                @Override // org.chromium.net.C1312z.a
                public final void a(org.json.JSONObject jSONObject) throws org.json.JSONException {
                    org.chromium.net.C1312z.d(jSONObject, dnsOptions);
                }
            });
            return this;
        }

        public org.chromium.net.AbstractC1305s.a E(org.chromium.net.AbstractC1305s.a.b loader) {
            this.c.q(loader);
            return this;
        }

        @org.chromium.net.n0.a
        public org.chromium.net.AbstractC1305s.a F(@i.Q org.chromium.net.n0 proxyOptions) {
            if (!this.c.m().contains(4)) {
                throw new java.lang.UnsupportedOperationException("This Cronet implementation does not support ProxyOptions");
            }
            this.c.r(proxyOptions);
            return this;
        }

        @org.chromium.net.q0.b
        public org.chromium.net.AbstractC1305s.a G(org.chromium.net.q0.a quicOptionsBuilder) {
            return H(quicOptionsBuilder.x());
        }

        @org.chromium.net.q0.b
        public org.chromium.net.AbstractC1305s.a H(final org.chromium.net.q0 quicOptions) {
            if (this.c.m().contains(3)) {
                this.c.s(quicOptions);
                return this;
            }
            this.b.add(new org.chromium.net.C1312z.a() { // from class: org.chromium.net.p
                @Override // org.chromium.net.C1312z.a
                public final void a(org.json.JSONObject jSONObject) throws org.json.JSONException {
                    org.chromium.net.C1312z.e(jSONObject, quicOptions);
                }
            });
            return this;
        }

        public org.chromium.net.AbstractC1305s.a I(java.lang.String value) {
            this.c.t(value);
            return this;
        }

        @java.lang.Deprecated
        public org.chromium.net.AbstractC1305s.a J(int priority) {
            this.c.u(priority);
            return this;
        }

        public org.chromium.net.AbstractC1305s.a K(java.lang.String userAgent) {
            this.c.v(userAgent);
            return this;
        }

        public org.chromium.net.AbstractC1305s.a d(java.lang.String hostName, java.util.Set<byte[]> pinsSha256, boolean includeSubdomains, java.util.Date expirationDate) {
            this.c.a(hostName, pinsSha256, includeSubdomains, expirationDate);
            return this;
        }

        public org.chromium.net.AbstractC1305s.a e(java.lang.String host, int port, int alternatePort) {
            this.c.b(host, port, alternatePort);
            return this;
        }

        public org.chromium.net.AbstractC1305s f() {
            return g();
        }

        public org.chromium.net.AbstractC1311y g() {
            int iS = s(this.c);
            if (iS != -1 && iS < v()) {
                android.util.Log.w(d, "The implementation version is lower than the API version. Calls to methods added in API " + (iS + 1) + " and newer will likely have no effect.");
            }
            z();
            return this.c.c();
        }

        public org.chromium.net.AbstractC1305s.a j(boolean value) {
            this.c.d(value);
            return this;
        }

        public org.chromium.net.AbstractC1305s.a k(boolean value) {
            this.c.e(value);
            return this;
        }

        public org.chromium.net.AbstractC1305s.a l(int cacheMode, long maxSize) {
            this.c.f(cacheMode, maxSize);
            return this;
        }

        public org.chromium.net.AbstractC1305s.a m(boolean value) {
            this.c.g(value);
            return this;
        }

        public org.chromium.net.AbstractC1305s.a n(boolean value) {
            this.c.h(value);
            return this;
        }

        public org.chromium.net.AbstractC1305s.a o(boolean value) {
            this.c.i(value);
            return this;
        }

        @java.lang.Deprecated
        public org.chromium.net.AbstractC1305s.a p(boolean value) {
            return this;
        }

        public java.lang.String q() {
            return this.c.k();
        }

        public final int v() {
            return org.chromium.net.C1283c.e();
        }

        public final void z() {
            org.json.JSONObject jSONObjectA = org.chromium.net.C1312z.a(this.a, this.b);
            if (jSONObjectA != null) {
                this.c.p(jSONObjectA.toString());
            }
        }

        public a(org.chromium.net.I builderDelegate) {
            this.b = new java.util.ArrayList();
            this.c = builderDelegate;
        }
    }

    public void a(org.chromium.net.t0.a listener) {
    }

    public void b(org.chromium.net.AbstractC1282b0 listener) {
    }

    public void c(org.chromium.net.AbstractC1284c0 listener) {
    }

    public void d(long networkHandle) {
    }

    public void e(boolean useLocalHostRequests, boolean useSmallerResponses, boolean disableOfflineCheck) {
    }

    public abstract java.net.URLStreamHandlerFactory f();

    public int g() {
        return -1;
    }

    public int h() {
        return -1;
    }

    public int i() {
        return 0;
    }

    @java.lang.Deprecated
    public abstract byte[] j();

    public int k() {
        return -1;
    }

    public int l() {
        return -1;
    }

    public abstract java.lang.String m();

    public org.chromium.net.AbstractC1285d.a n(java.lang.String url, org.chromium.net.AbstractC1285d.b callback, java.util.concurrent.Executor executor) {
        throw new java.lang.UnsupportedOperationException("Not implemented.");
    }

    public abstract org.chromium.net.D0.a o(java.lang.String url, org.chromium.net.D0.b callback, java.util.concurrent.Executor executor);

    public abstract java.net.URLConnection p(java.net.URL url) throws java.io.IOException;

    public void q(org.chromium.net.t0.a listener) {
    }

    public void r(org.chromium.net.AbstractC1282b0 listener) {
    }

    public void s(org.chromium.net.AbstractC1284c0 listener) {
    }

    public abstract void t();

    public void u(java.lang.String dirPath, boolean logAll, int maxSize) {
    }

    public abstract void v(java.lang.String fileName, boolean logAll);

    public abstract void w();
}
