package dt;

@kotlin.jvm.internal.r0({"SMAP\nMHYReactBundleDownLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MHYReactBundleDownLoader.kt\ncom/mihoyo/reactlibrary/http/MHYReactBundleDownLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,606:1\n1#2:607\n1#2:610\n72#3,2:608\n13409#4,2:611\n*S KotlinDebug\n*F\n+ 1 MHYReactBundleDownLoader.kt\ncom/mihoyo/reactlibrary/http/MHYReactBundleDownLoader\n*L\n400#1:610\n400#1:608,2\n551#1:611,2\n*E\n"})
/* renamed from: dt.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0742c {

    @D60.m
    public static W00.T c;

    @D60.m
    public static Y00.p<dt.C0742c.a> d;
    public static volatile boolean e;

    @D60.l
    public static final dt.C0742c a = new dt.C0742c();

    @D60.l
    public static final kotlin.Lazy b = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: dt.a
        public final java.lang.Object invoke() {
            return dt.C0742c.t();
        }
    });

    @D60.l
    public static final java.util.concurrent.CopyOnWriteArrayList<dt.C0742c.b> f = new java.util.concurrent.CopyOnWriteArrayList<>();

    @D60.l
    public static final java.util.concurrent.ConcurrentHashMap<java.lang.String, W00.Q0> g = new java.util.concurrent.ConcurrentHashMap<>();

    @D60.l
    public static final java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> h = new java.util.concurrent.ConcurrentHashMap<>();

    /* renamed from: dt.c$a */
    public static final class a {

        @D60.l
        public final android.content.Context a;

        @D60.l
        public final com.mihoyo.reactlibrary.bean.MHYDownLoadInfo b;

        public a(@D60.l android.content.Context context, @D60.l com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfo) {
            kotlin.jvm.internal.K.p(context, "context");
            kotlin.jvm.internal.K.p(mHYDownLoadInfo, "downLoadInfo");
            this.a = context;
            this.b = mHYDownLoadInfo;
        }

        public static /* synthetic */ dt.C0742c.a d(dt.C0742c.a aVar, android.content.Context context, com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfo, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                context = aVar.a;
            }
            if ((i & 2) != 0) {
                mHYDownLoadInfo = aVar.b;
            }
            return aVar.c(context, mHYDownLoadInfo);
        }

        @D60.l
        public final android.content.Context a() {
            return this.a;
        }

        @D60.l
        public final com.mihoyo.reactlibrary.bean.MHYDownLoadInfo b() {
            return this.b;
        }

        @D60.l
        public final dt.C0742c.a c(@D60.l android.content.Context context, @D60.l com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfo) {
            kotlin.jvm.internal.K.p(context, "context");
            kotlin.jvm.internal.K.p(mHYDownLoadInfo, "downLoadInfo");
            return new dt.C0742c.a(context, mHYDownLoadInfo);
        }

        @D60.l
        public final android.content.Context e() {
            return this.a;
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof dt.C0742c.a)) {
                return false;
            }
            dt.C0742c.a aVar = (dt.C0742c.a) obj;
            return kotlin.jvm.internal.K.g(this.a, aVar.a) && kotlin.jvm.internal.K.g(this.b, aVar.b);
        }

        @D60.l
        public final com.mihoyo.reactlibrary.bean.MHYDownLoadInfo f() {
            return this.b;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        @D60.l
        public java.lang.String toString() {
            return "DownloadTask(context=" + this.a + ", downLoadInfo=" + this.b + ")";
        }
    }

    /* renamed from: dt.c$b */
    public interface b {

        /* renamed from: dt.c$b$a */
        public static final class a {
            public static /* synthetic */ void a(dt.C0742c.b bVar, com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfo, java.lang.String str, int i, int i2, java.lang.Object obj) {
                if (obj != null) {
                    throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDownLoadFailed");
                }
                if ((i2 & 4) != 0) {
                    i = bt.C0541b.d;
                }
                bVar.b(mHYDownLoadInfo, str, i);
            }
        }

        void a(@D60.l com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfo);

        void b(@D60.l com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfo, @D60.l java.lang.String str, int i);
    }

    /* renamed from: dt.c$c, reason: collision with other inner class name */
    public static final class C0123c implements androidx.lifecycle.G {
        public final /* synthetic */ dt.C0742c.b a;

        public C0123c(dt.C0742c.b bVar) {
            this.a = bVar;
        }

        public void onStateChanged(androidx.lifecycle.K k, androidx.lifecycle.z.a aVar) {
            kotlin.jvm.internal.K.p(k, "source");
            kotlin.jvm.internal.K.p(aVar, "event");
            if (aVar == androidx.lifecycle.z.a.ON_DESTROY) {
                Vs.b.a.a("MhyReactBundleDownLoader", "remove listener: " + this.a);
                dt.C0742c.f.remove(this.a);
                k.getLifecycle().g(this);
            }
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.http.MHYReactBundleDownLoader", f = "MHYReactBundleDownLoader.kt", i = {0, 0, 0}, l = {320}, m = "downloadAndExtractToTemp", n = {"this", "tempDir", "startTimeStamp"}, s = {"L$0", "L$1", "J$0"})
    /* renamed from: dt.c$d */
    public static final class d extends Zy.d {
        public java.lang.Object a;
        public java.lang.Object b;
        public long c;
        public /* synthetic */ java.lang.Object d;
        public int f;

        public d(Wy.f<? super dt.C0742c.d> fVar) {
            super(fVar);
        }

        @D60.m
        public final java.lang.Object invokeSuspend(@D60.l java.lang.Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return dt.C0742c.this.l(null, null, this);
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.http.MHYReactBundleDownLoader", f = "MHYReactBundleDownLoader.kt", i = {0, 0, 1, 1, 1, 1}, l = {215, 228}, m = "downloadAndProcessBundle", n = {"downLoadInfo", "bundleName", "this", "context", "downLoadInfo", "bundleName"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3"})
    /* renamed from: dt.c$e */
    public static final class e extends Zy.d {
        public java.lang.Object a;
        public java.lang.Object b;
        public java.lang.Object c;
        public java.lang.Object d;
        public /* synthetic */ java.lang.Object e;
        public int g;

        public e(Wy.f<? super dt.C0742c.e> fVar) {
            super(fVar);
        }

        @D60.m
        public final java.lang.Object invokeSuspend(@D60.l java.lang.Object obj) {
            this.e = obj;
            this.g |= Integer.MIN_VALUE;
            return dt.C0742c.this.m(null, null, this);
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.http.MHYReactBundleDownLoader", f = "MHYReactBundleDownLoader.kt", i = {0, 0, 1}, l = {467, 478}, m = "downloadFile", n = {"url", "targetDir", "tempFile"}, s = {"L$0", "L$1", "L$0"})
    /* renamed from: dt.c$f */
    public static final class f extends Zy.d {
        public java.lang.Object a;
        public java.lang.Object b;
        public /* synthetic */ java.lang.Object c;
        public int e;

        public f(Wy.f<? super dt.C0742c.f> fVar) {
            super(fVar);
        }

        @D60.m
        public final java.lang.Object invokeSuspend(@D60.l java.lang.Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return dt.C0742c.this.n(null, null, this);
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.http.MHYReactBundleDownLoader$downloadFile$2", f = "MHYReactBundleDownLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: dt.c$g */
    public static final class g extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super java.lang.Long>, java.lang.Object> {
        public int a;
        public final /* synthetic */ Q10.H b;
        public final /* synthetic */ java.io.File c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Q10.H h, java.io.File file, Wy.f<? super dt.C0742c.g> fVar) {
            super(2, fVar);
            this.b = h;
            this.c = file;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new dt.C0742c.g(this.b, this.c, fVar);
        }

        public final java.lang.Object invoke(W00.T t, Wy.f<? super java.lang.Long> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            Yy.d.l();
            if (this.a != 0) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ky.f0.n(obj);
            java.io.InputStream inputStreamByteStream = this.b.byteStream();
            try {
                java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(this.c);
                try {
                    long jL = fz.b.l(inputStreamByteStream, fileOutputStream, 0, 2, (java.lang.Object) null);
                    fz.c.a(fileOutputStream, (java.lang.Throwable) null);
                    java.lang.Long lG = Zy.b.g(jL);
                    fz.c.a(inputStreamByteStream, (java.lang.Throwable) null);
                    return lG;
                } finally {
                }
            } finally {
            }
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.http.MHYReactBundleDownLoader$startDownloadWorkers$1$1", f = "MHYReactBundleDownLoader.kt", i = {0, 0, 1, 1, 1}, l = {138, 145}, m = "invokeSuspend", n = {"$this$launch", "task", "$this$launch", "task", "startTime"}, s = {"L$0", "L$1", "L$0", "L$1", "J$0"})
    @kotlin.jvm.internal.r0({"SMAP\nMHYReactBundleDownLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MHYReactBundleDownLoader.kt\ncom/mihoyo/reactlibrary/http/MHYReactBundleDownLoader$startDownloadWorkers$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,606:1\n1863#2,2:607\n1863#2,2:609\n1863#2,2:611\n*S KotlinDebug\n*F\n+ 1 MHYReactBundleDownLoader.kt\ncom/mihoyo/reactlibrary/http/MHYReactBundleDownLoader$startDownloadWorkers$1$1\n*L\n156#1:607,2\n168#1:609,2\n183#1:611,2\n*E\n"})
    /* renamed from: dt.c$h */
    public static final class h extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public java.lang.Object a;
        public java.lang.Object b;
        public long c;
        public int d;
        public /* synthetic */ java.lang.Object e;
        public final /* synthetic */ Y00.p<dt.C0742c.a> f;
        public final /* synthetic */ int g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Y00.p<dt.C0742c.a> pVar, int i, Wy.f<? super dt.C0742c.h> fVar) {
            super(2, fVar);
            this.f = pVar;
            this.g = i;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            dt.C0742c.h hVar = new dt.C0742c.h(this.f, this.g, fVar);
            hVar.e = obj;
            return hVar;
        }

        public final java.lang.Object invoke(W00.T t, Wy.f<? super Ky.N0> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0059 A[Catch: Exception -> 0x0192, TRY_LEAVE, TryCatch #2 {Exception -> 0x0192, blocks: (B:17:0x0053, B:19:0x0059, B:49:0x0164, B:51:0x018a, B:55:0x0196, B:57:0x019c, B:58:0x01a4, B:60:0x01aa, B:63:0x01bb, B:64:0x01bf), top: B:80:0x0053 }] */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00c2 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00c3  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00cc A[Catch: Exception -> 0x002a, TryCatch #0 {Exception -> 0x002a, blocks: (B:7:0x0023, B:28:0x00c8, B:30:0x00cc, B:31:0x00df, B:33:0x00ef, B:36:0x00fb, B:39:0x0107, B:41:0x0111, B:42:0x0145, B:44:0x014b, B:45:0x015d, B:20:0x005e, B:14:0x0043), top: B:76:0x0011 }] */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00ef A[Catch: Exception -> 0x002a, TryCatch #0 {Exception -> 0x002a, blocks: (B:7:0x0023, B:28:0x00c8, B:30:0x00cc, B:31:0x00df, B:33:0x00ef, B:36:0x00fb, B:39:0x0107, B:41:0x0111, B:42:0x0145, B:44:0x014b, B:45:0x015d, B:20:0x005e, B:14:0x0043), top: B:76:0x0011 }] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00f8  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00fb A[Catch: Exception -> 0x002a, TryCatch #0 {Exception -> 0x002a, blocks: (B:7:0x0023, B:28:0x00c8, B:30:0x00cc, B:31:0x00df, B:33:0x00ef, B:36:0x00fb, B:39:0x0107, B:41:0x0111, B:42:0x0145, B:44:0x014b, B:45:0x015d, B:20:0x005e, B:14:0x0043), top: B:76:0x0011 }] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0104  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0107 A[Catch: Exception -> 0x002a, TryCatch #0 {Exception -> 0x002a, blocks: (B:7:0x0023, B:28:0x00c8, B:30:0x00cc, B:31:0x00df, B:33:0x00ef, B:36:0x00fb, B:39:0x0107, B:41:0x0111, B:42:0x0145, B:44:0x014b, B:45:0x015d, B:20:0x005e, B:14:0x0043), top: B:76:0x0011 }] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0110  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x014b A[Catch: Exception -> 0x002a, LOOP:0: B:42:0x0145->B:44:0x014b, LOOP_END, TryCatch #0 {Exception -> 0x002a, blocks: (B:7:0x0023, B:28:0x00c8, B:30:0x00cc, B:31:0x00df, B:33:0x00ef, B:36:0x00fb, B:39:0x0107, B:41:0x0111, B:42:0x0145, B:44:0x014b, B:45:0x015d, B:20:0x005e, B:14:0x0043), top: B:76:0x0011 }] */
        /* JADX WARN: Removed duplicated region for block: B:51:0x018a A[Catch: Exception -> 0x0192, TryCatch #2 {Exception -> 0x0192, blocks: (B:17:0x0053, B:19:0x0059, B:49:0x0164, B:51:0x018a, B:55:0x0196, B:57:0x019c, B:58:0x01a4, B:60:0x01aa, B:63:0x01bb, B:64:0x01bf), top: B:80:0x0053 }] */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0194  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x019c A[Catch: Exception -> 0x0192, TryCatch #2 {Exception -> 0x0192, blocks: (B:17:0x0053, B:19:0x0059, B:49:0x0164, B:51:0x018a, B:55:0x0196, B:57:0x019c, B:58:0x01a4, B:60:0x01aa, B:63:0x01bb, B:64:0x01bf), top: B:80:0x0053 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00c3 -> B:28:0x00c8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x019a -> B:46:0x015f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01bf -> B:46:0x015f). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final java.lang.Object invokeSuspend(java.lang.Object obj) throws java.lang.Throwable {
            W00.T t;
            kotlin.jvm.internal.k0.h hVar;
            dt.C0742c.a aVar;
            kotlin.jvm.internal.k0.h hVar2;
            kotlin.jvm.internal.k0.h hVar3;
            java.lang.Object objZ;
            java.lang.Object objM;
            java.lang.Object objL = Yy.d.l();
            int i = this.d;
            int i2 = 2;
            try {
            } catch (java.lang.Exception e) {
                e = e;
                Vs.b.a.a("MhyReactBundleDownLoader", "Worker " + this.g + " download failed: " + e.getMessage());
                int iA = !(e instanceof bt.C0541b) ? ((bt.C0541b) e).a() : bt.C0541b.d;
                aVar = (dt.C0742c.a) hVar.a;
                if (aVar != null) {
                    for (dt.C0742c.b bVar : dt.C0742c.f) {
                        com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfoF = aVar.f();
                        java.lang.String message = e.getMessage();
                        if (message == null) {
                            message = "Unknown error";
                        }
                        bVar.b(mHYDownLoadInfoF, message, iA);
                    }
                    Ky.N0 n0 = Ky.N0.a;
                }
                i2 = 2;
                try {
                    if (W00.U.k(t)) {
                    }
                } catch (java.lang.Exception e2) {
                    Vs.b.a.a("MhyReactBundleDownLoader", "Worker " + this.g + " coroutine failed: " + e2.getMessage());
                    for (dt.C0742c.b bVar2 : dt.C0742c.f) {
                        com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfo = new com.mihoyo.reactlibrary.bean.MHYDownLoadInfo("unknown", "unknown", "unknown", "unknown", null, null, 48, null);
                        java.lang.String message2 = e2.getMessage();
                        dt.C0742c.b.a.a(bVar2, mHYDownLoadInfo, message2 == null ? "Unknown error" : message2, 0, 4, null);
                    }
                }
                return Ky.N0.a;
            }
            if (i == 0) {
                Ky.f0.n(obj);
                t = (W00.T) this.e;
                if (W00.U.k(t)) {
                }
                return Ky.N0.a;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j = this.c;
                hVar = (kotlin.jvm.internal.k0.h) this.a;
                t = (W00.T) this.e;
                Ky.f0.n(obj);
                objM = obj;
                com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo mHYDownLoadCostInfo = (com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo) objM;
                if (mHYDownLoadCostInfo != null) {
                    mHYDownLoadCostInfo.setTotalCost(android.os.SystemClock.elapsedRealtime() - j);
                    ((dt.C0742c.a) hVar.a).f().setDownloadCostInfo(mHYDownLoadCostInfo);
                }
                Vs.b.a.a("MhyReactBundleDownLoader", "Download success: " + ((dt.C0742c.a) hVar.a).f().getDownLoadUrl() + " ,downLoadCost:" + (mHYDownLoadCostInfo == null ? Zy.b.g(mHYDownLoadCostInfo.getDownloadCost()) : null) + ", extractCost:" + (mHYDownLoadCostInfo == null ? Zy.b.g(mHYDownLoadCostInfo.getExtractCost()) : null) + ", totalCost:" + (mHYDownLoadCostInfo == null ? Zy.b.g(mHYDownLoadCostInfo.getTotalCost()) : null));
                java.util.Iterator it = dt.C0742c.f.iterator();
                while (it.hasNext()) {
                    ((dt.C0742c.b) it.next()).a(((dt.C0742c.a) hVar.a).f());
                }
                Ky.N0 n02 = Ky.N0.a;
                i2 = 2;
                if (W00.U.k(t)) {
                    hVar2 = new kotlin.jvm.internal.k0.h();
                    Y00.p<dt.C0742c.a> pVar = this.f;
                    this.e = t;
                    this.a = hVar2;
                    this.b = hVar2;
                    this.d = 1;
                    objZ = pVar.z(this);
                    if (objZ == objL) {
                        return objL;
                    }
                    hVar3 = hVar2;
                    try {
                    } catch (java.lang.Exception e3) {
                        e = e3;
                        hVar = hVar3;
                        Vs.b.a.a("MhyReactBundleDownLoader", "Worker " + this.g + " download failed: " + e.getMessage());
                        if (!(e instanceof bt.C0541b)) {
                        }
                        aVar = (dt.C0742c.a) hVar.a;
                        if (aVar != null) {
                        }
                        i2 = 2;
                        if (W00.U.k(t)) {
                        }
                        return Ky.N0.a;
                    }
                    hVar2.a = objZ;
                    Vs.b.a.a("MhyReactBundleDownLoader", "Worker " + this.g + " received task: " + ((dt.C0742c.a) hVar3.a).f().getDownLoadUrl());
                    long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
                    dt.C0742c c0742c = dt.C0742c.a;
                    android.content.Context contextE = ((dt.C0742c.a) hVar3.a).e();
                    com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfoF2 = ((dt.C0742c.a) hVar3.a).f();
                    this.e = t;
                    this.a = hVar3;
                    this.b = null;
                    this.c = jElapsedRealtime;
                    this.d = i2;
                    objM = c0742c.m(contextE, mHYDownLoadInfoF2, this);
                    if (objM != objL) {
                        return objL;
                    }
                    hVar = hVar3;
                    j = jElapsedRealtime;
                    com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo mHYDownLoadCostInfo2 = (com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo) objM;
                    if (mHYDownLoadCostInfo2 != null) {
                    }
                    if (mHYDownLoadCostInfo2 == null) {
                    }
                    if (mHYDownLoadCostInfo2 == null) {
                    }
                    if (mHYDownLoadCostInfo2 == null) {
                    }
                    Vs.b.a.a("MhyReactBundleDownLoader", "Download success: " + ((dt.C0742c.a) hVar.a).f().getDownLoadUrl() + " ,downLoadCost:" + (mHYDownLoadCostInfo2 == null ? Zy.b.g(mHYDownLoadCostInfo2.getDownloadCost()) : null) + ", extractCost:" + (mHYDownLoadCostInfo2 == null ? Zy.b.g(mHYDownLoadCostInfo2.getExtractCost()) : null) + ", totalCost:" + (mHYDownLoadCostInfo2 == null ? Zy.b.g(mHYDownLoadCostInfo2.getTotalCost()) : null));
                    java.util.Iterator it2 = dt.C0742c.f.iterator();
                    while (it2.hasNext()) {
                    }
                    Ky.N0 n022 = Ky.N0.a;
                    i2 = 2;
                    if (W00.U.k(t)) {
                    }
                }
                return Ky.N0.a;
            }
            kotlin.jvm.internal.k0.h hVar4 = (kotlin.jvm.internal.k0.h) this.b;
            kotlin.jvm.internal.k0.h hVar5 = (kotlin.jvm.internal.k0.h) this.a;
            t = (W00.T) this.e;
            Ky.f0.n(obj);
            hVar3 = hVar5;
            hVar2 = hVar4;
            objZ = obj;
            hVar2.a = objZ;
            Vs.b.a.a("MhyReactBundleDownLoader", "Worker " + this.g + " received task: " + ((dt.C0742c.a) hVar3.a).f().getDownLoadUrl());
            long jElapsedRealtime2 = android.os.SystemClock.elapsedRealtime();
            dt.C0742c c0742c2 = dt.C0742c.a;
            android.content.Context contextE2 = ((dt.C0742c.a) hVar3.a).e();
            com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfoF22 = ((dt.C0742c.a) hVar3.a).f();
            this.e = t;
            this.a = hVar3;
            this.b = null;
            this.c = jElapsedRealtime2;
            this.d = i2;
            objM = c0742c2.m(contextE2, mHYDownLoadInfoF22, this);
            if (objM != objL) {
            }
        }
    }

    public static final java.lang.CharSequence i(byte b2) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Byte.valueOf(b2)}, 1));
        kotlin.jvm.internal.K.o(str, "format(...)");
        return str;
    }

    public static final okhttp3.OkHttpClient t() {
        return new okhttp3.OkHttpClient();
    }

    public static /* synthetic */ void z(dt.C0742c c0742c, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = 2;
        }
        c0742c.y(i);
    }

    public final void A(java.io.File file, java.io.File file2) throws java.lang.Exception {
        try {
            java.util.zip.ZipInputStream zipInputStream = new java.util.zip.ZipInputStream(new java.io.FileInputStream(file));
            try {
                for (java.util.zip.ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                    java.io.File file3 = new java.io.File(file2, nextEntry.getName());
                    if (nextEntry.isDirectory()) {
                        file3.mkdirs();
                    } else {
                        java.io.File parentFile = file3.getParentFile();
                        if (parentFile != null) {
                            parentFile.mkdirs();
                        }
                        java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(file3);
                        try {
                            fz.b.l(zipInputStream, fileOutputStream, 0, 2, (java.lang.Object) null);
                            fz.c.a(fileOutputStream, (java.lang.Throwable) null);
                        } finally {
                        }
                    }
                }
                Ky.N0 n0 = Ky.N0.a;
                fz.c.a(zipInputStream, (java.lang.Throwable) null);
                Vs.b.a.a("MhyReactBundleDownLoader", "Unzip success: " + file.getName());
            } finally {
            }
        } catch (java.lang.Exception e2) {
            Vs.b.a.b("MhyReactBundleDownLoader", "Unzip failed: " + file.getName() + ", error: " + e2.getMessage());
            throw e2;
        }
    }

    public final boolean B(android.content.Context context, com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfo, java.lang.String str) {
        Ky.V vA = Ky.r0.a("url", mHYDownLoadInfo.getDownLoadUrl());
        Ky.V vA2 = Ky.r0.a("sha1", mHYDownLoadInfo.getSha1());
        java.lang.String version = mHYDownLoadInfo.getVersion();
        if (version.length() == 0) {
            version = java.lang.String.valueOf(java.lang.System.currentTimeMillis());
        }
        return ct.C0677b.a.H(context, str, Ny.o0.W(new Ky.V[]{vA, vA2, Ky.r0.a("version", version)}));
    }

    public final boolean C(java.io.File file, java.lang.String str) throws java.security.NoSuchAlgorithmException {
        java.io.File file2 = new java.io.File(file, ct.C0677b.d);
        if (!file2.exists()) {
            Vs.b.a.b("MhyReactBundleDownLoader", "Bundle file not found: " + file2.getAbsolutePath());
            return false;
        }
        java.lang.String strH = h(file2);
        Vs.b.a.a("MhyReactBundleDownLoader", "SHA1 verification - Expected: " + str + ", Actual: " + strH);
        return kotlin.jvm.internal.K.g(strH, str);
    }

    public final void g(@D60.l androidx.lifecycle.K k, @D60.l dt.C0742c.b bVar) {
        kotlin.jvm.internal.K.p(k, "lifecycleOwner");
        kotlin.jvm.internal.K.p(bVar, "listener");
        Vs.b.a.a("MhyReactBundleDownLoader", "Adding listener: " + bVar);
        f.add(bVar);
        k.getLifecycle().c(new dt.C0742c.C0123c(bVar));
    }

    public final java.lang.String h(java.io.File file) throws java.security.NoSuchAlgorithmException {
        try {
            java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance(e60.C0805v.a);
            byte[] bArr = new byte[8192];
            java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
            while (true) {
                try {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        Ky.N0 n0 = Ky.N0.a;
                        fz.c.a(fileInputStream, (java.lang.Throwable) null);
                        byte[] bArrDigest = messageDigest.digest();
                        kotlin.jvm.internal.K.m(bArrDigest);
                        return Ny.A.oh(bArrDigest, "", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: dt.b
                            public final java.lang.Object invoke(java.lang.Object obj) {
                                return dt.C0742c.i(((java.lang.Byte) obj).byteValue());
                            }
                        }, 30, (java.lang.Object) null);
                    }
                    messageDigest.update(bArr, 0, i);
                } finally {
                }
            }
        } catch (java.lang.Exception e2) {
            Vs.b.a.b("MhyReactBundleDownLoader", "Failed to calculate SHA1: " + e2.getMessage());
            return "";
        }
    }

    public final void j(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "bundleName");
        java.util.concurrent.ConcurrentHashMap<java.lang.String, W00.Q0> concurrentHashMap = g;
        W00.Q0 q0 = concurrentHashMap.get(str);
        if (q0 != null) {
            W00.T0.i(q0, "User cancelled", (java.lang.Throwable) null, 2, (java.lang.Object) null);
        }
        concurrentHashMap.remove(str);
    }

    public final void k(java.io.File file) {
        if (file.exists()) {
            java.io.File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (java.io.File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        dt.C0742c c0742c = a;
                        kotlin.jvm.internal.K.m(file2);
                        c0742c.k(file2);
                    } else {
                        file2.delete();
                    }
                }
            }
            file.delete();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00cc A[Catch: Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:12:0x0036, B:26:0x00b3, B:28:0x00cc, B:30:0x00f1, B:32:0x0109, B:34:0x0116, B:36:0x011e, B:38:0x013e, B:29:0x00d7), top: B:44:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d7 A[Catch: Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:12:0x0036, B:26:0x00b3, B:28:0x00cc, B:30:0x00f1, B:32:0x0109, B:34:0x0116, B:36:0x011e, B:38:0x013e, B:29:0x00d7), top: B:44:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0109 A[Catch: Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:12:0x0036, B:26:0x00b3, B:28:0x00cc, B:30:0x00f1, B:32:0x0109, B:34:0x0116, B:36:0x011e, B:38:0x013e, B:29:0x00d7), top: B:44:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x013e A[Catch: Exception -> 0x003b, TRY_LEAVE, TryCatch #0 {Exception -> 0x003b, blocks: (B:12:0x0036, B:26:0x00b3, B:28:0x00cc, B:30:0x00f1, B:32:0x0109, B:34:0x0116, B:36:0x011e, B:38:0x013e, B:29:0x00d7), top: B:44:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object l(android.content.Context context, com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfo, Wy.f<? super Ky.V<? extends java.io.File, com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo>> fVar) {
        dt.C0742c.d dVar;
        java.io.File file;
        dt.C0742c c0742c;
        long j;
        java.lang.String name;
        if (fVar instanceof dt.C0742c.d) {
            dVar = (dt.C0742c.d) fVar;
            int i = dVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.f = i - Integer.MIN_VALUE;
            } else {
                dVar = new dt.C0742c.d(fVar);
            }
        }
        java.lang.Object objN = dVar.d;
        java.lang.Object objL = Yy.d.l();
        int i2 = dVar.f;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = dVar.c;
            file = (java.io.File) dVar.b;
            c0742c = (dt.C0742c) dVar.a;
            try {
                Ky.f0.n(objN);
                java.io.File file2 = (java.io.File) objN;
                long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
                long j2 = jElapsedRealtime - j;
                name = file2.getName();
                kotlin.jvm.internal.K.o(name, "getName(...)");
                if (JA.K.a2(name, ".zip", true)) {
                    Vs.b.a.a("MhyReactBundleDownLoader", "Downloaded file is not a zip: " + file2.getName());
                } else {
                    c0742c.A(file2, file);
                    Zy.b.a(file2.delete());
                }
                com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo mHYDownLoadCostInfo = new com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo(j2, android.os.SystemClock.elapsedRealtime() - jElapsedRealtime, 0L, 4, null);
                if (file.exists()) {
                    Vs.b.a.a("MhyReactBundleDownLoader", "Android directory not found after extraction");
                    return null;
                }
                if (!new java.io.File(file, ct.C0677b.d).exists()) {
                    Vs.b.a.a("MhyReactBundleDownLoader", "Bundle file not found after extraction");
                    return null;
                }
                Vs.b.a.a("MhyReactBundleDownLoader", "Download and extract to temp success: " + file.getAbsolutePath());
                return new Ky.V(file, mHYDownLoadCostInfo);
            } catch (java.lang.Exception e2) {
                e = e2;
                c0742c.k(file);
                Vs.b.a.a("MhyReactBundleDownLoader", "Download and extract failed: " + e.getMessage());
                return null;
            }
        }
        Ky.f0.n(objN);
        java.lang.String bundleName = mHYDownLoadInfo.getBundleName();
        file = new java.io.File(new java.io.File(ct.C0677b.a.u(context, bundleName)).getParentFile(), bundleName + ".tmp");
        if (file.exists()) {
            Vs.b.a.a("MhyReactBundleDownLoader", "Removing existing temp directory: " + file.getAbsolutePath());
            k(file);
        }
        file.mkdirs();
        try {
            long jElapsedRealtime2 = android.os.SystemClock.elapsedRealtime();
            java.lang.String downLoadUrl = mHYDownLoadInfo.getDownLoadUrl();
            dVar.a = this;
            dVar.b = file;
            dVar.c = jElapsedRealtime2;
            dVar.f = 1;
            objN = n(downLoadUrl, file, dVar);
            if (objN == objL) {
                return objL;
            }
            c0742c = this;
            j = jElapsedRealtime2;
            java.io.File file22 = (java.io.File) objN;
            long jElapsedRealtime3 = android.os.SystemClock.elapsedRealtime();
            long j22 = jElapsedRealtime3 - j;
            name = file22.getName();
            kotlin.jvm.internal.K.o(name, "getName(...)");
            if (JA.K.a2(name, ".zip", true)) {
            }
            com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo mHYDownLoadCostInfo2 = new com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo(j22, android.os.SystemClock.elapsedRealtime() - jElapsedRealtime3, 0L, 4, null);
            if (file.exists()) {
            }
        } catch (java.lang.Exception e3) {
            e = e3;
            c0742c = this;
            c0742c.k(file);
            Vs.b.a.a("MhyReactBundleDownLoader", "Download and extract failed: " + e.getMessage());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object m(android.content.Context context, com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfo, Wy.f<? super com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo> fVar) throws java.lang.Throwable {
        dt.C0742c.e eVar;
        java.lang.Object obj;
        java.lang.String bundleName;
        java.lang.Object objL;
        dt.C0742c c0742c;
        java.lang.String str;
        Ky.V v;
        java.io.File file;
        android.content.Context context2 = context;
        com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfo2 = mHYDownLoadInfo;
        if (fVar instanceof dt.C0742c.e) {
            eVar = (dt.C0742c.e) fVar;
            int i = eVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.g = i - Integer.MIN_VALUE;
            } else {
                eVar = new dt.C0742c.e(fVar);
            }
        }
        java.lang.Object obj2 = eVar.e;
        java.lang.Object objL2 = Yy.d.l();
        int i2 = eVar.g;
        try {
            if (i2 == 0) {
                Ky.f0.n(obj2);
                bundleName = mHYDownLoadInfo.getBundleName();
                java.util.concurrent.ConcurrentHashMap<java.lang.String, W00.Q0> concurrentHashMap = g;
                W00.Q0 q0 = concurrentHashMap.get(bundleName);
                if (q0 != null && q0.isActive()) {
                    Vs.b.a.a("MhyReactBundleDownLoader", "Bundle " + bundleName + " is already downloading, waiting for completion");
                    eVar.a = mHYDownLoadInfo2;
                    eVar.b = bundleName;
                    eVar.g = 1;
                    if (q0.W0(eVar) == objL2) {
                        return objL2;
                    }
                    str = bundleName;
                    throw new bt.C0541b(mHYDownLoadInfo2, bt.C0541b.e, "Bundle " + str + " is already downloading");
                }
                concurrentHashMap.put(bundleName, W00.T0.c((W00.Q0) null, 1, (java.lang.Object) null));
                try {
                    eVar.a = this;
                    eVar.b = context2;
                    eVar.c = mHYDownLoadInfo2;
                    eVar.d = bundleName;
                    eVar.g = 2;
                    objL = l(context2, mHYDownLoadInfo2, eVar);
                    if (objL == objL2) {
                        return objL2;
                    }
                    c0742c = this;
                    v = (Ky.V) objL;
                    if (v != null) {
                    }
                    throw new bt.C0541b(mHYDownLoadInfo2, bt.C0541b.h, "Failed to download or extract bundle " + mHYDownLoadInfo2.getBundleName());
                } catch (java.lang.Exception e2) {
                    e = e2;
                    Vs.b.a.b("MhyReactBundleDownLoader", "Failed to process bundle " + bundleName + ": " + e.getMessage());
                    throw new bt.C0541b(mHYDownLoadInfo2, bt.C0541b.d, "Failed to process bundle " + bundleName + ": " + e.getMessage());
                }
            }
            if (i2 == 1) {
                str = (java.lang.String) eVar.b;
                mHYDownLoadInfo2 = (com.mihoyo.reactlibrary.bean.MHYDownLoadInfo) eVar.a;
                Ky.f0.n(obj2);
                throw new bt.C0541b(mHYDownLoadInfo2, bt.C0541b.e, "Bundle " + str + " is already downloading");
            }
            if (i2 != 2) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = (java.lang.String) eVar.d;
            com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfo3 = (com.mihoyo.reactlibrary.bean.MHYDownLoadInfo) eVar.c;
            context2 = (android.content.Context) eVar.b;
            dt.C0742c c0742c2 = (dt.C0742c) eVar.a;
            try {
                Ky.f0.n(obj2);
                bundleName = obj;
                mHYDownLoadInfo2 = mHYDownLoadInfo3;
                c0742c = c0742c2;
                objL = obj2;
                v = (Ky.V) objL;
                if (v != null || (file = (java.io.File) v.e()) == null) {
                    throw new bt.C0541b(mHYDownLoadInfo2, bt.C0541b.h, "Failed to download or extract bundle " + mHYDownLoadInfo2.getBundleName());
                }
                com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo mHYDownLoadCostInfo = (com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo) v.f();
                if (!c0742c.C(file, mHYDownLoadInfo2.getSha1())) {
                    Vs.b.a.b("MhyReactBundleDownLoader", "SHA1 verification failed for " + bundleName);
                    c0742c.k(file);
                    throw new bt.C0541b(mHYDownLoadInfo2, bt.C0541b.f, "SHA1 verification failed for bundle " + bundleName);
                }
                if (et.h.a.p(bundleName) > 0) {
                    c0742c.k(file);
                    throw new bt.C0541b(mHYDownLoadInfo2, bt.C0541b.g, "Bundle " + bundleName + " is currently in use by an active activity, download aborted");
                }
                if (c0742c.u(bundleName, file) == null) {
                    throw new bt.C0541b(mHYDownLoadInfo2, bt.C0541b.d, "Failed to replace existing bundle directory for " + bundleName);
                }
                c0742c.B(context2, mHYDownLoadInfo2, bundleName);
                Vs.b.a.a("MhyReactBundleDownLoader", "Bundle " + bundleName + " processed successfully");
                g.remove(bundleName);
                return mHYDownLoadCostInfo;
            } catch (java.lang.Exception e3) {
                e = e3;
                bundleName = obj;
                mHYDownLoadInfo2 = mHYDownLoadInfo3;
                Vs.b.a.b("MhyReactBundleDownLoader", "Failed to process bundle " + bundleName + ": " + e.getMessage());
                throw new bt.C0541b(mHYDownLoadInfo2, bt.C0541b.d, "Failed to process bundle " + bundleName + ": " + e.getMessage());
            } catch (java.lang.Throwable th) {
                th = th;
                g.remove(obj);
                throw th;
            }
        } catch (java.lang.Throwable th2) {
            th = th2;
            obj = obj2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object n(java.lang.String str, java.io.File file, Wy.f<? super java.io.File> fVar) throws java.io.IOException {
        dt.C0742c.f fVar2;
        java.io.File file2;
        if (fVar instanceof dt.C0742c.f) {
            fVar2 = (dt.C0742c.f) fVar;
            int i = fVar2.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                fVar2.e = i - Integer.MIN_VALUE;
            } else {
                fVar2 = new dt.C0742c.f(fVar);
            }
        }
        java.lang.Object objA = fVar2.c;
        java.lang.Object objL = Yy.d.l();
        int i2 = fVar2.e;
        if (i2 == 0) {
            Ky.f0.n(objA);
            Q10.e eVarNewCall = p().newCall(new Q10.E.a().C(str).b());
            fVar2.a = str;
            fVar2.b = file;
            fVar2.e = 1;
            objA = dt.C0743d.a(eVarNewCall, fVar2);
            if (objA == objL) {
                return objL;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                file2 = (java.io.File) fVar2.a;
                Ky.f0.n(objA);
                Vs.b.a.a("MhyReactBundleDownLoader", "Download completed: " + file2.getAbsolutePath() + ", size: " + file2.length() + " bytes");
                return file2;
            }
            file = (java.io.File) fVar2.b;
            str = (java.lang.String) fVar2.a;
            Ky.f0.n(objA);
        }
        Q10.H hZ = ((Q10.G) objA).z();
        if (hZ == null) {
            throw new java.io.IOException("Empty response body");
        }
        java.io.File file3 = new java.io.File(file, "temp_" + java.lang.System.currentTimeMillis() + ".zip");
        Vs.b.a.a("MhyReactBundleDownLoader", "Downloading file from " + str + " to " + file3.getAbsolutePath());
        W00.N nC = W00.m0.c();
        dt.C0742c.g gVar = new dt.C0742c.g(hZ, file3, null);
        fVar2.a = file3;
        fVar2.b = null;
        fVar2.e = 2;
        if (W00.i.h(nC, gVar, fVar2) == objL) {
            return objL;
        }
        file2 = file3;
        Vs.b.a.a("MhyReactBundleDownLoader", "Download completed: " + file2.getAbsolutePath() + ", size: " + file2.length() + " bytes");
        return file2;
    }

    @D60.m
    public final Y00.p<dt.C0742c.a> o() {
        return d;
    }

    public final okhttp3.OkHttpClient p() {
        return (okhttp3.OkHttpClient) b.getValue();
    }

    public final W00.T q() {
        W00.T t = c;
        if (t != null) {
            return t;
        }
        W00.T tA = W00.U.a(W00.m0.c().E1(W00.r1.c((W00.Q0) null, 1, (java.lang.Object) null)));
        c = tA;
        return tA;
    }

    public final void r() {
        if (e && W00.U.k(q())) {
            return;
        }
        if (d == null) {
            d = Y00.s.d(Integer.MAX_VALUE, (Y00.j) null, (kotlin.jvm.functions.Function1) null, 6, (java.lang.Object) null);
            Vs.b.a.a("MhyReactBundleDownLoader", "Download channel initialized");
        }
        if (!W00.U.k(q())) {
            d = Y00.s.d(Integer.MAX_VALUE, (Y00.j) null, (kotlin.jvm.functions.Function1) null, 6, (java.lang.Object) null);
            e = false;
        }
        if (e) {
            return;
        }
        z(this, 0, 1, null);
        e = true;
    }

    public final boolean s(@D60.l java.lang.String str) {
        W00.Q0 q0;
        kotlin.jvm.internal.K.p(str, "bundleName");
        java.util.concurrent.ConcurrentHashMap<java.lang.String, W00.Q0> concurrentHashMap = g;
        return concurrentHashMap.containsKey(str) && (q0 = concurrentHashMap.get(str)) != null && q0.isActive();
    }

    public final java.io.File u(java.lang.String str, java.io.File file) {
        java.io.File file2;
        java.lang.Object objPutIfAbsent;
        java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> concurrentHashMap = h;
        java.lang.Object obj = concurrentHashMap.get(str);
        if (obj == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str, (obj = new java.lang.Object()))) != null) {
            obj = objPutIfAbsent;
        }
        try {
            kotlin.jvm.internal.K.m(obj);
            synchronized (obj) {
                try {
                    file2 = new java.io.File(file.getParentFile(), str);
                    if (file2.exists()) {
                        Vs.b.a.a("MhyReactBundleDownLoader", "Removing existing bundle directory: " + file2.getAbsolutePath());
                        a.k(file2);
                    }
                    if (file.renameTo(file2)) {
                        Vs.b.a.a("MhyReactBundleDownLoader", "Bundle directory replaced successfully: " + file2.getAbsolutePath());
                    } else {
                        Vs.b.a.b("MhyReactBundleDownLoader", "Failed to rename temp directory (" + file + ") to final directory (" + file2 + ")");
                        file2 = null;
                    }
                } finally {
                }
            }
            return file2;
        } catch (java.lang.Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final void v(@D60.m Y00.p<dt.C0742c.a> pVar) {
        d = pVar;
    }

    public final void w(@D60.l W00.T t) {
        kotlin.jvm.internal.K.p(t, "coroutineScope");
        c = t;
    }

    public final void x() {
        W00.T t = c;
        if (t != null) {
            W00.U.e(t, "Downloader shutdown", (java.lang.Throwable) null, 2, (java.lang.Object) null);
        }
        Y00.p<dt.C0742c.a> pVar = d;
        if (pVar != null) {
            Y00.O.a.a(pVar, (java.lang.Throwable) null, 1, (java.lang.Object) null);
        }
        g.clear();
        h.clear();
        Vs.b.a.a("MhyReactBundleDownLoader", "Downloader shutdown");
    }

    public final void y(int i) {
        W00.T tQ = q();
        Y00.p<dt.C0742c.a> pVar = d;
        if (pVar == null) {
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            W00.i.e(tQ, (Wy.j) null, (W00.V) null, new dt.C0742c.h(pVar, i2, null), 3, (java.lang.Object) null);
        }
    }
}
