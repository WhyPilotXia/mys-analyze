package at;

@kotlin.jvm.internal.r0({"SMAP\nMHYTurboUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MHYTurboUtils.kt\ncom/mihoyo/reactlibrary/custom/utils/MHYTurboUtils\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n136#2,9:131\n216#2:140\n217#2:143\n145#2:144\n1#3:141\n1#3:142\n*S KotlinDebug\n*F\n+ 1 MHYTurboUtils.kt\ncom/mihoyo/reactlibrary/custom/utils/MHYTurboUtils\n*L\n117#1:131,9\n117#1:140\n117#1:143\n117#1:144\n117#1:142\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class h {

    @D60.l
    public static final at.h a = new at.h();
    public static final int b = 1001;

    @D60.l
    public static final java.lang.String c = "REACT_ERROR_UNKNOWN";
    public static final int d = 1002;

    @D60.l
    public static final java.lang.String e = "REACT_ERROR_INPUT";
    public static final int f = 1003;

    @D60.l
    public static final java.lang.String g = "REACT_ERROR_USER_CANCEL";
    public static final int h = 1004;

    @D60.l
    public static final java.lang.String i = "REACT_ERROR_RESULT_NULL";

    public static final class a {
        public final int a;

        @D60.l
        public final java.lang.String b;

        /* JADX WARN: Illegal instructions before constructor call */
        public a() {
            java.lang.String str = null;
            this(0, str, 3, str);
        }

        public static /* synthetic */ at.h.a d(at.h.a aVar, int i, java.lang.String str, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                i = aVar.a;
            }
            if ((i2 & 2) != 0) {
                str = aVar.b;
            }
            return aVar.c(i, str);
        }

        public final int a() {
            return this.a;
        }

        @D60.l
        public final java.lang.String b() {
            return this.b;
        }

        @D60.l
        public final at.h.a c(int i, @D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "errorMessage");
            return new at.h.a(i, str);
        }

        public final int e() {
            return this.a;
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof at.h.a)) {
                return false;
            }
            at.h.a aVar = (at.h.a) obj;
            return this.a == aVar.a && kotlin.jvm.internal.K.g(this.b, aVar.b);
        }

        @D60.l
        public final java.lang.String f() {
            return this.b;
        }

        public int hashCode() {
            return (java.lang.Integer.hashCode(this.a) * 31) + this.b.hashCode();
        }

        @D60.l
        public java.lang.String toString() {
            return "MHYTurboError(errorCode=" + this.a + ", errorMessage=" + this.b + ")";
        }

        public a(int i, @D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "errorMessage");
            this.a = i;
            this.b = str;
        }

        public /* synthetic */ a(int i, java.lang.String str, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 1001 : i, (i2 & 2) != 0 ? "REACT_ERROR_UNKNOWN" : str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.facebook.react.bridge.WritableMap d(at.h hVar, java.util.Map map, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            map = new java.util.LinkedHashMap();
        }
        return hVar.c(map);
    }

    public static /* synthetic */ com.facebook.react.bridge.WritableMap h(at.h hVar, int i2, java.lang.String str, int i3, java.lang.Object obj) {
        if ((i3 & 1) != 0) {
            str = "";
        }
        return hVar.e(i2, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void n(at.h hVar, com.facebook.react.bridge.Promise promise, java.util.Map map, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            map = new java.util.LinkedHashMap();
        }
        hVar.m(promise, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void r(at.h hVar, com.facebook.react.bridge.Promise promise, java.util.Map map, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            map = new java.util.LinkedHashMap();
        }
        hVar.q(promise, map);
    }

    public final com.facebook.react.bridge.WritableMap a(java.lang.String str, int i2) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        linkedHashMap.put("retcode", java.lang.Integer.valueOf(i2));
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("message", str);
        linkedHashMap.put("data", null);
        com.facebook.react.bridge.WritableNativeMap writableNativeMapMakeNativeMap = com.facebook.react.bridge.Arguments.makeNativeMap(linkedHashMap);
        kotlin.jvm.internal.K.o(writableNativeMapMakeNativeMap, "makeNativeMap(...)");
        return writableNativeMapMakeNativeMap;
    }

    public final com.facebook.react.bridge.WritableMap b(java.lang.Throwable th) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        linkedHashMap.put("retcode", 1001);
        java.lang.String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        linkedHashMap.put("message", message);
        linkedHashMap.put("data", null);
        com.facebook.react.bridge.WritableNativeMap writableNativeMapMakeNativeMap = com.facebook.react.bridge.Arguments.makeNativeMap(linkedHashMap);
        kotlin.jvm.internal.K.o(writableNativeMapMakeNativeMap, "makeNativeMap(...)");
        return writableNativeMapMakeNativeMap;
    }

    public final com.facebook.react.bridge.WritableMap c(java.util.Map<java.lang.String, java.lang.Object> map) {
        try {
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
            linkedHashMap.put("retcode", 0);
            linkedHashMap.put("data", map);
            linkedHashMap.put("message", Mt.f.b);
            com.facebook.react.bridge.WritableNativeMap writableNativeMapMakeNativeMap = com.facebook.react.bridge.Arguments.makeNativeMap(linkedHashMap);
            kotlin.jvm.internal.K.o(writableNativeMapMakeNativeMap, "makeNativeMap(...)");
            return writableNativeMapMakeNativeMap;
        } catch (java.lang.Exception e2) {
            return b(e2);
        }
    }

    @D60.l
    public final com.facebook.react.bridge.WritableMap e(int i2, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "message");
        return a(str, i2);
    }

    @D60.l
    public final com.facebook.react.bridge.WritableMap f(@D60.l at.h.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "<this>");
        return a(aVar.f(), aVar.e());
    }

    @D60.l
    public final com.facebook.react.bridge.WritableMap g(@D60.l java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(th, "<this>");
        return b(th);
    }

    public final void i(@D60.l com.facebook.react.bridge.Promise promise, @D60.l at.h.a aVar) {
        kotlin.jvm.internal.K.p(promise, "<this>");
        kotlin.jvm.internal.K.p(aVar, "error");
        o(promise, aVar.f(), aVar.e());
    }

    public final void j(@D60.l com.facebook.react.bridge.Promise promise, @D60.m java.lang.String str, int i2) {
        kotlin.jvm.internal.K.p(promise, "<this>");
        o(promise, str, i2);
    }

    public final void k(@D60.l com.facebook.react.bridge.Promise promise, @D60.l java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(promise, "<this>");
        kotlin.jvm.internal.K.p(th, "e");
        p(promise, th);
    }

    @D60.l
    public final com.facebook.react.bridge.WritableMap l(@D60.l java.util.Map<java.lang.String, java.lang.Object> map) {
        kotlin.jvm.internal.K.p(map, "<this>");
        return c(map);
    }

    public final void m(@D60.l com.facebook.react.bridge.Promise promise, @D60.l java.util.Map<java.lang.String, java.lang.Object> map) {
        kotlin.jvm.internal.K.p(promise, "<this>");
        kotlin.jvm.internal.K.p(map, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT);
        q(promise, map);
    }

    public final void o(com.facebook.react.bridge.Promise promise, java.lang.String str, int i2) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        linkedHashMap.put("retcode", java.lang.Integer.valueOf(i2));
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("message", str);
        linkedHashMap.put("data", null);
        com.facebook.react.bridge.WritableNativeMap writableNativeMapMakeNativeMap = com.facebook.react.bridge.Arguments.makeNativeMap(linkedHashMap);
        kotlin.jvm.internal.K.o(writableNativeMapMakeNativeMap, "makeNativeMap(...)");
        promise.resolve(writableNativeMapMakeNativeMap);
    }

    public final void p(com.facebook.react.bridge.Promise promise, java.lang.Throwable th) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        linkedHashMap.put("retcode", 1001);
        java.lang.String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        linkedHashMap.put("message", message);
        linkedHashMap.put("data", null);
        com.facebook.react.bridge.WritableNativeMap writableNativeMapMakeNativeMap = com.facebook.react.bridge.Arguments.makeNativeMap(linkedHashMap);
        kotlin.jvm.internal.K.o(writableNativeMapMakeNativeMap, "makeNativeMap(...)");
        promise.resolve(writableNativeMapMakeNativeMap);
    }

    public final void q(com.facebook.react.bridge.Promise promise, java.util.Map<java.lang.String, java.lang.Object> map) {
        try {
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
            linkedHashMap.put("retcode", 0);
            linkedHashMap.put("data", map);
            linkedHashMap.put("message", Mt.f.b);
            com.facebook.react.bridge.WritableNativeMap writableNativeMapMakeNativeMap = com.facebook.react.bridge.Arguments.makeNativeMap(linkedHashMap);
            kotlin.jvm.internal.K.o(writableNativeMapMakeNativeMap, "makeNativeMap(...)");
            promise.resolve(writableNativeMapMakeNativeMap);
        } catch (java.lang.Exception e2) {
            p(promise, e2);
        }
    }

    @D60.l
    public final java.util.Map<java.lang.String, java.lang.Object> s(@D60.l java.util.Map<java.lang.String, java.lang.Object> map) {
        kotlin.jvm.internal.K.p(map, "<this>");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.util.Map.Entry<java.lang.String, java.lang.Object> entry : map.entrySet()) {
            java.lang.String key = entry.getKey();
            java.lang.Object value = entry.getValue();
            Ky.V vA = value != null ? Ky.r0.a(key, value) : null;
            if (vA != null) {
                arrayList.add(vA);
            }
        }
        return Ny.o0.J0(Ny.o0.D0(arrayList));
    }

    public final double t(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<this>");
        try {
            return java.lang.Double.parseDouble(str);
        } catch (java.lang.Exception unused) {
            return 0.0d;
        }
    }
}
