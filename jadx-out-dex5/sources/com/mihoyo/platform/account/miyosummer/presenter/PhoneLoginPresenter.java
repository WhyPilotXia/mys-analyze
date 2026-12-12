package com.mihoyo.platform.account.miyosummer.presenter;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PhoneLoginPresenter extends com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter {
    public /* synthetic */ PhoneLoginPresenter(androidx.fragment.app.FragmentActivity fragmentActivity, com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener iLoginStateListener, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, (i & 2) != 0 ? null : iLoginStateListener);
    }

    public final void sendCaptcha(@D60.l final java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "phoneNumber");
        com.mihoyo.platform.account.sdk.Porte.INSTANCE.loginSendPhoneCaptcha(getActivity(), "+86", str, new com.mihoyo.platform.account.sdk.callback.ISendCaptchaCallback() { // from class: com.mihoyo.platform.account.miyosummer.presenter.PhoneLoginPresenter.sendCaptcha.1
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
                com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE.showToast(this.getActivity(), str2);
            }

            @Override // com.mihoyo.platform.account.sdk.callback.ISendCaptchaCallback
            public void onSuccess(boolean z, int i) {
                com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
                if (switchTabListener != null) {
                    switchTabListener.onGetCaptcha(str, z, i);
                }
            }
        });
    }

    public final boolean verifyPhoneNumber(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "phoneNumber");
        if (!(!com.mihoyo.platform.account.sdk.utils.PorteTools.INSTANCE.isPhone(str)) && !(str.length() == 0)) {
            return true;
        }
        com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE.showToast(getActivity(), com.mihoyo.platform.account.sdk.constant.Tips.PHONE_NUMBER_ERR_TIP);
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneLoginPresenter(@D60.l androidx.fragment.app.FragmentActivity fragmentActivity, @D60.m com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener iLoginStateListener) {
        super(fragmentActivity, iLoginStateListener);
        kotlin.jvm.internal.K.p(fragmentActivity, "activity");
    }
}
