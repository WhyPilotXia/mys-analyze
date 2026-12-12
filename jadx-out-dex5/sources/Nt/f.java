package nt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f implements nt.h, nt.g, wt.g, wt.f, wt.i, wt.d, wt.e {

    @D60.l
    public final kotlin.Lazy a = Ky.G.c(nt.f.g.d);

    @D60.l
    public final kotlin.Lazy b = Ky.G.c(nt.f.h.d);

    @D60.l
    public final kotlin.Lazy c = Ky.G.c(nt.f.i.d);

    @D60.l
    public final kotlin.Lazy d = Ky.G.c(nt.f.j.d);

    @D60.l
    public final kotlin.Lazy e = Ky.G.c(new nt.f.c());

    @D60.l
    public final kotlin.Lazy f = Ky.G.c(nt.f.b.d);
    public android.app.Application g;
    public W00.N h;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[yt.m.values().length];
            iArr[yt.m.MAIN.ordinal()] = 1;
            iArr[yt.m.BACKGROUND.ordinal()] = 2;
            a = iArr;
        }
    }

    public static final class b extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<ut.c> {
        public static final nt.f.b d = new nt.f.b();

        public b() {
            super(0);
        }

        @D60.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ut.c invoke() {
            return new ut.c();
        }
    }

    public static final class c extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<wt.C1853c> {
        public c() {
            super(0);
        }

        @D60.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final wt.C1853c invoke() {
            nt.f fVar = nt.f.this;
            nt.C1213b c1213bA = nt.C1215d.a.a();
            return new wt.C1853c(fVar, c1213bA != null ? c1213bA.d() : null);
        }
    }

    @Zy.f(c = "com.mihoyo.router.core.HoYoRouterHandler$doDelayTasks$lambda-7$$inlined$wrapInBackground$1", f = "HoYoRouterHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ yt.g b;
        public final /* synthetic */ nt.f c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Wy.f fVar, yt.g gVar, nt.f fVar2) {
            super(2, fVar);
            this.b = gVar;
            this.c = fVar2;
        }

        @D60.l
        public final Wy.f<Ky.N0> create(@D60.m java.lang.Object obj, @D60.l Wy.f<?> fVar) {
            return new nt.f.d(fVar, this.b, this.c);
        }

        @D60.m
        public final java.lang.Object invoke(@D60.l W00.T t, @D60.m Wy.f<? super Ky.N0> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        @D60.m
        public final java.lang.Object invokeSuspend(@D60.l java.lang.Object obj) {
            Yy.d.l();
            if (this.a != 0) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ky.f0.n(obj);
            yt.g gVar = this.b;
            android.app.Application application = this.c.g;
            if (application == null) {
                kotlin.jvm.internal.K.S("mApplication");
                application = null;
            }
            gVar.b(application);
            return Ky.N0.a;
        }
    }

    @Zy.f(c = "com.mihoyo.router.core.HoYoRouterHandler$executeTasksThenInitialize$$inlined$wrapInBackground$1", f = "HoYoRouterHandler.kt", i = {}, l = {226}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ nt.f b;
        public final /* synthetic */ yt.g c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Wy.f fVar, nt.f fVar2, yt.g gVar) {
            super(2, fVar);
            this.b = fVar2;
            this.c = gVar;
        }

        @D60.l
        public final Wy.f<Ky.N0> create(@D60.m java.lang.Object obj, @D60.l Wy.f<?> fVar) {
            return new nt.f.e(fVar, this.b, this.c);
        }

        @D60.m
        public final java.lang.Object invoke(@D60.l W00.T t, @D60.m Wy.f<? super Ky.N0> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0156  */
        @D60.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final java.lang.Object invokeSuspend(@D60.l java.lang.Object obj) throws Ky.J, yt.f {
            Ky.N0 n0;
            java.lang.Object objA;
            java.lang.Object next;
            Wy.j jVarE;
            Wy.j jVar;
            java.lang.Object objL = Yy.d.l();
            int i = this.a;
            android.app.Application application = null;
            if (i == 0) {
                Ky.f0.n(obj);
                java.util.List<yt.q> list = this.b.x().a().get(this.c.getClass());
                if (list == null) {
                    n0 = null;
                    if (n0 == null) {
                        yt.g gVar = this.c;
                        st.C1575a.a.a(this.c.getClass().getCanonicalName() + " do initialize in [" + java.lang.Thread.currentThread().getName() + "] without tasks....");
                        android.app.Application application2 = this.b.g;
                        if (application2 == null) {
                            kotlin.jvm.internal.K.S("mApplication");
                        } else {
                            application = application2;
                        }
                        gVar.a(application);
                    }
                    return Ky.N0.a;
                }
                st.C1575a.a.a(this.c.getClass().getCanonicalName() + " do initialize in [" + java.lang.Thread.currentThread().getName() + "] with tasks....");
                java.util.List<yt.q> list2 = list;
                java.util.ArrayList arrayList = new java.util.ArrayList(Ny.I.b0(list2, 10));
                java.util.Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((yt.q) it.next()).g());
                }
                java.util.List<yt.j> listA = vt.C1768a.a.a(arrayList);
                java.util.ArrayList arrayList2 = new java.util.ArrayList();
                for (yt.j jVar2 : listA) {
                    java.util.Iterator<T> it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        if (kotlin.jvm.internal.K.g(jVar2, ((yt.q) next).g())) {
                            break;
                        }
                    }
                    yt.q qVar = (yt.q) next;
                    if (qVar != null) {
                        int i2 = nt.f.a.a[qVar.f().ordinal()];
                        if (i2 == 1) {
                            jVarE = W00.m0.e();
                        } else {
                            if (i2 != 2) {
                                throw new Ky.J();
                            }
                            jVarE = this.b.h;
                            if (jVarE == null) {
                                kotlin.jvm.internal.K.S("mIODispatcher");
                                jVar = null;
                            }
                            arrayList2.add(W00.i.b(nt.j.b(), jVar, (W00.V) null, new nt.f.C0151f(jVar2, this.b, null), 2, (java.lang.Object) null));
                        }
                        jVar = jVarE;
                        arrayList2.add(W00.i.b(nt.j.b(), jVar, (W00.V) null, new nt.f.C0151f(jVar2, this.b, null), 2, (java.lang.Object) null));
                    }
                }
                this.a = 1;
                objA = W00.f.a(arrayList2, this);
                if (objA == objL) {
                    return objL;
                }
            } else {
                if (i != 1) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ky.f0.n(obj);
                objA = obj;
            }
            st.C1575a.a.a(this.c.getClass().getCanonicalName() + "'s taskResults:" + ((java.util.List) objA));
            yt.g gVar2 = this.c;
            android.app.Application application3 = this.b.g;
            if (application3 == null) {
                kotlin.jvm.internal.K.S("mApplication");
                application3 = null;
            }
            gVar2.a(application3);
            n0 = Ky.N0.a;
            if (n0 == null) {
            }
            return Ky.N0.a;
        }
    }

    @Zy.f(c = "com.mihoyo.router.core.HoYoRouterHandler$executeTasksThenInitialize$1$1$1$1$deferred$1", f = "HoYoRouterHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: nt.f$f, reason: collision with other inner class name */
    public static final class C0151f extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super java.lang.Boolean>, java.lang.Object> {
        public int a;
        public final /* synthetic */ yt.j b;
        public final /* synthetic */ nt.f c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0151f(yt.j jVar, nt.f fVar, Wy.f<? super nt.f.C0151f> fVar2) {
            super(2, fVar2);
            this.b = jVar;
            this.c = fVar;
        }

        @D60.l
        public final Wy.f<Ky.N0> create(@D60.m java.lang.Object obj, @D60.l Wy.f<?> fVar) {
            return new nt.f.C0151f(this.b, this.c, fVar);
        }

        @D60.m
        public final java.lang.Object invoke(@D60.l W00.T t, @D60.m Wy.f<? super java.lang.Boolean> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        @D60.m
        public final java.lang.Object invokeSuspend(@D60.l java.lang.Object obj) {
            Yy.d.l();
            if (this.a != 0) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ky.f0.n(obj);
            yt.j jVar = this.b;
            android.app.Application application = this.c.g;
            if (application == null) {
                kotlin.jvm.internal.K.S("mApplication");
                application = null;
            }
            return Zy.b.a(jVar.a(application));
        }
    }

    public static final class g extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<wt.k> {
        public static final nt.f.g d = new nt.f.g();

        public g() {
            super(0);
        }

        @D60.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final wt.k invoke() {
            return new wt.k();
        }
    }

    public static final class h extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<wt.j> {
        public static final nt.f.h d = new nt.f.h();

        public h() {
            super(0);
        }

        @D60.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final wt.j invoke() {
            return new wt.j();
        }
    }

    public static final class i extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<wt.l> {
        public static final nt.f.i d = new nt.f.i();

        public i() {
            super(0);
        }

        @D60.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final wt.l invoke() {
            return new wt.l();
        }
    }

    public static final class j extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<java.util.List<? extends yt.k>> {
        public static final nt.f.j d = new nt.f.j();

        public j() {
            super(0);
        }

        @D60.l
        public final java.util.List<yt.k> invoke() {
            return nt.j.d();
        }
    }

    @Zy.f(c = "com.mihoyo.router.core.HoYoRouterHandler$wrapInBackground$1", f = "HoYoRouterHandler.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
    public static final class k extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ kotlin.jvm.functions.Function1<Wy.f<? super Ky.N0>, java.lang.Object> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(kotlin.jvm.functions.Function1<? super Wy.f<? super Ky.N0>, ? extends java.lang.Object> function1, Wy.f<? super nt.f.k> fVar) {
            super(2, fVar);
            this.b = function1;
        }

        @D60.m
        public final java.lang.Object b(@D60.l java.lang.Object obj) {
            this.b.invoke(this);
            return Ky.N0.a;
        }

        @D60.l
        public final Wy.f<Ky.N0> create(@D60.m java.lang.Object obj, @D60.l Wy.f<?> fVar) {
            return new nt.f.k(this.b, fVar);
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
                kotlin.jvm.functions.Function1<Wy.f<? super Ky.N0>, java.lang.Object> function1 = this.b;
                this.a = 1;
                if (function1.invoke(this) == objL) {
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

    @Override // wt.f
    public <T> void a(@D60.l yt.p pVar, @D60.l javax.inject.Provider<? extends T> provider) {
        kotlin.jvm.internal.K.p(pVar, "serviceMeta");
        kotlin.jvm.internal.K.p(provider, "serviceProvider");
        w().a(pVar, provider);
    }

    @Override // wt.d
    public void b(int i2) {
        u().b(i2);
    }

    @Override // wt.d
    public void c(@D60.l yt.h hVar, @D60.l yt.a aVar) {
        kotlin.jvm.internal.K.p(hVar, "bootStrapV2");
        kotlin.jvm.internal.K.p(aVar, "meta");
        u().c(hVar, aVar);
    }

    @Override // wt.i
    public void d(@D60.l java.lang.Class<? extends yt.g> cls, @D60.l yt.q qVar) {
        kotlin.jvm.internal.K.p(cls, "bootStrap");
        kotlin.jvm.internal.K.p(qVar, "taskMeta");
        x().d(cls, qVar);
    }

    @Override // wt.g
    public void e(@D60.l java.lang.String str, @D60.l yt.o oVar) {
        kotlin.jvm.internal.K.p(str, "moduleName");
        kotlin.jvm.internal.K.p(oVar, "routeMeta");
        v().e(str, oVar);
    }

    @Override // nt.g
    public void f(@D60.l android.app.Application application) {
        kotlin.jvm.internal.K.p(application, "app");
        application.registerActivityLifecycleCallbacks(t());
    }

    @Override // nt.h
    public void g() {
        java.util.List<yt.k> listY = y();
        java.util.ArrayList arrayList = new java.util.ArrayList(Ny.I.b0(listY, 10));
        java.util.Iterator<T> it = listY.iterator();
        while (it.hasNext()) {
            arrayList.add(((yt.k) it.next()).getBootStrap());
        }
        java.util.ArrayList<yt.g> arrayList2 = new java.util.ArrayList();
        for (java.lang.Object obj : arrayList) {
            if (!(((yt.g) obj) instanceof yt.b)) {
                arrayList2.add(obj);
            }
        }
        for (yt.g gVar : arrayList2) {
            W00.T tB = nt.j.b();
            Wy.j jVar = this.h;
            if (jVar == null) {
                kotlin.jvm.internal.K.S("mIODispatcher");
                jVar = null;
            }
            W00.i.e(tB, jVar, (W00.V) null, new nt.f.d(null, gVar, this), 2, (java.lang.Object) null);
        }
    }

    @Override // wt.f
    @D60.m
    public <T> T h(@D60.l java.lang.Class<T> cls, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(cls, "serviceClazz");
        kotlin.jvm.internal.K.p(str, "name");
        return (T) w().h(cls, str);
    }

    @Override // nt.h
    public void i() {
        java.util.List<yt.k> listY = y();
        java.util.ArrayList arrayList = new java.util.ArrayList(Ny.I.b0(listY, 10));
        java.util.Iterator<T> it = listY.iterator();
        while (it.hasNext()) {
            arrayList.add(((yt.k) it.next()).getBootStrap());
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        for (java.lang.Object obj : arrayList) {
            if (!(((yt.g) obj) instanceof yt.b)) {
                arrayList2.add(obj);
            }
        }
        java.util.Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            s((yt.g) it2.next());
        }
    }

    @Override // wt.f
    @D60.m
    public <T> java.util.Set<T> j(@D60.l java.lang.Class<T> cls) {
        kotlin.jvm.internal.K.p(cls, "serviceClazz");
        return w().j(cls);
    }

    @Override // nt.h
    public void k(@D60.l android.app.Application application) {
        W00.N nC;
        kotlin.jvm.internal.K.p(application, "app");
        this.g = application;
        nt.C1213b c1213bA = nt.C1215d.a.a();
        if (c1213bA == null || (nC = c1213bA.e()) == null) {
            nC = W00.m0.c();
        }
        this.h = nC;
        for (yt.k kVar : y()) {
            kVar.registerRoutes();
            kVar.registerServices();
            kVar.registerTasks();
            kVar.registerBootStrapV2();
        }
    }

    @Override // wt.e
    @D60.l
    public Wy.j l() {
        W00.N n = this.h;
        if (n != null) {
            return n;
        }
        kotlin.jvm.internal.K.S("mIODispatcher");
        return null;
    }

    @Override // wt.g
    @D60.m
    public yt.o m(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "moduleName");
        kotlin.jvm.internal.K.p(str2, "routePath");
        return v().m(str, str2);
    }

    @Override // nt.g
    public void n(@D60.l android.app.Activity activity, @D60.l android.content.Intent intent, @D60.l g.a<androidx.activity.result.ActivityResult> aVar) throws yt.f {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(intent, "intent");
        kotlin.jvm.internal.K.p(aVar, "activityResultCallback");
        t().b(activity, intent, aVar);
    }

    @Override // wt.e
    @D60.l
    public android.app.Application o() {
        android.app.Application application = this.g;
        if (application != null) {
            return application;
        }
        kotlin.jvm.internal.K.S("mApplication");
        return null;
    }

    public final void s(yt.g gVar) {
        W00.T tB = nt.j.b();
        Wy.j jVar = this.h;
        if (jVar == null) {
            kotlin.jvm.internal.K.S("mIODispatcher");
            jVar = null;
        }
        W00.i.e(tB, jVar, (W00.V) null, new nt.f.e(null, this, gVar), 2, (java.lang.Object) null);
    }

    public final ut.c t() {
        return (ut.c) this.f.getValue();
    }

    public final wt.C1853c u() {
        return (wt.C1853c) this.e.getValue();
    }

    public final wt.k v() {
        return (wt.k) this.a.getValue();
    }

    public final wt.j w() {
        return (wt.j) this.b.getValue();
    }

    public final wt.l x() {
        return (wt.l) this.c.getValue();
    }

    public final java.util.List<yt.k> y() {
        return (java.util.List) this.d.getValue();
    }

    public final void z(kotlin.jvm.functions.Function1<? super Wy.f<? super Ky.N0>, ? extends java.lang.Object> function1) {
        W00.T tB = nt.j.b();
        Wy.j jVar = this.h;
        if (jVar == null) {
            kotlin.jvm.internal.K.S("mIODispatcher");
            jVar = null;
        }
        W00.i.e(tB, jVar, (W00.V) null, new nt.f.k(function1, null), 2, (java.lang.Object) null);
    }
}
