package com.mihoyo.platform.account.miyosummer.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum AccountListStage {
    OPEN_ACCOUNT_LIST_VIEW(1),
    CLICK_SWITCH_ACCOUNT(2),
    SWITCH_ACCOUNT_SUCCEED(3),
    SWITCH_ACCOUNT_FAILED(4),
    CLICK_ADD_ACCOUNT(5),
    CLICK_MANAGE_ACCOUNT(6),
    CLOSE_ACCOUNT_LIST_VIEW(7),
    CLICK_DELETE_ACCOUNT(8),
    CLICK_DELETE_ACCOUNT_CANCEL(9),
    CLICK_DELETE_ACCOUNT_CONFIRM(10),
    CLICK_MANAGE_ACCOUNT_COMPLETE(11);

    private final int stage;

    AccountListStage(int i) {
        this.stage = i;
    }

    public final int getStage() {
        return this.stage;
    }
}
