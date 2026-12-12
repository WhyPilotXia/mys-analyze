package com.mihoyo.router.core.internal.generated;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class SettingModule implements yt.k {
    public static final int $stable = 8;

    @D60.l
    private final yt.g bootStrap = yt.b.a;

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
        arrayList.add("miyousheNative://reportAc_MysSettingsActivity");
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        java.util.HashMap map = new java.util.HashMap();
        yt.c cVar = new yt.c();
        kt.C1093b c1093b = kt.C1093b.a;
        c1093b.n("SettingModule", new yt.o(arrayList, "MysSettingsActivity", "米游社设置页面", com.mihoyo.hyperion.setting.MysSettingsActivity.class, arrayList2, map, cVar));
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        arrayList3.add("miyousheNative://mainAc_NotificationSettingComposeActivity");
        c1093b.n("SettingModule", new yt.o(arrayList3, "NotificationSettingComposeActivity", "新消息通知设置", com.mihoyo.hyperion.setting.NotificationSettingComposeActivity.class, new java.util.ArrayList(), new java.util.HashMap(), new yt.c()));
        java.util.ArrayList arrayList4 = new java.util.ArrayList();
        arrayList4.add("miyousheNative://mainAc_PrivacySettingsComposeActivity");
        c1093b.n("SettingModule", new yt.o(arrayList4, "PrivacySettingsComposeActivity", "隐私设置", com.mihoyo.hyperion.setting.PrivacySettingsComposeActivity.class, new java.util.ArrayList(), new java.util.HashMap(), new yt.c()));
        java.util.ArrayList arrayList5 = new java.util.ArrayList();
        arrayList5.add("miyousheNative://mainAc_SystemNotificationSettingComposeActivity");
        c1093b.n("SettingModule", new yt.o(arrayList5, "NotificationChannelSettingComposeActivity", "系统通知设置", com.mihoyo.hyperion.setting.notification.NotificationChannelSettingComposeActivity.class, new java.util.ArrayList(), new java.util.HashMap(), new yt.c()));
    }

    @Override // yt.k
    public void registerServices() {
    }

    @Override // yt.k
    public void registerTasks() {
    }
}
