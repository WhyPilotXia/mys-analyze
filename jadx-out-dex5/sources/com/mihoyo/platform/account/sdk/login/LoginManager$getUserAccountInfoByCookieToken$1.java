package com.mihoyo.platform.account.sdk.login;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LoginManager$getUserAccountInfoByCookieToken$1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>, Ky.N0> {
    final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ICommonCallback $callback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginManager$getUserAccountInfoByCookieToken$1(com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback) {
        super(1);
        this.$callback = iCommonCallback;
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>) obj);
        return Ky.N0.a;
    }

    public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object> commonResponse) {
        kotlin.jvm.internal.K.p(commonResponse, "it");
        if (commonResponse.isSuccess$passport_sdk_release()) {
            com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback = this.$callback;
            if (iCommonCallback != null) {
                iCommonCallback.onSuccess();
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback2 = this.$callback;
        if (iCommonCallback2 != null) {
            java.lang.Integer retCode = commonResponse.getRetCode();
            int iIntValue = retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR;
            java.lang.String message = commonResponse.getMessage();
            if (message == null) {
                message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
            }
            iCommonCallback2.onFailed(iIntValue, message);
        }
    }
}
