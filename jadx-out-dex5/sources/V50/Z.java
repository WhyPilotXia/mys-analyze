package v50;

@i.Z(extension = 31, version = 7)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Z extends org.chromium.net.I {
    public static final java.lang.String f = "HttpEngBuilderWrap";
    public static boolean g;
    public static boolean h;
    public final android.net.http.HttpEngine.Builder e;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[x50.EnumC1870f.values().length];
            a = iArr;
            try {
                iArr[x50.EnumC1870f.TRUE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[x50.EnumC1870f.FALSE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[x50.EnumC1870f.UNSET.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
        }
    }

    public Z(android.net.http.HttpEngine.Builder backend) {
        this.e = backend;
    }

    public static int w(x50.EnumC1870f value) {
        int i = v50.Z.a.a[value.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                if (i == 3) {
                    return 0;
                }
                throw new java.lang.AssertionError("Invalid OptionalBoolean value: " + java.lang.String.valueOf(value));
            }
        }
        return i2;
    }

    @i.n0
    public static android.net.http.ConnectionMigrationOptions x(x50.C1868d options) {
        android.net.http.ConnectionMigrationOptions.Builder builderA = v50.Q.a();
        builderA.setDefaultNetworkMigration(w(options.o()));
        builderA.setPathDegradationMigration(w(options.a()));
        x50.EnumC1870f enumC1870fN = options.n();
        builderA.setAllowNonDefaultNetworkUsage(w(enumC1870fN));
        x50.EnumC1870f enumC1870f = x50.EnumC1870f.TRUE;
        if (enumC1870fN == enumC1870f) {
            builderA.setPathDegradationMigration(w(enumC1870f));
        }
        return builderA.build();
    }

    @i.n0
    public static android.net.http.DnsOptions y(x50.C1868d options) {
        android.net.http.DnsOptions.StaleDnsOptions.Builder builderA = v50.N.a();
        int iT = options.t();
        if (iT != -1) {
            builderA.setFreshLookupTimeout(java.time.Duration.ofMillis(iT));
        }
        int iV = options.v();
        if (iV != -1) {
            builderA.setMaxExpiredDelay(java.time.Duration.ofMillis(iV));
        }
        builderA.setAllowCrossNetworkUsage(w(options.s())).setUseStaleOnNameNotResolved(w(options.z()));
        android.net.http.DnsOptions.Builder builderA2 = v50.O.a();
        builderA2.setUseHttpStackDnsResolver(w(options.b())).setStaleDns(w(options.u())).setStaleDnsOptions(builderA.build()).setPreestablishConnectionsToStaleDnsResults(w(options.r())).setPersistHostCache(w(options.y()));
        int iX = options.x();
        if (iX != -1) {
            builderA2.setPersistHostCachePeriod(java.time.Duration.ofMillis(iX));
        }
        return builderA2.build();
    }

    @i.n0
    public static android.net.http.QuicOptions z(x50.C1868d options) {
        android.net.http.QuicOptions.Builder builderA = v50.P.a();
        if (options.i() != null) {
            for (java.lang.String str : options.i().split(",")) {
                builderA.addAllowedQuicHost(str);
            }
        }
        int iL = options.l();
        if (iL != -1) {
            builderA.setInMemoryServerConfigsCacheSize(iL);
        }
        java.lang.String strB = options.B();
        if (strB != null) {
            builderA.setHandshakeUserAgent(strB);
        }
        int iJ = options.j();
        if (iJ != -1) {
            builderA.setIdleConnectionTimeout(java.time.Duration.ofSeconds(iJ));
        }
        return builderA.build();
    }

    @Override // org.chromium.net.I
    public org.chromium.net.I a(java.lang.String hostName, java.util.Set<byte[]> pinsSha256, boolean includeSubdomains, java.util.Date expirationDate) {
        this.e.addPublicKeyPins(hostName, pinsSha256, includeSubdomains, expirationDate.toInstant());
        return this;
    }

    @Override // org.chromium.net.I
    public org.chromium.net.I b(java.lang.String host, int port, int alternatePort) {
        this.e.addQuicHint(host, port, alternatePort);
        return this;
    }

    @Override // org.chromium.net.I
    public org.chromium.net.AbstractC1311y c() {
        return new org.chromium.net.impl.b(this.e.build());
    }

    @Override // org.chromium.net.I
    public org.chromium.net.I d(boolean value) {
        this.e.setEnableBrotli(value);
        return this;
    }

    @Override // org.chromium.net.I
    public org.chromium.net.I e(boolean value) {
        this.e.setEnableHttp2(value);
        return this;
    }

    @Override // org.chromium.net.I
    public org.chromium.net.I f(int cacheMode, long maxSize) {
        this.e.setEnableHttpCache(cacheMode, maxSize);
        return this;
    }

    @Override // org.chromium.net.I
    public org.chromium.net.I g(boolean value) {
        if (!h) {
            android.util.Log.i(f, "NetworkQualityEstimator is unsupported when HttpEngineNativeProvider is used");
            h = true;
        }
        return this;
    }

    @Override // org.chromium.net.I
    public org.chromium.net.I h(boolean value) {
        this.e.setEnablePublicKeyPinningBypassForLocalTrustAnchors(value);
        return this;
    }

    @Override // org.chromium.net.I
    public org.chromium.net.I i(boolean value) {
        this.e.setEnableQuic(value);
        return this;
    }

    @Override // org.chromium.net.I
    public org.chromium.net.I j(boolean value) {
        return this;
    }

    @Override // org.chromium.net.I
    public java.lang.String k() {
        return this.e.getDefaultUserAgent();
    }

    @Override // org.chromium.net.I
    public org.chromium.net.I p(java.lang.String stringOptions) {
        x50.C1868d c1868d = new x50.C1868d(stringOptions);
        this.e.setConnectionMigrationOptions(x(c1868d));
        this.e.setDnsOptions(y(c1868d));
        this.e.setQuicOptions(z(c1868d));
        return this;
    }

    @Override // org.chromium.net.I
    public org.chromium.net.I q(org.chromium.net.AbstractC1305s.a.b loader) {
        if (!g) {
            android.util.Log.i(f, "Custom library loader is unsupported when HttpEngineNativeProvider is used.");
            g = true;
        }
        return this;
    }

    @Override // org.chromium.net.I
    public org.chromium.net.I t(java.lang.String value) {
        this.e.setStoragePath(value);
        return this;
    }

    @Override // org.chromium.net.I
    public org.chromium.net.I u(int priority) {
        return this;
    }

    @Override // org.chromium.net.I
    public org.chromium.net.I v(java.lang.String userAgent) {
        this.e.setUserAgent(userAgent);
        return this;
    }
}
