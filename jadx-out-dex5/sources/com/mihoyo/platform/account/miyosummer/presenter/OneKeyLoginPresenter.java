package com.mihoyo.platform.account.miyosummer.presenter;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class OneKeyLoginPresenter extends com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter {
    public /* synthetic */ OneKeyLoginPresenter(androidx.fragment.app.FragmentActivity fragmentActivity, com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener iLoginStateListener, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, (i & 2) != 0 ? null : iLoginStateListener);
    }

    public final void login() {
        com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener listener = getListener();
        if (listener != null) {
            listener.onLoginStart();
        }
        com.mihoyo.platform.account.sdk.Porte.INSTANCE.oneKeyLogin(getActivity(), new com.mihoyo.platform.account.sdk.callback.ILoginCallback() { // from class: com.mihoyo.platform.account.miyosummer.presenter.OneKeyLoginPresenter.login.1
            @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
            public void onAuthLoginEnd(@D60.m com.mihoyo.platform.account.sdk.bean.Account account) {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback.DefaultImpls.onAuthLoginEnd(this, account);
            }

            @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
            public void onCancel(int i) {
                com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener listener2 = com.mihoyo.platform.account.miyosummer.presenter.OneKeyLoginPresenter.this.getListener();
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
                com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener listener2 = com.mihoyo.platform.account.miyosummer.presenter.OneKeyLoginPresenter.this.getListener();
                if (listener2 != null) {
                    listener2.onLoginEnd();
                }
                if (i == -20080) {
                    com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE.showToast(com.mihoyo.platform.account.miyosummer.presenter.OneKeyLoginPresenter.this.getActivity(), str);
                    com.mihoyo.platform.account.sdk.callback.ILoginCallback loginCallback$mys_release = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getLoginCallback$mys_release();
                    if (loginCallback$mys_release != null) {
                        loginCallback$mys_release.onFailed(i, str);
                    }
                    return;
                }
                if (i == -3201) {
                    com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE.showToast(com.mihoyo.platform.account.miyosummer.presenter.OneKeyLoginPresenter.this.getActivity(), str);
                    com.mihoyo.platform.account.sdk.callback.ILoginCallback loginCallback$mys_release2 = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getLoginCallback$mys_release();
                    if (loginCallback$mys_release2 != null) {
                        loginCallback$mys_release2.onFailed(i, str);
                        return;
                    }
                    return;
                }
                switch (i) {
                    case com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_REBIND_REALNAME_ERROR /* -20024 */:
                    case com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_REALNAME_ERROR /* -20023 */:
                        com.mihoyo.platform.account.sdk.callback.ILoginCallback loginCallback$mys_release3 = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getLoginCallback$mys_release();
                        if (loginCallback$mys_release3 != null) {
                            loginCallback$mys_release3.onFailed(i, str);
                            break;
                        }
                        break;
                    case com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_RESET_PASSWORD_ERROR /* -20022 */:
                        com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE.showToast(com.mihoyo.platform.account.miyosummer.presenter.OneKeyLoginPresenter.this.getActivity(), com.mihoyo.platform.account.sdk.constant.Tips.LOGIN_CHANGE_PWD_SUCCEED);
                        com.mihoyo.platform.account.sdk.callback.ILoginCallback loginCallback$mys_release4 = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getLoginCallback$mys_release();
                        if (loginCallback$mys_release4 != null) {
                            loginCallback$mys_release4.onFailed(i, str);
                            break;
                        }
                        break;
                    default:
                        com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE.showToast(com.mihoyo.platform.account.miyosummer.presenter.OneKeyLoginPresenter.this.getActivity(), com.mihoyo.platform.account.sdk.constant.Tips.ONEKEY_LOGIN_GETPHONE_ERR_TIP);
                        if (!com.mihoyo.platform.account.miyosummer.view.config.SwitchManager.INSTANCE.hasSmsLogin()) {
                            com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
                            if (switchTabListener != null) {
                                switchTabListener.onAccountLogin();
                                break;
                            }
                        } else {
                            com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener2 = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
                            if (switchTabListener2 != null) {
                                switchTabListener2.onPhonelogin();
                                break;
                            }
                        }
                        break;
                }
            }

            @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
            public void onSuccess(@D60.m com.mihoyo.platform.account.sdk.bean.Account account) {
                com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener listener2 = com.mihoyo.platform.account.miyosummer.presenter.OneKeyLoginPresenter.this.getListener();
                if (listener2 != null) {
                    listener2.onLoginEnd();
                }
                com.mihoyo.platform.account.sdk.report.PorteUITracking.reportOneKeyLogin$default(com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE, com.mihoyo.platform.account.sdk.constant.OneKeyLoginStage.ONEKEY_LOGIN_SUCCEED.getStage(), null, null, 6, null);
                com.mihoyo.platform.account.sdk.PorteTokenManager.INSTANCE.clearWebTokensV1();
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
    public OneKeyLoginPresenter(@D60.l androidx.fragment.app.FragmentActivity fragmentActivity, @D60.m com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener iLoginStateListener) {
        super(fragmentActivity, iLoginStateListener);
        kotlin.jvm.internal.K.p(fragmentActivity, "activity");
    }
}
