package com.mihoyo.platform.account.sdk.login;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface LoginApiService {

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B createActionTicketByToken$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createActionTicketByToken");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return loginApiService.createActionTicketByToken(map, str, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B createAuthTicket$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, java.lang.String str2, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAuthTicket");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return loginApiService.createAuthTicket(map, str, str2, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B createCrossLoginToken$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, java.lang.String str2, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createCrossLoginToken");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return loginApiService.createCrossLoginToken(map, str, str2, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B createCrossLoginTokenByGameToken$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, java.lang.String str2, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createCrossLoginTokenByGameToken");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return loginApiService.createCrossLoginTokenByGameToken(map, str, str2, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B exchangeToken$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exchangeToken");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return loginApiService.exchangeToken(map, str, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B getAuthLoginConfig$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAuthLoginConfig");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                str2 = "";
            }
            return loginApiService.getAuthLoginConfig(map, str, str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B getCookieAccountInfoBySToken$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCookieAccountInfoBySToken");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return loginApiService.getCookieAccountInfoBySToken(map, str, str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B getLTokenBySToken$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLTokenBySToken");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return loginApiService.getLTokenBySToken(map, str, str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B getSwitchStatus$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, java.lang.String str2, java.lang.Integer num, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSwitchStatus");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                str2 = "";
            }
            return loginApiService.getSwitchStatus(map, str, str2, num);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B getTokenByGameToken$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTokenByGameToken");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return loginApiService.getTokenByGameToken(map, str, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B getTokenBySToken$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTokenBySToken");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 4) != 0) {
                str2 = "";
            }
            return loginApiService.getTokenBySToken(map, str, str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B getUserAccountInfoByCookieToken$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUserAccountInfoByCookieToken");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return loginApiService.getUserAccountInfoByCookieToken(map, str, str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B getUserAccountInfoByLToken$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUserAccountInfoByLToken");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return loginApiService.getUserAccountInfoByLToken(map, str, str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B getUserInfo$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUserInfo");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return loginApiService.getUserInfo(map, str, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B loginByAuthTicket$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loginByAuthTicket");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return loginApiService.loginByAuthTicket(map, str, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B loginByFlash$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loginByFlash");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return loginApiService.loginByFlash(map, str, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B loginByMobileCaptcha$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loginByMobileCaptcha");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return loginApiService.loginByMobileCaptcha(map, str, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B loginByPassword$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, java.lang.String str2, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loginByPassword");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                str2 = "";
            }
            return loginApiService.loginByPassword(map, str, str2, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B loginVerify$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loginVerify");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return loginApiService.loginVerify(map, str, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B logout$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logout");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return loginApiService.logout(map, str, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B preCheck$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: preCheck");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return loginApiService.preCheck(map, str, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B reactivateAccount$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reactivateAccount");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return loginApiService.reactivateAccount(map, str, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B sendLoginCaptcha$default(com.mihoyo.platform.account.sdk.login.LoginApiService loginApiService, java.util.Map map, java.lang.String str, java.lang.String str2, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendLoginCaptcha");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                str2 = "";
            }
            return loginApiService.sendLoginCaptcha(map, str, str2, f);
        }
    }

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-verifier/app/createActionTicketByToken")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>> createActionTicketByToken(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-verifier/app/createAuthTicket")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.AuthTicketEntity>> createAuthTicket(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.i("Cookie") java.lang.String str2, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-session/app/createCrossLoginToken")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.CrossLoginTokenEntity>> createCrossLoginToken(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.i("Cookie") java.lang.String str2, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-session/app/createCrossLoginTokenByGameToken")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.CrossLoginTokenEntity>> createCrossLoginTokenByGameToken(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.i("Cookie") java.lang.String str2, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-session/app/exchange")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.TokenExchangeEntity>> exchangeToken(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @D60.l
    @a70.f("account/ma-cn-passport/passport/getAuthLoginConfig")
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.AuthLoginEntity>> getAuthLoginConfig(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.m @a70.t("authorize_key") java.lang.String str2);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @D60.l
    @a70.f("account/auth/api/getCookieAccountInfoBySToken")
    Wx.B<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetCookieTokenEntity>>> getCookieAccountInfoBySToken(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.i("Cookie") java.lang.String str2);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @D60.l
    @a70.f("account/auth/api/getLTokenBySToken")
    Wx.B<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetLTokenEntity>>> getLTokenBySToken(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.i("Cookie") java.lang.String str2);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @D60.l
    @a70.f("account/ma-cn-passport/passport/getSwitchStatus")
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.SwitchStatusEntity>> getSwitchStatus(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.m @a70.t("app_id") java.lang.String str2, @D60.m @a70.t("platform") java.lang.Integer num);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-session/app/getTokenByGameToken")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetTokenByOldTokenEntity>> getTokenByGameToken(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-session/app/getTokenBySToken")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetTokenByOldTokenEntity>> getTokenBySToken(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.l @a70.i("Cookie") java.lang.String str, @D60.m @a70.i("DS") java.lang.String str2);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-session/web/verifyCookieToken")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>> getUserAccountInfoByCookieToken(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.i("Cookie") java.lang.String str2);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-session/web/verifyLtoken")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>> getUserAccountInfoByLToken(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.i("Cookie") java.lang.String str2);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-session/app/getUserInfo")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.VerifyUserInfoEntity>> getUserInfo(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-passport/app/loginByAuthTicket")
    @D60.l
    Wx.B<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>> loginByAuthTicket(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-passport/app/loginByFlash")
    @D60.l
    Wx.B<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>> loginByFlash(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-passport/app/loginByMobileCaptcha")
    @D60.l
    Wx.B<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>> loginByMobileCaptcha(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-passport/app/loginByPassword")
    @D60.l
    Wx.B<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>> loginByPassword(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("x-rpc-aigis") java.lang.String str, @D60.m @a70.i("DS") java.lang.String str2, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-session/app/verify")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginVerifyEntity>> loginVerify(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-session/app/logout")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>> logout(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("common/aigis/api/preCheck")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity>> preCheck(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-passport/app/reactivateAccount")
    @D60.l
    Wx.B<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>> reactivateAccount(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-verifier/verifier/createLoginCaptcha")
    @D60.l
    Wx.B<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.SendCaptchaEntity>>> sendLoginCaptcha(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("x-rpc-aigis") java.lang.String str, @D60.m @a70.i("DS") java.lang.String str2, @D60.l @a70.a Q10.F f);
}
