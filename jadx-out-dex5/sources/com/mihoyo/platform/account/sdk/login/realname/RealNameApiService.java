package com.mihoyo.platform.account.sdk.login.realname;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface RealNameApiService {

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B addRealName$default(com.mihoyo.platform.account.sdk.login.realname.RealNameApiService realNameApiService, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRealName");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return realNameApiService.addRealName(map, str, f);
        }
    }

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-passport/passport/addRealname")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.realname.RealNameEntity>> addRealName(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);
}
