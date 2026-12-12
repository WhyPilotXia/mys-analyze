package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum LogoutType {
    GAME_LOGOUT(1),
    DELETE(2),
    TOKEN(3),
    SERVER(4);

    private final int type;

    LogoutType(int i) {
        this.type = i;
    }

    public final int getType() {
        return this.type;
    }
}
