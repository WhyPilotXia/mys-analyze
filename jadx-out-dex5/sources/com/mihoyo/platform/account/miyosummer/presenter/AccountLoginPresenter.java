package com.mihoyo.platform.account.miyosummer.presenter;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class AccountLoginPresenter extends com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter {

    @D60.m
    private final com.mihoyo.platform.account.miyosummer.presenter.IAccountLoginStateListener accountLoginListener;

    public /* synthetic */ AccountLoginPresenter(androidx.fragment.app.FragmentActivity fragmentActivity, com.mihoyo.platform.account.miyosummer.presenter.IAccountLoginStateListener iAccountLoginStateListener, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, (i & 2) != 0 ? null : iAccountLoginStateListener);
    }

    @D60.m
    public final com.mihoyo.platform.account.miyosummer.presenter.IAccountLoginStateListener getAccountLoginListener() {
        return this.accountLoginListener;
    }

    public final void login(@D60.l final java.lang.String str, @D60.l final java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.COLUMN_USERNAME);
        kotlin.jvm.internal.K.p(str2, "password");
        com.mihoyo.platform.account.miyosummer.presenter.IAccountLoginStateListener iAccountLoginStateListener = this.accountLoginListener;
        if (iAccountLoginStateListener != null) {
            iAccountLoginStateListener.onLoginStart();
        }
        com.mihoyo.platform.account.sdk.Porte.INSTANCE.login(getActivity(), str, str2, new com.mihoyo.platform.account.sdk.callback.ILoginCallback() { // from class: com.mihoyo.platform.account.miyosummer.presenter.AccountLoginPresenter.login.1
            @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
            public void onAuthLoginEnd(@D60.m com.mihoyo.platform.account.sdk.bean.Account account) {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback.DefaultImpls.onAuthLoginEnd(this, account);
            }

            @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
            public void onCancel(int i) {
                com.mihoyo.platform.account.miyosummer.presenter.IAccountLoginStateListener accountLoginListener = com.mihoyo.platform.account.miyosummer.presenter.AccountLoginPresenter.this.getAccountLoginListener();
                if (accountLoginListener != null) {
                    accountLoginListener.onLoginEnd();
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
            public void onFailed(int i, @D60.l java.lang.String str3) {
                kotlin.jvm.internal.K.p(str3, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                com.mihoyo.platform.account.miyosummer.presenter.IAccountLoginStateListener accountLoginListener = com.mihoyo.platform.account.miyosummer.presenter.AccountLoginPresenter.this.getAccountLoginListener();
                if (accountLoginListener != null) {
                    accountLoginListener.onLoginEnd();
                }
                if (i != -20083 && i != -20000) {
                    switch (i) {
                        case com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_REBIND_REALNAME_ERROR /* -20024 */:
                        case com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_REALNAME_ERROR /* -20023 */:
                            break;
                        case com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_RESET_PASSWORD_ERROR /* -20022 */:
                            com.mihoyo.platform.account.miyosummer.presenter.IAccountLoginStateListener accountLoginListener2 = com.mihoyo.platform.account.miyosummer.presenter.AccountLoginPresenter.this.getAccountLoginListener();
                            if (accountLoginListener2 != null) {
                                accountLoginListener2.onResetPassword(str3);
                            }
                            com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE.showToast(com.mihoyo.platform.account.miyosummer.presenter.AccountLoginPresenter.this.getActivity(), com.mihoyo.platform.account.sdk.constant.Tips.LOGIN_CHANGE_PWD_SUCCEED);
                            break;
                        default:
                            com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE.showToast(com.mihoyo.platform.account.miyosummer.presenter.AccountLoginPresenter.this.getActivity(), str3);
                            break;
                    }
                }
                com.mihoyo.platform.account.sdk.callback.ILoginCallback loginCallback$mys_release = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getLoginCallback$mys_release();
                if (loginCallback$mys_release != null) {
                    loginCallback$mys_release.onFailed(i, str3);
                }
                com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportPwdLogin(com.mihoyo.platform.account.sdk.constant.PwdLoginStage.PWD_LOGIN_FAILED.getStage());
            }

            @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
            public void onSuccess(@D60.m com.mihoyo.platform.account.sdk.bean.Account account) {
                com.mihoyo.platform.account.miyosummer.presenter.IAccountLoginStateListener accountLoginListener = com.mihoyo.platform.account.miyosummer.presenter.AccountLoginPresenter.this.getAccountLoginListener();
                if (accountLoginListener != null) {
                    accountLoginListener.onLoginEnd();
                }
                com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportPwdLogin(com.mihoyo.platform.account.sdk.constant.PwdLoginStage.PWD_LOGIN_SUCCEED.getStage());
                com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE.clearWebTokensV1();
                com.mihoyo.platform.account.miyosummer.utils.SPUtils.INSTANCE.saveUserName(str);
                if (com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getDebugEnable()) {
                    com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDao.INSTANCE.saveOrUpdate(str, str2);
                }
                com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion companion = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion;
                companion.close();
                com.mihoyo.platform.account.sdk.callback.ILoginCallback loginCallback$mys_release = companion.getLoginCallback$mys_release();
                if (loginCallback$mys_release != null) {
                    loginCallback$mys_release.onSuccess(account);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountLoginPresenter(@D60.l androidx.fragment.app.FragmentActivity fragmentActivity, @D60.m com.mihoyo.platform.account.miyosummer.presenter.IAccountLoginStateListener iAccountLoginStateListener) {
        super(fragmentActivity, iAccountLoginStateListener);
        kotlin.jvm.internal.K.p(fragmentActivity, "activity");
        this.accountLoginListener = iAccountLoginStateListener;
    }
}
