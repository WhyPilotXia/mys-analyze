package com.mihoyo.router.core.internal.generated;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class UserProfileModule implements yt.k {
    public static final int $stable = 8;

    @D60.l
    private final yt.g bootStrap = yt.b.a;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Op.a registerServices$lambda$0() {
        return new Op.a();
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
        arrayList.add("miyousheNative://mainAc_UserProfile");
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        arrayList2.add(new Aj.b());
        kt.C1093b.a.n("UserProfileModule", new yt.o(arrayList, "UserProfileActivity", "个人主页", com.mihoyo.hyperion.user_profile.UserProfileActivity.class, arrayList2, new java.util.HashMap(), new yt.c()));
    }

    @Override // yt.k
    public void registerServices() {
        kt.C1093b.a.o(new yt.p(Dj.g.class, "miyousheNative_mainSe_HyperUserProfileService", "获取hyper-main的通用服务"), nt.j.a(new javax.inject.Provider() { // from class: qt.i
            public final java.lang.Object get() {
                return com.mihoyo.router.core.internal.generated.UserProfileModule.registerServices$lambda$0();
            }
        }));
    }

    @Override // yt.k
    public void registerTasks() {
    }
}
