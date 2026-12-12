package com.mihoyo.platform.account.sdk.login;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LoginManager$logoutServer$1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>, Ky.N0> {
    final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILogoutCallback $callback;
    final /* synthetic */ boolean $deleteAccount;
    final /* synthetic */ int $loginType;
    final /* synthetic */ java.lang.String $mid;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginManager$logoutServer$1(boolean z, java.lang.String str, int i, com.mihoyo.platform.account.sdk.callback.ILogoutCallback iLogoutCallback) {
        super(1);
        this.$deleteAccount = z;
        this.$mid = str;
        this.$loginType = i;
        this.$callback = iLogoutCallback;
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>) obj);
        return Ky.N0.a;
    }

    public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object> commonResponse) {
        kotlin.jvm.internal.K.p(commonResponse, "it");
        if (commonResponse.isSuccess$passport_sdk_release()) {
            if (this.$deleteAccount) {
                com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.clearAccount$passport_sdk_release(this.$mid, this.$loginType, true);
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportLogoutFinishSucceed();
            com.mihoyo.platform.account.sdk.callback.ILogoutCallback iLogoutCallback = this.$callback;
            if (iLogoutCallback != null) {
                iLogoutCallback.onSuccess();
                return;
            }
            return;
        }
        if (commonResponse.isTokenInvalid$passport_sdk_release()) {
            com.mihoyo.platform.account.sdk.callback.ILogoutCallback iLogoutCallback2 = this.$callback;
            if (iLogoutCallback2 != null) {
                java.lang.Integer retCode = commonResponse.getRetCode();
                int iIntValue = retCode != null ? retCode.intValue() : -100;
                java.lang.String message = commonResponse.getMessage();
                if (message == null) {
                    message = "登录态失效，请重新登录";
                }
                iLogoutCallback2.onFailed(iIntValue, message);
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportLogoutFinishFailed();
            return;
        }
        com.mihoyo.platform.account.sdk.callback.ILogoutCallback iLogoutCallback3 = this.$callback;
        if (iLogoutCallback3 != null) {
            java.lang.Integer retCode2 = commonResponse.getRetCode();
            int iIntValue2 = retCode2 != null ? retCode2.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR;
            java.lang.String message2 = commonResponse.getMessage();
            if (message2 == null) {
                message2 = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
            }
            iLogoutCallback3.onFailed(iIntValue2, message2);
        }
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportLogoutFinishFailed();
    }
}
