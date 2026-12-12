package com.mihoyo.platform.account.miyosummer.utils;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ToastUtils {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.utils.ToastUtils INSTANCE = new com.mihoyo.platform.account.miyosummer.utils.ToastUtils();

    @D60.l
    private static final java.util.HashMap<java.lang.Integer, java.lang.String> hashMap = Ny.o0.M(new Ky.V[]{Ky.r0.a(-100, "登录态失效，请重新登录"), Ky.r0.a(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR), "登录态失效，请重新登录"), Ky.r0.a(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP), Ky.r0.a(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP), Ky.r0.a(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ErrorCode.GEETEST_FAILED_ERROR), com.mihoyo.platform.account.sdk.constant.Tips.GEETEST_ERR_TIP)});

    private ToastUtils() {
    }

    @android.annotation.SuppressLint({"InflateParams"})
    public final void showToast(@D60.l android.content.Context context, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "text");
        try {
            if (str.length() == 0) {
                return;
            }
            android.view.View viewInflate = android.view.LayoutInflater.from(context).inflate(com.mihoyo.platform.account.miyosummer.R.layout.porte_toast_common, (android.view.ViewGroup) null);
            kotlin.jvm.internal.K.o(viewInflate, "view");
            com.mihoyo.platform.account.miyosummer.utils.ViewUtilsKt.disablePorteForceDark(viewInflate);
            android.view.View viewFindViewById = viewInflate.findViewById(com.mihoyo.platform.account.miyosummer.R.id.toast_text);
            kotlin.jvm.internal.K.n(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            ((android.widget.TextView) viewFindViewById).setText(str);
            android.widget.Toast toast = new android.widget.Toast(context);
            toast.setGravity(17, 0, 0);
            toast.setDuration(0);
            toast.setView(viewInflate);
            com.didiglobal.booster.instrument.ShadowToast.show(toast);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    @D60.l
    public final java.lang.String toastMessage(@D60.m java.lang.Integer num, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        if (str.length() > 0 || num == null) {
            return str;
        }
        java.lang.String str2 = hashMap.get(num);
        if (str2 == null) {
            str2 = "";
        }
        return str2;
    }
}
