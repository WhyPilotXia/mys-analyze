package com.mihoyo.platform.account.sdk.login.qr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface QRLoginApiService {

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B cancelQRLogin$default(com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService qRLoginApiService, java.util.Map map, java.lang.String str, java.lang.String str2, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancelQRLogin");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return qRLoginApiService.cancelQRLogin(map, str, str2, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B confirmQRLogin$default(com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService qRLoginApiService, java.util.Map map, java.lang.String str, java.lang.String str2, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: confirmQRLogin");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return qRLoginApiService.confirmQRLogin(map, str, str2, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B pandaQRScan$default(com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService qRLoginApiService, java.util.Map map, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pandaQRScan");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            return qRLoginApiService.pandaQRScan(map, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wx.B scanQRLogin$default(com.mihoyo.platform.account.sdk.login.qr.QRLoginApiService qRLoginApiService, java.util.Map map, java.lang.String str, java.lang.String str2, Q10.F f, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scanQRLogin");
            }
            if ((i & 1) != 0) {
                map = com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader();
            }
            if ((i & 2) != 0) {
                str = "";
            }
            return qRLoginApiService.scanQRLogin(map, str, str2, f);
        }
    }

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-passport/app/cancelQRLogin")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>> cancelQRLogin(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.i("Cookie") java.lang.String str2, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-passport/app/confirmQRLogin")
    @D60.l
    Wx.B<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>>> confirmQRLogin(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.i("Cookie") java.lang.String str2, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("combo/panda/qrcode/scan")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.qr.PandaScanEntity>> pandaQRScan(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.l @a70.a Q10.F f);

    @a70.k({"Content-Type: application/json", "Accept: application/json"})
    @a70.o("account/ma-cn-passport/app/scanQRLogin")
    @D60.l
    Wx.B<com.mihoyo.platform.account.sdk.network.CommonResponse<com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity>> scanQRLogin(@D60.l @a70.j java.util.Map<java.lang.String, java.lang.String> map, @D60.m @a70.i("DS") java.lang.String str, @D60.l @a70.i("Cookie") java.lang.String str2, @D60.l @a70.a Q10.F f);
}
