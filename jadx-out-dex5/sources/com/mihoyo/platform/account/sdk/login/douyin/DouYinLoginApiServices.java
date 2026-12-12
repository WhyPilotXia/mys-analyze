package com.mihoyo.platform.account.sdk.login.douyin;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface DouYinLoginApiServices {

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B getGameCodeByDouYinCloud$default(com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginApiServices douYinLoginApiServices, java.util.Map map, java.lang.String str, java.lang.String str2, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGameCodeByDouYinCloud");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return douYinLoginApiServices.getGameCodeByDouYinCloud(map, str, str2, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B loginByDouYinFlash$default(com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginApiServices douYinLoginApiServices, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loginByDouYinFlash");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return douYinLoginApiServices.loginByDouYinFlash(map, str, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B preLoginByDouYinFlash$default(com.mihoyo.platform.account.sdk.login.douyin.DouYinLoginApiServices douYinLoginApiServices, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: preLoginByDouYinFlash");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return douYinLoginApiServices.preLoginByDouYinFlash(map, str, f);
        }
    }

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-passport/app/getGameCodeByDouyinCloud")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GetGameCodeByDouyinEntity>> getGameCodeByDouYinCloud(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.i("Cookie") java.lang.String str2, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-passport/app/loginByDouyinFlash")
    @D60.l
    Wx.B<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>>> loginByDouYinFlash(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-passport/app/preLoginByDouyinFlash")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.PreLoginDouYinEntity>> preLoginByDouYinFlash(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);
}
