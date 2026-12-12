package com.mihoyo.platform.account.sdk.ui;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum PorteCustomDialogType {
    RISK_DIALOG(1),
    PROTECT_BAN_DIALOG(2),
    CAMERA_PERMISSION_DIALOG(3),
    CAMERA_GO_SETTING_DIALOG(4);

    private final int value;

    PorteCustomDialogType(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
