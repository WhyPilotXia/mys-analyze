package com.mihoyo.platform.account.sdk.callback;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface IBindCoverPageCallback {
    void onCancel();

    void onCreateActionTicketResult(int i);

    void onFailed(int i, @D60.l java.lang.String str);

    void onSkip();

    void onSuccess();
}
