package com.mihoyo.platform.account.sdk.config;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteBoxConfigManager$fetch$2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
    public static final com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager$fetch$2 INSTANCE = new com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager$fetch$2();

    public PorteBoxConfigManager$fetch$2() {
        super(1);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((java.lang.Throwable) obj);
        return Ky.N0.a;
    }

    public final void invoke(@D60.l java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(th, "it");
        com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager porteBoxConfigManager = com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager.INSTANCE;
        com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager.configReady = true;
    }
}
