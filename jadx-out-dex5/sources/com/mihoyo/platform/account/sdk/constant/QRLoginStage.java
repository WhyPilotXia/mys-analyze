package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum QRLoginStage {
    OPEN_QR_CONFIRM_VIEW(1),
    CLICK_LOGIN_BTN(2),
    CLICK_CANCEL_BTN(3),
    OPEN_QR_INVALIED_VIEW(4),
    CLICK_RESCAN_BTN(5),
    CLOSE_QR_CONFIRM_VIEW(6),
    QR_LOGIN_SUCCESS(7),
    QR_LOGIN_FAILED(8),
    CLOSE_QR_INVALIED_VIEW(9),
    OPEN_RISK_VERIFY_DIALOG(10),
    CLICK_RISK_VERIFY_CANCEL(11),
    CLICK_RISK_VERIFY_CONFIRM(12),
    OPEN_RISK_VERIFY_VIEW(13),
    CLOSE_RISK_VERIFY_VIEW(14),
    RISK_VERIFY_FAILED(15),
    RISK_VERIFY_SUCCEED(16);

    private final int stage;

    QRLoginStage(int i) {
        this.stage = i;
    }

    public final int getStage() {
        return this.stage;
    }
}
