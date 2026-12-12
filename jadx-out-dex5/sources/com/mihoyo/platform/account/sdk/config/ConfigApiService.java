package com.mihoyo.platform.account.sdk.config;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface ConfigApiService {

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B getBoxConfig$default(com.mihoyo.platform.account.sdk.config.ConfigApiService configApiService, java.util.Map map, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBoxConfig");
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
            return configApiService.getBoxConfig(map, str, str2);
        }
    }

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @D60.l
    @a70.f("combo/box/api/config/porte-cn/porte")
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>> getBoxConfig(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.t("app_id") java.lang.String str, @D60.m @a70.t("client_type") java.lang.String str2);
}
