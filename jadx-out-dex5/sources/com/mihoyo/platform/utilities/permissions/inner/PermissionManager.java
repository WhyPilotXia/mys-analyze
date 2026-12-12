package com.mihoyo.platform.utilities.permissions.inner;

@kotlin.jvm.internal.r0({"SMAP\nPermissionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionManager.kt\ncom/mihoyo/platform/utilities/permissions/inner/PermissionManager\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,75:1\n26#2:76\n*S KotlinDebug\n*F\n+ 1 PermissionManager.kt\ncom/mihoyo/platform/utilities/permissions/inner/PermissionManager\n*L\n9#1:76\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PermissionManager {

    @D60.l
    private final androidx.fragment.app.FragmentActivity activity;

    @D60.m
    private com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback permissionCallback;

    @D60.l
    private java.lang.String[] permissions;

    @D60.m
    private java.lang.Integer requestCode;

    public PermissionManager(@D60.l androidx.fragment.app.FragmentActivity fragmentActivity) {
        kotlin.jvm.internal.K.p(fragmentActivity, "activity");
        this.activity = fragmentActivity;
        this.permissions = new java.lang.String[0];
    }

    public final void onRequestPermissionsResult(int i, @D60.m java.lang.String[] strArr, @D60.m int[] iArr) {
        java.lang.Integer num = this.requestCode;
        if (num == null || i != num.intValue()) {
            this.activity.finish();
            return;
        }
        java.lang.String str = this.permissions[0];
        if (strArr == null || strArr.length == 0 || iArr == null || iArr.length == 0) {
            com.mihoyo.platform.utilities.permissions.XPermissionUtils xPermissionUtils = com.mihoyo.platform.utilities.permissions.XPermissionUtils.INSTANCE;
            if (xPermissionUtils.checkSelfPermission(this.activity, str)) {
                com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback iPermissionResultCallback = this.permissionCallback;
                if (iPermissionResultCallback != null) {
                    iPermissionResultCallback.onPermissionGranted();
                    return;
                }
                return;
            }
            if (!xPermissionUtils.isRuntimePermission(this.activity)) {
                com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback iPermissionResultCallback2 = this.permissionCallback;
                if (iPermissionResultCallback2 != null) {
                    iPermissionResultCallback2.onPermissionDenied();
                    return;
                }
                return;
            }
            if (xPermissionUtils.shouldShowRequestPermissionRationale(this.activity, str)) {
                com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback iPermissionResultCallback3 = this.permissionCallback;
                if (iPermissionResultCallback3 != null) {
                    iPermissionResultCallback3.onPermissionDenied();
                    return;
                }
                return;
            }
            com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback iPermissionResultCallback4 = this.permissionCallback;
            if (iPermissionResultCallback4 != null) {
                iPermissionResultCallback4.onPermissionRejectRequest();
                return;
            }
            return;
        }
        if (iArr[0] == 0) {
            com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback iPermissionResultCallback5 = this.permissionCallback;
            if (iPermissionResultCallback5 != null) {
                iPermissionResultCallback5.onPermissionGranted();
                return;
            }
            return;
        }
        com.mihoyo.platform.utilities.permissions.XPermissionUtils xPermissionUtils2 = com.mihoyo.platform.utilities.permissions.XPermissionUtils.INSTANCE;
        if (!xPermissionUtils2.isRuntimePermission(this.activity)) {
            com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback iPermissionResultCallback6 = this.permissionCallback;
            if (iPermissionResultCallback6 != null) {
                iPermissionResultCallback6.onPermissionDenied();
                return;
            }
            return;
        }
        if (xPermissionUtils2.shouldShowRequestPermissionRationale(this.activity, str)) {
            com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback iPermissionResultCallback7 = this.permissionCallback;
            if (iPermissionResultCallback7 != null) {
                iPermissionResultCallback7.onPermissionDenied();
                return;
            }
            return;
        }
        com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback iPermissionResultCallback8 = this.permissionCallback;
        if (iPermissionResultCallback8 != null) {
            iPermissionResultCallback8.onPermissionRejectRequest();
        }
    }

    public final void requestPermissions(@D60.l java.lang.String[] strArr, @D60.l com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback iPermissionResultCallback, int i) {
        kotlin.jvm.internal.K.p(strArr, "permissions");
        kotlin.jvm.internal.K.p(iPermissionResultCallback, Mt.a.b);
        this.permissionCallback = iPermissionResultCallback;
        this.permissions = strArr;
        this.requestCode = java.lang.Integer.valueOf(i);
        this.activity.requestPermissions(strArr, i);
    }
}
