package x50;

@i.Y(30)
/* renamed from: x50.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1865a extends org.chromium.net.impl.k {
    public static final java.lang.String c = "a";
    public final java.util.concurrent.atomic.AtomicInteger a;
    public final x50.C1871g b;

    /* renamed from: x50.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0187a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[org.chromium.net.impl.k.d.values().length];
            d = iArr;
            try {
                iArr[org.chromium.net.impl.k.d.CRONET_SOURCE_STATICALLY_LINKED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                d[org.chromium.net.impl.k.d.CRONET_SOURCE_PLAY_SERVICES.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                d[org.chromium.net.impl.k.d.CRONET_SOURCE_FALLBACK.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                d[org.chromium.net.impl.k.d.CRONET_SOURCE_PLATFORM.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                d[org.chromium.net.impl.k.d.CRONET_SOURCE_UNSPECIFIED.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[org.chromium.net.impl.k.e.b.values().length];
            c = iArr2;
            try {
                iArr2[org.chromium.net.impl.k.e.b.SUCCEEDED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                c[org.chromium.net.impl.k.e.b.ERROR.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                c[org.chromium.net.impl.k.e.b.CANCELLED.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            int[] iArr3 = new int[org.chromium.net.impl.k.b.a.values().length];
            b = iArr3;
            try {
                iArr3[org.chromium.net.impl.k.b.a.API.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            try {
                b[org.chromium.net.impl.k.b.a.IMPL.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
            int[] iArr4 = new int[org.chromium.net.impl.k.e.a.values().length];
            a = iArr4;
            try {
                iArr4[org.chromium.net.impl.k.e.a.NETWORK.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused11) {
            }
            try {
                a[org.chromium.net.impl.k.e.a.OTHER.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused12) {
            }
        }
    }

    public C1865a(int sampleRatePerSecond) {
        this(new x50.C1871g(sampleRatePerSecond));
    }

    public static int f(int source) {
        if (source != 1) {
            return source != 2 ? 0 : 1;
        }
        return 2;
    }

    public static int g(org.chromium.net.impl.k.b.a author) {
        int i = x50.C1865a.C0187a.b[author.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                return 0;
            }
        }
        return i2;
    }

    public static int h(org.chromium.net.impl.k.d source) {
        int i = x50.C1865a.C0187a.d[source.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        return 0;
                    }
                }
            }
        }
        return i2;
    }

    public static int i(org.chromium.net.impl.k.d source) {
        int i = x50.C1865a.C0187a.d[source.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        return 0;
                    }
                }
            }
        }
        return i2;
    }

    public static int j(org.chromium.net.impl.k.e.b requestTerminalState) {
        int i = x50.C1865a.C0187a.c[requestTerminalState.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    return 0;
                }
            }
        }
        return i2;
    }

    public static int k(org.chromium.net.impl.k.e.a failureReason) {
        int i = x50.C1865a.C0187a.a[failureReason.ordinal()];
        if (i != 1) {
            return i != 2 ? 0 : 100;
        }
        return 1;
    }

    public static int l(int httpCacheMode) {
        if (httpCacheMode == 0) {
            return 1;
        }
        if (httpCacheMode == 1) {
            return 2;
        }
        if (httpCacheMode == 2) {
            return 3;
        }
        if (httpCacheMode == 3) {
            return 4;
        }
        throw new java.lang.IllegalArgumentException("Expected httpCacheMode to range from 0 to 3");
    }

    @Override // org.chromium.net.impl.k
    public long a() {
        long jNextLong = java.util.concurrent.ThreadLocalRandom.current().nextLong(-9223372036854775807L, 9223372036854775805L);
        return jNextLong >= -1 ? jNextLong + 2 : jNextLong;
    }

    @Override // org.chromium.net.impl.k
    public void b(org.chromium.net.impl.k.b info) {
        i50.C1030i c1030iA = i50.C1030i.a("CronetLoggerImpl#logCronetEngineBuilderInitializedInfo");
        try {
            long j = info.a;
            int iG = g(info.b);
            int i = info.c;
            int iH = h(info.d);
            int value = x50.EnumC1870f.fromBoolean(info.e).getValue();
            int iB = info.f.b();
            int iC = info.f.c();
            int iA = info.f.a();
            int iD = info.f.d();
            org.chromium.net.impl.k.f fVar = info.g;
            int iB2 = fVar == null ? -1 : fVar.b();
            org.chromium.net.impl.k.f fVar2 = info.g;
            int iC2 = fVar2 == null ? -1 : fVar2.c();
            org.chromium.net.impl.k.f fVar3 = info.g;
            int iA2 = fVar3 == null ? -1 : fVar3.a();
            org.chromium.net.impl.k.f fVar4 = info.g;
            x50.C1866b.a(x50.C1866b.c, j, iG, i, iH, value, iB, iC, iA, iD, iB2, iC2, iA2, fVar4 == null ? -1 : fVar4.d(), info.h);
            if (c1030iA != null) {
                c1030iA.close();
            }
        } catch (java.lang.Throwable th) {
            if (c1030iA == null) {
                throw th;
            }
            try {
                c1030iA.close();
                throw th;
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // org.chromium.net.impl.k
    public void c(long cronetEngineId, org.chromium.net.impl.k.a builder, org.chromium.net.impl.k.f version, org.chromium.net.impl.k.d source) {
        if (builder == null || version == null || source == null) {
            return;
        }
        m(cronetEngineId, builder, version, source);
    }

    @Override // org.chromium.net.impl.k
    public void d(org.chromium.net.impl.k.c info) {
        if (android.os.Build.VERSION.SDK_INT < 33) {
            return;
        }
        i50.C1030i c1030iA = i50.C1030i.a("CronetLoggerImpl#logCronetInitializedInfo");
        try {
            x50.C1866b.d(x50.C1866b.d, info.a, info.b, info.c, -1, x50.EnumC1870f.UNSET.getValue(), new long[0], new long[0], info.h, h(info.i), android.os.Process.myUid());
            if (c1030iA != null) {
                c1030iA.close();
            }
        } catch (java.lang.Throwable th) {
            if (c1030iA != null) {
                try {
                    c1030iA.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // org.chromium.net.impl.k
    public void e(long cronetEngineId, org.chromium.net.impl.k.e trafficInfo) {
        if (trafficInfo == null) {
            return;
        }
        if (this.b.a()) {
            n(cronetEngineId, trafficInfo, this.a.getAndSet(0));
        } else {
            this.a.incrementAndGet();
        }
    }

    public void m(long cronetEngineId, org.chromium.net.impl.k.a builder, org.chromium.net.impl.k.f version, org.chromium.net.impl.k.d source) {
        try {
            i50.C1030i c1030iA = i50.C1030i.a("CronetLoggerImpl#writeCronetEngineCreation");
            try {
                x50.C1868d c1868d = new x50.C1868d(builder.b());
                x50.C1866b.c(x50.C1866b.a, cronetEngineId, version.b(), version.c(), version.a(), version.d(), i(source), builder.g(), builder.h(), l(builder.c()), builder.j(), builder.k(), builder.i(), builder.e(), c1868d.d(), c1868d.A().getValue(), c1868d.l(), c1868d.j(), c1868d.h().getValue(), c1868d.c().getValue(), c1868d.o().getValue(), c1868d.n().getValue(), c1868d.e().getValue(), c1868d.m(), c1868d.k(), c1868d.g().getValue(), c1868d.b().getValue(), c1868d.u().getValue(), c1868d.t(), c1868d.v(), c1868d.w(), c1868d.s().getValue(), c1868d.y().getValue(), c1868d.x(), c1868d.z().getValue(), c1868d.f().getValue(), builder.a(), android.os.Process.myUid());
                if (c1030iA != null) {
                    c1030iA.close();
                }
            } finally {
            }
        } catch (java.lang.Exception e) {
            java.lang.String str = c;
            if (android.util.Log.isLoggable(str, 3)) {
                android.util.Log.d(str, java.lang.String.format("Failed to log CronetEngine:%s creation: %s", java.lang.Long.valueOf(cronetEngineId), e.getMessage()));
            }
        }
    }

    @i.n0
    public void n(long cronetEngineId, org.chromium.net.impl.k.e trafficInfo, int samplesRateLimitedCount) {
        try {
            i50.C1030i c1030iA = i50.C1030i.a("CronetLoggerImpl#writeCronetTrafficReported");
            try {
                x50.C1866b.b(704, cronetEngineId, x50.C1872h.b(trafficInfo.q()), x50.C1872h.a(trafficInfo.p()), x50.C1872h.d(trafficInfo.s()), x50.C1872h.c(trafficInfo.r()), trafficInfo.t(), x50.C1869e.b(trafficInfo.j()), (int) trafficInfo.g().toMillis(), (int) trafficInfo.z().toMillis(), trafficInfo.B(), trafficInfo.a(), samplesRateLimitedCount, j(trafficInfo.u()), trafficInfo.l(), -1L, -1L, trafficInfo.o(), trafficInfo.m(), x50.EnumC1870f.fromBoolean(java.lang.Boolean.valueOf(trafficInfo.h())).getValue(), x50.EnumC1870f.fromBoolean(java.lang.Boolean.valueOf(trafficInfo.f())).getValue(), trafficInfo.A(), trafficInfo.k(), trafficInfo.n(), f(trafficInfo.b()), k(trafficInfo.e()), x50.EnumC1870f.fromBoolean(java.lang.Boolean.valueOf(trafficInfo.i())).getValue(), trafficInfo.d(), h(trafficInfo.c()), trafficInfo.w(), trafficInfo.x(), trafficInfo.v(), trafficInfo.y());
                if (c1030iA != null) {
                    c1030iA.close();
                }
            } finally {
            }
        } catch (java.lang.Exception e) {
            this.a.addAndGet(samplesRateLimitedCount);
            java.lang.String str = c;
            if (android.util.Log.isLoggable(str, 3)) {
                android.util.Log.d(str, java.lang.String.format("Failed to log cronet traffic sample for CronetEngine %s: %s", java.lang.Long.valueOf(cronetEngineId), e.getMessage()));
            }
        }
    }

    @i.n0
    public C1865a(x50.C1871g rateLimiter) {
        this.a = new java.util.concurrent.atomic.AtomicInteger();
        this.b = rateLimiter;
    }
}
