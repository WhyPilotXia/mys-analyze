package com.mihoyo.platform.account.miyosummer.view.auth;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class AuthLoadingFragment extends com.mihoyo.platform.account.miyosummer.view.common.LoadingFragment {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.auth.AuthLoadingFragment.Companion Companion = new com.mihoyo.platform.account.miyosummer.view.auth.AuthLoadingFragment.Companion(null);

    @D60.l
    private static final java.lang.String TAG = "AuthLoadingFragment";

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final java.lang.String getTAG() {
            return com.mihoyo.platform.account.miyosummer.view.auth.AuthLoadingFragment.TAG;
        }

        @kz.n
        @D60.l
        public final com.mihoyo.platform.account.miyosummer.view.auth.AuthLoadingFragment newInstance() {
            return new com.mihoyo.platform.account.miyosummer.view.auth.AuthLoadingFragment();
        }

        private Companion() {
        }
    }

    @kz.n
    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.auth.AuthLoadingFragment newInstance() {
        return Companion.newInstance();
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.common.LoadingFragment
    public void startLoading() {
        com.mihoyo.platform.account.sdk.bean.GameAuthInfo authInfo$mys_release = com.mihoyo.platform.account.miyosummer.PorteAuthManager.INSTANCE.getAuthInfo$mys_release();
        if (authInfo$mys_release == null) {
            com.mihoyo.platform.account.miyosummer.view.auth.IAuthViewSwitchListener switchListener$mys_release = com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.Companion.getSwitchListener$mys_release();
            if (switchListener$mys_release != null) {
                switchListener$mys_release.onConfigError(com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("mys", "auth_get_config", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, "-99"), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, "authInfo is null")}));
            return;
        }
        try {
            java.lang.String authKey = authInfo$mys_release.getAuthKey();
            if (authKey != null) {
                com.mihoyo.platform.account.sdk.Porte.INSTANCE.getAuthLoginConfig(authKey, new com.mihoyo.platform.account.miyosummer.view.auth.AuthLoadingFragment$startLoading$1$1(authKey));
            }
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.miyosummer.view.auth.IAuthViewSwitchListener switchListener$mys_release2 = com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.Companion.getSwitchListener$mys_release();
            if (switchListener$mys_release2 != null) {
                switchListener$mys_release2.onConfigError(com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP);
            }
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("mys", "auth_get_config", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, "-99"), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, e.getMessage())}));
        }
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.common.LoadingFragment
    public void userClose() {
        com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.Companion.authFinish$mys_release(com.mihoyo.platform.account.sdk.Porte.INSTANCE.loginCurrentAccount());
        android.app.Activity baseActivity = getBaseActivity();
        if (baseActivity == null) {
            return;
        }
        com.mihoyo.platform.account.miyosummer.PorteAuthManager.INSTANCE.backToGame$mys_release(baseActivity, -1, null, null);
    }
}
