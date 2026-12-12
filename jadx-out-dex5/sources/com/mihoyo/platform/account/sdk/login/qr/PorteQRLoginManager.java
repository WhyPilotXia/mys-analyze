package com.mihoyo.platform.account.sdk.login.qr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteQRLoginManager {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager INSTANCE = new com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager();

    @D60.m
    private static java.lang.String pandaHost;

    @D60.m
    private static com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity scannedAppInfo;

    @D60.m
    private static com.mihoyo.platform.account.sdk.login.qr.ScannedUrlInfo scannedUrlInfo;

    /* renamed from: com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$pandaQRScan$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.qr.PandaScanEntity>, Ky.N0> {
        final /* synthetic */ kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> $failedAction;
        final /* synthetic */ kotlin.jvm.functions.Function1<java.lang.String, Ky.N0> $successAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(kotlin.jvm.functions.Function1<? super java.lang.String, Ky.N0> function1, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, Ky.N0> function2) {
            super(1);
            this.$successAction = function1;
            this.$failedAction = function2;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.qr.PandaScanEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.qr.PandaScanEntity> commonResponse) {
            java.lang.String passportQRUrl;
            kotlin.jvm.internal.K.p(commonResponse, "it");
            if (commonResponse.isSuccess$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.login.qr.PandaScanEntity data = commonResponse.getData();
                if (data == null || (passportQRUrl = data.getPassportQRUrl()) == null) {
                    passportQRUrl = "";
                }
                this.$successAction.invoke(passportQRUrl);
                return;
            }
            kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> function2 = this.$failedAction;
            java.lang.Integer retCode = commonResponse.getRetCode();
            java.lang.Integer numValueOf = java.lang.Integer.valueOf(retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR);
            java.lang.String message = commonResponse.getMessage();
            if (message == null) {
                message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
            }
            function2.invoke(numValueOf, message);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$pandaQRScan$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> $failedAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, Ky.N0> function2) {
            super(1);
            this.$failedAction = function2;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            this.$failedAction.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th)), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$passportQRScan$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06411 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity>, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback $callback;
        final /* synthetic */ java.lang.String $passportQRUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06411(com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback iFetchQRStatusCallback, java.lang.String str) {
            super(1);
            this.$callback = iFetchQRStatusCallback;
            this.$passportQRUrl = str;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity>) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity> commonResponse) {
            kotlin.jvm.internal.K.p(commonResponse, "it");
            if (commonResponse.isSuccess$passport_sdk_release()) {
                if (commonResponse.getData() == null) {
                    com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("scanQRLogin response data null!");
                    return;
                }
                com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback iFetchQRStatusCallback = this.$callback;
                if (iFetchQRStatusCallback != null) {
                    iFetchQRStatusCallback.onSuccess(this.$passportQRUrl, commonResponse.getData());
                }
                com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager porteQRLoginManager = com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager.INSTANCE;
                com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager.scannedAppInfo = commonResponse.getData();
                com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportFetchQRStatusFinish(1, commonResponse.getData().getClientType());
                return;
            }
            if (!commonResponse.isTokenInvalid$passport_sdk_release()) {
                com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE;
                com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity data = commonResponse.getData();
                porteReportUtils.reportFetchQRStatusFinish(2, data != null ? data.getClientType() : null);
                com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback iFetchQRStatusCallback2 = this.$callback;
                if (iFetchQRStatusCallback2 != null) {
                    java.lang.Integer retCode = commonResponse.getRetCode();
                    int iIntValue = retCode != null ? retCode.intValue() : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_RESPONSE_RET_ERROR;
                    java.lang.String message = commonResponse.getMessage();
                    if (message == null) {
                        message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                    }
                    iFetchQRStatusCallback2.onFailed(iIntValue, message);
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper porteCustomUIHelper = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE;
            if (porteCustomUIHelper.getLogoutHandler$passport_sdk_release() != null) {
                kotlin.jvm.functions.Function2<com.mihoyo.platform.account.sdk.constant.LogoutType, com.mihoyo.platform.account.sdk.bean.Account, Ky.N0> logoutHandler$passport_sdk_release = porteCustomUIHelper.getLogoutHandler$passport_sdk_release();
                if (logoutHandler$passport_sdk_release != null) {
                    logoutHandler$passport_sdk_release.invoke(com.mihoyo.platform.account.sdk.constant.LogoutType.TOKEN, com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release());
                }
            } else {
                com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.logout(com.mihoyo.platform.account.sdk.constant.LogoutType.TOKEN, com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release(), null);
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils2 = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE;
            com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity data2 = commonResponse.getData();
            porteReportUtils2.reportFetchQRStatusFinish(2, data2 != null ? data2.getClientType() : null);
            com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback iFetchQRStatusCallback3 = this.$callback;
            if (iFetchQRStatusCallback3 != null) {
                java.lang.Integer retCode2 = commonResponse.getRetCode();
                int iIntValue2 = retCode2 != null ? retCode2.intValue() : -100;
                java.lang.String message2 = commonResponse.getMessage();
                if (message2 == null) {
                    message2 = "登录态失效，请重新登录";
                }
                iFetchQRStatusCallback3.onFailed(iIntValue2, message2);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$passportQRScan$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06422 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06422(com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback iFetchQRStatusCallback) {
            super(1);
            this.$callback = iFetchQRStatusCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(th.getMessage());
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportFetchQRStatusFinish(2, null);
            com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback iFetchQRStatusCallback = this.$callback;
            if (iFetchQRStatusCallback != null) {
                iFetchQRStatusCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
        }
    }

    private PorteQRLoginManager() {
    }

    private final boolean isV1QRCode(java.lang.String str) {
        java.lang.String host;
        try {
            android.net.Uri uri = android.net.Uri.parse(str);
            if (uri == null || (host = uri.getHost()) == null) {
                return false;
            }
            if ((!JA.K.b2(host, com.mihoyo.platform.account.sdk.webview.CookieConst.COOKIE_DOMAIN, false, 2, (java.lang.Object) null) && !JA.K.b2(host, "mihayo.com", false, 2, (java.lang.Object) null)) || !kotlin.jvm.internal.K.g(uri.getLastPathSegment(), "qr_code_in_game.html")) {
                return false;
            }
            java.lang.String queryParameter = uri.getQueryParameter("app_id");
            java.lang.String queryParameter2 = uri.getQueryParameter("ticket");
            if (queryParameter != null && queryParameter.length() != 0 && queryParameter2 != null) {
                if (queryParameter2.length() != 0) {
                    return true;
                }
            }
            return false;
        } catch (java.lang.Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private final boolean isV2QRCode(java.lang.String str) {
        try {
            android.net.Uri uri = android.net.Uri.parse(str);
            if (uri == null) {
                return false;
            }
            if (!kotlin.jvm.internal.K.g(uri.getScheme(), "http") && !kotlin.jvm.internal.K.g(uri.getScheme(), "https")) {
                return false;
            }
            java.lang.String host = uri.getHost();
            if (host != null && !JA.P.n3(host, com.mihoyo.platform.account.sdk.webview.CookieConst.COOKIE_DOMAIN, false, 2, (java.lang.Object) null)) {
                return false;
            }
            java.lang.String path = uri.getPath();
            if (path != null && !JA.K.b2(path, "mobile.html", false, 2, (java.lang.Object) null)) {
                return false;
            }
            java.lang.String fragment = uri.getFragment();
            return fragment == null || JA.K.J2(fragment, "/login/qr", false, 2, (java.lang.Object) null);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private final void pandaQRScan(java.lang.String str, kotlin.jvm.functions.Function1<? super java.lang.String, Ky.N0> function1, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, Ky.N0> function2) {
        android.net.Uri uri = android.net.Uri.parse(str);
        java.lang.String str2 = pandaHost;
        if (uri == null || str2 == null || str2.length() == 0) {
            function2.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_PARAM_PARSE_ERROR), "");
            return;
        }
        java.lang.String queryParameter = uri.getQueryParameter("app_id");
        java.lang.String queryParameter2 = uri.getQueryParameter("ticket");
        java.lang.String strSubstring = str2.substring(0, JA.P.Y3(str2, "combo/panda/qrcode/scan", 0, false, 6, (java.lang.Object) null));
        kotlin.jvm.internal.K.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        Ky.V vA = Ky.r0.a("app_id", queryParameter != null ? JA.J.p1(queryParameter) : null);
        Ky.V vA2 = Ky.r0.a("ticket", queryParameter2);
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{vA, vA2, Ky.r0.a("device", porteInfo.getDeviceID()), Ky.r0.a("ts", java.lang.Long.valueOf(java.lang.System.currentTimeMillis() / 1000)), Ky.r0.a("passport_app_id", porteInfo.getAppId())});
        com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService qRLoginApiService = (com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService.class, strSubstring, 0, 4, null);
        if (qRLoginApiService == null) {
            return;
        }
        com.mihoyo.platform.account.sdk.network.RxExtendKt.simpleSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService.DefaultImpls.pandaQRScan$default(qRLoginApiService, null, com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.createBody(mapM), 1, null)), new com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager.AnonymousClass1(function1, function2), new com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager.AnonymousClass2(function2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void passportQRScan(java.lang.String str, com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback iFetchQRStatusCallback) {
        android.net.Uri uri;
        try {
            uri = android.net.Uri.parse(str);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
            uri = null;
        }
        if (uri == null) {
            if (iFetchQRStatusCallback != null) {
                iFetchQRStatusCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_PARAM_PARSE_ERROR, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        if (loggedAccount$passport_sdk_release == null) {
            if (iFetchQRStatusCallback != null) {
                iFetchQRStatusCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR, "登录态失效，请重新登录");
                return;
            }
            return;
        }
        java.lang.String queryParameter = uri.getQueryParameter("tk");
        java.util.List<java.lang.String> queryParameters = uri.getQueryParameters("token_types");
        java.lang.String str2 = "stoken=" + loggedAccount$passport_sdk_release.getTokenStr() + ";mid=" + loggedAccount$passport_sdk_release.getMid();
        java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("ticket", queryParameter), Ky.r0.a("token_types", queryParameters)});
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportFetchQRStatusStart();
        com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService qRLoginApiService = (com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (qRLoginApiService == null) {
            return;
        }
        com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
        com.mihoyo.platform.account.sdk.network.RxExtendKt.simpleSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService.DefaultImpls.scanQRLogin$default(qRLoginApiService, null, requestUtils.createSign(mapM), str2, requestUtils.createBody(mapM), 1, null)), new com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager.C06411(iFetchQRStatusCallback, str), new com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager.C06422(iFetchQRStatusCallback));
    }

    public final void cancelQRLogin$passport_sdk_release(@D60.l java.lang.String str) {
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release;
        com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService qRLoginApiService;
        android.net.Uri uri;
        kotlin.jvm.internal.K.p(str, "url");
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null || (loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release()) == null || (qRLoginApiService = (com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService.class, porteInfo.getLoginBaseUrl$passport_sdk_release(), 0, 4, null)) == null || (uri = android.net.Uri.parse(str)) == null) {
            return;
        }
        java.lang.String queryParameter = uri.getQueryParameter("tk");
        java.util.List<java.lang.String> queryParameters = uri.getQueryParameters("token_types");
        java.lang.String str2 = "stoken=" + loggedAccount$passport_sdk_release.getTokenStr() + ";mid=" + loggedAccount$passport_sdk_release.getMid();
        java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("ticket", queryParameter), Ky.r0.a("token_types", queryParameters)});
        com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
        com.mihoyo.platform.account.sdk.network.RxExtendKt.simpleSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService.DefaultImpls.cancelQRLogin$default(qRLoginApiService, null, requestUtils.createSign(mapM), str2, requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$cancelQRLogin$1.INSTANCE, com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$cancelQRLogin$2.INSTANCE);
    }

    public final void confirmQRLogin$passport_sdk_release(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.m com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback) {
        android.net.Uri uri;
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "url");
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null) {
            if (iQRLoginCallback != null) {
                iQRLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        if (loggedAccount$passport_sdk_release == null) {
            if (iQRLoginCallback != null) {
                iQRLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.NO_ACCOUNT_ERROR, "登录态失效，请重新登录");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService qRLoginApiService = (com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService.class, porteInfo.getLoginBaseUrl$passport_sdk_release(), 0, 4, null);
        if (qRLoginApiService == null || (uri = android.net.Uri.parse(str)) == null) {
            return;
        }
        java.lang.String queryParameter = uri.getQueryParameter("tk");
        java.util.List<java.lang.String> queryParameters = uri.getQueryParameters("token_types");
        java.lang.String str3 = "stoken=" + loggedAccount$passport_sdk_release.getTokenStr() + ";mid=" + loggedAccount$passport_sdk_release.getMid();
        java.util.HashMap<java.lang.String, java.lang.Object> mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("ticket", queryParameter), Ky.r0.a("token_types", queryParameters), Ky.r0.a(org.eclipse.jgit.transport.C1383x1.C, str2)});
        com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE;
        com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity scanQRLoginEntity = scannedAppInfo;
        porteReportUtils.reportConfirmQRLoginStart(scanQRLoginEntity != null ? scanQRLoginEntity.getClientType() : null);
        com.mihoyo.platform.account.sdk.network.RequestUtils requestUtils = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE;
        com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService.DefaultImpls.confirmQRLogin$default(qRLoginApiService, null, requestUtils.createSign(mapM), str3, requestUtils.createBody(mapM), 1, null)), com.mihoyo.platform.account.sdk.network.RequestStage.LOGIN.getValue(), new com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$confirmQRLogin$1(iQRLoginCallback, activity), new com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$confirmQRLogin$2(iQRLoginCallback));
    }

    public final void fetchQRStatus$passport_sdk_release(@D60.l java.lang.String str, @D60.m com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback iFetchQRStatusCallback) {
        kotlin.jvm.internal.K.p(str, "url");
        if (com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext() == null) {
            if (iFetchQRStatusCallback != null) {
                iFetchQRStatusCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$fetchQRStatus$wrapCallback$1 porteQRLoginManager$fetchQRStatus$wrapCallback$1 = new com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$fetchQRStatus$wrapCallback$1(iFetchQRStatusCallback);
        com.mihoyo.platform.account.sdk.network.INetworkProgressListener listener$passport_sdk_release = com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.getListener$passport_sdk_release();
        if (listener$passport_sdk_release != null) {
            listener$passport_sdk_release.onNetworkStart(com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue());
        }
        if (isV1QRCode(str)) {
            pandaQRScan(str, new com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$fetchQRStatus$1(porteQRLoginManager$fetchQRStatus$wrapCallback$1), new com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$fetchQRStatus$2(porteQRLoginManager$fetchQRStatus$wrapCallback$1));
        } else {
            passportQRScan(str, porteQRLoginManager$fetchQRStatus$wrapCallback$1);
        }
    }

    @D60.m
    public final java.lang.String getPandaHost() {
        return pandaHost;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity getScannedAppInfo() {
        return scannedAppInfo;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.login.qr.ScannedUrlInfo getScannedUrlInfo() {
        return scannedUrlInfo;
    }

    public final void initPandaQRUrl(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "pandaUrl");
        pandaHost = str;
    }

    public final boolean isSupportQRCode$passport_sdk_release(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "url");
        if (isV2QRCode(str)) {
            scannedUrlInfo = new com.mihoyo.platform.account.sdk.login.qr.ScannedUrlInfo(false, null, 2, null);
            return true;
        }
        if (!isV1QRCode(str)) {
            scannedUrlInfo = null;
            return false;
        }
        java.lang.String queryParameter = android.net.Uri.parse(str).getQueryParameter("biz_key");
        if (queryParameter == null) {
            queryParameter = "";
        }
        scannedUrlInfo = new com.mihoyo.platform.account.sdk.login.qr.ScannedUrlInfo(true, queryParameter);
        if (!com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.isMYS()) {
            return true;
        }
        com.mihoyo.platform.account.sdk.config.PorteBoxConfig porteBoxConfigObtain = com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager.INSTANCE.obtain();
        java.util.List<java.lang.String> scanGameBizs = porteBoxConfigObtain != null ? porteBoxConfigObtain.getScanGameBizs() : null;
        java.util.List<java.lang.String> list = scanGameBizs;
        return (list == null || list.isEmpty() || !scanGameBizs.contains(queryParameter)) ? false : true;
    }
}
