package com.mihoyo.platform.account.sdk.risk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface RiskApiService {

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B checkRiskVerified$default(com.mihoyo.platform.account.sdk.risk.RiskApiService riskApiService, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkRiskVerified");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return riskApiService.checkRiskVerified(map, str, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B checkSmartCaptcha$default(com.mihoyo.platform.account.sdk.risk.RiskApiService riskApiService, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkSmartCaptcha");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return riskApiService.checkSmartCaptcha(map, str, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B createBySmartCaptchaTicket$default(com.mihoyo.platform.account.sdk.risk.RiskApiService riskApiService, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createBySmartCaptchaTicket");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return riskApiService.createBySmartCaptchaTicket(map, str, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B markRiskAction$default(com.mihoyo.platform.account.sdk.risk.RiskApiService riskApiService, java.util.Map map, java.lang.String str, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: markRiskAction");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return riskApiService.markRiskAction(map, str, f);
        }
    }

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-passport/app/checkRiskVerified")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.LoginEntity>> checkRiskVerified(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("common/aigis/api/checkSmartCaptcha")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>> checkSmartCaptcha(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("common/aigis/api/createBySmartCaptchaTicket")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity>> createBySmartCaptchaTicket(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-passport/passport/markRiskAction")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>> markRiskAction(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.a Q10.F f);
}
