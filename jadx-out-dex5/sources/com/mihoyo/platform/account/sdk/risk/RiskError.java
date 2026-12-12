package com.mihoyo.platform.account.sdk.risk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum RiskError {
    UNINIT(-21001),
    INVOKE_PARAM_INVALIED(-21002),
    REQUEST_GEETEST_PARAM_ERROR(-21004),
    GEETEST_CANCEL(-21005),
    GEETEST_ERROR(-21006),
    VERIFY_GEETEST_RESULT_ERROR(-21007),
    WEB_CANCEL(-21008),
    WEB_ERROR(-21009),
    RISK_CHECK_VERIFIED_PARAM_ERROR(-21101),
    RISK_RESPONSE_RET_ERROR(-21102),
    RISK_CHECK_VERIFIED_NET_ERROR(-21103);

    private final int type;

    RiskError(int i) {
        this.type = i;
    }

    public final int getType() {
        return this.type;
    }
}
