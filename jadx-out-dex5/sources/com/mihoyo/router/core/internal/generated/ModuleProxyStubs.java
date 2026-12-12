package com.mihoyo.router.core.internal.generated;

@androidx.annotation.Keep
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ModuleProxyStubs {

    @D60.l
    public static final com.mihoyo.router.core.internal.generated.ModuleProxyStubs INSTANCE = new com.mihoyo.router.core.internal.generated.ModuleProxyStubs();

    private ModuleProxyStubs() {
    }

    @kz.n
    @D60.l
    public static final java.util.ArrayList<yt.k> modules() {
        java.util.ArrayList<yt.k> arrayList = new java.util.ArrayList<>(8);
        arrayList.add(new com.mihoyo.router.core.internal.generated.messageModule());
        arrayList.add(new com.mihoyo.router.core.internal.generated.UserProfileModule());
        arrayList.add(new com.mihoyo.router.core.internal.generated.MYSReactNativeModule());
        arrayList.add(new com.mihoyo.router.core.internal.generated.ReportModule());
        arrayList.add(new com.mihoyo.router.core.internal.generated.HyperMainModule());
        arrayList.add(new com.mihoyo.router.core.internal.generated.UserModule());
        arrayList.add(new com.mihoyo.router.core.internal.generated.SettingModule());
        arrayList.add(new com.mihoyo.router.core.internal.generated.appModule());
        return arrayList;
    }
}
