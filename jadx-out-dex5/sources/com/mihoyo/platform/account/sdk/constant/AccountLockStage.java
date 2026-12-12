package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum AccountLockStage {
    OPEN_ACCOUNT_LOCK_DIALOG(1),
    CLICK_LOCK_ACCOUNT(2);

    private final int stage;

    AccountLockStage(int i) {
        this.stage = i;
    }

    public final int getStage() {
        return this.stage;
    }
}
