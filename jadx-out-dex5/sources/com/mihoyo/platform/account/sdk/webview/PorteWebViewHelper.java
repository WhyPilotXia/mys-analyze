package com.mihoyo.platform.account.sdk.webview;

@kotlin.jvm.internal.r0({"SMAP\nPorteWebViewHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PorteWebViewHelper.kt\ncom/mihoyo/platform/account/sdk/webview/PorteWebViewHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,367:1\n1855#2,2:368\n1855#2,2:370\n*S KotlinDebug\n*F\n+ 1 PorteWebViewHelper.kt\ncom/mihoyo/platform/account/sdk/webview/PorteWebViewHelper\n*L\n329#1:368,2\n335#1:370,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteWebViewHelper {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper INSTANCE = new com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper();

    @D60.l
    private static final java.util.concurrent.CopyOnWriteArrayList<com.mihoyo.platform.account.sdk.webview.IWebJSCallback> closeCallbackList = new java.util.concurrent.CopyOnWriteArrayList<>();

    private PorteWebViewHelper() {
    }

    @android.annotation.SuppressLint({"SetJavaScriptEnabled"})
    private final void initWebSettings(android.webkit.WebView webView) {
        if (webView != null) {
            webView.setOverScrollMode(2);
        }
        android.webkit.WebSettings settings = webView != null ? webView.getSettings() : null;
        java.lang.String userAgentString = settings != null ? settings.getUserAgentString() : null;
        if (settings != null) {
            settings.setUserAgentString(userAgentString + " miHoYoLogin/2.44.0");
        }
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
        }
        if (settings != null) {
            settings.setUseWideViewPort(true);
        }
        if (settings != null) {
            settings.setLoadWithOverviewMode(true);
        }
        if (settings != null) {
            settings.setBlockNetworkImage(false);
        }
        if (settings != null) {
            settings.setUseWideViewPort(true);
        }
        if (settings != null) {
            settings.setLoadWithOverviewMode(true);
        }
        if (settings != null) {
            settings.setSaveFormData(true);
        }
        if (settings != null) {
            settings.setSavePassword(true);
        }
        android.webkit.CookieManager.getInstance().setAcceptCookie(true);
        if (settings != null) {
            settings.setSupportMultipleWindows(true);
        }
        if (settings != null) {
            settings.setDatabaseEnabled(true);
        }
        if (settings != null) {
            settings.setGeolocationEnabled(true);
        }
        if (settings != null) {
            settings.setAllowFileAccess(true);
        }
        if (settings != null) {
            settings.setDomStorageEnabled(true);
        }
        if (settings != null) {
            settings.setPluginState(android.webkit.WebSettings.PluginState.ON_DEMAND);
        }
        if (settings != null) {
            settings.setCacheMode(-1);
        }
        if (settings != null) {
            settings.setBuiltInZoomControls(true);
        }
        if (settings != null) {
            settings.setDisplayZoomControls(false);
        }
        if (settings != null) {
            settings.setAllowFileAccessFromFileURLs(true);
        }
        if (settings != null) {
            settings.setAllowUniversalAccessFromFileURLs(true);
        }
        if (settings != null) {
            settings.setLayoutAlgorithm(android.webkit.WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        }
        if (settings != null) {
            settings.setMediaPlaybackRequiresUserGesture(false);
        }
        if (settings != null) {
            settings.setTextZoom(100);
        }
        if (settings == null) {
            return;
        }
        settings.setMixedContentMode(0);
    }

    public static /* synthetic */ void openFindPasswordWeb$default(com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper porteWebViewHelper, android.content.Context context, com.mihoyo.platform.account.sdk.callback.ILoginFindPasswordCallback iLoginFindPasswordCallback, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            str = "";
        }
        porteWebViewHelper.openFindPasswordWeb(context, iLoginFindPasswordCallback, str);
    }

    public static /* synthetic */ void syncCookies$passport_sdk_release$default(com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper porteWebViewHelper, java.lang.String str, java.util.List list, boolean z, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        porteWebViewHelper.syncCookies$passport_sdk_release(str, list, z);
    }

    public static /* synthetic */ void webCallClose$passport_sdk_release$default(com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper porteWebViewHelper, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        porteWebViewHelper.webCallClose$passport_sdk_release(z);
    }

    @D60.l
    public final java.lang.String generateRandomSequence$passport_sdk_release(int i) {
        java.lang.String str = "";
        int i2 = 1;
        if (1 <= i) {
            while (true) {
                str = str + "0123456789abcdefghijklmnopqrstuvwxyz".charAt(sz.f.a.m(36));
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        return str;
    }

    @D60.l
    public final java.util.List<java.lang.String> getCookieList$passport_sdk_release(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(str, "tid");
        kotlin.jvm.internal.K.p(str2, "actionType");
        java.lang.String str5 = "MIHOYO_LOGIN_PLATFORM_TRANSACTION_INFO" + str;
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        jSONObject.put("type", 0);
        jSONObject.put("actionType", str2);
        jSONObject.put("actionTicket", str3);
        jSONObject.put("status", str4);
        org.json.JSONObject jSONObject2 = new org.json.JSONObject();
        jSONObject2.put("tid", str);
        jSONObject2.put("state", jSONObject);
        return Ny.G.k(str5 + '=' + jSONObject2);
    }

    @D60.l
    public final android.webkit.WebView initWebView(@D60.l android.webkit.WebView webView) {
        kotlin.jvm.internal.K.p(webView, "webView");
        initWebSettings(webView);
        com.mihoyo.platform.account.sdk.utils.PorteTools porteTools = com.mihoyo.platform.account.sdk.utils.PorteTools.INSTANCE;
        android.content.Context context = webView.getContext();
        kotlin.jvm.internal.K.o(context, "webView.context");
        webView.addJavascriptInterface(new com.mihoyo.platform.account.sdk.webview.js.PorteJsBridge(webView, porteTools.findActivity(context), false), com.mihoyo.hyperion.web2.MiHoYoWebActivity.L0);
        return webView;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper$openAccountAppealWeb$eventCallback$1] */
    public final void openAccountAppealWeb(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        lz.o<android.content.Context, java.lang.String, java.lang.Boolean, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener, Ky.N0> webHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getWebHandler$passport_sdk_release();
        if (webHandler$passport_sdk_release == null) {
            return;
        }
        final ?? r1 = new com.mihoyo.platform.account.sdk.webview.js.IEventCallback() { // from class: com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper$openAccountAppealWeb$eventCallback$1
            @Override // com.mihoyo.platform.account.sdk.webview.js.IEventCallback
            public void onEvent(@D60.l com.mihoyo.platform.account.sdk.webview.js.WebEventData webEventData) {
                com.mihoyo.platform.account.sdk.PorteAccountManager porteAccountManager;
                com.mihoyo.platform.account.sdk.bean.Account currentAccount;
                kotlin.jvm.internal.K.p(webEventData, "data");
                if (kotlin.jvm.internal.K.g(webEventData.getType(), "appeal")) {
                    try {
                        java.lang.String responseData = webEventData.getResponseData();
                        org.json.JSONObject jSONObject = responseData != null ? new org.json.JSONObject(responseData) : null;
                        java.lang.String strOptString = jSONObject != null ? jSONObject.optString("mobile") : null;
                        if (strOptString == null || strOptString.length() == 0 || (currentAccount = (porteAccountManager = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE).getCurrentAccount()) == null) {
                            return;
                        }
                        currentAccount.setMobile(strOptString);
                        porteAccountManager.saveAccount$passport_sdk_release(currentAccount);
                    } catch (java.lang.Exception e) {
                        e.printStackTrace();
                        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("AccountAppeal", "openAccountAppealWeb", Ny.o0.M(new Ky.V[]{Ky.r0.a("error", e.getMessage())}));
                    }
                }
            }
        };
        java.lang.String accountAppealUrl$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getAccountAppealUrl$passport_sdk_release();
        if (com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getCurrentAccount() != null) {
            accountAppealUrl$passport_sdk_release = accountAppealUrl$passport_sdk_release + "?use_cookie_account=1";
        }
        webHandler$passport_sdk_release.invoke(context, accountAppealUrl$passport_sdk_release, java.lang.Boolean.FALSE, new com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener() { // from class: com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.openAccountAppealWeb.1
            {
                super(false, 1, null);
            }

            @Override // com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
            public void onCreate(@D60.l android.content.Context context2, @D60.m com.mihoyo.platform.account.sdk.webview.IWebJSCallback iWebJSCallback) {
                kotlin.jvm.internal.K.p(context2, "context");
                super.onCreate(context2, iWebJSCallback);
                com.mihoyo.platform.account.sdk.webview.js.BaseBridge baseBridge = com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE.get(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_EVENT_CALLBACK_BRIDGE_NAME);
                com.mihoyo.platform.account.sdk.webview.js.EventCallbackBridge eventCallbackBridge = baseBridge instanceof com.mihoyo.platform.account.sdk.webview.js.EventCallbackBridge ? (com.mihoyo.platform.account.sdk.webview.js.EventCallbackBridge) baseBridge : null;
                if (eventCallbackBridge != null) {
                    eventCallbackBridge.setOnEventListener(r1);
                }
            }
        });
    }

    public final void openAgreementWeb(@D60.l android.content.Context context, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "url");
        lz.o<android.content.Context, java.lang.String, java.lang.Boolean, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener, Ky.N0> webHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getWebHandler$passport_sdk_release();
        if (webHandler$passport_sdk_release == null) {
            return;
        }
        webHandler$passport_sdk_release.invoke(context, str, java.lang.Boolean.FALSE, new com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener(false, 1, null));
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper$openFindPasswordWeb$webClient$1] */
    public final void openFindPasswordWeb(@D60.l android.content.Context context, @D60.m final com.mihoyo.platform.account.sdk.callback.ILoginFindPasswordCallback iLoginFindPasswordCallback, @D60.m java.lang.String str) {
        kotlin.jvm.internal.K.p(context, "context");
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportFindPasswordStart();
        lz.o<android.content.Context, java.lang.String, java.lang.Boolean, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener, Ky.N0> webHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getWebHandler$passport_sdk_release();
        if (webHandler$passport_sdk_release == null) {
            return;
        }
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
        sb.append("&layout=2&succ_back_type=resultCallback%3Afind&fail_back_type=resultCallback%3Afind#/account/find");
        java.lang.String string = sb.toString();
        if (str != null && str.length() != 0) {
            string = string + "?&account=" + str;
        }
        final ?? r8 = new com.mihoyo.platform.account.sdk.webview.ForgetPwdWebClient() { // from class: com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper$openFindPasswordWeb$webClient$1
            @Override // com.mihoyo.platform.account.sdk.webview.ForgetPwdWebClient
            public void onSuccess(@D60.m java.lang.String str2, @D60.m java.lang.String str3) {
                com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportFindPasswordSucceed();
                com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper porteWebViewHelper = com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE;
                porteWebViewHelper.unRegisterJSBridge$passport_sdk_release();
                com.mihoyo.platform.account.sdk.callback.ILoginFindPasswordCallback iLoginFindPasswordCallback2 = iLoginFindPasswordCallback;
                if (iLoginFindPasswordCallback2 != null) {
                    if (str2 == null) {
                        str2 = "";
                    }
                    iLoginFindPasswordCallback2.onSuccess(str2);
                }
                com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.webCallClose$passport_sdk_release$default(porteWebViewHelper, false, 1, null);
            }
        };
        com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_RESULT_CALLBACK_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.webview.js.WebNotifyBridge(new com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback() { // from class: com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper$openFindPasswordWeb$notifyCallback$1
            @Override // com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback
            public void onNotify(@D60.l com.mihoyo.platform.account.sdk.webview.js.WebNotifyData webNotifyData) {
                java.lang.String strOptString;
                kotlin.jvm.internal.K.p(webNotifyData, "data");
                if (kotlin.jvm.internal.K.g(webNotifyData.getType(), "find")) {
                    com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.unRegisterJSBridge$passport_sdk_release();
                    if (webNotifyData.getCode() == 0) {
                        try {
                            java.lang.String responseData = webNotifyData.getResponseData();
                            org.json.JSONObject jSONObject = responseData != null ? new org.json.JSONObject(responseData) : null;
                            org.json.JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject("data") : null;
                            strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT) : null;
                        } catch (java.lang.Exception e) {
                            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils porteH5logUtils = com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE;
                            java.lang.String message = e.getMessage();
                            porteH5logUtils.alarm(rs.C1539a.h, (16 & 2) != 0 ? null : "find_pwd", -1, message == null ? "" : message, (16 & 16) != 0 ? null : null);
                            strOptString = "";
                        }
                        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportFindPasswordSucceed();
                        com.mihoyo.platform.account.sdk.callback.ILoginFindPasswordCallback iLoginFindPasswordCallback2 = iLoginFindPasswordCallback;
                        if (iLoginFindPasswordCallback2 != null) {
                            iLoginFindPasswordCallback2.onSuccess(strOptString != null ? strOptString : "");
                        }
                    }
                    com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.webCallClose$passport_sdk_release$default(com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE, false, 1, null);
                }
            }
        }));
        webHandler$passport_sdk_release.invoke(context, string, java.lang.Boolean.FALSE, new com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener() { // from class: com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.openFindPasswordWeb.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(false, 1, null);
            }

            @Override // com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
            @D60.l
            public com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient getWebViewClient() {
                return r8;
            }

            @Override // com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
            public void onCloseButtonClick() {
                super.onCloseButtonClick();
                com.mihoyo.platform.account.sdk.callback.ILoginFindPasswordCallback iLoginFindPasswordCallback2 = iLoginFindPasswordCallback;
                if (iLoginFindPasswordCallback2 != null) {
                    iLoginFindPasswordCallback2.onClosed();
                }
                com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportFindPasswordFailed();
            }
        });
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper$openHelpCenterWeb$webClient$1] */
    public final void openHelpCenterWeb(@D60.l android.content.Context context, @D60.m final com.mihoyo.platform.account.sdk.callback.IOpenHelpCenterCallback iOpenHelpCenterCallback) {
        kotlin.jvm.internal.K.p(context, "context");
        lz.o<android.content.Context, java.lang.String, java.lang.Boolean, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener, Ky.N0> webHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getWebHandler$passport_sdk_release();
        if (webHandler$passport_sdk_release == null) {
            return;
        }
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
        sb.append("&layout=2&succ_back_type=resultCallback%3Ahc&fail_back_type=resultCallback%3Ahc#/account/help");
        java.lang.String string = sb.toString();
        final ?? r2 = new com.mihoyo.platform.account.sdk.webview.ForgetPwdWebClient() { // from class: com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper$openHelpCenterWeb$webClient$1
            @Override // com.mihoyo.platform.account.sdk.webview.ForgetPwdWebClient
            public void onSuccess(@D60.m java.lang.String str, @D60.m java.lang.String str2) {
                com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper porteWebViewHelper = com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE;
                porteWebViewHelper.unRegisterJSBridge$passport_sdk_release();
                com.mihoyo.platform.account.sdk.callback.IOpenHelpCenterCallback iOpenHelpCenterCallback2 = iOpenHelpCenterCallback;
                if (iOpenHelpCenterCallback2 != null) {
                    if (str == null) {
                        str = "";
                    }
                    iOpenHelpCenterCallback2.onFindPasswordSuccess(str);
                }
                com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.webCallClose$passport_sdk_release$default(porteWebViewHelper, false, 1, null);
            }
        };
        com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_RESULT_CALLBACK_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.webview.js.WebNotifyBridge(new com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback() { // from class: com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper$openHelpCenterWeb$notifyCallback$1
            @Override // com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback
            public void onNotify(@D60.l com.mihoyo.platform.account.sdk.webview.js.WebNotifyData webNotifyData) {
                java.lang.String strOptString;
                kotlin.jvm.internal.K.p(webNotifyData, "data");
                if (kotlin.jvm.internal.K.g(webNotifyData.getType(), "hc")) {
                    com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.unRegisterJSBridge$passport_sdk_release();
                    if (webNotifyData.getCode() == 0) {
                        try {
                            java.lang.String responseData = webNotifyData.getResponseData();
                            org.json.JSONObject jSONObject = responseData != null ? new org.json.JSONObject(responseData) : null;
                            org.json.JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject("data") : null;
                            strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT) : null;
                        } catch (java.lang.Exception e) {
                            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils porteH5logUtils = com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE;
                            java.lang.String message = e.getMessage();
                            porteH5logUtils.alarm(rs.C1539a.h, (16 & 2) != 0 ? null : "help_center_find_pwd", -1, message == null ? "" : message, (16 & 16) != 0 ? null : null);
                            strOptString = "";
                        }
                        com.mihoyo.platform.account.sdk.callback.IOpenHelpCenterCallback iOpenHelpCenterCallback2 = iOpenHelpCenterCallback;
                        if (iOpenHelpCenterCallback2 != null) {
                            iOpenHelpCenterCallback2.onFindPasswordSuccess(strOptString != null ? strOptString : "");
                        }
                    }
                    com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.webCallClose$passport_sdk_release$default(com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE, false, 1, null);
                }
            }
        }));
        webHandler$passport_sdk_release.invoke(context, string, java.lang.Boolean.FALSE, new com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener() { // from class: com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.openHelpCenterWeb.1
            {
                super(false, 1, null);
            }

            @Override // com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
            @D60.l
            public com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient getWebViewClient() {
                return r2;
            }
        });
    }

    public final void openMultiWebView(@D60.l android.content.Context context, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "url");
        lz.o<android.content.Context, java.lang.String, java.lang.Boolean, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener, Ky.N0> webHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getWebHandler$passport_sdk_release();
        if (webHandler$passport_sdk_release == null) {
            return;
        }
        webHandler$passport_sdk_release.invoke(context, str, java.lang.Boolean.FALSE, new com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener(true));
    }

    public final void registerJSBridge$passport_sdk_release(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        com.mihoyo.platform.account.sdk.webview.js.PorteJsBridge.Companion.setBackConfirmMethod("");
        com.mihoyo.platform.account.sdk.webview.js.JsFactory jsFactory = com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE;
        jsFactory.register("getCookieInfo", new com.mihoyo.platform.account.sdk.webview.js.GetCookieInfoBridge());
        jsFactory.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_TO_WEBVIEW_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.webview.js.ToWebviewBridge(context));
        jsFactory.register("getActionTicket", new com.mihoyo.platform.account.sdk.webview.js.GetActionTicketBridge());
        jsFactory.register("showToast", new com.mihoyo.platform.account.sdk.webview.js.ShowToastBridge());
        jsFactory.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_CLOSE_WEB_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.webview.js.CloseAllBridge());
        jsFactory.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_CLOSE_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.webview.js.CloseBridge());
        jsFactory.register("startRealPersonValidationByToken", new com.mihoyo.platform.account.sdk.login.realperson.web.RealPersonBridge(context));
        jsFactory.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_VERIFY_CALLBACK_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.webview.js.VerifyCallbackBridge());
        jsFactory.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_BACK_CONFIRM_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.webview.js.BackConfirmBridge());
        jsFactory.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_DEVICE_FP_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.webview.js.GetDeviceFpBridge());
        jsFactory.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_REALNAME_INFO_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.login.realperson.web.GetRealnameInfoBridge());
        jsFactory.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_GET_REAL_PERSON_META_INFO_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.login.realperson.web.GetRealPersonMetaInfoBridge(context));
        jsFactory.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_IS_METHOD_SUPPORT_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.webview.js.CheckMethodSupportBridge());
        jsFactory.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_EVENT_CALLBACK_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.webview.js.EventCallbackBridge());
        android.app.Activity activityFindActivity = com.mihoyo.platform.account.sdk.utils.PorteTools.INSTANCE.findActivity(context);
        if (activityFindActivity != null) {
            jsFactory.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_REQUEST_PERMISSION_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.webview.js.RequestPermissionBridge(activityFindActivity));
        }
    }

    public final void registerJSCloseCallback$passport_sdk_release(@D60.l com.mihoyo.platform.account.sdk.webview.IWebJSCallback iWebJSCallback) {
        kotlin.jvm.internal.K.p(iWebJSCallback, Mt.a.b);
        try {
            closeCallbackList.add(iWebJSCallback);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
        }
    }

    public final void syncCookies$passport_sdk_release(@D60.l java.lang.String str, @D60.l java.util.List<java.lang.String> list, boolean z) {
        kotlin.jvm.internal.K.p(str, "url");
        kotlin.jvm.internal.K.p(list, "cookieList");
        android.webkit.CookieManager cookieManager = android.webkit.CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        if (z) {
            java.util.Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                cookieManager.setCookie(str, ((java.lang.String) it.next()) + "; Path=/; Domain=mihoyo.com; Max-Age=31536000");
            }
        } else {
            cookieManager.removeSessionCookies(null);
            java.util.Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                cookieManager.setCookie(str, ((java.lang.String) it2.next()) + "; Path=/; Domain=mihoyo.com");
            }
        }
        cookieManager.flush();
    }

    public final void unRegisterJSBridge$passport_sdk_release() {
        com.mihoyo.platform.account.sdk.webview.js.PorteJsBridge.Companion.setBackConfirmMethod("");
        com.mihoyo.platform.account.sdk.webview.js.JsFactory jsFactory = com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE;
        jsFactory.remove("getCookieInfo");
        jsFactory.remove(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_TO_WEBVIEW_BRIDGE_NAME);
        jsFactory.remove("getActionTicket");
        jsFactory.remove("showToast");
        jsFactory.remove(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_CLOSE_WEB_BRIDGE_NAME);
        jsFactory.remove(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_CLOSE_BRIDGE_NAME);
        jsFactory.remove("startRealPersonValidationByToken");
        jsFactory.remove(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_VERIFY_CALLBACK_BRIDGE_NAME);
        jsFactory.remove(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_RESULT_CALLBACK_BRIDGE_NAME);
        jsFactory.remove(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_BACK_CONFIRM_BRIDGE_NAME);
        jsFactory.remove(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_DEVICE_FP_BRIDGE_NAME);
        jsFactory.remove(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_REALNAME_INFO_BRIDGE_NAME);
        jsFactory.remove(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_REQUEST_PERMISSION_BRIDGE_NAME);
        jsFactory.remove(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_GET_REAL_PERSON_META_INFO_BRIDGE_NAME);
        jsFactory.remove(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_IS_METHOD_SUPPORT_BRIDGE_NAME);
        jsFactory.remove(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_EVENT_CALLBACK_BRIDGE_NAME);
    }

    public final void unRegisterJSCloseCallback$passport_sdk_release(@D60.l com.mihoyo.platform.account.sdk.webview.IWebJSCallback iWebJSCallback) {
        kotlin.jvm.internal.K.p(iWebJSCallback, Mt.a.b);
        try {
            closeCallbackList.remove(iWebJSCallback);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
        }
    }

    public final void webCallClose$passport_sdk_release(boolean z) {
        try {
            int size = closeCallbackList.size();
            while (true) {
                size--;
                if (-1 >= size) {
                    return;
                }
                com.mihoyo.platform.account.sdk.webview.IWebJSCallback iWebJSCallback = closeCallbackList.get(size);
                if (iWebJSCallback != null) {
                    iWebJSCallback.onClose(z);
                }
            }
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
        }
    }
}
