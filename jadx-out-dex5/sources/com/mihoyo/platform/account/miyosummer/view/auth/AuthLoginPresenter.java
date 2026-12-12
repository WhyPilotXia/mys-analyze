package com.mihoyo.platform.account.miyosummer.view.auth;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class AuthLoginPresenter extends com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter {
    public /* synthetic */ AuthLoginPresenter(androidx.fragment.app.FragmentActivity fragmentActivity, com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener iLoginStateListener, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, (i & 2) != 0 ? null : iLoginStateListener);
    }

    public final void login(@D60.l final com.mihoyo.platform.account.sdk.bean.GameAuthInfo gameAuthInfo) {
        kotlin.jvm.internal.K.p(gameAuthInfo, "authInfo");
        com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener listener = getListener();
        if (listener != null) {
            listener.onLoginStart();
        }
        com.mihoyo.platform.account.sdk.Porte.INSTANCE.createAuthTicket(gameAuthInfo, new com.mihoyo.platform.account.sdk.callback.IActionTicketCallback() { // from class: com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginPresenter.login.1
            @Override // com.mihoyo.platform.account.sdk.callback.IActionTicketCallback
            public void onFailed(int i, @D60.l java.lang.String str) {
                kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener listener2 = com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginPresenter.this.getListener();
                if (listener2 != null) {
                    listener2.onLoginEnd();
                }
                com.mihoyo.platform.account.sdk.report.PorteUITracking porteUITracking = com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE;
                int stage = com.mihoyo.platform.account.sdk.constant.AuthLoginStage.AUTH_REQUEST_FAILED.getStage();
                java.lang.String appName = gameAuthInfo.getAppName();
                if (appName == null) {
                    appName = "";
                }
                porteUITracking.reportAuthLogin(stage, Ny.o0.M(new Ky.V[]{Ky.r0.a("appName", appName)}));
                com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE.showToast(com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginPresenter.this.getActivity(), str);
            }

            @Override // com.mihoyo.platform.account.sdk.callback.IActionTicketCallback
            public void onSuccess(@D60.l java.lang.String str) {
                kotlin.jvm.internal.K.p(str, "ticket");
                com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener listener2 = com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginPresenter.this.getListener();
                if (listener2 != null) {
                    listener2.onLoginEnd();
                }
                com.mihoyo.platform.account.sdk.report.PorteUITracking porteUITracking = com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE;
                int stage = com.mihoyo.platform.account.sdk.constant.AuthLoginStage.AUTH_REQUEST_SUCCEED.getStage();
                Ky.V vA = Ky.r0.a("ticket", str);
                java.lang.String appName = gameAuthInfo.getAppName();
                if (appName == null) {
                    appName = "";
                }
                porteUITracking.reportAuthLogin(stage, Ny.o0.M(new Ky.V[]{vA, Ky.r0.a("appName", appName)}));
                com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.Companion companion = com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.Companion;
                companion.authFinish$mys_release(com.mihoyo.platform.account.sdk.Porte.INSTANCE.loginCurrentAccount());
                com.mihoyo.platform.account.miyosummer.PorteAuthManager porteAuthManager = com.mihoyo.platform.account.miyosummer.PorteAuthManager.INSTANCE;
                androidx.fragment.app.FragmentActivity activity = com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginPresenter.this.getActivity();
                java.lang.String mysNickName$mys_release = companion.getMysNickName$mys_release();
                porteAuthManager.backToGame$mys_release(activity, 0, str, mysNickName$mys_release != null ? mysNickName$mys_release : "");
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthLoginPresenter(@D60.l androidx.fragment.app.FragmentActivity fragmentActivity, @D60.m com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener iLoginStateListener) {
        super(fragmentActivity, iLoginStateListener);
        kotlin.jvm.internal.K.p(fragmentActivity, "activity");
    }
}
