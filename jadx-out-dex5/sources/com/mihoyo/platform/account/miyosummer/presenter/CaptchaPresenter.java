package com.mihoyo.platform.account.miyosummer.presenter;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CaptchaPresenter extends com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter {

    @D60.m
    private final com.mihoyo.platform.account.miyosummer.presenter.ICaptchaLoginStateListener captchaLoginStateListener;

    public /* synthetic */ CaptchaPresenter(androidx.fragment.app.FragmentActivity fragmentActivity, com.mihoyo.platform.account.miyosummer.presenter.ICaptchaLoginStateListener iCaptchaLoginStateListener, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, (i & 2) != 0 ? null : iCaptchaLoginStateListener);
    }

    @D60.m
    public final com.mihoyo.platform.account.miyosummer.presenter.ICaptchaLoginStateListener getCaptchaLoginStateListener() {
        return this.captchaLoginStateListener;
    }

    public final void login(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "phoneNumber");
        kotlin.jvm.internal.K.p(str2, "captcha");
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.COMMIT_CAPTCHA.getStage());
        com.mihoyo.platform.account.miyosummer.presenter.ICaptchaLoginStateListener iCaptchaLoginStateListener = this.captchaLoginStateListener;
        if (iCaptchaLoginStateListener != null) {
            iCaptchaLoginStateListener.onLoginStart();
        }
        com.mihoyo.platform.account.sdk.Porte.INSTANCE.login(getActivity(), "+86", str, str2, new com.mihoyo.platform.account.sdk.callback.ILoginCallback() { // from class: com.mihoyo.platform.account.miyosummer.presenter.CaptchaPresenter.login.1
            @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
            public void onAuthLoginEnd(@D60.m com.mihoyo.platform.account.sdk.bean.Account account) {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback.DefaultImpls.onAuthLoginEnd(this, account);
            }

            @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
            public void onCancel(int i) {
                com.mihoyo.platform.account.miyosummer.presenter.ICaptchaLoginStateListener captchaLoginStateListener = com.mihoyo.platform.account.miyosummer.presenter.CaptchaPresenter.this.getCaptchaLoginStateListener();
                if (captchaLoginStateListener != null) {
                    captchaLoginStateListener.onLoginEnd();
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
                com.mihoyo.platform.account.miyosummer.presenter.ICaptchaLoginStateListener captchaLoginStateListener = com.mihoyo.platform.account.miyosummer.presenter.CaptchaPresenter.this.getCaptchaLoginStateListener();
                if (captchaLoginStateListener != null) {
                    captchaLoginStateListener.onLoginEnd();
                }
                if (i != -20083 && i != -20000) {
                    switch (i) {
                        case com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_REBIND_REALNAME_ERROR /* -20024 */:
                        case com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_REALNAME_ERROR /* -20023 */:
                            break;
                        case com.mihoyo.platform.account.sdk.constant.ErrorCode.TOKEN_STAT_RESET_PASSWORD_ERROR /* -20022 */:
                            com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE.showToast(com.mihoyo.platform.account.miyosummer.presenter.CaptchaPresenter.this.getActivity(), com.mihoyo.platform.account.sdk.constant.Tips.LOGIN_CHANGE_PWD_SUCCEED);
                            com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
                            if (switchTabListener != null) {
                                switchTabListener.onPhonelogin();
                                break;
                            }
                            break;
                        default:
                            com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE.showToast(com.mihoyo.platform.account.miyosummer.presenter.CaptchaPresenter.this.getActivity(), str3);
                            break;
                    }
                }
                com.mihoyo.platform.account.sdk.callback.ILoginCallback loginCallback$mys_release = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getLoginCallback$mys_release();
                if (loginCallback$mys_release != null) {
                    loginCallback$mys_release.onFailed(i, str3);
                }
                com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.PHONE_LOGIN_FAILED.getStage());
            }

            @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
            public void onSuccess(@D60.m com.mihoyo.platform.account.sdk.bean.Account account) {
                com.mihoyo.platform.account.miyosummer.presenter.ICaptchaLoginStateListener captchaLoginStateListener = com.mihoyo.platform.account.miyosummer.presenter.CaptchaPresenter.this.getCaptchaLoginStateListener();
                if (captchaLoginStateListener != null) {
                    captchaLoginStateListener.onLoginEnd();
                }
                com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.PHONE_LOGIN_SUCCEED.getStage());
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

    public final void sendCaptcha(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "phoneNumber");
        com.mihoyo.platform.account.sdk.Porte.INSTANCE.loginSendPhoneCaptcha(getActivity(), "+86", str, new com.mihoyo.platform.account.sdk.callback.ISendCaptchaCallback() { // from class: com.mihoyo.platform.account.miyosummer.presenter.CaptchaPresenter.sendCaptcha.1
            @Override // com.mihoyo.platform.account.sdk.callback.ISendCaptchaCallback
            public void onCancel() {
                com.mihoyo.platform.account.sdk.callback.ILoginCallback loginCallback$mys_release = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getLoginCallback$mys_release();
                if (loginCallback$mys_release != null) {
                    loginCallback$mys_release.onCancel(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CANCEL_GEE_VERIFY);
                }
            }

            @Override // com.mihoyo.platform.account.sdk.callback.ISendCaptchaCallback
            public void onFailed(int i, @D60.l java.lang.String str2) {
                kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE.showToast(com.mihoyo.platform.account.miyosummer.presenter.CaptchaPresenter.this.getActivity(), str2);
            }

            @Override // com.mihoyo.platform.account.sdk.callback.ISendCaptchaCallback
            public void onSuccess(boolean z, int i) {
                com.mihoyo.platform.account.miyosummer.presenter.ICaptchaLoginStateListener captchaLoginStateListener = com.mihoyo.platform.account.miyosummer.presenter.CaptchaPresenter.this.getCaptchaLoginStateListener();
                if (captchaLoginStateListener != null) {
                    captchaLoginStateListener.onSendCaptchaSucceed(z, i);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CaptchaPresenter(@D60.l androidx.fragment.app.FragmentActivity fragmentActivity, @D60.m com.mihoyo.platform.account.miyosummer.presenter.ICaptchaLoginStateListener iCaptchaLoginStateListener) {
        super(fragmentActivity, iCaptchaLoginStateListener);
        kotlin.jvm.internal.K.p(fragmentActivity, "activity");
        this.captchaLoginStateListener = iCaptchaLoginStateListener;
    }
}
