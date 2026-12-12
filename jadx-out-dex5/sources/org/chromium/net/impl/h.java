package org.chromium.net.impl;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class h extends org.chromium.net.I {
    public static final java.util.regex.Pattern u = java.util.regex.Pattern.compile("^[0-9\\.]*$");

    @i.n0
    public static int v = org.chromium.net.impl.VersionSafeCallbacks.a.b();

    @i.n0
    public static final int w = 0;
    public final org.chromium.net.impl.k e;
    public final android.content.Context f;
    public final java.util.List<org.chromium.net.impl.h.e> g;
    public final java.util.List<org.chromium.net.impl.h.d> h;
    public boolean i;
    public java.lang.String j;
    public java.lang.String k;
    public boolean l;
    public boolean m;
    public boolean n;
    public org.chromium.net.impl.h.b o;
    public long p;
    public java.lang.String q;
    public long r;
    public boolean s;

    @i.Q
    public org.chromium.net.impl.A t;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[org.chromium.net.impl.h.b.values().length];
            a = iArr;
            try {
                iArr[org.chromium.net.impl.h.b.DISABLED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[org.chromium.net.impl.h.b.DISK_NO_HTTP.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[org.chromium.net.impl.h.b.DISK.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                a[org.chromium.net.impl.h.b.MEMORY.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
        }
    }

    @i.n0
    public enum b {
        DISABLED(0, false),
        DISK(1, true),
        DISK_NO_HTTP(1, false),
        MEMORY(2, true);

        private final boolean mContentCacheEnabled;
        private final int mType;

        b(int type, boolean contentCacheEnabled) {
            this.mContentCacheEnabled = contentCacheEnabled;
            this.mType = type;
        }

        @i.n0
        public static org.chromium.net.impl.h.b fromPublicBuilderCacheMode(int cacheMode) {
            if (cacheMode == 0) {
                return DISABLED;
            }
            if (cacheMode == 1) {
                return MEMORY;
            }
            if (cacheMode == 2) {
                return DISK_NO_HTTP;
            }
            if (cacheMode == 3) {
                return DISK;
            }
            throw new java.lang.IllegalArgumentException("Unknown public builder cache mode");
        }

        public int getType() {
            return this.mType;
        }

        public boolean isContentCacheEnabled() {
            return this.mContentCacheEnabled;
        }

        public int toPublicBuilderCacheMode() {
            int i = org.chromium.net.impl.h.a.a[ordinal()];
            if (i == 1) {
                return 0;
            }
            int i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    if (i == 4) {
                        return 1;
                    }
                    throw new java.lang.IllegalArgumentException("Unknown internal builder cache mode");
                }
            }
            return i2;
        }
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface c {
    }

    public static class d {
        public final java.lang.String a;
        public final byte[][] b;
        public final boolean c;
        public final java.util.Date d;

        public d(java.lang.String host, byte[][] hashes, boolean includeSubdomains, java.util.Date expirationDate) {
            this.a = host;
            this.b = hashes;
            this.c = includeSubdomains;
            this.d = expirationDate;
        }
    }

    public static class e {
        public final java.lang.String a;
        public final int b;
        public final int c;

        public e(java.lang.String host, int port, int alternatePort) {
            this.a = host;
            this.b = port;
            this.c = alternatePort;
        }
    }

    public h(android.content.Context context, org.chromium.net.impl.k.d cronetSource) {
        this.g = new java.util.ArrayList();
        this.h = new java.util.ArrayList();
        long jUptimeMillis = android.os.SystemClock.uptimeMillis();
        android.content.Context applicationContext = context.getApplicationContext();
        this.f = applicationContext;
        this.e = org.chromium.net.impl.l.b(applicationContext, cronetSource);
        try {
            i(true);
            e(true);
            d(false);
            f(0, 0L);
            g(false);
            h(true);
            Q(jUptimeMillis, true, cronetSource);
        } catch (java.lang.Throwable th) {
            Q(jUptimeMillis, false, cronetSource);
            throw th;
        }
    }

    public static java.lang.String h0(java.lang.String hostName) throws java.lang.IllegalArgumentException {
        if (u.matcher(hostName).matches()) {
            throw new java.lang.IllegalArgumentException("Hostname " + hostName + " is illegal. A hostname should not consist of digits and/or dots only.");
        }
        if (hostName.length() > 255) {
            throw new java.lang.IllegalArgumentException("Hostname " + hostName + " is too long. The name of the host does not comply with RFC 1122 and RFC 1123.");
        }
        try {
            return java.net.IDN.toASCII(hostName, 2);
        } catch (java.lang.IllegalArgumentException unused) {
            throw new java.lang.IllegalArgumentException("Hostname " + hostName + " is illegal. The name of the host does not comply with RFC 1122 and RFC 1123.");
        }
    }

    @Override // org.chromium.net.I
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public org.chromium.net.impl.h d(boolean value) {
        this.n = value;
        return this;
    }

    @Override // org.chromium.net.I
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public org.chromium.net.impl.h e(boolean value) {
        this.m = value;
        return this;
    }

    @Override // org.chromium.net.I
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public org.chromium.net.impl.h f(int cacheMode, long maxSize) {
        org.chromium.net.impl.h.b bVarFromPublicBuilderCacheMode = org.chromium.net.impl.h.b.fromPublicBuilderCacheMode(cacheMode);
        if (bVarFromPublicBuilderCacheMode.getType() == 1 && f0() == null) {
            throw new java.lang.IllegalArgumentException("Storage path must be set");
        }
        this.o = bVarFromPublicBuilderCacheMode;
        this.p = maxSize;
        return this;
    }

    @Override // org.chromium.net.I
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public org.chromium.net.impl.h g(boolean value) {
        this.s = value;
        return this;
    }

    @Override // org.chromium.net.I
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public org.chromium.net.impl.h h(boolean value) {
        this.i = value;
        return this;
    }

    @Override // org.chromium.net.I
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public org.chromium.net.impl.h i(boolean value) {
        this.l = value;
        return this;
    }

    @Override // org.chromium.net.I
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public org.chromium.net.impl.h j(boolean value) {
        return this;
    }

    public java.lang.String H() {
        return this.q;
    }

    public android.content.Context I() {
        return this.f;
    }

    public java.lang.String J() {
        return this.l ? v50.L1.c(this.f) : "";
    }

    @i.Q
    public org.chromium.net.impl.A K() {
        return this.t;
    }

    @i.n0
    public java.lang.String L() {
        return this.j;
    }

    @i.n0
    public boolean M() {
        return this.m;
    }

    public long N() {
        return this.p;
    }

    @i.n0
    public int O() {
        return this.o.getType();
    }

    public org.chromium.net.impl.VersionSafeCallbacks.c P() {
        return null;
    }

    public final void Q(long startUptimeMillis, boolean successful, org.chromium.net.impl.k.d cronetSource) {
        if (v >= 30) {
            return;
        }
        org.chromium.net.impl.k.b bVar = new org.chromium.net.impl.k.b();
        bVar.e = java.lang.Boolean.FALSE;
        try {
            bVar.b = org.chromium.net.impl.k.b.a.IMPL;
            bVar.h = android.os.Process.myUid();
            bVar.g = new org.chromium.net.impl.k.f(org.chromium.net.impl.ImplVersion.getCronetVersion());
            bVar.d = cronetSource;
            bVar.f = new org.chromium.net.impl.k.f(org.chromium.net.impl.VersionSafeCallbacks.a.a());
            bVar.a = l();
            bVar.e = java.lang.Boolean.valueOf(successful);
        } finally {
            bVar.c = (int) (android.os.SystemClock.uptimeMillis() - startUptimeMillis);
            this.e.b(bVar);
        }
    }

    public long R() {
        return this.r;
    }

    @i.n0
    public boolean S() {
        return this.s;
    }

    public int T() {
        return this.o.toPublicBuilderCacheMode();
    }

    @i.n0
    public boolean U() {
        return this.i;
    }

    public java.util.List<org.chromium.net.impl.h.d> V() {
        return this.h;
    }

    @i.n0
    public boolean W() {
        return this.l;
    }

    public java.util.List<org.chromium.net.impl.h.e> X() {
        return this.g;
    }

    @Override // org.chromium.net.I
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public org.chromium.net.impl.h p(java.lang.String options) {
        this.q = options;
        return this;
    }

    @Override // org.chromium.net.I
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public org.chromium.net.impl.h q(org.chromium.net.AbstractC1305s.a.b loader) {
        return this;
    }

    public org.chromium.net.impl.h a0(long mockCertVerifier) {
        this.r = mockCertVerifier;
        return this;
    }

    @Override // org.chromium.net.I
    /* renamed from: b0, reason: merged with bridge method [inline-methods] */
    public org.chromium.net.impl.h r(@i.Q org.chromium.net.n0 proxyOptions) {
        if (proxyOptions != null) {
            this.t = new org.chromium.net.impl.A(proxyOptions);
        }
        return this;
    }

    @Override // org.chromium.net.I
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    public org.chromium.net.impl.h t(java.lang.String value) {
        if (!new java.io.File(value).isDirectory()) {
            throw new java.lang.IllegalArgumentException("Storage path must be set to existing directory");
        }
        this.k = value;
        return this;
    }

    @Override // org.chromium.net.I
    /* renamed from: d0, reason: merged with bridge method [inline-methods] */
    public org.chromium.net.impl.h u(int priority) {
        return this;
    }

    @Override // org.chromium.net.I
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public org.chromium.net.impl.h v(java.lang.String userAgent) {
        this.j = userAgent;
        return this;
    }

    @i.n0
    public java.lang.String f0() {
        return this.k;
    }

    public org.chromium.net.impl.k.a g0() {
        return new org.chromium.net.impl.k.a(U(), L(), f0(), W(), M(), y(), T(), H(), S(), 0, l());
    }

    @Override // org.chromium.net.I
    public java.lang.String k() {
        return v50.L1.b(this.f);
    }

    @Override // org.chromium.net.I
    public long l() {
        return 0L;
    }

    @Override // org.chromium.net.I
    public java.util.Set<java.lang.Integer> m() {
        java.util.HashSet hashSet = new java.util.HashSet();
        hashSet.add(4);
        return java.util.Collections.unmodifiableSet(hashSet);
    }

    @Override // org.chromium.net.I
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public org.chromium.net.impl.h a(java.lang.String hostName, java.util.Set<byte[]> pinsSha256, boolean includeSubdomains, java.util.Date expirationDate) throws java.lang.IllegalArgumentException {
        java.util.Objects.requireNonNull(hostName, "The hostname cannot be null.");
        java.util.Objects.requireNonNull(pinsSha256, "The set of SHA256 pins cannot be null.");
        java.util.Objects.requireNonNull(expirationDate, "The pin expiration date cannot be null.");
        java.lang.String strH0 = h0(hostName);
        java.util.HashMap map = new java.util.HashMap();
        for (byte[] bArr : pinsSha256) {
            if (bArr == null || bArr.length != 32) {
                throw new java.lang.IllegalArgumentException("Public key pin is invalid");
            }
            map.put(android.util.Base64.encodeToString(bArr, 0), bArr);
        }
        this.h.add(new org.chromium.net.impl.h.d(strH0, (byte[][]) map.values().toArray(new byte[map.size()][]), includeSubdomains, expirationDate));
        return this;
    }

    @Override // org.chromium.net.I
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public org.chromium.net.impl.h b(java.lang.String host, int port, int alternatePort) {
        if (!host.contains(K50.c.r)) {
            this.g.add(new org.chromium.net.impl.h.e(host, port, alternatePort));
            return this;
        }
        throw new java.lang.IllegalArgumentException("Illegal QUIC Hint Host: " + host);
    }

    @i.n0
    public boolean y() {
        return this.n;
    }

    public boolean z() {
        return !this.o.isContentCacheEnabled();
    }

    public h(android.content.Context context) {
        this(context, org.chromium.net.impl.k.d.CRONET_SOURCE_UNSPECIFIED);
    }
}
