package com.mihoyo.platform.account.sdk.login;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LoginManager$logoutServer$2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
    final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ILogoutCallback $callback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginManager$logoutServer$2(com.mihoyo.platform.account.sdk.callback.ILogoutCallback iLogoutCallback) {
        super(1);
        this.$callback = iLogoutCallback;
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((java.lang.Throwable) obj);
        return Ky.N0.a;
    }

    public final void invoke(@D60.l java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(th, "it");
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarmLocalNetworkError("logout", th.getMessage());
        com.mihoyo.platform.account.sdk.callback.ILogoutCallback iLogoutCallback = this.$callback;
        if (iLogoutCallback != null) {
            iLogoutCallback.onFailed(com.mihoyo.platform.account.sdk.network.CommonResponse.Companion.clientNetErrCode(th), com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
        }
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportLogoutFinishFailed();
    }
}
