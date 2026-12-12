package com.mihoyo.platform.account.sdk.risk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface IRiskVerifyCallback {
    void onCancel(int i);

    void onFailed(int i, @D60.l java.lang.String str);

    void onStageChange(@D60.l com.mihoyo.platform.account.sdk.risk.RiskStage riskStage);

    void onSuccess();
}
