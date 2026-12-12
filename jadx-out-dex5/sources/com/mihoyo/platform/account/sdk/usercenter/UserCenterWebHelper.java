package com.mihoyo.platform.account.sdk.usercenter;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class UserCenterWebHelper {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.usercenter.UserCenterWebHelper INSTANCE = new com.mihoyo.platform.account.sdk.usercenter.UserCenterWebHelper();

    @D60.m
    private static com.mihoyo.platform.account.sdk.bean.Account account;

    private UserCenterWebHelper() {
    }

    private final java.util.List<java.lang.String> getCookieList() {
        java.lang.String aid;
        java.lang.String mid;
        java.lang.String aid2;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("account_id_v2=");
        com.mihoyo.platform.account.sdk.bean.Account account2 = account;
        if (account2 == null || (aid = account2.getAid()) == null) {
            aid = "";
        }
        sb.append(aid);
        java.lang.String string = sb.toString();
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
        sb2.append("account_mid_v2=");
        com.mihoyo.platform.account.sdk.bean.Account account3 = account;
        if (account3 == null || (mid = account3.getMid()) == null) {
            mid = "";
        }
        sb2.append(mid);
        java.lang.String string2 = sb2.toString();
        java.lang.StringBuilder sb3 = new java.lang.StringBuilder();
        sb3.append("cookie_token_v2=");
        com.mihoyo.platform.account.sdk.PorteTokenManager porteTokenManager = com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE;
        java.lang.String strObtainCookieToken$passport_sdk_release$default = com.mihoyo.platform.account.sdk.PorteTokenManager.obtainCookieToken$passport_sdk_release$default(porteTokenManager, false, 1, null);
        if (strObtainCookieToken$passport_sdk_release$default == null) {
            strObtainCookieToken$passport_sdk_release$default = "";
        }
        sb3.append(strObtainCookieToken$passport_sdk_release$default);
        java.lang.String string3 = sb3.toString();
        java.lang.StringBuilder sb4 = new java.lang.StringBuilder();
        sb4.append("account_id=");
        com.mihoyo.platform.account.sdk.bean.Account account4 = account;
        if (account4 == null || (aid2 = account4.getAid()) == null) {
            aid2 = "";
        }
        sb4.append(aid2);
        java.lang.String string4 = sb4.toString();
        java.lang.StringBuilder sb5 = new java.lang.StringBuilder();
        sb5.append("cookie_token=");
        java.lang.String strObtainCookieToken$passport_sdk_release$default2 = com.mihoyo.platform.account.sdk.PorteTokenManager.obtainCookieToken$passport_sdk_release$default(porteTokenManager, false, 1, null);
        sb5.append(strObtainCookieToken$passport_sdk_release$default2 != null ? strObtainCookieToken$passport_sdk_release$default2 : "");
        return Ny.H.O(new java.lang.String[]{string, string2, string3, string4, sb5.toString()});
    }

    private final java.lang.String getUrl(java.lang.String str, boolean z) {
        if (str != null && str.length() != 0) {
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
            sb.append("&combo_appid=");
            sb.append(str);
            sb.append("&succ_back_type=resultCallback%3Auc&fail_back_type=resultCallback%3Auc&layout=2&uc_type=1#/game-user-center");
            return sb.toString();
        }
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo2 = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        sb2.append(porteInfo2.getWebPlatBaseUrl$passport_sdk_release());
        sb2.append("?client_type=");
        sb2.append(porteInfo2.getClientType());
        sb2.append("&game_biz=");
        sb2.append(porteInfo2.getGameBiz());
        sb2.append("&app_id=");
        sb2.append(porteInfo2.getAppId());
        sb2.append("&app_version=");
        sb2.append(porteInfo2.getAppVersion());
        sb2.append("&succ_back_type=resultCallback%3Auc&fail_back_type=resultCallback%3Auc&layout=2&uc_type=2");
        java.lang.String string = sb2.toString();
        if (z) {
            return string + "&hide_address=1#/user-center";
        }
        return string + "#/user-center";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openUserCenter(android.app.Activity activity, final com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback iUserCenterCallback, java.lang.String str, boolean z) {
        lz.o<android.content.Context, java.lang.String, java.lang.Boolean, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener, Ky.N0> webHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getWebHandler$passport_sdk_release();
        if (webHandler$passport_sdk_release == null) {
            return;
        }
        com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_RESULT_CALLBACK_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.webview.js.WebNotifyBridge(new com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback() { // from class: com.mihoyo.platform.account.sdk.usercenter.UserCenterWebHelper$openUserCenter$notifyCallback$1
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:99:0x0198  */
            @Override // com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onNotify(@D60.l com.mihoyo.platform.account.sdk.webview.js.WebNotifyData webNotifyData) {
                java.lang.String str2;
                java.lang.String aid;
                java.lang.String mid;
                kotlin.jvm.internal.K.p(webNotifyData, "data");
                if (kotlin.jvm.internal.K.g(webNotifyData.getType(), "uc")) {
                    com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.unRegisterJSBridge$passport_sdk_release();
                    str2 = "";
                    if (webNotifyData.getCode() != 0) {
                        com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback iUserCenterCallback2 = iUserCenterCallback;
                        if (iUserCenterCallback2 != null) {
                            com.mihoyo.platform.account.sdk.usercenter.UserCenterCallbackType userCenterCallbackType = com.mihoyo.platform.account.sdk.usercenter.UserCenterCallbackType.FAILED;
                            java.lang.Integer numValueOf = java.lang.Integer.valueOf(webNotifyData.getCode());
                            java.lang.String message = webNotifyData.getMessage();
                            iUserCenterCallback2.onResult(userCenterCallbackType, numValueOf, message != null ? message : "");
                            return;
                        }
                        return;
                    }
                    java.lang.String scene = webNotifyData.getScene();
                    if (scene != null) {
                        switch (scene.hashCode()) {
                            case -1926785306:
                                if (!scene.equals("close_account")) {
                                    com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback iUserCenterCallback3 = iUserCenterCallback;
                                    if (iUserCenterCallback3 != null) {
                                        com.mihoyo.platform.account.sdk.usercenter.UserCenterCallbackType userCenterCallbackType2 = com.mihoyo.platform.account.sdk.usercenter.UserCenterCallbackType.FAILED;
                                        java.lang.String message2 = webNotifyData.getMessage();
                                        iUserCenterCallback3.onResult(userCenterCallbackType2, null, message2 != null ? message2 : "");
                                        break;
                                    }
                                } else {
                                    com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper porteCustomUIHelper = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE;
                                    if (porteCustomUIHelper.getLogoutHandler$passport_sdk_release() != null) {
                                        kotlin.jvm.functions.Function2<com.mihoyo.platform.account.sdk.constant.LogoutType, com.mihoyo.platform.account.sdk.bean.Account, Ky.N0> logoutHandler$passport_sdk_release = porteCustomUIHelper.getLogoutHandler$passport_sdk_release();
                                        if (logoutHandler$passport_sdk_release != null) {
                                            logoutHandler$passport_sdk_release.invoke(com.mihoyo.platform.account.sdk.constant.LogoutType.DELETE, com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release());
                                        }
                                    } else {
                                        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.logout(com.mihoyo.platform.account.sdk.constant.LogoutType.DELETE, com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release(), null);
                                    }
                                    com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback iUserCenterCallback4 = iUserCenterCallback;
                                    if (iUserCenterCallback4 != null) {
                                        iUserCenterCallback4.onResult(com.mihoyo.platform.account.sdk.usercenter.UserCenterCallbackType.UNREGISTER, null, "");
                                        break;
                                    }
                                }
                                break;
                            case -1128445519:
                                if (scene.equals("token_invalid")) {
                                    com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper porteCustomUIHelper2 = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE;
                                    if (porteCustomUIHelper2.getLogoutHandler$passport_sdk_release() != null) {
                                        kotlin.jvm.functions.Function2<com.mihoyo.platform.account.sdk.constant.LogoutType, com.mihoyo.platform.account.sdk.bean.Account, Ky.N0> logoutHandler$passport_sdk_release2 = porteCustomUIHelper2.getLogoutHandler$passport_sdk_release();
                                        if (logoutHandler$passport_sdk_release2 != null) {
                                            logoutHandler$passport_sdk_release2.invoke(com.mihoyo.platform.account.sdk.constant.LogoutType.TOKEN, com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release());
                                        }
                                    } else {
                                        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.logout(com.mihoyo.platform.account.sdk.constant.LogoutType.TOKEN, com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release(), null);
                                    }
                                    try {
                                        java.lang.String responseData = webNotifyData.getResponseData();
                                        org.json.JSONObject jSONObject = responseData != null ? new org.json.JSONObject(responseData) : null;
                                        java.lang.String strOptString = jSONObject != null ? jSONObject.optString("message") : null;
                                        com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback iUserCenterCallback5 = iUserCenterCallback;
                                        if (iUserCenterCallback5 != null) {
                                            com.mihoyo.platform.account.sdk.usercenter.UserCenterCallbackType userCenterCallbackType3 = com.mihoyo.platform.account.sdk.usercenter.UserCenterCallbackType.ACCOUNT_INVALID;
                                            java.lang.Integer numValueOf2 = java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR);
                                            if (strOptString != null) {
                                                str2 = strOptString;
                                            }
                                            iUserCenterCallback5.onResult(userCenterCallbackType3, numValueOf2, str2);
                                            break;
                                        }
                                    } catch (java.lang.Exception e) {
                                        e.printStackTrace();
                                        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("userCenter", "openUserCenter", Ny.o0.M(new Ky.V[]{Ky.r0.a("error", e.getMessage())}));
                                        break;
                                    }
                                }
                                break;
                            case -958726582:
                                if (scene.equals("change_password")) {
                                    try {
                                        java.lang.String responseData2 = webNotifyData.getResponseData();
                                        org.json.JSONObject jSONObject2 = responseData2 != null ? new org.json.JSONObject(responseData2) : null;
                                        org.json.JSONObject jSONObjectOptJSONObject = jSONObject2 != null ? jSONObject2.optJSONObject("data") : null;
                                        java.lang.String strOptString2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("new_game_token") : null;
                                        com.mihoyo.platform.account.sdk.PorteAccountManager porteAccountManager = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE;
                                        com.mihoyo.platform.account.sdk.bean.Account currentAccount = porteAccountManager.getCurrentAccount();
                                        if (currentAccount == null || (aid = currentAccount.getAid()) == null) {
                                            aid = "";
                                        }
                                        if (strOptString2 != null && strOptString2.length() != 0 && !kotlin.jvm.internal.K.g(aid, "")) {
                                            porteAccountManager.updateToken(aid, strOptString2);
                                        }
                                        com.mihoyo.platform.account.sdk.PorteTokenManager porteTokenManager = com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE;
                                        com.mihoyo.platform.account.sdk.bean.Account account2 = com.mihoyo.platform.account.sdk.usercenter.UserCenterWebHelper.account;
                                        if (account2 == null || (mid = account2.getMid()) == null) {
                                            mid = "";
                                        }
                                        porteTokenManager.clearWebTokens$passport_sdk_release(mid);
                                        com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback iUserCenterCallback6 = iUserCenterCallback;
                                        if (iUserCenterCallback6 != null) {
                                            iUserCenterCallback6.onResult(com.mihoyo.platform.account.sdk.usercenter.UserCenterCallbackType.CHANGE_PWD, null, "");
                                            break;
                                        }
                                    } catch (java.lang.Exception e2) {
                                        e2.printStackTrace();
                                        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("userCenter", "openUserCenter", Ny.o0.M(new Ky.V[]{Ky.r0.a("error", e2.getMessage())}));
                                        break;
                                    }
                                }
                                break;
                            case -274828254:
                                if (scene.equals("switch_account")) {
                                    com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper porteCustomUIHelper3 = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE;
                                    if (porteCustomUIHelper3.getLogoutHandler$passport_sdk_release() != null) {
                                        kotlin.jvm.functions.Function2<com.mihoyo.platform.account.sdk.constant.LogoutType, com.mihoyo.platform.account.sdk.bean.Account, Ky.N0> logoutHandler$passport_sdk_release3 = porteCustomUIHelper3.getLogoutHandler$passport_sdk_release();
                                        if (logoutHandler$passport_sdk_release3 != null) {
                                            logoutHandler$passport_sdk_release3.invoke(com.mihoyo.platform.account.sdk.constant.LogoutType.GAME_LOGOUT, (java.lang.Object) null);
                                        }
                                    } else {
                                        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.logout(com.mihoyo.platform.account.sdk.constant.LogoutType.GAME_LOGOUT, null, null);
                                    }
                                    com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback iUserCenterCallback7 = iUserCenterCallback;
                                    if (iUserCenterCallback7 != null) {
                                        iUserCenterCallback7.onResult(com.mihoyo.platform.account.sdk.usercenter.UserCenterCallbackType.SWITCH_ACCOUNT, null, "");
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                    com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.webCallClose$passport_sdk_release$default(com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE, false, 1, null);
                }
            }
        }));
        java.lang.String url = getUrl(str, z);
        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.syncCookies$passport_sdk_release$default(com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE, url, getCookieList(), false, 4, null);
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportAccountCenter(com.mihoyo.platform.account.sdk.constant.UserCenterStage.OPEN_USER_CENTER.getStage(), 1);
        webHandler$passport_sdk_release.invoke(activity, url, java.lang.Boolean.FALSE, new com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener() { // from class: com.mihoyo.platform.account.sdk.usercenter.UserCenterWebHelper.openUserCenter.1
            {
                super(false, 1, null);
            }

            @Override // com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
            public void onCloseButtonClick() {
                super.onCloseButtonClick();
                com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback iUserCenterCallback2 = iUserCenterCallback;
                if (iUserCenterCallback2 != null) {
                    iUserCenterCallback2.onResult(com.mihoyo.platform.account.sdk.usercenter.UserCenterCallbackType.USER_CLOSE, null, "");
                }
                com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportAccountCenter(com.mihoyo.platform.account.sdk.constant.UserCenterStage.CLOSE_USER_CENTER.getStage(), 1);
            }
        });
    }

    public static /* synthetic */ void openUserCenter$default(com.mihoyo.platform.account.sdk.usercenter.UserCenterWebHelper userCenterWebHelper, android.app.Activity activity, com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback iUserCenterCallback, java.lang.String str, boolean z, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        userCenterWebHelper.openUserCenter(activity, iUserCenterCallback, str, z);
    }

    public static /* synthetic */ void openWeb$default(com.mihoyo.platform.account.sdk.usercenter.UserCenterWebHelper userCenterWebHelper, android.app.Activity activity, com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback iUserCenterCallback, java.lang.String str, boolean z, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        userCenterWebHelper.openWeb(activity, iUserCenterCallback, str, z);
    }

    public final void openWeb(@D60.l final android.app.Activity activity, @D60.m final com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback iUserCenterCallback, @D60.m final java.lang.String str, final boolean z) {
        kotlin.jvm.internal.K.p(activity, "activity");
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        account = loggedAccount$passport_sdk_release;
        if (loggedAccount$passport_sdk_release != null) {
            java.lang.String mid = loggedAccount$passport_sdk_release != null ? loggedAccount$passport_sdk_release.getMid() : null;
            if (mid != null && mid.length() != 0) {
                com.mihoyo.platform.account.sdk.bean.Account account2 = account;
                java.lang.String aid = account2 != null ? account2.getAid() : null;
                if (aid != null && aid.length() != 0) {
                    java.lang.String strObtainCookieToken$passport_sdk_release$default = com.mihoyo.platform.account.sdk.PorteTokenManager.obtainCookieToken$passport_sdk_release$default(com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE, false, 1, null);
                    if (strObtainCookieToken$passport_sdk_release$default == null || strObtainCookieToken$passport_sdk_release$default.length() == 0) {
                        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.getCookieTokenBySToken(new com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback() { // from class: com.mihoyo.platform.account.sdk.usercenter.UserCenterWebHelper.openWeb.1
                            @Override // com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback
                            public void onFailed(int i, @D60.l java.lang.String str2) {
                                kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                                com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportAccountCenter(com.mihoyo.platform.account.sdk.constant.UserCenterStage.OPEN_USER_CENTER.getStage(), 2);
                                com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback iUserCenterCallback2 = iUserCenterCallback;
                                if (iUserCenterCallback2 != null) {
                                    iUserCenterCallback2.onResult(com.mihoyo.platform.account.sdk.usercenter.UserCenterCallbackType.FAILED, java.lang.Integer.valueOf(i), str2);
                                }
                            }

                            @Override // com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback
                            public void onSuccess(@D60.l java.lang.String str2) {
                                kotlin.jvm.internal.K.p(str2, "token");
                                com.mihoyo.platform.account.sdk.usercenter.UserCenterWebHelper.INSTANCE.openUserCenter(activity, iUserCenterCallback, str, z);
                            }
                        }, true);
                        return;
                    } else {
                        openUserCenter(activity, iUserCenterCallback, str, z);
                        return;
                    }
                }
            }
        }
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportAccountCenter(com.mihoyo.platform.account.sdk.constant.UserCenterStage.OPEN_USER_CENTER.getStage(), 2);
        if (iUserCenterCallback != null) {
            iUserCenterCallback.onResult(com.mihoyo.platform.account.sdk.usercenter.UserCenterCallbackType.ACCOUNT_INVALID, java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR), "");
        }
    }
}
