package nt;

/* renamed from: nt.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1216e implements xt.a {

    @D60.l
    public final kotlin.Lazy a = Ky.G.c(nt.C1216e.a.d);

    /* renamed from: nt.e$a */
    public static final class a extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<nt.f> {
        public static final nt.C1216e.a d = new nt.C1216e.a();

        public a() {
            super(0);
        }

        @D60.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final nt.f invoke() {
            return new nt.f();
        }
    }

    @Zy.f(c = "com.mihoyo.router.core.HoYoRouterDelegate$navigate$$inlined$runOnMain$1", f = "HoYoRouterDelegate.kt", i = {0}, l = {108, 111}, m = "invokeSuspend", n = {"$this$navigate_u24lambda_u2d0"}, s = {"L$0"})
    /* renamed from: nt.e$b */
    public static final class b extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public /* synthetic */ java.lang.Object b;
        public final /* synthetic */ nt.C1216e c;
        public final /* synthetic */ android.content.Context d;
        public final /* synthetic */ yt.d e;
        public final /* synthetic */ java.lang.String f;
        public final /* synthetic */ lz.n g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Wy.f fVar, nt.C1216e c1216e, android.content.Context context, yt.d dVar, java.lang.String str, lz.n nVar) {
            super(2, fVar);
            this.c = c1216e;
            this.d = context;
            this.e = dVar;
            this.f = str;
            this.g = nVar;
        }

        @D60.l
        public final Wy.f<Ky.N0> create(@D60.m java.lang.Object obj, @D60.l Wy.f<?> fVar) {
            nt.C1216e.b bVar = new nt.C1216e.b(fVar, this.c, this.d, this.e, this.f, this.g);
            bVar.b = obj;
            return bVar;
        }

        @D60.m
        public final java.lang.Object invoke(@D60.l W00.T t, @D60.m Wy.f<? super Ky.N0> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        @D60.m
        public final java.lang.Object invokeSuspend(@D60.l java.lang.Object obj) throws yt.f {
            W00.T t;
            java.lang.Object objL = Yy.d.l();
            int i = this.a;
            if (i == 0) {
                Ky.f0.n(obj);
                t = (W00.T) this.b;
                ot.C1416a c1416aA = ot.C1416a.f.a(this.c.o(), this.d, this.e, this.f, null);
                this.b = t;
                this.a = 1;
                obj = c1416aA.b(this);
                if (obj == objL) {
                    return objL;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ky.f0.n(obj);
                    return Ky.N0.a;
                }
                t = (W00.T) this.b;
                Ky.f0.n(obj);
            }
            yt.e eVar = (yt.e) obj;
            lz.n nVar = this.g;
            if (nVar != null) {
                this.b = null;
                this.a = 2;
                if (nVar.invoke(t, eVar, this) == objL) {
                    return objL;
                }
            }
            return Ky.N0.a;
        }
    }

    @Zy.f(c = "com.mihoyo.router.core.HoYoRouterDelegate$navigateWithResult$$inlined$runOnMain$1", f = "HoYoRouterDelegate.kt", i = {0}, l = {114, 123}, m = "invokeSuspend", n = {"$this$navigateWithResult_u24lambda_u2d1"}, s = {"L$0"})
    /* renamed from: nt.e$c */
    public static final class c extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public /* synthetic */ java.lang.Object b;
        public final /* synthetic */ nt.C1216e c;
        public final /* synthetic */ android.content.Context d;
        public final /* synthetic */ yt.d e;
        public final /* synthetic */ java.lang.String f;
        public final /* synthetic */ g.a g;
        public final /* synthetic */ lz.n h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Wy.f fVar, nt.C1216e c1216e, android.content.Context context, yt.d dVar, java.lang.String str, g.a aVar, lz.n nVar) {
            super(2, fVar);
            this.c = c1216e;
            this.d = context;
            this.e = dVar;
            this.f = str;
            this.g = aVar;
            this.h = nVar;
        }

        @D60.l
        public final Wy.f<Ky.N0> create(@D60.m java.lang.Object obj, @D60.l Wy.f<?> fVar) {
            nt.C1216e.c cVar = new nt.C1216e.c(fVar, this.c, this.d, this.e, this.f, this.g, this.h);
            cVar.b = obj;
            return cVar;
        }

        @D60.m
        public final java.lang.Object invoke(@D60.l W00.T t, @D60.m Wy.f<? super Ky.N0> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        @D60.m
        public final java.lang.Object invokeSuspend(@D60.l java.lang.Object obj) throws yt.f {
            W00.T t;
            java.lang.Object objL = Yy.d.l();
            int i = this.a;
            if (i == 0) {
                Ky.f0.n(obj);
                t = (W00.T) this.b;
                ot.C1416a c1416aA = ot.C1416a.f.a(this.c.o(), this.d, this.e, this.f, this.g);
                this.b = t;
                this.a = 1;
                obj = c1416aA.b(this);
                if (obj == objL) {
                    return objL;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ky.f0.n(obj);
                    return Ky.N0.a;
                }
                t = (W00.T) this.b;
                Ky.f0.n(obj);
            }
            yt.e eVar = (yt.e) obj;
            lz.n nVar = this.h;
            if (nVar != null) {
                this.b = null;
                this.a = 2;
                if (nVar.invoke(t, eVar, this) == objL) {
                    return objL;
                }
            }
            return Ky.N0.a;
        }
    }

    @Zy.f(c = "com.mihoyo.router.core.HoYoRouterDelegate$runOnMain$1", f = "HoYoRouterDelegate.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: nt.e$d */
    public static final class d extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public /* synthetic */ java.lang.Object b;
        public final /* synthetic */ kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(kotlin.jvm.functions.Function2<? super W00.T, ? super Wy.f<? super Ky.N0>, ? extends java.lang.Object> function2, Wy.f<? super nt.C1216e.d> fVar) {
            super(2, fVar);
            this.c = function2;
        }

        @D60.m
        public final java.lang.Object b(@D60.l java.lang.Object obj) {
            this.c.invoke((W00.T) this.b, this);
            return Ky.N0.a;
        }

        @D60.l
        public final Wy.f<Ky.N0> create(@D60.m java.lang.Object obj, @D60.l Wy.f<?> fVar) {
            nt.C1216e.d dVar = new nt.C1216e.d(this.c, fVar);
            dVar.b = obj;
            return dVar;
        }

        @D60.m
        public final java.lang.Object invoke(@D60.l W00.T t, @D60.m Wy.f<? super Ky.N0> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        @D60.m
        public final java.lang.Object invokeSuspend(@D60.l java.lang.Object obj) {
            java.lang.Object objL = Yy.d.l();
            int i = this.a;
            if (i == 0) {
                Ky.f0.n(obj);
                W00.T t = (W00.T) this.b;
                kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> function2 = this.c;
                this.a = 1;
                if (function2.invoke(t, this) == objL) {
                    return objL;
                }
            } else {
                if (i != 1) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ky.f0.n(obj);
            }
            return Ky.N0.a;
        }
    }

    @Override // xt.a
    public <T> void a(@D60.l yt.p pVar, @D60.l javax.inject.Provider<? extends T> provider) {
        kotlin.jvm.internal.K.p(pVar, "serviceMeta");
        kotlin.jvm.internal.K.p(provider, "serviceProvider");
        o().a(pVar, provider);
    }

    @Override // xt.a
    public void b(int i) {
        o().b(i);
    }

    @Override // xt.a
    public void c(@D60.l yt.h hVar, @D60.l yt.a aVar) {
        kotlin.jvm.internal.K.p(hVar, "bootStrapV2");
        kotlin.jvm.internal.K.p(aVar, "meta");
        o().c(hVar, aVar);
    }

    @Override // xt.a
    public void d(@D60.l java.lang.Class<? extends yt.g> cls, @D60.l yt.q qVar) {
        kotlin.jvm.internal.K.p(cls, "bootStrap");
        kotlin.jvm.internal.K.p(qVar, "taskMeta");
        o().d(cls, qVar);
    }

    @Override // xt.a
    public void e(@D60.l java.lang.String str, @D60.l yt.o oVar) {
        kotlin.jvm.internal.K.p(str, "moduleName");
        kotlin.jvm.internal.K.p(oVar, "routeMeta");
        o().e(str, oVar);
    }

    @Override // xt.a
    public void f(@D60.l android.app.Application application) {
        kotlin.jvm.internal.K.p(application, "app");
        o().f(application);
    }

    @Override // xt.a
    public void g() {
        o().g();
    }

    @Override // xt.a
    @D60.m
    public <T> T h(@D60.l java.lang.Class<T> cls, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(cls, "serviceClazz");
        kotlin.jvm.internal.K.p(str, "name");
        return (T) o().h(cls, str);
    }

    @Override // xt.a
    public void i() {
        o().i();
    }

    @Override // xt.a
    @D60.m
    public <T> java.util.Set<T> j(@D60.l java.lang.Class<T> cls) {
        kotlin.jvm.internal.K.p(cls, "serviceClazz");
        return o().j(cls);
    }

    @Override // xt.a
    public void k(@D60.l android.app.Application application) {
        kotlin.jvm.internal.K.p(application, "app");
        o().k(application);
    }

    @Override // xt.a
    public void l(@D60.l android.content.Context context, @D60.l yt.d dVar, @D60.l java.lang.String str, @D60.m lz.n<? super W00.T, ? super yt.e, ? super Wy.f<? super Ky.N0>, ? extends java.lang.Object> nVar, @D60.l g.a<androidx.activity.result.ActivityResult> aVar) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(dVar, "routeRequest");
        kotlin.jvm.internal.K.p(str, "moduleName");
        kotlin.jvm.internal.K.p(aVar, "activityResultCallback");
        W00.T tA = nt.C1214c.a(context);
        if (tA == null) {
            tA = nt.j.b();
        }
        W00.i.e(tA, W00.m0.e().R0(), (W00.V) null, new nt.C1216e.c(null, this, context, dVar, str, aVar, nVar), 2, (java.lang.Object) null);
    }

    @Override // xt.a
    public void m(@D60.l android.content.Context context, @D60.l yt.d dVar, @D60.l java.lang.String str, @D60.m lz.n<? super W00.T, ? super yt.e, ? super Wy.f<? super Ky.N0>, ? extends java.lang.Object> nVar) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(dVar, "routeRequest");
        kotlin.jvm.internal.K.p(str, "moduleName");
        W00.T tA = nt.C1214c.a(context);
        if (tA == null) {
            tA = nt.j.b();
        }
        W00.i.e(tA, W00.m0.e().R0(), (W00.V) null, new nt.C1216e.b(null, this, context, dVar, str, nVar), 2, (java.lang.Object) null);
    }

    public final nt.f o() {
        return (nt.f) this.a.getValue();
    }

    public final void p(android.content.Context context, kotlin.jvm.functions.Function2<? super W00.T, ? super Wy.f<? super Ky.N0>, ? extends java.lang.Object> function2) {
        W00.T tA = nt.C1214c.a(context);
        if (tA == null) {
            tA = nt.j.b();
        }
        W00.i.e(tA, W00.m0.e().R0(), (W00.V) null, new nt.C1216e.d(function2, null), 2, (java.lang.Object) null);
    }
}
