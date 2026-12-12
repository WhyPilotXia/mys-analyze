package com.mihoyo.platform.utilities.permissions;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RequestPermissionParam {

    @D60.m
    private com.mihoyo.platform.utilities.permissions.IRequestPermissionResultCallback callback;

    @D60.m
    private final java.util.List<java.lang.String> compatPermission;

    @D60.m
    private com.mihoyo.platform.utilities.permissions.GotoSettingUIParam gotoSettingUIParam;

    @D60.m
    private java.lang.String permission;
    private int requestCode;

    @D60.m
    private com.mihoyo.platform.utilities.permissions.TipsUIParam tipsUIParam;

    public RequestPermissionParam(int i, @D60.m java.lang.String str, @D60.m com.mihoyo.platform.utilities.permissions.IRequestPermissionResultCallback iRequestPermissionResultCallback, @D60.m com.mihoyo.platform.utilities.permissions.TipsUIParam tipsUIParam, @D60.m com.mihoyo.platform.utilities.permissions.GotoSettingUIParam gotoSettingUIParam, @D60.m java.util.List<java.lang.String> list) {
        this.requestCode = i;
        this.permission = str;
        this.callback = iRequestPermissionResultCallback;
        this.tipsUIParam = tipsUIParam;
        this.gotoSettingUIParam = gotoSettingUIParam;
        this.compatPermission = list;
    }

    @D60.m
    public final com.mihoyo.platform.utilities.permissions.IRequestPermissionResultCallback getCallback() {
        return this.callback;
    }

    @D60.m
    public final java.util.List<java.lang.String> getCompatPermission() {
        return this.compatPermission;
    }

    @D60.m
    public final com.mihoyo.platform.utilities.permissions.GotoSettingUIParam getGotoSettingUIParam() {
        return this.gotoSettingUIParam;
    }

    @D60.m
    public final java.lang.String getPermission() {
        return this.permission;
    }

    public final int getRequestCode() {
        return this.requestCode;
    }

    @D60.m
    public final com.mihoyo.platform.utilities.permissions.TipsUIParam getTipsUIParam() {
        return this.tipsUIParam;
    }

    public final void setCallback(@D60.m com.mihoyo.platform.utilities.permissions.IRequestPermissionResultCallback iRequestPermissionResultCallback) {
        this.callback = iRequestPermissionResultCallback;
    }

    public final void setGotoSettingUIParam(@D60.m com.mihoyo.platform.utilities.permissions.GotoSettingUIParam gotoSettingUIParam) {
        this.gotoSettingUIParam = gotoSettingUIParam;
    }

    public final void setPermission(@D60.m java.lang.String str) {
        this.permission = str;
    }

    public final void setRequestCode(int i) {
        this.requestCode = i;
    }

    public final void setTipsUIParam(@D60.m com.mihoyo.platform.utilities.permissions.TipsUIParam tipsUIParam) {
        this.tipsUIParam = tipsUIParam;
    }

    public RequestPermissionParam(int i, @D60.m java.lang.String str, @D60.m com.mihoyo.platform.utilities.permissions.IRequestPermissionResultCallback iRequestPermissionResultCallback, @D60.m com.mihoyo.platform.utilities.permissions.TipsUIParam tipsUIParam, @D60.m com.mihoyo.platform.utilities.permissions.GotoSettingUIParam gotoSettingUIParam) {
        this(i, str, iRequestPermissionResultCallback, tipsUIParam, gotoSettingUIParam, null);
    }
}
