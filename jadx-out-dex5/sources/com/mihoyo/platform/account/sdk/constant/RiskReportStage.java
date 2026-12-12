package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum RiskReportStage {
    OPEN_VIEW(1),
    CLOSE_VIEW(2),
    FAILED(3),
    SUCCEED(4);

    private final int stage;

    RiskReportStage(int i) {
        this.stage = i;
    }

    public final int getStage() {
        return this.stage;
    }
}
