package com.mihoyo.platform.account.miyosummer.view.auth;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class AuthLoadingFragment$startLoading$1$1 extends kotlin.jvm.internal.M implements lz.p<java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, Ky.N0> {
    final /* synthetic */ java.lang.String $authKey;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthLoadingFragment$startLoading$1$1(java.lang.String str) {
        super(5);
        this.$authKey = str;
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3, java.lang.Object obj4, java.lang.Object obj5) {
        invoke(((java.lang.Number) obj).intValue(), (java.lang.String) obj2, (java.lang.String) obj3, (java.lang.String) obj4, (java.lang.String) obj5);
        return Ky.N0.a;
    }

    public final void invoke(int i, @D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4) {
        if (i != 0) {
            com.mihoyo.platform.account.miyosummer.view.auth.IAuthViewSwitchListener switchListener$mys_release = com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.Companion.getSwitchListener$mys_release();
            if (switchListener$mys_release != null) {
                switchListener$mys_release.onConfigError(str);
            }
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("mys", "auth_get_config", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, java.lang.String.valueOf(i)), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, str)}));
            return;
        }
        com.mihoyo.platform.account.miyosummer.PorteAuthManager.INSTANCE.setAuthGameInfo$mys_release(this.$authKey, str2, str3);
        com.mihoyo.platform.account.miyosummer.view.auth.IAuthViewSwitchListener switchListener$mys_release2 = com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.Companion.getSwitchListener$mys_release();
        if (switchListener$mys_release2 != null) {
            switchListener$mys_release2.onConfigReady(str3, str4);
        }
    }
}
