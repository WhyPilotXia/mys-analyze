package com.mihoyo.router.core.internal.generated;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class appModule implements yt.k {

    @D60.l
    private final yt.g bootStrap = new Zi.a();

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.mihoyo.hyperion.home.BaseHomeActivity.b registerServices$lambda$0() {
        return new com.mihoyo.hyperion.home.BaseHomeActivity.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final wp.a registerServices$lambda$1() {
        return new wp.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final wp.o registerServices$lambda$2() {
        return new wp.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final wp.p registerServices$lambda$3() {
        return new wp.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final wp.q registerServices$lambda$4() {
        return new wp.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final wp.r registerServices$lambda$5() {
        return new wp.r();
    }

    @Override // yt.k
    @D60.l
    public yt.g getBootStrap() {
        return this.bootStrap;
    }

    @Override // yt.k
    public void registerBootStrapV2() {
    }

    @Override // yt.k
    public void registerRoutes() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add("miyousheNative://mainAc_HyperMain");
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        java.util.HashMap map = new java.util.HashMap();
        yt.c cVar = new yt.c();
        kt.C1093b c1093b = kt.C1093b.a;
        c1093b.n("appModule", new yt.o(arrayList, "HyperionMainActivity", "主Activity", com.mihoyo.hyperion.main.HyperionMainActivity.class, arrayList2, map, cVar));
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        arrayList3.add("miyousheNative://mainAc_TeenageMain");
        c1093b.n("appModule", new yt.o(arrayList3, "HyperionMainTeenageActivity", "未成年人模式首页Activity", com.mihoyo.hyperion.teenage.home.HyperionMainTeenageActivity.class, new java.util.ArrayList(), new java.util.HashMap(), new yt.c()));
    }

    @Override // yt.k
    public void registerServices() {
        javax.inject.Provider providerA = nt.j.a(new javax.inject.Provider() { // from class: qt.j
            public final java.lang.Object get() {
                return com.mihoyo.router.core.internal.generated.appModule.registerServices$lambda$0();
            }
        });
        kt.C1093b c1093b = kt.C1093b.a;
        c1093b.o(new yt.p(Cj.b.class, "MainActivityInstance", "获取MainActivity实例服务"), providerA);
        c1093b.o(new yt.p(Cj.a.class, "miyousheNative_mainSe_GeeService", "极验服务"), nt.j.a(new javax.inject.Provider() { // from class: qt.k
            public final java.lang.Object get() {
                return com.mihoyo.router.core.internal.generated.appModule.registerServices$lambda$1();
            }
        }));
        c1093b.o(new yt.p(Dj.d.class, "miyousheNative_mainSe_HyperCommonService", "主模块的服务"), nt.j.a(new javax.inject.Provider() { // from class: qt.l
            public final java.lang.Object get() {
                return com.mihoyo.router.core.internal.generated.appModule.registerServices$lambda$2();
            }
        }));
        c1093b.o(new yt.p(Cj.d.class, "miyousheNative_mainSe_UrlToNative", "主模块的UrlToNative服务"), nt.j.a(new javax.inject.Provider() { // from class: qt.m
            public final java.lang.Object get() {
                return com.mihoyo.router.core.internal.generated.appModule.registerServices$lambda$3();
            }
        }));
        c1093b.o(new yt.p(nq.D.class, "mainSe_BottomDotTrack", "获取首页金刚区红点和底部红点埋点数据服务"), nt.j.a(new javax.inject.Provider() { // from class: qt.n
            public final java.lang.Object get() {
                return com.mihoyo.router.core.internal.generated.appModule.registerServices$lambda$4();
            }
        }));
        c1093b.o(new yt.p(Dj.i.class, "miyousheNative_mainSe_sem", "SEM的服务"), nt.j.a(new javax.inject.Provider() { // from class: qt.o
            public final java.lang.Object get() {
                return com.mihoyo.router.core.internal.generated.appModule.registerServices$lambda$5();
            }
        }));
    }

    @Override // yt.k
    public void registerTasks() {
    }
}
