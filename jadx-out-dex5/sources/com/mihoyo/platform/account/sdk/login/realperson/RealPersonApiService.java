package com.mihoyo.platform.account.sdk.login.realperson;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface RealPersonApiService {

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B getUserRealnameInfo$default(com.mihoyo.platform.account.sdk.login.realperson.RealPersonApiService realPersonApiService, java.util.Map map, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUserRealnameInfo");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return realPersonApiService.getUserRealnameInfo(map, str, str2);
        }
    }

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @D60.l
    @a70.f("account/ma-cn-passport/passport/getUserRealnameInfo")
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.realperson.RealnameInfoEntity>> getUserRealnameInfo(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.i("Cookie") java.lang.String str2);
}
