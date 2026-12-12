package com.mihoyo.platform.account.sdk.login.qr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteQRLoginManager$cancelQRLogin$2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
    public static final com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$cancelQRLogin$2 INSTANCE = new com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$cancelQRLogin$2();

    public PorteQRLoginManager$cancelQRLogin$2() {
        super(1);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((java.lang.Throwable) obj);
        return Ky.N0.a;
    }

    public final void invoke(@D60.l java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(th, "it");
        com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(th.getMessage());
    }
}
