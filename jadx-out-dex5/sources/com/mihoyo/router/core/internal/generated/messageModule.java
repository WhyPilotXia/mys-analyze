package com.mihoyo.router.core.internal.generated;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class messageModule implements yt.k {
    public static final int $stable = 8;

    @D60.l
    private final yt.g bootStrap = yt.b.a;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Om.a registerServices$lambda$0() {
        return new Om.a();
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
        arrayList.add("miyousheNative://villaAc_SystemNotificationActivity");
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        java.util.HashMap map = new java.util.HashMap();
        yt.c cVar = new yt.c();
        kt.C1093b c1093b = kt.C1093b.a;
        c1093b.n("messageModule", new yt.o(arrayList, "SystemNotificationActivity", "游戏 Channel 对应系统通知", com.mihoyo.hyperion.message.tab.channel.NotificationChannelActivity.class, arrayList2, map, cVar));
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        arrayList3.add("miyousheNative://villaAc_SingleChatActivity");
        c1093b.n("messageModule", new yt.o(arrayList3, "SingleChatActivity", "单聊界面", com.mihoyo.hyperion.message.tab.chat.SingleChatActivity.class, new java.util.ArrayList(), new java.util.HashMap(), new yt.c()));
    }

    @Override // yt.k
    public void registerServices() {
        kt.C1093b.a.o(new yt.p(Fj.a.class, "miyousheNative_villaSe_ChatService", "chat业务服务"), nt.j.a(new javax.inject.Provider() { // from class: qt.p
            public final java.lang.Object get() {
                return com.mihoyo.router.core.internal.generated.messageModule.registerServices$lambda$0();
            }
        }));
    }

    @Override // yt.k
    public void registerTasks() {
    }
}
