package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum TokenType {
    TOKEN_TYPE_UNKNOWN(0),
    TOKEN_TYPE_STOKEN(1),
    TOKEN_TYPE_LTOKEN(2),
    TOKEN_TYPE_COOKIE_TOKEN(4),
    TOKEN_TYPE_LOGIN_TICKET(8),
    TOKEN_TYPE_GAME_TOKEN(16);

    private final int type;

    TokenType(int i) {
        this.type = i;
    }

    public final int getType() {
        return this.type;
    }
}
