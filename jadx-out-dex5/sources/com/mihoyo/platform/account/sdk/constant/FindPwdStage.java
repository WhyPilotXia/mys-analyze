package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum FindPwdStage {
    OPEN_VIEW(1),
    FINISH(2);

    private final int stage;

    FindPwdStage(int i) {
        this.stage = i;
    }

    public final int getStage() {
        return this.stage;
    }
}
