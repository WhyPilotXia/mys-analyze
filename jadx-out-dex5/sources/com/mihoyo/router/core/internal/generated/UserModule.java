package com.mihoyo.router.core.internal.generated;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class UserModule implements yt.k {
    public static final int $stable = 8;

    @D60.l
    private final yt.g bootStrap = yt.b.a;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Of.D registerServices$lambda$0() {
        return new Of.D();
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
        arrayList.add("miyousheNative://mainAc_AvatarFrameEditContainerActivity");
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        java.util.HashMap map = new java.util.HashMap();
        yt.c cVar = new yt.c();
        kt.C1093b c1093b = kt.C1093b.a;
        c1093b.n("UserModule", new yt.o(arrayList, "AvatarFrameEditContainerActivity", "用户挂件和气泡设置页面", com.mihoyo.hyperion.user.avatarframe.ui.AvatarFrameEditContainerActivity.class, arrayList2, map, cVar));
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        arrayList3.add("miyousheNative://reportAc_FansActivity");
        c1093b.n("UserModule", new yt.o(arrayList3, "FansActivity", "粉丝页面", com.mihoyo.hyperion.user.fans.FansActivity.class, new java.util.ArrayList(), new java.util.HashMap(), new yt.c()));
        java.util.ArrayList arrayList4 = new java.util.ArrayList();
        arrayList4.add("miyousheNative://reportAc_FollowActivity");
        c1093b.n("UserModule", new yt.o(arrayList4, "FollowActivity", "关注页面", com.mihoyo.hyperion.user.follow.FollowActivity.class, new java.util.ArrayList(), new java.util.HashMap(), new yt.c()));
        java.util.ArrayList arrayList5 = new java.util.ArrayList();
        arrayList5.add("miyousheNative://mainAc_RecentFollowedUserActivity");
        c1093b.n("UserModule", new yt.o(arrayList5, "RecentFollowedUserActivity", "最近关注", com.mihoyo.hyperion.user.follow.RecentFollowedUserActivity.class, new java.util.ArrayList(), new java.util.HashMap(), new yt.c()));
        java.util.ArrayList arrayList6 = new java.util.ArrayList();
        arrayList6.add("miyousheNative://reportAc_RecommendActivity");
        c1093b.n("UserModule", new yt.o(arrayList6, "RecommendActivity", "推荐用户列表", com.mihoyo.hyperion.user.recommend.RecommendActivity.class, new java.util.ArrayList(), new java.util.HashMap(), new yt.c()));
    }

    @Override // yt.k
    public void registerServices() {
        kt.C1093b.a.o(new yt.p(Ej.b.class, "miyousheNative_mainSe_UserService", "获取User服务"), nt.j.a(new javax.inject.Provider() { // from class: qt.h
            public final java.lang.Object get() {
                return com.mihoyo.router.core.internal.generated.UserModule.registerServices$lambda$0();
            }
        }));
    }

    @Override // yt.k
    public void registerTasks() {
    }
}
