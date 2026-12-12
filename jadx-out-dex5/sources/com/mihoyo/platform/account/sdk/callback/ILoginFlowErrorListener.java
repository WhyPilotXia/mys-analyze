package com.mihoyo.platform.account.sdk.callback;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface ILoginFlowErrorListener {
    void onGeeTestError(@D60.l java.lang.String str);

    void onHttpRequestError(@D60.l java.lang.String str, @D60.l java.lang.String str2);

    void onRealNameVerifyError(int i, @D60.l java.lang.String str);

    void onRiskVerifyError(int i, @D60.l java.lang.String str);

    void onShanYanError(@D60.l java.lang.String str);

    void onTapBindError(int i);
}
