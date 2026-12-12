package com.mihoyo.router.core.internal.generated;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MYSReactNativeModule implements yt.k {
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
        arrayList.add("miyousheNative://mainAc_ReactNative");
        kt.C1093b.a.n("MYSReactNativeModule", new yt.o(arrayList, "MYSReactActivity", "米游社rn的通用容器Activity", com.mihoyo.hyperion.rn.ui.MYSReactActivity.class, new java.util.ArrayList(), new java.util.HashMap(), new yt.c()));
    }

    @Override // yt.k
    public void registerServices() {
    }

    @Override // yt.k
    public void registerTasks() {
    }
}
