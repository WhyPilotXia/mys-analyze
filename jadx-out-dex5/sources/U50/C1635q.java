package u50;

/* renamed from: u50.q, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1635q {
    public final java.util.Map<java.lang.String, u50.C1635q.b> a;

    /* renamed from: u50.q$a */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[u50.C1626h.c.b.values().length];
            a = iArr;
            try {
                iArr[u50.C1626h.c.b.BOOL_VALUE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[u50.C1626h.c.b.INT_VALUE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[u50.C1626h.c.b.FLOAT_VALUE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                a[u50.C1626h.c.b.STRING_VALUE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                a[u50.C1626h.c.b.BYTES_VALUE.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                a[u50.C1626h.c.b.VALUE_NOT_SET.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
        }
    }

    @i.n0
    public C1635q(java.util.Map<java.lang.String, u50.C1635q.b> flags) {
        this.a = flags;
    }

    public static int[] c(java.lang.String versionString) {
        try {
            if (versionString.isEmpty()) {
                throw new java.lang.IllegalArgumentException("Version string is empty");
            }
            java.util.StringTokenizer stringTokenizer = new java.util.StringTokenizer(versionString, ".");
            int iCountTokens = stringTokenizer.countTokens();
            int[] iArr = new int[iCountTokens];
            for (int i = 0; i < iCountTokens; i++) {
                iArr[i] = java.lang.Integer.parseInt(stringTokenizer.nextToken());
            }
            return iArr;
        } catch (java.lang.RuntimeException e) {
            throw new java.lang.IllegalArgumentException("Unable to parse HTTP flags version string: `" + versionString + "`", e);
        }
    }

    public static u50.C1635q d(u50.C1630l flags, java.lang.String appId, java.lang.String cronetVersion, boolean isTelemetryEnabled) {
        i50.C1030i c1030iA = i50.C1030i.a("Cronet ResolvedFlags#resolve");
        try {
            int[] iArrC = c(cronetVersion);
            java.util.HashMap map = new java.util.HashMap();
            for (java.util.Map.Entry<java.lang.String, u50.C1626h> entry : flags.w1().entrySet()) {
                try {
                    u50.C1635q.b bVarK = u50.C1635q.b.k(entry.getValue(), appId, iArrC, isTelemetryEnabled);
                    if (bVarK != null) {
                        map.put(entry.getKey(), bVarK);
                    }
                } catch (java.lang.RuntimeException e) {
                    throw new java.lang.IllegalArgumentException("Unable to resolve HTTP flag `" + entry.getKey() + "`", e);
                }
            }
            u50.C1635q c1635q = new u50.C1635q(map);
            if (c1030iA != null) {
                c1030iA.close();
            }
            return c1635q;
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

    public java.util.Map<java.lang.String, u50.C1635q.b> b() {
        return java.util.Collections.unmodifiableMap(this.a);
    }

    /* renamed from: u50.q$b */
    public static final class b {
        public final java.lang.Object a;

        /* renamed from: u50.q$b$a */
        public enum a {
            BOOL,
            INT,
            FLOAT,
            STRING,
            BYTES
        }

        @i.n0
        public b(boolean value) {
            this.a = java.lang.Boolean.valueOf(value);
        }

        public static u50.C1635q.b c(u50.C1626h.c constrainedValue) {
            u50.C1626h.c.b bVarH0 = constrainedValue.H0();
            switch (u50.C1635q.a.a[bVarH0.ordinal()]) {
                case 1:
                    return new u50.C1635q.b(constrainedValue.getBoolValue());
                case 2:
                    return new u50.C1635q.b(constrainedValue.getIntValue());
                case 3:
                    return new u50.C1635q.b(constrainedValue.a());
                case 4:
                    return new u50.C1635q.b(constrainedValue.getStringValue());
                case 5:
                    return new u50.C1635q.b(constrainedValue.g1());
                case 6:
                    return null;
                default:
                    throw new java.lang.IllegalArgumentException("Flag value uses unknown value type " + java.lang.String.valueOf(bVarH0));
            }
        }

        public static boolean j(int[] cronetVersion, int[] minVersion) {
            int i = 0;
            while (i < java.lang.Math.max(cronetVersion.length, minVersion.length)) {
                int i2 = i < cronetVersion.length ? cronetVersion[i] : 0;
                int i3 = i < minVersion.length ? minVersion[i] : 0;
                if (i2 > i3) {
                    return true;
                }
                if (i2 < i3) {
                    return false;
                }
                i++;
            }
            return true;
        }

        @i.Q
        public static u50.C1635q.b k(u50.C1626h flagValue, java.lang.String appId, int[] cronetVersion, boolean isTelemetryEnabled) {
            for (u50.C1626h.c cVar : flagValue.B()) {
                if (isTelemetryEnabled || cVar.m()) {
                    if (!cVar.y1() || cVar.getAppId().equals(appId)) {
                        if (!cVar.d1() || j(cronetVersion, u50.C1635q.c(cVar.y()))) {
                            return c(cVar);
                        }
                    }
                }
            }
            return null;
        }

        public final void b(u50.C1635q.b.a requestedType) {
            u50.C1635q.b.a aVarI = i();
            if (requestedType == aVarI) {
                return;
            }
            throw new java.lang.IllegalStateException("Attempted to access flag value as " + java.lang.String.valueOf(requestedType) + ", but actual type is " + java.lang.String.valueOf(aVarI));
        }

        public boolean d() {
            b(u50.C1635q.b.a.BOOL);
            return ((java.lang.Boolean) this.a).booleanValue();
        }

        public com.google.protobuf.ByteString e() {
            b(u50.C1635q.b.a.BYTES);
            return (com.google.protobuf.ByteString) this.a;
        }

        public float f() {
            b(u50.C1635q.b.a.FLOAT);
            return ((java.lang.Float) this.a).floatValue();
        }

        public long g() {
            b(u50.C1635q.b.a.INT);
            return ((java.lang.Long) this.a).longValue();
        }

        public java.lang.String h() {
            b(u50.C1635q.b.a.STRING);
            return (java.lang.String) this.a;
        }

        public u50.C1635q.b.a i() {
            java.lang.Object obj = this.a;
            if (obj instanceof java.lang.Boolean) {
                return u50.C1635q.b.a.BOOL;
            }
            if (obj instanceof java.lang.Long) {
                return u50.C1635q.b.a.INT;
            }
            if (obj instanceof java.lang.Float) {
                return u50.C1635q.b.a.FLOAT;
            }
            if (obj instanceof java.lang.String) {
                return u50.C1635q.b.a.STRING;
            }
            if (obj instanceof com.google.protobuf.ByteString) {
                return u50.C1635q.b.a.BYTES;
            }
            throw new java.lang.IllegalStateException("Unexpected flag value type: " + this.a.getClass().getName());
        }

        public java.lang.String toString() {
            return this.a.toString();
        }

        @i.n0
        public b(long value) {
            this.a = java.lang.Long.valueOf(value);
        }

        @i.n0
        public b(float value) {
            this.a = java.lang.Float.valueOf(value);
        }

        @i.n0
        public b(java.lang.String value) {
            this.a = value;
        }

        @i.n0
        public b(com.google.protobuf.ByteString value) {
            this.a = value;
        }
    }
}
