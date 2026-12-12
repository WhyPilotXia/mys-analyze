package com.mihoyo.platform.account.sdk.login.tap;

@kotlin.jvm.internal.r0({"SMAP\nPorteTapLoginManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PorteTapLoginManager.kt\ncom/mihoyo/platform/account/sdk/login/tap/PorteTapLoginManager\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,324:1\n37#2,2:325\n*S KotlinDebug\n*F\n+ 1 PorteTapLoginManager.kt\ncom/mihoyo/platform/account/sdk/login/tap/PorteTapLoginManager\n*L\n73#1:325,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteTapLoginManager {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager INSTANCE = new com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager();
    private static final int TAP_NOT_BIND_CODE = -3304;

    /* renamed from: com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager$bindPhone$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function2<com.mihoyo.platform.thirdparty.tap.TapActionTicketResult, java.lang.String, Ky.N0> {
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* renamed from: com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager$bindPhone$1$WhenMappings */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[com.mihoyo.platform.thirdparty.tap.TapActionTicketResult.values().length];
                try {
                    iArr[com.mihoyo.platform.thirdparty.tap.TapActionTicketResult.SUCCESS.ordinal()] = 1;
                } catch (java.lang.NoSuchFieldError unused) {
                }
                try {
                    iArr[com.mihoyo.platform.thirdparty.tap.TapActionTicketResult.FAILED.ordinal()] = 2;
                } catch (java.lang.NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(2);
            this.$activity = activity;
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
            invoke((com.mihoyo.platform.thirdparty.tap.TapActionTicketResult) obj, (java.lang.String) obj2);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.thirdparty.tap.TapActionTicketResult tapActionTicketResult, @D60.l final java.lang.String str) {
            kotlin.jvm.internal.K.p(tapActionTicketResult, Mt.a.e);
            kotlin.jvm.internal.K.p(str, "data");
            int i = com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0[tapActionTicketResult.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                com.mihoyo.platform.account.sdk.login.tap.web.TapLoginReport.INSTANCE.reportTapLoginFailed();
                this.$callback.onFailed(com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginErrorCode.TAP_ACTION_TICKET_ERROR, str);
                return;
            }
            com.mihoyo.platform.account.sdk.login.tap.web.TapBindWebHelper tapBindWebHelper = com.mihoyo.platform.account.sdk.login.tap.web.TapBindWebHelper.INSTANCE;
            final android.app.Activity activity = this.$activity;
            final com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            tapBindWebHelper.openWeb(activity, str, new com.mihoyo.platform.account.sdk.login.tap.web.ITapBindWebCallback() { // from class: com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.bindPhone.1.1
                @Override // com.mihoyo.platform.account.sdk.login.tap.web.ITapBindWebCallback
                public void onCancel(int i2) {
                    iLoginCallback.onCancel(com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginErrorCode.TAP_BIND_WEB_CANCEL);
                }

                @Override // com.mihoyo.platform.account.sdk.login.tap.web.ITapBindWebCallback
                public void onFailed(int i2) {
                    iLoginCallback.onFailed(i2, "");
                    com.mihoyo.platform.account.sdk.login.tap.web.TapLoginReport.INSTANCE.reportTapLoginBindFailed();
                    com.mihoyo.platform.account.sdk.callback.ILoginFlowErrorListener loginFlowErrorListener = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.getLoginFlowErrorListener();
                    if (loginFlowErrorListener != null) {
                        loginFlowErrorListener.onTapBindError(i2);
                    }
                }

                @Override // com.mihoyo.platform.account.sdk.login.tap.web.ITapBindWebCallback
                public void onSuccess() {
                    com.mihoyo.platform.account.sdk.login.tap.web.TapLoginReport.INSTANCE.reportTapLoginBindSucceed();
                    com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.INSTANCE.loginByTicket(activity, str, iLoginCallback);
                }
            });
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager$createActionTicket$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06461 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.tap.TapActionTicketEntity>, Ky.N0> {
        final /* synthetic */ kotlin.jvm.functions.Function2<com.mihoyo.platform.thirdparty.tap.TapActionTicketResult, java.lang.String, Ky.N0> $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C06461(kotlin.jvm.functions.Function2<? super com.mihoyo.platform.thirdparty.tap.TapActionTicketResult, ? super java.lang.String, Ky.N0> function2) {
            super(1);
            this.$callback = function2;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.tap.TapActionTicketEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.tap.TapActionTicketEntity> commonResponse) {
            kotlin.jvm.internal.K.p(commonResponse, "it");
            boolean zIsSuccess$passport_sdk_release = commonResponse.isSuccess$passport_sdk_release();
            java.lang.String str = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
            if (zIsSuccess$passport_sdk_release) {
                com.mihoyo.platform.account.sdk.login.tap.TapActionTicketEntity data = commonResponse.getData();
                java.lang.String actionTicket = data != null ? data.getActionTicket() : null;
                if (actionTicket == null || actionTicket.length() == 0) {
                    this.$callback.invoke(com.mihoyo.platform.thirdparty.tap.TapActionTicketResult.FAILED, com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
                    return;
                } else {
                    this.$callback.invoke(com.mihoyo.platform.thirdparty.tap.TapActionTicketResult.SUCCESS, actionTicket);
                    return;
                }
            }
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("taplogin create ticket failed: " + commonResponse.getRetCode() + org.slf4j.helpers.c.f + commonResponse.getMessage());
            kotlin.jvm.functions.Function2<com.mihoyo.platform.thirdparty.tap.TapActionTicketResult, java.lang.String, Ky.N0> function2 = this.$callback;
            com.mihoyo.platform.thirdparty.tap.TapActionTicketResult tapActionTicketResult = com.mihoyo.platform.thirdparty.tap.TapActionTicketResult.FAILED;
            java.lang.String message = commonResponse.getMessage();
            if (message != null) {
                str = message;
            }
            function2.invoke(tapActionTicketResult, str);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager$createActionTicket$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ kotlin.jvm.functions.Function2<com.mihoyo.platform.thirdparty.tap.TapActionTicketResult, java.lang.String, Ky.N0> $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(kotlin.jvm.functions.Function2<? super com.mihoyo.platform.thirdparty.tap.TapActionTicketResult, ? super java.lang.String, Ky.N0> function2) {
            super(1);
            this.$callback = function2;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarmLocalNetworkError("createThirdpartyBindMobileActionTicket", th.getMessage());
            this.$callback.invoke(com.mihoyo.platform.thirdparty.tap.TapActionTicketResult.FAILED, com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager$loginByTicket$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06471 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>, Ky.N0> {
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* renamed from: com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager$loginByTicket$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C01121 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.entity.LoginEntity, Ky.N0> {
            final /* synthetic */ android.app.Activity $activity;
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01121(android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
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
                com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
                android.app.Activity activity = this.$activity;
                com.mihoyo.platform.account.sdk.constant.LoginType loginType = com.mihoyo.platform.account.sdk.constant.LoginType.TAP_LOGIN;
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager porteTapLoginManager = com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.INSTANCE;
                com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity = loginEntity.getUserInfoEntity();
                com.mihoyo.platform.account.sdk.login.LoginManager.afterLogin$default(loginManager, activity, loginType, loginEntity, iLoginCallback, null, porteTapLoginManager.getNickName(userInfoEntity != null ? userInfoEntity.getLinkEntities() : null), true, 16, null);
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager$loginByTicket$1$2, reason: invalid class name */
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
                this.$callback.onFailed(i, str);
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager$loginByTicket$1$3, reason: invalid class name */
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
                this.$callback.onCancel(i);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06471(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, android.app.Activity activity) {
            super(1);
            this.$callback = iLoginCallback;
            this.$activity = activity;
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
            java.lang.String str = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
            if (commonResponse == null || !commonResponse.isSuccess$passport_sdk_release()) {
                if (com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.processRisk(this.$activity, com.mihoyo.platform.account.sdk.constant.LoginType.TAP_LOGIN.getType(), "", tVar, new com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.C06471.C01121(this.$activity, this.$callback), new com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.C06471.AnonymousClass2(this.$callback), new com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.C06471.AnonymousClass3(this.$callback))) {
                    return;
                }
                com.mihoyo.platform.account.sdk.login.tap.web.TapLoginReport.INSTANCE.reportTapLoginFailed();
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse2 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                int iB = (commonResponse2 == null || (retCode = commonResponse2.getRetCode()) == null) ? tVar.b() : retCode.intValue();
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse3 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                if (commonResponse3 != null && (message = commonResponse3.getMessage()) != null) {
                    str = message;
                }
                iLoginCallback.onFailed(iB, str);
                return;
            }
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse4 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity = commonResponse4 != null ? (com.mihoyo.platform.account.sdk.entity.LoginEntity) commonResponse4.getData() : null;
            if (loginEntity == null) {
                this.$callback.onFailed(com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginErrorCode.TAP_BIND_RESPONSE_ERROR, com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
                return;
            }
            com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
            android.app.Activity activity = this.$activity;
            com.mihoyo.platform.account.sdk.constant.LoginType loginType = com.mihoyo.platform.account.sdk.constant.LoginType.TAP_LOGIN;
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback2 = this.$callback;
            com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager porteTapLoginManager = com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.INSTANCE;
            com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity = loginEntity.getUserInfoEntity();
            com.mihoyo.platform.account.sdk.login.LoginManager.afterLogin$default(loginManager, activity, loginType, loginEntity, iLoginCallback2, null, porteTapLoginManager.getNickName(userInfoEntity != null ? userInfoEntity.getLinkEntities() : null), true, 16, null);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager$loginByTicket$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06482 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06482(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(1);
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.login.tap.web.TapLoginReport.INSTANCE.reportTapLoginFailed();
            com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
            java.lang.String loginBaseUrl$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release();
            java.lang.String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            loginManager.loginRequestErrorReport(loginBaseUrl$passport_sdk_release, "account/ma-cn-passport/app/loginByThirdpartyBindMobileTicket", message);
            this.$callback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager$tapVerify$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06491 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>, Ky.N0> {
        final /* synthetic */ java.lang.String $accessToken;
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* renamed from: com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager$tapVerify$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C01131 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.entity.LoginEntity, Ky.N0> {
            final /* synthetic */ android.app.Activity $activity;
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01131(android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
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
                com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
                android.app.Activity activity = this.$activity;
                com.mihoyo.platform.account.sdk.constant.LoginType loginType = com.mihoyo.platform.account.sdk.constant.LoginType.TAP_LOGIN;
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager porteTapLoginManager = com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.INSTANCE;
                com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity = loginEntity.getUserInfoEntity();
                com.mihoyo.platform.account.sdk.login.LoginManager.afterLogin$default(loginManager, activity, loginType, loginEntity, iLoginCallback, null, porteTapLoginManager.getNickName(userInfoEntity != null ? userInfoEntity.getLinkEntities() : null), false, 80, null);
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager$tapVerify$1$2, reason: invalid class name */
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
                this.$callback.onFailed(i, str);
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager$tapVerify$1$3, reason: invalid class name */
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
                this.$callback.onCancel(i);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06491(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, android.app.Activity activity, java.lang.String str) {
            super(1);
            this.$callback = iLoginCallback;
            this.$activity = activity;
            this.$accessToken = str;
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
            java.lang.String str = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
            if (commonResponse != null && commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse2 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity = commonResponse2 != null ? (com.mihoyo.platform.account.sdk.entity.LoginEntity) commonResponse2.getData() : null;
                if (loginEntity == null) {
                    this.$callback.onFailed(com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginErrorCode.TAP_LOGIN_RESPONSE_ERROR, com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
                    return;
                }
                com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
                android.app.Activity activity = this.$activity;
                com.mihoyo.platform.account.sdk.constant.LoginType loginType = com.mihoyo.platform.account.sdk.constant.LoginType.TAP_LOGIN;
                com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
                com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager porteTapLoginManager = com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.INSTANCE;
                com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity = loginEntity.getUserInfoEntity();
                com.mihoyo.platform.account.sdk.login.LoginManager.afterLogin$default(loginManager, activity, loginType, loginEntity, iLoginCallback, null, porteTapLoginManager.getNickName(userInfoEntity != null ? userInfoEntity.getLinkEntities() : null), false, 80, null);
                return;
            }
            if (com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.processRisk(this.$activity, com.mihoyo.platform.account.sdk.constant.LoginType.TAP_LOGIN.getType(), "", tVar, new com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.C06491.C01131(this.$activity, this.$callback), new com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.C06491.AnonymousClass2(this.$callback), new com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.C06491.AnonymousClass3(this.$callback))) {
                return;
            }
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse3 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            if (commonResponse3 != null) {
                java.lang.Integer retCode2 = commonResponse3.getRetCode();
                int i = com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.TAP_NOT_BIND_CODE;
                if (retCode2 != null && retCode2.intValue() == i) {
                    com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.INSTANCE.bindPhone(this.$activity, this.$accessToken, this.$callback);
                    return;
                }
            }
            com.mihoyo.platform.account.sdk.login.tap.web.TapLoginReport.INSTANCE.reportTapLoginFailed();
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback2 = this.$callback;
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse4 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            int iB = (commonResponse4 == null || (retCode = commonResponse4.getRetCode()) == null) ? tVar.b() : retCode.intValue();
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse5 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            if (commonResponse5 != null && (message = commonResponse5.getMessage()) != null) {
                str = message;
            }
            iLoginCallback2.onFailed(iB, str);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager$tapVerify$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06502 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06502(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(1);
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.login.tap.web.TapLoginReport.INSTANCE.reportTapLoginFailed();
            com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
            java.lang.String loginBaseUrl$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release();
            java.lang.String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            loginManager.loginRequestErrorReport(loginBaseUrl$passport_sdk_release, "account/ma-cn-passport/app/loginByThirdparty", message);
            this.$callback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
        }
    }

    private PorteTapLoginManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bindPhone(android.app.Activity activity, java.lang.String str, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        createActionTicket(str, new com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.AnonymousClass1(activity, iLoginCallback));
    }

    private final void createActionTicket(java.lang.String str, kotlin.jvm.functions.Function2<? super com.mihoyo.platform.thirdparty.tap.TapActionTicketResult, ? super java.lang.String, Ky.N0> function2) {
        com.mihoyo.platform.account.sdk.login.tap.TapLoginApiServices tapLoginApiServices = (com.mihoyo.platform.account.sdk.login.tap.TapLoginApiServices) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.tap.TapLoginApiServices.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (tapLoginApiServices == null) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportError("create api service failed!");
            return;
        }
        java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("thirdparty_type", "tp"), Ky.r0.a("token", str)});
        com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
        com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.tap.TapLoginApiServices.DefaultImpls.createThirdpartyBindMobileActionTicket$default(tapLoginApiServices, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue(), new com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.C06461(function2), new com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.AnonymousClass2(function2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.String getNickName(java.util.List<com.mihoyo.platform.account.sdk.entity.LinkEntity> list) {
        if (list != null) {
            for (com.mihoyo.platform.account.sdk.entity.LinkEntity linkEntity : list) {
                if (kotlin.jvm.internal.K.g(linkEntity.getThirdparty(), "tp")) {
                    return linkEntity.getNickname();
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loginByTicket(android.app.Activity activity, java.lang.String str, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        com.mihoyo.platform.account.sdk.login.tap.TapLoginApiServices tapLoginApiServices = (com.mihoyo.platform.account.sdk.login.tap.TapLoginApiServices) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.tap.TapLoginApiServices.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (tapLoginApiServices == null) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportError("create api service failed!");
            return;
        }
        java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("action_ticket", str)});
        com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
        com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.tap.TapLoginApiServices.DefaultImpls.loginByThirdpartyBindMobileTicket$default(tapLoginApiServices, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.LOGIN.getValue(), new com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.C06471(iLoginCallback, activity), new com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.C06482(iLoginCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tapVerify(android.app.Activity activity, java.lang.String str, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        com.mihoyo.platform.account.sdk.login.tap.TapLoginApiServices tapLoginApiServices = (com.mihoyo.platform.account.sdk.login.tap.TapLoginApiServices) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.tap.TapLoginApiServices.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (tapLoginApiServices == null) {
            return;
        }
        java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("register_new", java.lang.Boolean.FALSE), Ky.r0.a("thirdparty_type", "tp"), Ky.r0.a("token", str)});
        com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
        com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.tap.TapLoginApiServices.DefaultImpls.loginByThirdparty$default(tapLoginApiServices, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.LOGIN.getValue(), new com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.C06491(iLoginCallback, activity, str), new com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.C06502(iLoginCallback));
    }

    public final void init() {
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null) {
            return;
        }
        try {
            com.taptap.sdk.core.TapTapSdkOptions tapTapSdkOptions = new com.taptap.sdk.core.TapTapSdkOptions(porteInfo.getTaptapId(), porteInfo.getTaptapToken(), 0, (java.lang.String) null, (java.lang.String) null, false, false, (org.json.JSONObject) null, (java.lang.String) null, false, com.taptap.sdk.core.TapTapLanguage.ZH_HANS, false, false, 0, 15352, (kotlin.jvm.internal.DefaultConstructorMarker) null);
            android.content.Context applicationContext = porteInfo.getApplicationContext();
            if (applicationContext != null) {
                com.taptap.sdk.core.TapTapSdk.init(applicationContext, tapTapSdkOptions);
            }
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportError(Ky.q.i(e));
        }
    }

    public final void verify(@D60.l final android.app.Activity activity, @D60.l final com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(iLoginCallback, Mt.a.b);
        com.mihoyo.platform.account.sdk.login.tap.web.TapLoginReport.INSTANCE.reportTapLoginInvoke();
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getTaptapId().length() == 0 || porteInfo.getTaptapToken().length() == 0) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("no taptap client id or token");
            iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginErrorCode.TAP_SDK_PARAM_ERROR, "");
            return;
        }
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.report$default(com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE, "taptap", "open_tap", null, 4, null);
        try {
            java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
            linkedHashSet.add("public_profile");
            com.taptap.sdk.login.TapTapLogin.loginWithScopes(activity, (java.lang.String[]) linkedHashSet.toArray(new java.lang.String[0]), new com.taptap.sdk.kit.internal.callback.TapTapCallback<com.taptap.sdk.login.TapTapAccount>() { // from class: com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.verify.1
                public void onCancel() {
                    com.mihoyo.platform.account.sdk.login.tap.web.TapLoginReport.INSTANCE.reportTapTapFailed();
                    com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("taptap", (16 & 2) != 0 ? null : "open_tap", -2, Mt.f.d, (16 & 16) != 0 ? null : null);
                    iLoginCallback.onCancel(com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginErrorCode.TAP_SDK_LOGIN_CANCEL);
                }

                public void onFail(@D60.l com.taptap.sdk.kit.internal.exception.TapTapException tapTapException) {
                    kotlin.jvm.internal.K.p(tapTapException, "exception");
                    com.mihoyo.platform.account.sdk.login.tap.web.TapLoginReport.INSTANCE.reportTapTapFailed();
                    com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("taptap", (16 & 2) != 0 ? null : "open_tap", -1, java.lang.String.valueOf(tapTapException.getMessage()), (16 & 16) != 0 ? null : null);
                    iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginErrorCode.TAP_SDK_LOGIN_ERROR, "");
                }

                public void onSuccess(@D60.l com.taptap.sdk.login.TapTapAccount tapTapAccount) {
                    kotlin.jvm.internal.K.p(tapTapAccount, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT);
                    java.util.HashMap map = new java.util.HashMap();
                    map.put("mac_key", tapTapAccount.getAccessToken().getMacKey());
                    map.put("kid", tapTapAccount.getAccessToken().getKid());
                    map.put("client_id", com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getTaptapId());
                    byte[] bytes = com.mihoyo.platform.utilities.JsonHelper.INSTANCE.toJSONString(map).getBytes(JA.g.b);
                    kotlin.jvm.internal.K.o(bytes, "this as java.lang.String).getBytes(charset)");
                    com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginManager.INSTANCE.tapVerify(activity, com.mihoyo.platform.utilities.CryptoExtendKt.toBase64String(bytes), iLoginCallback);
                }
            });
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
            com.mihoyo.platform.account.sdk.login.tap.web.TapLoginReport.INSTANCE.reportTapTapFailed();
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("taptap", (16 & 2) != 0 ? null : "open_tap", -1, java.lang.String.valueOf(e.getMessage()), (16 & 16) != 0 ? null : null);
        }
    }
}
