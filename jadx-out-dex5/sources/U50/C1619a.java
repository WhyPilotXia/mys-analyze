package u50;

/* renamed from: u50.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1619a {

    @i.n0
    public static final java.lang.String a = "ChromiumBaseFeature_";

    @i.n0
    public static final java.lang.String b = "_PARAM_";

    /* renamed from: u50.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0174a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[u50.C1635q.b.a.values().length];
            a = iArr;
            try {
                iArr[u50.C1635q.b.a.BOOL.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[u50.C1635q.b.a.INT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[u50.C1635q.b.a.FLOAT.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                a[u50.C1635q.b.a.STRING.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                a[u50.C1635q.b.a.BYTES.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: u50.a$b */
    public static final class b {
        public java.lang.String a;

        @i.Q
        public java.lang.String b;

        public b() {
        }
    }

    public static void a(java.lang.String flagName, u50.C1635q.b flagValue, java.util.Map<java.lang.String, u50.C1621c.C0175c.a> featureStateBuilders) {
        u50.C1619a.b bVarE = e(flagName);
        if (bVarE == null) {
            return;
        }
        u50.C1621c.C0175c.a aVarL1 = featureStateBuilders.get(bVarE.a);
        if (aVarL1 == null) {
            aVarL1 = u50.C1621c.C0175c.L1();
            featureStateBuilders.put(bVarE.a, aVarL1);
        }
        java.lang.String str = bVarE.b;
        if (str == null) {
            c(flagValue, aVarL1);
        } else {
            b(str, flagValue, aVarL1);
        }
    }

    public static void b(java.lang.String paramName, u50.C1635q.b value, u50.C1621c.C0175c.a featureStateBuilder) {
        com.google.protobuf.ByteString byteStringCopyFrom;
        u50.C1635q.b.a aVarI = value.i();
        int i = u50.C1619a.C0174a.a[aVarI.ordinal()];
        if (i == 1) {
            byteStringCopyFrom = com.google.protobuf.ByteString.copyFrom(value.d() ? "true" : "false", java.nio.charset.StandardCharsets.UTF_8);
        } else if (i == 2) {
            byteStringCopyFrom = com.google.protobuf.ByteString.copyFrom(java.lang.Long.toString(value.g(), 10), java.nio.charset.StandardCharsets.UTF_8);
        } else if (i == 3) {
            byteStringCopyFrom = com.google.protobuf.ByteString.copyFrom(java.lang.Float.toString(value.f()), java.nio.charset.StandardCharsets.UTF_8);
        } else if (i == 4) {
            byteStringCopyFrom = com.google.protobuf.ByteString.copyFrom(value.h(), java.nio.charset.StandardCharsets.UTF_8);
        } else {
            if (i != 5) {
                throw new java.lang.UnsupportedOperationException("Unsupported HTTP flag value type for base::Feature param `" + paramName + "`: " + java.lang.String.valueOf(aVarI));
            }
            byteStringCopyFrom = value.e();
        }
        featureStateBuilder.R0(paramName, byteStringCopyFrom);
    }

    public static void c(u50.C1635q.b value, u50.C1621c.C0175c.a featureStateBuilder) {
        u50.C1635q.b.a aVarI = value.i();
        if (aVarI == u50.C1635q.b.a.BOOL) {
            featureStateBuilder.F1(value.d());
            return;
        }
        throw new java.lang.IllegalArgumentException("HTTP flag has type " + java.lang.String.valueOf(aVarI) + ", but only boolean flags are supported as base::Feature overrides");
    }

    public static u50.C1621c d(u50.C1635q flags) {
        java.util.HashMap map = new java.util.HashMap();
        for (java.util.Map.Entry<java.lang.String, u50.C1635q.b> entry : flags.b().entrySet()) {
            try {
                a(entry.getKey(), entry.getValue(), map);
            } catch (java.lang.RuntimeException e) {
                throw new java.lang.IllegalArgumentException("Could not parse HTTP flag `" + entry.getKey() + "` as a base::Feature override", e);
            }
        }
        u50.C1621c.b bVarI1 = u50.C1621c.I1();
        for (java.util.Map.Entry entry2 : map.entrySet()) {
            bVarI1.F0((java.lang.String) entry2.getKey(), (u50.C1621c.C0175c) ((u50.C1621c.C0175c.a) entry2.getValue()).build());
        }
        return (u50.C1621c) bVarI1.build();
    }

    @i.Q
    public static u50.C1619a.b e(java.lang.String flagName) {
        if (!flagName.startsWith(a)) {
            return null;
        }
        java.lang.String strSubstring = flagName.substring(20);
        u50.C1619a.b bVar = new u50.C1619a.b();
        int iIndexOf = strSubstring.indexOf(b);
        if (iIndexOf < 0) {
            bVar.a = strSubstring;
        } else {
            bVar.a = strSubstring.substring(0, iIndexOf);
            bVar.b = strSubstring.substring(iIndexOf + 7);
        }
        return bVar;
    }
}
