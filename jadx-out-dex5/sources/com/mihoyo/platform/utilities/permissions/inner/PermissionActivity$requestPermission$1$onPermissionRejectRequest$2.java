package com.mihoyo.platform.utilities.permissions.inner;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PermissionActivity$requestPermission$1$onPermissionRejectRequest$2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
    final /* synthetic */ com.mihoyo.platform.utilities.permissions.inner.PermissionActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionActivity$requestPermission$1$onPermissionRejectRequest$2(com.mihoyo.platform.utilities.permissions.inner.PermissionActivity permissionActivity) {
        super(0);
        this.this$0 = permissionActivity;
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke() {
        m62invoke();
        return Ky.N0.a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m62invoke() {
        com.mihoyo.platform.utilities.permissions.XPermissionV2Utils.INSTANCE.onPermissionCallBack(this.this$0.requestCode, com.mihoyo.platform.utilities.permissions.inner.PermissionRequestResult.PERMISSION_REJECT_REQUEST);
        this.this$0.finish();
    }
}
