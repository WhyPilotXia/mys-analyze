package com.mihoyo.platform.account.sdk;

@kotlin.jvm.internal.r0({"SMAP\nPorte.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Porte.kt\ncom/mihoyo/platform/account/sdk/Porte\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,798:1\n1#2:799\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class Porte {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.Porte INSTANCE = new com.mihoyo.platform.account.sdk.Porte();

    /* renamed from: com.mihoyo.platform.account.sdk.Porte$actionTicket$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<org.json.JSONObject, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IActionTicketCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(com.mihoyo.platform.account.sdk.callback.IActionTicketCallback iActionTicketCallback) {
            super(1);
            this.$callback = iActionTicketCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((org.json.JSONObject) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l org.json.JSONObject jSONObject) {
            kotlin.jvm.internal.K.p(jSONObject, "data");
            java.lang.String strOptString = jSONObject.optString("action_ticket");
            com.mihoyo.platform.account.sdk.callback.IActionTicketCallback iActionTicketCallback = this.$callback;
            if (iActionTicketCallback != null) {
                kotlin.jvm.internal.K.o(strOptString, "ticket");
                iActionTicketCallback.onSuccess(strOptString);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.Porte$actionTicket$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IActionTicketCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(com.mihoyo.platform.account.sdk.callback.IActionTicketCallback iActionTicketCallback) {
            super(2);
            this.$callback = iActionTicketCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
            invoke(((java.lang.Number) obj).intValue(), (java.lang.String) obj2);
            return Ky.N0.a;
        }

        public final void invoke(int i, @D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
            com.mihoyo.platform.account.sdk.callback.IActionTicketCallback iActionTicketCallback = this.$callback;
            if (iActionTicketCallback != null) {
                iActionTicketCallback.onFailed(i, str);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.Porte$actionTicket$3, reason: invalid class name */
    public static final class AnonymousClass3 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<org.json.JSONObject, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IGetActionCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(com.mihoyo.platform.account.sdk.callback.IGetActionCallback iGetActionCallback) {
            super(1);
            this.$callback = iGetActionCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((org.json.JSONObject) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l org.json.JSONObject jSONObject) {
            kotlin.jvm.internal.K.p(jSONObject, "data");
            com.mihoyo.platform.account.sdk.callback.IGetActionCallback iGetActionCallback = this.$callback;
            if (iGetActionCallback != null) {
                iGetActionCallback.onSuccess(jSONObject);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.Porte$actionTicket$4, reason: invalid class name */
    public static final class AnonymousClass4 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IGetActionCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(com.mihoyo.platform.account.sdk.callback.IGetActionCallback iGetActionCallback) {
            super(2);
            this.$callback = iGetActionCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
            invoke(((java.lang.Number) obj).intValue(), (java.lang.String) obj2);
            return Ky.N0.a;
        }

        public final void invoke(int i, @D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
            com.mihoyo.platform.account.sdk.callback.IGetActionCallback iGetActionCallback = this.$callback;
            if (iGetActionCallback != null) {
                iGetActionCallback.onFailed(i, str);
            }
        }
    }

    private Porte() {
    }

    public static /* synthetic */ void bindEmail$default(com.mihoyo.platform.account.sdk.Porte porte, android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.IBindCallback iBindCallback, java.lang.String str, java.lang.String str2, java.lang.String str3, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            str = com.mihoyo.platform.account.sdk.constant.PorteConst.BIND_EMAIL;
        }
        porte.bindEmail(activity, iBindCallback, str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3);
    }

    public static /* synthetic */ void bindPhone$default(com.mihoyo.platform.account.sdk.Porte porte, android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.IBindCallback iBindCallback, java.lang.String str, java.lang.String str2, java.lang.String str3, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            str = com.mihoyo.platform.account.sdk.constant.PorteConst.BIND_MOBILE;
        }
        porte.bindPhone(activity, iBindCallback, str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3);
    }

    public static /* synthetic */ void getUserAccountInfoByCookieToken$default(com.mihoyo.platform.account.sdk.Porte porte, java.lang.String str, java.lang.String str2, java.lang.String str3, com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback, boolean z, int i, java.lang.Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        porte.getUserAccountInfoByCookieToken(str, str2, str3, iCommonCallback, z);
    }

    public static /* synthetic */ void getUserAccountInfoByLToken$default(com.mihoyo.platform.account.sdk.Porte porte, java.lang.String str, java.lang.String str2, java.lang.String str3, com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback, boolean z, int i, java.lang.Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        porte.getUserAccountInfoByLToken(str, str2, str3, iCommonCallback, z);
    }

    public static /* synthetic */ void logout$default(com.mihoyo.platform.account.sdk.Porte porte, com.mihoyo.platform.account.sdk.callback.ILogoutCallback iLogoutCallback, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        porte.logout(iLogoutCallback, z);
    }

    public static /* synthetic */ void oneKeyLoginGetPhone$default(com.mihoyo.platform.account.sdk.Porte porte, com.mihoyo.platform.account.sdk.callback.IOneKeyLoginGetPhoneCallback iOneKeyLoginGetPhoneCallback, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 4;
        }
        porte.oneKeyLoginGetPhone(iOneKeyLoginGetPhoneCallback, i);
    }

    public static /* synthetic */ void openUserCenter$default(com.mihoyo.platform.account.sdk.Porte porte, android.app.Activity activity, com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback iUserCenterCallback, java.lang.String str, boolean z, int i, java.lang.Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        porte.openUserCenter(activity, iUserCenterCallback, str, z);
    }

    public static /* synthetic */ void realName$default(com.mihoyo.platform.account.sdk.Porte porte, java.lang.String str, java.lang.String str2, com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback, java.lang.String str3, int i, java.lang.Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        porte.realName(str, str2, iCommonCallback, str3);
    }

    public static /* synthetic */ void rebindRealName$default(com.mihoyo.platform.account.sdk.Porte porte, android.app.Activity activity, com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        porte.rebindRealName(activity, iCommonCallback, str);
    }

    public static /* synthetic */ void refreshCookieToken$default(com.mihoyo.platform.account.sdk.Porte porte, com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        porte.refreshCookieToken(iRefreshTokenCallback, z);
    }

    public static /* synthetic */ void refreshCookieTokenV1$default(com.mihoyo.platform.account.sdk.Porte porte, com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        porte.refreshCookieTokenV1(iRefreshTokenCallback, z);
    }

    @Ky.l(message = "新接入请勿使用本方法")
    public final void actionTicket(@D60.l java.lang.String str, @D60.m com.mihoyo.platform.account.sdk.callback.IActionTicketCallback iActionTicketCallback) {
        kotlin.jvm.internal.K.p(str, "actionType");
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.actionTicket(str, null, new com.mihoyo.platform.account.sdk.Porte.AnonymousClass1(iActionTicketCallback), new com.mihoyo.platform.account.sdk.Porte.AnonymousClass2(iActionTicketCallback));
    }

    public final void bindEmail(@D60.l android.app.Activity activity, @D60.l com.mihoyo.platform.account.sdk.callback.IBindCallback iBindCallback, @D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(iBindCallback, Mt.a.b);
        kotlin.jvm.internal.K.p(str, "actionType");
        com.mihoyo.platform.account.sdk.login.bind.BindManager.INSTANCE.getActionTicketBeforeBind(activity, iBindCallback, str, str2, str3);
    }

    public final void bindPhone(@D60.l android.app.Activity activity, @D60.l com.mihoyo.platform.account.sdk.callback.IBindCallback iBindCallback, @D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(iBindCallback, Mt.a.b);
        kotlin.jvm.internal.K.p(str, "actionType");
        com.mihoyo.platform.account.sdk.login.bind.BindManager.INSTANCE.getActionTicketBeforeBind(activity, iBindCallback, str, str2, str3);
    }

    public final void bindPhoneCoverPage(@D60.l android.app.Activity activity, @D60.l com.mihoyo.platform.account.sdk.callback.IBindCoverPageCallback iBindCoverPageCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(iBindCoverPageCallback, Mt.a.b);
        com.mihoyo.platform.account.sdk.login.bind.BindManager.INSTANCE.bindPhoneCoverPage(activity, iBindCoverPageCallback);
    }

    public final void bindRealName(@D60.l android.app.Activity activity, @D60.m com.mihoyo.platform.account.sdk.callback.ICheckRealNameCallback iCheckRealNameCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        com.mihoyo.platform.account.sdk.login.realname.RealNameManager.INSTANCE.bindRealName(activity, iCheckRealNameCallback);
    }

    public final void cancelQRLogin(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "url");
        com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager.INSTANCE.cancelQRLogin$passport_sdk_release(str);
    }

    public final void checkRealName(@D60.l android.app.Activity activity, @D60.m com.mihoyo.platform.account.sdk.callback.ICheckRealNameCallback iCheckRealNameCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.checkRealName(activity, iCheckRealNameCallback);
    }

    public final void cleanCookieToken() {
        java.lang.String mid;
        java.lang.String mid2;
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        if (loggedAccount$passport_sdk_release == null || (mid = loggedAccount$passport_sdk_release.getMid()) == null || mid.length() == 0 || (mid2 = loggedAccount$passport_sdk_release.getMid()) == null) {
            return;
        }
        com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE.cleanCookieToken$passport_sdk_release(mid2);
    }

    public final void cleanLToken() {
        java.lang.String mid;
        java.lang.String mid2;
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        if (loggedAccount$passport_sdk_release == null || (mid = loggedAccount$passport_sdk_release.getMid()) == null || mid.length() == 0 || (mid2 = loggedAccount$passport_sdk_release.getMid()) == null) {
            return;
        }
        com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE.cleanLToken$passport_sdk_release(mid2);
    }

    public final void clearCookieTokensV1() {
        com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE.cleanCookieTokenV1$passport_sdk_release();
    }

    public final void clearLTokensV1() {
        com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE.cleanLTokenV1$passport_sdk_release();
    }

    @Ky.l(message = "2.35后废弃", replaceWith = @Ky.c0(expression = "Porte.logout(LogoutType.TOKEN, null)", imports = {"com.mihoyo.platform.account.sdk.Porte", "com.mihoyo.platform.account.sdk.constant.LogoutType"}))
    public final void clearLoggedAccount() {
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.logout(com.mihoyo.platform.account.sdk.constant.LogoutType.TOKEN, com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release(), null);
    }

    public final void confirmQRLogin(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.m com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "url");
        com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager.INSTANCE.confirmQRLogin$passport_sdk_release(activity, str, str2, iQRLoginCallback);
    }

    public final void createAuthTicket(@D60.l com.mihoyo.platform.account.sdk.bean.GameAuthInfo gameAuthInfo, @D60.m com.mihoyo.platform.account.sdk.callback.IActionTicketCallback iActionTicketCallback) {
        kotlin.jvm.internal.K.p(gameAuthInfo, "authInfo");
        com.mihoyo.platform.account.sdk.login.auth.AuthCalled.INSTANCE.createAuthTicket(gameAuthInfo, iActionTicketCallback);
    }

    public final void createCrossToken(@D60.l java.lang.String str, @D60.l com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback iCrossLoginCallback) {
        kotlin.jvm.internal.K.p(str, "baseUrl");
        kotlin.jvm.internal.K.p(iCrossLoginCallback, Mt.a.b);
        com.mihoyo.platform.account.sdk.login.LoginManager.createCrossToken$default(com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE, str, iCrossLoginCallback, false, 4, null);
    }

    public final void createCrossTokenByGameToken(@D60.l java.lang.String str, @D60.l com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback iCrossLoginCallback) {
        kotlin.jvm.internal.K.p(str, "baseUrl");
        kotlin.jvm.internal.K.p(iCrossLoginCallback, Mt.a.b);
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.createCrossTokenByGameToken(str, iCrossLoginCallback);
    }

    public final void exchangeToken(int i, @D60.l java.lang.String str, @D60.l java.lang.String str2, int i2, @D60.m com.mihoyo.platform.account.sdk.callback.IExchangeTokenCallback iExchangeTokenCallback) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID);
        kotlin.jvm.internal.K.p(str2, "srcTokenStr");
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.exchangeToken(i, str, new com.mihoyo.platform.account.sdk.entity.TokenEntity(str2, i2), iExchangeTokenCallback);
    }

    public final void fetchLoginConfig(@D60.l kotlin.jvm.functions.Function1<? super com.mihoyo.platform.account.sdk.entity.SwitchConfig, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(function1, "successAction");
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.fetchLoginConfig(function1);
    }

    public final void fetchQRStatus(@D60.l java.lang.String str, @D60.m com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback iFetchQRStatusCallback) {
        kotlin.jvm.internal.K.p(str, "url");
        com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager.INSTANCE.fetchQRStatus$passport_sdk_release(str, iFetchQRStatusCallback);
    }

    public final void getAuthLoginConfig(@D60.l java.lang.String str, @D60.l lz.p<? super java.lang.Integer, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, Ky.N0> pVar) {
        kotlin.jvm.internal.K.p(str, "authKey");
        kotlin.jvm.internal.K.p(pVar, "resultAction");
        com.mihoyo.platform.account.sdk.login.auth.AuthCalled.INSTANCE.getAuthLoginConfig(str, pVar);
    }

    @D60.m
    public final java.lang.String getCookieToken() {
        return com.mihoyo.platform.account.sdk.PorteTokenManager.obtainCookieToken$passport_sdk_release$default(com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE, false, 1, null);
    }

    @D60.m
    public final java.lang.String getCookieTokenV1() {
        return com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE.obtainCookieToken$passport_sdk_release(true);
    }

    @D60.m
    public final java.lang.String getLToken() {
        return com.mihoyo.platform.account.sdk.PorteTokenManager.obtainLToken$passport_sdk_release$default(com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE, false, 1, null);
    }

    @D60.m
    public final java.lang.String getLTokenV1() {
        return com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE.obtainLToken$passport_sdk_release(true);
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.login.qr.ScannedUrlInfo getScannedUrlInfo() {
        return com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager.INSTANCE.getScannedUrlInfo();
    }

    @i.n0
    public final void getUserAccountInfoByCookieToken(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.m com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback, boolean z) {
        kotlin.jvm.internal.K.p(str, "cookieToken");
        kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID);
        kotlin.jvm.internal.K.p(str3, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID);
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.getUserAccountInfoByCookieToken$passport_sdk_release(str, str2, str3, iCommonCallback, z);
    }

    @i.n0
    public final void getUserAccountInfoByLToken(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.m com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback, boolean z) {
        kotlin.jvm.internal.K.p(str, "ltoken");
        kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID);
        kotlin.jvm.internal.K.p(str3, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID);
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.getUserAccountInfoByLToken$passport_sdk_release(str, str2, str3, iCommonCallback, z);
    }

    public final boolean isAuthConfirmed(@D60.m java.lang.String str) {
        return com.mihoyo.platform.account.sdk.login.auth.AuthCaller.INSTANCE.isAuthConfirmed(str);
    }

    public final boolean isNewQRCode(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "url");
        return com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager.INSTANCE.isSupportQRCode$passport_sdk_release(str);
    }

    public final void login(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.COLUMN_USERNAME);
        kotlin.jvm.internal.K.p(str2, "password");
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.login(activity, str, str2, iLoginCallback);
    }

    public final void loginByAuthTicket(@D60.l android.app.Activity activity, @D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        com.mihoyo.platform.account.sdk.login.auth.AuthCaller.INSTANCE.loginByAuthTicket(activity, str, str2, iLoginCallback);
    }

    public final void loginByGameToken(@D60.l android.app.Activity activity, int i, @D60.l java.lang.String str, @D60.m java.lang.Integer num, @D60.m java.lang.Integer num2, @D60.m java.lang.String str2, boolean z, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "gameToken");
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.loginByGameToken(activity, i, str, num, num2, str2, z, iLoginCallback);
    }

    @Ky.l(message = "米游社线上已不再使用")
    public final void loginBySToken(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.m java.lang.Integer num, @D60.m java.lang.Integer num2, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(str, "stuid");
        kotlin.jvm.internal.K.p(str2, "stoken");
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.loginBySToken(str, str2, num, num2, iLoginCallback);
    }

    @Ky.l(message = "请不要再使用本方法", replaceWith = @Ky.c0(expression = "Porte.loginCheck(activity, true, callback)", imports = {"com.mihoyo.platform.account.sdk.Porte"}))
    public final void loginCheck(@D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        com.mihoyo.platform.account.sdk.login.LoginManager.loginCheck$default(com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE, null, iLoginCallback, false, 4, null);
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.bean.Account loginCurrentAccount() {
        return com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
    }

    public final void loginFindPassword(@D60.l android.app.Activity activity, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginFindPasswordCallback iLoginFindPasswordCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.openFindPasswordWeb$default(com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE, activity, iLoginFindPasswordCallback, null, 4, null);
    }

    public final void loginSendPhoneCaptcha(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.m com.mihoyo.platform.account.sdk.callback.ISendCaptchaCallback iSendCaptchaCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "areaCode");
        kotlin.jvm.internal.K.p(str2, "phoneNumber");
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.loginSendPhoneCaptcha(activity, str, str2, iSendCaptchaCallback);
    }

    public final void loginSwitch(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID);
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.loginSwitch(activity, str, iLoginCallback);
    }

    public final void logout(@D60.m com.mihoyo.platform.account.sdk.callback.ILogoutCallback iLogoutCallback, boolean z) {
        if (z) {
            logout(com.mihoyo.platform.account.sdk.constant.LogoutType.SERVER, com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release(), iLogoutCallback);
        } else {
            logout(com.mihoyo.platform.account.sdk.constant.LogoutType.GAME_LOGOUT, null, iLogoutCallback);
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportLogoutFinishSucceed();
        }
    }

    public final void onActivityResult(@D60.l android.app.Activity activity, int i, int i2) {
        kotlin.jvm.internal.K.p(activity, "activity");
        com.mihoyo.platform.utilities.permissions.XPermissionUtils.INSTANCE.onActivityResult(activity, i, i2, null);
    }

    public final void onRequestPermissionsResult(@D60.l android.app.Activity activity, int i, @D60.m java.lang.String[] strArr, @D60.m int[] iArr) {
        kotlin.jvm.internal.K.p(activity, "activity");
        com.mihoyo.platform.utilities.permissions.XPermissionUtils.INSTANCE.onRequestPermissionsResult(activity, i, strArr, iArr);
    }

    public final void oneKeyLogin(@D60.l android.app.Activity activity, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.oneKeyLogin(activity, iLoginCallback);
    }

    public final void oneKeyLoginGetPhone(@D60.m com.mihoyo.platform.account.sdk.callback.IOneKeyLoginGetPhoneCallback iOneKeyLoginGetPhoneCallback, int i) {
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.oneKeyLoginGetPhone(iOneKeyLoginGetPhoneCallback, i);
    }

    public final void openAccountAppealWeb(@D60.l android.app.Activity activity) {
        kotlin.jvm.internal.K.p(activity, "activity");
        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.openAccountAppealWeb(activity);
    }

    public final void openIdentityVerifyWeb(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "actionTicket");
        kotlin.jvm.internal.K.p(str2, "actionType");
        kotlin.jvm.internal.K.p(iRiskVerifyCallback, Mt.a.b);
        com.mihoyo.platform.account.sdk.risk.web.RiskWebHelper.INSTANCE.openAuthWeb(activity, str, str2, iRiskVerifyCallback);
    }

    public final int openMYSAuth(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "authKey");
        kotlin.jvm.internal.K.p(str2, "packageName");
        kotlin.jvm.internal.K.p(str3, "appSign");
        kotlin.jvm.internal.K.p(str4, "bbsPackageName");
        kotlin.jvm.internal.K.p(str5, "bbsSupportMinVersion");
        return com.mihoyo.platform.account.sdk.login.auth.AuthCaller.INSTANCE.openMYSAuth(context, str, str2, str3, str4, str5);
    }

    public final void openUserCenter(@D60.l android.app.Activity activity, @D60.m com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback iUserCenterCallback, @D60.m java.lang.String str, boolean z) {
        kotlin.jvm.internal.K.p(activity, "activity");
        com.mihoyo.platform.account.sdk.usercenter.UserCenterWebHelper.INSTANCE.openWeb(activity, iUserCenterCallback, str, z);
    }

    public final void realName(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.m com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback, @D60.m java.lang.String str3) {
        kotlin.jvm.internal.K.p(str, "name");
        kotlin.jvm.internal.K.p(str2, y40.C1889e.s);
        com.mihoyo.platform.account.sdk.login.realname.RealNameManager.INSTANCE.realName(str, str2, iCommonCallback, str3);
    }

    @Ky.l(message = "新接入请勿使用本方法")
    public final void realPerson(@D60.l android.app.Activity activity, @D60.l com.mihoyo.platform.account.sdk.login.realperson.RealPersonType realPersonType, @D60.m com.mihoyo.platform.account.sdk.login.realperson.IPorteRealPersonCallback iPorteRealPersonCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(realPersonType, "type");
        com.mihoyo.platform.account.sdk.login.realperson.web.RealPersonWebHelper.INSTANCE.openWeb(activity, realPersonType.getValue(), iPorteRealPersonCallback);
    }

    public final void rebindRealName(@D60.l android.app.Activity activity, @D60.m com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback, @D60.m java.lang.String str) {
        kotlin.jvm.internal.K.p(activity, "activity");
        com.mihoyo.platform.account.sdk.login.realname.RealNameManager.INSTANCE.rebindRealName(activity, iCommonCallback, str);
    }

    public final void refreshAccount(@D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.refreshAccount(iLoginCallback);
    }

    public final void refreshCookieToken(@D60.m com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback, boolean z) {
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.getCookieTokenBySToken(iRefreshTokenCallback, z);
    }

    public final void refreshCookieTokenV1(@D60.m com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback, boolean z) {
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.getCookieTokenBySTokenV1(iRefreshTokenCallback, z);
    }

    public final void refreshLToken(@D60.m com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback) {
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.getLTokenBySToken(iRefreshTokenCallback);
    }

    public final void refreshLTokenV1(@D60.m com.mihoyo.platform.account.sdk.callback.IRefreshTokenCallback iRefreshTokenCallback) {
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.getLTokenBySTokenV1(iRefreshTokenCallback);
    }

    @Ky.l(message = "登录SDK已自行实现h5log上报，可以不再调用本方法")
    public final void registKibanaReport(@D60.l kotlin.jvm.functions.Function1<? super java.lang.String, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(function1, "kibanaInvoke");
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.registKibanaReport$passport_sdk_release(function1);
    }

    public final void registTracking(@D60.l lz.n<? super java.lang.Integer, ? super java.lang.Integer, ? super java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> nVar) {
        kotlin.jvm.internal.K.p(nVar, "trackInvoke");
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.registTracking(nVar);
    }

    public final void registerGeeVerifyEventListener(@D60.l com.mihoyo.platform.account.sdk.ui.IPorteGeeVerifyEventListener iPorteGeeVerifyEventListener) {
        kotlin.jvm.internal.K.p(iPorteGeeVerifyEventListener, "listener");
        com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.INSTANCE.registerGeeVerifyEventListener(iPorteGeeVerifyEventListener);
    }

    public final void registerLoginFlowErrorListener(@D60.l com.mihoyo.platform.account.sdk.callback.ILoginFlowErrorListener iLoginFlowErrorListener) {
        kotlin.jvm.internal.K.p(iLoginFlowErrorListener, "listener");
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.registerLoginFlowErrorListener(iLoginFlowErrorListener);
    }

    @Ky.l(message = "登录SDK已自行集成阿里实人认证SDK，可以不再调用本方法")
    public final void registerRPVerifyInvocation(@D60.l lz.n<? super android.content.Context, ? super java.lang.String, ? super com.mihoyo.platform.account.sdk.callback.IRealPersonCallback, Ky.N0> nVar) {
        kotlin.jvm.internal.K.p(nVar, "rpInvoke");
    }

    public final void setAutoTestEnable(boolean z) {
        com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.setAutoTest(z);
    }

    public final void setCurrentUserAvatar(@D60.l java.lang.String str) {
        com.mihoyo.platform.account.sdk.bean.Account accountLoginCurrentAccount;
        kotlin.jvm.internal.K.p(str, "url");
        if (str.length() == 0 || (accountLoginCurrentAccount = loginCurrentAccount()) == null) {
            return;
        }
        accountLoginCurrentAccount.setUserProfile(str);
        com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.saveAccount$passport_sdk_release(accountLoginCurrentAccount);
    }

    public final void setCurrentUserNickname(@D60.l java.lang.String str) {
        com.mihoyo.platform.account.sdk.bean.Account accountLoginCurrentAccount;
        kotlin.jvm.internal.K.p(str, "nickname");
        if (str.length() == 0 || (accountLoginCurrentAccount = loginCurrentAccount()) == null) {
            return;
        }
        accountLoginCurrentAccount.setNickName(str);
        com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.saveAccount$passport_sdk_release(accountLoginCurrentAccount);
    }

    public final void setDebugEnable(boolean z) {
        if (z) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.setAllowD(true);
            com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.setDebugEnable(true);
        }
    }

    public final void setLifeCycleId(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "id");
        com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.setLifecycleId(str);
    }

    public final void setup(@D60.l android.content.Context context, @D60.l com.mihoyo.platform.account.sdk.PorteConfig porteConfig) throws Ky.J, java.io.UnsupportedEncodingException {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(porteConfig, "config");
        android.content.Context applicationContext = context.getApplicationContext();
        com.combosdk.support.base.utils.CryptoUtils.init(applicationContext);
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        kotlin.jvm.internal.K.o(applicationContext, "appContext");
        porteInfo.setup(applicationContext, porteConfig);
        com.mihoyo.platform.account.sdk.db.AccountDao.INSTANCE.init(applicationContext);
        com.mihoyo.platform.account.sdk.report.db.ReportEventDao.INSTANCE.init(applicationContext);
        com.mihoyo.platform.account.sdk.utils.CryptoUtils.INSTANCE.initKeyset(applicationContext);
        com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.setup(applicationContext, porteConfig.getInitDeviceFP());
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.init();
        com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.initCustomModule$passport_sdk_release();
    }

    public final void actionTicket(@D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.m com.mihoyo.platform.account.sdk.callback.IGetActionCallback iGetActionCallback) {
        kotlin.jvm.internal.K.p(str, "actionType");
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.actionTicket(str, str2, new com.mihoyo.platform.account.sdk.Porte.AnonymousClass3(iGetActionCallback), new com.mihoyo.platform.account.sdk.Porte.AnonymousClass4(iGetActionCallback));
    }

    public final void createCrossToken(@D60.l java.lang.String str, boolean z, @D60.l com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback iCrossLoginCallback) {
        kotlin.jvm.internal.K.p(str, "baseUrl");
        kotlin.jvm.internal.K.p(iCrossLoginCallback, Mt.a.b);
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.createCrossToken(str, iCrossLoginCallback, z);
    }

    public final void login(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "areaCode");
        kotlin.jvm.internal.K.p(str2, "phoneNumber");
        kotlin.jvm.internal.K.p(str3, "phoneCaptcha");
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.login(activity, str, str2, str3, iLoginCallback);
    }

    public final void loginCheck(@D60.l android.app.Activity activity, boolean z, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.loginCheck(activity, iLoginCallback, z);
    }

    public final void realPerson(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.m com.mihoyo.platform.account.sdk.login.realperson.IPorteRealPersonCallback iPorteRealPersonCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "actionType");
        kotlin.jvm.internal.K.p(str2, "sceneType");
        com.mihoyo.platform.account.sdk.login.realperson.web.RealPersonWebHelper.INSTANCE.openWeb(activity, str, str2, iPorteRealPersonCallback);
    }

    public final void login(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID);
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.login(activity, str, iLoginCallback);
    }

    public final void logout(@D60.l com.mihoyo.platform.account.sdk.constant.LogoutType logoutType, @D60.m com.mihoyo.platform.account.sdk.bean.Account account, @D60.m com.mihoyo.platform.account.sdk.callback.ILogoutCallback iLogoutCallback) {
        kotlin.jvm.internal.K.p(logoutType, "type");
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.logout(logoutType, account, iLogoutCallback);
    }
}
