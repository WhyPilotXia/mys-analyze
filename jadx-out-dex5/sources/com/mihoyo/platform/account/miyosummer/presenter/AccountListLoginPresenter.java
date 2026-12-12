package com.mihoyo.platform.account.miyosummer.presenter;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class AccountListLoginPresenter extends com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter {
    public /* synthetic */ AccountListLoginPresenter(androidx.fragment.app.FragmentActivity fragmentActivity, com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener iLoginStateListener, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, (i & 2) != 0 ? null : iLoginStateListener);
    }

    public final void login(@D60.l final com.mihoyo.platform.account.sdk.bean.Account account) {
        kotlin.jvm.internal.K.p(account, com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT);
        com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener listener = getListener();
        if (listener != null) {
            listener.onLoginStart();
        }
        com.mihoyo.platform.account.sdk.Porte porte = com.mihoyo.platform.account.sdk.Porte.INSTANCE;
        androidx.fragment.app.FragmentActivity activity = getActivity();
        java.lang.String aid = account.getAid();
        if (aid == null) {
            aid = "";
        }
        porte.loginSwitch(activity, aid, new com.mihoyo.platform.account.sdk.callback.ILoginCallback() { // from class: com.mihoyo.platform.account.miyosummer.presenter.AccountListLoginPresenter.login.1
            @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
            public void onAuthLoginEnd(@D60.m com.mihoyo.platform.account.sdk.bean.Account account2) {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback.DefaultImpls.onAuthLoginEnd(this, account2);
            }

            @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
            public void onCancel(int i) {
                com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener listener2 = com.mihoyo.platform.account.miyosummer.presenter.AccountListLoginPresenter.this.getListener();
                if (listener2 != null) {
                    listener2.onLoginEnd();
                }
                com.mihoyo.platform.account.sdk.callback.ILoginCallback loginCallback$mys_release = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getLoginCallback$mys_release();
                if (loginCallback$mys_release != null) {
                    loginCallback$mys_release.onCancel(i);
                }
            }

            @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
            public void onClose(int i) {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback.DefaultImpls.onClose(this, i);
            }

            @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
            public void onFailed(int i, @D60.l java.lang.String str) {
                kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                com.mihoyo.platform.account.miyosummer.report.MysReportUtils mysReportUtils = com.mihoyo.platform.account.miyosummer.report.MysReportUtils.INSTANCE;
                int stage = com.mihoyo.platform.account.miyosummer.constant.AccountListStage.SWITCH_ACCOUNT_FAILED.getStage();
                java.lang.String aid2 = account.getAid();
                if (aid2 == null) {
                    aid2 = "";
                }
                mysReportUtils.reportAccountListLogin(stage, Ny.o0.M(new Ky.V[]{Ky.r0.a("chosen_account_id", aid2)}));
                com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener listener2 = com.mihoyo.platform.account.miyosummer.presenter.AccountListLoginPresenter.this.getListener();
                if (listener2 != null) {
                    listener2.onLoginEnd();
                }
                com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE.showToast(com.mihoyo.platform.account.miyosummer.presenter.AccountListLoginPresenter.this.getActivity(), str.length() == 0 ? "登录态失效，请重新登录" : str);
                if (i == -100) {
                    if (com.mihoyo.platform.account.miyosummer.view.config.SwitchManager.INSTANCE.hasSmsLogin()) {
                        com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
                        if (switchTabListener != null) {
                            switchTabListener.onPhonelogin();
                        }
                    } else {
                        com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener2 = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
                        if (switchTabListener2 != null) {
                            switchTabListener2.onAccountLogin();
                        }
                    }
                }
                com.mihoyo.platform.account.sdk.callback.ILoginCallback loginCallback$mys_release = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getLoginCallback$mys_release();
                if (loginCallback$mys_release != null) {
                    loginCallback$mys_release.onFailed(i, str);
                }
            }

            @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
            public void onSuccess(@D60.m com.mihoyo.platform.account.sdk.bean.Account account2) {
                java.lang.String aid2;
                com.mihoyo.platform.account.miyosummer.report.MysReportUtils mysReportUtils = com.mihoyo.platform.account.miyosummer.report.MysReportUtils.INSTANCE;
                int stage = com.mihoyo.platform.account.miyosummer.constant.AccountListStage.SWITCH_ACCOUNT_SUCCEED.getStage();
                if (account2 == null || (aid2 = account2.getAid()) == null) {
                    aid2 = "";
                }
                mysReportUtils.reportAccountListLogin(stage, Ny.o0.M(new Ky.V[]{Ky.r0.a("chosen_account_id", aid2)}));
                com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener listener2 = com.mihoyo.platform.account.miyosummer.presenter.AccountListLoginPresenter.this.getListener();
                if (listener2 != null) {
                    listener2.onLoginEnd();
                }
                com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE.clearWebTokensV1();
                com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion companion = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion;
                companion.close();
                com.mihoyo.platform.account.sdk.callback.ILoginCallback loginCallback$mys_release = companion.getLoginCallback$mys_release();
                if (loginCallback$mys_release != null) {
                    loginCallback$mys_release.onSuccess(account2);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountListLoginPresenter(@D60.l androidx.fragment.app.FragmentActivity fragmentActivity, @D60.m com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener iLoginStateListener) {
        super(fragmentActivity, iLoginStateListener);
        kotlin.jvm.internal.K.p(fragmentActivity, "activity");
    }
}
