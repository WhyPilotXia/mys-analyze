package cs;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nMysViewPreload.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MysViewPreload.kt\ncom/mihoyo/hyperion/viewpreload/MysViewPreload\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,255:1\n360#2,7:256\n*S KotlinDebug\n*F\n+ 1 MysViewPreload.kt\ncom/mihoyo/hyperion/viewpreload/MysViewPreload\n*L\n173#1:256,7\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e {

    @D60.l
    public static final cs.e a = new cs.e();
    public static final android.os.Looper b = android.os.Looper.getMainLooper();

    @D60.l
    public static final java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.List<cs.e.a>> c = new java.util.concurrent.ConcurrentHashMap<>();

    @D60.l
    public static final kotlin.Lazy d = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: cs.d
        public final java.lang.Object invoke() {
            return cs.e.l();
        }
    });
    public static final int e = 8;

    public static final class a {

        @D60.l
        public final android.view.View a;
        public final int b;

        public a(@D60.l android.view.View view, int i) {
            kotlin.jvm.internal.K.p(view, "view");
            this.a = view;
            this.b = i;
        }

        public static /* synthetic */ cs.e.a d(cs.e.a aVar, android.view.View view, int i, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                view = aVar.a;
            }
            if ((i2 & 2) != 0) {
                i = aVar.b;
            }
            return aVar.c(view, i);
        }

        @D60.l
        public final android.view.View a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        @D60.l
        public final cs.e.a c(@D60.l android.view.View view, int i) {
            kotlin.jvm.internal.K.p(view, "view");
            return new cs.e.a(view, i);
        }

        public final int e() {
            return this.b;
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof cs.e.a)) {
                return false;
            }
            cs.e.a aVar = (cs.e.a) obj;
            return kotlin.jvm.internal.K.g(this.a, aVar.a) && this.b == aVar.b;
        }

        @D60.l
        public final android.view.View f() {
            return this.a;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + java.lang.Integer.hashCode(this.b);
        }

        @D60.l
        public java.lang.String toString() {
            return "CachedView(view=" + this.a + ", nightMode=" + this.b + ")";
        }
    }

    @Zy.f(c = "com.mihoyo.hyperion.viewpreload.MysViewPreload$preload$1", f = "MysViewPreload.kt", i = {0, 0}, l = {54}, m = "invokeSuspend", n = {"key", "count"}, s = {"L$1", "I$0"})
    public static final class b extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public int b;
        public java.lang.Object c;
        public java.lang.Object d;
        public int e;
        public final /* synthetic */ cs.i f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(cs.i iVar, Wy.f<? super cs.e.b> fVar) {
            super(2, fVar);
            this.f = iVar;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new cs.e.b(this.f, fVar);
        }

        public final java.lang.Object invoke(W00.T t, Wy.f<? super Ky.N0> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00a6  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0051 -> B:13:0x0054). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            int iA;
            cs.i iVar;
            int i;
            java.lang.Object objL = Yy.d.l();
            int i2 = this.e;
            if (i2 == 0) {
                Ky.f0.n(obj);
                iA = this.f.a();
                iVar = this.f;
                i = 0;
                if (i < iA) {
                }
            } else {
                if (i2 != 1) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.b;
                iA = this.a;
                java.lang.String key = (java.lang.String) this.d;
                iVar = (cs.i) this.c;
                Ky.f0.n(obj);
                android.view.View view = (android.view.View) obj;
                if (view != null) {
                    view.setTag(key);
                }
                com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
                logUtils.d("MysViewPreload", "splash view create suc, key: " + iVar.getKey());
                cs.e eVar = cs.e.a;
                if (eVar.r()) {
                    logUtils.d("MysViewPreload", "splash view looper replace suc, key: " + iVar.getKey());
                    if (view != null) {
                        eVar.h(key, view, eVar.t(Re.p.b()));
                    }
                }
                i++;
                if (i < iA) {
                    key = iVar.getKey();
                    cs.g gVarI = cs.e.a.i();
                    int iG = iVar.g();
                    this.c = iVar;
                    this.d = key;
                    this.a = iA;
                    this.b = i;
                    this.e = 1;
                    obj = gVarI.h(iG, null, false, this);
                    if (obj == objL) {
                        return objL;
                    }
                    android.view.View view2 = (android.view.View) obj;
                    if (view2 != null) {
                    }
                    com.mihoyo.commlib.utils.LogUtils logUtils2 = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
                    logUtils2.d("MysViewPreload", "splash view create suc, key: " + iVar.getKey());
                    cs.e eVar2 = cs.e.a;
                    if (eVar2.r()) {
                    }
                    i++;
                    if (i < iA) {
                        return Ky.N0.a;
                    }
                }
            }
        }
    }

    @Zy.f(c = "com.mihoyo.hyperion.viewpreload.MysViewPreload$preload$2", f = "MysViewPreload.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ cs.j b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(cs.j jVar, Wy.f<? super cs.e.c> fVar) {
            super(2, fVar);
            this.b = jVar;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new cs.e.c(this.b, fVar);
        }

        public final java.lang.Object invoke(W00.T t, Wy.f<? super Ky.N0> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            Yy.d.l();
            if (this.a != 0) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ky.f0.n(obj);
            java.lang.String key = this.b.getKey();
            kotlin.jvm.functions.Function1<android.content.Context, android.view.View> function1G = this.b.g();
            int iA = this.b.a();
            for (int i = 0; i < iA; i++) {
                android.view.View view = (android.view.View) function1G.invoke(Re.p.b());
                view.setTag(key);
                cs.e eVar = cs.e.a;
                if (eVar.r()) {
                    eVar.h(key, view, eVar.t(Re.p.b()));
                }
            }
            return Ky.N0.a;
        }
    }

    public static final cs.g l() {
        return new cs.g(Re.p.b());
    }

    public final void f(java.lang.String str, boolean z) {
        java.util.HashMap map = new java.util.HashMap();
        map.put("is_suc", java.lang.Double.valueOf(z ? 1.0d : 0.0d));
        java.util.HashMap map2 = new java.util.HashMap();
        map2.put("key", str);
        aq.a.e("after_view_init", map2, map);
    }

    public final void g(java.lang.String str, boolean z) {
        java.util.HashMap map = new java.util.HashMap();
        map.put("cache_ready", java.lang.Double.valueOf(z ? 1.0d : 0.0d));
        java.util.HashMap map2 = new java.util.HashMap();
        map2.put("key", str);
        aq.a.e("before_get_cache_view", map2, map);
    }

    public final void h(java.lang.String str, android.view.View view, int i) {
        java.util.List<cs.e.a> listPutIfAbsent;
        java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.List<cs.e.a>> concurrentHashMap = c;
        java.util.List<cs.e.a> arrayList = concurrentHashMap.get(str);
        if (arrayList == null && (listPutIfAbsent = concurrentHashMap.putIfAbsent(str, (arrayList = new java.util.ArrayList<>()))) != null) {
            arrayList = listPutIfAbsent;
        }
        synchronized (arrayList) {
            arrayList.add(new cs.e.a(view, i));
        }
    }

    public final cs.g i() {
        return (cs.g) d.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @D60.m
    public final android.view.View j(@D60.l com.mihoyo.commlib.base.BaseActivity baseActivity, @D60.l java.lang.String str) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        android.view.View view;
        kotlin.jvm.internal.K.p(baseActivity, "ctx");
        kotlin.jvm.internal.K.p(str, "key");
        android.view.View viewU = u(str, baseActivity);
        if (viewU == 0) {
            return null;
        }
        cs.e eVar = a;
        eVar.s(viewU, baseActivity);
        boolean zM = eVar.m(viewU);
        eVar.f(str, zM);
        if (zM) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("MysViewPreload", "context is activity, key: " + str);
            boolean z = viewU instanceof cs.c;
            view = viewU;
            if (z) {
                ((cs.c) viewU).a(baseActivity);
                view = viewU;
            }
        } else {
            view = null;
        }
        return view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @D60.l
    public final android.view.View k(@D60.l com.mihoyo.commlib.base.BaseActivity baseActivity, @D60.l java.lang.String str, @D60.l kotlin.jvm.functions.Function0<? extends android.view.View> function0) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        android.view.View view;
        kotlin.jvm.internal.K.p(baseActivity, "ctx");
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(function0, "viewCreator");
        android.view.View viewU = u(str, baseActivity);
        if (viewU != 0) {
            cs.e eVar = a;
            eVar.s(viewU, baseActivity);
            boolean zM = eVar.m(viewU);
            eVar.f(str, zM);
            if (zM) {
                boolean z = viewU instanceof cs.c;
                view = viewU;
                if (z) {
                    ((cs.c) viewU).a(baseActivity);
                    view = viewU;
                }
            } else {
                view = null;
            }
            if (view != null) {
                return view;
            }
        }
        return (android.view.View) function0.invoke();
    }

    public final boolean m(android.view.View view) {
        if (view.getContext() instanceof android.app.Activity) {
            return true;
        }
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("MysViewPreload", "context replace error.");
        return false;
    }

    public final boolean n(android.view.View view) {
        if (kotlin.jvm.internal.K.g(view.getContext(), Re.p.b())) {
            return true;
        }
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("MysViewPreload", "context recycler error.");
        return false;
    }

    public final void o(@D60.l cs.i iVar) {
        kotlin.jvm.internal.K.p(iVar, "config");
        W00.i.e(i().p(), (Wy.j) null, (W00.V) null, new cs.e.b(iVar, null), 3, (java.lang.Object) null);
    }

    public final void p(@D60.l cs.j jVar) {
        kotlin.jvm.internal.K.p(jVar, "config");
        W00.i.e(i().p(), (Wy.j) null, (W00.V) null, new cs.e.c(jVar, null), 3, (java.lang.Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q(@D60.l java.lang.String str, @D60.l android.view.View view) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(view, f50.C0914o.u);
        if (view instanceof cs.c) {
            ((cs.c) view).b();
        }
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.K.o(context, "getContext(...)");
        int iT = t(context);
        s(view, Re.p.b());
        if (n(view)) {
            h(str, view, iT);
        }
    }

    public final boolean r() throws java.lang.SecurityException {
        android.os.Looper looperMyLooper = android.os.Looper.myLooper();
        android.os.Looper looper = b;
        if (kotlin.jvm.internal.K.g(looperMyLooper, looper)) {
            return true;
        }
        try {
            java.lang.reflect.Field field = com.mihoyo.hyperion.utils.ReflectionUtils.INSTANCE.getField(android.os.Looper.class, "sThreadLocal");
            if (field != null) {
                field.setAccessible(true);
            }
            java.lang.Object obj = field != null ? field.get(null) : null;
            java.lang.ThreadLocal threadLocal = obj instanceof java.lang.ThreadLocal ? (java.lang.ThreadLocal) obj : null;
            if (threadLocal == null) {
                return false;
            }
            threadLocal.set(looper);
            return true;
        } catch (java.lang.Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public final void s(android.view.View view, android.content.Context context) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        try {
            java.lang.reflect.Field field = com.mihoyo.hyperion.utils.ReflectionUtils.INSTANCE.getField(android.view.View.class, "mContext");
            if (field != null) {
                field.setAccessible(true);
            }
            if (field != null) {
                field.set(view, context);
            }
        } catch (java.lang.Exception e2) {
            e2.printStackTrace();
        }
    }

    public final int t(android.content.Context context) {
        return context.getResources().getConfiguration().uiMode & 48;
    }

    public final android.view.View u(java.lang.String str, android.content.Context context) {
        cs.e.a aVarRemove;
        boolean z;
        int iT = t(context);
        java.util.List<cs.e.a> list = c.get(str);
        if (list != null) {
            synchronized (list) {
                try {
                    java.util.Iterator<cs.e.a> it = list.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                            break;
                        }
                        if (it.next().e() == iT) {
                            break;
                        }
                        i++;
                    }
                    if (i >= 0) {
                        aVarRemove = list.remove(i);
                        z = false;
                    } else {
                        z = !list.isEmpty();
                        aVarRemove = null;
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        } else {
            aVarRemove = null;
            z = false;
        }
        g(str, aVarRemove != null);
        if (z) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("MysViewPreload", "skip cache because night mode differs, key: " + str);
        }
        if (aVarRemove != null) {
            return aVarRemove.f();
        }
        return null;
    }
}
