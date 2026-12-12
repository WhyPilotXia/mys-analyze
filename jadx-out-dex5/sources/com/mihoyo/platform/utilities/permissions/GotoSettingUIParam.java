package com.mihoyo.platform.utilities.permissions;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class GotoSettingUIParam {

    @D60.m
    private java.lang.String cancelButtonText;

    @D60.m
    private java.lang.String confirmButtonText;

    @D60.m
    private java.lang.String tipsText;

    @D60.m
    private java.lang.String titleText;

    public GotoSettingUIParam(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4) {
        this.titleText = str;
        this.tipsText = str2;
        this.cancelButtonText = str3;
        this.confirmButtonText = str4;
    }

    @D60.m
    public final java.lang.String getCancelButtonText() {
        return this.cancelButtonText;
    }

    @D60.m
    public final java.lang.String getConfirmButtonText() {
        return this.confirmButtonText;
    }

    @D60.m
    public final java.lang.String getTipsText() {
        return this.tipsText;
    }

    @D60.m
    public final java.lang.String getTitleText() {
        return this.titleText;
    }

    public final void setCancelButtonText(@D60.m java.lang.String str) {
        this.cancelButtonText = str;
    }

    public final void setConfirmButtonText(@D60.m java.lang.String str) {
        this.confirmButtonText = str;
    }

    public final void setTipsText(@D60.m java.lang.String str) {
        this.tipsText = str;
    }

    public final void setTitleText(@D60.m java.lang.String str) {
        this.titleText = str;
    }
}
