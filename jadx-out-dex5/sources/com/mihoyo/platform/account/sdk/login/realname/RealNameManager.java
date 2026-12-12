package com.mihoyo.platform.account.sdk.login.realname;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RealNameManager {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.realname.RealNameManager INSTANCE = new com.mihoyo.platform.account.sdk.login.realname.RealNameManager();

    /* renamed from: com.mihoyo.platform.account.sdk.login.realname.RealNameManager$realName$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<org.json.JSONObject, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ICommonCallback $callback;
        final /* synthetic */ java.lang.String $identity;
        final /* synthetic */ java.lang.String $name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(java.lang.String str, java.lang.String str2, com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback) {
            super(1);
            this.$name = str;
            this.$identity = str2;
            this.$callback = iCommonCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((org.json.JSONObject) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l org.json.JSONObject jSONObject) {
            kotlin.jvm.internal.K.p(jSONObject, "data");
            java.lang.String strOptString = jSONObject.optString("action_ticket");
            com.mihoyo.platform.account.sdk.login.realname.RealNameManager realNameManager = com.mihoyo.platform.account.sdk.login.realname.RealNameManager.INSTANCE;
            kotlin.jvm.internal.K.o(strOptString, "ticket");
            realNameManager.requestAddRealName(strOptString, this.$name, this.$identity, this.$callback);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.realname.RealNameManager$realName$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ICommonCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback) {
            super(2);
            this.$callback = iCommonCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
            invoke(((java.lang.Number) obj).intValue(), (java.lang.String) obj2);
            return Ky.N0.a;
        }

        public final void invoke(int i, @D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
            com.mihoyo.platform.account.sdk.login.realname.RealNameTracking.INSTANCE.realNameFailed();
            com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback = this.$callback;
            if (iCommonCallback != null) {
                iCommonCallback.onFailed(i, str);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.realname.RealNameManager$requestAddRealName$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06441 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.realname.RealNameEntity>, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ICommonCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06441(com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback) {
            super(1);
            this.$callback = iCommonCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.realname.RealNameEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.realname.RealNameEntity> commonResponse) {
            com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity;
            com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity2;
            kotlin.jvm.internal.K.p(commonResponse, "it");
            if (!commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.login.realname.RealNameTracking.INSTANCE.realNameFailed();
                com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback = this.$callback;
                if (iCommonCallback != null) {
                    java.lang.Integer retCode = commonResponse.getRetCode();
                    int iIntValue = retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR;
                    java.lang.String message = commonResponse.getMessage();
                    if (message == null) {
                        message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                    }
                    iCommonCallback.onFailed(iIntValue, message);
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.PorteAccountManager porteAccountManager = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE;
            com.mihoyo.platform.account.sdk.bean.Account currentAccount = porteAccountManager.getCurrentAccount();
            java.lang.String mid = null;
            mid = null;
            if (currentAccount != null) {
                java.lang.String mid2 = currentAccount.getMid();
                com.mihoyo.platform.account.sdk.login.realname.RealNameEntity data = commonResponse.getData();
                if (kotlin.jvm.internal.K.g(mid2, (data == null || (userInfoEntity2 = data.getUserInfoEntity()) == null) ? null : userInfoEntity2.getMid())) {
                    com.mihoyo.platform.account.sdk.login.realname.RealNameEntity data2 = commonResponse.getData();
                    java.lang.Boolean needRealPerson = data2 != null ? data2.getNeedRealPerson() : null;
                    com.mihoyo.platform.account.sdk.login.realname.RealNameEntity data3 = commonResponse.getData();
                    com.mihoyo.platform.account.sdk.entity.TokenEntity tokenEntity = data3 != null ? data3.getTokenEntity() : null;
                    com.mihoyo.platform.account.sdk.login.realname.RealNameEntity data4 = commonResponse.getData();
                    java.lang.String loginTicket = data4 != null ? data4.getLoginTicket() : null;
                    com.mihoyo.platform.account.sdk.login.realname.RealNameEntity data5 = commonResponse.getData();
                    currentAccount.update(needRealPerson, loginTicket, tokenEntity, data5 != null ? data5.getUserInfoEntity() : null);
                    porteAccountManager.saveAccount$passport_sdk_release(currentAccount);
                    com.mihoyo.platform.account.sdk.login.realname.RealNameTracking.INSTANCE.realNameSucceed();
                    com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback2 = this.$callback;
                    if (iCommonCallback2 != null) {
                        iCommonCallback2.onSuccess();
                        return;
                    }
                    return;
                }
            }
            com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback3 = this.$callback;
            if (iCommonCallback3 != null) {
                iCommonCallback3.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_PARAM_PARSE_ERROR, "");
            }
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils porteLogUtils = com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE;
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("internal error in add_real_name, mid:[");
            sb.append(currentAccount != null ? currentAccount.getMid() : null);
            sb.append("]-[");
            com.mihoyo.platform.account.sdk.login.realname.RealNameEntity data6 = commonResponse.getData();
            if (data6 != null && (userInfoEntity = data6.getUserInfoEntity()) != null) {
                mid = userInfoEntity.getMid();
            }
            sb.append(mid);
            sb.append(']');
            porteLogUtils.reportWarning(sb.toString());
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.realname.RealNameManager$requestAddRealName$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06452 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ICommonCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06452(com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback) {
            super(1);
            this.$callback = iCommonCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarmLocalNetworkError("addRealName", th.getMessage());
            com.mihoyo.platform.account.sdk.login.realname.RealNameTracking.INSTANCE.realNameFailed();
            com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback = this.$callback;
            if (iCommonCallback != null) {
                iCommonCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
            com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
            java.lang.String loginBaseUrl$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release();
            java.lang.String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            loginManager.loginRequestErrorReport(loginBaseUrl$passport_sdk_release, "account/ma-cn-passport/passport/addRealname", message);
        }
    }

    private RealNameManager() {
    }

    public static /* synthetic */ void realName$default(com.mihoyo.platform.account.sdk.login.realname.RealNameManager realNameManager, java.lang.String str, java.lang.String str2, com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback, java.lang.String str3, int i, java.lang.Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        realNameManager.realName(str, str2, iCommonCallback, str3);
    }

    public static /* synthetic */ void rebindRealName$default(com.mihoyo.platform.account.sdk.login.realname.RealNameManager realNameManager, android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        realNameManager.rebindRealName(activity, iCommonCallback, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestAddRealName(java.lang.String str, java.lang.String str2, java.lang.String str3, com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback) {
        com.mihoyo.platform.account.sdk.login.realname.RealNameApiService realNameApiService = (com.mihoyo.platform.account.sdk.login.realname.RealNameApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.realname.RealNameApiService.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (realNameApiService == null) {
            return;
        }
        com.mihoyo.platform.account.sdk.utils.RSAUtils rSAUtils = com.mihoyo.platform.account.sdk.utils.RSAUtils.INSTANCE;
        java.lang.String strEncryptByPublicKey = rSAUtils.encryptByPublicKey(str2);
        java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("action_ticket", str), Ky.r0.a("identity_card", rSAUtils.encryptByPublicKey(str3)), Ky.r0.a("realname", strEncryptByPublicKey)});
        com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
        com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.realname.RealNameApiService.DefaultImpls.addRealName$default(realNameApiService, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue(), new com.mihoyo.platform.account.sdk.login.realname.RealNameManager.C06441(iCommonCallback), new com.mihoyo.platform.account.sdk.login.realname.RealNameManager.C06452(iCommonCallback));
    }

    public final void bindRealName(@D60.l android.app.Activity activity, @D60.m com.mihoyo.platform.account.sdk.callback.ICheckRealNameCallback iCheckRealNameCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        if (iCheckRealNameCallback != null) {
            iCheckRealNameCallback.onStart();
        }
        com.mihoyo.platform.account.sdk.login.realname.RealNameTracking.INSTANCE.realNameStart();
        com.mihoyo.platform.account.sdk.login.realname.FirstBindRealNameWebHelper.INSTANCE.startRealName(activity, iCheckRealNameCallback);
    }

    public final void realName(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.m com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback, @D60.m java.lang.String str3) {
        kotlin.jvm.internal.K.p(str, "name");
        kotlin.jvm.internal.K.p(str2, y40.C1889e.s);
        com.mihoyo.platform.account.sdk.login.realname.RealNameTracking.INSTANCE.realNameStart();
        if (str3 == null || str3.length() == 0) {
            com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.actionTicket(com.mihoyo.platform.account.sdk.constant.PorteConst.ADD_REALNAME_ACTION, null, new com.mihoyo.platform.account.sdk.login.realname.RealNameManager.AnonymousClass1(str, str2, iCommonCallback), new com.mihoyo.platform.account.sdk.login.realname.RealNameManager.AnonymousClass2(iCommonCallback));
        } else {
            requestAddRealName(str3, str, str2, iCommonCallback);
        }
    }

    public final void rebindRealName(@D60.l android.app.Activity activity, @D60.m com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback, @D60.m java.lang.String str) {
        kotlin.jvm.internal.K.p(activity, "activity");
        com.mihoyo.platform.account.sdk.login.realname.RealNameTracking.INSTANCE.rebindRealNameStart();
        com.mihoyo.platform.account.sdk.login.realname.RebindRealNameWebHelper.INSTANCE.openWeb(activity, iCommonCallback, str);
    }
}
