package com.mihoyo.platform.account.sdk.login.auth;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class AuthCalled {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.auth.AuthCalled INSTANCE = new com.mihoyo.platform.account.sdk.login.auth.AuthCalled();

    /* renamed from: com.mihoyo.platform.account.sdk.login.auth.AuthCalled$createAuthTicket$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.AuthTicketEntity>, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IActionTicketCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(com.mihoyo.platform.account.sdk.callback.IActionTicketCallback iActionTicketCallback) {
            super(1);
            this.$callback = iActionTicketCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.AuthTicketEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.AuthTicketEntity> commonResponse) {
            kotlin.jvm.internal.K.p(commonResponse, "it");
            if (commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.entity.AuthTicketEntity data = commonResponse.getData();
                java.lang.String ticket = data != null ? data.getTicket() : null;
                com.mihoyo.platform.account.sdk.callback.IActionTicketCallback iActionTicketCallback = this.$callback;
                if (iActionTicketCallback != null) {
                    if (ticket == null) {
                        ticket = "";
                    }
                    iActionTicketCallback.onSuccess(ticket);
                    return;
                }
                return;
            }
            if (!commonResponse.isTokenInvalid$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.callback.IActionTicketCallback iActionTicketCallback2 = this.$callback;
                if (iActionTicketCallback2 != null) {
                    java.lang.Integer retCode = commonResponse.getRetCode();
                    int iIntValue = retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR;
                    java.lang.String message = commonResponse.getMessage();
                    if (message == null) {
                        message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                    }
                    iActionTicketCallback2.onFailed(iIntValue, message);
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
            com.mihoyo.platform.account.sdk.callback.IActionTicketCallback iActionTicketCallback3 = this.$callback;
            if (iActionTicketCallback3 != null) {
                java.lang.Integer retCode2 = commonResponse.getRetCode();
                int iIntValue2 = retCode2 != null ? retCode2.intValue() : -100;
                java.lang.String message2 = commonResponse.getMessage();
                if (message2 == null) {
                    message2 = "登录态失效，请重新登录";
                }
                iActionTicketCallback3.onFailed(iIntValue2, message2);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.auth.AuthCalled$createAuthTicket$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IActionTicketCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(com.mihoyo.platform.account.sdk.callback.IActionTicketCallback iActionTicketCallback) {
            super(1);
            this.$callback = iActionTicketCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(th.getMessage());
            com.mihoyo.platform.account.sdk.callback.IActionTicketCallback iActionTicketCallback = this.$callback;
            if (iActionTicketCallback != null) {
                iActionTicketCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.auth.AuthCalled$getAuthLoginConfig$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06341 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.AuthLoginEntity>, Ky.N0> {
        final /* synthetic */ lz.p<java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, Ky.N0> $resultAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C06341(lz.p<? super java.lang.Integer, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, Ky.N0> pVar) {
            super(1);
            this.$resultAction = pVar;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.AuthLoginEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.AuthLoginEntity> commonResponse) {
            kotlin.jvm.internal.K.p(commonResponse, "it");
            if (commonResponse.isSuccess$passport_sdk_release()) {
                lz.p<java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, Ky.N0> pVar = this.$resultAction;
                com.mihoyo.platform.account.sdk.entity.AuthLoginEntity data = commonResponse.getData();
                java.lang.String appId = data != null ? data.getAppId() : null;
                com.mihoyo.platform.account.sdk.entity.AuthLoginEntity data2 = commonResponse.getData();
                java.lang.String appDisplayName = data2 != null ? data2.getAppDisplayName() : null;
                com.mihoyo.platform.account.sdk.entity.AuthLoginEntity data3 = commonResponse.getData();
                pVar.invoke(0, "", appId, appDisplayName, data3 != null ? data3.getAppIcon() : null);
                return;
            }
            this.$resultAction.invoke(-1, commonResponse.getMessage(), (java.lang.Object) null, (java.lang.Object) null, (java.lang.Object) null);
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("getAuthLoginConfig failed! code:" + commonResponse.getRetCode() + " msg:" + commonResponse.getMessage());
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.auth.AuthCalled$getAuthLoginConfig$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06352 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ lz.p<java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, Ky.N0> $resultAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C06352(lz.p<? super java.lang.Integer, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, Ky.N0> pVar) {
            super(1);
            this.$resultAction = pVar;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            this.$resultAction.invoke(-1, com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP, (java.lang.Object) null, (java.lang.Object) null, (java.lang.Object) null);
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(th.getMessage());
        }
    }

    private AuthCalled() {
    }

    public final void createAuthTicket(@D60.l com.mihoyo.platform.account.sdk.bean.GameAuthInfo gameAuthInfo, @D60.m com.mihoyo.platform.account.sdk.callback.IActionTicketCallback iActionTicketCallback) {
        kotlin.jvm.internal.K.p(gameAuthInfo, "authInfo");
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null) {
            if (iActionTicketCallback != null) {
                iActionTicketCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        if (loggedAccount$passport_sdk_release == null) {
            if (iActionTicketCallback != null) {
                iActionTicketCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR, "登录态失效，请重新登录");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, porteInfo.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            return;
        }
        java.lang.String str = "stoken=" + loggedAccount$passport_sdk_release.getTokenStr() + ";mid=" + loggedAccount$passport_sdk_release.getMid();
        java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("package_name", gameAuthInfo.getPackageName()), Ky.r0.a("signature", gameAuthInfo.getSignature()), Ky.r0.a("authorize_key", gameAuthInfo.getAuthKey())});
        com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
        com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.createAuthTicket$default(loginApiService, null, requestUtils.createSign(mapM), str, requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue(), new com.mihoyo.platform.account.sdk.login.auth.AuthCalled.AnonymousClass1(iActionTicketCallback), new com.mihoyo.platform.account.sdk.login.auth.AuthCalled.AnonymousClass2(iActionTicketCallback));
    }

    public final void getAuthLoginConfig(@D60.l java.lang.String str, @D60.l lz.p<? super java.lang.Integer, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, Ky.N0> pVar) {
        kotlin.jvm.internal.K.p(str, "authKey");
        kotlin.jvm.internal.K.p(pVar, "resultAction");
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getCdnBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            pVar.invoke(-1, com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP, (java.lang.Object) null, (java.lang.Object) null, (java.lang.Object) null);
        } else {
            com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.getAuthLoginConfig$default(loginApiService, null, com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.createSign(Ny.o0.M(new Ky.V[]{Ky.r0.a("authorize_key", str)})), str, 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue(), new com.mihoyo.platform.account.sdk.login.auth.AuthCalled.C06341(pVar), new com.mihoyo.platform.account.sdk.login.auth.AuthCalled.C06352(pVar));
        }
    }
}
