package ct;

@kotlin.jvm.internal.r0({"SMAP\nMHYConfigFileManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MHYConfigFileManager.kt\ncom/mihoyo/reactlibrary/file/MHYConfigFileManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,766:1\n1#2:767\n32#3,2:768\n32#3,2:775\n32#3,2:777\n3829#4:770\n4344#4,2:771\n13409#4,2:785\n13409#4,2:787\n1863#5,2:773\n1863#5,2:779\n1863#5,2:789\n216#6,2:781\n216#6,2:783\n*S KotlinDebug\n*F\n+ 1 MHYConfigFileManager.kt\ncom/mihoyo/reactlibrary/file/MHYConfigFileManager\n*L\n117#1:768,2\n189#1:775,2\n269#1:777,2\n158#1:770\n158#1:771,2\n662#1:785,2\n687#1:787,2\n165#1:773,2\n277#1:779,2\n739#1:789,2\n398#1:781,2\n404#1:783,2\n*E\n"})
/* renamed from: ct.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0677b {

    @D60.l
    public static final ct.C0677b a = new ct.C0677b();

    @D60.l
    public static final java.lang.String b = "MHYConfigFileManager";

    @D60.l
    public static final java.lang.String c = "rncache";

    @D60.l
    public static final java.lang.String d = "index.android.bundle";

    @D60.l
    public static final java.lang.String e = "base.android.bundle";

    @D60.l
    public static final java.lang.String f = "rncache-split";

    @D60.l
    public static final java.lang.String g = "rncache-split/rn-config.json";

    @D60.l
    public static final java.lang.String h = "assets://rncache-split/base.android.bundle";

    @D60.m
    public static W00.T i;

    @Zy.f(c = "com.mihoyo.reactlibrary.file.MHYConfigFileManager$batchVerifyAndDeleteBundlesIfMismatch$1", f = "MHYConfigFileManager.kt", i = {}, l = {org.apache.commons.compress.archivers.zip.InterfaceC1277y.y4}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: ct.b$a */
    public static final class a extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ android.content.Context b;
        public final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> c;
        public final /* synthetic */ lz.n<java.lang.Boolean, java.util.List<java.lang.String>, java.lang.String, Ky.N0> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(android.content.Context context, java.util.Map<java.lang.String, java.lang.String> map, lz.n<? super java.lang.Boolean, ? super java.util.List<java.lang.String>, ? super java.lang.String, Ky.N0> nVar, Wy.f<? super ct.C0677b.a> fVar) {
            super(2, fVar);
            this.b = context;
            this.c = map;
            this.d = nVar;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new ct.C0677b.a(this.b, this.c, this.d, fVar);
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
                    ct.C0677b c0677b = ct.C0677b.a;
                    android.content.Context context = this.b;
                    java.util.Map<java.lang.String, java.lang.String> map = this.c;
                    this.a = 1;
                    obj = c0677b.k(context, map, this);
                    if (obj == objL) {
                        return objL;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ky.f0.n(obj);
                }
                this.d.invoke(Zy.b.a(true), (java.util.List) obj, (java.lang.Object) null);
            } catch (java.lang.Exception e) {
                Vs.b.a.b(ct.C0677b.b, "Batch verify and delete bundles failed: " + e.getMessage());
                this.d.invoke(Zy.b.a(false), (java.lang.Object) null, e.getMessage());
            }
            return Ky.N0.a;
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.file.MHYConfigFileManager$batchVerifyAndDeleteBundlesIfMismatchInternal$2", f = "MHYConfigFileManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @kotlin.jvm.internal.r0({"SMAP\nMHYConfigFileManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MHYConfigFileManager.kt\ncom/mihoyo/reactlibrary/file/MHYConfigFileManager$batchVerifyAndDeleteBundlesIfMismatchInternal$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,766:1\n216#2,2:767\n*S KotlinDebug\n*F\n+ 1 MHYConfigFileManager.kt\ncom/mihoyo/reactlibrary/file/MHYConfigFileManager$batchVerifyAndDeleteBundlesIfMismatchInternal$2\n*L\n607#1:767,2\n*E\n"})
    /* renamed from: ct.b$b, reason: collision with other inner class name */
    public static final class C0119b extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super java.util.List<? extends java.lang.String>>, java.lang.Object> {
        public int a;
        public final /* synthetic */ android.content.Context b;
        public final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0119b(android.content.Context context, java.util.Map<java.lang.String, java.lang.String> map, Wy.f<? super ct.C0677b.C0119b> fVar) {
            super(2, fVar);
            this.b = context;
            this.c = map;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new ct.C0677b.C0119b(this.b, this.c, fVar);
        }

        public final java.lang.Object invoke(W00.T t, Wy.f<? super java.util.List<java.lang.String>> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            Yy.d.l();
            if (this.a != 0) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ky.f0.n(obj);
            java.io.File file = new java.io.File(this.b.getFilesDir(), "rncache-split");
            if (!file.exists()) {
                Vs.b.a.a(ct.C0677b.b, "Cache directory does not exist: " + file.getAbsolutePath());
                return Ny.H.H();
            }
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : this.c.entrySet()) {
                java.lang.String key = entry.getKey();
                java.lang.String value = entry.getValue();
                try {
                    java.io.File file2 = new java.io.File(file, key);
                    if (file2.exists()) {
                        java.io.File file3 = new java.io.File(file2, ct.C0677b.d);
                        if (file3.exists()) {
                            ct.C0677b c0677b = ct.C0677b.a;
                            java.lang.String strM = c0677b.m(file3);
                            Vs.b bVar = Vs.b.a;
                            bVar.a(ct.C0677b.b, "Bundle " + key + " - Expected SHA1: " + value + ", Actual SHA1: " + strM);
                            if (kotlin.jvm.internal.K.g(strM, value)) {
                                bVar.a(ct.C0677b.b, "SHA1 match for bundle " + key);
                            } else {
                                bVar.a(ct.C0677b.b, "SHA1 mismatch for bundle " + key + ", deleting directory");
                                c0677b.p(file2);
                                Zy.b.a(arrayList.add(key));
                            }
                        } else {
                            Vs.b.a.a(ct.C0677b.b, "Bundle file does not exist: " + file3.getAbsolutePath());
                            ct.C0677b.a.p(file2);
                            arrayList.add(key);
                        }
                    } else {
                        Vs.b.a.a(ct.C0677b.b, "Bundle directory does not exist: " + file2.getAbsolutePath());
                    }
                } catch (java.lang.Exception e) {
                    Vs.b.a.b(ct.C0677b.b, "Error processing bundle " + key + ": " + e.getMessage());
                }
            }
            if (!arrayList.isEmpty()) {
                ct.C0677b.a.B(this.b, arrayList);
            }
            Vs.b.a.a(ct.C0677b.b, "Batch verification completed. Deleted " + arrayList.size() + " bundles: " + arrayList);
            return arrayList;
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.file.MHYConfigFileManager$batchVerifyAndDeleteBundlesIfMismatchSuspend$2$1", f = "MHYConfigFileManager.kt", i = {}, l = {533}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: ct.b$c */
    public static final class c extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ android.content.Context b;
        public final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> c;
        public final /* synthetic */ Wy.f<java.util.List<java.lang.String>> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(android.content.Context context, java.util.Map<java.lang.String, java.lang.String> map, Wy.f<? super java.util.List<java.lang.String>> fVar, Wy.f<? super ct.C0677b.c> fVar2) {
            super(2, fVar2);
            this.b = context;
            this.c = map;
            this.d = fVar;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new ct.C0677b.c(this.b, this.c, this.d, fVar);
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
                    ct.C0677b c0677b = ct.C0677b.a;
                    android.content.Context context = this.b;
                    java.util.Map<java.lang.String, java.lang.String> map = this.c;
                    this.a = 1;
                    obj = c0677b.k(context, map, this);
                    if (obj == objL) {
                        return objL;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ky.f0.n(obj);
                }
                Wy.f<java.util.List<java.lang.String>> fVar = this.d;
                Ky.e0.a aVar = Ky.e0.b;
                fVar.resumeWith(Ky.e0.b((java.util.List) obj));
            } catch (java.lang.Exception e) {
                Vs.b.a.b(ct.C0677b.b, "Batch verify and delete bundles failed: " + e.getMessage());
                Wy.f<java.util.List<java.lang.String>> fVar2 = this.d;
                Ky.e0.a aVar2 = Ky.e0.b;
                fVar2.resumeWith(Ky.e0.b(Ky.f0.a(e)));
            }
            return Ky.N0.a;
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.file.MHYConfigFileManager", f = "MHYConfigFileManager.kt", i = {0}, l = {97}, m = "syncBundleConfigWithLocalFiles$reactLibrary_release", n = {Mt.a.b}, s = {"L$0"})
    /* renamed from: ct.b$d */
    public static final class d extends Zy.d {
        public java.lang.Object a;
        public /* synthetic */ java.lang.Object b;
        public int d;

        public d(Wy.f<? super ct.C0677b.d> fVar) {
            super(fVar);
        }

        @D60.m
        public final java.lang.Object invokeSuspend(@D60.l java.lang.Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return ct.C0677b.this.F(null, null, this);
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.file.MHYConfigFileManager$updateBundleParam$1", f = "MHYConfigFileManager.kt", i = {}, l = {348}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: ct.b$e */
    public static final class e extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ android.content.Context b;
        public final /* synthetic */ java.lang.String c;
        public final /* synthetic */ java.lang.String d;
        public final /* synthetic */ java.lang.Object e;
        public final /* synthetic */ kotlin.jvm.functions.Function2<java.lang.Boolean, java.lang.String, Ky.N0> f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.Object obj, kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.String, Ky.N0> function2, Wy.f<? super ct.C0677b.e> fVar) {
            super(2, fVar);
            this.b = context;
            this.c = str;
            this.d = str2;
            this.e = obj;
            this.f = function2;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new ct.C0677b.e(this.b, this.c, this.d, this.e, this.f, fVar);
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
                    ct.C0677b c0677b = ct.C0677b.a;
                    android.content.Context context = this.b;
                    java.lang.String str = this.c;
                    java.lang.String str2 = this.d;
                    java.lang.Object obj2 = this.e;
                    this.a = 1;
                    obj = c0677b.K(context, str, str2, obj2, this);
                    if (obj == objL) {
                        return objL;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ky.f0.n(obj);
                }
                ((java.lang.Boolean) obj).booleanValue();
                this.f.invoke(Zy.b.a(true), (java.lang.Object) null);
            } catch (java.lang.Exception e) {
                Vs.b.a.b(ct.C0677b.b, "Update bundle param failed: " + e.getMessage());
                this.f.invoke(Zy.b.a(false), e.getMessage());
            }
            return Ky.N0.a;
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.file.MHYConfigFileManager$updateBundleParamInternal$2", f = "MHYConfigFileManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: ct.b$f */
    public static final class f extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super java.lang.Boolean>, java.lang.Object> {
        public int a;
        public final /* synthetic */ android.content.Context b;
        public final /* synthetic */ java.lang.String c;
        public final /* synthetic */ java.lang.String d;
        public final /* synthetic */ java.lang.Object e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.Object obj, Wy.f<? super ct.C0677b.f> fVar) {
            super(2, fVar);
            this.b = context;
            this.c = str;
            this.d = str2;
            this.e = obj;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new ct.C0677b.f(this.b, this.c, this.d, this.e, fVar);
        }

        public final java.lang.Object invoke(W00.T t, Wy.f<? super java.lang.Boolean> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        public final java.lang.Object invokeSuspend(java.lang.Object obj) throws org.json.JSONException {
            Yy.d.l();
            if (this.a != 0) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ky.f0.n(obj);
            java.lang.String strS = ct.C0677b.a.s(this.b);
            ct.C0678c c0678c = ct.C0678c.a;
            org.json.JSONObject jSONObjectF = c0678c.f(strS);
            if (jSONObjectF.has(this.c)) {
                jSONObjectF.getJSONObject(this.c).put(this.d, this.e);
            } else {
                org.json.JSONObject jSONObject = new org.json.JSONObject();
                jSONObject.put(this.d, this.e);
                jSONObjectF.put(this.c, jSONObject);
            }
            c0678c.p(strS, jSONObjectF);
            Vs.b.a.a(ct.C0677b.b, "Successfully updated bundle param: " + this.c + "." + this.d + " = " + this.e);
            return Zy.b.a(true);
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.file.MHYConfigFileManager$updateBundleParamSuspend$2$1", f = "MHYConfigFileManager.kt", i = {}, l = {373}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: ct.b$g */
    public static final class g extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ android.content.Context b;
        public final /* synthetic */ java.lang.String c;
        public final /* synthetic */ java.lang.String d;
        public final /* synthetic */ java.lang.Object e;
        public final /* synthetic */ Wy.f<java.lang.Boolean> f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.Object obj, Wy.f<? super java.lang.Boolean> fVar, Wy.f<? super ct.C0677b.g> fVar2) {
            super(2, fVar2);
            this.b = context;
            this.c = str;
            this.d = str2;
            this.e = obj;
            this.f = fVar;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new ct.C0677b.g(this.b, this.c, this.d, this.e, this.f, fVar);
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
                    ct.C0677b c0677b = ct.C0677b.a;
                    android.content.Context context = this.b;
                    java.lang.String str = this.c;
                    java.lang.String str2 = this.d;
                    java.lang.Object obj2 = this.e;
                    this.a = 1;
                    obj = c0677b.K(context, str, str2, obj2, this);
                    if (obj == objL) {
                        return objL;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ky.f0.n(obj);
                }
                ((java.lang.Boolean) obj).booleanValue();
                Wy.f<java.lang.Boolean> fVar = this.f;
                Ky.e0.a aVar = Ky.e0.b;
                fVar.resumeWith(Ky.e0.b(Zy.b.a(true)));
            } catch (java.lang.Exception e) {
                Vs.b.a.b(ct.C0677b.b, "Update bundle param failed: " + e.getMessage());
                Wy.f<java.lang.Boolean> fVar2 = this.f;
                Ky.e0.a aVar2 = Ky.e0.b;
                fVar2.resumeWith(Ky.e0.b(Ky.f0.a(e)));
            }
            return Ky.N0.a;
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.file.MHYConfigFileManager$verifyAndDeleteBundleIfMismatch$1", f = "MHYConfigFileManager.kt", i = {}, l = {464}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: ct.b$h */
    public static final class h extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ android.content.Context b;
        public final /* synthetic */ java.lang.String c;
        public final /* synthetic */ java.lang.String d;
        public final /* synthetic */ kotlin.jvm.functions.Function2<java.lang.Boolean, java.lang.String, Ky.N0> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(android.content.Context context, java.lang.String str, java.lang.String str2, kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.String, Ky.N0> function2, Wy.f<? super ct.C0677b.h> fVar) {
            super(2, fVar);
            this.b = context;
            this.c = str;
            this.d = str2;
            this.e = function2;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new ct.C0677b.h(this.b, this.c, this.d, this.e, fVar);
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
                    ct.C0677b c0677b = ct.C0677b.a;
                    android.content.Context context = this.b;
                    java.lang.String str = this.c;
                    java.lang.String str2 = this.d;
                    this.a = 1;
                    obj = c0677b.O(context, str, str2, this);
                    if (obj == objL) {
                        return objL;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ky.f0.n(obj);
                }
                ((java.lang.Boolean) obj).booleanValue();
                this.e.invoke(Zy.b.a(true), (java.lang.Object) null);
            } catch (java.lang.Exception e) {
                Vs.b.a.b(ct.C0677b.b, "Verify and delete bundle failed: " + e.getMessage());
                this.e.invoke(Zy.b.a(false), e.getMessage());
            }
            return Ky.N0.a;
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.file.MHYConfigFileManager$verifyAndDeleteBundleIfMismatchInternal$2", f = "MHYConfigFileManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: ct.b$i */
    public static final class i extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super java.lang.Boolean>, java.lang.Object> {
        public int a;
        public final /* synthetic */ android.content.Context b;
        public final /* synthetic */ java.lang.String c;
        public final /* synthetic */ java.lang.String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(android.content.Context context, java.lang.String str, java.lang.String str2, Wy.f<? super ct.C0677b.i> fVar) {
            super(2, fVar);
            this.b = context;
            this.c = str;
            this.d = str2;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new ct.C0677b.i(this.b, this.c, this.d, fVar);
        }

        public final java.lang.Object invoke(W00.T t, Wy.f<? super java.lang.Boolean> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        public final java.lang.Object invokeSuspend(java.lang.Object obj) throws java.security.NoSuchAlgorithmException {
            Yy.d.l();
            if (this.a != 0) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ky.f0.n(obj);
            java.io.File file = new java.io.File(this.b.getFilesDir(), "rncache-split");
            if (!file.exists()) {
                Vs.b.a.a(ct.C0677b.b, "Cache directory does not exist: " + file.getAbsolutePath());
                return Zy.b.a(true);
            }
            java.io.File file2 = new java.io.File(file, this.c);
            if (!file2.exists()) {
                Vs.b.a.a(ct.C0677b.b, "Bundle directory does not exist: " + file2.getAbsolutePath());
                return Zy.b.a(true);
            }
            java.io.File file3 = new java.io.File(file2, ct.C0677b.d);
            if (!file3.exists()) {
                Vs.b.a.a(ct.C0677b.b, "Bundle file does not exist: " + file3.getAbsolutePath());
                ct.C0677b.a.p(file2);
                return Zy.b.a(true);
            }
            ct.C0677b c0677b = ct.C0677b.a;
            java.lang.String strM = c0677b.m(file3);
            Vs.b bVar = Vs.b.a;
            bVar.a(ct.C0677b.b, "Bundle " + this.c + " - Expected SHA1: " + this.d + ", Actual SHA1: " + strM);
            if (kotlin.jvm.internal.K.g(strM, this.d)) {
                bVar.a(ct.C0677b.b, "SHA1 match for bundle " + this.c);
                return Zy.b.a(true);
            }
            bVar.b(ct.C0677b.b, "SHA1 mismatch for bundle " + this.c + ", deleting directory");
            c0677b.p(file2);
            c0677b.A(this.b, this.c);
            return Zy.b.a(true);
        }
    }

    @Zy.f(c = "com.mihoyo.reactlibrary.file.MHYConfigFileManager$verifyAndDeleteBundleIfMismatchSuspend$2$1", f = "MHYConfigFileManager.kt", i = {}, l = {488}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: ct.b$j */
    public static final class j extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ android.content.Context b;
        public final /* synthetic */ java.lang.String c;
        public final /* synthetic */ java.lang.String d;
        public final /* synthetic */ Wy.f<java.lang.Boolean> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(android.content.Context context, java.lang.String str, java.lang.String str2, Wy.f<? super java.lang.Boolean> fVar, Wy.f<? super ct.C0677b.j> fVar2) {
            super(2, fVar2);
            this.b = context;
            this.c = str;
            this.d = str2;
            this.e = fVar;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new ct.C0677b.j(this.b, this.c, this.d, this.e, fVar);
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
                    ct.C0677b c0677b = ct.C0677b.a;
                    android.content.Context context = this.b;
                    java.lang.String str = this.c;
                    java.lang.String str2 = this.d;
                    this.a = 1;
                    obj = c0677b.O(context, str, str2, this);
                    if (obj == objL) {
                        return objL;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ky.f0.n(obj);
                }
                ((java.lang.Boolean) obj).booleanValue();
                Wy.f<java.lang.Boolean> fVar = this.e;
                Ky.e0.a aVar = Ky.e0.b;
                fVar.resumeWith(Ky.e0.b(Zy.b.a(true)));
            } catch (java.lang.Exception e) {
                Vs.b.a.b(ct.C0677b.b, "Verify and delete bundle failed: " + e.getMessage());
                Wy.f<java.lang.Boolean> fVar2 = this.e;
                Ky.e0.a aVar2 = Ky.e0.b;
                fVar2.resumeWith(Ky.e0.b(Ky.f0.a(e)));
            }
            return Ky.N0.a;
        }
    }

    public static final java.lang.CharSequence n(byte b2) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Byte.valueOf(b2)}, 1));
        kotlin.jvm.internal.K.o(str, "format(...)");
        return str;
    }

    public final void A(android.content.Context context, java.lang.String str) {
        try {
            java.lang.String strS = s(context);
            ct.C0678c c0678c = ct.C0678c.a;
            org.json.JSONObject jSONObjectF = c0678c.f(strS);
            if (jSONObjectF.has(str)) {
                jSONObjectF.remove(str);
                c0678c.p(strS, jSONObjectF);
                Vs.b.a.a(b, "Removed bundle config for: " + str);
            }
        } catch (java.lang.Exception e2) {
            Vs.b.a.b(b, "Failed to remove bundle config from file: " + e2.getMessage());
        }
    }

    public final void B(android.content.Context context, java.util.List<java.lang.String> list) {
        try {
            java.lang.String strS = s(context);
            org.json.JSONObject jSONObjectF = ct.C0678c.a.f(strS);
            int i2 = 0;
            for (java.lang.String str : list) {
                if (jSONObjectF.has(str)) {
                    jSONObjectF.remove(str);
                    i2++;
                }
            }
            if (i2 > 0) {
                ct.C0678c.a.p(strS, jSONObjectF);
                Vs.b.a.a(b, "Removed " + i2 + " bundle configs from file");
            }
        } catch (java.lang.Exception e2) {
            Vs.b.a.b(b, "Failed to remove bundle configs from file: " + e2.getMessage());
        }
    }

    public final void C(org.json.JSONObject jSONObject, java.util.Set<java.lang.String> set) {
        java.util.ArrayList<java.lang.String> arrayList = new java.util.ArrayList();
        java.util.Iterator<java.lang.String> itKeys = jSONObject.keys();
        kotlin.jvm.internal.K.o(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            java.lang.String next = itKeys.next();
            if (!set.contains(next)) {
                kotlin.jvm.internal.K.m(next);
                arrayList.add(next);
                Vs.b.a.a(b, "Marked bundle config for removal: " + next);
            }
        }
        for (java.lang.String str : arrayList) {
            jSONObject.remove(str);
            Vs.b.a.a(b, "Removed bundle config: " + str);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Vs.b.a.a(b, "Removed " + arrayList.size() + " invalid bundle configs");
    }

    public final void D(@D60.l W00.T t) {
        kotlin.jvm.internal.K.p(t, "coroutineScope");
        i = t;
    }

    public final void E() {
        W00.T t = i;
        if (t != null) {
            W00.U.e(t, "MHYConfigFileManager shutdown", (java.lang.Throwable) null, 2, (java.lang.Object) null);
        }
        Vs.b.a.a(b, "MHYConfigFileManager shutdown");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @D60.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object F(@D60.l android.content.Context context, @D60.l lz.n<? super java.lang.Boolean, ? super java.util.List<com.mihoyo.reactlibrary.bean.MHYDownLoadInfo>, ? super java.lang.String, Ky.N0> nVar, @D60.l Wy.f<? super Ky.N0> fVar) {
        ct.C0677b.d dVar;
        if (fVar instanceof ct.C0677b.d) {
            dVar = (ct.C0677b.d) fVar;
            int i2 = dVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.d = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new ct.C0677b.d(fVar);
            }
        }
        java.lang.Object objG = dVar.b;
        java.lang.Object objL = Yy.d.l();
        int i3 = dVar.d;
        try {
            if (i3 == 0) {
                Ky.f0.n(objG);
                dVar.a = nVar;
                dVar.d = 1;
                objG = G(context, dVar);
                if (objG == objL) {
                    return objL;
                }
            } else {
                if (i3 != 1) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                nVar = (lz.n) dVar.a;
                Ky.f0.n(objG);
            }
            nVar.invoke(Zy.b.a(true), (java.util.List) objG, (java.lang.Object) null);
        } catch (java.lang.Exception e2) {
            Vs.b.a.b(b, "Sync bundle config with local files failed: " + e2.getMessage());
            nVar.invoke(Zy.b.a(false), (java.lang.Object) null, e2.getMessage());
        }
        return Ky.N0.a;
    }

    @D60.m
    public final java.lang.Object G(@D60.l android.content.Context context, @D60.l Wy.f<? super java.util.List<com.mihoyo.reactlibrary.bean.MHYDownLoadInfo>> fVar) throws org.json.JSONException, java.security.NoSuchAlgorithmException {
        java.util.List<java.io.File> listH;
        java.io.File file = new java.io.File(context.getFilesDir(), "rncache-split");
        if (!file.exists()) {
            Vs.b.a.a(b, "Cache directory does not exist: " + file.getAbsolutePath());
            return Ny.H.H();
        }
        java.lang.String strS = s(context);
        org.json.JSONObject jSONObjectF = ct.C0678c.a.f(strS);
        if (jSONObjectF.length() == 0) {
            if (et.h.a.y() == 0) {
                p(file);
            }
            return Ny.H.H();
        }
        java.io.File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            listH = new java.util.ArrayList();
            for (java.io.File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    listH.add(file2);
                }
            }
        } else {
            listH = Ny.H.H();
        }
        Vs.b.a.a(b, "Found " + listH.size() + " bundle directories");
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        for (java.io.File file3 : listH) {
            java.lang.String name = file3.getName();
            java.io.File file4 = new java.io.File(file3, d);
            if (file4.exists()) {
                ct.C0677b c0677b = a;
                java.lang.String strM = c0677b.m(file4);
                Vs.b.a.a(b, "Bundle " + name + " sha1: " + strM);
                kotlin.jvm.internal.K.m(name);
                c0677b.M(jSONObjectF, name, strM);
                Zy.b.a(linkedHashSet.add(name));
            } else {
                ct.C0677b c0677b2 = a;
                kotlin.jvm.internal.K.m(file3);
                c0677b2.p(file3);
            }
        }
        C(jSONObjectF, linkedHashSet);
        ct.C0678c.a.p(strS, jSONObjectF);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<java.lang.String> itKeys = jSONObjectF.keys();
        kotlin.jvm.internal.K.o(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            java.lang.String next = itKeys.next();
            org.json.JSONObject jSONObject = jSONObjectF.getJSONObject(next);
            kotlin.jvm.internal.K.m(next);
            java.lang.String strOptString = jSONObject.optString("url", "");
            kotlin.jvm.internal.K.o(strOptString, "optString(...)");
            java.lang.String strOptString2 = jSONObject.optString("version", "");
            kotlin.jvm.internal.K.o(strOptString2, "optString(...)");
            java.lang.String strOptString3 = jSONObject.optString("sha1", "");
            kotlin.jvm.internal.K.o(strOptString3, "optString(...)");
            arrayList.add(new com.mihoyo.reactlibrary.bean.MHYDownLoadInfo(next, strOptString, strOptString2, strOptString3, null, null, 48, null));
        }
        Vs.b.a.a(b, "Successfully synced bundle config with local files, found " + arrayList.size() + " bundles");
        return arrayList;
    }

    public final boolean H(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "bundleName");
        kotlin.jvm.internal.K.p(map, "bundleConfig");
        try {
            return I(context, str, map);
        } catch (java.lang.Exception e2) {
            Vs.b.a.b(b, "Update bundle config failed: " + e2.getMessage());
            return false;
        }
    }

    public final boolean I(android.content.Context context, java.lang.String str, java.util.Map<java.lang.String, ? extends java.lang.Object> map) throws org.json.JSONException {
        java.lang.String strS = s(context);
        org.json.JSONObject jSONObjectF = ct.C0678c.a.f(strS);
        if (jSONObjectF.has(str)) {
            org.json.JSONObject jSONObject = jSONObjectF.getJSONObject(str);
            for (java.util.Map.Entry<java.lang.String, ? extends java.lang.Object> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        } else {
            org.json.JSONObject jSONObject2 = new org.json.JSONObject();
            for (java.util.Map.Entry<java.lang.String, ? extends java.lang.Object> entry2 : map.entrySet()) {
                jSONObject2.put(entry2.getKey(), entry2.getValue());
            }
            jSONObjectF.put(str, jSONObject2);
        }
        ct.C0678c.a.p(strS, jSONObjectF);
        Vs.b.a.a(b, "Successfully updated bundle config: " + str);
        return true;
    }

    public final void J(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.Object obj, @D60.l kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.String, Ky.N0> function2) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "bundleName");
        kotlin.jvm.internal.K.p(str2, "paramKey");
        kotlin.jvm.internal.K.p(obj, "paramValue");
        kotlin.jvm.internal.K.p(function2, Mt.a.b);
        W00.i.e(z(), (Wy.j) null, (W00.V) null, new ct.C0677b.e(context, str, str2, obj, function2, null), 3, (java.lang.Object) null);
    }

    public final java.lang.Object K(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.Object obj, Wy.f<? super java.lang.Boolean> fVar) {
        return W00.i.h(W00.m0.c(), new ct.C0677b.f(context, str, str2, obj, null), fVar);
    }

    @D60.m
    public final java.lang.Object L(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.Object obj, @D60.l Wy.f<? super java.lang.Boolean> fVar) {
        Wy.n nVar = new Wy.n(Yy.c.e(fVar));
        W00.i.e(a.z(), (Wy.j) null, (W00.V) null, new ct.C0677b.g(context, str, str2, obj, nVar, null), 3, (java.lang.Object) null);
        java.lang.Object objB = nVar.b();
        if (objB == Yy.d.l()) {
            Zy.h.c(fVar);
        }
        return objB;
    }

    public final void M(org.json.JSONObject jSONObject, java.lang.String str, java.lang.String str2) throws org.json.JSONException {
        if (jSONObject.has(str)) {
            jSONObject.getJSONObject(str).put("sha1", str2);
            return;
        }
        org.json.JSONObject jSONObject2 = new org.json.JSONObject();
        jSONObject2.put("sha1", str2);
        jSONObject2.put("url", "");
        jSONObject2.put("version", "");
        jSONObject.put(str, jSONObject2);
    }

    public final void N(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.String, Ky.N0> function2) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "bundleName");
        kotlin.jvm.internal.K.p(str2, "expectedSha1");
        kotlin.jvm.internal.K.p(function2, Mt.a.b);
        W00.i.e(z(), (Wy.j) null, (W00.V) null, new ct.C0677b.h(context, str, str2, function2, null), 3, (java.lang.Object) null);
    }

    public final java.lang.Object O(android.content.Context context, java.lang.String str, java.lang.String str2, Wy.f<? super java.lang.Boolean> fVar) {
        return W00.i.h(W00.m0.c(), new ct.C0677b.i(context, str, str2, null), fVar);
    }

    @D60.m
    public final java.lang.Object P(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l Wy.f<? super java.lang.Boolean> fVar) {
        Wy.n nVar = new Wy.n(Yy.c.e(fVar));
        W00.i.e(a.z(), (Wy.j) null, (W00.V) null, new ct.C0677b.j(context, str, str2, nVar, null), 3, (java.lang.Object) null);
        java.lang.Object objB = nVar.b();
        if (objB == Yy.d.l()) {
            Zy.h.c(fVar);
        }
        return objB;
    }

    public final void j(@D60.l android.content.Context context, @D60.l java.util.Map<java.lang.String, java.lang.String> map, @D60.l lz.n<? super java.lang.Boolean, ? super java.util.List<java.lang.String>, ? super java.lang.String, Ky.N0> nVar) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(map, "bundleSha1Map");
        kotlin.jvm.internal.K.p(nVar, Mt.a.b);
        W00.i.e(z(), (Wy.j) null, (W00.V) null, new ct.C0677b.a(context, map, nVar, null), 3, (java.lang.Object) null);
    }

    public final java.lang.Object k(android.content.Context context, java.util.Map<java.lang.String, java.lang.String> map, Wy.f<? super java.util.List<java.lang.String>> fVar) {
        return W00.i.h(W00.m0.c(), new ct.C0677b.C0119b(context, map, null), fVar);
    }

    @D60.m
    public final java.lang.Object l(@D60.l android.content.Context context, @D60.l java.util.Map<java.lang.String, java.lang.String> map, @D60.l Wy.f<? super java.util.List<java.lang.String>> fVar) {
        Wy.n nVar = new Wy.n(Yy.c.e(fVar));
        W00.i.e(a.z(), (Wy.j) null, (W00.V) null, new ct.C0677b.c(context, map, nVar, null), 3, (java.lang.Object) null);
        java.lang.Object objB = nVar.b();
        if (objB == Yy.d.l()) {
            Zy.h.c(fVar);
        }
        return objB;
    }

    public final java.lang.String m(java.io.File file) throws java.security.NoSuchAlgorithmException {
        try {
            java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance(e60.C0805v.a);
            byte[] bArr = new byte[8192];
            java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
            while (true) {
                try {
                    int i2 = fileInputStream.read(bArr);
                    if (i2 == -1) {
                        Ky.N0 n0 = Ky.N0.a;
                        fz.c.a(fileInputStream, (java.lang.Throwable) null);
                        byte[] bArrDigest = messageDigest.digest();
                        kotlin.jvm.internal.K.m(bArrDigest);
                        return Ny.A.oh(bArrDigest, "", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: ct.a
                            public final java.lang.Object invoke(java.lang.Object obj) {
                                return ct.C0677b.n(((java.lang.Byte) obj).byteValue());
                            }
                        }, 30, (java.lang.Object) null);
                    }
                    messageDigest.update(bArr, 0, i2);
                } finally {
                }
            }
        } catch (java.lang.Exception e2) {
            Vs.b.a.b(b, "Failed to calculate SHA1 for " + file.getAbsolutePath() + ": " + e2.getMessage());
            return "";
        }
    }

    public final void o(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        java.io.File file = new java.io.File(context.getFilesDir(), c);
        try {
            if (file.exists()) {
                java.io.File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (java.io.File file2 : fileArrListFiles) {
                        if (file2.isFile()) {
                            file2.delete();
                        } else if (file2.isDirectory()) {
                            ct.C0677b c0677b = a;
                            kotlin.jvm.internal.K.m(file2);
                            c0677b.p(file2);
                        }
                    }
                }
                file.delete();
                Vs.b.a.a(b, "Successfully deleted bundle directory: " + file.getAbsolutePath());
            }
        } catch (java.lang.Exception e2) {
            Vs.b.a.b(b, "Failed to delete bundle directory " + file.getAbsolutePath() + ": " + e2.getMessage());
        }
    }

    public final void p(java.io.File file) {
        try {
            if (file.exists()) {
                java.io.File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (java.io.File file2 : fileArrListFiles) {
                        if (file2.isFile()) {
                            file2.delete();
                        } else if (file2.isDirectory()) {
                            ct.C0677b c0677b = a;
                            kotlin.jvm.internal.K.m(file2);
                            c0677b.p(file2);
                        }
                    }
                }
                file.delete();
                Vs.b.a.a(b, "Successfully deleted bundle directory: " + file.getAbsolutePath());
            }
        } catch (java.lang.Exception e2) {
            Vs.b.a.b(b, "Failed to delete bundle directory " + file.getAbsolutePath() + ": " + e2.getMessage());
        }
    }

    @D60.m
    public final java.lang.Object q(@D60.l android.content.Context context, @D60.l Wy.f<? super java.util.List<com.mihoyo.reactlibrary.bean.MHYDownLoadInfo>> fVar) throws org.json.JSONException, java.io.IOException {
        try {
            java.io.InputStream inputStreamOpen = context.getAssets().open(g);
            try {
                kotlin.jvm.internal.K.m(inputStreamOpen);
                java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(inputStreamOpen, JA.g.b), 8192);
                try {
                    java.lang.String strM = fz.B.m(bufferedReader);
                    fz.c.a(bufferedReader, (java.lang.Throwable) null);
                    fz.c.a(inputStreamOpen, (java.lang.Throwable) null);
                    org.json.JSONObject jSONObject = new org.json.JSONObject(strM);
                    java.util.ArrayList arrayList = new java.util.ArrayList();
                    java.util.Iterator<java.lang.String> itKeys = jSONObject.keys();
                    kotlin.jvm.internal.K.o(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        java.lang.String next = itKeys.next();
                        org.json.JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                        ct.C0677b c0677b = a;
                        kotlin.jvm.internal.K.m(next);
                        java.lang.String strOptString = jSONObject2.optString("url", "");
                        kotlin.jvm.internal.K.o(strOptString, "optString(...)");
                        java.lang.String strOptString2 = jSONObject2.optString("version", "");
                        kotlin.jvm.internal.K.o(strOptString2, "optString(...)");
                        java.lang.String strOptString3 = jSONObject2.optString("sha1", "");
                        kotlin.jvm.internal.K.o(strOptString3, "optString(...)");
                        arrayList.add(c0677b.t(context, next, strOptString, strOptString2, strOptString3));
                    }
                    Vs.b.a.a(b, "Successfully read " + arrayList.size() + " bundle configs from assets");
                    return arrayList;
                } finally {
                }
            } finally {
            }
        } catch (java.lang.Exception e2) {
            Vs.b.a.b(b, "Failed to read bundle config from assets: " + e2.getMessage());
            return Ny.H.H();
        }
    }

    @D60.m
    public final java.lang.String r(@D60.l android.content.Context context, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "bundleName");
        java.io.File fileW = w(context, str);
        if (fileW == null) {
            return null;
        }
        java.io.File file = new java.io.File(fileW, d);
        if (file.exists()) {
            Vs.b.a.a(b, "Config file exists: " + file.getAbsolutePath());
            return file.getAbsolutePath();
        }
        Vs.b.a.a(b, "Bundle file does not exist: " + file.getAbsolutePath() + " fallback to asset");
        return null;
    }

    public final java.lang.String s(android.content.Context context) {
        java.lang.String absolutePath = new java.io.File(context.getFilesDir(), g).getAbsolutePath();
        kotlin.jvm.internal.K.o(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    @D60.l
    public final com.mihoyo.reactlibrary.bean.MHYDownLoadInfo t(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "bundleName");
        kotlin.jvm.internal.K.p(str2, "url");
        kotlin.jvm.internal.K.p(str3, "version");
        kotlin.jvm.internal.K.p(str4, "sha1");
        return new com.mihoyo.reactlibrary.bean.MHYDownLoadInfo(str, str2, str3, str4, null, null, 48, null);
    }

    @D60.l
    public final java.lang.String u(@D60.l android.content.Context context, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "bundleName");
        return context.getFilesDir() + "/rncache-split/" + str;
    }

    @D60.l
    public final java.lang.String v(@D60.l java.lang.String str, @D60.m java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "bundleName");
        if (str2 == null || str2.length() == 0) {
            str2 = null;
        }
        if (str2 != null) {
            return str2;
        }
        return "rncache-split/" + str + "/index.android.bundle";
    }

    @D60.m
    public final java.io.File w(@D60.l android.content.Context context, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "bundleName");
        java.io.File file = new java.io.File(context.getFilesDir(), "rncache-split/" + str);
        if (file.exists()) {
            Vs.b.a.a(b, "Bundle cache directory exists: " + file.getAbsolutePath());
            return file;
        }
        Vs.b.a.a(b, "Bundle cache directory does not exist: " + file.getAbsolutePath());
        return null;
    }

    @D60.l
    public final java.lang.String x(@D60.l android.content.Context context, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "bundleName");
        return "asset:/rncache-split/" + str + "/res";
    }

    @D60.l
    public final java.lang.String y(@D60.l android.content.Context context, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "bundleName");
        return "file://" + context.getFilesDir() + "/rncache-split/" + str + "/res";
    }

    public final W00.T z() {
        W00.T t = i;
        if (t != null) {
            return t;
        }
        W00.T tA = W00.U.a(W00.m0.c().E1(W00.r1.c((W00.Q0) null, 1, (java.lang.Object) null)));
        i = tA;
        return tA;
    }
}
