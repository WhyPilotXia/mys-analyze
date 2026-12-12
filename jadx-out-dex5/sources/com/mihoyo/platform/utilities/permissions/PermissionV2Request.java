package com.mihoyo.platform.utilities.permissions;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PermissionV2Request {

    @D60.l
    private com.mihoyo.platform.utilities.permissions.IRequestPermissionV2ResultCallback callback;

    @D60.l
    private java.lang.String[] permissions;

    @D60.l
    private com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo showInfo;

    public PermissionV2Request(@D60.l java.lang.String[] strArr, @D60.l com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo permissionV2ShowInfo, @D60.l com.mihoyo.platform.utilities.permissions.IRequestPermissionV2ResultCallback iRequestPermissionV2ResultCallback) {
        kotlin.jvm.internal.K.p(strArr, "permissions");
        kotlin.jvm.internal.K.p(permissionV2ShowInfo, "showInfo");
        kotlin.jvm.internal.K.p(iRequestPermissionV2ResultCallback, Mt.a.b);
        this.permissions = strArr;
        this.showInfo = permissionV2ShowInfo;
        this.callback = iRequestPermissionV2ResultCallback;
    }

    public static /* synthetic */ com.mihoyo.platform.utilities.permissions.PermissionV2Request copy$default(com.mihoyo.platform.utilities.permissions.PermissionV2Request permissionV2Request, java.lang.String[] strArr, com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo permissionV2ShowInfo, com.mihoyo.platform.utilities.permissions.IRequestPermissionV2ResultCallback iRequestPermissionV2ResultCallback, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            strArr = permissionV2Request.permissions;
        }
        if ((i & 2) != 0) {
            permissionV2ShowInfo = permissionV2Request.showInfo;
        }
        if ((i & 4) != 0) {
            iRequestPermissionV2ResultCallback = permissionV2Request.callback;
        }
        return permissionV2Request.copy(strArr, permissionV2ShowInfo, iRequestPermissionV2ResultCallback);
    }

    @D60.l
    public final java.lang.String[] component1() {
        return this.permissions;
    }

    @D60.l
    public final com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo component2() {
        return this.showInfo;
    }

    @D60.l
    public final com.mihoyo.platform.utilities.permissions.IRequestPermissionV2ResultCallback component3() {
        return this.callback;
    }

    @D60.l
    public final com.mihoyo.platform.utilities.permissions.PermissionV2Request copy(@D60.l java.lang.String[] strArr, @D60.l com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo permissionV2ShowInfo, @D60.l com.mihoyo.platform.utilities.permissions.IRequestPermissionV2ResultCallback iRequestPermissionV2ResultCallback) {
        kotlin.jvm.internal.K.p(strArr, "permissions");
        kotlin.jvm.internal.K.p(permissionV2ShowInfo, "showInfo");
        kotlin.jvm.internal.K.p(iRequestPermissionV2ResultCallback, Mt.a.b);
        return new com.mihoyo.platform.utilities.permissions.PermissionV2Request(strArr, permissionV2ShowInfo, iRequestPermissionV2ResultCallback);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.K.g(com.mihoyo.platform.utilities.permissions.PermissionV2Request.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.K.n(obj, "null cannot be cast to non-null type com.mihoyo.platform.utilities.permissions.PermissionV2Request");
        com.mihoyo.platform.utilities.permissions.PermissionV2Request permissionV2Request = (com.mihoyo.platform.utilities.permissions.PermissionV2Request) obj;
        return java.util.Arrays.equals(this.permissions, permissionV2Request.permissions) && kotlin.jvm.internal.K.g(this.showInfo, permissionV2Request.showInfo) && kotlin.jvm.internal.K.g(this.callback, permissionV2Request.callback);
    }

    @D60.l
    public final com.mihoyo.platform.utilities.permissions.IRequestPermissionV2ResultCallback getCallback() {
        return this.callback;
    }

    @D60.l
    public final java.lang.String[] getPermissions() {
        return this.permissions;
    }

    @D60.l
    public final com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo getShowInfo() {
        return this.showInfo;
    }

    public int hashCode() {
        return (((java.util.Arrays.hashCode(this.permissions) * 31) + this.showInfo.hashCode()) * 31) + this.callback.hashCode();
    }

    public final void setCallback(@D60.l com.mihoyo.platform.utilities.permissions.IRequestPermissionV2ResultCallback iRequestPermissionV2ResultCallback) {
        kotlin.jvm.internal.K.p(iRequestPermissionV2ResultCallback, "<set-?>");
        this.callback = iRequestPermissionV2ResultCallback;
    }

    public final void setPermissions(@D60.l java.lang.String[] strArr) {
        kotlin.jvm.internal.K.p(strArr, "<set-?>");
        this.permissions = strArr;
    }

    public final void setShowInfo(@D60.l com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo permissionV2ShowInfo) {
        kotlin.jvm.internal.K.p(permissionV2ShowInfo, "<set-?>");
        this.showInfo = permissionV2ShowInfo;
    }

    @D60.l
    public java.lang.String toString() {
        return "PermissionV2Request(permissions=" + java.util.Arrays.toString(this.permissions) + ", showInfo=" + this.showInfo + ", callback=" + this.callback + ')';
    }
}
