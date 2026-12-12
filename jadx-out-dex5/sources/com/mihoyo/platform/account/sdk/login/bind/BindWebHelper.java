package com.mihoyo.platform.account.sdk.login.bind;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class BindWebHelper {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.bind.BindWebHelper INSTANCE = new com.mihoyo.platform.account.sdk.login.bind.BindWebHelper();

    private BindWebHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bindEmailResult(com.mihoyo.platform.account.sdk.webview.js.WebNotifyData webNotifyData, com.mihoyo.platform.account.sdk.callback.IBindCallback iBindCallback) {
        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper porteWebViewHelper = com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE;
        porteWebViewHelper.unRegisterJSBridge$passport_sdk_release();
        if (webNotifyData.getCode() == 0) {
            iBindCallback.onSuccess();
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("bind", "bind_web", Ny.o0.M(new Ky.V[]{Ky.r0.a("bind_type", com.mihoyo.platform.account.sdk.constant.PorteConst.BIND_EMAIL), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, Mt.f.b)}));
        } else {
            int code = webNotifyData.getCode();
            java.lang.String message = webNotifyData.getMessage();
            if (message == null) {
                message = "";
            }
            iBindCallback.onFailed(code, message);
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("bind", "bind_web", Ny.o0.M(new Ky.V[]{Ky.r0.a("bind_type", com.mihoyo.platform.account.sdk.constant.PorteConst.BIND_EMAIL), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, "failed, code:" + webNotifyData.getCode() + " msg:" + webNotifyData.getMessage())}));
        }
        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.webCallClose$passport_sdk_release$default(porteWebViewHelper, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bindMobileResult(com.mihoyo.platform.account.sdk.webview.js.WebNotifyData webNotifyData, com.mihoyo.platform.account.sdk.callback.IBindCallback iBindCallback) {
        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper porteWebViewHelper = com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE;
        porteWebViewHelper.unRegisterJSBridge$passport_sdk_release();
        if (webNotifyData.getCode() == 0) {
            iBindCallback.onSuccess();
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("bind", "bind_web", Ny.o0.M(new Ky.V[]{Ky.r0.a("bind_type", com.mihoyo.platform.account.sdk.constant.PorteConst.BIND_MOBILE), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, Mt.f.b)}));
        } else {
            int code = webNotifyData.getCode();
            java.lang.String message = webNotifyData.getMessage();
            if (message == null) {
                message = "";
            }
            iBindCallback.onFailed(code, message);
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("bind", "bind_web", Ny.o0.M(new Ky.V[]{Ky.r0.a("bind_type", com.mihoyo.platform.account.sdk.constant.PorteConst.BIND_MOBILE), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, "failed, code:" + webNotifyData.getCode() + " msg:" + webNotifyData.getMessage())}));
        }
        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.webCallClose$passport_sdk_release$default(porteWebViewHelper, false, 1, null);
    }

    private final java.lang.String getBindEmailUrl(java.lang.String str) {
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
        sb.append("&lc_close=1&succ_back_type=resultCallback%3AbindEmail&fail_back_type=resultCallback%3AbindEmail#/email/bind?tid=");
        sb.append(str);
        return sb.toString();
    }

    private final java.lang.String getBindPhoneCoverPageUrl() {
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
        sb.append("&lc_close=1&succ_back_type=resultCallback%3AbindMobile&fail_back_type=resultCallback%3AbindMobile#/mobile/tip");
        return sb.toString();
    }

    private final java.lang.String getBindPhoneUrl(java.lang.String str) {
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
        sb.append("&lc_close=1&succ_back_type=resultCallback%3AbindMobile&fail_back_type=resultCallback%3AbindMobile#/bind/mobile?tid=");
        sb.append(str);
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.mihoyo.platform.account.sdk.login.bind.BindWebHelper$openCoverPageWeb$eventCallback$1] */
    private final void openCoverPageWeb(android.app.Activity activity, java.lang.String str, final com.mihoyo.platform.account.sdk.callback.IBindCoverPageCallback iBindCoverPageCallback) {
        lz.o<android.content.Context, java.lang.String, java.lang.Boolean, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener, Ky.N0> webHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getWebHandler$passport_sdk_release();
        if (webHandler$passport_sdk_release == null) {
            return;
        }
        final ?? r1 = new com.mihoyo.platform.account.sdk.webview.js.IEventCallback() { // from class: com.mihoyo.platform.account.sdk.login.bind.BindWebHelper$openCoverPageWeb$eventCallback$1
            @Override // com.mihoyo.platform.account.sdk.webview.js.IEventCallback
            public void onEvent(@D60.l com.mihoyo.platform.account.sdk.webview.js.WebEventData webEventData) {
                kotlin.jvm.internal.K.p(webEventData, "data");
                if (kotlin.jvm.internal.K.g(webEventData.getType(), "createActionTicket")) {
                    java.lang.String responseData = webEventData.getResponseData();
                    org.json.JSONObject jSONObject = responseData != null ? new org.json.JSONObject(responseData) : null;
                    if (kotlin.jvm.internal.K.g(jSONObject != null ? jSONObject.optString("action_type") : null, com.mihoyo.platform.account.sdk.constant.PorteConst.BIND_MOBILE)) {
                        iBindCoverPageCallback.onCreateActionTicketResult(webEventData.getCode());
                    }
                }
            }
        };
        com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_RESULT_CALLBACK_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.webview.js.WebNotifyBridge(new com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback() { // from class: com.mihoyo.platform.account.sdk.login.bind.BindWebHelper$openCoverPageWeb$notifyCallback$1
            @Override // com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback
            public void onNotify(@D60.l com.mihoyo.platform.account.sdk.webview.js.WebNotifyData webNotifyData) {
                kotlin.jvm.internal.K.p(webNotifyData, "data");
                if (kotlin.jvm.internal.K.g(webNotifyData.getType(), "bindMobile")) {
                    com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper porteWebViewHelper = com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE;
                    porteWebViewHelper.unRegisterJSBridge$passport_sdk_release();
                    if (webNotifyData.getCode() == 0) {
                        iBindCoverPageCallback.onSuccess();
                        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("bind", "bind_web", Ny.o0.M(new Ky.V[]{Ky.r0.a("bind_type", com.mihoyo.platform.account.sdk.constant.PorteConst.BIND_MOBILE), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, Mt.f.b)}));
                    } else if (webNotifyData.getCode() == -100002) {
                        iBindCoverPageCallback.onSkip();
                        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("bind", "bind_web", Ny.o0.M(new Ky.V[]{Ky.r0.a("bind_type", com.mihoyo.platform.account.sdk.constant.PorteConst.BIND_MOBILE), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, "user skip")}));
                    } else {
                        com.mihoyo.platform.account.sdk.callback.IBindCoverPageCallback iBindCoverPageCallback2 = iBindCoverPageCallback;
                        int code = webNotifyData.getCode();
                        java.lang.String message = webNotifyData.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        iBindCoverPageCallback2.onFailed(code, message);
                        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("bind", "bind_web", Ny.o0.M(new Ky.V[]{Ky.r0.a("bind_type", com.mihoyo.platform.account.sdk.constant.PorteConst.BIND_MOBILE), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, "failed, code:" + webNotifyData.getCode() + " msg:" + webNotifyData.getMessage())}));
                    }
                    com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.webCallClose$passport_sdk_release$default(porteWebViewHelper, false, 1, null);
                }
            }
        }));
        webHandler$passport_sdk_release.invoke(activity, str, java.lang.Boolean.FALSE, new com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener() { // from class: com.mihoyo.platform.account.sdk.login.bind.BindWebHelper.openCoverPageWeb.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(false, 1, null);
            }

            @Override // com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
            public void onCloseButtonClick() {
                super.onCloseButtonClick();
                iBindCoverPageCallback.onCancel();
                com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("bind", "bind_web", Ny.o0.M(new Ky.V[]{Ky.r0.a("bind_type", com.mihoyo.platform.account.sdk.constant.PorteConst.BIND_MOBILE), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, Mt.f.d)}));
            }

            @Override // com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
            public void onCreate(@D60.l android.content.Context context, @D60.m com.mihoyo.platform.account.sdk.webview.IWebJSCallback iWebJSCallback) {
                kotlin.jvm.internal.K.p(context, "context");
                super.onCreate(context, iWebJSCallback);
                com.mihoyo.platform.account.sdk.webview.js.BaseBridge baseBridge = com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE.get(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_EVENT_CALLBACK_BRIDGE_NAME);
                com.mihoyo.platform.account.sdk.webview.js.EventCallbackBridge eventCallbackBridge = baseBridge instanceof com.mihoyo.platform.account.sdk.webview.js.EventCallbackBridge ? (com.mihoyo.platform.account.sdk.webview.js.EventCallbackBridge) baseBridge : null;
                if (eventCallbackBridge != null) {
                    eventCallbackBridge.setOnEventListener(r1);
                }
            }
        });
    }

    private final void openWeb(android.app.Activity activity, java.lang.String str, final com.mihoyo.platform.account.sdk.callback.IBindCallback iBindCallback) {
        lz.o<android.content.Context, java.lang.String, java.lang.Boolean, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener, Ky.N0> webHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getWebHandler$passport_sdk_release();
        if (webHandler$passport_sdk_release == null) {
            return;
        }
        com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_RESULT_CALLBACK_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.webview.js.WebNotifyBridge(new com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback() { // from class: com.mihoyo.platform.account.sdk.login.bind.BindWebHelper$openWeb$notifyCallback$1
            @Override // com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback
            public void onNotify(@D60.l com.mihoyo.platform.account.sdk.webview.js.WebNotifyData webNotifyData) {
                kotlin.jvm.internal.K.p(webNotifyData, "data");
                if (kotlin.jvm.internal.K.g(webNotifyData.getType(), "bindEmail")) {
                    com.mihoyo.platform.account.sdk.login.bind.BindWebHelper.INSTANCE.bindEmailResult(webNotifyData, iBindCallback);
                } else if (kotlin.jvm.internal.K.g(webNotifyData.getType(), "bindMobile")) {
                    com.mihoyo.platform.account.sdk.login.bind.BindWebHelper.INSTANCE.bindMobileResult(webNotifyData, iBindCallback);
                }
            }
        }));
        webHandler$passport_sdk_release.invoke(activity, str, java.lang.Boolean.FALSE, new com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener() { // from class: com.mihoyo.platform.account.sdk.login.bind.BindWebHelper.openWeb.1
            {
                super(false, 1, null);
            }

            @Override // com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
            public void onCloseButtonClick() {
                super.onCloseButtonClick();
                iBindCallback.onCancel(0);
                com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("bind", "bind_web", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, Mt.f.d)}));
            }
        });
    }

    public final void processBind(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.l com.mihoyo.platform.account.sdk.callback.IBindCallback iBindCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "actionType");
        kotlin.jvm.internal.K.p(iBindCallback, Mt.a.b);
        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper porteWebViewHelper = com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE;
        java.lang.String strGenerateRandomSequence$passport_sdk_release = porteWebViewHelper.generateRandomSequence$passport_sdk_release(8);
        java.util.List<java.lang.String> cookieList$passport_sdk_release = porteWebViewHelper.getCookieList$passport_sdk_release(strGenerateRandomSequence$passport_sdk_release, str, str2, str3);
        java.lang.String bindEmailUrl = kotlin.jvm.internal.K.g(str, com.mihoyo.platform.account.sdk.constant.PorteConst.BIND_EMAIL) ? getBindEmailUrl(strGenerateRandomSequence$passport_sdk_release) : getBindPhoneUrl(strGenerateRandomSequence$passport_sdk_release);
        porteWebViewHelper.syncCookies$passport_sdk_release(bindEmailUrl, cookieList$passport_sdk_release, false);
        openWeb(activity, bindEmailUrl, iBindCallback);
    }

    public final void processBindPhoneCoverPage(@D60.l android.app.Activity activity, @D60.l com.mihoyo.platform.account.sdk.callback.IBindCoverPageCallback iBindCoverPageCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(iBindCoverPageCallback, Mt.a.b);
        openCoverPageWeb(activity, getBindPhoneCoverPageUrl(), iBindCoverPageCallback);
    }
}
