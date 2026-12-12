package com.mihoyo.platform.account.sdk.login;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LoginManager$getUserAccountInfoByCookieToken$2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
    final /* synthetic */ com.mihoyo.platform.account.sdk.callback.ICommonCallback $callback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginManager$getUserAccountInfoByCookieToken$2(com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback) {
        super(1);
        this.$callback = iCommonCallback;
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((java.lang.Throwable) obj);
        return Ky.N0.a;
    }

    public final void invoke(@D60.l java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(th, "it");
        th.printStackTrace();
        com.mihoyo.platform.account.sdk.callback.ICommonCallback iCommonCallback = this.$callback;
        if (iCommonCallback != null) {
            iCommonCallback.onFailed(-1, com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
        }
    }
}
