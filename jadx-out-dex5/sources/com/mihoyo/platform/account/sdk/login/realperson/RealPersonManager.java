package com.mihoyo.platform.account.sdk.login.realperson;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RealPersonManager {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.realperson.RealPersonManager INSTANCE = new com.mihoyo.platform.account.sdk.login.realperson.RealPersonManager();
    private static final int CAMERA_REQUEST_CODE = P30.A.i;

    /* renamed from: com.mihoyo.platform.account.sdk.login.realperson.RealPersonManager$getUserRealnameInfo$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.realperson.RealnameInfoEntity>, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.login.realperson.IGetRealnameInfoCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(com.mihoyo.platform.account.sdk.login.realperson.IGetRealnameInfoCallback iGetRealnameInfoCallback) {
            super(1);
            this.$callback = iGetRealnameInfoCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.realperson.RealnameInfoEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.realperson.RealnameInfoEntity> commonResponse) {
            kotlin.jvm.internal.K.p(commonResponse, "it");
            if (commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.login.realperson.IGetRealnameInfoCallback iGetRealnameInfoCallback = this.$callback;
                if (iGetRealnameInfoCallback != null) {
                    iGetRealnameInfoCallback.onSuccess(commonResponse.getData());
                    return;
                }
                return;
            }
            if (!commonResponse.isTokenInvalid$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.login.realperson.IGetRealnameInfoCallback iGetRealnameInfoCallback2 = this.$callback;
                if (iGetRealnameInfoCallback2 != null) {
                    java.lang.Integer retCode = commonResponse.getRetCode();
                    int iIntValue = retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR;
                    java.lang.String message = commonResponse.getMessage();
                    if (message == null) {
                        message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                    }
                    iGetRealnameInfoCallback2.onFailed(iIntValue, message);
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper porteCustomUIHelper = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE;
            if (porteCustomUIHelper.getLogoutHandler$passport_sdk_release() != null) {
                kotlin.jvm.functions.Function2<com.mihoyo.platform.account.sdk.constant.LogoutType, com.mihoyo.platform.account.sdk.bean.Account, Ky.N0> logoutHandler$passport_sdk_release = porteCustomUIHelper.getLogoutHandler$passport_sdk_release();
                if (logoutHandler$passport_sdk_release != null) {
                    logoutHandler$passport_sdk_release.invoke(com.mihoyo.platform.account.sdk.constant.LogoutType.TOKEN, com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release());
                }
            } else {
                com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.logout(com.mihoyo.platform.account.sdk.constant.LogoutType.TOKEN, com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release(), null);
            }
            com.mihoyo.platform.account.sdk.login.realperson.IGetRealnameInfoCallback iGetRealnameInfoCallback3 = this.$callback;
            if (iGetRealnameInfoCallback3 != null) {
                java.lang.Integer retCode2 = commonResponse.getRetCode();
                int iIntValue2 = retCode2 != null ? retCode2.intValue() : -100;
                java.lang.String message2 = commonResponse.getMessage();
                if (message2 == null) {
                    message2 = "登录态失效，请重新登录";
                }
                iGetRealnameInfoCallback3.onFailed(iIntValue2, message2);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.realperson.RealPersonManager$getUserRealnameInfo$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.login.realperson.IGetRealnameInfoCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(com.mihoyo.platform.account.sdk.login.realperson.IGetRealnameInfoCallback iGetRealnameInfoCallback) {
            super(1);
            this.$callback = iGetRealnameInfoCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(th.getMessage());
            com.mihoyo.platform.account.sdk.login.realperson.IGetRealnameInfoCallback iGetRealnameInfoCallback = this.$callback;
            if (iGetRealnameInfoCallback != null) {
                iGetRealnameInfoCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
        }
    }

    private RealPersonManager() {
    }

    public final int getCAMERA_REQUEST_CODE() {
        return CAMERA_REQUEST_CODE;
    }

    public final void getUserRealnameInfo(@D60.m com.mihoyo.platform.account.sdk.login.realperson.IGetRealnameInfoCallback iGetRealnameInfoCallback) {
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null) {
            if (iGetRealnameInfoCallback != null) {
                iGetRealnameInfoCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        if (loggedAccount$passport_sdk_release == null) {
            if (iGetRealnameInfoCallback != null) {
                iGetRealnameInfoCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR, "登录态失效，请重新登录");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.login.realperson.RealPersonApiService realPersonApiService = (com.mihoyo.platform.account.sdk.login.realperson.RealPersonApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.realperson.RealPersonApiService.class, porteInfo.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (realPersonApiService == null) {
            return;
        }
        com.mihoyo.platform.account.sdk.network.RxExtendKt.simpleSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.realperson.RealPersonApiService.DefaultImpls.getUserRealnameInfo$default(realPersonApiService, null, com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.createSign(new java.util.HashMap<>()), "stoken=" + loggedAccount$passport_sdk_release.getTokenStr() + ";mid=" + loggedAccount$passport_sdk_release.getMid(), 1, null)), new com.mihoyo.platform.account.sdk.login.realperson.RealPersonManager.AnonymousClass1(iGetRealnameInfoCallback), new com.mihoyo.platform.account.sdk.login.realperson.RealPersonManager.AnonymousClass2(iGetRealnameInfoCallback));
    }
}
