package com.mihoyo.platform.account.sdk.login.qr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteQRLoginManager$confirmQRLogin$2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
    final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IQRLoginCallback $callback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PorteQRLoginManager$confirmQRLogin$2(com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback) {
        super(1);
        this.$callback = iQRLoginCallback;
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((java.lang.Throwable) obj);
        return Ky.N0.a;
    }

    public final void invoke(@D60.l java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(th, "it");
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarmLocalNetworkError("confirmQRLogin", th.getMessage());
        com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE;
        com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity scannedAppInfo = com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager.INSTANCE.getScannedAppInfo();
        porteReportUtils.reportConfirmQRLoginFinish(2, scannedAppInfo != null ? scannedAppInfo.getClientType() : null);
        com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback = this.$callback;
        if (iQRLoginCallback != null) {
            iQRLoginCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
        }
    }
}
