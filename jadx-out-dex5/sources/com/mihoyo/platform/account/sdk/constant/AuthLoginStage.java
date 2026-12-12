package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum AuthLoginStage {
    OPEN_AUTH_LOGIN_VIEW(1),
    CLICK_LOGIN_BTN(2),
    CLICK_CANCEL_BTN(3),
    CLOSE_AUTH_LOGIN_VIEW(4),
    AUTH_REQUEST_SUCCEED(5),
    AUTH_REQUEST_FAILED(6),
    BACK_TO_GAME_FAILED(7);

    private final int stage;

    AuthLoginStage(int i) {
        this.stage = i;
    }

    public final int getStage() {
        return this.stage;
    }
}
