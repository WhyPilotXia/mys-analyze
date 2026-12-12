package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum UserCenterStage {
    OPEN_USER_CENTER(1),
    CLOSE_USER_CENTER(2);

    private final int stage;

    UserCenterStage(int i) {
        this.stage = i;
    }

    public final int getStage() {
        return this.stage;
    }
}
