package com.mihoyo.router.core.internal.generated;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ReportModule implements yt.k {
    public static final int $stable = 8;

    @D60.l
    private final yt.g bootStrap = yt.b.a;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Zo.a registerServices$lambda$0() {
        return new Zo.a();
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
        arrayList.add("miyousheNative://reportAc_HyperUserReportActivity");
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        java.util.HashMap map = new java.util.HashMap();
        yt.c cVar = new yt.c();
        kt.C1093b c1093b = kt.C1093b.a;
        c1093b.n("ReportModule", new yt.o(arrayList, "HyperUserReportActivity", "用户投诉页面", com.mihoyo.hyperion.report.view.HyperUserReportActivity.class, arrayList2, map, cVar));
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        arrayList3.add("miyousheNative://reportAc_HyperReportSuccessActivity");
        c1093b.n("ReportModule", new yt.o(arrayList3, "HyperReportSuccessActivity", "用户投诉成功页面", com.mihoyo.hyperion.report.view.HyperReportSuccessActivity.class, new java.util.ArrayList(), new java.util.HashMap(), new yt.c()));
    }

    @Override // yt.k
    public void registerServices() {
        kt.C1093b.a.o(new yt.p(Cj.c.class, "举报服务", "举报服务"), nt.j.a(new javax.inject.Provider() { // from class: qt.g
            public final java.lang.Object get() {
                return com.mihoyo.router.core.internal.generated.ReportModule.registerServices$lambda$0();
            }
        }));
    }

    @Override // yt.k
    public void registerTasks() {
    }
}
