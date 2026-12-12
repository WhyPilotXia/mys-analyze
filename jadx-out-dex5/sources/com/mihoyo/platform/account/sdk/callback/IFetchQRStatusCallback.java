package com.mihoyo.platform.account.sdk.callback;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface IFetchQRStatusCallback {
    void onFailed(int i, @D60.l java.lang.String str);

    void onSuccess(@D60.l java.lang.String str, @D60.l com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity scanQRLoginEntity);
}
