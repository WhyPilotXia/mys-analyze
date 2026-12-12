package com.mihoyo.platform.utilities.permissions.inner;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PermissionActivity$requestPermission$1$onPermissionRejectRequest$1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
    final /* synthetic */ com.mihoyo.platform.utilities.permissions.PermissionV2Request $request;
    final /* synthetic */ com.mihoyo.platform.utilities.permissions.inner.PermissionActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionActivity$requestPermission$1$onPermissionRejectRequest$1(com.mihoyo.platform.utilities.permissions.PermissionV2Request permissionV2Request, com.mihoyo.platform.utilities.permissions.inner.PermissionActivity permissionActivity) {
        super(0);
        this.$request = permissionV2Request;
        this.this$0 = permissionActivity;
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke() {
        m61invoke();
        return Ky.N0.a;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [android.app.Activity, com.mihoyo.platform.utilities.permissions.inner.PermissionActivity] */
    /* renamed from: invoke, reason: collision with other method in class */
    public final void m61invoke() {
        if (kotlin.jvm.internal.K.g(this.$request.getPermissions()[0], "android.permission.POST_NOTIFICATIONS")) {
            ?? r0 = this.this$0;
            r0.openNotificationSettingForResult(r0, ((com.mihoyo.platform.utilities.permissions.inner.PermissionActivity) r0).requestCode + this.this$0.goSettingRequestCode);
            return;
        }
        android.content.Intent intent = new android.content.Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addFlags(536870912);
        intent.setData(android.net.Uri.fromParts("package", this.this$0.getPackageName(), null));
        com.mihoyo.platform.utilities.permissions.inner.PermissionActivity permissionActivity = this.this$0;
        permissionActivity.startActivityForResult(intent, permissionActivity.requestCode + this.this$0.goSettingRequestCode);
    }
}
