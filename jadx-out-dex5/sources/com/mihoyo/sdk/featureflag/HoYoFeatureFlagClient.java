package com.mihoyo.sdk.featureflag;

@kotlin.jvm.internal.r0({"SMAP\nHoYoFeatureFlagClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HoYoFeatureFlagClient.kt\ncom/mihoyo/sdk/featureflag/HoYoFeatureFlagClient\n+ 2 Json.kt\nkotlinx/serialization/json/Json\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,617:1\n222#2:618\n222#2:619\n1617#3,9:620\n1869#3:629\n1870#3:631\n1626#3:632\n1563#3:633\n1634#3,3:634\n1252#3,4:639\n1563#3:643\n1634#3,2:644\n1563#3:646\n1634#3,3:647\n1636#3:651\n1208#3,2:652\n1236#3,4:654\n295#3,2:658\n1208#3,2:660\n1236#3,4:662\n1#4:630\n1#4:650\n465#5:637\n415#5:638\n*S KotlinDebug\n*F\n+ 1 HoYoFeatureFlagClient.kt\ncom/mihoyo/sdk/featureflag/HoYoFeatureFlagClient\n*L\n108#1:618\n157#1:619\n207#1:620,9\n207#1:629\n207#1:631\n207#1:632\n215#1:633\n215#1:634,3\n220#1:639,4\n256#1:643\n256#1:644,2\n259#1:646\n259#1:647,3\n256#1:651\n340#1:652,2\n340#1:654,4\n431#1:658,2\n440#1:660,2\n440#1:662,4\n207#1:630\n220#1:637\n220#1:638\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HoYoFeatureFlagClient {

    @D60.l
    public static final java.lang.String MISS_MARKER = "__FLAG_MISS__";

    @D60.m
    private static volatile com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient _instance;

    @D60.l
    private volatile Gt.e apiClient;

    @D60.l
    private final com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig config;

    @D60.l
    private final U00.j<java.lang.String> configUpdatedAtRef;

    @D60.l
    private final com.mihoyo.sdk.featureflag.HoYoEvaluationContext context;

    @D60.l
    private final Et.b evaluator;

    @D60.m
    private final Ct.a flagStore;

    @D60.l
    private final U00.j<java.util.Map<java.lang.String, com.mihoyo.sdk.featureflag.model.HoYoFlagConfig>> flagsRef;

    @D60.l
    private final x10.c json;

    @D60.l
    private final Dt.o overrideStore;

    @D60.l
    private final java.lang.Object stickyDetailLock;

    @D60.l
    private final java.util.HashMap<java.lang.String, com.mihoyo.sdk.featureflag.HoYoEvaluationDetail> stickyDetails;

    @D60.l
    public static final com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.a Companion = new com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.a(null);

    @D60.l
    private static final java.lang.Object initLock = new java.lang.Object();

    @kotlin.jvm.internal.r0({"SMAP\nHoYoFeatureFlagClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HoYoFeatureFlagClient.kt\ncom/mihoyo/sdk/featureflag/HoYoFeatureFlagClient$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,617:1\n1#2:618\n*E\n"})
    public static final class a {

        @Zy.f(c = "com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient$Companion", f = "HoYoFeatureFlagClient.kt", i = {}, l = {611}, m = "fetch", n = {}, s = {})
        /* renamed from: com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient$a$a, reason: collision with other inner class name */
        public static final class C0116a extends Zy.d {
            public /* synthetic */ java.lang.Object a;
            public int c;

            public C0116a(Wy.f<? super com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.a.C0116a> fVar) {
                super(fVar);
            }

            @D60.m
            public final java.lang.Object invokeSuspend(@D60.l java.lang.Object obj) {
                this.a = obj;
                this.c |= Integer.MIN_VALUE;
                return com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.a.this.d(this);
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient c(com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.a aVar, com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig hoYoFeatureFlagConfig, com.mihoyo.sdk.featureflag.HoYoEvaluationContext hoYoEvaluationContext, Ct.a aVar2, Dt.o oVar, int i, java.lang.Object obj) {
            if ((i & 4) != 0) {
                aVar2 = null;
            }
            if ((i & 8) != 0) {
                oVar = null;
            }
            return aVar.b(hoYoFeatureFlagConfig, hoYoEvaluationContext, aVar2, oVar);
        }

        public static /* synthetic */ com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient t(com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.a aVar, com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig hoYoFeatureFlagConfig, com.mihoyo.sdk.featureflag.HoYoEvaluationContext hoYoEvaluationContext, Ct.a aVar2, Dt.o oVar, int i, java.lang.Object obj) {
            if ((i & 4) != 0) {
                aVar2 = null;
            }
            if ((i & 8) != 0) {
                oVar = null;
            }
            return aVar.s(hoYoFeatureFlagConfig, hoYoEvaluationContext, aVar2, oVar);
        }

        @D60.l
        public final com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient a(@D60.l com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig hoYoFeatureFlagConfig, @D60.l com.mihoyo.sdk.featureflag.HoYoEvaluationContext hoYoEvaluationContext) {
            kotlin.jvm.internal.K.p(hoYoFeatureFlagConfig, "config");
            kotlin.jvm.internal.K.p(hoYoEvaluationContext, "context");
            return c(this, hoYoFeatureFlagConfig, hoYoEvaluationContext, null, null, 12, null);
        }

        @D60.l
        public final com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient b(@D60.l com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig hoYoFeatureFlagConfig, @D60.l com.mihoyo.sdk.featureflag.HoYoEvaluationContext hoYoEvaluationContext, @D60.m Ct.a aVar, @D60.m Dt.o oVar) {
            kotlin.jvm.internal.K.p(hoYoFeatureFlagConfig, "config");
            kotlin.jvm.internal.K.p(hoYoEvaluationContext, "context");
            if (!hoYoFeatureFlagConfig.getDebugEnabled()) {
                oVar = new Dt.q();
            } else if (oVar == null) {
                oVar = Dt.p.a();
            }
            Dt.o oVar2 = oVar;
            Gt.e eVar = new Gt.e(hoYoFeatureFlagConfig);
            Et.b bVar = new Et.b();
            if (aVar == null) {
                aVar = Ct.b.c();
            }
            return new com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient(hoYoFeatureFlagConfig, eVar, bVar, oVar2, aVar, hoYoEvaluationContext);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @D60.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final java.lang.Object d(@D60.l Wy.f<? super com.mihoyo.sdk.featureflag.HoYoFetchResult> fVar) {
            com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.a.C0116a c0116a;
            if (fVar instanceof com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.a.C0116a) {
                c0116a = (com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.a.C0116a) fVar;
                int i = c0116a.c;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0116a.c = i - Integer.MIN_VALUE;
                } else {
                    c0116a = new com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.a.C0116a(fVar);
                }
            }
            java.lang.Object objFetch = c0116a.a;
            java.lang.Object objL = Yy.d.l();
            int i2 = c0116a.c;
            if (i2 == 0) {
                Ky.f0.n(objFetch);
                com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClient = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance;
                if (hoYoFeatureFlagClient != null) {
                    c0116a.c = 1;
                    objFetch = hoYoFeatureFlagClient.fetch(c0116a);
                    if (objFetch == objL) {
                        return objL;
                    }
                }
                return new com.mihoyo.sdk.featureflag.HoYoFetchResult.Error(new java.lang.IllegalStateException("HoYoFeatureFlagClient 尚未初始化，请先调用 initialize()"));
            }
            if (i2 != 1) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ky.f0.n(objFetch);
            com.mihoyo.sdk.featureflag.HoYoFetchResult hoYoFetchResult = (com.mihoyo.sdk.featureflag.HoYoFetchResult) objFetch;
            if (hoYoFetchResult != null) {
                return hoYoFetchResult;
            }
            return new com.mihoyo.sdk.featureflag.HoYoFetchResult.Error(new java.lang.IllegalStateException("HoYoFeatureFlagClient 尚未初始化，请先调用 initialize()"));
        }

        @D60.l
        public final java.util.List<java.lang.String> e() {
            java.util.List<java.lang.String> assignedAbValues;
            com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClient = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance;
            return (hoYoFeatureFlagClient == null || (assignedAbValues = hoYoFeatureFlagClient.getAssignedAbValues()) == null) ? Ny.H.H() : assignedAbValues;
        }

        @D60.l
        public final java.util.Map<java.lang.String, Bt.b> f() {
            java.util.Map<java.lang.String, Bt.b> assignedGroupAssignments;
            com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClient = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance;
            return (hoYoFeatureFlagClient == null || (assignedGroupAssignments = hoYoFeatureFlagClient.getAssignedGroupAssignments()) == null) ? Ny.o0.z() : assignedGroupAssignments;
        }

        public final boolean g(@D60.l java.lang.String str, boolean z) {
            kotlin.jvm.internal.K.p(str, "key");
            com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClient = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance;
            return hoYoFeatureFlagClient != null ? hoYoFeatureFlagClient.getBoolean(str, z) : z;
        }

        public final double h(@D60.l java.lang.String str, double d) {
            kotlin.jvm.internal.K.p(str, "key");
            com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClient = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance;
            return hoYoFeatureFlagClient != null ? hoYoFeatureFlagClient.getDouble(str, d) : d;
        }

        public final int i(@D60.l java.lang.String str, int i) {
            kotlin.jvm.internal.K.p(str, "key");
            com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClient = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance;
            return hoYoFeatureFlagClient != null ? hoYoFeatureFlagClient.getInt(str, i) : i;
        }

        @D60.m
        public final x10.I j(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "key");
            com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClient = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance;
            if (hoYoFeatureFlagClient != null) {
                return hoYoFeatureFlagClient.getJson(str);
            }
            return null;
        }

        @D60.l
        public final com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient k() {
            com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClient = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance;
            if (hoYoFeatureFlagClient != null) {
                return hoYoFeatureFlagClient;
            }
            throw new java.lang.IllegalStateException("HoYoFeatureFlagClient 尚未初始化，请先在 App 启动时调用 HoYoFeatureFlagClient.initialize()");
        }

        public final boolean l(@D60.l java.lang.String str, boolean z) {
            kotlin.jvm.internal.K.p(str, "key");
            com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClient = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance;
            return hoYoFeatureFlagClient != null ? hoYoFeatureFlagClient.getStickyBoolean(str, z) : z;
        }

        public final double m(@D60.l java.lang.String str, double d) {
            kotlin.jvm.internal.K.p(str, "key");
            com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClient = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance;
            return hoYoFeatureFlagClient != null ? hoYoFeatureFlagClient.getStickyDouble(str, d) : d;
        }

        public final int n(@D60.l java.lang.String str, int i) {
            kotlin.jvm.internal.K.p(str, "key");
            com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClient = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance;
            return hoYoFeatureFlagClient != null ? hoYoFeatureFlagClient.getStickyInt(str, i) : i;
        }

        @D60.m
        public final x10.I o(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "key");
            com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClient = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance;
            if (hoYoFeatureFlagClient != null) {
                return hoYoFeatureFlagClient.getStickyJson(str);
            }
            return null;
        }

        @D60.l
        public final java.lang.String p(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
            java.lang.String stickyString;
            kotlin.jvm.internal.K.p(str, "key");
            kotlin.jvm.internal.K.p(str2, "defaultValue");
            com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClient = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance;
            return (hoYoFeatureFlagClient == null || (stickyString = hoYoFeatureFlagClient.getStickyString(str, str2)) == null) ? str2 : stickyString;
        }

        @D60.l
        public final java.lang.String q(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
            java.lang.String string;
            kotlin.jvm.internal.K.p(str, "key");
            kotlin.jvm.internal.K.p(str2, "defaultValue");
            com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClient = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance;
            return (hoYoFeatureFlagClient == null || (string = hoYoFeatureFlagClient.getString(str, str2)) == null) ? str2 : string;
        }

        @D60.l
        public final com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient r(@D60.l com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig hoYoFeatureFlagConfig, @D60.l com.mihoyo.sdk.featureflag.HoYoEvaluationContext hoYoEvaluationContext) {
            com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClientA;
            kotlin.jvm.internal.K.p(hoYoFeatureFlagConfig, "config");
            kotlin.jvm.internal.K.p(hoYoEvaluationContext, "context");
            com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClient = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance;
            if (hoYoFeatureFlagClient != null) {
                return hoYoFeatureFlagClient;
            }
            synchronized (com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.initLock) {
                hoYoFeatureFlagClientA = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance;
                if (hoYoFeatureFlagClientA == null) {
                    hoYoFeatureFlagClientA = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.Companion.a(hoYoFeatureFlagConfig, hoYoEvaluationContext);
                    com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance = hoYoFeatureFlagClientA;
                }
            }
            return hoYoFeatureFlagClientA;
        }

        @D60.l
        public final com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient s(@D60.l com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig hoYoFeatureFlagConfig, @D60.l com.mihoyo.sdk.featureflag.HoYoEvaluationContext hoYoEvaluationContext, @D60.m Ct.a aVar, @D60.m Dt.o oVar) {
            com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClientB;
            kotlin.jvm.internal.K.p(hoYoFeatureFlagConfig, "config");
            kotlin.jvm.internal.K.p(hoYoEvaluationContext, "context");
            com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClient = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance;
            if (hoYoFeatureFlagClient != null) {
                return hoYoFeatureFlagClient;
            }
            synchronized (com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.initLock) {
                hoYoFeatureFlagClientB = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance;
                if (hoYoFeatureFlagClientB == null) {
                    hoYoFeatureFlagClientB = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.Companion.b(hoYoFeatureFlagConfig, hoYoEvaluationContext, aVar, oVar);
                    com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance = hoYoFeatureFlagClientB;
                }
            }
            return hoYoFeatureFlagClientB;
        }

        public final boolean u() {
            return com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance != null;
        }

        public final void v() {
            synchronized (com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.initLock) {
                com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.a aVar = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.Companion;
                com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance = null;
                Ky.N0 n0 = Ky.N0.a;
            }
        }

        public final void w(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "newUrl");
            com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClient = com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient._instance;
            if (hoYoFeatureFlagClient != null) {
                hoYoFeatureFlagClient.updateBaseUrl(str);
            }
        }

        public a() {
        }
    }

    @Zy.f(c = "com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient", f = "HoYoFeatureFlagClient.kt", i = {0}, l = {329}, m = "fetch", n = {"this"}, s = {"L$0"})
    public static final class b extends Zy.d {
        public java.lang.Object a;
        public /* synthetic */ java.lang.Object b;
        public int d;

        public b(Wy.f<? super com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.b> fVar) {
            super(fVar);
        }

        @D60.m
        public final java.lang.Object invokeSuspend(@D60.l java.lang.Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.this.fetch(this);
        }
    }

    public HoYoFeatureFlagClient(@D60.l com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig hoYoFeatureFlagConfig, @D60.l Gt.e eVar, @D60.l Et.b bVar, @D60.l Dt.o oVar, @D60.m Ct.a aVar, @D60.l com.mihoyo.sdk.featureflag.HoYoEvaluationContext hoYoEvaluationContext) {
        kotlin.jvm.internal.K.p(hoYoFeatureFlagConfig, "config");
        kotlin.jvm.internal.K.p(eVar, "apiClient");
        kotlin.jvm.internal.K.p(bVar, "evaluator");
        kotlin.jvm.internal.K.p(oVar, "overrideStore");
        kotlin.jvm.internal.K.p(hoYoEvaluationContext, "context");
        this.config = hoYoFeatureFlagConfig;
        this.apiClient = eVar;
        this.evaluator = bVar;
        this.overrideStore = oVar;
        this.flagStore = aVar;
        this.context = hoYoEvaluationContext;
        this.flagsRef = U00.d.g(Ny.o0.z());
        this.configUpdatedAtRef = U00.d.g((java.lang.Object) null);
        this.stickyDetailLock = new java.lang.Object();
        this.stickyDetails = new java.util.HashMap<>();
        this.json = x10.A.b((x10.c) null, new kotlin.jvm.functions.Function1() { // from class: Bt.a
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.json$lambda$0((x10.g) obj);
            }
        }, 1, (java.lang.Object) null);
        loadFromCache();
    }

    private final com.mihoyo.sdk.featureflag.HoYoEvaluationDetail evaluateDetail(java.lang.String str) {
        com.mihoyo.sdk.featureflag.model.HoYoFlagConfig hoYoFlagConfig = getCurrentFlags().get(str);
        return hoYoFlagConfig == null ? new com.mihoyo.sdk.featureflag.HoYoEvaluationDetail(str, null, -1, "", com.mihoyo.sdk.featureflag.HoYoMatchReason.FLAG_NOT_FOUND, 0, null, null, null, null, 960, null) : this.evaluator.e(hoYoFlagConfig, this.context);
    }

    private final java.util.Map<java.lang.String, com.mihoyo.sdk.featureflag.model.HoYoFlagConfig> getCurrentFlags() {
        return (java.util.Map) this.flagsRef.d();
    }

    private final com.mihoyo.sdk.featureflag.HoYoEvaluationDetail getLockedDetail(java.lang.String str) {
        com.mihoyo.sdk.featureflag.HoYoEvaluationDetail hoYoEvaluationDetail;
        synchronized (this.stickyDetailLock) {
            hoYoEvaluationDetail = this.stickyDetails.get(str);
        }
        return hoYoEvaluationDetail;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ky.N0 json$lambda$0(x10.g gVar) {
        kotlin.jvm.internal.K.p(gVar, "$this$Json");
        gVar.J(true);
        gVar.K(true);
        gVar.F(true);
        return Ky.N0.a;
    }

    private final void loadFromCache() {
        java.lang.String strB;
        try {
            Ct.a aVar = this.flagStore;
            if (aVar != null && (strB = aVar.b()) != null) {
                com.mihoyo.sdk.featureflag.model.HoYoFlagData hoYoFlagData = (com.mihoyo.sdk.featureflag.model.HoYoFlagData) this.json.c(com.mihoyo.sdk.featureflag.model.HoYoFlagData.Companion.serializer(), strB);
                java.util.List<com.mihoyo.sdk.featureflag.model.HoYoFlagConfig> flags = hoYoFlagData.getFlags();
                java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(uz.u.u(Ny.n0.j(Ny.I.b0(flags, 10)), 16));
                for (java.lang.Object obj : flags) {
                    linkedHashMap.put(((com.mihoyo.sdk.featureflag.model.HoYoFlagConfig) obj).getKey(), obj);
                }
                setCurrentFlags(linkedHashMap);
                this.configUpdatedAtRef.g(hoYoFlagData.getUpdatedAt());
            }
        } catch (java.lang.Exception unused) {
        }
    }

    private final java.lang.String primaryServerValue(com.mihoyo.sdk.featureflag.model.HoYoFlagConfig hoYoFlagConfig) {
        java.lang.Object next;
        java.lang.String strR;
        if (!hoYoFlagConfig.isGroupedProtocol()) {
            return hoYoFlagConfig.getValue();
        }
        java.util.Iterator<T> it = hoYoFlagConfig.getGroups().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((com.mihoyo.sdk.featureflag.model.HoYoFlagGroup) next).n() == 1) {
                break;
            }
        }
        com.mihoyo.sdk.featureflag.model.HoYoFlagGroup hoYoFlagGroup = (com.mihoyo.sdk.featureflag.model.HoYoFlagGroup) next;
        if (hoYoFlagGroup != null && (strR = hoYoFlagGroup.r()) != null) {
            return strR;
        }
        com.mihoyo.sdk.featureflag.model.HoYoFlagGroup hoYoFlagGroup2 = (com.mihoyo.sdk.featureflag.model.HoYoFlagGroup) Ny.S.J2(hoYoFlagConfig.getGroups());
        return hoYoFlagGroup2 != null ? hoYoFlagGroup2.r() : hoYoFlagConfig.getValue();
    }

    private final com.mihoyo.sdk.featureflag.HoYoEvaluationDetail resolveStickyDetail(java.lang.String str) {
        com.mihoyo.sdk.featureflag.HoYoEvaluationDetail hoYoEvaluationDetail;
        com.mihoyo.sdk.featureflag.HoYoEvaluationDetail lockedDetail = getLockedDetail(str);
        if (lockedDetail != null) {
            return lockedDetail;
        }
        com.mihoyo.sdk.featureflag.HoYoEvaluationDetail hoYoEvaluationDetailEvaluateDetail = evaluateDetail(str);
        synchronized (this.stickyDetailLock) {
            try {
                if (!this.stickyDetails.containsKey(str)) {
                    this.stickyDetails.put(str, hoYoEvaluationDetailEvaluateDetail);
                }
                com.mihoyo.sdk.featureflag.HoYoEvaluationDetail hoYoEvaluationDetail2 = this.stickyDetails.get(str);
                kotlin.jvm.internal.K.m(hoYoEvaluationDetail2);
                hoYoEvaluationDetail = hoYoEvaluationDetail2;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return hoYoEvaluationDetail;
    }

    private final java.lang.String resolveStickyValue(java.lang.String str) {
        java.lang.String str2;
        if (!this.config.getDebugEnabled() || (str2 = this.overrideStore.get(str)) == null) {
            return resolveStickyDetail(str).getValue();
        }
        if (kotlin.jvm.internal.K.g(str2, "__FLAG_MISS__")) {
            return null;
        }
        return str2;
    }

    private final java.lang.String resolveValueWithOverride(java.lang.String str) {
        java.lang.String str2;
        if (!this.config.getDebugEnabled() || (str2 = this.overrideStore.get(str)) == null) {
            return resolveValue$hoyo_featureflag_release(str);
        }
        if (kotlin.jvm.internal.K.g(str2, "__FLAG_MISS__")) {
            return null;
        }
        return str2;
    }

    private final void setCurrentFlags(java.util.Map<java.lang.String, com.mihoyo.sdk.featureflag.model.HoYoFlagConfig> map) {
        this.flagsRef.g(map);
    }

    private final Ky.V<java.lang.String, Bt.b> toAssignmentPair(com.mihoyo.sdk.featureflag.HoYoEvaluationDetail hoYoEvaluationDetail, java.lang.String str) {
        java.lang.String flagId = hoYoEvaluationDetail.getFlagId();
        java.lang.String groupKey = hoYoEvaluationDetail.getGroupKey();
        java.lang.Integer groupIndex = hoYoEvaluationDetail.getGroupIndex();
        java.lang.String abValue = hoYoEvaluationDetail.getAbValue();
        if (flagId == null || groupKey == null || groupIndex == null || abValue == null) {
            return null;
        }
        return Ky.r0.a(str, new Bt.b(str, flagId, groupKey, groupIndex.intValue(), abValue));
    }

    public final void clearAllOverrides() {
        this.overrideStore.clearAll();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @D60.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object fetch(@D60.l Wy.f<? super com.mihoyo.sdk.featureflag.HoYoFetchResult> fVar) {
        com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.b bVar;
        com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient hoYoFeatureFlagClient;
        if (fVar instanceof com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.b) {
            bVar = (com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.b) fVar;
            int i = bVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.d = i - Integer.MIN_VALUE;
            } else {
                bVar = new com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.b(fVar);
            }
        }
        java.lang.Object objI = bVar.b;
        java.lang.Object objL = Yy.d.l();
        int i2 = bVar.d;
        try {
            if (i2 == 0) {
                Ky.f0.n(objI);
                Gt.e eVar = this.apiClient;
                bVar.a = this;
                bVar.d = 1;
                objI = eVar.i(bVar);
                if (objI == objL) {
                    return objL;
                }
                hoYoFeatureFlagClient = this;
            } else {
                if (i2 != 1) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hoYoFeatureFlagClient = (com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient) bVar.a;
                Ky.f0.n(objI);
            }
            hoYoFeatureFlagClient.updateFlags$hoyo_featureflag_release((com.mihoyo.sdk.featureflag.model.HoYoFlagData) objI);
            return com.mihoyo.sdk.featureflag.HoYoFetchResult.Success.INSTANCE;
        } catch (java.lang.Exception e) {
            return new com.mihoyo.sdk.featureflag.HoYoFetchResult.Error(e);
        }
    }

    @D60.l
    public final java.util.Map<java.lang.String, com.mihoyo.sdk.featureflag.HoYoFlagValue> getAllFlags() {
        java.lang.String value;
        java.util.Map<java.lang.String, com.mihoyo.sdk.featureflag.model.HoYoFlagConfig> currentFlags = getCurrentFlags();
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(Ny.n0.j(currentFlags.size()));
        java.util.Iterator<T> it = currentFlags.entrySet().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry entry = (java.util.Map.Entry) it.next();
            java.lang.Object key = entry.getKey();
            com.mihoyo.sdk.featureflag.model.HoYoFlagConfig hoYoFlagConfig = (com.mihoyo.sdk.featureflag.model.HoYoFlagConfig) entry.getValue();
            if (hoYoFlagConfig.isFullLaunch()) {
                value = hoYoFlagConfig.getValue();
            } else {
                value = this.evaluator.e(hoYoFlagConfig, this.context).getValue();
                if (value == null) {
                    value = "";
                }
            }
            linkedHashMap.put(key, new com.mihoyo.sdk.featureflag.HoYoFlagValue(value, hoYoFlagConfig.getType(), com.mihoyo.sdk.featureflag.HoYoFlagSource.EVALUATED));
        }
        return linkedHashMap;
    }

    @D60.l
    public final java.util.List<java.lang.String> getAssignedAbValues() {
        java.util.Collection<Bt.b> collectionValues = getAssignedGroupAssignments().values();
        java.util.ArrayList arrayList = new java.util.ArrayList(Ny.I.b0(collectionValues, 10));
        java.util.Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(((Bt.b) it.next()).h());
        }
        return arrayList;
    }

    @D60.l
    public final java.util.Map<java.lang.String, Bt.b> getAssignedGroupAssignments() {
        java.util.List<java.lang.String> listT5 = Ny.S.t5(getCurrentFlags().keySet());
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.String str : listT5) {
            Ky.V<java.lang.String, Bt.b> assignmentPair = toAssignmentPair(evaluateDetail(str), str);
            if (assignmentPair != null) {
                arrayList.add(assignmentPair);
            }
        }
        return Ny.o0.D0(arrayList);
    }

    public final boolean getBoolean(@D60.l java.lang.String str, boolean z) {
        java.lang.Boolean boolA6;
        kotlin.jvm.internal.K.p(str, "key");
        try {
            java.lang.String strResolveValueWithOverride = resolveValueWithOverride(str);
            return (strResolveValueWithOverride == null || (boolA6 = JA.P.a6(strResolveValueWithOverride)) == null) ? z : boolA6.booleanValue();
        } catch (java.lang.Exception unused) {
            return z;
        }
    }

    public final int getBucket(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "key");
        com.mihoyo.sdk.featureflag.model.HoYoFlagConfig hoYoFlagConfig = getCurrentFlags().get(str);
        if (hoYoFlagConfig == null || hoYoFlagConfig.isFullLaunch()) {
            return -1;
        }
        return this.evaluator.b(this.context.resolveBucketKey$hoyo_featureflag_release(), hoYoFlagConfig.getKey());
    }

    @D60.m
    public final java.lang.String getConfigUpdatedAt() {
        return (java.lang.String) this.configUpdatedAtRef.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a7  */
    @D60.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.util.List<com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo> getDebugInfoList() {
        boolean z;
        if (!this.config.getDebugEnabled()) {
            return Ny.H.H();
        }
        java.util.Collection<com.mihoyo.sdk.featureflag.model.HoYoFlagConfig> collectionValues = getCurrentFlags().values();
        java.util.ArrayList arrayList = new java.util.ArrayList(Ny.I.b0(collectionValues, 10));
        for (com.mihoyo.sdk.featureflag.model.HoYoFlagConfig hoYoFlagConfig : collectionValues) {
            java.lang.String str = this.overrideStore.get(hoYoFlagConfig.getKey());
            com.mihoyo.sdk.featureflag.HoYoEvaluationDetail hoYoEvaluationDetailE = this.evaluator.e(hoYoFlagConfig, this.context);
            java.util.List<com.mihoyo.sdk.featureflag.model.HoYoFlagGroup> groups = hoYoFlagConfig.getGroups();
            java.util.ArrayList arrayList2 = new java.util.ArrayList(Ny.I.b0(groups, 10));
            for (com.mihoyo.sdk.featureflag.model.HoYoFlagGroup hoYoFlagGroup : groups) {
                java.lang.String strP = hoYoFlagGroup.p();
                int iN = hoYoFlagGroup.n();
                java.lang.String strR = hoYoFlagGroup.r();
                int iQ = hoYoFlagGroup.q();
                java.util.List<java.util.List<java.lang.Integer>> listM = hoYoFlagGroup.m();
                int size = hoYoFlagGroup.s().size();
                if (kotlin.jvm.internal.K.g(hoYoEvaluationDetailE.getGroupKey(), hoYoFlagGroup.p())) {
                    java.lang.Integer groupIndex = hoYoEvaluationDetailE.getGroupIndex();
                    z = groupIndex != null && groupIndex.intValue() == hoYoFlagGroup.n();
                }
                arrayList2.add(new Dt.n(strP, iN, strR, iQ, listM, size, z));
            }
            java.lang.String value = hoYoEvaluationDetailE.getValue();
            if (value == null) {
                value = primaryServerValue(hoYoFlagConfig);
            }
            java.lang.String str2 = value;
            boolean z2 = str != null;
            java.lang.String value2 = z2 ? kotlin.jvm.internal.K.g(str, "__FLAG_MISS__") ? null : str : hoYoEvaluationDetailE.getValue();
            java.util.List<com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult> listC = !hoYoFlagConfig.getConditions().isEmpty() ? Et.a.a.c(hoYoFlagConfig.getConditions(), this.context) : Ny.H.H();
            java.lang.String key = hoYoFlagConfig.getKey();
            java.lang.String flagId = hoYoFlagConfig.getFlagId();
            if (flagId.length() == 0) {
                flagId = null;
            }
            arrayList.add(new com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo(key, flagId, hoYoFlagConfig.getType(), hoYoFlagConfig.getStatus(), value2, value2 != null, z2 ? com.mihoyo.sdk.featureflag.HoYoMatchReason.MANUAL_OVERRIDE : hoYoEvaluationDetailE.getMatchReason(), str2, hoYoEvaluationDetailE.getPercentage(), hoYoEvaluationDetailE.getBucket(), hoYoEvaluationDetailE.getGroupKey(), hoYoEvaluationDetailE.getGroupIndex(), hoYoEvaluationDetailE.getAbValue(), arrayList2, z2, str, listC));
        }
        return arrayList;
    }

    public final double getDouble(@D60.l java.lang.String str, double d) {
        java.lang.Double dZ0;
        kotlin.jvm.internal.K.p(str, "key");
        try {
            java.lang.String strResolveValueWithOverride = resolveValueWithOverride(str);
            return (strResolveValueWithOverride == null || (dZ0 = JA.I.Z0(strResolveValueWithOverride)) == null) ? d : dZ0.doubleValue();
        } catch (java.lang.Exception unused) {
            return d;
        }
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.HoYoEvaluationDetail getEvaluationDetail(@D60.l java.lang.String str) {
        java.lang.String str2;
        kotlin.jvm.internal.K.p(str, "key");
        com.mihoyo.sdk.featureflag.HoYoEvaluationDetail lockedDetail = getLockedDetail(str);
        if (lockedDetail == null) {
            com.mihoyo.sdk.featureflag.model.HoYoFlagConfig hoYoFlagConfig = getCurrentFlags().get(str);
            if (hoYoFlagConfig == null) {
                return new com.mihoyo.sdk.featureflag.HoYoEvaluationDetail(str, null, -1, "", com.mihoyo.sdk.featureflag.HoYoMatchReason.FLAG_NOT_FOUND, 0, null, null, null, null, 960, null);
            }
            lockedDetail = this.evaluator.e(hoYoFlagConfig, this.context);
        }
        com.mihoyo.sdk.featureflag.HoYoEvaluationDetail hoYoEvaluationDetail = lockedDetail;
        if (!this.config.getDebugEnabled() || (str2 = this.overrideStore.get(str)) == null) {
            return hoYoEvaluationDetail;
        }
        if (kotlin.jvm.internal.K.g(str2, "__FLAG_MISS__")) {
            str2 = null;
        }
        return hoYoEvaluationDetail.copy((n30.C1175b.f & 1) != 0 ? hoYoEvaluationDetail.key : null, (n30.C1175b.f & 2) != 0 ? hoYoEvaluationDetail.value : str2, (n30.C1175b.f & 4) != 0 ? hoYoEvaluationDetail.bucket : 0, (n30.C1175b.f & 8) != 0 ? hoYoEvaluationDetail.bucketKey : null, (n30.C1175b.f & 16) != 0 ? hoYoEvaluationDetail.matchReason : com.mihoyo.sdk.featureflag.HoYoMatchReason.MANUAL_OVERRIDE, (n30.C1175b.f & 32) != 0 ? hoYoEvaluationDetail.percentage : 0, (n30.C1175b.f & 64) != 0 ? hoYoEvaluationDetail.flagId : null, (n30.C1175b.f & 128) != 0 ? hoYoEvaluationDetail.groupKey : null, (n30.C1175b.f & 256) != 0 ? hoYoEvaluationDetail.groupIndex : null, (n30.C1175b.f & 512) != 0 ? hoYoEvaluationDetail.abValue : null);
    }

    public final int getInt(@D60.l java.lang.String str, int i) {
        java.lang.Integer numP1;
        kotlin.jvm.internal.K.p(str, "key");
        try {
            java.lang.String strResolveValueWithOverride = resolveValueWithOverride(str);
            return (strResolveValueWithOverride == null || (numP1 = JA.J.p1(strResolveValueWithOverride)) == null) ? i : numP1.intValue();
        } catch (java.lang.Exception unused) {
            return i;
        }
    }

    @D60.m
    public final x10.I getJson(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "key");
        try {
            java.lang.String strResolveValueWithOverride = resolveValueWithOverride(str);
            if (strResolveValueWithOverride == null) {
                return null;
            }
            x10.c.a aVar = x10.c.d;
            aVar.a();
            return (x10.I) aVar.c(x10.I.Companion.serializer(), strResolveValueWithOverride);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    public final boolean getStickyBoolean(@D60.l java.lang.String str, boolean z) {
        java.lang.Boolean boolA6;
        kotlin.jvm.internal.K.p(str, "key");
        try {
            java.lang.String strResolveStickyValue = resolveStickyValue(str);
            return (strResolveStickyValue == null || (boolA6 = JA.P.a6(strResolveStickyValue)) == null) ? z : boolA6.booleanValue();
        } catch (java.lang.Exception unused) {
            return z;
        }
    }

    public final double getStickyDouble(@D60.l java.lang.String str, double d) {
        java.lang.Double dZ0;
        kotlin.jvm.internal.K.p(str, "key");
        try {
            java.lang.String strResolveStickyValue = resolveStickyValue(str);
            return (strResolveStickyValue == null || (dZ0 = JA.I.Z0(strResolveStickyValue)) == null) ? d : dZ0.doubleValue();
        } catch (java.lang.Exception unused) {
            return d;
        }
    }

    public final int getStickyInt(@D60.l java.lang.String str, int i) {
        java.lang.Integer numP1;
        kotlin.jvm.internal.K.p(str, "key");
        try {
            java.lang.String strResolveStickyValue = resolveStickyValue(str);
            return (strResolveStickyValue == null || (numP1 = JA.J.p1(strResolveStickyValue)) == null) ? i : numP1.intValue();
        } catch (java.lang.Exception unused) {
            return i;
        }
    }

    @D60.m
    public final x10.I getStickyJson(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "key");
        try {
            java.lang.String strResolveStickyValue = resolveStickyValue(str);
            if (strResolveStickyValue == null) {
                return null;
            }
            x10.c.a aVar = x10.c.d;
            aVar.a();
            return (x10.I) aVar.c(x10.I.Companion.serializer(), strResolveStickyValue);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    @D60.l
    public final java.lang.String getStickyString(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(str2, "defaultValue");
        try {
            java.lang.String strResolveStickyValue = resolveStickyValue(str);
            return strResolveStickyValue == null ? str2 : strResolveStickyValue;
        } catch (java.lang.Exception unused) {
            return str2;
        }
    }

    @D60.l
    public final java.lang.String getString(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(str2, "defaultValue");
        try {
            java.lang.String strResolveValueWithOverride = resolveValueWithOverride(str);
            return strResolveValueWithOverride == null ? str2 : strResolveValueWithOverride;
        } catch (java.lang.Exception unused) {
            return str2;
        }
    }

    public final boolean hasOverride(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "key");
        return this.overrideStore.get(str) != null;
    }

    public final void removeOverride(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "key");
        this.overrideStore.remove(str);
    }

    @D60.m
    public final java.lang.String resolveValue$hoyo_featureflag_release(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "key");
        com.mihoyo.sdk.featureflag.model.HoYoFlagConfig hoYoFlagConfig = getCurrentFlags().get(str);
        if (hoYoFlagConfig == null) {
            return null;
        }
        return hoYoFlagConfig.isFullLaunch() ? hoYoFlagConfig.getValue() : this.evaluator.c(hoYoFlagConfig, this.context);
    }

    public final void setOverride(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(str2, "value");
        this.overrideStore.a(str, str2);
    }

    public final void updateBaseUrl(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "newUrl");
        if (kotlin.jvm.internal.K.g(str, this.config.getBaseUrl())) {
            return;
        }
        com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig hoYoFeatureFlagConfigCopy$default = com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig.copy$default(this.config, str, 0L, false, 6, null);
        Gt.e eVar = this.apiClient;
        this.apiClient = new Gt.e(hoYoFeatureFlagConfigCopy$default);
        try {
            eVar.h();
        } catch (java.lang.Exception unused) {
        }
    }

    public final void updateFlags$hoyo_featureflag_release(@D60.l com.mihoyo.sdk.featureflag.model.HoYoFlagData hoYoFlagData) {
        kotlin.jvm.internal.K.p(hoYoFlagData, "data");
        java.util.List<com.mihoyo.sdk.featureflag.model.HoYoFlagConfig> flags = hoYoFlagData.getFlags();
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(uz.u.u(Ny.n0.j(Ny.I.b0(flags, 10)), 16));
        for (java.lang.Object obj : flags) {
            linkedHashMap.put(((com.mihoyo.sdk.featureflag.model.HoYoFlagConfig) obj).getKey(), obj);
        }
        setCurrentFlags(linkedHashMap);
        this.configUpdatedAtRef.g(hoYoFlagData.getUpdatedAt());
        try {
            java.lang.String strE = this.json.e(com.mihoyo.sdk.featureflag.model.HoYoFlagData.Companion.serializer(), hoYoFlagData);
            Ct.a aVar = this.flagStore;
            if (aVar != null) {
                aVar.a(strE);
            }
        } catch (java.lang.Exception unused) {
        }
    }
}
