package com.mihoyo.platform.account.miyosummer.view.permission;

@android.annotation.SuppressLint({"ViewConstructor"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PermissionTipsLayout extends android.widget.RelativeLayout {

    @D60.l
    private final android.app.Activity activity;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionTipsLayout(@D60.l android.app.Activity activity, @D60.l com.mihoyo.platform.utilities.permissions.PermissionV2Request permissionV2Request) {
        super(activity);
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(permissionV2Request, "request");
        this.activity = activity;
        android.view.LayoutInflater.from(activity).inflate(com.mihoyo.platform.account.miyosummer.R.layout.porte_tips_permission, (android.view.ViewGroup) this, true);
        com.mihoyo.platform.account.miyosummer.utils.ViewUtilsKt.disablePorteForceDark(this);
        android.view.View viewFindViewById = findViewById(com.mihoyo.platform.account.miyosummer.R.id.porte_permission_text);
        kotlin.jvm.internal.K.o(viewFindViewById, "findViewById(R.id.porte_permission_text)");
        ((android.widget.TextView) viewFindViewById).setText(permissionV2Request.getShowInfo().getRequestDescription());
    }

    @D60.l
    public final android.app.Activity getActivity() {
        return this.activity;
    }
}
