package com.mihoyo.platform.account.sdk.login.qr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteQRLoginManager$fetchQRStatus$2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> {
    final /* synthetic */ com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$fetchQRStatus$wrapCallback$1 $wrapCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PorteQRLoginManager$fetchQRStatus$2(com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$fetchQRStatus$wrapCallback$1 porteQRLoginManager$fetchQRStatus$wrapCallback$1) {
        super(2);
        this.$wrapCallback = porteQRLoginManager$fetchQRStatus$wrapCallback$1;
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
        invoke(((java.lang.Number) obj).intValue(), (java.lang.String) obj2);
        return Ky.N0.a;
    }

    public final void invoke(int i, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        this.$wrapCallback.onFailed(i, str);
    }
}
