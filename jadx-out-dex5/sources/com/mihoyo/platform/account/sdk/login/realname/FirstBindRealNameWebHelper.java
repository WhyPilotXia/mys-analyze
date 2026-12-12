package com.mihoyo.platform.account.sdk.login.realname;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class FirstBindRealNameWebHelper {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.realname.FirstBindRealNameWebHelper INSTANCE = new com.mihoyo.platform.account.sdk.login.realname.FirstBindRealNameWebHelper();

    /* renamed from: com.mihoyo.platform.account.sdk.login.realname.FirstBindRealNameWebHelper$startRealName$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06431 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<org.json.JSONObject, Ky.N0> {
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ICheckRealNameCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06431(android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.ICheckRealNameCallback iCheckRealNameCallback) {
            super(1);
            this.$activity = activity;
            this.$callback = iCheckRealNameCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) throws org.json.JSONException {
            invoke((org.json.JSONObject) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l org.json.JSONObject jSONObject) throws org.json.JSONException {
            kotlin.jvm.internal.K.p(jSONObject, "data");
            java.lang.String strOptString = jSONObject.optString("action_ticket");
            org.json.JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("verify_info");
            java.lang.String strOptString2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("status") : null;
            com.mihoyo.platform.account.sdk.network.INetworkProgressListener listener$passport_sdk_release = com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.getListener$passport_sdk_release();
            if (listener$passport_sdk_release != null) {
                listener$passport_sdk_release.onNetworkStop();
            }
            com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper porteWebViewHelper = com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE;
            java.lang.String strGenerateRandomSequence$passport_sdk_release = porteWebViewHelper.generateRandomSequence$passport_sdk_release(8);
            java.util.List<java.lang.String> cookieList$passport_sdk_release = porteWebViewHelper.getCookieList$passport_sdk_release(strGenerateRandomSequence$passport_sdk_release, com.mihoyo.platform.account.sdk.constant.PorteConst.ADD_REALNAME_ACTION, strOptString, strOptString2);
            com.mihoyo.platform.account.sdk.login.realname.FirstBindRealNameWebHelper firstBindRealNameWebHelper = com.mihoyo.platform.account.sdk.login.realname.FirstBindRealNameWebHelper.INSTANCE;
            java.lang.String url = firstBindRealNameWebHelper.getUrl(strGenerateRandomSequence$passport_sdk_release);
            porteWebViewHelper.syncCookies$passport_sdk_release(url, cookieList$passport_sdk_release, false);
            firstBindRealNameWebHelper.openWeb(this.$activity, url, this.$callback);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.realname.FirstBindRealNameWebHelper$startRealName$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ICheckRealNameCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(com.mihoyo.platform.account.sdk.callback.ICheckRealNameCallback iCheckRealNameCallback) {
            super(2);
            this.$callback = iCheckRealNameCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
            invoke(((java.lang.Number) obj).intValue(), (java.lang.String) obj2);
            return Ky.N0.a;
        }

        public final void invoke(int i, @D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
            com.mihoyo.platform.account.sdk.login.realname.RealNameTracking.INSTANCE.realNameFailed();
            com.mihoyo.platform.account.sdk.network.INetworkProgressListener listener$passport_sdk_release = com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.getListener$passport_sdk_release();
            if (listener$passport_sdk_release != null) {
                listener$passport_sdk_release.onNetworkStop();
            }
            com.mihoyo.platform.account.sdk.callback.ICheckRealNameCallback iCheckRealNameCallback = this.$callback;
            if (iCheckRealNameCallback != null) {
                iCheckRealNameCallback.onFailed(i, str);
            }
        }
    }

    private FirstBindRealNameWebHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.String getUrl(java.lang.String str) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        sb.append(porteInfo.getWebPlatBaseUrl$passport_sdk_release());
        sb.append("?client_type=");
        sb.append(porteInfo.getClientType());
        sb.append("&game_biz=");
        sb.append(porteInfo.getGameBiz());
        sb.append("&app_id=");
        sb.append(porteInfo.getAppId());
        sb.append("&app_version=");
        sb.append(porteInfo.getAppVersion());
        sb.append("&succ_back_type=resultCallback%3AbindRealname&fail_back_type=resultCallback%3AbindRealname#/realname/bind?tid=");
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openWeb(android.app.Activity activity, java.lang.String str, final com.mihoyo.platform.account.sdk.callback.ICheckRealNameCallback iCheckRealNameCallback) {
        lz.o<android.content.Context, java.lang.String, java.lang.Boolean, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener, Ky.N0> webHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getWebHandler$passport_sdk_release();
        if (webHandler$passport_sdk_release == null) {
            return;
        }
        com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_RESULT_CALLBACK_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.webview.js.WebNotifyBridge(new com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback() { // from class: com.mihoyo.platform.account.sdk.login.realname.FirstBindRealNameWebHelper$openWeb$notifyCallback$1
            /* JADX WARN: Removed duplicated region for block: B:32:0x00a2  */
            @Override // com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onNotify(@D60.l com.mihoyo.platform.account.sdk.webview.js.WebNotifyData webNotifyData) {
                com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity;
                com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity2;
                kotlin.jvm.internal.K.p(webNotifyData, "data");
                if (kotlin.jvm.internal.K.g(webNotifyData.getType(), "bindRealname")) {
                    com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper porteWebViewHelper = com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE;
                    porteWebViewHelper.unRegisterJSBridge$passport_sdk_release();
                    if (webNotifyData.getCode() == 0) {
                        com.mihoyo.platform.account.sdk.login.realname.RealNameEntity realNameEntity = (com.mihoyo.platform.account.sdk.login.realname.RealNameEntity) com.mihoyo.platform.utilities.JsonHelper.INSTANCE.fromJSON(webNotifyData.getResponseData(), com.mihoyo.platform.account.sdk.login.realname.RealNameEntity.class);
                        com.mihoyo.platform.account.sdk.PorteAccountManager porteAccountManager = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE;
                        com.mihoyo.platform.account.sdk.bean.Account currentAccount = porteAccountManager.getCurrentAccount();
                        if (currentAccount != null) {
                            if (kotlin.jvm.internal.K.g(currentAccount.getMid(), (realNameEntity == null || (userInfoEntity2 = realNameEntity.getUserInfoEntity()) == null) ? null : userInfoEntity2.getMid())) {
                                currentAccount.update(realNameEntity != null ? realNameEntity.getNeedRealPerson() : null, realNameEntity != null ? realNameEntity.getLoginTicket() : null, realNameEntity != null ? realNameEntity.getTokenEntity() : null, realNameEntity != null ? realNameEntity.getUserInfoEntity() : null);
                                porteAccountManager.saveAccount$passport_sdk_release(currentAccount);
                                com.mihoyo.platform.account.sdk.login.realname.RealNameTracking.INSTANCE.realNameSucceed();
                                com.mihoyo.platform.account.sdk.callback.ICheckRealNameCallback iCheckRealNameCallback2 = iCheckRealNameCallback;
                                if (iCheckRealNameCallback2 != null) {
                                    iCheckRealNameCallback2.onSuccess();
                                }
                                com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("bind", "bind_web", Ny.o0.M(new Ky.V[]{Ky.r0.a("bind_type", "bind_realname"), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, Mt.f.b)}));
                            } else {
                                com.mihoyo.platform.account.sdk.callback.ICheckRealNameCallback iCheckRealNameCallback3 = iCheckRealNameCallback;
                                if (iCheckRealNameCallback3 != null) {
                                    iCheckRealNameCallback3.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_PARAM_PARSE_ERROR, "");
                                }
                                com.mihoyo.platform.account.sdk.utils.PorteLogUtils porteLogUtils = com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE;
                                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                                sb.append("internal error in add_real_name, mid:[");
                                sb.append(currentAccount != null ? currentAccount.getMid() : null);
                                sb.append("]-[");
                                sb.append((realNameEntity == null || (userInfoEntity = realNameEntity.getUserInfoEntity()) == null) ? null : userInfoEntity.getMid());
                                sb.append(']');
                                porteLogUtils.reportWarning(sb.toString());
                            }
                        }
                    } else {
                        com.mihoyo.platform.account.sdk.login.realname.RealNameTracking.INSTANCE.realNameFailed();
                        com.mihoyo.platform.account.sdk.callback.ICheckRealNameCallback iCheckRealNameCallback4 = iCheckRealNameCallback;
                        if (iCheckRealNameCallback4 != null) {
                            int code = webNotifyData.getCode();
                            java.lang.String message = webNotifyData.getMessage();
                            iCheckRealNameCallback4.onFailed(code, message != null ? message : "");
                        }
                        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("bind", "bind_web", Ny.o0.M(new Ky.V[]{Ky.r0.a("bind_type", "bind_realname"), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, "failed, code:" + webNotifyData.getCode() + " msg:" + webNotifyData.getMessage())}));
                    }
                    com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.webCallClose$passport_sdk_release$default(porteWebViewHelper, false, 1, null);
                }
            }
        }));
        webHandler$passport_sdk_release.invoke(activity, str, java.lang.Boolean.FALSE, new com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener() { // from class: com.mihoyo.platform.account.sdk.login.realname.FirstBindRealNameWebHelper.openWeb.1
            {
                super(false, 1, null);
            }

            @Override // com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
            public void onCloseButtonClick() {
                super.onCloseButtonClick();
                com.mihoyo.platform.account.sdk.login.realname.RealNameTracking.INSTANCE.realNameFailed();
                com.mihoyo.platform.account.sdk.callback.ICheckRealNameCallback iCheckRealNameCallback2 = iCheckRealNameCallback;
                if (iCheckRealNameCallback2 != null) {
                    iCheckRealNameCallback2.onCancel();
                }
                com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("bind", "bind_web", Ny.o0.M(new Ky.V[]{Ky.r0.a("bind_type", "bind_realname"), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, Mt.f.d)}));
            }
        });
    }

    public final void startRealName(@D60.l android.app.Activity activity, @D60.m com.mihoyo.platform.account.sdk.callback.ICheckRealNameCallback iCheckRealNameCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        com.mihoyo.platform.account.sdk.network.INetworkProgressListener listener$passport_sdk_release = com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.getListener$passport_sdk_release();
        if (listener$passport_sdk_release != null) {
            listener$passport_sdk_release.onNetworkStart(com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue());
        }
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.actionTicket(com.mihoyo.platform.account.sdk.constant.PorteConst.ADD_REALNAME_ACTION, null, new com.mihoyo.platform.account.sdk.login.realname.FirstBindRealNameWebHelper.C06431(activity, iCheckRealNameCallback), new com.mihoyo.platform.account.sdk.login.realname.FirstBindRealNameWebHelper.AnonymousClass2(iCheckRealNameCallback));
    }
}
