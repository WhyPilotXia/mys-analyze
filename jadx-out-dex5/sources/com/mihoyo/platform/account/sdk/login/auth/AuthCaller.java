package com.mihoyo.platform.account.sdk.login.auth;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class AuthCaller {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.auth.AuthCaller INSTANCE = new com.mihoyo.platform.account.sdk.login.auth.AuthCaller();

    /* renamed from: com.mihoyo.platform.account.sdk.login.auth.AuthCaller$loginByAuthTicket$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>, Ky.N0> {
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;
        final /* synthetic */ java.lang.String $nickName;

        /* renamed from: com.mihoyo.platform.account.sdk.login.auth.AuthCaller$loginByAuthTicket$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C01091 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.entity.LoginEntity, Ky.N0> {
            final /* synthetic */ android.app.Activity $activity;
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;
            final /* synthetic */ java.lang.String $nickName;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01091(android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, java.lang.String str) {
                super(1);
                this.$activity = activity;
                this.$callback = iLoginCallback;
                this.$nickName = str;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
                invoke((com.mihoyo.platform.account.sdk.entity.LoginEntity) obj);
                return Ky.N0.a;
            }

            public final void invoke(@D60.l com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity) {
                kotlin.jvm.internal.K.p(loginEntity, "newEntity");
                com.mihoyo.platform.account.sdk.login.LoginManager.afterLogin$default(com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE, this.$activity, com.mihoyo.platform.account.sdk.constant.LoginType.MYS_AUTH, loginEntity, this.$callback, null, this.$nickName, false, 80, null);
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.auth.AuthCaller$loginByAuthTicket$1$2, reason: invalid class name */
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

        /* renamed from: com.mihoyo.platform.account.sdk.login.auth.AuthCaller$loginByAuthTicket$1$3, reason: invalid class name */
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, java.lang.String str) {
            super(1);
            this.$activity = activity;
            this.$callback = iLoginCallback;
            this.$nickName = str;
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
                com.mihoyo.platform.account.sdk.constant.LoginType loginType = com.mihoyo.platform.account.sdk.constant.LoginType.MYS_AUTH;
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse2 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                com.mihoyo.platform.account.sdk.login.LoginManager.afterLogin$default(loginManager, activity, loginType, commonResponse2 != null ? (com.mihoyo.platform.account.sdk.entity.LoginEntity) commonResponse2.getData() : null, this.$callback, null, this.$nickName, false, 80, null);
                return;
            }
            if (com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.processRisk(this.$activity, com.mihoyo.platform.account.sdk.constant.LoginType.MYS_AUTH.getType(), "", tVar, new com.mihoyo.platform.account.sdk.login.auth.AuthCaller.AnonymousClass1.C01091(this.$activity, this.$callback, this.$nickName), new com.mihoyo.platform.account.sdk.login.auth.AuthCaller.AnonymousClass1.AnonymousClass2(this.$callback), new com.mihoyo.platform.account.sdk.login.auth.AuthCaller.AnonymousClass1.AnonymousClass3(this.$callback))) {
                return;
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportAuthLoginResult(2);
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
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.auth.AuthCaller$loginByAuthTicket$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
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
            loginManager.loginRequestErrorReport(loginBaseUrl$passport_sdk_release, "account/ma-cn-passport/app/loginByAuthTicket", message);
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportAuthLoginResult(2);
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
        }
    }

    private AuthCaller() {
    }

    private final java.lang.String getMYSVersion(android.content.Context context, java.lang.String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(e.getMessage());
            return "";
        }
    }

    private final boolean isAuthLoginSupport(android.content.Context context, java.lang.String str, java.lang.String str2) {
        java.lang.String mYSVersion = getMYSVersion(context, str);
        return (mYSVersion == null || mYSVersion.length() == 0 || mYSVersion.compareTo(str2) < 0) ? false : true;
    }

    public final boolean isAuthConfirmed(@D60.m java.lang.String str) {
        if (kotlin.jvm.internal.K.g(str, "0")) {
            return true;
        }
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportAuthLoginResult(2);
        return false;
    }

    public final void loginByAuthTicket(@D60.l android.app.Activity activity, @D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.report$default(com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE, "mys_auth", "login_by_auth_ticket_invoke", null, 4, null);
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null) {
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
            }
        } else {
            if (str == null || str.length() == 0) {
                com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("internal error in login_by_auth_ticket, ticket empty");
                if (iLoginCallback != null) {
                    iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_PARAM_PARSE_ERROR, "");
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, porteInfo.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
            if (loginApiService == null) {
                return;
            }
            java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("ticket", str)});
            com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
            com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.loginByAuthTicket$default(loginApiService, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.LOGIN.getValue(), new com.mihoyo.platform.account.sdk.login.auth.AuthCaller.AnonymousClass1(activity, iLoginCallback, str2), new com.mihoyo.platform.account.sdk.login.auth.AuthCaller.AnonymousClass2(iLoginCallback));
        }
    }

    public final int openMYSAuth(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "authKey");
        kotlin.jvm.internal.K.p(str2, "packageName");
        kotlin.jvm.internal.K.p(str3, "appSign");
        kotlin.jvm.internal.K.p(str4, "bbsPackageName");
        kotlin.jvm.internal.K.p(str5, "bbsSupportMinVersion");
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils porteH5logUtils = com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE;
        porteH5logUtils.report("mys_auth", "open_mys", Ny.o0.M(new Ky.V[]{Ky.r0.a("auth_key", str), Ky.r0.a("package_name", str2), Ky.r0.a("appSign", str3), Ky.r0.a("bbs_support_ver", str5)}));
        if (!isAuthLoginSupport(context, str4, str5)) {
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportCallAuth(2);
            porteH5logUtils.report("mys_auth", "open_mys", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, "mys version not support")}));
            return com.mihoyo.platform.account.sdk.constant.ErrorCode.AUTH_LOGIN_MYS_NOT_SUPPORT;
        }
        try {
            context.startActivity(new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse("mihoyobbs://auth?auth_key=" + str + "&pkg_name=" + str2 + "&app_sign=" + str3)));
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportCallAuth(1);
            return 0;
        } catch (android.content.ActivityNotFoundException e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(e.getMessage());
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportCallAuth(2);
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("mys_auth", "open_mys", -1, java.lang.String.valueOf(e.getMessage()), Ny.o0.M(new Ky.V[]{Ky.r0.a(Mt.a.e, -1)}));
            return com.mihoyo.platform.account.sdk.constant.ErrorCode.AUTH_LOGIN_MYS_NOT_SUPPORT;
        } catch (java.lang.Exception e2) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(e2.getMessage());
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportCallAuth(2);
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("mys_auth", "open_mys", -1, java.lang.String.valueOf(e2.getMessage()), Ny.o0.M(new Ky.V[]{Ky.r0.a(Mt.a.e, -2)}));
            return com.mihoyo.platform.account.sdk.constant.ErrorCode.AUTH_LOGIN_OPEN_MYS_FAILED;
        }
    }
}
