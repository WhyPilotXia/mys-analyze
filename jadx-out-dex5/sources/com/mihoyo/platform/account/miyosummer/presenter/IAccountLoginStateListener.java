package com.mihoyo.platform.account.miyosummer.presenter;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface IAccountLoginStateListener extends com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener {

    public static final class DefaultImpls {
        public static void onLoginEnd(@D60.l com.mihoyo.platform.account.miyosummer.presenter.IAccountLoginStateListener iAccountLoginStateListener) {
            com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener.DefaultImpls.onLoginEnd(iAccountLoginStateListener);
        }

        public static void onLoginStart(@D60.l com.mihoyo.platform.account.miyosummer.presenter.IAccountLoginStateListener iAccountLoginStateListener) {
            com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener.DefaultImpls.onLoginStart(iAccountLoginStateListener);
        }
    }

    void onResetPassword(@D60.m java.lang.String str);
}
