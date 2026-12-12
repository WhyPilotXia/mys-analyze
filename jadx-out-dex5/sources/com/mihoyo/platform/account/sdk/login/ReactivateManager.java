package com.mihoyo.platform.account.sdk.login;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ReactivateManager {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.ReactivateManager INSTANCE = new com.mihoyo.platform.account.sdk.login.ReactivateManager();

    /* renamed from: com.mihoyo.platform.account.sdk.login.ReactivateManager$afterReactivate$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(0);
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m26invoke();
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m26invoke() {
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onSuccess(com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getCurrentAccount());
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportReactivateFinishSucceed();
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.ReactivateManager$afterReactivate$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.bean.Account $account;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(com.mihoyo.platform.account.sdk.bean.Account account, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(0);
            this.$account = account;
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m27invoke();
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m27invoke() {
            com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.saveAccount$passport_sdk_release(this.$account);
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onSuccess(this.$account);
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportReactivateFinishSucceed();
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.ReactivateManager$afterReactivate$3, reason: invalid class name */
    public static final class AnonymousClass3 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(0);
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m28invoke();
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m28invoke() {
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.MYS_SWITCH_ACCOUNT_ERROR, com.mihoyo.platform.account.sdk.constant.Tips.SWITCH_ACCOUNT_FAILED);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.ReactivateManager$afterReactivateAndRisk$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06291 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06291(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(0);
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m29invoke();
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m29invoke() {
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onSuccess(com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getCurrentAccount());
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportReactivateFinishSucceed();
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.ReactivateManager$afterReactivateAndRisk$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06302 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.bean.Account $account;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06302(com.mihoyo.platform.account.sdk.bean.Account account, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(0);
            this.$account = account;
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m30invoke();
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m30invoke() {
            com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.saveAccount$passport_sdk_release(this.$account);
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onSuccess(this.$account);
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportReactivateFinishSucceed();
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.ReactivateManager$afterReactivateAndRisk$3, reason: invalid class name and case insensitive filesystem */
    public static final class C06313 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06313(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(0);
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m31invoke();
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m31invoke() {
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.MYS_SWITCH_ACCOUNT_ERROR, com.mihoyo.platform.account.sdk.constant.Tips.SWITCH_ACCOUNT_FAILED);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.ReactivateManager$reactivateAccount$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06321 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>, Ky.N0> {
        final /* synthetic */ android.app.Activity $act;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;
        final /* synthetic */ kotlin.jvm.functions.Function1<java.lang.Boolean, Ky.N0> $closeAction;
        final /* synthetic */ com.mihoyo.platform.account.sdk.bean.ReactivateInfo $reactivateInfo;

        /* renamed from: com.mihoyo.platform.account.sdk.login.ReactivateManager$reactivateAccount$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C01081 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.entity.LoginEntity, Ky.N0> {
            final /* synthetic */ android.app.Activity $act;
            final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;
            final /* synthetic */ com.mihoyo.platform.account.sdk.bean.ReactivateInfo $reactivateInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01081(android.app.Activity activity, com.mihoyo.platform.account.sdk.bean.ReactivateInfo reactivateInfo, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
                super(1);
                this.$act = activity;
                this.$reactivateInfo = reactivateInfo;
                this.$callback = iLoginCallback;
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
                invoke((com.mihoyo.platform.account.sdk.entity.LoginEntity) obj);
                return Ky.N0.a;
            }

            public final void invoke(@D60.l com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity) {
                kotlin.jvm.internal.K.p(loginEntity, "newEntity");
                com.mihoyo.platform.account.sdk.login.ReactivateManager.INSTANCE.afterReactivateAndRisk(this.$act, this.$reactivateInfo.getLoginType(), this.$reactivateInfo.getAccountType(), this.$reactivateInfo.getNickName(), loginEntity, this.$callback);
            }
        }

        /* renamed from: com.mihoyo.platform.account.sdk.login.ReactivateManager$reactivateAccount$1$2, reason: invalid class name */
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

        /* renamed from: com.mihoyo.platform.account.sdk.login.ReactivateManager$reactivateAccount$1$3, reason: invalid class name */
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
        /* JADX WARN: Multi-variable type inference failed */
        public C06321(android.app.Activity activity, com.mihoyo.platform.account.sdk.bean.ReactivateInfo reactivateInfo, kotlin.jvm.functions.Function1<? super java.lang.Boolean, Ky.N0> function1, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            super(1);
            this.$act = activity;
            this.$reactivateInfo = reactivateInfo;
            this.$closeAction = function1;
            this.$callback = iLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>> tVar) {
            java.lang.String message;
            java.lang.Integer retCode;
            com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity;
            kotlin.jvm.internal.K.p(tVar, "it");
            if (com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.processRisk(this.$act, this.$reactivateInfo.getLoginType(), "", tVar, new com.mihoyo.platform.account.sdk.login.ReactivateManager.C06321.C01081(this.$act, this.$reactivateInfo, this.$callback), new com.mihoyo.platform.account.sdk.login.ReactivateManager.C06321.AnonymousClass2(this.$callback), new com.mihoyo.platform.account.sdk.login.ReactivateManager.C06321.AnonymousClass3(this.$callback))) {
                kotlin.jvm.functions.Function1<java.lang.Boolean, Ky.N0> function1 = this.$closeAction;
                if (function1 != null) {
                    function1.invoke(java.lang.Boolean.TRUE);
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            if (commonResponse != null && commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse2 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                if (commonResponse2 != null && (loginEntity = (com.mihoyo.platform.account.sdk.entity.LoginEntity) commonResponse2.getData()) != null) {
                    com.mihoyo.platform.account.sdk.login.ReactivateManager.INSTANCE.afterReactivate(this.$act, this.$reactivateInfo, loginEntity, this.$callback);
                }
                kotlin.jvm.functions.Function1<java.lang.Boolean, Ky.N0> function12 = this.$closeAction;
                if (function12 != null) {
                    function12.invoke(java.lang.Boolean.TRUE);
                    return;
                }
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
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportReactivateFinishFailed();
            kotlin.jvm.functions.Function1<java.lang.Boolean, Ky.N0> function13 = this.$closeAction;
            if (function13 != null) {
                function13.invoke(java.lang.Boolean.FALSE);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.ReactivateManager$reactivateAccount$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06332 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILoginCallback $callback;
        final /* synthetic */ kotlin.jvm.functions.Function1<java.lang.Boolean, Ky.N0> $closeAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C06332(com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, kotlin.jvm.functions.Function1<? super java.lang.Boolean, Ky.N0> function1) {
            super(1);
            this.$callback = iLoginCallback;
            this.$closeAction = function1;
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
            loginManager.loginRequestErrorReport(loginBaseUrl$passport_sdk_release, "account/ma-cn-passport/app/reactivateAccount", message);
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = this.$callback;
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportReactivateFinishFailed();
            kotlin.jvm.functions.Function1<java.lang.Boolean, Ky.N0> function1 = this.$closeAction;
            if (function1 != null) {
                function1.invoke(java.lang.Boolean.FALSE);
            }
        }
    }

    private ReactivateManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void afterReactivate(android.app.Activity activity, com.mihoyo.platform.account.sdk.bean.ReactivateInfo reactivateInfo, com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity2 = reactivateInfo.getLoginEntity();
        com.mihoyo.platform.account.sdk.bean.Account account = loginEntity2 != null ? loginEntity2.toAccount() : null;
        if (account != null) {
            account.setLoginType(reactivateInfo.getLoginType());
        }
        if (account != null) {
            account.setAccountType(reactivateInfo.getAccountType());
        }
        if (account != null) {
            account.setNickName(reactivateInfo.getNickName());
        }
        if (account != null) {
            com.mihoyo.platform.account.sdk.bean.Account.update$default(account, loginEntity.getNeedRealPerson(), loginEntity.getLoginTicket(), loginEntity.getTokenEntity(), null, 8, null);
        }
        com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity = loginEntity.getRealNameInfoEntity();
        if (realNameInfoEntity == null || !realNameInfoEntity.getRequired()) {
            com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.checkSwitchAccountMys$passport_sdk_release(account, new com.mihoyo.platform.account.sdk.login.ReactivateManager.AnonymousClass2(account, iLoginCallback), new com.mihoyo.platform.account.sdk.login.ReactivateManager.AnonymousClass3(iLoginCallback));
            return;
        }
        com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.setCurrentAccount$passport_sdk_release(account, false);
        if (com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.isLoginRealNameEnable$passport_sdk_release()) {
            com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.loginRealName(activity, null, loginEntity.getRealNameInfoEntity().getActionType(), loginEntity.getRealNameInfoEntity().getActionTicket(), iLoginCallback, new com.mihoyo.platform.account.sdk.login.ReactivateManager.AnonymousClass1(iLoginCallback));
        } else {
            java.lang.String actionType = loginEntity.getRealNameInfoEntity().getActionType();
            int i = kotlin.jvm.internal.K.g(actionType, com.mihoyo.platform.account.sdk.constant.PorteConst.ADD_REALNAME_ACTION) ? com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_REALNAME_ERROR : kotlin.jvm.internal.K.g(actionType, com.mihoyo.platform.account.sdk.constant.PorteConst.UPDATE_REALNAME_ACTION) ? com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_REBIND_REALNAME_ERROR : com.mihoyo.platform.account.sdk.constant.ErrorCode.UKNOWN_ERROR;
            if (iLoginCallback != null) {
                java.lang.String actionTicket = loginEntity.getRealNameInfoEntity().getActionTicket();
                if (actionTicket == null) {
                    actionTicket = "";
                }
                iLoginCallback.onFailed(i, actionTicket);
            }
        }
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(rs.C1539a.h, "after_reactivate", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, "need realname"), Ky.r0.a("action_type", loginEntity.getRealNameInfoEntity().getActionType())}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void afterReactivateAndRisk(android.app.Activity activity, int i, int i2, java.lang.String str, com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        com.mihoyo.platform.account.sdk.bean.Account account = loginEntity.toAccount();
        account.setLoginType(i);
        account.setAccountType(i2);
        account.setNickName(str);
        com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity = loginEntity.getRealNameInfoEntity();
        if (realNameInfoEntity == null || !realNameInfoEntity.getRequired()) {
            com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.checkSwitchAccountMys$passport_sdk_release(account, new com.mihoyo.platform.account.sdk.login.ReactivateManager.C06302(account, iLoginCallback), new com.mihoyo.platform.account.sdk.login.ReactivateManager.C06313(iLoginCallback));
            return;
        }
        com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.setCurrentAccount$passport_sdk_release(account, false);
        if (com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.isLoginRealNameEnable$passport_sdk_release()) {
            com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.loginRealName(activity, null, loginEntity.getRealNameInfoEntity().getActionType(), loginEntity.getRealNameInfoEntity().getActionTicket(), iLoginCallback, new com.mihoyo.platform.account.sdk.login.ReactivateManager.C06291(iLoginCallback));
        } else {
            java.lang.String actionType = loginEntity.getRealNameInfoEntity().getActionType();
            int i3 = kotlin.jvm.internal.K.g(actionType, com.mihoyo.platform.account.sdk.constant.PorteConst.ADD_REALNAME_ACTION) ? com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_REALNAME_ERROR : kotlin.jvm.internal.K.g(actionType, com.mihoyo.platform.account.sdk.constant.PorteConst.UPDATE_REALNAME_ACTION) ? com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_REBIND_REALNAME_ERROR : com.mihoyo.platform.account.sdk.constant.ErrorCode.UKNOWN_ERROR;
            if (iLoginCallback != null) {
                java.lang.String actionTicket = loginEntity.getRealNameInfoEntity().getActionTicket();
                if (actionTicket == null) {
                    actionTicket = "";
                }
                iLoginCallback.onFailed(i3, actionTicket);
            }
        }
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(rs.C1539a.h, "after_reactivate_and_risk", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, "need realname"), Ky.r0.a("action_type", loginEntity.getRealNameInfoEntity().getActionType())}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reactivateAccount(android.app.Activity activity, com.mihoyo.platform.account.sdk.bean.ReactivateInfo reactivateInfo, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, kotlin.jvm.functions.Function1<? super java.lang.Boolean, Ky.N0> function1) {
        com.mihoyo.platform.account.sdk.entity.ReactivateInfoEntity reactivateInfoEntity;
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null) {
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportReactivateStart();
        com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService = (com.mihoyo.platform.account.sdk.login.LoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.LoginApiService.class, porteInfo.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (loginApiService == null) {
            return;
        }
        com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity = reactivateInfo.getLoginEntity();
        java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("action_ticket", (loginEntity == null || (reactivateInfoEntity = loginEntity.getReactivateInfoEntity()) == null) ? null : reactivateInfoEntity.getTicket())});
        com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
        com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.LoginApiService.DefaultImpls.reactivateAccount$default(loginApiService, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.LOGIN.getValue(), new com.mihoyo.platform.account.sdk.login.ReactivateManager.C06321(activity, reactivateInfo, function1, iLoginCallback), new com.mihoyo.platform.account.sdk.login.ReactivateManager.C06332(iLoginCallback, function1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportReactivateCancel(int i) {
        if (i == com.mihoyo.platform.account.sdk.constant.LoginType.SMS_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.CLICK_REACTIVATE_CANCEL.getStage());
        } else if (i == com.mihoyo.platform.account.sdk.constant.LoginType.PWD_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportPwdLogin(com.mihoyo.platform.account.sdk.constant.PwdLoginStage.CLICK_REACTIVATE_CANCEL.getStage());
        } else if (i == com.mihoyo.platform.account.sdk.constant.LoginType.ONEKEY_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.reportOneKeyLogin$default(com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE, com.mihoyo.platform.account.sdk.constant.OneKeyLoginStage.CLICK_REACTIVATE_CANCEL.getStage(), null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportReactivateConfirm(int i) {
        if (i == com.mihoyo.platform.account.sdk.constant.LoginType.SMS_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.CLICK_REACTIVATE_CONFIRM.getStage());
        } else if (i == com.mihoyo.platform.account.sdk.constant.LoginType.PWD_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportPwdLogin(com.mihoyo.platform.account.sdk.constant.PwdLoginStage.CLICK_REACTIVATE_CONFIRM.getStage());
        } else if (i == com.mihoyo.platform.account.sdk.constant.LoginType.ONEKEY_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.reportOneKeyLogin$default(com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE, com.mihoyo.platform.account.sdk.constant.OneKeyLoginStage.CLICK_REACTIVATE_CONFIRM.getStage(), null, null, 6, null);
        }
    }

    private final void reportReactivateOpenView(int i) {
        if (i == com.mihoyo.platform.account.sdk.constant.LoginType.SMS_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.OPEN_REACTIVATE_VIEW.getStage());
        } else if (i == com.mihoyo.platform.account.sdk.constant.LoginType.PWD_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportPwdLogin(com.mihoyo.platform.account.sdk.constant.PwdLoginStage.OPEN_REACTIVATE_VIEW.getStage());
        } else if (i == com.mihoyo.platform.account.sdk.constant.LoginType.ONEKEY_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.reportOneKeyLogin$default(com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE, com.mihoyo.platform.account.sdk.constant.OneKeyLoginStage.OPEN_REACTIVATE_VIEW.getStage(), null, null, 6, null);
        }
    }

    public final void showReactivateDialog(@D60.l final android.app.Activity activity, @D60.l com.mihoyo.platform.account.sdk.constant.LoginType loginType, @D60.l final com.mihoyo.platform.account.sdk.bean.ReactivateInfo reactivateInfo, @D60.m final com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(loginType, "loginType");
        kotlin.jvm.internal.K.p(reactivateInfo, "reactivateInfo");
        reportReactivateOpenView(reactivateInfo.getLoginType());
        lz.r<android.app.Activity, com.mihoyo.platform.account.sdk.constant.LoginType, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.mihoyo.platform.account.sdk.ui.IPorteReactivateEventListener, Ky.N0> reactivateViewHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getReactivateViewHandler$passport_sdk_release();
        if (reactivateViewHandler$passport_sdk_release != null) {
            reactivateViewHandler$passport_sdk_release.invoke(activity, loginType, com.mihoyo.platform.account.sdk.constant.Tips.DELETING_DIALOG_TITLE, com.mihoyo.platform.account.sdk.constant.Tips.DELETING_DIALOG_MESSAGE, "取消", com.mihoyo.platform.account.sdk.constant.Tips.REACTIVE, new com.mihoyo.platform.account.sdk.ui.IPorteReactivateEventListener() { // from class: com.mihoyo.platform.account.sdk.login.ReactivateManager$showReactivateDialog$1$1
                @Override // com.mihoyo.platform.account.sdk.ui.IPorteReactivateEventListener
                public void onCancel() {
                    com.mihoyo.platform.account.sdk.login.ReactivateManager.INSTANCE.reportReactivateCancel(reactivateInfo.getLoginType());
                    com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback2 = iLoginCallback;
                    if (iLoginCallback2 != null) {
                        iLoginCallback2.onCancel(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CANCEL_REACTIVATE);
                    }
                }

                @Override // com.mihoyo.platform.account.sdk.ui.IPorteReactivateEventListener
                public void onConfirm(@D60.m kotlin.jvm.functions.Function1<? super java.lang.Boolean, Ky.N0> function1) {
                    com.mihoyo.platform.account.sdk.login.ReactivateManager reactivateManager = com.mihoyo.platform.account.sdk.login.ReactivateManager.INSTANCE;
                    reactivateManager.reportReactivateConfirm(reactivateInfo.getLoginType());
                    reactivateManager.reactivateAccount(activity, reactivateInfo, iLoginCallback, function1);
                }
            });
        }
    }
}
