package com.mihoyo.platform.account.sdk.risk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface ICheckRiskVerifiedCallback {
    void onCancel();

    void onFailed(int i, @D60.l java.lang.String str);

    void onSuccess(@D60.l com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity);
}
