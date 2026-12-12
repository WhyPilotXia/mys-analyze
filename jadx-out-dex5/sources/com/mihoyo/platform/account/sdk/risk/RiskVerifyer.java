package com.mihoyo.platform.account.sdk.risk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RiskVerifyer {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.risk.RiskVerifyer INSTANCE = new com.mihoyo.platform.account.sdk.risk.RiskVerifyer();

    private RiskVerifyer() {
    }

    @D60.l
    public final java.lang.String getDeviceFp() {
        return com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.getDeviceFp();
    }

    @Ky.l(message = "本方法废弃, 调用Porte.setup即可", replaceWith = @Ky.c0(expression = "Porte.setup(context, config)", imports = {}))
    public final void setup(@D60.l android.content.Context context) throws Ky.J {
        kotlin.jvm.internal.K.p(context, "context");
        com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.setup(context, true);
    }

    public final void startBindPhone(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.l com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback, @D60.m java.lang.String str2, @D60.m java.lang.String str3) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "actionType");
        kotlin.jvm.internal.K.p(iRiskVerifyCallback, Mt.a.b);
        com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.startBindMobile(activity, str, iRiskVerifyCallback, str2, str3);
    }

    public final void startVerify(@D60.l android.app.Activity activity, @D60.l com.mihoyo.platform.account.sdk.risk.VerifyType verifyType, @D60.l java.lang.String str, @D60.l com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(verifyType, "verifyType");
        kotlin.jvm.internal.K.p(str, "ticket");
        kotlin.jvm.internal.K.p(iRiskVerifyCallback, Mt.a.b);
        com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.startVerify(activity, verifyType.getType(), str, iRiskVerifyCallback);
    }
}
