package Nt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum d {
    WECHAT("wechatpay"),
    ALIPAY(Mt.d.b),
    PCREDIT("pcredit"),
    UNIONPAU("unionpay"),
    QRPAY("virtual_dqr_pay");


    @D60.l
    private final java.lang.String value;

    d(java.lang.String str) {
        this.value = str;
    }

    @D60.l
    public final java.lang.String getValue() {
        return this.value;
    }
}
