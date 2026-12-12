package com.mihoyo.platform.account.sdk.callback;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface ICheckRealNameCallback {
    void onCancel();

    void onFailed(int i, @D60.l java.lang.String str);

    void onStart();

    void onSuccess();
}
