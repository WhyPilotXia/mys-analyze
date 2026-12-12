package com.mihoyo.platform.account.miyosummer.utils;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public /* synthetic */ class FileChooserUtils$checkCameraPermission$permissionV2ShowInfo$1 extends kotlin.jvm.internal.G implements kotlin.jvm.functions.Function2<android.app.Activity, com.mihoyo.platform.utilities.permissions.PermissionV2Request, com.mihoyo.platform.account.miyosummer.view.permission.PermissionTipsLayout> {
    public static final com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils$checkCameraPermission$permissionV2ShowInfo$1 INSTANCE = new com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils$checkCameraPermission$permissionV2ShowInfo$1();

    public FileChooserUtils$checkCameraPermission$permissionV2ShowInfo$1() {
        super(2, com.mihoyo.platform.account.miyosummer.view.permission.PermissionTipsLayout.class, T20.r.q, "<init>(Landroid/app/Activity;Lcom/mihoyo/platform/utilities/permissions/PermissionV2Request;)V", 0);
    }

    @D60.l
    public final com.mihoyo.platform.account.miyosummer.view.permission.PermissionTipsLayout invoke(@D60.l android.app.Activity activity, @D60.l com.mihoyo.platform.utilities.permissions.PermissionV2Request permissionV2Request) {
        kotlin.jvm.internal.K.p(activity, "p0");
        kotlin.jvm.internal.K.p(permissionV2Request, "p1");
        return new com.mihoyo.platform.account.miyosummer.view.permission.PermissionTipsLayout(activity, permissionV2Request);
    }
}
