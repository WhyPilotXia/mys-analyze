package com.mihoyo.router.core.internal.generated;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HyperMainModule implements yt.k {
    public static final int $stable = 8;

    @D60.l
    private final yt.g bootStrap = yt.b.a;

    /* JADX INFO: Access modifiers changed from: private */
    public static final xp.a registerServices$lambda$0() {
        return new xp.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final xp.e registerServices$lambda$1() {
        return new xp.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final xp.B registerServices$lambda$2() {
        return new xp.B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Up.a registerServices$lambda$3() {
        return new Up.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Up.b registerServices$lambda$4() {
        return new Up.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Up.j registerServices$lambda$5() {
        return new Up.j();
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
        arrayList.add("miyousheNative://mainAc_PrivacyPermissionActivity");
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        java.util.HashMap map = new java.util.HashMap();
        yt.c cVar = new yt.c();
        kt.C1093b c1093b = kt.C1093b.a;
        c1093b.n("HyperMainModule", new yt.o(arrayList, "PrivacyPermissionActivity", "APP隐私权限开关", com.mihoyo.hyperion.config.privacy.PrivacyPermissionActivity.class, arrayList2, map, cVar));
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        arrayList3.add("miyousheNative://mainAc_EditorHalfScreenActDetailActivity");
        c1093b.n("HyperMainModule", new yt.o(arrayList3, "EditorHalfScreenActDetailActivity", "发帖半屏活动详情页", com.mihoyo.hyperion.editor.act.EditorHalfScreenActDetailActivity.class, new java.util.ArrayList(), new java.util.HashMap(), new yt.c()));
        java.util.ArrayList arrayList4 = new java.util.ArrayList();
        arrayList4.add("miyousheNative://mainAc_UnfollowChatGroup");
        c1093b.n("HyperMainModule", new yt.o(arrayList4, "MsgUnfollowActivity", "未关注人私信页面", com.mihoyo.hyperion.message.MsgUnfollowActivity.class, new java.util.ArrayList(), new java.util.HashMap(), new yt.c()));
        java.util.ArrayList arrayList5 = new java.util.ArrayList();
        arrayList5.add("miyousheNative://mainAc_AppealPage");
        c1093b.n("HyperMainModule", new yt.o(arrayList5, "AppealPage", "申诉页面", com.mihoyo.hyperion.message.appeal.AppealActivity.class, new java.util.ArrayList(), new java.util.HashMap(), new yt.c()));
        java.util.ArrayList arrayList6 = new java.util.ArrayList();
        arrayList6.add("miyousheNative://mainAc_MessageList");
        c1093b.n("HyperMainModule", new yt.o(arrayList6, "MessageList", "通知中心", com.mihoyo.hyperion.message.list.MsgListActivity.class, new java.util.ArrayList(), new java.util.HashMap(), new yt.c()));
        java.util.ArrayList arrayList7 = new java.util.ArrayList();
        arrayList7.add("miyousheNative://mainAc_AlbumPostActivity");
        c1093b.n("HyperMainModule", new yt.o(arrayList7, "AlbumPostActivity", "专辑详情页", com.mihoyo.hyperion.post.album.AlbumPostActivity.class, new java.util.ArrayList(), new java.util.HashMap(), new yt.c()));
        java.util.ArrayList arrayList8 = new java.util.ArrayList();
        arrayList8.add("miyousheNative://mainAc_UgcChannel");
        c1093b.n("HyperMainModule", new yt.o(arrayList8, "UgcChannelActivity", "UGC频道页面", com.mihoyo.hyperion.ugc.channel.UgcChannelActivity.class, new java.util.ArrayList(), new java.util.HashMap(), new yt.c()));
        java.util.ArrayList arrayList9 = new java.util.ArrayList();
        arrayList9.add("miyousheNative://mainAc_UgcChannelSearchActivity");
        c1093b.n("HyperMainModule", new yt.o(arrayList9, "UgcChannelSearchActivity", "UGC频道搜索页面", com.mihoyo.hyperion.ugc.channel.UgcChannelSearchActivity.class, new java.util.ArrayList(), new java.util.HashMap(), new yt.c()));
        java.util.ArrayList arrayList10 = new java.util.ArrayList();
        arrayList10.add("miyousheNative://reportAc_BlockWordSettingsActivity");
        c1093b.n("HyperMainModule", new yt.o(arrayList10, "BlockWordSettingsActivity", "关键词屏蔽设置", com.mihoyo.hyperion.user.keyword.BlockWordSettingsActivity.class, new java.util.ArrayList(), new java.util.HashMap(), new yt.c()));
    }

    @Override // yt.k
    public void registerServices() {
        javax.inject.Provider providerA = nt.j.a(new javax.inject.Provider() { // from class: qt.a
            public final java.lang.Object get() {
                return com.mihoyo.router.core.internal.generated.HyperMainModule.registerServices$lambda$0();
            }
        });
        kt.C1093b c1093b = kt.C1093b.a;
        c1093b.o(new yt.p(xj.a.b.class, "miyousheNative_mainSe_Topic", "话题服务"), providerA);
        c1093b.o(new yt.p(xj.c.c.class, "miyousheNative_mainSe_InstantClue", "动态相关的接口下沉和实例获取"), nt.j.a(new javax.inject.Provider() { // from class: qt.b
            public final java.lang.Object get() {
                return com.mihoyo.router.core.internal.generated.HyperMainModule.registerServices$lambda$1();
            }
        }));
        c1093b.o(new yt.p(xj.i.e.class, "miyousheNative_mainSe_UserProfile", "用户中心相关的服务实现"), nt.j.a(new javax.inject.Provider() { // from class: qt.c
            public final java.lang.Object get() {
                return com.mihoyo.router.core.internal.generated.HyperMainModule.registerServices$lambda$2();
            }
        }));
        c1093b.o(new yt.p(Dj.e.class, "miyousheNative_mainSe_HyperMainService", "获取hyper-main的通用服务"), nt.j.a(new javax.inject.Provider() { // from class: qt.d
            public final java.lang.Object get() {
                return com.mihoyo.router.core.internal.generated.HyperMainModule.registerServices$lambda$3();
            }
        }));
        c1093b.o(new yt.p(Dj.f.class, "miyousheNative_mainSe_HyperMessageService", "获取hyper-main的MessageService服务"), nt.j.a(new javax.inject.Provider() { // from class: qt.e
            public final java.lang.Object get() {
                return com.mihoyo.router.core.internal.generated.HyperMainModule.registerServices$lambda$4();
            }
        }));
        c1093b.o(new yt.p(jf.a.class, "miyousheNative_mainSe_HyperNotificationService", "获取NotificationService服务"), nt.j.a(new javax.inject.Provider() { // from class: qt.f
            public final java.lang.Object get() {
                return com.mihoyo.router.core.internal.generated.HyperMainModule.registerServices$lambda$5();
            }
        }));
    }

    @Override // yt.k
    public void registerTasks() {
    }
}
