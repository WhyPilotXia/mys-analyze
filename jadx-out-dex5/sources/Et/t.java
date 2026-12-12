package et;

@kotlin.jvm.internal.r0({"SMAP\nMHYReactBundleUpdateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MHYReactBundleUpdateManager.kt\ncom/mihoyo/reactlibrary/manager/MHYReactBundleUpdateManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,223:1\n1557#2:224\n1628#2,3:225\n1863#2,2:228\n*S KotlinDebug\n*F\n+ 1 MHYReactBundleUpdateManager.kt\ncom/mihoyo/reactlibrary/manager/MHYReactBundleUpdateManager\n*L\n74#1:224\n74#1:225,3\n77#1:228,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class t {

    @D60.l
    public static final et.t a = new et.t();

    @D60.l
    public static final java.lang.String b = "MHYReactBundleUpdateManager";

    @D60.l
    public static final W00.T c;

    @Zy.f(c = "com.mihoyo.reactlibrary.manager.MHYReactBundleUpdateManager$getCurrentBundleInfo$1", f = "MHYReactBundleUpdateManager.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ android.content.Context b;
        public final /* synthetic */ kotlin.jvm.functions.Function1<java.util.List<com.mihoyo.reactlibrary.bean.MHYDownLoadInfo>, Ky.N0> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(android.content.Context context, kotlin.jvm.functions.Function1<? super java.util.List<com.mihoyo.reactlibrary.bean.MHYDownLoadInfo>, Ky.N0> function1, Wy.f<? super et.t.a> fVar) {
            super(2, fVar);
            this.b = context;
            this.c = function1;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new et.t.a(this.b, this.c, fVar);
        }

        public final java.lang.Object invoke(W00.T t, Wy.f<? super Ky.N0> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            java.lang.Object objL = Yy.d.l();
            int i = this.a;
            try {
                if (i == 0) {
                    Ky.f0.n(obj);
                    Vs.b.a.a(et.t.b, "Getting current bundle info");
                    et.t tVar = et.t.a;
                    android.content.Context applicationContext = this.b.getApplicationContext();
                    kotlin.jvm.internal.K.o(applicationContext, "getApplicationContext(...)");
                    this.a = 1;
                    obj = tVar.d(applicationContext, this);
                    if (obj == objL) {
                        return objL;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ky.f0.n(obj);
                }
                this.c.invoke((java.util.List) obj);
            } catch (java.lang.Exception e) {
                Vs.b.a.b(et.t.b, "Failed to get current bundle info: " + e.getMessage());
                this.c.invoke(Ny.H.H());
            }
            return Ky.N0.a;
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.manager.MHYReactBundleUpdateManager", f = "MHYReactBundleUpdateManager.kt", i = {0, 1, 1}, l = {63, 65}, m = "getCurrentBundleInfoSuspend", n = {"context", "context", "fileConfigs"}, s = {"L$0", "L$0", "L$1"})
    public static final class b extends Zy.d {
        public java.lang.Object a;
        public java.lang.Object b;
        public /* synthetic */ java.lang.Object c;
        public int e;

        public b(Wy.f<? super et.t.b> fVar) {
            super(fVar);
        }

        @D60.m
        public final java.lang.Object invokeSuspend(@D60.l java.lang.Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return et.t.this.d(null, this);
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.manager.MHYReactBundleUpdateManager$updateBundles$1", f = "MHYReactBundleUpdateManager.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
    @kotlin.jvm.internal.r0({"SMAP\nMHYReactBundleUpdateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MHYReactBundleUpdateManager.kt\ncom/mihoyo/reactlibrary/manager/MHYReactBundleUpdateManager$updateBundles$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,223:1\n1863#2,2:224\n*S KotlinDebug\n*F\n+ 1 MHYReactBundleUpdateManager.kt\ncom/mihoyo/reactlibrary/manager/MHYReactBundleUpdateManager$updateBundles$1\n*L\n115#1:224,2\n*E\n"})
    public static final class c extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public java.lang.Object a;
        public java.lang.Object b;
        public int c;
        public final /* synthetic */ java.util.List<com.mihoyo.reactlibrary.bean.MHYDownLoadInfo> d;
        public final /* synthetic */ android.content.Context e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(java.util.List<com.mihoyo.reactlibrary.bean.MHYDownLoadInfo> list, android.content.Context context, Wy.f<? super et.t.c> fVar) {
            super(2, fVar);
            this.d = list;
            this.e = context;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new et.t.c(this.d, this.e, fVar);
        }

        public final java.lang.Object invoke(W00.T t, Wy.f<? super Ky.N0> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            android.content.Context context;
            java.util.Iterator it;
            java.lang.Object objL = Yy.d.l();
            int i = this.c;
            try {
                if (i == 0) {
                    Ky.f0.n(obj);
                    Vs.b.a.a(et.t.b, "Starting batch update for " + this.d.size() + " bundles");
                    dt.C0742c.a.r();
                    java.util.List<com.mihoyo.reactlibrary.bean.MHYDownLoadInfo> list = this.d;
                    context = this.e;
                    it = list.iterator();
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (java.util.Iterator) this.b;
                    context = (android.content.Context) this.a;
                    Ky.f0.n(obj);
                }
                while (it.hasNext()) {
                    com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfo = (com.mihoyo.reactlibrary.bean.MHYDownLoadInfo) it.next();
                    android.content.Context applicationContext = context.getApplicationContext();
                    kotlin.jvm.internal.K.o(applicationContext, "getApplicationContext(...)");
                    dt.C0742c.a aVar = new dt.C0742c.a(applicationContext, mHYDownLoadInfo);
                    Y00.p<dt.C0742c.a> pVarO = dt.C0742c.a.o();
                    if (pVarO != null) {
                        this.a = context;
                        this.b = it;
                        this.c = 1;
                        if (pVarO.q(aVar, this) == objL) {
                            return objL;
                        }
                    }
                }
                Vs.b.a.a(et.t.b, "Batch update tasks sent to download queue");
            } catch (java.lang.Exception e) {
                Vs.b.a.b(et.t.b, "Failed to update multiple bundles: " + e.getMessage());
            }
            return Ky.N0.a;
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.manager.MHYReactBundleUpdateManager$verifyAndCleanBundles$1", f = "MHYReactBundleUpdateManager.kt", i = {}, l = {A20.i.m0}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ android.content.Context b;
        public final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> c;
        public final /* synthetic */ kotlin.jvm.functions.Function1<java.util.List<java.lang.String>, Ky.N0> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(android.content.Context context, java.util.Map<java.lang.String, java.lang.String> map, kotlin.jvm.functions.Function1<? super java.util.List<java.lang.String>, Ky.N0> function1, Wy.f<? super et.t.d> fVar) {
            super(2, fVar);
            this.b = context;
            this.c = map;
            this.d = function1;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new et.t.d(this.b, this.c, this.d, fVar);
        }

        public final java.lang.Object invoke(W00.T t, Wy.f<? super Ky.N0> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            java.lang.Object objL = Yy.d.l();
            int i = this.a;
            try {
                if (i == 0) {
                    Ky.f0.n(obj);
                    Vs.b.a.a(et.t.b, "Starting bundle verification and cleanup");
                    ct.C0677b c0677b = ct.C0677b.a;
                    android.content.Context applicationContext = this.b.getApplicationContext();
                    kotlin.jvm.internal.K.o(applicationContext, "getApplicationContext(...)");
                    java.util.Map<java.lang.String, java.lang.String> map = this.c;
                    this.a = 1;
                    obj = c0677b.l(applicationContext, map, this);
                    if (obj == objL) {
                        return objL;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ky.f0.n(obj);
                }
                java.util.List list = (java.util.List) obj;
                Vs.b.a.a(et.t.b, "Bundle verification completed. Deleted " + list.size() + " bundles");
                this.d.invoke(list);
            } catch (java.lang.Exception e) {
                Vs.b.a.b(et.t.b, "Failed to verify and clean bundles: " + e.getMessage());
                this.d.invoke(Ny.H.H());
            }
            return Ky.N0.a;
        }
    }

    static {
        W00.T tA = W00.U.a(W00.m0.c().E1(W00.r1.c((W00.Q0) null, 1, (java.lang.Object) null)));
        c = tA;
        ct.C0677b.a.D(tA);
        ct.C0678c.a.l(tA);
        dt.C0742c.a.w(tA);
    }

    public final void a(@D60.l androidx.lifecycle.K k, @D60.l dt.C0742c.b bVar) {
        kotlin.jvm.internal.K.p(k, "lifecycleOwner");
        kotlin.jvm.internal.K.p(bVar, "listener");
        dt.C0742c.a.g(k, bVar);
    }

    public final void b(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "bundleName");
        dt.C0742c.a.j(str);
    }

    public final void c(@D60.l android.content.Context context, @D60.l kotlin.jvm.functions.Function1<? super java.util.List<com.mihoyo.reactlibrary.bean.MHYDownLoadInfo>, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(function1, Mt.a.b);
        W00.i.e(c, (Wy.j) null, (W00.V) null, new et.t.a(context, function1, null), 3, (java.lang.Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa A[Catch: Exception -> 0x0038, LOOP:0: B:31:0x00a4->B:33:0x00aa, LOOP_END, TryCatch #0 {Exception -> 0x0038, blocks: (B:13:0x0034, B:30:0x0085, B:31:0x00a4, B:33:0x00aa, B:34:0x00b8, B:35:0x00c2, B:37:0x00c8, B:39:0x00d8, B:40:0x00f6, B:20:0x0047, B:26:0x0069, B:23:0x004e), top: B:44:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8 A[Catch: Exception -> 0x0038, TryCatch #0 {Exception -> 0x0038, blocks: (B:13:0x0034, B:30:0x0085, B:31:0x00a4, B:33:0x00aa, B:34:0x00b8, B:35:0x00c2, B:37:0x00c8, B:39:0x00d8, B:40:0x00f6, B:20:0x0047, B:26:0x0069, B:23:0x004e), top: B:44:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @D60.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object d(@D60.l android.content.Context context, @D60.l Wy.f<? super java.util.List<com.mihoyo.reactlibrary.bean.MHYDownLoadInfo>> fVar) {
        et.t.b bVar;
        android.content.Context context2;
        java.util.List list;
        java.util.Iterator it;
        if (fVar instanceof et.t.b) {
            bVar = (et.t.b) fVar;
            int i = bVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.e = i - Integer.MIN_VALUE;
            } else {
                bVar = new et.t.b(fVar);
            }
        }
        java.lang.Object objG = bVar.c;
        java.lang.Object objL = Yy.d.l();
        int i2 = bVar.e;
        try {
            if (i2 == 0) {
                Ky.f0.n(objG);
                Vs.b.a.a(b, "Getting current bundle info (suspend)");
                ct.C0677b c0677b = ct.C0677b.a;
                android.content.Context applicationContext = context.getApplicationContext();
                kotlin.jvm.internal.K.o(applicationContext, "getApplicationContext(...)");
                bVar.a = context;
                bVar.e = 1;
                objG = c0677b.G(applicationContext, bVar);
                if (objG == objL) {
                    return objL;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = (java.util.List) bVar.b;
                    context2 = (android.content.Context) bVar.a;
                    Ky.f0.n(objG);
                    java.util.List<com.mihoyo.reactlibrary.bean.MHYDownLoadInfo> list2 = (java.util.List) objG;
                    java.util.ArrayList arrayList = new java.util.ArrayList();
                    arrayList.addAll(list);
                    java.util.List list3 = list;
                    java.util.ArrayList arrayList2 = new java.util.ArrayList(Ny.I.b0(list3, 10));
                    it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((com.mihoyo.reactlibrary.bean.MHYDownLoadInfo) it.next()).getBundleName());
                    }
                    java.util.Set setD6 = Ny.S.d6(arrayList2);
                    for (com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfo : list2) {
                        if (!setD6.contains(mHYDownLoadInfo.getBundleName())) {
                            arrayList.add(mHYDownLoadInfo);
                            Vs.b.a.a(b, "Added bundle from assets: " + mHYDownLoadInfo.getBundleName());
                        }
                    }
                    int size = arrayList.size() - list.size();
                    Vs.b.a.a(b, "Bundle info merged (suspend): " + list.size() + " from files + " + size + " new from assets = " + arrayList.size() + " total");
                    ct.C0677b.a.o(context2);
                    return arrayList;
                }
                context = (android.content.Context) bVar.a;
                Ky.f0.n(objG);
            }
            java.util.List list4 = (java.util.List) objG;
            ct.C0677b c0677b2 = ct.C0677b.a;
            android.content.Context applicationContext2 = context.getApplicationContext();
            kotlin.jvm.internal.K.o(applicationContext2, "getApplicationContext(...)");
            bVar.a = context;
            bVar.b = list4;
            bVar.e = 2;
            java.lang.Object objQ = c0677b2.q(applicationContext2, bVar);
            if (objQ == objL) {
                return objL;
            }
            context2 = context;
            list = list4;
            objG = objQ;
            java.util.List<com.mihoyo.reactlibrary.bean.MHYDownLoadInfo> list22 = (java.util.List) objG;
            java.util.ArrayList arrayList3 = new java.util.ArrayList();
            arrayList3.addAll(list);
            java.util.List list32 = list;
            java.util.ArrayList arrayList22 = new java.util.ArrayList(Ny.I.b0(list32, 10));
            it = list32.iterator();
            while (it.hasNext()) {
            }
            java.util.Set setD62 = Ny.S.d6(arrayList22);
            while (r11.hasNext()) {
            }
            int size2 = arrayList3.size() - list.size();
            Vs.b.a.a(b, "Bundle info merged (suspend): " + list.size() + " from files + " + size2 + " new from assets = " + arrayList3.size() + " total");
            ct.C0677b.a.o(context2);
            return arrayList3;
        } catch (java.lang.Exception e) {
            Vs.b.a.b(b, "Failed to get current bundle info (suspend): " + e.getMessage());
            return Ny.H.H();
        }
    }

    @D60.l
    public final com.mihoyo.reactlibrary.bean.MHYDownLoadInfo e(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "bundleName");
        kotlin.jvm.internal.K.p(str2, "url");
        kotlin.jvm.internal.K.p(str3, "version");
        kotlin.jvm.internal.K.p(str4, "sha1");
        return ct.C0677b.a.t(context, str, str2, str3, str4);
    }

    public final boolean f(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "bundleName");
        return dt.C0742c.a.s(str);
    }

    public final void g() {
        W00.U.e(c, "MHYReactBundleUpdateManager shutdown", (java.lang.Throwable) null, 2, (java.lang.Object) null);
        dt.C0742c.a.x();
        ct.C0677b.a.E();
        Vs.b.a.a(b, "MHYReactBundleUpdateManager shutdown");
    }

    public final void h(@D60.l android.content.Context context, @D60.l java.util.List<com.mihoyo.reactlibrary.bean.MHYDownLoadInfo> list) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(list, "downLoadInfos");
        et.s.a.t(list);
        W00.i.e(c, (Wy.j) null, (W00.V) null, new et.t.c(list, context, null), 3, (java.lang.Object) null);
    }

    public final void i(@D60.l android.content.Context context, @D60.l java.util.Map<java.lang.String, java.lang.String> map, @D60.l kotlin.jvm.functions.Function1<? super java.util.List<java.lang.String>, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(map, "bundleSha1Map");
        kotlin.jvm.internal.K.p(function1, Mt.a.b);
        W00.i.e(c, (Wy.j) null, (W00.V) null, new et.t.d(context, map, function1, null), 3, (java.lang.Object) null);
    }
}
