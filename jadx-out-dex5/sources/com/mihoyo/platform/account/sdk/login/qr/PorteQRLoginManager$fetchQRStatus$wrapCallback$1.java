package com.mihoyo.platform.account.sdk.login.qr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteQRLoginManager$fetchQRStatus$wrapCallback$1 implements com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback {
    final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback $callback;

    public PorteQRLoginManager$fetchQRStatus$wrapCallback$1(com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback iFetchQRStatusCallback) {
        this.$callback = iFetchQRStatusCallback;
    }

    @Override // com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback
    public void onFailed(int i, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        com.mihoyo.platform.account.sdk.network.INetworkProgressListener listener$passport_sdk_release = com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.getListener$passport_sdk_release();
        if (listener$passport_sdk_release != null) {
            listener$passport_sdk_release.onNetworkStop();
        }
        com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback iFetchQRStatusCallback = this.$callback;
        if (iFetchQRStatusCallback != null) {
            iFetchQRStatusCallback.onFailed(i, str);
        }
    }

    @Override // com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback
    public void onSuccess(@D60.l java.lang.String str, @D60.l com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity scanQRLoginEntity) {
        kotlin.jvm.internal.K.p(str, "retUrl");
        kotlin.jvm.internal.K.p(scanQRLoginEntity, "response");
        com.mihoyo.platform.account.sdk.network.INetworkProgressListener listener$passport_sdk_release = com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.getListener$passport_sdk_release();
        if (listener$passport_sdk_release != null) {
            listener$passport_sdk_release.onNetworkStop();
        }
        com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback iFetchQRStatusCallback = this.$callback;
        if (iFetchQRStatusCallback != null) {
            iFetchQRStatusCallback.onSuccess(str, scanQRLoginEntity);
        }
    }
}
