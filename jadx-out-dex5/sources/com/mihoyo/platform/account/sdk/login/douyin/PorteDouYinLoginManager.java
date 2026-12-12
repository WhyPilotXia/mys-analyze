package com.mihoyo.platform.account.sdk.login.douyin;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteDouYinLoginManager {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager INSTANCE = new com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager();

    public interface GetGameCodeCallback {
        void onFailed(int i, @D60.m java.lang.String str);

        void onSuccess(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3);
    }

    public interface PreLoginCallback {
        void onFailed(int i, @D60.m java.lang.String str);

        void onSuccess(@D60.l java.lang.String str, @D60.l java.lang.String str2);
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager$getGameCodeByDouYinCloud$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetGameCodeByDouyinEntity>, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.GetGameCodeCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.GetGameCodeCallback getGameCodeCallback) {
            super(1);
            this.$callback = getGameCodeCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetGameCodeByDouyinEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetGameCodeByDouyinEntity> commonResponse) {
            java.lang.String gameCode;
            java.lang.String mihoyoOpenId;
            java.lang.String douyinOpenId;
            if (!commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.GetGameCodeCallback getGameCodeCallback = this.$callback;
                java.lang.Integer retCode = commonResponse.getRetCode();
                int iIntValue = retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR;
                java.lang.String message = commonResponse.getMessage();
                if (message == null) {
                    message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                }
                getGameCodeCallback.onFailed(iIntValue, message);
                return;
            }
            com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.GetGameCodeCallback getGameCodeCallback2 = this.$callback;
            com.mihoyo.platform.account.sdk.entity.GetGameCodeByDouyinEntity data = commonResponse.getData();
            java.lang.String str = "";
            if (data == null || (gameCode = data.getGameCode()) == null) {
                gameCode = "";
            }
            com.mihoyo.platform.account.sdk.entity.GetGameCodeByDouyinEntity data2 = commonResponse.getData();
            if (data2 == null || (mihoyoOpenId = data2.getMihoyoOpenId()) == null) {
                mihoyoOpenId = "";
            }
            com.mihoyo.platform.account.sdk.entity.GetGameCodeByDouyinEntity data3 = commonResponse.getData();
            if (data3 != null && (douyinOpenId = data3.getDouyinOpenId()) != null) {
                str = douyinOpenId;
            }
            getGameCodeCallback2.onSuccess(gameCode, mihoyoOpenId, str);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager$getGameCodeByDouYinCloud$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.GetGameCodeCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.GetGameCodeCallback getGameCodeCallback) {
            super(1);
            this.$callback = getGameCodeCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            this.$callback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager$loginByDouYinFlash$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06371 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>, Ky.N0> {
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* renamed from: com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager$loginByDouYinFlash$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C01101 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.entity.LoginEntity, Ky.N0> {
            final /* synthetic */ android.app.Activity $activity;
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01101(android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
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
                com.mihoyo.platform.account.sdk.login.LoginManager.afterLogin$default(com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE, this.$activity, com.mihoyo.platform.account.sdk.constant.LoginType.DOUYIN_LOGIN, loginEntity, this.$callback, null, null, false, I20.e.y, null);
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager$loginByDouYinFlash$1$2, reason: invalid class name */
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
                com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginReport.INSTANCE.reportPhoneLoginFailed();
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager$loginByDouYinFlash$1$3, reason: invalid class name */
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
        public C06371(android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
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
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            if (commonResponse != null && commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
                android.app.Activity activity = this.$activity;
                com.mihoyo.platform.account.sdk.constant.LoginType loginType = com.mihoyo.platform.account.sdk.constant.LoginType.DOUYIN_LOGIN;
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse2 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                com.mihoyo.platform.account.sdk.login.LoginManager.afterLogin$default(loginManager, activity, loginType, commonResponse2 != null ? (com.mihoyo.platform.account.sdk.entity.LoginEntity) commonResponse2.getData() : null, this.$callback, null, null, false, I20.e.y, null);
                return;
            }
            if (com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.processRisk(this.$activity, com.mihoyo.platform.account.sdk.constant.LoginType.DOUYIN_LOGIN.getType(), "", tVar, new com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.C06371.C01101(this.$activity, this.$callback), new com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.C06371.AnonymousClass2(this.$callback), new com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.C06371.AnonymousClass3(this.$callback))) {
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
            com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginReport.INSTANCE.reportPhoneLoginFailed();
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager$loginByDouYinFlash$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06382 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06382(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(1);
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
            com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginReport.INSTANCE.reportPhoneLoginFailed();
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager$preLoginByDouYinFlash$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06391 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.PreLoginDouYinEntity>, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.PreLoginCallback $callback;
        final /* synthetic */ java.lang.String $token;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06391(com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.PreLoginCallback preLoginCallback, java.lang.String str) {
            super(1);
            this.$callback = preLoginCallback;
            this.$token = str;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.PreLoginDouYinEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.PreLoginDouYinEntity> commonResponse) {
            java.lang.String mobile;
            if (commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.PreLoginCallback preLoginCallback = this.$callback;
                java.lang.String str = this.$token;
                com.mihoyo.platform.account.sdk.entity.PreLoginDouYinEntity data = commonResponse.getData();
                if (data == null || (mobile = data.getMobile()) == null) {
                    mobile = "";
                }
                preLoginCallback.onSuccess(str, mobile);
                com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginReport.INSTANCE.reportGetPhoneSuccess();
                return;
            }
            com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.PreLoginCallback preLoginCallback2 = this.$callback;
            java.lang.Integer retCode = commonResponse.getRetCode();
            int iIntValue = retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR;
            java.lang.String message = commonResponse.getMessage();
            if (message == null) {
                message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
            }
            preLoginCallback2.onFailed(iIntValue, message);
            com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginReport.INSTANCE.reportGetPhoneFailed();
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager$preLoginByDouYinFlash$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06402 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.PreLoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06402(com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.PreLoginCallback preLoginCallback) {
            super(1);
            this.$callback = preLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            this.$callback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginReport.INSTANCE.reportGetPhoneFailed();
        }
    }

    private PorteDouYinLoginManager() {
    }

    public final void getGameCodeByDouYinCloud(@D60.l java.lang.String str, boolean z, @D60.l com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.GetGameCodeCallback getGameCodeCallback) {
        kotlin.jvm.internal.K.p(str, "riskInfo");
        kotlin.jvm.internal.K.p(getGameCodeCallback, Mt.a.b);
        com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginApiServices douYinLoginApiServices = (com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginApiServices) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginApiServices.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (douYinLoginApiServices == null) {
            return;
        }
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        if (loggedAccount$passport_sdk_release == null) {
            getGameCodeCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR, "登录态失效，请重新登录");
            return;
        }
        java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("risk_info", str)});
        java.lang.String str2 = "stoken=" + loggedAccount$passport_sdk_release.getTokenStr() + ";mid=" + loggedAccount$passport_sdk_release.getMid();
        com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
        Wx.B bF6 = com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginApiServices.DefaultImpls.getGameCodeByDouYinCloud$default(douYinLoginApiServices, null, requestUtils.createSign(mapM), str2, requestUtils.createBody(mapM), 1, null).F6(4L, java.util.concurrent.TimeUnit.SECONDS);
        kotlin.jvm.internal.K.o(bF6, "service.getGameCodeByDou…eout(4, TimeUnit.SECONDS)");
        com.mihoyo.platform.account.sdk.network.RxExtendKt.customSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(bF6), com.mihoyo.platform.account.sdk.network.RequestStage.LOGIN.getValue(), z, new com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.AnonymousClass1(getGameCodeCallback), new com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.AnonymousClass2(getGameCodeCallback));
    }

    public final void loginByDouYinFlash(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "token");
        com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginApiServices douYinLoginApiServices = (com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginApiServices) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginApiServices.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (douYinLoginApiServices == null) {
            return;
        }
        java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("token", str)});
        com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginReport.INSTANCE.reportPhoneLoginStart();
        com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
        com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginApiServices.DefaultImpls.loginByDouYinFlash$default(douYinLoginApiServices, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.LOGIN.getValue(), new com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.C06371(activity, iLoginCallback), new com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.C06382(iLoginCallback));
    }

    public final void preLoginByDouYinFlash(@D60.l java.lang.String str, @D60.l com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.PreLoginCallback preLoginCallback) {
        kotlin.jvm.internal.K.p(str, "token");
        kotlin.jvm.internal.K.p(preLoginCallback, Mt.a.b);
        com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginApiServices douYinLoginApiServices = (com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginApiServices) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginApiServices.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (douYinLoginApiServices == null) {
            return;
        }
        java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("token", str)});
        com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginReport.INSTANCE.reportGetPhoneStart();
        com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
        Wx.B bF6 = com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginApiServices.DefaultImpls.preLoginByDouYinFlash$default(douYinLoginApiServices, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null).F6(4L, java.util.concurrent.TimeUnit.SECONDS);
        kotlin.jvm.internal.K.o(bF6, "service.preLoginByDouYin…eout(4, TimeUnit.SECONDS)");
        com.mihoyo.platform.account.sdk.network.RxExtendKt.simpleSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(bF6), new com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.C06391(preLoginCallback, str), new com.mihoyo.platform.account.sdk.login.douyin.PorteDouYinLoginManager.C06402(preLoginCallback));
    }
}
