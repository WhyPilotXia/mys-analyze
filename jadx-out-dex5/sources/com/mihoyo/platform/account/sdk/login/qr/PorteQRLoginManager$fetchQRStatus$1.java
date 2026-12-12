package com.mihoyo.platform.account.sdk.login.qr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteQRLoginManager$fetchQRStatus$1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.String, Ky.N0> {
    final /* synthetic */ com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$fetchQRStatus$wrapCallback$1 $wrapCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PorteQRLoginManager$fetchQRStatus$1(com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$fetchQRStatus$wrapCallback$1 porteQRLoginManager$fetchQRStatus$wrapCallback$1) {
        super(1);
        this.$wrapCallback = porteQRLoginManager$fetchQRStatus$wrapCallback$1;
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((java.lang.String) obj);
        return Ky.N0.a;
    }

    public final void invoke(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "it");
        com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager.INSTANCE.passportQRScan(str, this.$wrapCallback);
    }
}
