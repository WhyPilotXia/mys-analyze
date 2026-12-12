package com.mihoyo.platform.account.sdk.risk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RiskManager {
    private static final int ERR_CODE_PARAM = -1;
    private static final int ERR_CODE_VERIFY_FAILED = -2;

    @D60.l
    public static final com.mihoyo.platform.account.sdk.risk.RiskManager INSTANCE = new com.mihoyo.platform.account.sdk.risk.RiskManager();
    private static boolean isInit;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.mihoyo.platform.account.sdk.PorteEnv.values().length];
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.PRODUCT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.PRE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.UE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.DEV.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.SANDBOX.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.PTS.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.risk.RiskManager$checkRiskVerified$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback iCheckRiskVerifiedCallback) {
            super(1);
            this.$callback = iCheckRiskVerifiedCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity> commonResponse) {
            kotlin.jvm.internal.K.p(commonResponse, "it");
            if (commonResponse.isSuccess$passport_sdk_release()) {
                if (commonResponse.getData() != null) {
                    this.$callback.onSuccess(commonResponse.getData());
                    com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.reportVerifySucceed();
                    return;
                } else {
                    com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("checkRiskVerified response data null!");
                    this.$callback.onFailed(com.mihoyo.platform.account.sdk.risk.RiskError.RISK_CHECK_VERIFIED_NET_ERROR.getType(), "");
                    com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.reportVerifyFailed();
                    return;
                }
            }
            com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback iCheckRiskVerifiedCallback = this.$callback;
            java.lang.Integer retCode = commonResponse.getRetCode();
            int iIntValue = retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.risk.RiskError.RISK_RESPONSE_RET_ERROR.getType();
            java.lang.String message = commonResponse.getMessage();
            if (message == null) {
                message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
            }
            iCheckRiskVerifiedCallback.onFailed(iIntValue, message);
            com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.reportVerifyFailed();
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.risk.RiskManager$checkRiskVerified$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback iCheckRiskVerifiedCallback) {
            super(1);
            this.$callback = iCheckRiskVerifiedCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarmLocalNetworkError("checkRiskVerified", th.getMessage());
            this.$callback.onFailed(com.mihoyo.platform.account.sdk.risk.RiskError.RISK_CHECK_VERIFIED_NET_ERROR.getType(), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.reportVerifyFailed();
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.risk.RiskManager$checkSmartCaptcha$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06531 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.risk.ICheckSmartCaptchaCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06531(com.mihoyo.platform.account.sdk.risk.ICheckSmartCaptchaCallback iCheckSmartCaptchaCallback) {
            super(1);
            this.$callback = iCheckSmartCaptchaCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object> commonResponse) {
            kotlin.jvm.internal.K.p(commonResponse, "it");
            if (commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.risk.ICheckSmartCaptchaCallback iCheckSmartCaptchaCallback = this.$callback;
                if (iCheckSmartCaptchaCallback != null) {
                    iCheckSmartCaptchaCallback.onSuccess();
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.risk.ICheckSmartCaptchaCallback iCheckSmartCaptchaCallback2 = this.$callback;
            if (iCheckSmartCaptchaCallback2 != null) {
                java.lang.Integer retCode = commonResponse.getRetCode();
                int iIntValue = retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.risk.RiskError.VERIFY_GEETEST_RESULT_ERROR.getType();
                java.lang.String message = commonResponse.getMessage();
                if (message == null) {
                    message = "";
                }
                iCheckSmartCaptchaCallback2.onFailed(iIntValue, message);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.risk.RiskManager$checkSmartCaptcha$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06542 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.risk.ICheckSmartCaptchaCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06542(com.mihoyo.platform.account.sdk.risk.ICheckSmartCaptchaCallback iCheckSmartCaptchaCallback) {
            super(1);
            this.$callback = iCheckSmartCaptchaCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarmLocalNetworkError("checkSmartCaptcha", th.getMessage());
            com.mihoyo.platform.account.sdk.risk.ICheckSmartCaptchaCallback iCheckSmartCaptchaCallback = this.$callback;
            if (iCheckSmartCaptchaCallback != null) {
                int type = com.mihoyo.platform.account.sdk.risk.RiskError.VERIFY_GEETEST_RESULT_ERROR.getType();
                java.lang.String message = th.getMessage();
                if (message == null) {
                    message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                }
                iCheckSmartCaptchaCallback.onFailed(type, message);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.risk.RiskManager$createBySmartCaptchaTicket$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06551 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity>, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.risk.ICreateBySmartCaptchaTicketCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06551(com.mihoyo.platform.account.sdk.risk.ICreateBySmartCaptchaTicketCallback iCreateBySmartCaptchaTicketCallback) {
            super(1);
            this.$callback = iCreateBySmartCaptchaTicketCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity> commonResponse) {
            kotlin.jvm.internal.K.p(commonResponse, "it");
            if (!commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.risk.ICreateBySmartCaptchaTicketCallback iCreateBySmartCaptchaTicketCallback = this.$callback;
                if (iCreateBySmartCaptchaTicketCallback != null) {
                    java.lang.Integer retCode = commonResponse.getRetCode();
                    int iIntValue = retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.risk.RiskError.REQUEST_GEETEST_PARAM_ERROR.getType();
                    java.lang.String message = commonResponse.getMessage();
                    iCreateBySmartCaptchaTicketCallback.onFailed(iIntValue, message != null ? message : "");
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity data = commonResponse.getData();
            if (data == null) {
                com.mihoyo.platform.account.sdk.risk.ICreateBySmartCaptchaTicketCallback iCreateBySmartCaptchaTicketCallback2 = this.$callback;
                if (iCreateBySmartCaptchaTicketCallback2 != null) {
                    iCreateBySmartCaptchaTicketCallback2.onFailed(com.mihoyo.platform.account.sdk.risk.RiskError.REQUEST_GEETEST_PARAM_ERROR.getType(), "");
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.risk.ICreateBySmartCaptchaTicketCallback iCreateBySmartCaptchaTicketCallback3 = this.$callback;
            if (iCreateBySmartCaptchaTicketCallback3 != null) {
                iCreateBySmartCaptchaTicketCallback3.onSuccess(data);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.risk.RiskManager$createBySmartCaptchaTicket$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06562 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.risk.ICreateBySmartCaptchaTicketCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06562(com.mihoyo.platform.account.sdk.risk.ICreateBySmartCaptchaTicketCallback iCreateBySmartCaptchaTicketCallback) {
            super(1);
            this.$callback = iCreateBySmartCaptchaTicketCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarmLocalNetworkError("createBySmartCaptchaTicket", th.getMessage());
            com.mihoyo.platform.account.sdk.risk.ICreateBySmartCaptchaTicketCallback iCreateBySmartCaptchaTicketCallback = this.$callback;
            if (iCreateBySmartCaptchaTicketCallback != null) {
                int type = com.mihoyo.platform.account.sdk.risk.RiskError.REQUEST_GEETEST_PARAM_ERROR.getType();
                java.lang.String message = th.getMessage();
                if (message == null) {
                    message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                }
                iCreateBySmartCaptchaTicketCallback.onFailed(type, message);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.risk.RiskManager$dealRiskUserSelect$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06571 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>, Ky.N0> {
        final /* synthetic */ java.lang.String $actionTicket;
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback $callback;
        final /* synthetic */ com.mihoyo.platform.account.sdk.risk.RiskActionsParam $selectRiskActionsParam;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06571(android.app.Activity activity, com.mihoyo.platform.account.sdk.risk.RiskActionsParam riskActionsParam, com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback iCheckRiskVerifiedCallback, java.lang.String str) {
            super(1);
            this.$activity = activity;
            this.$selectRiskActionsParam = riskActionsParam;
            this.$callback = iCheckRiskVerifiedCallback;
            this.$actionTicket = str;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object> commonResponse) {
            kotlin.jvm.internal.K.p(commonResponse, "it");
            if (!commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback iCheckRiskVerifiedCallback = this.$callback;
                java.lang.Integer retCode = commonResponse.getRetCode();
                int iIntValue = retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.risk.RiskError.VERIFY_GEETEST_RESULT_ERROR.getType();
                java.lang.String message = commonResponse.getMessage();
                if (message == null) {
                    message = "";
                }
                iCheckRiskVerifiedCallback.onFailed(iIntValue, message);
                return;
            }
            com.mihoyo.platform.account.sdk.risk.RiskManager riskManager = com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE;
            android.app.Activity activity = this.$activity;
            java.lang.String verifyTypeItem = this.$selectRiskActionsParam.getVerifyTypeItem();
            java.lang.String ticketItem = this.$selectRiskActionsParam.getTicketItem();
            final java.lang.String str = this.$actionTicket;
            final com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback iCheckRiskVerifiedCallback2 = this.$callback;
            final com.mihoyo.platform.account.sdk.risk.RiskActionsParam riskActionsParam = this.$selectRiskActionsParam;
            riskManager.startVerify(activity, verifyTypeItem, ticketItem, new com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback() { // from class: com.mihoyo.platform.account.sdk.risk.RiskManager.dealRiskUserSelect.1.1

                /* renamed from: com.mihoyo.platform.account.sdk.risk.RiskManager$dealRiskUserSelect$1$1$WhenMappings */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[com.mihoyo.platform.account.sdk.risk.RiskStage.values().length];
                        try {
                            iArr[com.mihoyo.platform.account.sdk.risk.RiskStage.GEETEST_VERIFY_START.ordinal()] = 1;
                        } catch (java.lang.NoSuchFieldError unused) {
                        }
                        try {
                            iArr[com.mihoyo.platform.account.sdk.risk.RiskStage.WEB_VERIFY_START.ordinal()] = 2;
                        } catch (java.lang.NoSuchFieldError unused2) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback
                public void onCancel(int i) {
                    iCheckRiskVerifiedCallback2.onCancel();
                    com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.reportCloseVerifyView();
                    com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("risk", "verify", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", Mt.f.d), Ky.r0.a(Mt.a.e, java.lang.Integer.valueOf(i))}));
                }

                @Override // com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback
                public void onFailed(int i, @D60.l java.lang.String str2) {
                    kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                    com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.reportVerifyFailed();
                    iCheckRiskVerifiedCallback2.onFailed(i, str2);
                    com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("risk", "verify", -2, riskActionsParam.toString(), Ny.o0.M(new Ky.V[]{Ky.r0.a("risk_type", riskActionsParam.getVerifyTypeItem()), Ky.r0.a(Mt.a.e, java.lang.Integer.valueOf(i)), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, str2)}));
                }

                @Override // com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback
                public void onStageChange(@D60.l com.mihoyo.platform.account.sdk.risk.RiskStage riskStage) {
                    kotlin.jvm.internal.K.p(riskStage, "stage");
                    int i = com.mihoyo.platform.account.sdk.risk.RiskManager.C06571.C01141.WhenMappings.$EnumSwitchMapping$0[riskStage.ordinal()];
                    if (i == 1) {
                        com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.reportOpenVerifyView();
                    } else {
                        if (i != 2) {
                            return;
                        }
                        com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.reportOpenVerifyView();
                    }
                }

                @Override // com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback
                public void onSuccess() {
                    com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.checkRiskVerified(str, iCheckRiskVerifiedCallback2);
                }
            });
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.risk.RiskManager$dealRiskUserSelect$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06582 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06582(com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback iCheckRiskVerifiedCallback) {
            super(1);
            this.$callback = iCheckRiskVerifiedCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback iCheckRiskVerifiedCallback = this.$callback;
            int type = com.mihoyo.platform.account.sdk.risk.RiskError.VERIFY_GEETEST_RESULT_ERROR.getType();
            java.lang.String message = th.getMessage();
            if (message == null) {
                message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
            }
            iCheckRiskVerifiedCallback.onFailed(type, message);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.risk.RiskManager$startBindMobile$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06611 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<org.json.JSONObject, Ky.N0> {
        final /* synthetic */ java.lang.String $actionType;
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06611(android.app.Activity activity, java.lang.String str, com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback) {
            super(1);
            this.$activity = activity;
            this.$actionType = str;
            this.$callback = iRiskVerifyCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((org.json.JSONObject) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l org.json.JSONObject jSONObject) {
            kotlin.jvm.internal.K.p(jSONObject, "data");
            java.lang.String strOptString = jSONObject.optString("action_ticket");
            org.json.JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("verify_info");
            com.mihoyo.platform.account.sdk.risk.web.RiskWebHelper.INSTANCE.processBindPhone(this.$activity, this.$actionType, strOptString, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("status") : null, this.$callback);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.risk.RiskManager$startBindMobile$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06622 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06622(com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback) {
            super(2);
            this.$callback = iRiskVerifyCallback;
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

    private RiskManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkRiskVerified(java.lang.String str, com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback iCheckRiskVerifiedCallback) {
        com.mihoyo.platform.account.sdk.risk.RiskApiService riskApiService = (com.mihoyo.platform.account.sdk.risk.RiskApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.risk.RiskApiService.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (riskApiService == null) {
            return;
        }
        java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("action_ticket", str)});
        com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
        com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.risk.RiskApiService.DefaultImpls.checkRiskVerified$default(riskApiService, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue(), new com.mihoyo.platform.account.sdk.risk.RiskManager.AnonymousClass1(iCheckRiskVerifiedCallback), new com.mihoyo.platform.account.sdk.risk.RiskManager.AnonymousClass2(iCheckRiskVerifiedCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkSmartCaptcha(java.lang.String str, java.lang.String str2, com.mihoyo.platform.account.sdk.risk.ICheckSmartCaptchaCallback iCheckSmartCaptchaCallback) {
        com.mihoyo.platform.account.sdk.risk.RiskApiService riskApiService = (com.mihoyo.platform.account.sdk.risk.RiskApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.risk.RiskApiService.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (riskApiService == null) {
            if (iCheckSmartCaptchaCallback != null) {
                iCheckSmartCaptchaCallback.onFailed(com.mihoyo.platform.account.sdk.risk.RiskError.VERIFY_GEETEST_RESULT_ERROR.getType(), "");
            }
        } else if (str2 == null || str2.length() == 0) {
            if (iCheckSmartCaptchaCallback != null) {
                iCheckSmartCaptchaCallback.onFailed(com.mihoyo.platform.account.sdk.risk.RiskError.VERIFY_GEETEST_RESULT_ERROR.getType(), "");
            }
        } else {
            java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("ticket", str), Ky.r0.a("check_data", str2)});
            com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
            com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.risk.RiskApiService.DefaultImpls.checkSmartCaptcha$default(riskApiService, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue(), new com.mihoyo.platform.account.sdk.risk.RiskManager.C06531(iCheckSmartCaptchaCallback), new com.mihoyo.platform.account.sdk.risk.RiskManager.C06542(iCheckSmartCaptchaCallback));
        }
    }

    private final void createBySmartCaptchaTicket(java.lang.String str, com.mihoyo.platform.account.sdk.risk.ICreateBySmartCaptchaTicketCallback iCreateBySmartCaptchaTicketCallback) {
        com.mihoyo.platform.account.sdk.risk.RiskApiService riskApiService = (com.mihoyo.platform.account.sdk.risk.RiskApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.risk.RiskApiService.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (riskApiService == null) {
            if (iCreateBySmartCaptchaTicketCallback != null) {
                iCreateBySmartCaptchaTicketCallback.onFailed(com.mihoyo.platform.account.sdk.risk.RiskError.REQUEST_GEETEST_PARAM_ERROR.getType(), "");
            }
        } else {
            java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("ticket", str)});
            com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
            com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.risk.RiskApiService.DefaultImpls.createBySmartCaptchaTicket$default(riskApiService, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue(), new com.mihoyo.platform.account.sdk.risk.RiskManager.C06551(iCreateBySmartCaptchaTicketCallback), new com.mihoyo.platform.account.sdk.risk.RiskManager.C06562(iCreateBySmartCaptchaTicketCallback));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dealRiskUserSelect(android.app.Activity activity, java.lang.String str, com.mihoyo.platform.account.sdk.risk.RiskActionsParam riskActionsParam, com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback iCheckRiskVerifiedCallback) {
        reportClickVerifyConfirm();
        com.mihoyo.platform.account.sdk.risk.RiskApiService riskApiService = (com.mihoyo.platform.account.sdk.risk.RiskApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.risk.RiskApiService.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (riskApiService == null) {
            iCheckRiskVerifiedCallback.onFailed(com.mihoyo.platform.account.sdk.risk.RiskError.VERIFY_GEETEST_RESULT_ERROR.getType(), "");
            return;
        }
        java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("action_ticket", riskActionsParam.getTicketItem()), Ky.r0.a("risk_ticket", str)});
        com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
        com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.risk.RiskApiService.DefaultImpls.markRiskAction$default(riskApiService, null, requestUtils.createSign(mapM), requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue(), new com.mihoyo.platform.account.sdk.risk.RiskManager.C06571(activity, riskActionsParam, iCheckRiskVerifiedCallback, str), new com.mihoyo.platform.account.sdk.risk.RiskManager.C06582(iCheckRiskVerifiedCallback));
    }

    private final void openThreeButtonRiskDialog(final android.app.Activity activity, java.lang.String str, final java.lang.String str2, final com.mihoyo.platform.account.sdk.risk.RiskActionsParam riskActionsParam, final com.mihoyo.platform.account.sdk.risk.RiskActionsParam riskActionsParam2, final com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback iCheckRiskVerifiedCallback) {
        lz.r<android.content.Context, com.mihoyo.platform.account.sdk.ui.PorteCustomDialogType, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.mihoyo.platform.account.sdk.ui.IPorteSelectDialogEventListener, Ky.N0> selectDialogHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getSelectDialogHandler$passport_sdk_release();
        if (selectDialogHandler$passport_sdk_release != null) {
            com.mihoyo.platform.account.sdk.ui.PorteCustomDialogType porteCustomDialogType = com.mihoyo.platform.account.sdk.ui.PorteCustomDialogType.RISK_DIALOG;
            java.lang.String str3 = str == null ? "" : str;
            java.lang.String riskTextItem = riskActionsParam.getRiskTextItem();
            java.lang.String str4 = riskTextItem == null ? "" : riskTextItem;
            java.lang.String riskTextItem2 = riskActionsParam2.getRiskTextItem();
            selectDialogHandler$passport_sdk_release.invoke(activity, porteCustomDialogType, com.mihoyo.platform.account.sdk.constant.Tips.RISK_DIALOG_TITLE, str3, str4, riskTextItem2 == null ? "" : riskTextItem2, new com.mihoyo.platform.account.sdk.ui.IPorteSelectDialogEventListener() { // from class: com.mihoyo.platform.account.sdk.risk.RiskManager$openThreeButtonRiskDialog$1$1
                @Override // com.mihoyo.platform.account.sdk.ui.IPorteSelectDialogEventListener
                public void onCancelButtonClick() {
                    com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.reportClickVerifyCancel();
                    iCheckRiskVerifiedCallback.onCancel();
                    com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("risk", "verify", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", Mt.f.d)}));
                }

                @Override // com.mihoyo.platform.account.sdk.ui.IPorteSelectDialogEventListener
                public void onFirstButtonClick() {
                    com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.dealRiskUserSelect(activity, str2, riskActionsParam, iCheckRiskVerifiedCallback);
                }

                @Override // com.mihoyo.platform.account.sdk.ui.IPorteSelectDialogEventListener
                public void onSecondButtonClick() {
                    com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.dealRiskUserSelect(activity, str2, riskActionsParam2, iCheckRiskVerifiedCallback);
                }
            });
        }
    }

    private final void openTwoButtonRiskDialog(final android.app.Activity activity, java.lang.String str, final java.lang.String str2, final com.mihoyo.platform.account.sdk.risk.RiskActionsParam riskActionsParam, final com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback iCheckRiskVerifiedCallback) {
        lz.r<android.content.Context, com.mihoyo.platform.account.sdk.ui.PorteCustomDialogType, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener, Ky.N0> confirmDialogHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getConfirmDialogHandler$passport_sdk_release();
        if (confirmDialogHandler$passport_sdk_release != null) {
            com.mihoyo.platform.account.sdk.ui.PorteCustomDialogType porteCustomDialogType = com.mihoyo.platform.account.sdk.ui.PorteCustomDialogType.RISK_DIALOG;
            java.lang.String str3 = str == null ? "" : str;
            java.lang.String riskTextItem = riskActionsParam.getRiskTextItem();
            confirmDialogHandler$passport_sdk_release.invoke(activity, porteCustomDialogType, com.mihoyo.platform.account.sdk.constant.Tips.RISK_DIALOG_TITLE, str3, "取消", riskTextItem == null ? "" : riskTextItem, new com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener() { // from class: com.mihoyo.platform.account.sdk.risk.RiskManager$openTwoButtonRiskDialog$1$1
                @Override // com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener
                public void onNegativeButtonClick() {
                    com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.reportClickVerifyCancel();
                    iCheckRiskVerifiedCallback.onCancel();
                    com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("risk", "verify", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", Mt.f.d)}));
                }

                @Override // com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener
                public void onPositiveButtonClick() {
                    com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.dealRiskUserSelect(activity, str2, riskActionsParam, iCheckRiskVerifiedCallback);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportClickVerifyCancel() {
        int iObtainLoginType = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.obtainLoginType();
        if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.PWD_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportPwdLogin(com.mihoyo.platform.account.sdk.constant.PwdLoginStage.CLICK_RISK_VERIFY_CANCEL.getStage());
            return;
        }
        if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.QR_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportQRLogin(com.mihoyo.platform.account.sdk.constant.QRLoginStage.CLICK_RISK_VERIFY_CANCEL.getStage());
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.SMS_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.CLICK_RISK_VERIFY_CANCEL.getStage());
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.ONEKEY_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.reportOneKeyLogin$default(com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE, com.mihoyo.platform.account.sdk.constant.OneKeyLoginStage.CLICK_RISK_VERIFY_CANCEL.getStage(), null, null, 6, null);
        }
    }

    private final void reportClickVerifyConfirm() {
        int iObtainLoginType = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.obtainLoginType();
        if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.PWD_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportPwdLogin(com.mihoyo.platform.account.sdk.constant.PwdLoginStage.CLICK_RISK_VERIFY_CONFIRM.getStage());
            return;
        }
        if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.QR_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportQRLogin(com.mihoyo.platform.account.sdk.constant.QRLoginStage.CLICK_RISK_VERIFY_CONFIRM.getStage());
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.SMS_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.CLICK_RISK_VERIFY_CONFIRM.getStage());
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.ONEKEY_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.reportOneKeyLogin$default(com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE, com.mihoyo.platform.account.sdk.constant.OneKeyLoginStage.CLICK_RISK_VERIFY_CONFIRM.getStage(), null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportCloseVerifyView() {
        int iObtainLoginType = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.obtainLoginType();
        if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.PWD_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportPwdLogin(com.mihoyo.platform.account.sdk.constant.PwdLoginStage.CLOSE_RISK_VERIFY_VIEW.getStage());
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.QR_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportQRLogin(com.mihoyo.platform.account.sdk.constant.QRLoginStage.CLOSE_RISK_VERIFY_VIEW.getStage());
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.SMS_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.CLOSE_RISK_VERIFY_VIEW.getStage());
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.ONEKEY_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.reportOneKeyLogin$default(com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE, com.mihoyo.platform.account.sdk.constant.OneKeyLoginStage.CLOSE_RISK_VERIFY_VIEW.getStage(), null, null, 6, null);
        }
        com.mihoyo.platform.account.sdk.ui.IPorteRiskEventListener riskEventListener$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getRiskEventListener$passport_sdk_release();
        if (riskEventListener$passport_sdk_release != null) {
            riskEventListener$passport_sdk_release.closeView();
        }
    }

    private final void reportOpenVerifyDialog() {
        int iObtainLoginType = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.obtainLoginType();
        if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.PWD_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportPwdLogin(com.mihoyo.platform.account.sdk.constant.PwdLoginStage.OPEN_RISK_VERIFY_DIALOG.getStage());
            return;
        }
        if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.QR_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportQRLogin(com.mihoyo.platform.account.sdk.constant.QRLoginStage.OPEN_RISK_VERIFY_DIALOG.getStage());
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.SMS_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.OPEN_RISK_VERIFY_DIALOG.getStage());
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.ONEKEY_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.reportOneKeyLogin$default(com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE, com.mihoyo.platform.account.sdk.constant.OneKeyLoginStage.OPEN_RISK_VERIFY_DIALOG.getStage(), null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportOpenVerifyView() {
        int iObtainLoginType = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.obtainLoginType();
        if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.PWD_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportPwdLogin(com.mihoyo.platform.account.sdk.constant.PwdLoginStage.OPEN_RISK_VERIFY_VIEW.getStage());
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.QR_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportQRLogin(com.mihoyo.platform.account.sdk.constant.QRLoginStage.OPEN_RISK_VERIFY_VIEW.getStage());
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.SMS_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.OPEN_RISK_VERIFY_VIEW.getStage());
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.ONEKEY_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.reportOneKeyLogin$default(com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE, com.mihoyo.platform.account.sdk.constant.OneKeyLoginStage.OPEN_RISK_VERIFY_VIEW.getStage(), null, null, 6, null);
        }
        com.mihoyo.platform.account.sdk.ui.IPorteRiskEventListener riskEventListener$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getRiskEventListener$passport_sdk_release();
        if (riskEventListener$passport_sdk_release != null) {
            riskEventListener$passport_sdk_release.openView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportVerifyFailed() {
        int iObtainLoginType = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.obtainLoginType();
        if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.PWD_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportPwdLogin(com.mihoyo.platform.account.sdk.constant.PwdLoginStage.RISK_VERIFY_FAILED.getStage());
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.QR_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportQRLogin(com.mihoyo.platform.account.sdk.constant.QRLoginStage.RISK_VERIFY_FAILED.getStage());
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.SMS_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.RISK_VERIFY_FAILED.getStage());
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.ONEKEY_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.reportOneKeyLogin$default(com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE, com.mihoyo.platform.account.sdk.constant.OneKeyLoginStage.RISK_VERIFY_FAILED.getStage(), null, null, 6, null);
        }
        com.mihoyo.platform.account.sdk.ui.IPorteRiskEventListener riskEventListener$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getRiskEventListener$passport_sdk_release();
        if (riskEventListener$passport_sdk_release != null) {
            riskEventListener$passport_sdk_release.onFailed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportVerifySucceed() {
        int iObtainLoginType = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.obtainLoginType();
        if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.PWD_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportPwdLogin(com.mihoyo.platform.account.sdk.constant.PwdLoginStage.RISK_VERIFY_SUCCEED.getStage());
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.QR_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportQRLogin(com.mihoyo.platform.account.sdk.constant.QRLoginStage.RISK_VERIFY_SUCCEED.getStage());
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.SMS_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.RISK_VERIFY_SUCCEED.getStage());
        } else if (iObtainLoginType == com.mihoyo.platform.account.sdk.constant.LoginType.ONEKEY_LOGIN.getType()) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.reportOneKeyLogin$default(com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE, com.mihoyo.platform.account.sdk.constant.OneKeyLoginStage.RISK_VERIFY_SUCCEED.getStage(), null, null, 6, null);
        }
        com.mihoyo.platform.account.sdk.ui.IPorteRiskEventListener riskEventListener$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getRiskEventListener$passport_sdk_release();
        if (riskEventListener$passport_sdk_release != null) {
            riskEventListener$passport_sdk_release.onSuccess();
        }
    }

    private final void startAuthEntication(java.lang.String str, android.app.Activity activity, com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback) {
        com.mihoyo.platform.account.sdk.risk.web.RiskWebHelper.INSTANCE.openAuthWeb(activity, str, "verify_for_component", iRiskVerifyCallback);
    }

    private final void startGeeTestVerify(final java.lang.String str, final android.app.Activity activity, final com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback) {
        iRiskVerifyCallback.onStageChange(com.mihoyo.platform.account.sdk.risk.RiskStage.REQUEST);
        createBySmartCaptchaTicket(str, new com.mihoyo.platform.account.sdk.risk.ICreateBySmartCaptchaTicketCallback() { // from class: com.mihoyo.platform.account.sdk.risk.RiskManager.startGeeTestVerify.1
            @Override // com.mihoyo.platform.account.sdk.risk.ICreateBySmartCaptchaTicketCallback
            public void onFailed(int i, @D60.l java.lang.String str2) {
                kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                iRiskVerifyCallback.onStageChange(com.mihoyo.platform.account.sdk.risk.RiskStage.COMPLETE);
                iRiskVerifyCallback.onFailed(i, str2);
                com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportRiskVerify(com.mihoyo.platform.account.sdk.constant.RiskReportStage.FAILED.getStage());
            }

            @Override // com.mihoyo.platform.account.sdk.risk.ICreateBySmartCaptchaTicketCallback
            public void onSuccess(@D60.l com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity geeVerifyEntity) {
                kotlin.jvm.internal.K.p(geeVerifyEntity, "entity");
                iRiskVerifyCallback.onStageChange(com.mihoyo.platform.account.sdk.risk.RiskStage.GEETEST_VERIFY_START);
                com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportRiskVerify(com.mihoyo.platform.account.sdk.constant.RiskReportStage.OPEN_VIEW.getStage());
                com.mihoyo.platform.account.sdk.jiyan.JiyanUtils jiyanUtils = com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.INSTANCE;
                android.app.Activity activity2 = activity;
                final com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback2 = iRiskVerifyCallback;
                final java.lang.String str2 = str;
                jiyanUtils.riskGeeTest(activity2, geeVerifyEntity, new com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeVerifyCallback() { // from class: com.mihoyo.platform.account.sdk.risk.RiskManager$startGeeTestVerify$1$onSuccess$1
                    @Override // com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeVerifyCallback
                    public void onCancel() {
                        iRiskVerifyCallback2.onCancel(com.mihoyo.platform.account.sdk.risk.RiskError.GEETEST_CANCEL.getType());
                        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportRiskVerify(com.mihoyo.platform.account.sdk.constant.RiskReportStage.CLOSE_VIEW.getStage());
                        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("risk", "gee_verify", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, Mt.f.d)}));
                    }

                    @Override // com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeVerifyCallback
                    public void onFailed(int i, @D60.l java.lang.String str3) {
                        kotlin.jvm.internal.K.p(str3, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                        iRiskVerifyCallback2.onStageChange(com.mihoyo.platform.account.sdk.risk.RiskStage.COMPLETE);
                        iRiskVerifyCallback2.onFailed(com.mihoyo.platform.account.sdk.risk.RiskError.GEETEST_ERROR.getType(), str3);
                        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportRiskVerify(com.mihoyo.platform.account.sdk.constant.RiskReportStage.FAILED.getStage());
                        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("risk", "gee_verify", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, "failed, code:" + i + " msg:" + str3)}));
                    }

                    @Override // com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeVerifyCallback
                    public void onSuccess(@D60.m java.lang.String str3) {
                        iRiskVerifyCallback2.onStageChange(com.mihoyo.platform.account.sdk.risk.RiskStage.REQUEST);
                        com.mihoyo.platform.account.sdk.risk.RiskManager riskManager = com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE;
                        java.lang.String str4 = str2;
                        final com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback3 = iRiskVerifyCallback2;
                        riskManager.checkSmartCaptcha(str4, str3, new com.mihoyo.platform.account.sdk.risk.ICheckSmartCaptchaCallback() { // from class: com.mihoyo.platform.account.sdk.risk.RiskManager$startGeeTestVerify$1$onSuccess$1$onSuccess$1
                            @Override // com.mihoyo.platform.account.sdk.risk.ICheckSmartCaptchaCallback
                            public void onFailed(int i, @D60.l java.lang.String str5) {
                                kotlin.jvm.internal.K.p(str5, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                                iRiskVerifyCallback3.onStageChange(com.mihoyo.platform.account.sdk.risk.RiskStage.COMPLETE);
                                iRiskVerifyCallback3.onFailed(i, str5);
                                com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportRiskVerify(com.mihoyo.platform.account.sdk.constant.RiskReportStage.FAILED.getStage());
                            }

                            @Override // com.mihoyo.platform.account.sdk.risk.ICheckSmartCaptchaCallback
                            public void onSuccess() {
                                iRiskVerifyCallback3.onStageChange(com.mihoyo.platform.account.sdk.risk.RiskStage.COMPLETE);
                                iRiskVerifyCallback3.onSuccess();
                                com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportRiskVerify(com.mihoyo.platform.account.sdk.constant.RiskReportStage.SUCCEED.getStage());
                            }
                        });
                        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("risk", "gee_verify", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, Mt.f.b)}));
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startVerify$lambda$0(java.lang.String str, java.lang.String str2, android.app.Activity activity, com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback) {
        kotlin.jvm.internal.K.p(str, "$verifyType");
        kotlin.jvm.internal.K.p(str2, "$ticket");
        kotlin.jvm.internal.K.p(activity, "$activity");
        kotlin.jvm.internal.K.p(iRiskVerifyCallback, "$callback");
        if (kotlin.jvm.internal.K.g(str, com.mihoyo.platform.account.sdk.risk.VerifyType.GEETEST.getType())) {
            INSTANCE.startGeeTestVerify(str2, activity, iRiskVerifyCallback);
            return;
        }
        if (kotlin.jvm.internal.K.g(str, com.mihoyo.platform.account.sdk.risk.VerifyType.AUTH_ENTICATION.getType())) {
            INSTANCE.startAuthEntication(str2, activity, iRiskVerifyCallback);
        } else if (kotlin.jvm.internal.K.g(str, com.mihoyo.platform.account.sdk.risk.VerifyType.BIND_PHONE.getType())) {
            com.mihoyo.platform.account.sdk.risk.RiskVerifyer.INSTANCE.startBindPhone(activity, "bind_mobile_for_component", iRiskVerifyCallback, str2, "StatusNew");
        } else {
            iRiskVerifyCallback.onStageChange(com.mihoyo.platform.account.sdk.risk.RiskStage.COMPLETE);
            iRiskVerifyCallback.onFailed(com.mihoyo.platform.account.sdk.risk.RiskError.INVOKE_PARAM_INVALIED.getType(), "");
        }
    }

    @D60.l
    public final java.lang.String getDeviceFp() {
        return com.mihoyo.platform.sdk.devicefp.cn.DeviceUniqueIdentifierCN.INSTANCE.obtain();
    }

    public final void loginRiskVerify(@D60.l android.app.Activity activity, @D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.l com.mihoyo.platform.account.sdk.risk.ICheckRiskVerifiedCallback iCheckRiskVerifiedCallback) {
        java.lang.String verifyStr;
        java.util.List<com.mihoyo.platform.account.sdk.risk.RiskActionsParam> listH;
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(iCheckRiskVerifiedCallback, Mt.a.b);
        com.mihoyo.platform.utilities.JsonHelper jsonHelper = com.mihoyo.platform.utilities.JsonHelper.INSTANCE;
        com.mihoyo.platform.account.sdk.risk.RiskVerifyInfo riskVerifyInfo = (com.mihoyo.platform.account.sdk.risk.RiskVerifyInfo) jsonHelper.fromJSON(str2, com.mihoyo.platform.account.sdk.risk.RiskVerifyInfo.class);
        if (riskVerifyInfo == null || (verifyStr = riskVerifyInfo.getVerifyStr()) == null) {
            verifyStr = "";
        }
        com.mihoyo.platform.account.sdk.risk.RiskVerifyParam riskVerifyParam = (com.mihoyo.platform.account.sdk.risk.RiskVerifyParam) jsonHelper.fromJSON(verifyStr, com.mihoyo.platform.account.sdk.risk.RiskVerifyParam.class);
        if (riskVerifyParam == null || (listH = riskVerifyParam.getRiskActions()) == null) {
            listH = Ny.H.H();
        }
        if (riskVerifyInfo == null || riskVerifyParam == null) {
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("risk", (16 & 2) != 0 ? null : "verify", -1, str2 == null ? "" : str2, (16 & 16) != 0 ? null : null);
            iCheckRiskVerifiedCallback.onFailed(com.mihoyo.platform.account.sdk.risk.RiskError.RISK_CHECK_VERIFIED_PARAM_ERROR.getType(), str != null ? str : "");
            reportVerifyFailed();
            return;
        }
        reportOpenVerifyDialog();
        if (listH.isEmpty()) {
            openTwoButtonRiskDialog(activity, str, riskVerifyInfo.getActionTicket(), new com.mihoyo.platform.account.sdk.risk.RiskActionsParam(riskVerifyParam.getVerifyType(), riskVerifyParam.getTicket(), ""), iCheckRiskVerifiedCallback);
        } else if (listH.size() == 1) {
            openTwoButtonRiskDialog(activity, str, riskVerifyInfo.getActionTicket(), listH.get(0), iCheckRiskVerifiedCallback);
        } else {
            openThreeButtonRiskDialog(activity, str, riskVerifyInfo.getActionTicket(), listH.get(0), listH.get(1), iCheckRiskVerifiedCallback);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    public final void setup(@D60.l android.content.Context context, boolean z) throws Ky.J {
        com.mihoyo.platform.sdk.devicefp.Env env;
        kotlin.jvm.internal.K.p(context, "context");
        if (z) {
            com.mihoyo.platform.sdk.devicefp.cn.DeviceUniqueIdentifierCN deviceUniqueIdentifierCN = com.mihoyo.platform.sdk.devicefp.cn.DeviceUniqueIdentifierCN.INSTANCE;
            deviceUniqueIdentifierCN.init(context);
            deviceUniqueIdentifierCN.setLogger(new com.mihoyo.platform.sdk.devicefp.IDeviceFingerLogger() { // from class: com.mihoyo.platform.account.sdk.risk.RiskManager.setup.1
                @Override // com.mihoyo.platform.sdk.devicefp.IDeviceFingerLogger
                public void log(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3) {
                    kotlin.jvm.internal.K.p(str, "event");
                    kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT);
                    kotlin.jvm.internal.K.p(str3, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                    com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("devicefp", str, Ny.o0.M(new Ky.V[]{Ky.r0.a(Mt.a.e, str2), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, str3)}));
                }
            });
            com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
            switch (com.mihoyo.platform.account.sdk.risk.RiskManager.WhenMappings.$EnumSwitchMapping$0[porteInfo.getEnv().ordinal()]) {
                case 1:
                    env = com.mihoyo.platform.sdk.devicefp.Env.RELEASE;
                    break;
                case 2:
                    env = com.mihoyo.platform.sdk.devicefp.Env.PRE;
                    break;
                case 3:
                    env = com.mihoyo.platform.sdk.devicefp.Env.DEV;
                    break;
                case 4:
                    env = com.mihoyo.platform.sdk.devicefp.Env.DEV;
                    break;
                case 5:
                    env = com.mihoyo.platform.sdk.devicefp.Env.DEV;
                    break;
                case 6:
                    env = com.mihoyo.platform.sdk.devicefp.Env.PTS;
                    break;
                default:
                    throw new Ky.J();
            }
            deviceUniqueIdentifierCN.generateWithConfig(new com.mihoyo.platform.sdk.devicefp.ConfigBuilder(porteInfo.getGameBiz()).platform(porteInfo.getClientType()).deviceId(porteInfo.getDeviceID()).sourceDeviceId(porteInfo.getSourceDeviceID()).sdkVersion("2.44.0").env(env).build());
        }
        com.mihoyo.platform.sdk.devicefp.cn.DeviceUniqueIdentifierCN.INSTANCE.registerFingerprintChangeListener(new com.mihoyo.platform.sdk.devicefp.IFingerprintChangedListener() { // from class: com.mihoyo.platform.account.sdk.risk.RiskManager.setup.2
            @Override // com.mihoyo.platform.sdk.devicefp.IFingerprintChangedListener
            public void onDeviceFingerprintChange(@D60.l java.lang.String str) {
                kotlin.jvm.internal.K.p(str, "deviceFingerprint");
                com.mihoyo.platform.h5log.sdk.H5LogFactory.getInstance(com.mihoyo.platform.account.sdk.constant.PorteConst.H5LOG_ALIAS).setDeviceFp(str);
            }
        });
        isInit = true;
    }

    public final void startBindMobile(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.l com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback, @D60.m java.lang.String str2, @D60.m java.lang.String str3) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "actionType");
        kotlin.jvm.internal.K.p(iRiskVerifyCallback, Mt.a.b);
        if (str2 == null || str2.length() == 0 || str3 == null || str3.length() == 0) {
            com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.actionTicket(str, null, new com.mihoyo.platform.account.sdk.risk.RiskManager.C06611(activity, str, iRiskVerifyCallback), new com.mihoyo.platform.account.sdk.risk.RiskManager.C06622(iRiskVerifyCallback));
        } else {
            com.mihoyo.platform.account.sdk.risk.web.RiskWebHelper.INSTANCE.processBindPhone(activity, str, str2, str3, iRiskVerifyCallback);
        }
    }

    public final void startVerify(@D60.l final android.app.Activity activity, @D60.l final java.lang.String str, @D60.l final java.lang.String str2, @D60.l final com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "verifyType");
        kotlin.jvm.internal.K.p(str2, "ticket");
        kotlin.jvm.internal.K.p(iRiskVerifyCallback, Mt.a.b);
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("risk", "verify", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", "call"), Ky.r0.a("verify_type", str), Ky.r0.a("ticket", str2)}));
        if (isInit) {
            new android.os.Handler(android.os.Looper.getMainLooper()).post(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.sdk.risk.a
                @Override // java.lang.Runnable
                public final void run() {
                    com.mihoyo.platform.account.sdk.risk.RiskManager.startVerify$lambda$0(str, str2, activity, iRiskVerifyCallback);
                }
            });
        } else {
            iRiskVerifyCallback.onStageChange(com.mihoyo.platform.account.sdk.risk.RiskStage.COMPLETE);
            iRiskVerifyCallback.onFailed(com.mihoyo.platform.account.sdk.risk.RiskError.UNINIT.getType(), "");
        }
    }
}
