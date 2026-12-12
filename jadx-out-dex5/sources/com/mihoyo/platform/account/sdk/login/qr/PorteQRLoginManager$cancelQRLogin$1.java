package com.mihoyo.platform.account.sdk.login.qr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteQRLoginManager$cancelQRLogin$1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>, Ky.N0> {
    public static final com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$cancelQRLogin$1 INSTANCE = new com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$cancelQRLogin$1();

    public PorteQRLoginManager$cancelQRLogin$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>) obj);
        return Ky.N0.a;
    }

    public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object> commonResponse) {
        kotlin.jvm.internal.K.p(commonResponse, "it");
        if (commonResponse.isTokenInvalid$passport_sdk_release()) {
            com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper porteCustomUIHelper = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE;
            if (porteCustomUIHelper.getLogoutHandler$passport_sdk_release() == null) {
                com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.logout(com.mihoyo.platform.account.sdk.constant.LogoutType.TOKEN, com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release(), null);
                return;
            }
            kotlin.jvm.functions.Function2<com.mihoyo.platform.account.sdk.constant.LogoutType, com.mihoyo.platform.account.sdk.bean.Account, Ky.N0> logoutHandler$passport_sdk_release = porteCustomUIHelper.getLogoutHandler$passport_sdk_release();
            if (logoutHandler$passport_sdk_release != null) {
                logoutHandler$passport_sdk_release.invoke(com.mihoyo.platform.account.sdk.constant.LogoutType.TOKEN, com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release());
            }
        }
    }
}
