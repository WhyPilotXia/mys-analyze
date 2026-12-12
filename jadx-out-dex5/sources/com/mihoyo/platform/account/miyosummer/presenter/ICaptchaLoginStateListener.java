package com.mihoyo.platform.account.miyosummer.presenter;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface ICaptchaLoginStateListener extends com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener {

    public static final class DefaultImpls {
        public static void onLoginEnd(@D60.l com.mihoyo.platform.account.miyosummer.presenter.ICaptchaLoginStateListener iCaptchaLoginStateListener) {
            com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener.DefaultImpls.onLoginEnd(iCaptchaLoginStateListener);
        }

        public static void onLoginStart(@D60.l com.mihoyo.platform.account.miyosummer.presenter.ICaptchaLoginStateListener iCaptchaLoginStateListener) {
            com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener.DefaultImpls.onLoginStart(iCaptchaLoginStateListener);
        }
    }

    void onSendCaptchaSucceed(boolean z, int i);
}
