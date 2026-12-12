package com.mihoyo.platform.account.sdk.login;

@kotlin.jvm.internal.r0({"SMAP\nLoginManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginManager.kt\ncom/mihoyo/platform/account/sdk/login/LoginManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2131:1\n1#2:2132\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LoginManager {

    @D60.m
    private static com.mihoyo.platform.account.sdk.callback.ILoginFlowErrorListener loginFlowErrorListener;

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.LoginManager INSTANCE = new com.mihoyo.platform.account.sdk.login.LoginManager();

    @D60.l
    private static final java.util.Map<java.lang.String, java.lang.String> phoneActionTypeMap = new java.util.LinkedHashMap();

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.mihoyo.platform.account.sdk.constant.LogoutType.values().length];
            try {
                iArr[com.mihoyo.platform.account.sdk.constant.LogoutType.SERVER.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.constant.LogoutType.GAME_LOGOUT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.constant.LogoutType.TOKEN.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.constant.LogoutType.DELETE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$actionTicket$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>, Ky.N0> {
        final /* synthetic */ kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> $failedAction;
        final /* synthetic */ kotlin.jvm.functions.Function1<org.json.JSONObject, Ky.N0> $successAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(kotlin.jvm.functions.Function1<? super org.json.JSONObject, Ky.N0> function1, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, Ky.N0> function2) {
            super(1);
            this.$successAction = function1;
            this.$failedAction = function2;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object> commonResponse) {
            kotlin.jvm.internal.K.p(commonResponse, "it");
            if (commonResponse.isSuccess$passport_sdk_release()) {
                org.json.JSONObject jSONObject = new org.json.JSONObject();
                try {
                    jSONObject = new org.json.JSONObject(com.mihoyo.platform.utilities.JsonHelper.INSTANCE.toJSONString(commonResponse.getData()));
                } catch (java.lang.Exception e) {
                    e.printStackTrace();
                }
                this.$successAction.invoke(jSONObject);
                return;
            }
            if (!commonResponse.isTokenInvalid$passport_sdk_release()) {
                kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> function2 = this.$failedAction;
                java.lang.Integer retCode = commonResponse.getRetCode();
                java.lang.Integer numValueOf = java.lang.Integer.valueOf(retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR);
                java.lang.String message = commonResponse.getMessage();
                if (message == null) {
                    message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                }
                function2.invoke(numValueOf, message);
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
            kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> function22 = this.$failedAction;
            java.lang.Integer retCode2 = commonResponse.getRetCode();
            java.lang.Integer numValueOf2 = java.lang.Integer.valueOf(retCode2 != null ? retCode2.intValue() : -100);
            java.lang.String message2 = commonResponse.getMessage();
            if (message2 == null) {
                message2 = "登录态失效，请重新登录";
            }
            function22.invoke(numValueOf2, message2);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$actionTicket$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> $failedAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, Ky.N0> function2) {
            super(1);
            this.$failedAction = function2;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarmLocalNetworkError("createActionTicketByToken", th.getMessage());
            this.$failedAction.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th)), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$afterGameTokenLogin$4, reason: invalid class name */
    public static final class AnonymousClass4 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
        final /* synthetic */ java.lang.String $accountId;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;
        final /* synthetic */ java.lang.Integer $loginType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(java.lang.String str, java.lang.Integer num, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(0);
            this.$accountId = str;
            this.$loginType = num;
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m10invoke();
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m10invoke() {
            if (this.$accountId.length() > 0) {
                com.mihoyo.platform.account.sdk.db.AccountDao accountDao = com.mihoyo.platform.account.sdk.db.AccountDao.INSTANCE;
                java.lang.String str = this.$accountId;
                java.lang.Integer num = this.$loginType;
                accountDao.delete(str, num != null ? num.intValue() : com.mihoyo.platform.account.sdk.constant.LoginType.UN_KNOWN.getType());
            }
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onSuccess(com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getCurrentAccount());
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$afterLogin$1, reason: invalid class name and case insensitive filesystem */
    public static final class C05901 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05901(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(0);
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m11invoke();
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m11invoke() {
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onSuccess(com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getCurrentAccount());
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportLoginFinish$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, true, null, 2, null);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$afterLogin$2, reason: invalid class name and case insensitive filesystem */
    public static final class C05912 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.bean.Account $account;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05912(com.mihoyo.platform.account.sdk.bean.Account account, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(0);
            this.$account = account;
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m12invoke();
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m12invoke() {
            com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.saveAccount$passport_sdk_release(this.$account);
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onSuccess(this.$account);
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportLoginFinish$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, true, null, 2, null);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$afterLogin$3, reason: invalid class name */
    public static final class AnonymousClass3 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(0);
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m13invoke();
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m13invoke() {
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.MYS_SWITCH_ACCOUNT_ERROR, com.mihoyo.platform.account.sdk.constant.Tips.SWITCH_ACCOUNT_FAILED);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$createCrossToken$1, reason: invalid class name and case insensitive filesystem */
    public static final class C05921 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.CrossLoginTokenEntity>, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05921(com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback iCrossLoginCallback) {
            super(1);
            this.$callback = iCrossLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.CrossLoginTokenEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.CrossLoginTokenEntity> commonResponse) {
            if (commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback iCrossLoginCallback = this.$callback;
                com.mihoyo.platform.account.sdk.entity.CrossLoginTokenEntity data = commonResponse.getData();
                iCrossLoginCallback.onSuccess(data != null ? data.getUrl() : null);
                return;
            }
            com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback iCrossLoginCallback2 = this.$callback;
            java.lang.Integer retCode = commonResponse.getRetCode();
            int iIntValue = retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR;
            java.lang.String message = commonResponse.getMessage();
            if (message == null) {
                message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
            }
            iCrossLoginCallback2.onFailed(iIntValue, message);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$createCrossToken$2, reason: invalid class name and case insensitive filesystem */
    public static final class C05932 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05932(com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback iCrossLoginCallback) {
            super(1);
            this.$callback = iCrossLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarmLocalNetworkError("createCrossLoginToken", th.getMessage());
            this.$callback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$createCrossTokenByGameToken$1, reason: invalid class name and case insensitive filesystem */
    public static final class C05941 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.CrossLoginTokenEntity>, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05941(com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback iCrossLoginCallback) {
            super(1);
            this.$callback = iCrossLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.CrossLoginTokenEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.CrossLoginTokenEntity> commonResponse) {
            if (commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback iCrossLoginCallback = this.$callback;
                com.mihoyo.platform.account.sdk.entity.CrossLoginTokenEntity data = commonResponse.getData();
                iCrossLoginCallback.onSuccess(data != null ? data.getUrl() : null);
                return;
            }
            com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback iCrossLoginCallback2 = this.$callback;
            java.lang.Integer retCode = commonResponse.getRetCode();
            int iIntValue = retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR;
            java.lang.String message = commonResponse.getMessage();
            if (message == null) {
                message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
            }
            iCrossLoginCallback2.onFailed(iIntValue, message);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$createCrossTokenByGameToken$2, reason: invalid class name and case insensitive filesystem */
    public static final class C05952 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05952(com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback iCrossLoginCallback) {
            super(1);
            this.$callback = iCrossLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarmLocalNetworkError("createCrossLoginTokenByGameToken", th.getMessage());
            this.$callback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$exchangeToken$1, reason: invalid class name and case insensitive filesystem */
    public static final class C05961 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity>, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IExchangeTokenCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05961(com.mihoyo.platform.account.sdk.callback.IExchangeTokenCallback iExchangeTokenCallback) {
            super(1);
            this.$callback = iExchangeTokenCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity> commonResponse) {
            kotlin.jvm.internal.K.p(commonResponse, "it");
            if (commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity data = commonResponse.getData();
                com.mihoyo.platform.account.sdk.bean.Account account = data != null ? data.toAccount() : null;
                com.mihoyo.platform.account.sdk.callback.IExchangeTokenCallback iExchangeTokenCallback = this.$callback;
                if (iExchangeTokenCallback != null) {
                    iExchangeTokenCallback.onSuccess(account);
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.callback.IExchangeTokenCallback iExchangeTokenCallback2 = this.$callback;
            if (iExchangeTokenCallback2 != null) {
                java.lang.Integer retCode = commonResponse.getRetCode();
                int iIntValue = retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR;
                java.lang.String message = commonResponse.getMessage();
                if (message == null) {
                    message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                }
                iExchangeTokenCallback2.onFailed(iIntValue, message);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$exchangeToken$2, reason: invalid class name and case insensitive filesystem */
    public static final class C05972 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IExchangeTokenCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05972(com.mihoyo.platform.account.sdk.callback.IExchangeTokenCallback iExchangeTokenCallback) {
            super(1);
            this.$callback = iExchangeTokenCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarmLocalNetworkError("exchangeToken", th.getMessage());
            com.mihoyo.platform.account.sdk.callback.IExchangeTokenCallback iExchangeTokenCallback = this.$callback;
            if (iExchangeTokenCallback != null) {
                iExchangeTokenCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$fetchLoginConfig$1, reason: invalid class name and case insensitive filesystem */
    public static final class C05981 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.SwitchStatusEntity>, Ky.N0> {
        final /* synthetic */ kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.entity.SwitchConfig, Ky.N0> $successAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C05981(kotlin.jvm.functions.Function1<? super com.mihoyo.platform.account.sdk.entity.SwitchConfig, Ky.N0> function1) {
            super(1);
            this.$successAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(kotlin.jvm.functions.Function1 function1, com.mihoyo.platform.account.sdk.entity.SwitchConfig switchConfig) {
            kotlin.jvm.internal.K.p(function1, "$successAction");
            function1.invoke(switchConfig);
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.SwitchStatusEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.SwitchStatusEntity> commonResponse) {
            kotlin.jvm.internal.K.p(commonResponse, "it");
            if (commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.entity.SwitchStatusEntity data = commonResponse.getData();
                final com.mihoyo.platform.account.sdk.entity.SwitchConfig switchConfigMatchSwitchConfig = data != null ? data.matchSwitchConfig(com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getAppVersion()) : null;
                com.mihoyo.platform.account.sdk.config.LoginConfigUtils.INSTANCE.saveOrUpdate(switchConfigMatchSwitchConfig);
                android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper());
                final kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.entity.SwitchConfig, Ky.N0> function1 = this.$successAction;
                handler.postDelayed(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.sdk.login.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.mihoyo.platform.account.sdk.login.LoginManager.C05981.invoke$lambda$0(function1, switchConfigMatchSwitchConfig);
                    }
                }, 100L);
                return;
            }
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("fetchSwitchConfig failed! code:" + commonResponse.getRetCode() + " msg:" + commonResponse.getMessage());
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$fetchLoginConfig$2, reason: invalid class name and case insensitive filesystem */
    public static final class C05992 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        public static final com.mihoyo.platform.account.sdk.login.LoginManager.C05992 INSTANCE = new com.mihoyo.platform.account.sdk.login.LoginManager.C05992();

        public C05992() {
            super(1);
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            th.printStackTrace();
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$getCookieTokenBySToken$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06001 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity>, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06001(com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback) {
            super(1);
            this.$callback = iRefreshTokenCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity> commonResponse) {
            java.lang.Long expireTime;
            com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity;
            kotlin.jvm.internal.K.p(commonResponse, "it");
            boolean zIsSuccess$passport_sdk_release = commonResponse.isSuccess$passport_sdk_release();
            java.lang.String str = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
            java.lang.String tokenStr = null;
            if (zIsSuccess$passport_sdk_release) {
                com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity data = commonResponse.getData();
                if (data != null && (tokenEntity = data.getTokenEntity()) != null) {
                    tokenStr = tokenEntity.getTokenStr();
                }
                com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity data2 = commonResponse.getData();
                long jLongValue = (data2 == null || (expireTime = data2.getExpireTime()) == null) ? com.mihoyo.platform.account.sdk.constant.DefaultExpireTime.cookieTokenExpireTime : expireTime.longValue();
                if (tokenStr == null || tokenStr.length() <= 0) {
                    com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("refresh cookie token V2 response data err!");
                    com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback = this.$callback;
                    if (iRefreshTokenCallback != null) {
                        iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
                        return;
                    }
                    return;
                }
                com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE.saveCookieToken$passport_sdk_release(tokenStr, jLongValue);
                com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback2 = this.$callback;
                if (iRefreshTokenCallback2 != null) {
                    iRefreshTokenCallback2.onSuccess(tokenStr);
                    return;
                }
                return;
            }
            if (!commonResponse.isTokenInvalid$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback3 = this.$callback;
                if (iRefreshTokenCallback3 != null) {
                    java.lang.Integer retCode = commonResponse.getRetCode();
                    int iIntValue = retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR;
                    java.lang.String message = commonResponse.getMessage();
                    if (message != null) {
                        str = message;
                    }
                    iRefreshTokenCallback3.onFailed(iIntValue, str);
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
            com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback4 = this.$callback;
            if (iRefreshTokenCallback4 != null) {
                java.lang.Integer retCode2 = commonResponse.getRetCode();
                int iIntValue2 = retCode2 != null ? retCode2.intValue() : -100;
                java.lang.String message2 = commonResponse.getMessage();
                if (message2 == null) {
                    message2 = "登录态失效，请重新登录";
                }
                iRefreshTokenCallback4.onFailed(iIntValue2, message2);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$getCookieTokenBySToken$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06012 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06012(com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback) {
            super(1);
            this.$callback = iRefreshTokenCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarmLocalNetworkError("getCookieTokenBySToken", th.getMessage());
            com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback = this.$callback;
            if (iRefreshTokenCallback != null) {
                iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$getCookieTokenBySTokenV1$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06021 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetCookieTokenEntity>>, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06021(com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback) {
            super(1);
            this.$callback = iRefreshTokenCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) throws java.lang.NumberFormatException {
            invoke((X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetCookieTokenEntity>>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetCookieTokenEntity>> tVar) throws java.lang.NumberFormatException {
            java.lang.String message;
            java.lang.Integer retCode;
            java.lang.String message2;
            java.lang.Integer retCode2;
            com.mihoyo.platform.account.sdk.entity.GetCookieTokenEntity getCookieTokenEntity;
            kotlin.jvm.internal.K.p(tVar, "it");
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            java.lang.String str = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
            java.lang.String cookieToken = null;
            if (commonResponse != null && commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse2 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                if (commonResponse2 != null && (getCookieTokenEntity = (com.mihoyo.platform.account.sdk.entity.GetCookieTokenEntity) commonResponse2.getData()) != null) {
                    cookieToken = getCookieTokenEntity.getCookieToken();
                }
                if (cookieToken == null || cookieToken.length() <= 0) {
                    com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("refresh cookie token response data err!");
                    com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback = this.$callback;
                    if (iRefreshTokenCallback != null) {
                        iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
                        return;
                    }
                    return;
                }
                com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE.saveCookieTokenV1$passport_sdk_release(cookieToken, tVar.f().i("set-cookie"));
                com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback2 = this.$callback;
                if (iRefreshTokenCallback2 != null) {
                    iRefreshTokenCallback2.onSuccess(cookieToken);
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse3 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            if (commonResponse3 == null || !commonResponse3.isTokenInvalid$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback3 = this.$callback;
                if (iRefreshTokenCallback3 != null) {
                    com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse4 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                    int iIntValue = (commonResponse4 == null || (retCode = commonResponse4.getRetCode()) == null) ? com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR : retCode.intValue();
                    com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse5 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                    if (commonResponse5 != null && (message = commonResponse5.getMessage()) != null) {
                        str = message;
                    }
                    iRefreshTokenCallback3.onFailed(iIntValue, str);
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
            com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback4 = this.$callback;
            if (iRefreshTokenCallback4 != null) {
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse6 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                int iIntValue2 = (commonResponse6 == null || (retCode2 = commonResponse6.getRetCode()) == null) ? -100 : retCode2.intValue();
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse7 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                if (commonResponse7 == null || (message2 = commonResponse7.getMessage()) == null) {
                    message2 = "登录态失效，请重新登录";
                }
                iRefreshTokenCallback4.onFailed(iIntValue2, message2);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$getCookieTokenBySTokenV1$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06032 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06032(com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback) {
            super(1);
            this.$callback = iRefreshTokenCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarmLocalNetworkError("getCookieTokenBySTokenV1", th.getMessage());
            com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback = this.$callback;
            if (iRefreshTokenCallback != null) {
                iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$getLTokenBySToken$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06041 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity>, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06041(com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback) {
            super(1);
            this.$callback = iRefreshTokenCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity> commonResponse) {
            java.lang.Long expireTime;
            com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity;
            kotlin.jvm.internal.K.p(commonResponse, "it");
            boolean zIsSuccess$passport_sdk_release = commonResponse.isSuccess$passport_sdk_release();
            java.lang.String str = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
            java.lang.String tokenStr = null;
            if (zIsSuccess$passport_sdk_release) {
                com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity data = commonResponse.getData();
                if (data != null && (tokenEntity = data.getTokenEntity()) != null) {
                    tokenStr = tokenEntity.getTokenStr();
                }
                com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity data2 = commonResponse.getData();
                long jLongValue = (data2 == null || (expireTime = data2.getExpireTime()) == null) ? 31536000L : expireTime.longValue();
                if (tokenStr == null || tokenStr.length() <= 0) {
                    com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("refresh ltoken V2 response data err!");
                    com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback = this.$callback;
                    if (iRefreshTokenCallback != null) {
                        iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
                        return;
                    }
                    return;
                }
                com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE.saveLToken$passport_sdk_release(tokenStr, jLongValue);
                com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback2 = this.$callback;
                if (iRefreshTokenCallback2 != null) {
                    iRefreshTokenCallback2.onSuccess(tokenStr);
                    return;
                }
                return;
            }
            if (!commonResponse.isTokenInvalid$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback3 = this.$callback;
                if (iRefreshTokenCallback3 != null) {
                    java.lang.Integer retCode = commonResponse.getRetCode();
                    int iIntValue = retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR;
                    java.lang.String message = commonResponse.getMessage();
                    if (message != null) {
                        str = message;
                    }
                    iRefreshTokenCallback3.onFailed(iIntValue, str);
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
            com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback4 = this.$callback;
            if (iRefreshTokenCallback4 != null) {
                java.lang.Integer retCode2 = commonResponse.getRetCode();
                int iIntValue2 = retCode2 != null ? retCode2.intValue() : -100;
                java.lang.String message2 = commonResponse.getMessage();
                if (message2 == null) {
                    message2 = "登录态失效，请重新登录";
                }
                iRefreshTokenCallback4.onFailed(iIntValue2, message2);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$getLTokenBySToken$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06052 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06052(com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback) {
            super(1);
            this.$callback = iRefreshTokenCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarmLocalNetworkError("getLTokenBySToken", th.getMessage());
            com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback = this.$callback;
            if (iRefreshTokenCallback != null) {
                iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$getLTokenBySTokenV1$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06061 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetLTokenEntity>>, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06061(com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback) {
            super(1);
            this.$callback = iRefreshTokenCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) throws java.lang.NumberFormatException {
            invoke((X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetLTokenEntity>>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetLTokenEntity>> tVar) throws java.lang.NumberFormatException {
            java.lang.String message;
            java.lang.Integer retCode;
            java.lang.String message2;
            java.lang.Integer retCode2;
            com.mihoyo.platform.account.sdk.entity.GetLTokenEntity getLTokenEntity;
            kotlin.jvm.internal.K.p(tVar, "it");
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            java.lang.String str = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
            java.lang.String lToken = null;
            if (commonResponse != null && commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse2 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                if (commonResponse2 != null && (getLTokenEntity = (com.mihoyo.platform.account.sdk.entity.GetLTokenEntity) commonResponse2.getData()) != null) {
                    lToken = getLTokenEntity.getLToken();
                }
                if (lToken == null || lToken.length() <= 0) {
                    com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("refresh ltoken response data err!");
                    com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback = this.$callback;
                    if (iRefreshTokenCallback != null) {
                        iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
                        return;
                    }
                    return;
                }
                com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE.saveLTokenV1$passport_sdk_release(lToken, tVar.f().i("set-cookie"));
                com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback2 = this.$callback;
                if (iRefreshTokenCallback2 != null) {
                    iRefreshTokenCallback2.onSuccess(lToken);
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse3 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            if (commonResponse3 == null || !commonResponse3.isTokenInvalid$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback3 = this.$callback;
                if (iRefreshTokenCallback3 != null) {
                    com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse4 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                    int iB = (commonResponse4 == null || (retCode = commonResponse4.getRetCode()) == null) ? tVar.b() : retCode.intValue();
                    com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse5 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                    if (commonResponse5 != null && (message = commonResponse5.getMessage()) != null) {
                        str = message;
                    }
                    iRefreshTokenCallback3.onFailed(iB, str);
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
            com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback4 = this.$callback;
            if (iRefreshTokenCallback4 != null) {
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse6 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                int iIntValue = (commonResponse6 == null || (retCode2 = commonResponse6.getRetCode()) == null) ? -100 : retCode2.intValue();
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse7 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                if (commonResponse7 == null || (message2 = commonResponse7.getMessage()) == null) {
                    message2 = "登录态失效，请重新登录";
                }
                iRefreshTokenCallback4.onFailed(iIntValue, message2);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$getLTokenBySTokenV1$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06072 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06072(com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback) {
            super(1);
            this.$callback = iRefreshTokenCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarmLocalNetworkError("getLTokenBySTokenV1", th.getMessage());
            com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback = this.$callback;
            if (iRefreshTokenCallback != null) {
                iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByFlash$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06081 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>, Ky.N0> {
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByFlash$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C01021 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.entity.LoginEntity, Ky.N0> {
            final /* synthetic */ android.app.Activity $activity;
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01021(android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
                super(1);
                this.$activity = activity;
                this.$callback = iLoginCallback;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
                invoke((com.mihoyo.platform.account.sdk.entity.LoginEntity) obj);
                return Ky.N0.a;
            }

            public final void invoke(@D60.l com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity) {
                kotlin.jvm.internal.K.p(loginEntity, "newEntity");
                com.mihoyo.platform.account.sdk.login.LoginManager.afterLogin$default(com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE, this.$activity, com.mihoyo.platform.account.sdk.constant.LoginType.ONEKEY_LOGIN, loginEntity, this.$callback, null, null, false, I20.e.y, null);
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByFlash$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> {
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
                super(2);
                this.$callback = iLoginCallback;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                invoke(((java.lang.Number) obj).intValue(), (java.lang.String) obj2);
                return Ky.N0.a;
            }

            public final void invoke(int i, @D60.l java.lang.String str) {
                kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    iLoginCallback.onFailed(i, str);
                }
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByFlash$1$3, reason: invalid class name */
        public static final class AnonymousClass3 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Integer, Ky.N0> {
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
                super(1);
                this.$callback = iLoginCallback;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
                invoke(((java.lang.Number) obj).intValue());
                return Ky.N0.a;
            }

            public final void invoke(int i) {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    iLoginCallback.onCancel(i);
                }
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByFlash$1$4, reason: invalid class name */
        public static final class AnonymousClass4 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;
            final /* synthetic */ X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>> $it;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>> tVar) {
                super(0);
                this.$callback = iLoginCallback;
                this.$it = tVar;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke() {
                m14invoke();
                return Ky.N0.a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m14invoke() {
                java.lang.String message;
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse = (com.mihoyo.platform.account.sdk.network.CommonResponse) this.$it.a();
                    if (commonResponse == null || (message = commonResponse.getMessage()) == null) {
                        message = "";
                    }
                    iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.ACCOUNT_UNLOCK_FINISH, message);
                }
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByFlash$1$5, reason: invalid class name */
        public static final class AnonymousClass5 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
                super(0);
                this.$callback = iLoginCallback;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke() {
                m15invoke();
                return Ky.N0.a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m15invoke() {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    iLoginCallback.onCancel(com.mihoyo.platform.account.sdk.constant.ErrorCode.ACCOUNT_UNLOCK_CANCEL);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06081(android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(1);
            this.$activity = activity;
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>> tVar) {
            java.lang.String message;
            java.lang.Integer retCode;
            kotlin.jvm.internal.K.p(tVar, "it");
            com.mihoyo.platform.account.sdk.network.INetworkProgressListener listener$passport_sdk_release = com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.getListener$passport_sdk_release();
            if (listener$passport_sdk_release != null) {
                listener$passport_sdk_release.onNetworkStop();
            }
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            if (commonResponse != null && commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
                android.app.Activity activity = this.$activity;
                com.mihoyo.platform.account.sdk.constant.LoginType loginType = com.mihoyo.platform.account.sdk.constant.LoginType.ONEKEY_LOGIN;
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse2 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                com.mihoyo.platform.account.sdk.login.LoginManager.afterLogin$default(loginManager, activity, loginType, commonResponse2 != null ? (com.mihoyo.platform.account.sdk.entity.LoginEntity) commonResponse2.getData() : null, this.$callback, null, null, false, I20.e.y, null);
                return;
            }
            if (com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.processRisk(this.$activity, com.mihoyo.platform.account.sdk.constant.LoginType.ONEKEY_LOGIN.getType(), "", tVar, new com.mihoyo.platform.account.sdk.login.LoginManager.C06081.C01021(this.$activity, this.$callback), new com.mihoyo.platform.account.sdk.login.LoginManager.C06081.AnonymousClass2(this.$callback), new com.mihoyo.platform.account.sdk.login.LoginManager.C06081.AnonymousClass3(this.$callback)) || com.mihoyo.platform.account.sdk.risk.web.UnLockWebHelper.INSTANCE.dealAccountLock(this.$activity, tVar, "", new com.mihoyo.platform.account.sdk.login.LoginManager.C06081.AnonymousClass4(this.$callback, tVar), new com.mihoyo.platform.account.sdk.login.LoginManager.C06081.AnonymousClass5(this.$callback))) {
                return;
            }
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse3 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                int iB = (commonResponse3 == null || (retCode = commonResponse3.getRetCode()) == null) ? tVar.b() : retCode.intValue();
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse4 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                if (commonResponse4 == null || (message = commonResponse4.getMessage()) == null) {
                    message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                }
                iLoginCallback.onFailed(iB, message);
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE;
            int code = com.mihoyo.platform.account.sdk.constant.OneKeyLoginErrCode.PASSPORT.getCode();
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse5 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            sb.append(commonResponse5 != null ? commonResponse5.getRetCode() : null);
            sb.append(' ');
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse6 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            sb.append(commonResponse6 != null ? commonResponse6.getMessage() : null);
            porteReportUtils.reportOneKeyLoginError(code, sb.toString());
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByFlash$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06092 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06092(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(1);
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.network.INetworkProgressListener listener$passport_sdk_release = com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.getListener$passport_sdk_release();
            if (listener$passport_sdk_release != null) {
                listener$passport_sdk_release.onNetworkStop();
            }
            com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
            java.lang.String loginBaseUrl$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release();
            java.lang.String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            loginManager.loginRequestErrorReport(loginBaseUrl$passport_sdk_release, "account/ma-cn-passport/app/loginByFlash", message);
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportOneKeyLoginError(com.mihoyo.platform.account.sdk.constant.OneKeyLoginErrCode.NETWORK.getCode(), th.toString());
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByGameToken$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06101 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetTokenByOldTokenEntity>, Ky.N0> {
        final /* synthetic */ int $accountId;
        final /* synthetic */ java.lang.Integer $accountType;
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;
        final /* synthetic */ java.lang.Integer $loginType;
        final /* synthetic */ java.lang.String $nickName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06101(android.app.Activity activity, int i, java.lang.Integer num, java.lang.Integer num2, java.lang.String str, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(1);
            this.$activity = activity;
            this.$accountId = i;
            this.$loginType = num;
            this.$accountType = num2;
            this.$nickName = str;
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetTokenByOldTokenEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetTokenByOldTokenEntity> commonResponse) {
            kotlin.jvm.internal.K.p(commonResponse, "it");
            if (commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.afterGameTokenLogin(this.$activity, java.lang.String.valueOf(this.$accountId), this.$loginType, this.$accountType, this.$nickName, commonResponse.getData(), this.$callback);
                return;
            }
            if (!commonResponse.isTokenInvalid$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    java.lang.Integer retCode = commonResponse.getRetCode();
                    int iIntValue = retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR;
                    java.lang.String message = commonResponse.getMessage();
                    if (message == null) {
                        message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                    }
                    iLoginCallback.onFailed(iIntValue, message);
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.PorteAccountManager porteAccountManager = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE;
            java.lang.String strValueOf = java.lang.String.valueOf(this.$accountId);
            java.lang.Integer num = this.$loginType;
            porteAccountManager.clearAccount$passport_sdk_release(strValueOf, num != null ? num.intValue() : com.mihoyo.platform.account.sdk.constant.LoginType.UN_KNOWN.getType(), true);
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback2 = this.$callback;
            if (iLoginCallback2 != null) {
                java.lang.Integer retCode2 = commonResponse.getRetCode();
                int iIntValue2 = retCode2 != null ? retCode2.intValue() : -100;
                java.lang.String message2 = commonResponse.getMessage();
                if (message2 == null) {
                    message2 = "登录态失效，请重新登录";
                }
                iLoginCallback2.onFailed(iIntValue2, message2);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByGameToken$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06112 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06112(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(1);
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
            java.lang.String loginBaseUrl$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release();
            java.lang.String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            loginManager.loginRequestErrorReport(loginBaseUrl$passport_sdk_release, "account/ma-cn-session/app/getTokenByGameToken", message);
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByMobileCaptcha$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06121 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>, Ky.N0> {
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;
        final /* synthetic */ java.lang.String $mobile;

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByMobileCaptcha$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C01031 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.entity.LoginEntity, Ky.N0> {
            final /* synthetic */ android.app.Activity $activity;
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01031(android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
                super(1);
                this.$activity = activity;
                this.$callback = iLoginCallback;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
                invoke((com.mihoyo.platform.account.sdk.entity.LoginEntity) obj);
                return Ky.N0.a;
            }

            public final void invoke(@D60.l com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity) {
                kotlin.jvm.internal.K.p(loginEntity, "newEntity");
                com.mihoyo.platform.account.sdk.login.LoginManager.afterLogin$default(com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE, this.$activity, com.mihoyo.platform.account.sdk.constant.LoginType.SMS_LOGIN, loginEntity, this.$callback, null, null, false, I20.e.y, null);
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByMobileCaptcha$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> {
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
                super(2);
                this.$callback = iLoginCallback;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                invoke(((java.lang.Number) obj).intValue(), (java.lang.String) obj2);
                return Ky.N0.a;
            }

            public final void invoke(int i, @D60.l java.lang.String str) {
                kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    iLoginCallback.onFailed(i, str);
                }
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByMobileCaptcha$1$3, reason: invalid class name */
        public static final class AnonymousClass3 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Integer, Ky.N0> {
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
                super(1);
                this.$callback = iLoginCallback;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
                invoke(((java.lang.Number) obj).intValue());
                return Ky.N0.a;
            }

            public final void invoke(int i) {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    iLoginCallback.onCancel(i);
                }
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByMobileCaptcha$1$4, reason: invalid class name */
        public static final class AnonymousClass4 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;
            final /* synthetic */ X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>> $it;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>> tVar) {
                super(0);
                this.$callback = iLoginCallback;
                this.$it = tVar;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke() {
                m16invoke();
                return Ky.N0.a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m16invoke() {
                java.lang.String message;
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse = (com.mihoyo.platform.account.sdk.network.CommonResponse) this.$it.a();
                    if (commonResponse == null || (message = commonResponse.getMessage()) == null) {
                        message = "";
                    }
                    iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.ACCOUNT_UNLOCK_FINISH, message);
                }
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByMobileCaptcha$1$5, reason: invalid class name */
        public static final class AnonymousClass5 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
                super(0);
                this.$callback = iLoginCallback;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke() {
                m17invoke();
                return Ky.N0.a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m17invoke() {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    iLoginCallback.onCancel(com.mihoyo.platform.account.sdk.constant.ErrorCode.ACCOUNT_UNLOCK_CANCEL);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06121(android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, java.lang.String str) {
            super(1);
            this.$activity = activity;
            this.$callback = iLoginCallback;
            this.$mobile = str;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>> tVar) {
            java.lang.String message;
            java.lang.Integer retCode;
            kotlin.jvm.internal.K.p(tVar, "it");
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            if (commonResponse != null && commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
                android.app.Activity activity = this.$activity;
                com.mihoyo.platform.account.sdk.constant.LoginType loginType = com.mihoyo.platform.account.sdk.constant.LoginType.SMS_LOGIN;
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse2 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                com.mihoyo.platform.account.sdk.login.LoginManager.afterLogin$default(loginManager, activity, loginType, commonResponse2 != null ? (com.mihoyo.platform.account.sdk.entity.LoginEntity) commonResponse2.getData() : null, this.$callback, null, null, false, I20.e.y, null);
                return;
            }
            com.mihoyo.platform.account.sdk.login.LoginManager loginManager2 = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
            android.app.Activity activity2 = this.$activity;
            com.mihoyo.platform.account.sdk.constant.LoginType loginType2 = com.mihoyo.platform.account.sdk.constant.LoginType.SMS_LOGIN;
            if (loginManager2.processRisk(activity2, loginType2.getType(), this.$mobile, tVar, new com.mihoyo.platform.account.sdk.login.LoginManager.C06121.C01031(this.$activity, this.$callback), new com.mihoyo.platform.account.sdk.login.LoginManager.C06121.AnonymousClass2(this.$callback), new com.mihoyo.platform.account.sdk.login.LoginManager.C06121.AnonymousClass3(this.$callback)) || com.mihoyo.platform.account.sdk.risk.web.UnLockWebHelper.INSTANCE.dealAccountLock(this.$activity, tVar, this.$mobile, new com.mihoyo.platform.account.sdk.login.LoginManager.C06121.AnonymousClass4(this.$callback, tVar), new com.mihoyo.platform.account.sdk.login.LoginManager.C06121.AnonymousClass5(this.$callback))) {
                return;
            }
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse3 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                int iB = (commonResponse3 == null || (retCode = commonResponse3.getRetCode()) == null) ? tVar.b() : retCode.intValue();
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse4 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                if (commonResponse4 == null || (message = commonResponse4.getMessage()) == null) {
                    message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                }
                iLoginCallback.onFailed(iB, message);
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportLoginFinishFailed(loginType2.getType());
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByMobileCaptcha$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06132 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06132(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(1);
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
            java.lang.String loginBaseUrl$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release();
            java.lang.String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            loginManager.loginRequestErrorReport(loginBaseUrl$passport_sdk_release, "account/ma-cn-passport/app/loginByMobileCaptcha", message);
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportLoginFinishFailed(com.mihoyo.platform.account.sdk.constant.LoginType.SMS_LOGIN.getType());
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByPassword$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06141 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>, Ky.N0> {
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;
        final /* synthetic */ java.lang.String $password;
        final /* synthetic */ java.lang.String $username;

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByPassword$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.entity.LoginEntity, Ky.N0> {
            final /* synthetic */ android.app.Activity $activity;
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;
            final /* synthetic */ java.lang.String $username;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, java.lang.String str) {
                super(1);
                this.$activity = activity;
                this.$callback = iLoginCallback;
                this.$username = str;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
                invoke((com.mihoyo.platform.account.sdk.entity.LoginEntity) obj);
                return Ky.N0.a;
            }

            public final void invoke(@D60.l com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity) {
                kotlin.jvm.internal.K.p(loginEntity, "newEntity");
                com.mihoyo.platform.account.sdk.login.LoginManager.afterLogin$default(com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE, this.$activity, com.mihoyo.platform.account.sdk.constant.LoginType.PWD_LOGIN, loginEntity, this.$callback, this.$username, null, false, 96, null);
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByPassword$1$3, reason: invalid class name */
        public static final class AnonymousClass3 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> {
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
                super(2);
                this.$callback = iLoginCallback;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                invoke(((java.lang.Number) obj).intValue(), (java.lang.String) obj2);
                return Ky.N0.a;
            }

            public final void invoke(int i, @D60.l java.lang.String str) {
                kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    iLoginCallback.onFailed(i, str);
                }
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByPassword$1$4, reason: invalid class name */
        public static final class AnonymousClass4 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Integer, Ky.N0> {
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
                super(1);
                this.$callback = iLoginCallback;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
                invoke(((java.lang.Number) obj).intValue());
                return Ky.N0.a;
            }

            public final void invoke(int i) {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    iLoginCallback.onCancel(i);
                }
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByPassword$1$5, reason: invalid class name */
        public static final class AnonymousClass5 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;
            final /* synthetic */ X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>> $it;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>> tVar) {
                super(0);
                this.$callback = iLoginCallback;
                this.$it = tVar;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke() {
                m18invoke();
                return Ky.N0.a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m18invoke() {
                java.lang.String message;
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse = (com.mihoyo.platform.account.sdk.network.CommonResponse) this.$it.a();
                    if (commonResponse == null || (message = commonResponse.getMessage()) == null) {
                        message = "";
                    }
                    iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.ACCOUNT_UNLOCK_FINISH, message);
                }
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByPassword$1$6, reason: invalid class name */
        public static final class AnonymousClass6 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
                super(0);
                this.$callback = iLoginCallback;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke() {
                m19invoke();
                return Ky.N0.a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m19invoke() {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    iLoginCallback.onCancel(com.mihoyo.platform.account.sdk.constant.ErrorCode.ACCOUNT_UNLOCK_CANCEL);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06141(android.app.Activity activity, java.lang.String str, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, java.lang.String str2) {
            super(1);
            this.$activity = activity;
            this.$username = str;
            this.$callback = iLoginCallback;
            this.$password = str2;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>> tVar) {
            java.lang.String message;
            java.lang.Integer retCode;
            kotlin.jvm.internal.K.p(tVar, "it");
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            if (commonResponse != null && commonResponse.isNeedAigis$passport_sdk_release()) {
                java.lang.String strI = tVar.f().i("x-rpc-aigis");
                com.mihoyo.platform.account.sdk.jiyan.JiyanUtils jiyanUtils = com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.INSTANCE;
                final android.app.Activity activity = this.$activity;
                final java.lang.String str = this.$username;
                final java.lang.String str2 = this.$password;
                final com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                jiyanUtils.loginGeeTest(activity, strI, new com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeVerifyCallback() { // from class: com.mihoyo.platform.account.sdk.login.LoginManager.loginByPassword.1.1
                    @Override // com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeVerifyCallback
                    public void onCancel() {
                        com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback2 = iLoginCallback;
                        if (iLoginCallback2 != null) {
                            iLoginCallback2.onCancel(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CANCEL_GEE_VERIFY);
                        }
                        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportLoginFinishFailed(com.mihoyo.platform.account.sdk.constant.LoginType.PWD_LOGIN.getType());
                    }

                    @Override // com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeVerifyCallback
                    public void onFailed(int i, @D60.l java.lang.String str3) {
                        kotlin.jvm.internal.K.p(str3, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                        com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback2 = iLoginCallback;
                        if (iLoginCallback2 != null) {
                            iLoginCallback2.onFailed(i, str3);
                        }
                        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportLoginFinishFailed(com.mihoyo.platform.account.sdk.constant.LoginType.PWD_LOGIN.getType());
                    }

                    @Override // com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeVerifyCallback
                    public void onSuccess(@D60.m java.lang.String str3) {
                        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.loginByPassword(activity, str3, str, str2, iLoginCallback);
                    }
                });
                return;
            }
            com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
            android.app.Activity activity2 = this.$activity;
            com.mihoyo.platform.account.sdk.constant.LoginType loginType = com.mihoyo.platform.account.sdk.constant.LoginType.PWD_LOGIN;
            int type = loginType.getType();
            java.lang.String str3 = this.$username;
            if (loginManager.processRisk(activity2, type, str3, tVar, new com.mihoyo.platform.account.sdk.login.LoginManager.C06141.AnonymousClass2(this.$activity, this.$callback, str3), new com.mihoyo.platform.account.sdk.login.LoginManager.C06141.AnonymousClass3(this.$callback), new com.mihoyo.platform.account.sdk.login.LoginManager.C06141.AnonymousClass4(this.$callback)) || com.mihoyo.platform.account.sdk.risk.web.UnLockWebHelper.INSTANCE.dealAccountLock(this.$activity, tVar, this.$username, new com.mihoyo.platform.account.sdk.login.LoginManager.C06141.AnonymousClass5(this.$callback, tVar), new com.mihoyo.platform.account.sdk.login.LoginManager.C06141.AnonymousClass6(this.$callback))) {
                return;
            }
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse2 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            if (commonResponse2 != null && commonResponse2.isSuccess$passport_sdk_release()) {
                android.app.Activity activity3 = this.$activity;
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse3 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                com.mihoyo.platform.account.sdk.login.LoginManager.afterLogin$default(loginManager, activity3, loginType, commonResponse3 != null ? (com.mihoyo.platform.account.sdk.entity.LoginEntity) commonResponse3.getData() : null, this.$callback, this.$username, null, false, 96, null);
                return;
            }
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback2 = this.$callback;
            if (iLoginCallback2 != null) {
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse4 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                int iB = (commonResponse4 == null || (retCode = commonResponse4.getRetCode()) == null) ? tVar.b() : retCode.intValue();
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse5 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                if (commonResponse5 == null || (message = commonResponse5.getMessage()) == null) {
                    message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                }
                iLoginCallback2.onFailed(iB, message);
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportLoginFinishFailed(loginType.getType());
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginByPassword$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06152 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06152(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(1);
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
            java.lang.String loginBaseUrl$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release();
            java.lang.String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            loginManager.loginRequestErrorReport(loginBaseUrl$passport_sdk_release, "account/ma-cn-passport/app/loginByPassword", message);
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportLoginFinishFailed(com.mihoyo.platform.account.sdk.constant.LoginType.PWD_LOGIN.getType());
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginBySToken$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06161 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetTokenByOldTokenEntity>, Ky.N0> {
        final /* synthetic */ java.lang.Integer $accountType;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;
        final /* synthetic */ java.lang.Integer $loginType;
        final /* synthetic */ java.lang.String $stuid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06161(java.lang.String str, java.lang.Integer num, java.lang.Integer num2, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(1);
            this.$stuid = str;
            this.$loginType = num;
            this.$accountType = num2;
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetTokenByOldTokenEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetTokenByOldTokenEntity> commonResponse) {
            kotlin.jvm.internal.K.p(commonResponse, "it");
            if (commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.PorteAccountManager porteAccountManager = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE;
                java.lang.String str = this.$stuid;
                java.lang.Integer num = this.$loginType;
                porteAccountManager.clearAccount$passport_sdk_release(str, num != null ? num.intValue() : com.mihoyo.platform.account.sdk.constant.LoginType.UN_KNOWN.getType(), true);
                com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.afterSTokenLogin(this.$loginType, this.$accountType, commonResponse.getData(), this.$callback);
                return;
            }
            if (!commonResponse.isTokenInvalid$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    java.lang.Integer retCode = commonResponse.getRetCode();
                    int iIntValue = retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR;
                    java.lang.String message = commonResponse.getMessage();
                    if (message == null) {
                        message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                    }
                    iLoginCallback.onFailed(iIntValue, message);
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.PorteAccountManager porteAccountManager2 = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE;
            java.lang.String str2 = this.$stuid;
            java.lang.Integer num2 = this.$loginType;
            porteAccountManager2.clearAccount$passport_sdk_release(str2, num2 != null ? num2.intValue() : com.mihoyo.platform.account.sdk.constant.LoginType.UN_KNOWN.getType(), true);
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback2 = this.$callback;
            if (iLoginCallback2 != null) {
                java.lang.Integer retCode2 = commonResponse.getRetCode();
                int iIntValue2 = retCode2 != null ? retCode2.intValue() : -100;
                java.lang.String message2 = commonResponse.getMessage();
                if (message2 == null) {
                    message2 = "登录态失效，请重新登录";
                }
                iLoginCallback2.onFailed(iIntValue2, message2);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginBySToken$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06172 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06172(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(1);
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
            java.lang.String loginBaseUrl$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release();
            java.lang.String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            loginManager.loginRequestErrorReport(loginBaseUrl$passport_sdk_release, "account/ma-cn-session/app/getTokenBySToken", message);
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginRefresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06191 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.VerifyUserInfoEntity>, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06191(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(1);
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.VerifyUserInfoEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.VerifyUserInfoEntity> commonResponse) {
            com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity;
            kotlin.jvm.internal.K.p(commonResponse, "it");
            if (!commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    java.lang.Integer retCode = commonResponse.getRetCode();
                    int iIntValue = retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR;
                    java.lang.String message = commonResponse.getMessage();
                    if (message == null) {
                        message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                    }
                    iLoginCallback.onFailed(iIntValue, message);
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.entity.VerifyUserInfoEntity data = commonResponse.getData();
            java.lang.String mid = (data == null || (userInfoEntity = data.getUserInfoEntity()) == null) ? null : userInfoEntity.getMid();
            com.mihoyo.platform.account.sdk.PorteAccountManager porteAccountManager = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE;
            com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = porteAccountManager.getLoggedAccount$passport_sdk_release();
            java.lang.String mid2 = loggedAccount$passport_sdk_release != null ? loggedAccount$passport_sdk_release.getMid() : null;
            if (mid != null && mid.length() != 0 && mid2 != null && mid2.length() != 0 && kotlin.jvm.internal.K.g(mid, mid2)) {
                com.mihoyo.platform.account.sdk.bean.Account.update$default(loggedAccount$passport_sdk_release, commonResponse.getData().getNeedRealPerson(), null, null, commonResponse.getData().getUserInfoEntity(), 6, null);
                porteAccountManager.saveAccount$passport_sdk_release(loggedAccount$passport_sdk_release);
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback2 = this.$callback;
                if (iLoginCallback2 != null) {
                    iLoginCallback2.onSuccess(loggedAccount$passport_sdk_release);
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("porte", (16 & 2) != 0 ? null : "login_refresh", -1, "internal error, mid[" + mid + "]-[" + mid2 + ']', (16 & 16) != 0 ? null : null);
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback3 = this.$callback;
            if (iLoginCallback3 != null) {
                iLoginCallback3.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_PARAM_PARSE_ERROR, "");
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginRefresh$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06202 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06202(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(1);
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
            java.lang.String loginBaseUrl$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release();
            java.lang.String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            loginManager.loginRequestErrorReport(loginBaseUrl$passport_sdk_release, "account/ma-cn-session/app/getUserInfo", message);
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
        }
    }

    @kotlin.jvm.internal.r0({"SMAP\nLoginManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginManager.kt\ncom/mihoyo/platform/account/sdk/login/LoginManager$loginSwitch$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2131:1\n1#2:2132\n*E\n"})
    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginSwitch$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06211 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginVerifyEntity>, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.bean.Account $account;
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginSwitch$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C01051 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
            final /* synthetic */ com.mihoyo.platform.account.sdk.bean.Account $account;
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01051(com.mihoyo.platform.account.sdk.bean.Account account, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
                super(0);
                this.$account = account;
                this.$callback = iLoginCallback;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke() {
                m20invoke();
                return Ky.N0.a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m20invoke() {
                com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.saveAccount$passport_sdk_release(this.$account);
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    iLoginCallback.onSuccess(this.$account);
                }
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginSwitch$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
                super(0);
                this.$callback = iLoginCallback;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke() {
                m21invoke();
                return Ky.N0.a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m21invoke() {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.MYS_SWITCH_ACCOUNT_ERROR, com.mihoyo.platform.account.sdk.constant.Tips.SWITCH_ACCOUNT_FAILED);
                }
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginSwitch$1$3, reason: invalid class name */
        public static final class AnonymousClass3 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
                super(0);
                this.$callback = iLoginCallback;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke() {
                m22invoke();
                return Ky.N0.a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m22invoke() {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    iLoginCallback.onSuccess(com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getCurrentAccount());
                }
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginSwitch$1$4, reason: invalid class name */
        public static final class AnonymousClass4 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
            final /* synthetic */ com.mihoyo.platform.account.sdk.bean.Account $account;
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(com.mihoyo.platform.account.sdk.bean.Account account, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
                super(0);
                this.$account = account;
                this.$callback = iLoginCallback;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke() {
                m23invoke();
                return Ky.N0.a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m23invoke() {
                com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.saveAccount$passport_sdk_release(this.$account);
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    iLoginCallback.onSuccess(this.$account);
                }
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginSwitch$1$5, reason: invalid class name */
        public static final class AnonymousClass5 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
                super(0);
                this.$callback = iLoginCallback;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke() {
                m24invoke();
                return Ky.N0.a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m24invoke() {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.MYS_SWITCH_ACCOUNT_ERROR, com.mihoyo.platform.account.sdk.constant.Tips.SWITCH_ACCOUNT_FAILED);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06211(com.mihoyo.platform.account.sdk.bean.Account account, android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(1);
            this.$account = account;
            this.$activity = activity;
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginVerifyEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginVerifyEntity> commonResponse) {
            java.lang.String mid;
            java.lang.Integer retCode;
            java.lang.String mid2;
            kotlin.jvm.internal.K.p(commonResponse, "it");
            if (commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.entity.LoginVerifyEntity data = commonResponse.getData();
                if ((data != null ? data.getUserInfoEntity() : null) == null) {
                    com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
                    com.mihoyo.platform.account.sdk.bean.Account account = this.$account;
                    loginManager.checkSwitchAccountMys$passport_sdk_release(account, new com.mihoyo.platform.account.sdk.login.LoginManager.C06211.C01051(account, this.$callback), new com.mihoyo.platform.account.sdk.login.LoginManager.C06211.AnonymousClass2(this.$callback));
                    return;
                }
                com.mihoyo.platform.account.sdk.bean.Account.update$default(this.$account, commonResponse.getData().getNeedRealPerson(), null, commonResponse.getData().getNewToken(), commonResponse.getData().getUserInfoEntity(), 2, null);
                com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity = commonResponse.getData().getRealNameInfoEntity();
                if (realNameInfoEntity == null || !realNameInfoEntity.getRequired()) {
                    com.mihoyo.platform.account.sdk.login.LoginManager loginManager2 = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
                    com.mihoyo.platform.account.sdk.bean.Account account2 = this.$account;
                    loginManager2.checkSwitchAccountMys$passport_sdk_release(account2, new com.mihoyo.platform.account.sdk.login.LoginManager.C06211.AnonymousClass4(account2, this.$callback), new com.mihoyo.platform.account.sdk.login.LoginManager.C06211.AnonymousClass5(this.$callback));
                    return;
                }
                com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.setCurrentAccount$passport_sdk_release(this.$account, false);
                if (com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.isLoginRealNameEnable$passport_sdk_release()) {
                    com.mihoyo.platform.account.sdk.login.LoginManager loginManager3 = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
                    android.app.Activity activity = this.$activity;
                    java.lang.String actionType = realNameInfoEntity.getActionType();
                    java.lang.String actionTicket = realNameInfoEntity.getActionTicket();
                    com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                    loginManager3.loginRealName(activity, null, actionType, actionTicket, iLoginCallback, new com.mihoyo.platform.account.sdk.login.LoginManager.C06211.AnonymousClass3(iLoginCallback));
                } else {
                    java.lang.String actionType2 = realNameInfoEntity.getActionType();
                    int i = kotlin.jvm.internal.K.g(actionType2, com.mihoyo.platform.account.sdk.constant.PorteConst.ADD_REALNAME_ACTION) ? com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_REALNAME_ERROR : kotlin.jvm.internal.K.g(actionType2, com.mihoyo.platform.account.sdk.constant.PorteConst.UPDATE_REALNAME_ACTION) ? com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_REBIND_REALNAME_ERROR : com.mihoyo.platform.account.sdk.constant.ErrorCode.UKNOWN_ERROR;
                    com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback2 = this.$callback;
                    if (iLoginCallback2 != null) {
                        java.lang.String actionTicket2 = realNameInfoEntity.getActionTicket();
                        iLoginCallback2.onFailed(i, actionTicket2 != null ? actionTicket2 : "");
                    }
                }
                com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(rs.C1539a.h, "mys_account_list_verify", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, "need realname"), Ky.r0.a("action_type", realNameInfoEntity.getActionType())}));
                return;
            }
            if (commonResponse.isTokenInvalid$passport_sdk_release() || ((retCode = commonResponse.getRetCode()) != null && retCode.intValue() == -3001)) {
                com.mihoyo.platform.account.sdk.PorteTokenManager porteTokenManager = com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE;
                java.lang.String mid3 = this.$account.getMid();
                porteTokenManager.clearWebTokens$passport_sdk_release(mid3 != null ? mid3 : "");
                java.lang.String mid4 = this.$account.getMid();
                if (mid4 != null && mid4.length() != 0 && (mid = this.$account.getMid()) != null) {
                    com.mihoyo.platform.account.sdk.db.AccountDao.INSTANCE.delete(mid, this.$account.getLoginType());
                }
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback3 = this.$callback;
                if (iLoginCallback3 != null) {
                    iLoginCallback3.onFailed(-100, "登录态失效，请重新登录");
                    return;
                }
                return;
            }
            java.lang.Integer retCode2 = commonResponse.getRetCode();
            if (retCode2 == null || retCode2.intValue() != -3283) {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback4 = this.$callback;
                if (iLoginCallback4 != null) {
                    java.lang.Integer retCode3 = commonResponse.getRetCode();
                    int iIntValue = retCode3 != null ? retCode3.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR;
                    java.lang.String message = commonResponse.getMessage();
                    if (message == null) {
                        message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                    }
                    iLoginCallback4.onFailed(iIntValue, message);
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.PorteTokenManager porteTokenManager2 = com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE;
            java.lang.String mid5 = this.$account.getMid();
            porteTokenManager2.clearWebTokens$passport_sdk_release(mid5 != null ? mid5 : "");
            java.lang.String mid6 = this.$account.getMid();
            if (mid6 != null && mid6.length() != 0 && (mid2 = this.$account.getMid()) != null) {
                com.mihoyo.platform.account.sdk.db.AccountDao.INSTANCE.delete(mid2, this.$account.getLoginType());
            }
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback5 = this.$callback;
            if (iLoginCallback5 != null) {
                java.lang.String message2 = commonResponse.getMessage();
                iLoginCallback5.onFailed(-100, message2 != null ? message2 : "登录态失效，请重新登录");
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginSwitch$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06222 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06222(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(1);
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
            java.lang.String loginBaseUrl$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release();
            java.lang.String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            loginManager.loginRequestErrorReport(loginBaseUrl$passport_sdk_release, "account/ma-cn-session/app/verify", message);
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginVerify$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06231 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginVerifyEntity>, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.bean.Account $account;
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginVerify$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C01061 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01061(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
                super(0);
                this.$callback = iLoginCallback;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke() {
                m25invoke();
                return Ky.N0.a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m25invoke() {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                if (iLoginCallback != null) {
                    iLoginCallback.onSuccess(com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getCurrentAccount());
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06231(com.mihoyo.platform.account.sdk.bean.Account account, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, android.app.Activity activity) {
            super(1);
            this.$account = account;
            this.$callback = iLoginCallback;
            this.$activity = activity;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginVerifyEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginVerifyEntity> commonResponse) {
            java.lang.Integer retCode;
            kotlin.jvm.internal.K.p(commonResponse, "it");
            if (!commonResponse.isSuccess$passport_sdk_release()) {
                if (!commonResponse.isTokenInvalid$passport_sdk_release() && ((retCode = commonResponse.getRetCode()) == null || retCode.intValue() != -3001)) {
                    com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                    if (iLoginCallback != null) {
                        java.lang.Integer retCode2 = commonResponse.getRetCode();
                        int iIntValue = retCode2 != null ? retCode2.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR;
                        java.lang.String message = commonResponse.getMessage();
                        if (message == null) {
                            message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                        }
                        iLoginCallback.onFailed(iIntValue, message);
                        return;
                    }
                    return;
                }
                com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper porteCustomUIHelper = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE;
                if (porteCustomUIHelper.getLogoutHandler$passport_sdk_release() != null) {
                    kotlin.jvm.functions.Function2<com.mihoyo.platform.account.sdk.constant.LogoutType, com.mihoyo.platform.account.sdk.bean.Account, Ky.N0> logoutHandler$passport_sdk_release = porteCustomUIHelper.getLogoutHandler$passport_sdk_release();
                    if (logoutHandler$passport_sdk_release != null) {
                        logoutHandler$passport_sdk_release.invoke(com.mihoyo.platform.account.sdk.constant.LogoutType.DELETE, this.$account);
                    }
                } else {
                    com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.logout(com.mihoyo.platform.account.sdk.constant.LogoutType.DELETE, this.$account, null);
                }
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback2 = this.$callback;
                if (iLoginCallback2 != null) {
                    iLoginCallback2.onFailed(-100, "登录态失效，请重新登录");
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.entity.LoginVerifyEntity data = commonResponse.getData();
            if ((data != null ? data.getUserInfoEntity() : null) == null) {
                com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.saveAccount$passport_sdk_release(this.$account);
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback3 = this.$callback;
                if (iLoginCallback3 != null) {
                    iLoginCallback3.onSuccess(this.$account);
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.bean.Account.update$default(this.$account, commonResponse.getData().getNeedRealPerson(), null, commonResponse.getData().getNewToken(), commonResponse.getData().getUserInfoEntity(), 2, null);
            com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity = commonResponse.getData().getRealNameInfoEntity();
            if (realNameInfoEntity == null || !realNameInfoEntity.getRequired()) {
                com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.saveAccount$passport_sdk_release(this.$account);
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback4 = this.$callback;
                if (iLoginCallback4 != null) {
                    iLoginCallback4.onSuccess(this.$account);
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.setCurrentAccount$passport_sdk_release(this.$account, false);
            if (com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.isLoginRealNameEnable$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
                android.app.Activity activity = this.$activity;
                java.lang.String actionType = realNameInfoEntity.getActionType();
                java.lang.String actionTicket = realNameInfoEntity.getActionTicket();
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback5 = this.$callback;
                loginManager.loginRealName(activity, null, actionType, actionTicket, iLoginCallback5, new com.mihoyo.platform.account.sdk.login.LoginManager.C06231.C01061(iLoginCallback5));
            } else {
                java.lang.String actionType2 = realNameInfoEntity.getActionType();
                int i = kotlin.jvm.internal.K.g(actionType2, com.mihoyo.platform.account.sdk.constant.PorteConst.ADD_REALNAME_ACTION) ? com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_REALNAME_ERROR : kotlin.jvm.internal.K.g(actionType2, com.mihoyo.platform.account.sdk.constant.PorteConst.UPDATE_REALNAME_ACTION) ? com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_REBIND_REALNAME_ERROR : com.mihoyo.platform.account.sdk.constant.ErrorCode.UKNOWN_ERROR;
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback6 = this.$callback;
                if (iLoginCallback6 != null) {
                    java.lang.String actionTicket2 = realNameInfoEntity.getActionTicket();
                    if (actionTicket2 == null) {
                        actionTicket2 = "";
                    }
                    iLoginCallback6.onFailed(i, actionTicket2);
                }
            }
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(rs.C1539a.h, "verify", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, "need realname"), Ky.r0.a("action_type", realNameInfoEntity.getActionType())}));
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$loginVerify$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06242 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06242(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(1);
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
            java.lang.String loginBaseUrl$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release();
            java.lang.String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            loginManager.loginRequestErrorReport(loginBaseUrl$passport_sdk_release, "account/ma-cn-session/app/verify", message);
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$sendLoginCaptcha$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06271 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.SendCaptchaEntity>>, Ky.N0> {
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ java.lang.String $areaCode;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ISendCaptchaCallback $callback;
        final /* synthetic */ java.lang.String $mobile;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06271(android.app.Activity activity, java.lang.String str, com.mihoyo.platform.account.sdk.callback.ISendCaptchaCallback iSendCaptchaCallback, java.lang.String str2) {
            super(1);
            this.$activity = activity;
            this.$mobile = str;
            this.$callback = iSendCaptchaCallback;
            this.$areaCode = str2;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.SendCaptchaEntity>>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.SendCaptchaEntity>> tVar) {
            java.lang.String message;
            java.lang.Integer retCode;
            kotlin.jvm.internal.K.p(tVar, "it");
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            if (commonResponse != null && commonResponse.isNeedAigis$passport_sdk_release()) {
                java.lang.String strI = tVar.f().i("x-rpc-aigis");
                com.mihoyo.platform.account.sdk.jiyan.JiyanUtils jiyanUtils = com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.INSTANCE;
                final android.app.Activity activity = this.$activity;
                final java.lang.String str = this.$areaCode;
                final java.lang.String str2 = this.$mobile;
                final com.mihoyo.platform.account.sdk.callback.ISendCaptchaCallback iSendCaptchaCallback = this.$callback;
                jiyanUtils.loginGeeTest(activity, strI, new com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeVerifyCallback() { // from class: com.mihoyo.platform.account.sdk.login.LoginManager.sendLoginCaptcha.1.1
                    @Override // com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeVerifyCallback
                    public void onCancel() {
                        com.mihoyo.platform.account.sdk.callback.ISendCaptchaCallback iSendCaptchaCallback2 = iSendCaptchaCallback;
                        if (iSendCaptchaCallback2 != null) {
                            iSendCaptchaCallback2.onCancel();
                        }
                    }

                    @Override // com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeVerifyCallback
                    public void onFailed(int i, @D60.l java.lang.String str3) {
                        kotlin.jvm.internal.K.p(str3, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                        com.mihoyo.platform.account.sdk.callback.ISendCaptchaCallback iSendCaptchaCallback2 = iSendCaptchaCallback;
                        if (iSendCaptchaCallback2 != null) {
                            iSendCaptchaCallback2.onFailed(i, str3);
                        }
                    }

                    @Override // com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeVerifyCallback
                    public void onSuccess(@D60.m java.lang.String str3) {
                        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.sendLoginCaptcha(activity, str3, str, str2, iSendCaptchaCallback);
                    }
                });
                return;
            }
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse2 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            if (commonResponse2 != null && commonResponse2.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse3 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                com.mihoyo.platform.account.sdk.entity.SendCaptchaEntity sendCaptchaEntity = commonResponse3 != null ? (com.mihoyo.platform.account.sdk.entity.SendCaptchaEntity) commonResponse3.getData() : null;
                com.mihoyo.platform.account.sdk.login.LoginManager.phoneActionTypeMap.put(this.$mobile, sendCaptchaEntity != null ? sendCaptchaEntity.getActionType() : null);
                com.mihoyo.platform.account.sdk.callback.ISendCaptchaCallback iSendCaptchaCallback2 = this.$callback;
                if (iSendCaptchaCallback2 != null) {
                    iSendCaptchaCallback2.onSuccess(sendCaptchaEntity != null ? sendCaptchaEntity.isNew() : true, sendCaptchaEntity != null ? sendCaptchaEntity.getCount() : 60);
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.callback.ISendCaptchaCallback iSendCaptchaCallback3 = this.$callback;
            if (iSendCaptchaCallback3 != null) {
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse4 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                int iB = (commonResponse4 == null || (retCode = commonResponse4.getRetCode()) == null) ? tVar.b() : retCode.intValue();
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse5 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                if (commonResponse5 == null || (message = commonResponse5.getMessage()) == null) {
                    message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                }
                iSendCaptchaCallback3.onFailed(iB, message);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.LoginManager$sendLoginCaptcha$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06282 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ISendCaptchaCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06282(com.mihoyo.platform.account.sdk.callback.ISendCaptchaCallback iSendCaptchaCallback) {
            super(1);
            this.$callback = iSendCaptchaCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
            java.lang.String loginBaseUrl$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release();
            java.lang.String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            loginManager.loginRequestErrorReport(loginBaseUrl$passport_sdk_release, "account/ma-cn-verifier/verifier/createLoginCaptcha", message);
            com.mihoyo.platform.account.sdk.callback.ISendCaptchaCallback iSendCaptchaCallback = this.$callback;
            if (iSendCaptchaCallback != null) {
                iSendCaptchaCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
        }
    }

    private LoginManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void afterGameTokenLogin(android.app.Activity activity, java.lang.String str, java.lang.Integer num, java.lang.Integer num2, java.lang.String str2, com.mihoyo.platform.account.sdk.entity.GetTokenByOldTokenEntity getTokenByOldTokenEntity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        com.mihoyo.platform.account.sdk.bean.Account account = getTokenByOldTokenEntity != null ? getTokenByOldTokenEntity.toAccount() : null;
        if (account == null) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("internal error in game_token_login, account null");
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_PARAM_PARSE_ERROR, "");
                return;
            }
            return;
        }
        if (num != null) {
            account.setLoginType(num.intValue());
        }
        if (num2 != null) {
            account.setAccountType(num2.intValue());
        }
        if (str2 != null) {
            account.setNickName(str2);
        }
        com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity = getTokenByOldTokenEntity.getRealNameInfoEntity();
        if (realNameInfoEntity != null && realNameInfoEntity.getRequired()) {
            com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.setCurrentAccount$passport_sdk_release(account, false);
            if (com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.isLoginRealNameEnable$passport_sdk_release()) {
                loginRealName(activity, null, getTokenByOldTokenEntity.getRealNameInfoEntity().getActionType(), getTokenByOldTokenEntity.getRealNameInfoEntity().getActionTicket(), iLoginCallback, new com.mihoyo.platform.account.sdk.login.LoginManager.AnonymousClass4(str, num, iLoginCallback));
            }
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(rs.C1539a.h, "afterGameTokenLogin", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, "need realname"), Ky.r0.a("action_type", getTokenByOldTokenEntity.getRealNameInfoEntity().getActionType())}));
            return;
        }
        if (str.length() > 0) {
            com.mihoyo.platform.account.sdk.db.AccountDao.INSTANCE.delete(str, num != null ? num.intValue() : com.mihoyo.platform.account.sdk.constant.LoginType.UN_KNOWN.getType());
        }
        com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.saveAccount$passport_sdk_release(account);
        if (iLoginCallback != null) {
            iLoginCallback.onSuccess(account);
        }
    }

    public static /* synthetic */ void afterLogin$default(com.mihoyo.platform.account.sdk.login.LoginManager loginManager, android.app.Activity activity, com.mihoyo.platform.account.sdk.constant.LoginType loginType, com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, java.lang.String str, java.lang.String str2, boolean z, int i, java.lang.Object obj) {
        loginManager.afterLogin(activity, loginType, loginEntity, iLoginCallback, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? false : z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void afterSTokenLogin(java.lang.Integer num, java.lang.Integer num2, com.mihoyo.platform.account.sdk.entity.GetTokenByOldTokenEntity getTokenByOldTokenEntity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity;
        com.mihoyo.platform.account.sdk.bean.Account account = getTokenByOldTokenEntity != null ? getTokenByOldTokenEntity.toAccount() : null;
        if (num != null) {
            int iIntValue = num.intValue();
            if (account != null) {
                account.setLoginType(iIntValue);
            }
        }
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            if (account != null) {
                account.setAccountType(iIntValue2);
            }
        }
        if (getTokenByOldTokenEntity == null || (realNameInfoEntity = getTokenByOldTokenEntity.getRealNameInfoEntity()) == null || !realNameInfoEntity.getRequired()) {
            com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.saveAccount$passport_sdk_release(account);
            if (iLoginCallback != null) {
                iLoginCallback.onSuccess(account);
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.setCurrentAccount$passport_sdk_release(account, false);
        java.lang.String actionType = getTokenByOldTokenEntity.getRealNameInfoEntity().getActionType();
        int i = kotlin.jvm.internal.K.g(actionType, com.mihoyo.platform.account.sdk.constant.PorteConst.ADD_REALNAME_ACTION) ? com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_REALNAME_ERROR : kotlin.jvm.internal.K.g(actionType, com.mihoyo.platform.account.sdk.constant.PorteConst.UPDATE_REALNAME_ACTION) ? com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_REBIND_REALNAME_ERROR : com.mihoyo.platform.account.sdk.constant.ErrorCode.UKNOWN_ERROR;
        if (iLoginCallback != null) {
            java.lang.String actionTicket = getTokenByOldTokenEntity.getRealNameInfoEntity().getActionTicket();
            if (actionTicket == null) {
                actionTicket = "";
            }
            iLoginCallback.onFailed(i, actionTicket);
        }
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(rs.C1539a.h, "afterOldTokenLogin", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, getTokenByOldTokenEntity.getRealNameInfoEntity().getActionType())}));
    }

    public static /* synthetic */ void createCrossToken$default(com.mihoyo.platform.account.sdk.login.LoginManager loginManager, java.lang.String str, com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback iCrossLoginCallback, boolean z, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        loginManager.createCrossToken(str, iCrossLoginCallback, z);
    }

    public static /* synthetic */ void getCookieTokenBySToken$default(com.mihoyo.platform.account.sdk.login.LoginManager loginManager, com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        loginManager.getCookieTokenBySToken(iRefreshTokenCallback, z);
    }

    public static /* synthetic */ void getCookieTokenBySTokenV1$default(com.mihoyo.platform.account.sdk.login.LoginManager loginManager, com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        loginManager.getCookieTokenBySTokenV1(iRefreshTokenCallback, z);
    }

    public static /* synthetic */ void getUserAccountInfoByCookieToken$passport_sdk_release$default(com.mihoyo.platform.account.sdk.login.LoginManager loginManager, java.lang.String str, java.lang.String str2, java.lang.String str3, com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback, boolean z, int i, java.lang.Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        loginManager.getUserAccountInfoByCookieToken$passport_sdk_release(str, str2, str3, iCommonCallback, z);
    }

    public static /* synthetic */ void getUserAccountInfoByLToken$passport_sdk_release$default(com.mihoyo.platform.account.sdk.login.LoginManager loginManager, java.lang.String str, java.lang.String str2, java.lang.String str3, com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback, boolean z, int i, java.lang.Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        loginManager.getUserAccountInfoByLToken$passport_sdk_release(str, str2, str3, iCommonCallback, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loginByFlash(android.app.Activity activity, java.lang.String str, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService != null) {
            java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("flash_token", str)});
            com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
            com.mihoyo.platform.account.sdk.network.RxExtendKt.simpleSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.loginByFlash$default(loginApiService, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), new com.mihoyo.platform.account.sdk.login.LoginManager.C06081(activity, iLoginCallback), new com.mihoyo.platform.account.sdk.login.LoginManager.C06092(iLoginCallback));
        } else {
            com.mihoyo.platform.account.sdk.network.INetworkProgressListener listener$passport_sdk_release = com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.getListener$passport_sdk_release();
            if (listener$passport_sdk_release != null) {
                listener$passport_sdk_release.onNetworkStop();
            }
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, "");
            }
        }
    }

    private final void loginByMobileCaptcha(android.app.Activity activity, java.lang.String str, java.lang.String str2, java.lang.String str3, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, "");
            }
        } else {
            com.mihoyo.platform.account.sdk.utils.RSAUtils rSAUtils = com.mihoyo.platform.account.sdk.utils.RSAUtils.INSTANCE;
            java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("area_code", rSAUtils.encryptByPublicKey(str)), Ky.r0.a("mobile", rSAUtils.encryptByPublicKey(str2)), Ky.r0.a("captcha", str3), Ky.r0.a("action_type", phoneActionTypeMap.get(str2))});
            com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
            com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.loginByMobileCaptcha$default(loginApiService, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.LOGIN.getValue(), new com.mihoyo.platform.account.sdk.login.LoginManager.C06121(activity, iLoginCallback, str2), new com.mihoyo.platform.account.sdk.login.LoginManager.C06132(iLoginCallback));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loginByPassword(android.app.Activity activity, java.lang.String str, java.lang.String str2, java.lang.String str3, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, "");
            }
        } else {
            com.mihoyo.platform.account.sdk.utils.RSAUtils rSAUtils = com.mihoyo.platform.account.sdk.utils.RSAUtils.INSTANCE;
            java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, rSAUtils.encryptByPublicKey(str2)), Ky.r0.a("password", rSAUtils.encryptByPublicKey(str3))});
            com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
            com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.loginByPassword$default(loginApiService, null, str, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.LOGIN.getValue(), new com.mihoyo.platform.account.sdk.login.LoginManager.C06141(activity, str2, iLoginCallback, str3), new com.mihoyo.platform.account.sdk.login.LoginManager.C06152(iLoginCallback));
        }
    }

    public static /* synthetic */ void loginCheck$default(com.mihoyo.platform.account.sdk.login.LoginManager loginManager, android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, boolean z, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        loginManager.loginCheck(activity, iLoginCallback, z);
    }

    private final void loginRefresh(java.lang.String str, com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null) {
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, porteInfo.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, "");
            }
        } else {
            java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID, str), Ky.r0.a("token", tokenEntity), Ky.r0.a("refresh", java.lang.Boolean.TRUE)});
            com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
            com.mihoyo.platform.account.sdk.network.RxExtendKt.simpleSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.getUserInfo$default(loginApiService, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), new com.mihoyo.platform.account.sdk.login.LoginManager.C06191(iLoginCallback), new com.mihoyo.platform.account.sdk.login.LoginManager.C06202(iLoginCallback));
        }
    }

    private final void loginVerify(android.app.Activity activity, com.mihoyo.platform.account.sdk.bean.Account account, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, boolean z) {
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null) {
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
            }
        } else {
            if (account == null) {
                if (iLoginCallback != null) {
                    iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR, "登录态失效，请重新登录");
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, porteInfo.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
            if (loginApiService == null) {
                if (iLoginCallback != null) {
                    iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, "");
                }
            } else {
                java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID, account.getMid()), Ky.r0.a("token", account.getToken$passport_sdk_release()), Ky.r0.a("refresh", java.lang.Boolean.TRUE)});
                com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
                com.mihoyo.platform.account.sdk.network.RxExtendKt.customSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.loginVerify$default(loginApiService, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.LOGIN.getValue(), z, new com.mihoyo.platform.account.sdk.login.LoginManager.C06231(account, iLoginCallback, activity), new com.mihoyo.platform.account.sdk.login.LoginManager.C06242(iLoginCallback));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendLoginCaptcha(android.app.Activity activity, java.lang.String str, java.lang.String str2, java.lang.String str3, com.mihoyo.platform.account.sdk.callback.ISendCaptchaCallback iSendCaptchaCallback) {
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            if (iSendCaptchaCallback != null) {
                iSendCaptchaCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, "");
            }
        } else {
            com.mihoyo.platform.account.sdk.utils.RSAUtils rSAUtils = com.mihoyo.platform.account.sdk.utils.RSAUtils.INSTANCE;
            java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("area_code", rSAUtils.encryptByPublicKey(str2)), Ky.r0.a("mobile", rSAUtils.encryptByPublicKey(str3))});
            com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
            com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.sendLoginCaptcha$default(loginApiService, null, str, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue(), new com.mihoyo.platform.account.sdk.login.LoginManager.C06271(activity, str3, iSendCaptchaCallback, str2), new com.mihoyo.platform.account.sdk.login.LoginManager.C06282(iSendCaptchaCallback));
        }
    }

    public final void actionTicket(@D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.l kotlin.jvm.functions.Function1<? super org.json.JSONObject, Ky.N0> function1, @D60.l kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, Ky.N0> function2) {
        kotlin.jvm.internal.K.p(str, "actionType");
        kotlin.jvm.internal.K.p(function1, "successAction");
        kotlin.jvm.internal.K.p(function2, "failedAction");
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("porte", "action_ticket", Ny.o0.M(new Ky.V[]{Ky.r0.a("action_type", str), Ky.r0.a("scene_type", str2)}));
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null) {
            function2.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR), "");
            return;
        }
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        if (loggedAccount$passport_sdk_release == null) {
            function2.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR), "登录态失效，请重新登录");
            return;
        }
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, porteInfo.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            function2.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR), "");
            return;
        }
        java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID, loggedAccount$passport_sdk_release.getMid()), Ky.r0.a("token", loggedAccount$passport_sdk_release.getToken$passport_sdk_release()), Ky.r0.a("action_type", str)});
        if (str2 != null) {
            mapM.put("scene_type", str2);
        }
        com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
        com.mihoyo.platform.account.sdk.network.RxExtendKt.simpleSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.createActionTicketByToken$default(loginApiService, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), new com.mihoyo.platform.account.sdk.login.LoginManager.AnonymousClass1(function1, function2), new com.mihoyo.platform.account.sdk.login.LoginManager.AnonymousClass2(function2));
    }

    public final void afterLogin(@D60.l android.app.Activity activity, @D60.l com.mihoyo.platform.account.sdk.constant.LoginType loginType, @D60.m com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, @D60.m java.lang.String str, @D60.m java.lang.String str2, boolean z) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(loginType, "loginType");
        com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.setLoginType$passport_sdk_release(loginType.getType());
        com.mihoyo.platform.account.sdk.constant.LoginType loginType2 = z ? com.mihoyo.platform.account.sdk.constant.LoginType.SMS_LOGIN : loginType;
        com.mihoyo.platform.account.sdk.bean.Account account = loginEntity != null ? loginEntity.toAccount() : null;
        if (account != null) {
            account.setType$passport_sdk_release(java.lang.Integer.valueOf(loginType2.getType()), str);
        }
        if (str2 != null && str2.length() != 0 && account != null) {
            account.setNickName(str2);
        }
        if (account == null) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("internal error in after_login, account null");
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_PARAM_PARSE_ERROR, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.entity.ReactivateInfoEntity reactivateInfoEntity = loginEntity.getReactivateInfoEntity();
        if (reactivateInfoEntity != null && reactivateInfoEntity.getRequired()) {
            com.mihoyo.platform.account.sdk.login.ReactivateManager.INSTANCE.showReactivateDialog(activity, loginType2, new com.mihoyo.platform.account.sdk.bean.ReactivateInfo(account.getLoginType(), account.getAccountType(), account.getNickName(), loginEntity), iLoginCallback);
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(rs.C1539a.h, "after_login", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", "reactivate"), Ky.r0.a("login_type", java.lang.Integer.valueOf(loginType2.getType()))}));
            return;
        }
        com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity = loginEntity.getRealNameInfoEntity();
        if (realNameInfoEntity == null || !realNameInfoEntity.getRequired()) {
            checkSwitchAccountMys$passport_sdk_release(account, new com.mihoyo.platform.account.sdk.login.LoginManager.C05912(account, iLoginCallback), new com.mihoyo.platform.account.sdk.login.LoginManager.AnonymousClass3(iLoginCallback));
            return;
        }
        com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.setCurrentAccount$passport_sdk_release(account, false);
        if (com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.isLoginRealNameEnable$passport_sdk_release()) {
            loginRealName(activity, loginType2, loginEntity.getRealNameInfoEntity().getActionType(), loginEntity.getRealNameInfoEntity().getActionTicket(), iLoginCallback, new com.mihoyo.platform.account.sdk.login.LoginManager.C05901(iLoginCallback));
        } else {
            java.lang.String actionType = loginEntity.getRealNameInfoEntity().getActionType();
            int i = kotlin.jvm.internal.K.g(actionType, com.mihoyo.platform.account.sdk.constant.PorteConst.ADD_REALNAME_ACTION) ? com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_REALNAME_ERROR : kotlin.jvm.internal.K.g(actionType, com.mihoyo.platform.account.sdk.constant.PorteConst.UPDATE_REALNAME_ACTION) ? com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_REBIND_REALNAME_ERROR : com.mihoyo.platform.account.sdk.constant.ErrorCode.UKNOWN_ERROR;
            if (iLoginCallback != null) {
                java.lang.String actionTicket = loginEntity.getRealNameInfoEntity().getActionTicket();
                iLoginCallback.onFailed(i, actionTicket != null ? actionTicket : "");
            }
        }
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(rs.C1539a.h, "after_login", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", loginEntity.getRealNameInfoEntity().getActionType()), Ky.r0.a("login_type", java.lang.Integer.valueOf(loginType2.getType()))}));
    }

    public final void checkRealName(@D60.l android.app.Activity activity, @D60.m com.mihoyo.platform.account.sdk.callback.ICheckRealNameCallback iCheckRealNameCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        if (com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext() == null) {
            if (iCheckRealNameCallback != null) {
                iCheckRealNameCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.bean.Account currentAccount = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getCurrentAccount();
        if (currentAccount == null) {
            if (iCheckRealNameCallback != null) {
                iCheckRealNameCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR, "");
                return;
            }
            return;
        }
        java.lang.String identity = currentAccount.getIdentity();
        if (identity == null || identity.length() == 0) {
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.report$default(com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE, "porte", "check_real_name", null, 4, null);
            com.mihoyo.platform.account.sdk.login.realname.RealNameManager.INSTANCE.bindRealName(activity, iCheckRealNameCallback);
        } else if (iCheckRealNameCallback != null) {
            iCheckRealNameCallback.onSuccess();
        }
    }

    public final void checkSwitchAccountMys$passport_sdk_release(@D60.m com.mihoyo.platform.account.sdk.bean.Account account, @D60.l kotlin.jvm.functions.Function0<Ky.N0> function0, @D60.l kotlin.jvm.functions.Function0<Ky.N0> function02) {
        kotlin.jvm.internal.K.p(function0, "successProcess");
        kotlin.jvm.internal.K.p(function02, "failedProcess");
        com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper porteCustomUIHelper = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE;
        if (porteCustomUIHelper.getSwitchAccountHandler$passport_sdk_release() == null) {
            function0.invoke();
            return;
        }
        kotlin.jvm.functions.Function2<com.mihoyo.platform.account.sdk.bean.Account, com.mihoyo.platform.account.sdk.ui.ISwitchAccountMysCallback, Ky.N0> switchAccountHandler$passport_sdk_release = porteCustomUIHelper.getSwitchAccountHandler$passport_sdk_release();
        if (switchAccountHandler$passport_sdk_release != null) {
            switchAccountHandler$passport_sdk_release.invoke(account, new com.mihoyo.platform.account.sdk.login.LoginManager$checkSwitchAccountMys$1(function0, function02));
        }
    }

    public final void createCrossToken(@D60.l java.lang.String str, @D60.l com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback iCrossLoginCallback, boolean z) {
        kotlin.jvm.internal.K.p(str, "baseUrl");
        kotlin.jvm.internal.K.p(iCrossLoginCallback, Mt.a.b);
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        if (loggedAccount$passport_sdk_release == null) {
            iCrossLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR, "登录态失效，请重新登录");
            return;
        }
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            iCrossLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, "");
            return;
        }
        java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("dest", str), Ky.r0.a("front_end_redirection", java.lang.Boolean.valueOf(z))});
        java.lang.String str2 = "stoken=" + loggedAccount$passport_sdk_release.getTokenStr() + ";mid=" + loggedAccount$passport_sdk_release.getMid();
        com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
        Wx.B bF6 = com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.createCrossLoginToken$default(loginApiService, null, requestUtils.createSign(mapM), str2, requestUtils.createBody(mapM), 1, null).F6(3L, java.util.concurrent.TimeUnit.SECONDS);
        kotlin.jvm.internal.K.o(bF6, "service.createCrossLogin…eout(3, TimeUnit.SECONDS)");
        com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(bF6), com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue(), new com.mihoyo.platform.account.sdk.login.LoginManager.C05921(iCrossLoginCallback), new com.mihoyo.platform.account.sdk.login.LoginManager.C05932(iCrossLoginCallback));
    }

    public final void createCrossTokenByGameToken(@D60.l java.lang.String str, @D60.l com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback iCrossLoginCallback) {
        kotlin.jvm.internal.K.p(str, "baseUrl");
        kotlin.jvm.internal.K.p(iCrossLoginCallback, Mt.a.b);
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        java.lang.Integer numValueOf = null;
        if ((loggedAccount$passport_sdk_release != null ? loggedAccount$passport_sdk_release.getAid() : null) == null || loggedAccount$passport_sdk_release.getTokenStr() == null) {
            iCrossLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR, "登录态失效，请重新登录");
            return;
        }
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            iCrossLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, "");
            return;
        }
        Ky.V vA = Ky.r0.a("dest", str);
        Ky.V vA2 = Ky.r0.a("game_token", loggedAccount$passport_sdk_release.getTokenStr());
        try {
            java.lang.String aid = loggedAccount$passport_sdk_release.getAid();
            if (aid != null) {
                numValueOf = java.lang.Integer.valueOf(java.lang.Integer.parseInt(aid));
            }
        } catch (java.lang.Exception unused) {
            numValueOf = 0;
        }
        java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{vA, vA2, Ky.r0.a("account_id", numValueOf)});
        com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
        Wx.B bF6 = com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.createCrossLoginTokenByGameToken$default(loginApiService, null, requestUtils.createSign(mapM), "", requestUtils.createBody(mapM), 1, null).F6(3L, java.util.concurrent.TimeUnit.SECONDS);
        kotlin.jvm.internal.K.o(bF6, "service.createCrossLogin…eout(3, TimeUnit.SECONDS)");
        com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(bF6), com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue(), new com.mihoyo.platform.account.sdk.login.LoginManager.C05941(iCrossLoginCallback), new com.mihoyo.platform.account.sdk.login.LoginManager.C05952(iCrossLoginCallback));
    }

    public final void exchangeToken(int i, @D60.l java.lang.String str, @D60.l com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity, @D60.m com.mihoyo.platform.account.sdk.callback.IExchangeTokenCallback iExchangeTokenCallback) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID);
        kotlin.jvm.internal.K.p(tokenEntity, "srcToken");
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null) {
            if (iExchangeTokenCallback != null) {
                iExchangeTokenCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, porteInfo.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            if (iExchangeTokenCallback != null) {
                iExchangeTokenCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, "");
            }
        } else {
            java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("dst_token_type", java.lang.Integer.valueOf(i)), Ky.r0.a("src_token", tokenEntity), Ky.r0.a(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID, str)});
            com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
            com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.exchangeToken$default(loginApiService, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue(), new com.mihoyo.platform.account.sdk.login.LoginManager.C05961(iExchangeTokenCallback), new com.mihoyo.platform.account.sdk.login.LoginManager.C05972(iExchangeTokenCallback));
        }
    }

    public final void fetchLoginConfig(@D60.l kotlin.jvm.functions.Function1<? super com.mihoyo.platform.account.sdk.entity.SwitchConfig, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(function1, "successAction");
        com.mihoyo.platform.account.sdk.network.HttpUtils httpUtils = com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE;
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(httpUtils, com.mihoyo.platform.account.sdk.login.LoginApiService.class, porteInfo.getCdnBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            return;
        }
        com.mihoyo.platform.account.sdk.network.RxExtendKt.simpleSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.getSwitchStatus$default(loginApiService, null, com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.createSign(Ny.o0.M(new Ky.V[]{Ky.r0.a("app_id", porteInfo.getAppId()), Ky.r0.a("platform", JA.J.p1(porteInfo.getClientType()))})), porteInfo.getAppId(), JA.J.p1(porteInfo.getClientType()), 1, null)), new com.mihoyo.platform.account.sdk.login.LoginManager.C05981(function1), com.mihoyo.platform.account.sdk.login.LoginManager.C05992.INSTANCE);
    }

    public final void getCookieTokenBySToken(@D60.m com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback, boolean z) {
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.report$default(com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE, "porte", "cookie_token_refresh_V2", null, 4, null);
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null) {
            if (iRefreshTokenCallback != null) {
                iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        if (loggedAccount$passport_sdk_release == null) {
            if (iRefreshTokenCallback != null) {
                iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR, "登录态失效，请重新登录");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, porteInfo.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            if (iRefreshTokenCallback != null) {
                iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, "");
            }
        } else {
            java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("dst_token_type", java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.TokenType.TOKEN_TYPE_COOKIE_TOKEN.getType())), Ky.r0.a("src_token", new com.mihoyo.platform.account.sdk.entity.TokenEntity(loggedAccount$passport_sdk_release.getTokenStr(), com.mihoyo.platform.account.sdk.constant.TokenType.TOKEN_TYPE_STOKEN.getType())), Ky.r0.a(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID, loggedAccount$passport_sdk_release.getMid())});
            com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
            com.mihoyo.platform.account.sdk.network.RxExtendKt.customSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.exchangeToken$default(loginApiService, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue(), z, new com.mihoyo.platform.account.sdk.login.LoginManager.C06001(iRefreshTokenCallback), new com.mihoyo.platform.account.sdk.login.LoginManager.C06012(iRefreshTokenCallback));
        }
    }

    public final void getCookieTokenBySTokenV1(@D60.m com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback, boolean z) {
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.report$default(com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE, "porte", "cookie_token_refresh", null, 4, null);
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null) {
            if (iRefreshTokenCallback != null) {
                iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        if (loggedAccount$passport_sdk_release == null) {
            if (iRefreshTokenCallback != null) {
                iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR, "登录态失效，请重新登录");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, porteInfo.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            if (iRefreshTokenCallback != null) {
                iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.network.RxExtendKt.customSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.getCookieAccountInfoBySToken$default(loginApiService, null, com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.createSign(new java.util.HashMap<>()), "stoken=" + loggedAccount$passport_sdk_release.getTokenStr() + ";mid=" + loggedAccount$passport_sdk_release.getMid(), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue(), z, new com.mihoyo.platform.account.sdk.login.LoginManager.C06021(iRefreshTokenCallback), new com.mihoyo.platform.account.sdk.login.LoginManager.C06032(iRefreshTokenCallback));
    }

    public final void getLTokenBySToken(@D60.m com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback) {
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.report$default(com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE, "porte", "l_token_refresh_V2", null, 4, null);
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null) {
            if (iRefreshTokenCallback != null) {
                iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        if (loggedAccount$passport_sdk_release == null) {
            if (iRefreshTokenCallback != null) {
                iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR, "登录态失效，请重新登录");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, porteInfo.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            if (iRefreshTokenCallback != null) {
                iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, "");
            }
        } else {
            java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("dst_token_type", java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.TokenType.TOKEN_TYPE_LTOKEN.getType())), Ky.r0.a("src_token", new com.mihoyo.platform.account.sdk.entity.TokenEntity(loggedAccount$passport_sdk_release.getTokenStr(), com.mihoyo.platform.account.sdk.constant.TokenType.TOKEN_TYPE_STOKEN.getType())), Ky.r0.a(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID, loggedAccount$passport_sdk_release.getMid())});
            com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
            com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.exchangeToken$default(loginApiService, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue(), new com.mihoyo.platform.account.sdk.login.LoginManager.C06041(iRefreshTokenCallback), new com.mihoyo.platform.account.sdk.login.LoginManager.C06052(iRefreshTokenCallback));
        }
    }

    public final void getLTokenBySTokenV1(@D60.m com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback) {
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.report$default(com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE, "porte", "l_token_refresh", null, 4, null);
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null) {
            if (iRefreshTokenCallback != null) {
                iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        if (loggedAccount$passport_sdk_release == null) {
            if (iRefreshTokenCallback != null) {
                iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR, "登录态失效，请重新登录");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, porteInfo.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            if (iRefreshTokenCallback != null) {
                iRefreshTokenCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.getLTokenBySToken$default(loginApiService, null, com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.createSign(new java.util.HashMap<>()), "stoken=" + loggedAccount$passport_sdk_release.getTokenStr() + ";mid=" + loggedAccount$passport_sdk_release.getMid(), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue(), new com.mihoyo.platform.account.sdk.login.LoginManager.C06061(iRefreshTokenCallback), new com.mihoyo.platform.account.sdk.login.LoginManager.C06072(iRefreshTokenCallback));
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.callback.ILoginFlowErrorListener getLoginFlowErrorListener() {
        return loginFlowErrorListener;
    }

    public final void getUserAccountInfoByCookieToken$passport_sdk_release(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.m com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback, boolean z) {
        java.lang.String str4;
        kotlin.jvm.internal.K.p(str, "cookieToken");
        kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID);
        kotlin.jvm.internal.K.p(str3, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID);
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            return;
        }
        if (z) {
            str4 = "account_id=" + str2 + ";cookie_token=" + str;
        } else {
            str4 = "account_mid_v2=" + str3 + ";account_id_v2=" + str2 + ";cookie_token_v2=" + str;
        }
        com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.getUserAccountInfoByCookieToken$default(loginApiService, null, com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.createSign(new java.util.HashMap<>()), str4, 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue(), new com.mihoyo.platform.account.sdk.login.LoginManager$getUserAccountInfoByCookieToken$1(iCommonCallback), new com.mihoyo.platform.account.sdk.login.LoginManager$getUserAccountInfoByCookieToken$2(iCommonCallback));
    }

    public final void getUserAccountInfoByLToken$passport_sdk_release(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.m com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback, boolean z) {
        java.lang.String str4;
        kotlin.jvm.internal.K.p(str, "ltoken");
        kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID);
        kotlin.jvm.internal.K.p(str3, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID);
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            return;
        }
        if (z) {
            str4 = "ltoken=" + str + ";ltuid=" + str2;
        } else {
            str4 = "ltmid_v2=" + str3 + ";ltuid_v2=" + str2 + ";ltoken_v2=" + str;
        }
        com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.getUserAccountInfoByLToken$default(loginApiService, null, com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.createSign(new java.util.HashMap<>()), str4, 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue(), new com.mihoyo.platform.account.sdk.login.LoginManager$getUserAccountInfoByLToken$1(iCommonCallback), new com.mihoyo.platform.account.sdk.login.LoginManager$getUserAccountInfoByLToken$2(iCommonCallback));
    }

    public final void login(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.COLUMN_USERNAME);
        kotlin.jvm.internal.K.p(str2, "password");
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("porte", "password_login", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, str)}));
        if (com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext() != null) {
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportLoginStart(com.mihoyo.platform.account.sdk.constant.LoginType.PWD_LOGIN.getType());
            loginByPassword(activity, "", str, str2, iLoginCallback);
        } else if (iLoginCallback != null) {
            iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
        }
    }

    public final void loginByGameToken(@D60.m android.app.Activity activity, int i, @D60.l java.lang.String str, @D60.m java.lang.Integer num, @D60.m java.lang.Integer num2, @D60.m java.lang.String str2, boolean z, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(str, "gameToken");
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("porte", "gametoken_login", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, java.lang.Integer.valueOf(i))}));
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null) {
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, porteInfo.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, "");
            }
        } else {
            java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("account_id", java.lang.Integer.valueOf(i)), Ky.r0.a("game_token", str)});
            com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
            com.mihoyo.platform.account.sdk.network.RxExtendKt.customSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.getTokenByGameToken$default(loginApiService, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.LOGIN.getValue(), z, new com.mihoyo.platform.account.sdk.login.LoginManager.C06101(activity, i, num, num2, str2, iLoginCallback), new com.mihoyo.platform.account.sdk.login.LoginManager.C06112(iLoginCallback));
        }
    }

    @Ky.l(message = "米游社线上已不再使用")
    public final void loginBySToken(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.m java.lang.Integer num, @D60.m java.lang.Integer num2, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(str, "stuid");
        kotlin.jvm.internal.K.p(str2, "stoken");
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("porte", "old_stoken_login", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, str)}));
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null) {
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, porteInfo.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, "");
            }
        } else {
            com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.getTokenBySToken$default(loginApiService, null, "stuid=" + str + ";stoken=" + str2, com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.createSign(new java.util.HashMap<>()), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.LOGIN.getValue(), new com.mihoyo.platform.account.sdk.login.LoginManager.C06161(str, num, num2, iLoginCallback), new com.mihoyo.platform.account.sdk.login.LoginManager.C06172(iLoginCallback));
        }
    }

    public final void loginCheck(@D60.m android.app.Activity activity, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, boolean z) {
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.report$default(com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE, "porte", "login_check", null, 4, null);
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        java.lang.Integer numValueOf = loggedAccount$passport_sdk_release != null ? java.lang.Integer.valueOf(loggedAccount$passport_sdk_release.getTokenType()) : null;
        int type = com.mihoyo.platform.account.sdk.constant.TokenType.TOKEN_TYPE_GAME_TOKEN.getType();
        if (numValueOf == null || numValueOf.intValue() != type) {
            int type2 = com.mihoyo.platform.account.sdk.constant.TokenType.TOKEN_TYPE_STOKEN.getType();
            if (numValueOf != null && numValueOf.intValue() == type2) {
                loginVerify(activity, loggedAccount$passport_sdk_release, iLoginCallback, z);
                return;
            }
            return;
        }
        java.lang.String aid = loggedAccount$passport_sdk_release.getAid();
        java.lang.Integer numP1 = aid != null ? JA.J.p1(aid) : null;
        java.lang.String tokenStr = loggedAccount$passport_sdk_release.getTokenStr();
        if (numP1 == null || tokenStr == null) {
            return;
        }
        loginByGameToken(activity, numP1.intValue(), tokenStr, java.lang.Integer.valueOf(loggedAccount$passport_sdk_release.getLoginType()), java.lang.Integer.valueOf(loggedAccount$passport_sdk_release.getAccountType()), loggedAccount$passport_sdk_release.getNickName(), false, iLoginCallback);
    }

    public final void loginRealName(@D60.m android.app.Activity activity, @D60.m com.mihoyo.platform.account.sdk.constant.LoginType loginType, @D60.m java.lang.String str, @D60.m final java.lang.String str2, @D60.m final com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, @D60.l final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(function0, "successAction");
        if (activity == null) {
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_PARAM_PARSE_ERROR, "");
            }
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("internal error in login_real_name, activity null");
            return;
        }
        if (kotlin.jvm.internal.K.g(str, com.mihoyo.platform.account.sdk.constant.PorteConst.ADD_REALNAME_ACTION)) {
            lz.n<android.app.Activity, com.mihoyo.platform.account.sdk.constant.LoginType, com.mihoyo.platform.account.sdk.ui.IPorteRealNameEventListener, Ky.N0> realNameViewHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getRealNameViewHandler$passport_sdk_release();
            if (realNameViewHandler$passport_sdk_release != null) {
                realNameViewHandler$passport_sdk_release.invoke(activity, loginType, new com.mihoyo.platform.account.sdk.ui.IPorteRealNameEventListener() { // from class: com.mihoyo.platform.account.sdk.login.LoginManager$loginRealName$1$1
                    @Override // com.mihoyo.platform.account.sdk.ui.IPorteRealNameEventListener
                    public void onCancel() {
                        com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback2 = iLoginCallback;
                        if (iLoginCallback2 != null) {
                            iLoginCallback2.onCancel(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CANCEL_REALNAME);
                        }
                    }

                    @Override // com.mihoyo.platform.account.sdk.ui.IPorteRealNameEventListener
                    public void onConfirm(@D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.m final com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback) {
                        kotlin.jvm.internal.K.p(str3, "name");
                        kotlin.jvm.internal.K.p(str4, y40.C1889e.s);
                        com.mihoyo.platform.account.sdk.Porte porte = com.mihoyo.platform.account.sdk.Porte.INSTANCE;
                        final kotlin.jvm.functions.Function0<Ky.N0> function02 = function0;
                        porte.realName(str3, str4, new com.mihoyo.platform.account.sdk.callback.ICommonCallback() { // from class: com.mihoyo.platform.account.sdk.login.LoginManager$loginRealName$1$1$onConfirm$1
                            @Override // com.mihoyo.platform.account.sdk.callback.ICommonCallback
                            public void onFailed(int i, @D60.l java.lang.String str5) {
                                kotlin.jvm.internal.K.p(str5, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                                com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback2 = iCommonCallback;
                                if (iCommonCallback2 != null) {
                                    iCommonCallback2.onFailed(i, str5);
                                }
                            }

                            @Override // com.mihoyo.platform.account.sdk.callback.ICommonCallback
                            public void onSuccess() {
                                function02.invoke();
                                com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback2 = iCommonCallback;
                                if (iCommonCallback2 != null) {
                                    iCommonCallback2.onSuccess();
                                }
                            }
                        }, str2);
                    }
                });
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.K.g(str, com.mihoyo.platform.account.sdk.constant.PorteConst.UPDATE_REALNAME_ACTION)) {
            com.mihoyo.platform.account.sdk.Porte.INSTANCE.rebindRealName(activity, new com.mihoyo.platform.account.sdk.callback.ICommonCallback() { // from class: com.mihoyo.platform.account.sdk.login.LoginManager.loginRealName.2
                @Override // com.mihoyo.platform.account.sdk.callback.ICommonCallback
                public void onFailed(int i, @D60.l java.lang.String str3) {
                    kotlin.jvm.internal.K.p(str3, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                    if (i == -20041) {
                        com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback2 = iLoginCallback;
                        if (iLoginCallback2 != null) {
                            iLoginCallback2.onCancel(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CANCEL_REBIND_REALNAME);
                            return;
                        }
                        return;
                    }
                    com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback3 = iLoginCallback;
                    if (iLoginCallback3 != null) {
                        iLoginCallback3.onFailed(i, str3);
                    }
                }

                @Override // com.mihoyo.platform.account.sdk.callback.ICommonCallback
                public void onSuccess() {
                    function0.invoke();
                }
            }, str2);
            return;
        }
        if (iLoginCallback != null) {
            iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_PARAM_PARSE_ERROR, "");
        }
        com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("internal error in login_real_name, actionType: " + str);
    }

    public final void loginRequestErrorReport(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3) {
        java.lang.String str4;
        kotlin.jvm.internal.K.p(str, "host");
        kotlin.jvm.internal.K.p(str2, "path");
        kotlin.jvm.internal.K.p(str3, "errMsg");
        try {
            if (JA.K.b2(str, K50.c.r, false, 2, (java.lang.Object) null)) {
                str = JA.X.f7(str, 1);
            }
            str4 = str + '/' + str2;
        } catch (java.lang.Exception unused) {
            str4 = "";
        }
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarmLocalNetworkError(str4, str3);
        com.mihoyo.platform.account.sdk.callback.ILoginFlowErrorListener iLoginFlowErrorListener = loginFlowErrorListener;
        if (iLoginFlowErrorListener != null) {
            iLoginFlowErrorListener.onHttpRequestError(str4, str3);
        }
    }

    public final void loginSendPhoneCaptcha(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.m com.mihoyo.platform.account.sdk.callback.ISendCaptchaCallback iSendCaptchaCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "areaCode");
        kotlin.jvm.internal.K.p(str2, "phoneNumber");
        if (com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext() != null) {
            sendLoginCaptcha(activity, "", str, str2, iSendCaptchaCallback);
        } else if (iSendCaptchaCallback != null) {
            iSendCaptchaCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
        }
    }

    public final void loginSwitch(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID);
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils porteH5logUtils = com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE;
        porteH5logUtils.report("porte", "mys_account_list_login", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, str)}));
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null) {
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.bean.Account account$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getAccount$passport_sdk_release(str);
        if (account$passport_sdk_release == null) {
            porteH5logUtils.report(rs.C1539a.h, "mys_account_list_login", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, "not find account: " + str)}));
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR, "登录态失效，请重新登录");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, porteInfo.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, "");
            }
        } else {
            java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID, account$passport_sdk_release.getMid()), Ky.r0.a("token", account$passport_sdk_release.getToken$passport_sdk_release()), Ky.r0.a("refresh", java.lang.Boolean.TRUE)});
            com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
            com.mihoyo.platform.account.sdk.network.RxExtendKt.customSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.loginVerify$default(loginApiService, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.LOGIN.getValue(), true, new com.mihoyo.platform.account.sdk.login.LoginManager.C06211(account$passport_sdk_release, activity, iLoginCallback), new com.mihoyo.platform.account.sdk.login.LoginManager.C06222(iLoginCallback));
        }
    }

    public final void logout(@D60.l com.mihoyo.platform.account.sdk.constant.LogoutType logoutType, @D60.m com.mihoyo.platform.account.sdk.bean.Account account, @D60.m com.mihoyo.platform.account.sdk.callback.ILogoutCallback iLogoutCallback) {
        kotlin.jvm.internal.K.p(logoutType, "type");
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("porte", "logout", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, logoutType)}));
        if (com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext() == null) {
            if (iLogoutCallback != null) {
                iLogoutCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
                return;
            }
            return;
        }
        int i = com.mihoyo.platform.account.sdk.login.LoginManager.WhenMappings.$EnumSwitchMapping$0[logoutType.ordinal()];
        if (i == 1) {
            com.mihoyo.platform.account.sdk.bean.Account accountCopy = account != null ? account.copy((2097151 & 1) != 0 ? account.aid : null, (2097151 & 2) != 0 ? account.mid : null, (2097151 & 4) != 0 ? account.accountName : null, (2097151 & 8) != 0 ? account.areaCode : null, (2097151 & 16) != 0 ? account.mobile : null, (2097151 & 32) != 0 ? account.safeAreaCode : null, (2097151 & 64) != 0 ? account.safeMobile : null, (2097151 & 128) != 0 ? account.email : null, (2097151 & 256) != 0 ? account.isEmailVerify : false, (2097151 & 512) != 0 ? account.tokenStr : null, (2097151 & 1024) != 0 ? account.tokenType : 0, (2097151 & 2048) != 0 ? account.loginTicket : null, (2097151 & 4096) != 0 ? account.nickName : null, (2097151 & 8192) != 0 ? account.accountType : 0, (2097151 & 16384) != 0 ? account.loginType : 0, (2097151 & 32768) != 0 ? account.loginTime : 0L, (2097151 & 65536) != 0 ? account.realName : null, (131072 & 2097151) != 0 ? account.identity : null, (2097151 & x60.c.s) != 0 ? account.needRealPerson : false, (2097151 & 524288) != 0 ? account.hasMysUserInfo : false, (2097151 & 1048576) != 0 ? account.userProfile : null) : null;
            com.mihoyo.platform.account.sdk.PorteAccountManager porteAccountManager = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE;
            porteAccountManager.clearCurrentAccount();
            porteAccountManager.clearAccount$passport_sdk_release(accountCopy != null ? accountCopy.getMid() : null, accountCopy != null ? accountCopy.getLoginType() : com.mihoyo.platform.account.sdk.constant.LoginType.UN_KNOWN.getType(), true);
            logoutServer$passport_sdk_release(accountCopy != null ? accountCopy.getMid() : null, accountCopy != null ? accountCopy.getToken$passport_sdk_release() : null, accountCopy != null ? accountCopy.getLoginType() : com.mihoyo.platform.account.sdk.constant.LoginType.UN_KNOWN.getType(), true, iLogoutCallback);
            return;
        }
        if (i == 2) {
            com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.clearCurrentAccount();
            if (iLogoutCallback != null) {
                iLogoutCallback.onSuccess();
                return;
            }
            return;
        }
        if (i == 3) {
            if (account == null) {
                if (iLogoutCallback != null) {
                    iLogoutCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR, "");
                    return;
                }
                return;
            } else {
                com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.clearAccount$passport_sdk_release(account.getMid(), account.getLoginType(), false);
                if (iLogoutCallback != null) {
                    iLogoutCallback.onSuccess();
                    return;
                }
                return;
            }
        }
        if (i != 4) {
            return;
        }
        if (account == null) {
            if (iLogoutCallback != null) {
                iLogoutCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR, "");
            }
        } else {
            com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.clearAccount$passport_sdk_release(account.getMid(), account.getLoginType(), true);
            if (iLogoutCallback != null) {
                iLogoutCallback.onSuccess();
            }
        }
    }

    public final void logoutServer$passport_sdk_release(@D60.m java.lang.String str, @D60.m com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity, int i, boolean z, @D60.m com.mihoyo.platform.account.sdk.callback.ILogoutCallback iLogoutCallback) {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE;
        porteReportUtils.reportLogoutStart();
        if (str == null || str.length() == 0 || tokenEntity == null) {
            if (iLogoutCallback != null) {
                iLogoutCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR, "登录态失效，请重新登录");
            }
            porteReportUtils.reportLogoutFinishFailed();
            return;
        }
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            if (iLogoutCallback != null) {
                iLogoutCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR, "");
            }
        } else {
            java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID, str), Ky.r0.a("token", tokenEntity)});
            com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
            com.mihoyo.platform.account.sdk.network.RxExtendKt.simpleSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.logout$default(loginApiService, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), new com.mihoyo.platform.account.sdk.login.LoginManager$logoutServer$1(z, str, i, iLogoutCallback), new com.mihoyo.platform.account.sdk.login.LoginManager$logoutServer$2(iLogoutCallback));
        }
    }

    public final void oneKeyLogin(@D60.l final android.app.Activity activity, @D60.m final com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        if (com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext() == null) {
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
            }
        } else {
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportOnekeyLoginStart();
            com.mihoyo.platform.account.sdk.network.INetworkProgressListener listener$passport_sdk_release = com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.getListener$passport_sdk_release();
            if (listener$passport_sdk_release != null) {
                listener$passport_sdk_release.onNetworkStart(com.mihoyo.platform.account.sdk.network.RequestStage.LOGIN.getValue());
            }
            com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.INSTANCE.loginAuth$passport_sdk_release(new com.mihoyo.platform.account.sdk.callback.IOneKeyLoginAuthCallback() { // from class: com.mihoyo.platform.account.sdk.login.LoginManager.oneKeyLogin.1
                @Override // com.mihoyo.platform.account.sdk.callback.IOneKeyLoginAuthCallback
                public void onFailed(int i, @D60.l java.lang.String str) {
                    kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                    com.mihoyo.platform.account.sdk.network.INetworkProgressListener listener$passport_sdk_release2 = com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.getListener$passport_sdk_release();
                    if (listener$passport_sdk_release2 != null) {
                        listener$passport_sdk_release2.onNetworkStop();
                    }
                    com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback2 = iLoginCallback;
                    if (iLoginCallback2 != null) {
                        iLoginCallback2.onFailed(i, str);
                    }
                    com.mihoyo.platform.account.sdk.callback.ILoginFlowErrorListener loginFlowErrorListener2 = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.getLoginFlowErrorListener();
                    if (loginFlowErrorListener2 != null) {
                        loginFlowErrorListener2.onShanYanError(str);
                    }
                }

                @Override // com.mihoyo.platform.account.sdk.callback.IOneKeyLoginAuthCallback
                public void onSuccess(@D60.l java.lang.String str) {
                    kotlin.jvm.internal.K.p(str, "flashToken");
                    com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.loginByFlash(activity, str, iLoginCallback);
                }
            });
        }
    }

    public final void oneKeyLoginGetPhone(@D60.m com.mihoyo.platform.account.sdk.callback.IOneKeyLoginGetPhoneCallback iOneKeyLoginGetPhoneCallback, int i) {
        if (com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext() != null) {
            com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.INSTANCE.init$passport_sdk_release(iOneKeyLoginGetPhoneCallback, i);
        } else if (iOneKeyLoginGetPhoneCallback != null) {
            iOneKeyLoginGetPhoneCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
        }
    }

    public final <T> boolean processRisk(@D60.l final android.app.Activity activity, int i, @D60.l final java.lang.String str, @D60.l X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<T>> tVar, @D60.l final kotlin.jvm.functions.Function1<? super com.mihoyo.platform.account.sdk.entity.LoginEntity, Ky.N0> function1, @D60.l final kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, Ky.N0> function2, @D60.m final kotlin.jvm.functions.Function1<? super java.lang.Integer, Ky.N0> function12) {
        java.lang.String message;
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "loginName");
        kotlin.jvm.internal.K.p(tVar, "response");
        kotlin.jvm.internal.K.p(function1, "passedAction");
        kotlin.jvm.internal.K.p(function2, "failedAction");
        com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.setLoginType$passport_sdk_release(i);
        java.lang.String strI = tVar.f().i("x-rpc-verify");
        com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
        if (commonResponse != null && commonResponse.isNeedRiskVerify$passport_sdk_release()) {
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(rs.C1539a.h, "after_login", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", "risk"), Ky.r0.a("login_type", java.lang.Integer.valueOf(i)), Ky.r0.a("risk_type", "verify")}));
            com.mihoyo.platform.account.sdk.risk.RiskManager riskManager = com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE;
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse2 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            riskManager.loginRiskVerify(activity, commonResponse2 != null ? commonResponse2.getMessage() : null, strI, new com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback() { // from class: com.mihoyo.platform.account.sdk.login.LoginManager.processRisk.1
                @Override // com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback
                public void onCancel() {
                    kotlin.jvm.functions.Function1<java.lang.Integer, Ky.N0> function13 = function12;
                    if (function13 != null) {
                        function13.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CANCEL_RISK_VERIFY));
                    }
                    com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportLoginFinish$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, false, null, 2, null);
                }

                @Override // com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback
                public void onFailed(int i2, @D60.l java.lang.String str2) {
                    kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                    function2.invoke(java.lang.Integer.valueOf(i2), str2);
                    com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportLoginFinish$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, false, null, 2, null);
                }

                @Override // com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback
                public void onSuccess(@D60.l com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity) {
                    kotlin.jvm.internal.K.p(loginEntity, "entity");
                    function1.invoke(loginEntity);
                }
            });
            return true;
        }
        com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse3 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
        if (commonResponse3 == null || !commonResponse3.isProtectiveBan$passport_sdk_release()) {
            return false;
        }
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(rs.C1539a.h, "after_login", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", "risk"), Ky.r0.a("login_type", java.lang.Integer.valueOf(i)), Ky.r0.a("risk_type", "protective_ban")}));
        com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse4 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
        if (commonResponse4 == null || (message = commonResponse4.getMessage()) == null) {
            message = "";
        }
        java.lang.String str2 = message;
        lz.r<android.content.Context, com.mihoyo.platform.account.sdk.ui.PorteCustomDialogType, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener, Ky.N0> confirmDialogHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getConfirmDialogHandler$passport_sdk_release();
        if (confirmDialogHandler$passport_sdk_release == null) {
            return true;
        }
        confirmDialogHandler$passport_sdk_release.invoke(activity, com.mihoyo.platform.account.sdk.ui.PorteCustomDialogType.PROTECT_BAN_DIALOG, com.mihoyo.platform.account.sdk.constant.Tips.RESET_PASSWORD_DIALOG_TITLE, str2, "取消", com.mihoyo.platform.account.sdk.constant.Tips.RESET_PASSWORD_DIALOG_TITLE, new com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener() { // from class: com.mihoyo.platform.account.sdk.login.LoginManager$processRisk$2$1
            @Override // com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener
            public void onNegativeButtonClick() {
                kotlin.jvm.functions.Function1<java.lang.Integer, Ky.N0> function13 = function12;
                if (function13 != null) {
                    function13.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CANCEL_RESET_PASSWORD));
                }
                com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportLoginFinish$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, false, null, 2, null);
                com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("risk", "protective_ban", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", Mt.f.d), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, "cancel in dialog")}));
            }

            @Override // com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener
            public void onPositiveButtonClick() {
                com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper porteWebViewHelper = com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE;
                android.app.Activity activity2 = activity;
                final kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> function22 = function2;
                final kotlin.jvm.functions.Function1<java.lang.Integer, Ky.N0> function13 = function12;
                porteWebViewHelper.openFindPasswordWeb(activity2, new com.mihoyo.platform.account.sdk.callback.ILoginFindPasswordCallback() { // from class: com.mihoyo.platform.account.sdk.login.LoginManager$processRisk$2$1$onPositiveButtonClick$1
                    @Override // com.mihoyo.platform.account.sdk.callback.ILoginFindPasswordCallback
                    public void onClosed() {
                        kotlin.jvm.functions.Function1<java.lang.Integer, Ky.N0> function14 = function13;
                        if (function14 != null) {
                            function14.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CANCEL_RESET_PASSWORD));
                        }
                        com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportLoginFinish$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, false, null, 2, null);
                        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("risk", "protective_ban", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", Mt.f.d), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, "cancel in web")}));
                    }

                    @Override // com.mihoyo.platform.account.sdk.callback.ILoginFindPasswordCallback
                    public void onSuccess(@D60.m java.lang.String str3) {
                        kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> function23 = function22;
                        java.lang.Integer numValueOf = java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_RESET_PASSWORD_ERROR);
                        if (str3 == null) {
                            str3 = "";
                        }
                        function23.invoke(numValueOf, str3);
                        com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportLoginFinish$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, false, null, 2, null);
                    }
                }, str);
            }
        });
        return true;
    }

    public final void refreshAccount(@D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils porteH5logUtils = com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE;
        porteH5logUtils.report(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, "login_refresh", Ny.o0.M(new Ky.V[]{Ky.r0.a("aid_param", loggedAccount$passport_sdk_release != null ? loggedAccount$passport_sdk_release.getAid() : null), Ky.r0.a("mid_param", loggedAccount$passport_sdk_release != null ? loggedAccount$passport_sdk_release.getMid() : null)}));
        if (loggedAccount$passport_sdk_release != null) {
            loginRefresh(loggedAccount$passport_sdk_release.getMid(), loggedAccount$passport_sdk_release.getToken$passport_sdk_release(), iLoginCallback);
            return;
        }
        porteH5logUtils.report(rs.C1539a.h, "refreshAccount", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, "current account is null")}));
        if (iLoginCallback != null) {
            iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR, "");
        }
    }

    public final void registerLoginFlowErrorListener(@D60.l com.mihoyo.platform.account.sdk.callback.ILoginFlowErrorListener iLoginFlowErrorListener) {
        kotlin.jvm.internal.K.p(iLoginFlowErrorListener, "listener");
        loginFlowErrorListener = iLoginFlowErrorListener;
    }

    public final void login(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "areaCode");
        kotlin.jvm.internal.K.p(str2, "phoneNumber");
        kotlin.jvm.internal.K.p(str3, "phoneCaptcha");
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("porte", "captcha_login", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, str2)}));
        if (com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext() != null) {
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportLoginStart(com.mihoyo.platform.account.sdk.constant.LoginType.SMS_LOGIN.getType());
            loginByMobileCaptcha(activity, str, str2, str3, iLoginCallback);
        } else if (iLoginCallback != null) {
            iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
        }
    }

    public final void login(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID);
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils porteH5logUtils = com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE;
        porteH5logUtils.report("porte", "account_list_login", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, str)}));
        com.mihoyo.platform.account.sdk.bean.Account account$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getAccount$passport_sdk_release(str);
        if (account$passport_sdk_release == null) {
            porteH5logUtils.report(rs.C1539a.h, "account_list_login", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, "not find account: " + str)}));
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR, "");
                return;
            }
            return;
        }
        int tokenType = account$passport_sdk_release.getTokenType();
        if (tokenType == com.mihoyo.platform.account.sdk.constant.TokenType.TOKEN_TYPE_GAME_TOKEN.getType()) {
            java.lang.String aid = account$passport_sdk_release.getAid();
            java.lang.Integer numP1 = aid != null ? JA.J.p1(aid) : null;
            java.lang.String tokenStr = account$passport_sdk_release.getTokenStr();
            if (numP1 == null || tokenStr == null) {
                return;
            }
            loginByGameToken(activity, numP1.intValue(), tokenStr, java.lang.Integer.valueOf(account$passport_sdk_release.getLoginType()), java.lang.Integer.valueOf(account$passport_sdk_release.getAccountType()), account$passport_sdk_release.getNickName(), true, iLoginCallback);
            return;
        }
        if (tokenType == com.mihoyo.platform.account.sdk.constant.TokenType.TOKEN_TYPE_STOKEN.getType()) {
            loginVerify(activity, account$passport_sdk_release, iLoginCallback, true);
        }
    }
}
