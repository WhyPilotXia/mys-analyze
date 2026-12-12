package com.mihoyo.platform.account.sdk.login.tap;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface TapLoginApiServices {

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B createThirdpartyBindMobileActionTicket$default(com.mihoyo.platform.account.sdk.login.tap.TapLoginApiServices tapLoginApiServices, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createThirdpartyBindMobileActionTicket");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return tapLoginApiServices.createThirdpartyBindMobileActionTicket(map, str, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B loginByThirdparty$default(com.mihoyo.platform.account.sdk.login.tap.TapLoginApiServices tapLoginApiServices, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loginByThirdparty");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return tapLoginApiServices.loginByThirdparty(map, str, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B loginByThirdpartyBindMobileTicket$default(com.mihoyo.platform.account.sdk.login.tap.TapLoginApiServices tapLoginApiServices, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loginByThirdpartyBindMobileTicket");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return tapLoginApiServices.loginByThirdpartyBindMobileTicket(map, str, f);
        }
    }

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-verifier/verifier/createThirdpartyBindMobileActionTicket")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.tap.TapActionTicketEntity>> createThirdpartyBindMobileActionTicket(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-passport/app/loginByThirdparty")
    @D60.l
    Wx.B<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>> loginByThirdparty(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-passport/app/loginByThirdpartyBindMobileTicket")
    @D60.l
    Wx.B<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>> loginByThirdpartyBindMobileTicket(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);
}
