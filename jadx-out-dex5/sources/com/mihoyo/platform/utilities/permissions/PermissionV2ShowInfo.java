package com.mihoyo.platform.utilities.permissions;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PermissionV2ShowInfo {

    @D60.m
    private kotlin.jvm.functions.Function2<? super android.app.Activity, ? super com.mihoyo.platform.utilities.permissions.PermissionV2Request, ? extends android.view.ViewGroup> permissionTipsView;

    @D60.l
    private java.lang.String rejectPopConfirmButtonText;

    @D60.l
    private java.lang.String rejectPopDescription;

    @D60.l
    private java.lang.String rejectPopRejectButtonText;

    @D60.l
    private java.lang.String rejectPopTitle;

    @D60.l
    private java.lang.String requestDescription;
    private boolean slice;

    public PermissionV2ShowInfo(boolean z, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.m kotlin.jvm.functions.Function2<? super android.app.Activity, ? super com.mihoyo.platform.utilities.permissions.PermissionV2Request, ? extends android.view.ViewGroup> function2) {
        kotlin.jvm.internal.K.p(str, "requestDescription");
        kotlin.jvm.internal.K.p(str2, "rejectPopTitle");
        kotlin.jvm.internal.K.p(str3, "rejectPopDescription");
        kotlin.jvm.internal.K.p(str4, "rejectPopRejectButtonText");
        kotlin.jvm.internal.K.p(str5, "rejectPopConfirmButtonText");
        this.slice = z;
        this.requestDescription = str;
        this.rejectPopTitle = str2;
        this.rejectPopDescription = str3;
        this.rejectPopRejectButtonText = str4;
        this.rejectPopConfirmButtonText = str5;
        this.permissionTipsView = function2;
    }

    public static /* synthetic */ com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo copy$default(com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo permissionV2ShowInfo, boolean z, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, kotlin.jvm.functions.Function2 function2, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = permissionV2ShowInfo.slice;
        }
        if ((i & 2) != 0) {
            str = permissionV2ShowInfo.requestDescription;
        }
        java.lang.String str6 = str;
        if ((i & 4) != 0) {
            str2 = permissionV2ShowInfo.rejectPopTitle;
        }
        java.lang.String str7 = str2;
        if ((i & 8) != 0) {
            str3 = permissionV2ShowInfo.rejectPopDescription;
        }
        java.lang.String str8 = str3;
        if ((i & 16) != 0) {
            str4 = permissionV2ShowInfo.rejectPopRejectButtonText;
        }
        java.lang.String str9 = str4;
        if ((i & 32) != 0) {
            str5 = permissionV2ShowInfo.rejectPopConfirmButtonText;
        }
        java.lang.String str10 = str5;
        if ((i & 64) != 0) {
            function2 = permissionV2ShowInfo.permissionTipsView;
        }
        return permissionV2ShowInfo.copy(z, str6, str7, str8, str9, str10, function2);
    }

    public final boolean component1() {
        return this.slice;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.requestDescription;
    }

    @D60.l
    public final java.lang.String component3() {
        return this.rejectPopTitle;
    }

    @D60.l
    public final java.lang.String component4() {
        return this.rejectPopDescription;
    }

    @D60.l
    public final java.lang.String component5() {
        return this.rejectPopRejectButtonText;
    }

    @D60.l
    public final java.lang.String component6() {
        return this.rejectPopConfirmButtonText;
    }

    @D60.m
    public final kotlin.jvm.functions.Function2<android.app.Activity, com.mihoyo.platform.utilities.permissions.PermissionV2Request, android.view.ViewGroup> component7() {
        return this.permissionTipsView;
    }

    @D60.l
    public final com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo copy(boolean z, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.m kotlin.jvm.functions.Function2<? super android.app.Activity, ? super com.mihoyo.platform.utilities.permissions.PermissionV2Request, ? extends android.view.ViewGroup> function2) {
        kotlin.jvm.internal.K.p(str, "requestDescription");
        kotlin.jvm.internal.K.p(str2, "rejectPopTitle");
        kotlin.jvm.internal.K.p(str3, "rejectPopDescription");
        kotlin.jvm.internal.K.p(str4, "rejectPopRejectButtonText");
        kotlin.jvm.internal.K.p(str5, "rejectPopConfirmButtonText");
        return new com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo(z, str, str2, str3, str4, str5, function2);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo)) {
            return false;
        }
        com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo permissionV2ShowInfo = (com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo) obj;
        return this.slice == permissionV2ShowInfo.slice && kotlin.jvm.internal.K.g(this.requestDescription, permissionV2ShowInfo.requestDescription) && kotlin.jvm.internal.K.g(this.rejectPopTitle, permissionV2ShowInfo.rejectPopTitle) && kotlin.jvm.internal.K.g(this.rejectPopDescription, permissionV2ShowInfo.rejectPopDescription) && kotlin.jvm.internal.K.g(this.rejectPopRejectButtonText, permissionV2ShowInfo.rejectPopRejectButtonText) && kotlin.jvm.internal.K.g(this.rejectPopConfirmButtonText, permissionV2ShowInfo.rejectPopConfirmButtonText) && kotlin.jvm.internal.K.g(this.permissionTipsView, permissionV2ShowInfo.permissionTipsView);
    }

    @D60.m
    public final kotlin.jvm.functions.Function2<android.app.Activity, com.mihoyo.platform.utilities.permissions.PermissionV2Request, android.view.ViewGroup> getPermissionTipsView() {
        return this.permissionTipsView;
    }

    @D60.l
    public final java.lang.String getRejectPopConfirmButtonText() {
        return this.rejectPopConfirmButtonText;
    }

    @D60.l
    public final java.lang.String getRejectPopDescription() {
        return this.rejectPopDescription;
    }

    @D60.l
    public final java.lang.String getRejectPopRejectButtonText() {
        return this.rejectPopRejectButtonText;
    }

    @D60.l
    public final java.lang.String getRejectPopTitle() {
        return this.rejectPopTitle;
    }

    @D60.l
    public final java.lang.String getRequestDescription() {
        return this.requestDescription;
    }

    public final boolean getSlice() {
        return this.slice;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    public int hashCode() {
        boolean z = this.slice;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iHashCode = ((((((((((r0 * 31) + this.requestDescription.hashCode()) * 31) + this.rejectPopTitle.hashCode()) * 31) + this.rejectPopDescription.hashCode()) * 31) + this.rejectPopRejectButtonText.hashCode()) * 31) + this.rejectPopConfirmButtonText.hashCode()) * 31;
        kotlin.jvm.functions.Function2<? super android.app.Activity, ? super com.mihoyo.platform.utilities.permissions.PermissionV2Request, ? extends android.view.ViewGroup> function2 = this.permissionTipsView;
        return iHashCode + (function2 == null ? 0 : function2.hashCode());
    }

    public final void setPermissionTipsView(@D60.m kotlin.jvm.functions.Function2<? super android.app.Activity, ? super com.mihoyo.platform.utilities.permissions.PermissionV2Request, ? extends android.view.ViewGroup> function2) {
        this.permissionTipsView = function2;
    }

    public final void setRejectPopConfirmButtonText(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.rejectPopConfirmButtonText = str;
    }

    public final void setRejectPopDescription(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.rejectPopDescription = str;
    }

    public final void setRejectPopRejectButtonText(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.rejectPopRejectButtonText = str;
    }

    public final void setRejectPopTitle(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.rejectPopTitle = str;
    }

    public final void setRequestDescription(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.requestDescription = str;
    }

    public final void setSlice(boolean z) {
        this.slice = z;
    }

    @D60.l
    public java.lang.String toString() {
        return "PermissionV2ShowInfo(slice=" + this.slice + ", requestDescription=" + this.requestDescription + ", rejectPopTitle=" + this.rejectPopTitle + ", rejectPopDescription=" + this.rejectPopDescription + ", rejectPopRejectButtonText=" + this.rejectPopRejectButtonText + ", rejectPopConfirmButtonText=" + this.rejectPopConfirmButtonText + ", permissionTipsView=" + this.permissionTipsView + ')';
    }
}
