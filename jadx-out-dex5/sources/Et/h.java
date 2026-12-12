package et;

@kotlin.jvm.internal.r0({"SMAP\nMHYHostManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MHYHostManager.kt\ncom/mihoyo/reactlibrary/manager/MHYHostManager\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,610:1\n462#2:611\n412#2:612\n462#2:632\n412#2:633\n1246#3,4:613\n1863#3,2:626\n1863#3,2:629\n1246#3,4:634\n72#4,2:617\n72#4,2:620\n72#4,2:623\n72#4,2:638\n1#5:619\n1#5:622\n1#5:625\n1#5:640\n216#6:628\n217#6:631\n*S KotlinDebug\n*F\n+ 1 MHYHostManager.kt\ncom/mihoyo/reactlibrary/manager/MHYHostManager\n*L\n102#1:611\n102#1:612\n601#1:632\n601#1:633\n102#1:613,4\n538#1:626,2\n560#1:629,2\n601#1:634,4\n117#1:617,2\n462#1:620,2\n474#1:623,2\n497#1:638,2\n117#1:619\n462#1:622\n474#1:625\n497#1:640\n555#1:628\n555#1:631\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class h {
    public static final int b = 1;
    public static final int c = 1;
    public static final int d = 1;

    @D60.l
    public static final java.lang.String e = "MHYBaseEntry";

    @D60.l
    public static final et.h a = new et.h();

    @D60.l
    public static java.util.Map<java.lang.String, et.h.a> f = new java.util.concurrent.ConcurrentHashMap();

    @D60.l
    public static final java.util.concurrent.CopyOnWriteArrayList<java.lang.String> g = new java.util.concurrent.CopyOnWriteArrayList<>();

    @D60.l
    public static final java.util.concurrent.ConcurrentLinkedQueue<ft.j> h = new java.util.concurrent.ConcurrentLinkedQueue<>();

    @D60.l
    public static final java.util.concurrent.atomic.AtomicInteger i = new java.util.concurrent.atomic.AtomicInteger(0);

    @D60.l
    public static final java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentLinkedQueue<ft.C0956a>> j = new java.util.concurrent.ConcurrentHashMap<>();

    @D60.l
    public static final java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.atomic.AtomicInteger> k = new java.util.concurrent.ConcurrentHashMap<>();

    @D60.l
    public static final java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.List<java.lang.ref.WeakReference<com.mihoyo.reactlibrary.activity.MHYReactBaseActivity>>> l = new java.util.concurrent.ConcurrentHashMap<>();

    @D60.l
    public static final java.lang.Object m = new java.lang.Object();

    @D60.l
    public static final java.util.concurrent.atomic.AtomicBoolean n = new java.util.concurrent.atomic.AtomicBoolean(false);

    @D60.l
    public static final java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.atomic.AtomicBoolean> o = new java.util.concurrent.ConcurrentHashMap<>();
    public static final java.util.concurrent.ExecutorService p = java.util.concurrent.Executors.newFixedThreadPool(1);

    public static final class b implements com.facebook.react.ReactInstanceEventListener {
        public final /* synthetic */ ft.j a;

        public b(ft.j jVar) {
            this.a = jVar;
        }

        public static final void c(com.facebook.react.bridge.ReactContext reactContext, ft.j jVar) {
            kotlin.jvm.internal.K.p(reactContext, "$context");
            kotlin.jvm.internal.K.p(jVar, "$this_apply");
            reactContext.getJSModule(com.facebook.react.modules.appregistry.AppRegistry.class);
            Vs.b bVar = Vs.b.a;
            bVar.a("MhyReactNativeDelegate", "JS组件已挂载 native初始化结束");
            java.lang.Object currentActivity = reactContext.getCurrentActivity();
            com.mihoyo.reactlibrary.activity.MHYReactBaseActivity mHYReactBaseActivity = currentActivity instanceof com.mihoyo.reactlibrary.activity.MHYReactBaseActivity ? (com.mihoyo.reactlibrary.activity.MHYReactBaseActivity) currentActivity : null;
            if (mHYReactBaseActivity != null) {
                jVar.B(false);
                mHYReactBaseActivity.U4(false);
            } else {
                bVar.a("MhyReactNativeDelegate", "JS组件已挂载 native初始化结束 base预加载");
                jVar.B(true);
            }
        }

        public static final void d(com.facebook.react.bridge.ReactContext reactContext, java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(reactContext, "$context");
            kotlin.jvm.internal.K.p(th, "exception");
            ht.g.a.a(reactContext, ht.g.a.REACT_NATIVE_JS, th);
        }

        public void onReactContextInitialized(final com.facebook.react.bridge.ReactContext reactContext) {
            kotlin.jvm.internal.K.p(reactContext, "context");
            Vs.b.a.a("MhyReactNativeDelegate", "ReactInstanceEventListener init success");
            this.a.z(true);
            final ft.j jVar = this.a;
            reactContext.runOnNativeModulesQueueThread(new java.lang.Runnable() { // from class: et.i
                @Override // java.lang.Runnable
                public final void run() {
                    et.h.b.c(reactContext, jVar);
                }
            });
            reactContext.setJSExceptionHandler(new com.facebook.react.bridge.JSExceptionHandler() { // from class: et.j
                public final void handleException(java.lang.Exception exc) {
                    et.h.b.d(reactContext, exc);
                }
            });
        }
    }

    public static final class c implements com.facebook.react.ReactInstanceEventListener {
        public final /* synthetic */ ft.C0956a a;
        public final /* synthetic */ et.h.a b;

        public c(ft.C0956a c0956a, et.h.a aVar) {
            this.a = c0956a;
            this.b = aVar;
        }

        public static final void c(com.facebook.react.bridge.ReactContext reactContext, ft.C0956a c0956a) {
            kotlin.jvm.internal.K.p(reactContext, "$context");
            kotlin.jvm.internal.K.p(c0956a, "$this_apply");
            reactContext.getJSModule(com.facebook.react.modules.appregistry.AppRegistry.class);
            java.lang.Object currentActivity = reactContext.getCurrentActivity();
            com.mihoyo.reactlibrary.activity.MHYReactBaseActivity mHYReactBaseActivity = currentActivity instanceof com.mihoyo.reactlibrary.activity.MHYReactBaseActivity ? (com.mihoyo.reactlibrary.activity.MHYReactBaseActivity) currentActivity : null;
            if (mHYReactBaseActivity == null) {
                Vs.b.a.a("MhyReactNativeDelegate", "JS组件已挂载 native初始化结束 biz预加载");
                c0956a.B(true);
            } else {
                Vs.b.a.a("MhyReactNativeDelegate", "JS组件已挂载 native初始化结束 非预加载");
                c0956a.B(false);
                mHYReactBaseActivity.U4(false);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(com.facebook.react.bridge.ReactContext reactContext, java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(reactContext, "$context");
            kotlin.jvm.internal.K.p(th, "exception");
            ht.g.a.a(reactContext, ht.g.a.REACT_NATIVE_JS, th);
        }

        public void onReactContextInitialized(final com.facebook.react.bridge.ReactContext reactContext) {
            kotlin.jvm.internal.K.p(reactContext, "context");
            Vs.b.a.a("MhyReactNativeDelegate", "ReactInstanceEventListener init success");
            this.a.y(this.b);
            this.a.E();
            this.a.z(true);
            final ft.C0956a c0956a = this.a;
            reactContext.runOnNativeModulesQueueThread(new java.lang.Runnable() { // from class: et.k
                @Override // java.lang.Runnable
                public final void run() {
                    et.h.c.c(reactContext, c0956a);
                }
            });
            reactContext.setJSExceptionHandler(new com.facebook.react.bridge.JSExceptionHandler() { // from class: et.l
                public final void handleException(java.lang.Exception exc) {
                    et.h.c.d(reactContext, exc);
                }
            });
        }
    }

    public static final class d implements com.facebook.react.ReactInstanceEventListener {
        public static final void c(com.facebook.react.bridge.ReactContext reactContext) {
            kotlin.jvm.internal.K.p(reactContext, "$context");
            reactContext.getJSModule(com.facebook.react.modules.appregistry.AppRegistry.class);
            Vs.b.a.a("MhyReactNativeDelegate", "JS组件已挂载 native初始化结束");
            java.lang.Object currentActivity = reactContext.getCurrentActivity();
            com.mihoyo.reactlibrary.activity.MHYReactBaseActivity mHYReactBaseActivity = currentActivity instanceof com.mihoyo.reactlibrary.activity.MHYReactBaseActivity ? (com.mihoyo.reactlibrary.activity.MHYReactBaseActivity) currentActivity : null;
            if (mHYReactBaseActivity != null) {
                mHYReactBaseActivity.U4(false);
            }
        }

        public static final void d(com.facebook.react.bridge.ReactContext reactContext, java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(reactContext, "$context");
            kotlin.jvm.internal.K.p(th, "exception");
            ht.g.a.a(reactContext, ht.g.a.REACT_NATIVE_JS, th);
        }

        public void onReactContextInitialized(final com.facebook.react.bridge.ReactContext reactContext) {
            kotlin.jvm.internal.K.p(reactContext, "context");
            Vs.b.a.a("MhyReactNativeDelegate", "ReactInstanceEventListener init success");
            reactContext.runOnNativeModulesQueueThread(new java.lang.Runnable() { // from class: et.m
                @Override // java.lang.Runnable
                public final void run() {
                    et.h.d.c(reactContext);
                }
            });
            reactContext.setJSExceptionHandler(new com.facebook.react.bridge.JSExceptionHandler() { // from class: et.n
                public final void handleException(java.lang.Exception exc) {
                    et.h.d.d(reactContext, exc);
                }
            });
        }
    }

    public static final void A(android.app.Application application) {
        java.util.concurrent.atomic.AtomicInteger atomicInteger;
        kotlin.jvm.internal.K.p(application, "$context");
        try {
            try {
                atomicInteger = i;
            } catch (java.lang.Exception e2) {
                Vs.b.a.b("MHYHostManager", "Error preloading base ReactHost " + e2.getMessage());
                e2.printStackTrace();
            }
            if (atomicInteger.get() >= 1) {
                Vs.b.a.a("MHYHostManager", "Base ReactHost pool is full after lock, skipping preload");
                return;
            }
            ft.j jVarL = a.l(application);
            if (h.offer(jVarL)) {
                int iIncrementAndGet = atomicInteger.incrementAndGet();
                Vs.b.a.a("MHYHostManager", "Preloaded ReactHost for MHYBaseEntry, pool size: " + iIncrementAndGet + ", hashCode: " + jVarL.hashCode());
            } else {
                Vs.b.a.a("MHYHostManager", "Failed to add preloaded host to pool");
            }
        } finally {
            n.set(false);
        }
    }

    public static final void C(java.util.concurrent.atomic.AtomicInteger atomicInteger, java.lang.String str, android.app.Application application, java.util.concurrent.atomic.AtomicBoolean atomicBoolean) {
        java.util.concurrent.ConcurrentLinkedQueue<ft.C0956a> concurrentLinkedQueuePutIfAbsent;
        kotlin.jvm.internal.K.p(str, "$bizTags");
        kotlin.jvm.internal.K.p(application, "$context");
        try {
            try {
            } catch (java.lang.Exception e2) {
                Vs.b.a.b("MHYHostManager", "Error preloading biz ReactHost for " + str + org.eclipse.jgit.transport.M.c + e2.getMessage());
                e2.printStackTrace();
            }
            if (atomicInteger.get() >= 1) {
                Vs.b.a.a("MHYHostManager", "Biz ReactHost pool for " + str + " is full after lock, skipping preload");
                return;
            }
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentLinkedQueue<ft.C0956a>> concurrentHashMap = j;
            java.util.concurrent.ConcurrentLinkedQueue<ft.C0956a> concurrentLinkedQueue = concurrentHashMap.get(str);
            if (concurrentLinkedQueue == null && (concurrentLinkedQueuePutIfAbsent = concurrentHashMap.putIfAbsent(str, (concurrentLinkedQueue = new java.util.concurrent.ConcurrentLinkedQueue<>()))) != null) {
                concurrentLinkedQueue = concurrentLinkedQueuePutIfAbsent;
            }
            ft.C0956a c0956aM = a.m(application, str);
            if (concurrentLinkedQueue.offer(c0956aM)) {
                int iIncrementAndGet = atomicInteger.incrementAndGet();
                Vs.b.a.a("MHYHostManager", "Preloaded Biz ReactHost for " + str + ", pool size: " + iIncrementAndGet + ", hashCode: " + c0956aM.hashCode());
            } else {
                Vs.b.a.a("MHYHostManager", "Failed to add preloaded biz host to pool for " + str);
            }
        } finally {
            atomicBoolean.set(false);
        }
    }

    public static final boolean F(java.lang.ref.WeakReference weakReference) {
        kotlin.jvm.internal.K.p(weakReference, "it");
        return weakReference.get() == null;
    }

    public static final boolean J(com.mihoyo.reactlibrary.activity.MHYReactBaseActivity mHYReactBaseActivity, java.lang.ref.WeakReference weakReference) {
        kotlin.jvm.internal.K.p(mHYReactBaseActivity, "$activity");
        kotlin.jvm.internal.K.p(weakReference, "it");
        return kotlin.jvm.internal.K.g(weakReference.get(), mHYReactBaseActivity) || weakReference.get() == null;
    }

    public static final boolean o(java.lang.ref.WeakReference weakReference) {
        kotlin.jvm.internal.K.p(weakReference, "it");
        return weakReference.get() == null;
    }

    public static final boolean r(java.lang.ref.WeakReference weakReference) {
        kotlin.jvm.internal.K.p(weakReference, "it");
        return weakReference.get() == null;
    }

    public static final boolean x(java.lang.ref.WeakReference weakReference) {
        kotlin.jvm.internal.K.p(weakReference, "it");
        return weakReference.get() == null;
    }

    public final void B(@D60.l final android.app.Application application) {
        kotlin.jvm.internal.K.p(application, "context");
        if (!v()) {
            Vs.b.a.a("MHYHostManager", "Preload is disabled, skipping preloadBaseReactHost");
            return;
        }
        if (!et.C0843B.a.c()) {
            Vs.b.a.a("MHYHostManager", "MHYReactNativeSDK is not initialized, skipping preloadBaseReactHost");
            return;
        }
        java.util.concurrent.atomic.AtomicInteger atomicInteger = i;
        if (atomicInteger.get() < 1) {
            if (n.compareAndSet(false, true)) {
                p.execute(new java.lang.Runnable() { // from class: et.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        et.h.A(application);
                    }
                });
                return;
            } else {
                Vs.b.a.a("MHYHostManager", "Base ReactHost preload is already in progress, skipping");
                return;
            }
        }
        Vs.b.a.a("MHYHostManager", "Base ReactHost pool is full (" + atomicInteger.get() + "), skipping preload");
    }

    public final void D(@D60.l final android.app.Application application, @D60.l final java.lang.String str) {
        java.util.concurrent.atomic.AtomicBoolean atomicBooleanPutIfAbsent;
        java.util.concurrent.atomic.AtomicInteger atomicIntegerPutIfAbsent;
        kotlin.jvm.internal.K.p(application, "context");
        kotlin.jvm.internal.K.p(str, "bizTags");
        if (!v()) {
            Vs.b.a.a("MHYHostManager", "Preload is disabled, skipping preloadBizReactHost for " + str);
            return;
        }
        if (!et.C0843B.a.c()) {
            Vs.b.a.a("MHYHostManager", "MHYReactNativeSDK is not initialized, skipping preloadBaseReactHost");
            return;
        }
        java.util.concurrent.CopyOnWriteArrayList<java.lang.String> copyOnWriteArrayList = g;
        if (!copyOnWriteArrayList.contains(str)) {
            copyOnWriteArrayList.add(str);
        }
        java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.atomic.AtomicInteger> concurrentHashMap = k;
        java.util.concurrent.atomic.AtomicInteger atomicInteger = concurrentHashMap.get(str);
        if (atomicInteger == null && (atomicIntegerPutIfAbsent = concurrentHashMap.putIfAbsent(str, (atomicInteger = new java.util.concurrent.atomic.AtomicInteger(0)))) != null) {
            atomicInteger = atomicIntegerPutIfAbsent;
        }
        final java.util.concurrent.atomic.AtomicInteger atomicInteger2 = atomicInteger;
        if (atomicInteger2.get() >= 1) {
            Vs.b.a.a("MHYHostManager", "Biz ReactHost pool for " + str + " is full (" + atomicInteger2.get() + "), skipping preload");
            return;
        }
        java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.atomic.AtomicBoolean> concurrentHashMap2 = o;
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = concurrentHashMap2.get(str);
        if (atomicBoolean == null && (atomicBooleanPutIfAbsent = concurrentHashMap2.putIfAbsent(str, (atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(false)))) != null) {
            atomicBoolean = atomicBooleanPutIfAbsent;
        }
        final java.util.concurrent.atomic.AtomicBoolean atomicBoolean2 = atomicBoolean;
        if (atomicBoolean2.compareAndSet(false, true)) {
            p.execute(new java.lang.Runnable() { // from class: et.f
                @Override // java.lang.Runnable
                public final void run() {
                    et.h.C(atomicInteger2, str, application, atomicBoolean2);
                }
            });
            return;
        }
        Vs.b.a.a("MHYHostManager", "Biz ReactHost preload for " + str + " is already in progress, skipping");
    }

    public final void E(@D60.l java.lang.String str, @D60.l com.mihoyo.reactlibrary.activity.MHYReactBaseActivity mHYReactBaseActivity) {
        com.facebook.react.modules.core.PermissionAwareActivity permissionAwareActivity;
        java.util.List<java.lang.ref.WeakReference<com.mihoyo.reactlibrary.activity.MHYReactBaseActivity>> listPutIfAbsent;
        kotlin.jvm.internal.K.p(str, "bizTags");
        kotlin.jvm.internal.K.p(mHYReactBaseActivity, "activity");
        et.h.a aVar = f.get(str);
        if (aVar == null) {
            return;
        }
        synchronized (m) {
            try {
                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.List<java.lang.ref.WeakReference<com.mihoyo.reactlibrary.activity.MHYReactBaseActivity>>> concurrentHashMap = l;
                java.util.List<java.lang.ref.WeakReference<com.mihoyo.reactlibrary.activity.MHYReactBaseActivity>> arrayList = concurrentHashMap.get(str);
                if (arrayList == null && (listPutIfAbsent = concurrentHashMap.putIfAbsent(str, (arrayList = new java.util.ArrayList<>()))) != null) {
                    arrayList = listPutIfAbsent;
                }
                java.util.List<java.lang.ref.WeakReference<com.mihoyo.reactlibrary.activity.MHYReactBaseActivity>> list = arrayList;
                int iJ = aVar.j();
                kotlin.jvm.internal.K.m(list);
                Ny.M.L0(list, new kotlin.jvm.functions.Function1() { // from class: et.a
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return java.lang.Boolean.valueOf(et.h.F((java.lang.ref.WeakReference) obj));
                    }
                });
                if (list.size() >= iJ && (permissionAwareActivity = (com.mihoyo.reactlibrary.activity.MHYReactBaseActivity) list.remove(0).get()) != null && !permissionAwareActivity.isFinishing()) {
                    Vs.b.a.a("MHYHostManager", "Activity pool full, finishing oldest activity for " + str);
                    permissionAwareActivity.finish();
                }
                list.add(new java.lang.ref.WeakReference<>(mHYReactBaseActivity));
                Vs.b.a.a("MHYHostManager", "Registered activity for " + str + ", pool size: " + list.size());
                Ky.N0 n0 = Ky.N0.a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final void G(@D60.l java.util.List<java.lang.String> list) {
        kotlin.jvm.internal.K.p(list, "bizTagsList");
        g.addAll(list);
        Vs.b.a.a("MHYHostManager", "Registered preload biz list: " + list);
    }

    public final void H(@D60.l java.util.Map<java.lang.String, et.h.a> map) {
        kotlin.jvm.internal.K.p(map, "configMaps");
        f = map;
    }

    public final void I(@D60.l java.lang.String str, @D60.l final com.mihoyo.reactlibrary.activity.MHYReactBaseActivity mHYReactBaseActivity) {
        kotlin.jvm.internal.K.p(str, "bizTags");
        kotlin.jvm.internal.K.p(mHYReactBaseActivity, "activity");
        synchronized (m) {
            java.util.List<java.lang.ref.WeakReference<com.mihoyo.reactlibrary.activity.MHYReactBaseActivity>> list = l.get(str);
            if (list != null) {
                Ny.M.L0(list, new kotlin.jvm.functions.Function1() { // from class: et.b
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return java.lang.Boolean.valueOf(et.h.J(mHYReactBaseActivity, (java.lang.ref.WeakReference) obj));
                    }
                });
                Vs.b.a.a("MHYHostManager", "Unregistered activity for " + str + ", pool size: " + list.size());
                Ky.N0 n0 = Ky.N0.a;
            }
        }
    }

    @D60.l
    public final ft.j h(@D60.l android.app.Application application, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(application, "context");
        kotlin.jvm.internal.K.p(str, "bizTags");
        et.h.a aVar = f.get(str);
        if (aVar == null) {
            throw new java.lang.RuntimeException("you must register first: " + str);
        }
        if (z()) {
            return n(application, str);
        }
        ft.C0956a c0956aT = t(application, str);
        if (c0956aT != null) {
            return c0956aT;
        }
        ft.j jVarS = s(application);
        jVarS.y(aVar);
        return jVarS;
    }

    public final void i(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "bizTag");
        java.util.concurrent.CopyOnWriteArrayList<java.lang.String> copyOnWriteArrayList = g;
        if (copyOnWriteArrayList.contains(str)) {
            return;
        }
        copyOnWriteArrayList.add(str);
        Vs.b.a.a("MHYHostManager", "Added biz tag to preload list: " + str);
    }

    public final void j(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "bizTags");
        synchronized (m) {
            try {
                java.util.List<java.lang.ref.WeakReference<com.mihoyo.reactlibrary.activity.MHYReactBaseActivity>> list = l.get(str);
                if (list != null) {
                    Vs.b.a.a("MHYHostManager", "Clearing all activities for " + str + ", count: " + list.size());
                    java.util.Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        com.facebook.react.modules.core.PermissionAwareActivity permissionAwareActivity = (com.mihoyo.reactlibrary.activity.MHYReactBaseActivity) ((java.lang.ref.WeakReference) it.next()).get();
                        if (permissionAwareActivity != null && !permissionAwareActivity.isFinishing()) {
                            permissionAwareActivity.finish();
                        }
                    }
                    list.clear();
                    Ky.N0 n0 = Ky.N0.a;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        synchronized (m) {
            try {
                Vs.b.a.a("MHYHostManager", "Clearing all activity pools");
                for (java.util.Map.Entry<java.lang.String, java.util.List<java.lang.ref.WeakReference<com.mihoyo.reactlibrary.activity.MHYReactBaseActivity>>> entry : l.entrySet()) {
                    java.lang.String key = entry.getKey();
                    java.util.List<java.lang.ref.WeakReference<com.mihoyo.reactlibrary.activity.MHYReactBaseActivity>> value = entry.getValue();
                    Vs.b.a.a("MHYHostManager", "Clearing activities for " + key + ", count: " + value.size());
                    java.util.Iterator<T> it = value.iterator();
                    while (it.hasNext()) {
                        com.facebook.react.modules.core.PermissionAwareActivity permissionAwareActivity = (com.mihoyo.reactlibrary.activity.MHYReactBaseActivity) ((java.lang.ref.WeakReference) it.next()).get();
                        if (permissionAwareActivity != null && !permissionAwareActivity.isFinishing()) {
                            permissionAwareActivity.finish();
                        }
                    }
                    value.clear();
                }
                l.clear();
                Ky.N0 n0 = Ky.N0.a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final ft.j l(android.app.Application application) {
        et.h.a aVar = f.get(e);
        if (aVar == null) {
            throw new java.lang.RuntimeException("you must register base host first: MHYBaseEntry");
        }
        ft.j jVar = new ft.j(application, z(), aVar);
        jVar.s().addReactInstanceEventListener(new et.h.b(jVar));
        jVar.s().start();
        return jVar;
    }

    public final ft.C0956a m(android.app.Application application, java.lang.String str) {
        et.h.a aVar = f.get(e);
        if (aVar == null) {
            throw new java.lang.RuntimeException("you must register base host first: MHYBaseEntry");
        }
        et.h.a aVar2 = f.get(str);
        if (aVar2 != null) {
            ft.C0956a c0956a = new ft.C0956a(application, z(), aVar);
            c0956a.s().addReactInstanceEventListener(new et.h.c(c0956a, aVar2));
            c0956a.s().start();
            return c0956a;
        }
        throw new java.lang.RuntimeException("you must register  first: " + str);
    }

    public final ft.j n(android.app.Application application, java.lang.String str) {
        java.util.List<com.facebook.react.ReactPackage> arrayList;
        et.h.a aVarG;
        et.h.a aVar = f.get(e);
        if (aVar == null || (arrayList = aVar.k()) == null) {
            arrayList = new java.util.ArrayList<>();
        }
        java.util.List<com.facebook.react.ReactPackage> list = arrayList;
        et.h.a aVar2 = f.get(str);
        if (aVar2 == null || (aVarG = et.h.a.g(aVar2, null, null, list, 0, false, 27, null)) == null) {
            throw new java.lang.RuntimeException("you must register  first: " + str);
        }
        ft.j jVar = new ft.j(application, z(), aVarG);
        jVar.s().addReactInstanceEventListener(new et.h.d());
        jVar.z(true);
        return jVar;
    }

    public final int p(@D60.l java.lang.String str) {
        int size;
        kotlin.jvm.internal.K.p(str, "bizTags");
        synchronized (m) {
            java.util.List<java.lang.ref.WeakReference<com.mihoyo.reactlibrary.activity.MHYReactBaseActivity>> list = l.get(str);
            if (list != null) {
                Ny.M.L0(list, new kotlin.jvm.functions.Function1() { // from class: et.c
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return java.lang.Boolean.valueOf(et.h.o((java.lang.ref.WeakReference) obj));
                    }
                });
                size = list.size();
            } else {
                size = 0;
            }
        }
        return size;
    }

    @D60.l
    public final java.util.Map<java.lang.String, java.lang.Integer> q() {
        java.util.LinkedHashMap linkedHashMap;
        synchronized (m) {
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.List<java.lang.ref.WeakReference<com.mihoyo.reactlibrary.activity.MHYReactBaseActivity>>> concurrentHashMap = l;
            linkedHashMap = new java.util.LinkedHashMap(Ny.n0.j(concurrentHashMap.size()));
            for (java.lang.Object obj : concurrentHashMap.entrySet()) {
                java.lang.Object key = ((java.util.Map.Entry) obj).getKey();
                java.util.Map.Entry entry = (java.util.Map.Entry) obj;
                Ny.M.L0((java.util.List) entry.getValue(), new kotlin.jvm.functions.Function1() { // from class: et.d
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return java.lang.Boolean.valueOf(et.h.r((java.lang.ref.WeakReference) obj2));
                    }
                });
                linkedHashMap.put(key, java.lang.Integer.valueOf(((java.util.List) entry.getValue()).size()));
            }
        }
        return linkedHashMap;
    }

    @D60.l
    public final ft.j s(@D60.l android.app.Application application) {
        kotlin.jvm.internal.K.p(application, "context");
        ft.j jVarPoll = h.poll();
        if (jVarPoll != null) {
            int iDecrementAndGet = i.decrementAndGet();
            Vs.b.a.a("MHYHostManager", "Acquired ReactHost from pool, remaining: " + iDecrementAndGet + ", hashCode:" + jVarPoll.hashCode());
        } else {
            Vs.b.a.a("MHYHostManager", "Pool is empty, creating base ReactHost");
        }
        if (jVarPoll == null) {
            jVarPoll = l(application);
        }
        B(application);
        return jVarPoll;
    }

    @D60.m
    public final ft.C0956a t(@D60.l android.app.Application application, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(application, "context");
        kotlin.jvm.internal.K.p(str, "bizTags");
        if (!g.contains(str)) {
            return null;
        }
        java.util.concurrent.ConcurrentLinkedQueue<ft.C0956a> concurrentLinkedQueue = j.get(str);
        ft.C0956a c0956aPoll = concurrentLinkedQueue != null ? concurrentLinkedQueue.poll() : null;
        if (c0956aPoll != null) {
            java.util.concurrent.atomic.AtomicInteger atomicInteger = k.get(str);
            int iDecrementAndGet = atomicInteger != null ? atomicInteger.decrementAndGet() : 0;
            Vs.b.a.a("MHYHostManager", "Acquired Biz ReactHost from pool for " + str + ", remaining: " + iDecrementAndGet + ", hashCode:" + c0956aPoll.hashCode());
        } else {
            Vs.b.a.a("MHYHostManager", "Biz ReactHost pool for " + str + " is empty, creating new instance");
            c0956aPoll = m(application, str);
        }
        D(application, str);
        return c0956aPoll;
    }

    @D60.l
    public final java.util.Map<java.lang.String, et.h.a> u() {
        return f;
    }

    public final boolean v() {
        return et.C0843B.a.a();
    }

    @D60.l
    public final java.util.Map<java.lang.String, java.lang.Object> w() {
        Ky.V vA = Ky.r0.a("basePoolSize", java.lang.Integer.valueOf(i.get()));
        Ky.V vA2 = Ky.r0.a("maxBasePoolSize", 1);
        java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.atomic.AtomicInteger> concurrentHashMap = k;
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(Ny.n0.j(concurrentHashMap.size()));
        java.util.Iterator<T> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry entry = (java.util.Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), java.lang.Integer.valueOf(((java.util.concurrent.atomic.AtomicInteger) entry.getValue()).get()));
        }
        return Ny.o0.W(new Ky.V[]{vA, vA2, Ky.r0.a("bizPools", linkedHashMap), Ky.r0.a("maxBizPoolSize", 1)});
    }

    public final int y() {
        int size;
        synchronized (m) {
            java.util.Collection<java.util.List<java.lang.ref.WeakReference<com.mihoyo.reactlibrary.activity.MHYReactBaseActivity>>> collectionValues = l.values();
            kotlin.jvm.internal.K.o(collectionValues, "<get-values>(...)");
            java.util.Iterator<T> it = collectionValues.iterator();
            size = 0;
            while (it.hasNext()) {
                java.util.List list = (java.util.List) it.next();
                kotlin.jvm.internal.K.m(list);
                Ny.M.L0(list, new kotlin.jvm.functions.Function1() { // from class: et.e
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return java.lang.Boolean.valueOf(et.h.x((java.lang.ref.WeakReference) obj));
                    }
                });
                size += list.size();
            }
        }
        return size;
    }

    public final boolean z() {
        return et.C0843B.a.h();
    }

    public static final class a {

        @D60.l
        public final java.lang.String a;

        @D60.l
        public final java.lang.String b;

        @D60.l
        public final java.util.List<com.facebook.react.ReactPackage> c;
        public final int d;
        public final boolean e;

        public a(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.util.List<com.facebook.react.ReactPackage> list, int i, boolean z) {
            kotlin.jvm.internal.K.p(str, "componentName");
            kotlin.jvm.internal.K.p(str2, "jsBundleAssetName");
            kotlin.jvm.internal.K.p(list, "packages");
            this.a = str;
            this.b = str2;
            this.c = list;
            this.d = i;
            this.e = z;
        }

        public static /* synthetic */ et.h.a g(et.h.a aVar, java.lang.String str, java.lang.String str2, java.util.List list, int i, boolean z, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                str = aVar.a;
            }
            if ((i2 & 2) != 0) {
                str2 = aVar.b;
            }
            java.lang.String str3 = str2;
            if ((i2 & 4) != 0) {
                list = aVar.c;
            }
            java.util.List list2 = list;
            if ((i2 & 8) != 0) {
                i = aVar.d;
            }
            int i3 = i;
            if ((i2 & 16) != 0) {
                z = aVar.e;
            }
            return aVar.f(str, str3, list2, i3, z);
        }

        @D60.l
        public final java.lang.String a() {
            return this.a;
        }

        @D60.l
        public final java.lang.String b() {
            return this.b;
        }

        @D60.l
        public final java.util.List<com.facebook.react.ReactPackage> c() {
            return this.c;
        }

        public final int d() {
            return this.d;
        }

        public final boolean e() {
            return this.e;
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof et.h.a)) {
                return false;
            }
            et.h.a aVar = (et.h.a) obj;
            return kotlin.jvm.internal.K.g(this.a, aVar.a) && kotlin.jvm.internal.K.g(this.b, aVar.b) && kotlin.jvm.internal.K.g(this.c, aVar.c) && this.d == aVar.d && this.e == aVar.e;
        }

        @D60.l
        public final et.h.a f(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.util.List<com.facebook.react.ReactPackage> list, int i, boolean z) {
            kotlin.jvm.internal.K.p(str, "componentName");
            kotlin.jvm.internal.K.p(str2, "jsBundleAssetName");
            kotlin.jvm.internal.K.p(list, "packages");
            return new et.h.a(str, str2, list, i, z);
        }

        @D60.l
        public final java.lang.String h() {
            return this.a;
        }

        public int hashCode() {
            return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + java.lang.Integer.hashCode(this.d)) * 31) + java.lang.Boolean.hashCode(this.e);
        }

        @D60.l
        public final java.lang.String i() {
            return this.b;
        }

        public final int j() {
            return this.d;
        }

        @D60.l
        public final java.util.List<com.facebook.react.ReactPackage> k() {
            return this.c;
        }

        public final boolean l() {
            return this.e;
        }

        @D60.l
        public java.lang.String toString() {
            return "MhyReactHostConfig(componentName=" + this.a + ", jsBundleAssetName=" + this.b + ", packages=" + this.c + ", maxContainerCount=" + this.d + ", isBaseBundle=" + this.e + ")";
        }

        public /* synthetic */ a(java.lang.String str, java.lang.String str2, java.util.List list, int i, boolean z, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? new java.util.ArrayList() : list, (i2 & 8) != 0 ? 1 : i, (i2 & 16) != 0 ? false : z);
        }
    }
}
