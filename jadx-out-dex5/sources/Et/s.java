package et;

@kotlin.jvm.internal.r0({"SMAP\nMHYPreRequestManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MHYPreRequestManager.kt\ncom/mihoyo/reactlibrary/manager/MHYPreRequestManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,485:1\n1863#2,2:486\n1863#2,2:494\n1863#2,2:496\n72#3,2:488\n72#3,2:491\n1#4:490\n1#4:493\n216#5,2:498\n*S KotlinDebug\n*F\n+ 1 MHYPreRequestManager.kt\ncom/mihoyo/reactlibrary/manager/MHYPreRequestManager\n*L\n29#1:486,2\n240#1:494,2\n280#1:496,2\n83#1:488,2\n124#1:491,2\n83#1:490\n124#1:493\n404#1:498,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class s {

    @D60.l
    public static final et.s a = new et.s();

    @D60.l
    public static final java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mihoyo.reactlibrary.bean.MHYPreRequestInfo> b = new java.util.concurrent.ConcurrentHashMap<>();

    @D60.l
    public static final java.util.concurrent.ConcurrentHashMap<java.lang.String, et.s.b> c = new java.util.concurrent.ConcurrentHashMap<>();

    public static abstract class a {

        /* renamed from: et.s$a$a, reason: collision with other inner class name */
        public static final class C0128a extends et.s.a {

            @D60.l
            public final java.lang.String a;

            public C0128a(@D60.l java.lang.String str) {
                kotlin.jvm.internal.K.p(str, "response");
                this.a = str;
            }

            public static /* synthetic */ et.s.a.C0128a c(et.s.a.C0128a c0128a, java.lang.String str, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    str = c0128a.a;
                }
                return c0128a.b(str);
            }

            @D60.l
            public final java.lang.String a() {
                return this.a;
            }

            @D60.l
            public final et.s.a.C0128a b(@D60.l java.lang.String str) {
                kotlin.jvm.internal.K.p(str, "response");
                return new et.s.a.C0128a(str);
            }

            @D60.l
            public final java.lang.String d() {
                return this.a;
            }

            public boolean equals(@D60.m java.lang.Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof et.s.a.C0128a) && kotlin.jvm.internal.K.g(this.a, ((et.s.a.C0128a) obj).a);
            }

            public int hashCode() {
                return this.a.hashCode();
            }

            @D60.l
            public java.lang.String toString() {
                return "ReturnCache(response=" + this.a + ")";
            }
        }

        public static final class b extends et.s.a {

            @D60.l
            public static final et.s.a.b a = new et.s.a.b();
        }

        public static final class c extends et.s.a {

            @D60.l
            public static final et.s.a.c a = new et.s.a.c();
        }
    }

    public static final class b {

        @D60.m
        public java.lang.String a;

        @D60.l
        public final java.util.List<kotlin.jvm.functions.Function1<java.lang.String, Ky.N0>> b;

        @D60.l
        public final java.util.List<kotlin.jvm.functions.Function2<java.lang.Long, java.lang.String, Ky.N0>> c;
        public boolean d;

        public b() {
            this(null, null, null, false, 15, null);
        }

        @D60.m
        public final java.lang.String a() {
            return this.a;
        }

        @D60.l
        public final java.util.List<kotlin.jvm.functions.Function2<java.lang.Long, java.lang.String, Ky.N0>> b() {
            return this.c;
        }

        @D60.l
        public final java.util.List<kotlin.jvm.functions.Function1<java.lang.String, Ky.N0>> c() {
            return this.b;
        }

        public final boolean d() {
            return this.d;
        }

        public final void e(@D60.m java.lang.String str) {
            this.a = str;
        }

        public final void f(boolean z) {
            this.d = z;
        }

        public b(@D60.m java.lang.String str, @D60.l java.util.List<kotlin.jvm.functions.Function1<java.lang.String, Ky.N0>> list, @D60.l java.util.List<kotlin.jvm.functions.Function2<java.lang.Long, java.lang.String, Ky.N0>> list2, boolean z) {
            kotlin.jvm.internal.K.p(list, "pendingSuccessCallbacks");
            kotlin.jvm.internal.K.p(list2, "pendingFailedCallbacks");
            this.a = str;
            this.b = list;
            this.c = list2;
            this.d = z;
        }

        public /* synthetic */ b(java.lang.String str, java.util.List list, java.util.List list2, boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? new java.util.ArrayList() : list, (i & 4) != 0 ? new java.util.ArrayList() : list2, (i & 8) != 0 ? false : z);
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.mihoyo.reactlibrary.bean.RequestMethod.values().length];
            try {
                iArr[com.mihoyo.reactlibrary.bean.RequestMethod.POST.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.reactlibrary.bean.RequestMethod.GET.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public static final class d implements Q10.f {
        public final /* synthetic */ kotlin.jvm.functions.Function2<java.lang.Long, java.lang.String, Ky.N0> a;
        public final /* synthetic */ kotlin.jvm.functions.Function1<java.lang.String, Ky.N0> b;

        /* JADX WARN: Multi-variable type inference failed */
        public d(kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.String, Ky.N0> function2, kotlin.jvm.functions.Function1<? super java.lang.String, Ky.N0> function1) {
            this.a = function2;
            this.b = function1;
        }

        public void onFailure(Q10.e eVar, java.io.IOException iOException) {
            kotlin.jvm.internal.K.p(eVar, "call");
            kotlin.jvm.internal.K.p(iOException, "e");
            java.lang.String message = iOException.getMessage();
            if (message == null) {
                message = "Network request failed";
            }
            Vs.b.a.b("MHYPreRequestManager", "sendRequestByNative: Request failed - " + message);
            this.a.invoke(-1L, message);
        }

        public void onResponse(Q10.e eVar, Q10.G g) {
            java.lang.String strString;
            kotlin.jvm.internal.K.p(eVar, "call");
            kotlin.jvm.internal.K.p(g, "response");
            kotlin.jvm.functions.Function1<java.lang.String, Ky.N0> function1 = this.b;
            kotlin.jvm.functions.Function2<java.lang.Long, java.lang.String, Ky.N0> function2 = this.a;
            try {
                if (g.isSuccessful()) {
                    try {
                        Q10.H hZ = g.z();
                        if (hZ == null || (strString = hZ.string()) == null) {
                            strString = "";
                        }
                        Vs.b.a.a("MHYPreRequestManager", "sendRequestByNative: Response received, length=" + strString.length());
                        function1.invoke(strString);
                    } catch (java.lang.Exception e) {
                        Vs.b.a.b("MHYPreRequestManager", "sendRequestByNative: Read response error - " + e.getMessage());
                        function2.invoke(-3L, "Read response error: " + e.getMessage());
                    }
                } else {
                    java.lang.String str = "HTTP " + g.R() + ": " + g.v0();
                    Vs.b.a.b("MHYPreRequestManager", "sendRequestByNative: HTTP error - " + str);
                    function2.invoke(java.lang.Long.valueOf((long) g.R()), str);
                }
                Ky.N0 n0 = Ky.N0.a;
                fz.c.a(g, (java.lang.Throwable) null);
            } finally {
            }
        }
    }

    public static final Ky.N0 j(kotlin.jvm.functions.Function1 function1, java.lang.String str, java.lang.String str2) {
        kotlin.jvm.internal.K.p(function1, "$onSuccess");
        kotlin.jvm.internal.K.p(str, "$key");
        kotlin.jvm.internal.K.p(str2, "response");
        function1.invoke(str2);
        Vs.b.a.a("MHYPreRequestManager", "executeRequest: completed for key:" + str);
        return Ky.N0.a;
    }

    public static final Ky.N0 k(kotlin.jvm.functions.Function2 function2, java.lang.String str, long j, java.lang.String str2) {
        kotlin.jvm.internal.K.p(function2, "$onFailed");
        kotlin.jvm.internal.K.p(str, "$key");
        kotlin.jvm.internal.K.p(str2, "message");
        function2.invoke(java.lang.Long.valueOf(j), str2);
        Vs.b.a.a("MHYPreRequestManager", "executeRequest: failed for key:" + str + " code:" + j + " message:" + str2);
        return Ky.N0.a;
    }

    public static final Ky.N0 q(java.lang.String str, kotlin.jvm.functions.Function1 function1, java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "$key");
        kotlin.jvm.internal.K.p(function1, "$onSuccess");
        kotlin.jvm.internal.K.p(str2, "response");
        a.n(str, str2, function1);
        return Ky.N0.a;
    }

    public static final Ky.N0 r(java.lang.String str, kotlin.jvm.functions.Function2 function2, long j, java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "$key");
        kotlin.jvm.internal.K.p(function2, "$onFailed");
        kotlin.jvm.internal.K.p(str2, "message");
        Vs.b.a.a("MHYPreRequestManager", "preRequest failed: key=" + str + " code=" + j + " message=" + str2);
        a.m(str, j, str2, function2);
        return Ky.N0.a;
    }

    public final void e(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "key");
        java.util.concurrent.ConcurrentHashMap<java.lang.String, et.s.b> concurrentHashMap = c;
        if (concurrentHashMap.containsKey(str)) {
            concurrentHashMap.remove(str);
            Vs.b.a.a("MHYPreRequestManager", "Cleaned up state for key=" + str);
        }
    }

    public final void f() {
        c.clear();
        Vs.b.a.a("MHYPreRequestManager", "Cleared all pre-request cache");
    }

    public final void g() {
        b.clear();
    }

    public final void h(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "componentName");
        b.remove(str);
    }

    public final void i(final java.lang.String str, com.mihoyo.reactlibrary.bean.MHYPreRequestInfo mHYPreRequestInfo, java.lang.String str2, gt.InterfaceC0977a interfaceC0977a, final kotlin.jvm.functions.Function1<? super java.lang.String, Ky.N0> function1, final kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.String, Ky.N0> function2) {
        com.mihoyo.reactlibrary.bean.MHYNetWorkRequestInfo netWorkRequestInfo$default = com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.toNetWorkRequestInfo$default(mHYPreRequestInfo, str2, interfaceC0977a, null, 4, null);
        if (netWorkRequestInfo$default == null) {
            return;
        }
        s(netWorkRequestInfo$default.getUrl(), netWorkRequestInfo$default.getBody(), netWorkRequestInfo$default.getHeader(), netWorkRequestInfo$default.getMethod(), new kotlin.jvm.functions.Function1() { // from class: et.o
            public final java.lang.Object invoke(java.lang.Object obj) {
                return et.s.j(function1, str, (java.lang.String) obj);
            }
        }, new kotlin.jvm.functions.Function2() { // from class: et.p
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return et.s.k(function2, str, ((java.lang.Long) obj).longValue(), (java.lang.String) obj2);
            }
        });
    }

    public final void l(@D60.l java.lang.String str, @D60.l kotlin.jvm.functions.Function1<? super java.lang.String, Ky.N0> function1, @D60.l kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.String, Ky.N0> function2) {
        et.s.a c0128a;
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(function1, "onSuccess");
        kotlin.jvm.internal.K.p(function2, "onFailed");
        java.util.concurrent.ConcurrentHashMap<java.lang.String, et.s.b> concurrentHashMap = c;
        et.s.b bVar = concurrentHashMap.get(str);
        if (bVar == null) {
            bVar = new et.s.b(null, null, null, false, 15, null);
            et.s.b bVarPutIfAbsent = concurrentHashMap.putIfAbsent(str, bVar);
            if (bVarPutIfAbsent != null) {
                bVar = bVarPutIfAbsent;
            }
        }
        et.s.b bVar2 = bVar;
        kotlin.jvm.internal.K.m(bVar2);
        synchronized (bVar2) {
            try {
                if (bVar2.a() != null) {
                    Vs.b.a.a("MHYPreRequestManager", "doRequest: key=" + str + " hit cache");
                    java.lang.String strA = bVar2.a();
                    kotlin.jvm.internal.K.m(strA);
                    c0128a = new et.s.a.C0128a(strA);
                } else if (bVar2.d()) {
                    Vs.b.a.a("MHYPreRequestManager", "doRequest: key=" + str + " waiting for preRequest");
                    bVar2.c().add(function1);
                    bVar2.b().add(function2);
                    c0128a = et.s.a.c.a;
                } else {
                    Vs.b.a.a("MHYPreRequestManager", "doRequest: key=" + str + " starting new request");
                    c0128a = et.s.a.b.a;
                }
                Ky.N0 n0 = Ky.N0.a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        if (c0128a instanceof et.s.a.C0128a) {
            function1.invoke(((et.s.a.C0128a) c0128a).d());
            e(str);
            return;
        }
        if ((c0128a instanceof et.s.a.c) || !(c0128a instanceof et.s.a.b)) {
            return;
        }
        Vs.b.a.a("MHYPreRequestManager", "doRequest: key=" + str + " has no pre-request, returning failure");
        e(str);
        function2.invoke(-1L, "No pre-request found for key: " + str);
    }

    public final void m(java.lang.String str, long j, java.lang.String str2, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.String, Ky.N0> function2) {
        java.util.List listY5;
        et.s.b bVar = c.get(str);
        if (bVar == null) {
            return;
        }
        synchronized (bVar) {
            bVar.f(false);
            listY5 = Ny.S.Y5(bVar.b());
            bVar.c().clear();
            bVar.b().clear();
            Vs.b.a.a("MHYPreRequestManager", "preRequest failed: key=" + str + ", pendingFailedCallbacks=" + listY5.size());
            Ky.N0 n0 = Ky.N0.a;
        }
        function2.invoke(java.lang.Long.valueOf(j), str2);
        java.util.Iterator it = listY5.iterator();
        while (it.hasNext()) {
            ((kotlin.jvm.functions.Function2) it.next()).invoke(java.lang.Long.valueOf(j), str2);
        }
        e(str);
    }

    public final void n(java.lang.String str, java.lang.String str2, kotlin.jvm.functions.Function1<? super java.lang.String, Ky.N0> function1) {
        java.util.List listY5;
        et.s.b bVar = c.get(str);
        if (bVar == null) {
            return;
        }
        synchronized (bVar) {
            bVar.e(str2);
            bVar.f(false);
            listY5 = Ny.S.Y5(bVar.c());
            bVar.c().clear();
            bVar.b().clear();
            Vs.b.a.a("MHYPreRequestManager", "preRequest complete: key=" + str + ", pendingCallbacks=" + listY5.size());
            Ky.N0 n0 = Ky.N0.a;
        }
        function1.invoke(str2);
        java.util.Iterator it = listY5.iterator();
        while (it.hasNext()) {
            ((kotlin.jvm.functions.Function1) it.next()).invoke(str2);
        }
        if (listY5.isEmpty()) {
            return;
        }
        e(str);
    }

    public final void o(java.lang.String str, java.lang.String str2, kotlin.jvm.functions.Function1<? super java.lang.String, Ky.N0> function1) {
        et.s.b bVar = c.get(str);
        if (bVar != null) {
            synchronized (bVar) {
                bVar.f(false);
                Ky.N0 n0 = Ky.N0.a;
            }
        }
        Vs.b.a.a("MHYPreRequestManager", "doRequest complete: key=" + str);
        function1.invoke(str2);
        e(str);
    }

    public final void p(@D60.l final java.lang.String str, @D60.l com.mihoyo.reactlibrary.bean.MHYPreRequestInfo mHYPreRequestInfo, @D60.l java.lang.String str2, @D60.l gt.InterfaceC0977a interfaceC0977a, @D60.l final kotlin.jvm.functions.Function1<? super java.lang.String, Ky.N0> function1, @D60.l final kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.String, Ky.N0> function2) {
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(mHYPreRequestInfo, "info");
        kotlin.jvm.internal.K.p(str2, "env");
        kotlin.jvm.internal.K.p(interfaceC0977a, "transformer");
        kotlin.jvm.internal.K.p(function1, "onSuccess");
        kotlin.jvm.internal.K.p(function2, "onFailed");
        if (mHYPreRequestInfo.isValid()) {
            java.util.concurrent.ConcurrentHashMap<java.lang.String, et.s.b> concurrentHashMap = c;
            et.s.b bVar = concurrentHashMap.get(str);
            if (bVar == null) {
                bVar = new et.s.b(null, null, null, false, 15, null);
                et.s.b bVarPutIfAbsent = concurrentHashMap.putIfAbsent(str, bVar);
                if (bVarPutIfAbsent != null) {
                    bVar = bVarPutIfAbsent;
                }
            }
            et.s.b bVar2 = bVar;
            kotlin.jvm.internal.K.m(bVar2);
            synchronized (bVar2) {
                if (bVar2.d()) {
                    Vs.b.a.a("MHYPreRequestManager", "preRequest: already in progress for key=" + str);
                    return;
                }
                bVar2.f(true);
                Ky.N0 n0 = Ky.N0.a;
                Vs.b.a.a("MHYPreRequestManager", "preRequest: start key=" + str);
                i(str, mHYPreRequestInfo, str2, interfaceC0977a, new kotlin.jvm.functions.Function1() { // from class: et.q
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return et.s.q(str, function1, (java.lang.String) obj);
                    }
                }, new kotlin.jvm.functions.Function2() { // from class: et.r
                    public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                        return et.s.r(str, function2, ((java.lang.Long) obj).longValue(), (java.lang.String) obj2);
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00af A[Catch: Exception -> 0x0012, TryCatch #0 {Exception -> 0x0012, blocks: (B:3:0x0004, B:5:0x000d, B:10:0x0018, B:12:0x0022, B:14:0x002d, B:15:0x0035, B:17:0x003b, B:18:0x0051, B:22:0x005f, B:24:0x007a, B:30:0x00bf, B:26:0x0099, B:29:0x00b7, B:28:0x00af), top: B:34:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(java.lang.String str, java.util.Map<java.lang.String, ? extends java.lang.Object> map, java.util.Map<java.lang.String, java.lang.String> map2, com.mihoyo.reactlibrary.bean.RequestMethod requestMethod, kotlin.jvm.functions.Function1<? super java.lang.String, Ky.N0> function1, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.String, Ky.N0> function2) {
        Q10.E eB;
        try {
            gt.InterfaceC0979c interfaceC0979cD = et.C0843B.a.d();
            okhttp3.OkHttpClient okHttpClientA = interfaceC0979cD != null ? interfaceC0979cD.a() : null;
            if (okHttpClientA == null) {
                function2.invoke(-1L, "OkHttpClient not initialized");
                return;
            }
            Q10.E.a aVarC = new Q10.E.a().C(str);
            if (map2 != null) {
                for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : map2.entrySet()) {
                    aVarC.a(entry.getKey(), entry.getValue());
                }
            }
            int i = et.s.c.a[requestMethod.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    function2.invoke(-2L, "Unsupported request method: " + requestMethod);
                    return;
                }
                eB = aVarC.c(new Q10.d.a().d(0, java.util.concurrent.TimeUnit.SECONDS).a()).g().b();
            } else if (map != null) {
                Q10.F.a aVar = Q10.F.Companion;
                java.lang.String json = new com.google.gson.Gson().toJson(map);
                kotlin.jvm.internal.K.o(json, "toJson(...)");
                Q10.F fP = Q10.F.a.p(aVar, json, (Q10.z) null, 1, (java.lang.Object) null);
                if (fP == null) {
                    fP = Q10.F.a.p(Q10.F.Companion, "", (Q10.z) null, 1, (java.lang.Object) null);
                }
                eB = aVarC.r(fP).b();
            }
            Vs.b.a.a("MHYPreRequestManager", "sendRequestByNative: Starting request to " + str + ", method=" + requestMethod);
            okHttpClientA.newCall(eB).enqueue(new et.s.d(function2, function1));
        } catch (java.lang.Exception e) {
            Vs.b.a.b("MHYPreRequestManager", "sendRequestByNative: Request error - " + e.getMessage());
            function2.invoke(-1L, "Request error: " + e.getMessage());
        }
    }

    public final void t(@D60.l java.util.List<com.mihoyo.reactlibrary.bean.MHYDownLoadInfo> list) {
        kotlin.jvm.internal.K.p(list, "downloadInfo");
        for (com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfo : list) {
            if (mHYDownLoadInfo.getPreRequestInfo().isValid()) {
                b.put(mHYDownLoadInfo.getBundleName(), mHYDownLoadInfo.getPreRequestInfo());
            }
        }
    }

    public final void u(@D60.l java.lang.String str, @D60.l com.mihoyo.reactlibrary.bean.MHYPreRequestInfo mHYPreRequestInfo) {
        kotlin.jvm.internal.K.p(str, "componentName");
        kotlin.jvm.internal.K.p(mHYPreRequestInfo, "preRequestInfo");
        b.put(str, mHYPreRequestInfo);
    }
}
