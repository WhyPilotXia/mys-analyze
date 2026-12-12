package com.mihoyo.platform.account.sdk.login.realname;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RebindRealNameWebHelper {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.realname.RebindRealNameWebHelper INSTANCE = new com.mihoyo.platform.account.sdk.login.realname.RebindRealNameWebHelper();

    private RebindRealNameWebHelper() {
    }

    private final java.lang.String getUrl(java.lang.String str) {
        if (str == null || str.length() == 0) {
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
            sb.append("#/rebind/realname");
            return sb.toString();
        }
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo2 = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        sb2.append(porteInfo2.getWebPlatBaseUrl$passport_sdk_release());
        sb2.append("?action_type=update_realname&action_ticket=");
        sb2.append(str);
        sb2.append("&client_type=");
        sb2.append(porteInfo2.getClientType());
        sb2.append("&game_biz=");
        sb2.append(porteInfo2.getGameBiz());
        sb2.append("&app_id=");
        sb2.append(porteInfo2.getAppId());
        sb2.append("&app_version=");
        sb2.append(porteInfo2.getAppVersion());
        sb2.append("#/rebind/realname");
        return sb2.toString();
    }

    public static /* synthetic */ void openWeb$default(com.mihoyo.platform.account.sdk.login.realname.RebindRealNameWebHelper rebindRealNameWebHelper, android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        rebindRealNameWebHelper.openWeb(activity, iCommonCallback, str);
    }

    public final void openWeb(@D60.l android.app.Activity activity, @D60.m final com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback, @D60.m java.lang.String str) {
        kotlin.jvm.internal.K.p(activity, "activity");
        lz.o<android.content.Context, java.lang.String, java.lang.Boolean, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener, Ky.N0> webHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getWebHandler$passport_sdk_release();
        if (webHandler$passport_sdk_release == null) {
            return;
        }
        com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_RESULT_CALLBACK_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.webview.js.WebNotifyBridge(new com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback() { // from class: com.mihoyo.platform.account.sdk.login.realname.RebindRealNameWebHelper$openWeb$notifyCallback$1
            /* JADX WARN: Removed duplicated region for block: B:31:0x007e  */
            @Override // com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onNotify(@D60.l com.mihoyo.platform.account.sdk.webview.js.WebNotifyData webNotifyData) {
                com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity;
                com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity2;
                kotlin.jvm.internal.K.p(webNotifyData, "data");
                if (kotlin.jvm.internal.K.g(webNotifyData.getType(), "realName")) {
                    com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper porteWebViewHelper = com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE;
                    porteWebViewHelper.unRegisterJSBridge$passport_sdk_release();
                    if (webNotifyData.getCode() != 0) {
                        com.mihoyo.platform.account.sdk.callback.ILoginFlowErrorListener loginFlowErrorListener = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.getLoginFlowErrorListener();
                        if (loginFlowErrorListener != null) {
                            int code = webNotifyData.getCode();
                            java.lang.String message = webNotifyData.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            loginFlowErrorListener.onRealNameVerifyError(code, message);
                            return;
                        }
                        return;
                    }
                    com.mihoyo.platform.account.sdk.login.realname.RealNameTracking.INSTANCE.rebindRealNameSucceed();
                    com.mihoyo.platform.account.sdk.login.realname.RealNameEntity realNameEntity = (com.mihoyo.platform.account.sdk.login.realname.RealNameEntity) com.mihoyo.platform.utilities.JsonHelper.INSTANCE.fromJSON(webNotifyData.getResponseData(), com.mihoyo.platform.account.sdk.login.realname.RealNameEntity.class);
                    com.mihoyo.platform.account.sdk.PorteAccountManager porteAccountManager = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE;
                    com.mihoyo.platform.account.sdk.bean.Account currentAccount = porteAccountManager.getCurrentAccount();
                    if (currentAccount != null) {
                        if (kotlin.jvm.internal.K.g(currentAccount.getMid(), (realNameEntity == null || (userInfoEntity2 = realNameEntity.getUserInfoEntity()) == null) ? null : userInfoEntity2.getMid())) {
                            currentAccount.update(realNameEntity != null ? realNameEntity.getNeedRealPerson() : null, realNameEntity != null ? realNameEntity.getLoginTicket() : null, realNameEntity != null ? realNameEntity.getTokenEntity() : null, realNameEntity != null ? realNameEntity.getUserInfoEntity() : null);
                            porteAccountManager.saveAccount$passport_sdk_release(currentAccount);
                            com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback2 = iCommonCallback;
                            if (iCommonCallback2 != null) {
                                iCommonCallback2.onSuccess();
                            }
                        } else {
                            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("realname", "rebind_real_name", -1, "response data error", Ny.o0.M(new Ky.V[]{Ky.r0.a("current_account", currentAccount != null ? currentAccount.getMid() : null), Ky.r0.a("response_account", (realNameEntity == null || (userInfoEntity = realNameEntity.getUserInfoEntity()) == null) ? null : userInfoEntity.getMid())}));
                        }
                    }
                    com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.webCallClose$passport_sdk_release$default(porteWebViewHelper, false, 1, null);
                }
            }
        }));
        com.mihoyo.platform.account.sdk.webview.js.VerifyCallbackBridge.Companion.registerCallback(new com.mihoyo.platform.account.sdk.webview.js.VerifyCallbackBridge.IWebVerifyCallback() { // from class: com.mihoyo.platform.account.sdk.login.realname.RebindRealNameWebHelper.openWeb.1
            @Override // com.mihoyo.platform.account.sdk.webview.js.VerifyCallbackBridge.IWebVerifyCallback
            public void onFailed(int i, @D60.l java.lang.String str2) {
                kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                com.mihoyo.platform.account.sdk.callback.ILoginFlowErrorListener loginFlowErrorListener = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.getLoginFlowErrorListener();
                if (loginFlowErrorListener != null) {
                    loginFlowErrorListener.onRealNameVerifyError(i, str2);
                }
                com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("realname", "rebind_real_name", -1, "ticket verify error", Ny.o0.M(new Ky.V[]{Ky.r0.a(Mt.a.e, java.lang.Integer.valueOf(i))}));
                com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback2 = iCommonCallback;
                if (iCommonCallback2 != null) {
                    iCommonCallback2.onFailed(i, str2);
                }
            }

            @Override // com.mihoyo.platform.account.sdk.webview.js.VerifyCallbackBridge.IWebVerifyCallback
            public void onSuccess() {
            }
        });
        webHandler$passport_sdk_release.invoke(activity, getUrl(str), java.lang.Boolean.FALSE, new com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener() { // from class: com.mihoyo.platform.account.sdk.login.realname.RebindRealNameWebHelper.openWeb.2
            {
                super(false, 1, null);
            }

            @Override // com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
            public void onCloseButtonClick() {
                super.onCloseButtonClick();
                com.mihoyo.platform.account.sdk.login.realname.RealNameTracking.INSTANCE.rebindRealNameFailed();
                com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback2 = iCommonCallback;
                if (iCommonCallback2 != null) {
                    iCommonCallback2.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.USER_CLOSE_WEB_ERROR, "");
                }
            }
        });
    }
}
