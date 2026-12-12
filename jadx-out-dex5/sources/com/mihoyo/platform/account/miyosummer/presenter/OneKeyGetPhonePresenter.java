package com.mihoyo.platform.account.miyosummer.presenter;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class OneKeyGetPhonePresenter extends com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter {
    public /* synthetic */ OneKeyGetPhonePresenter(androidx.fragment.app.FragmentActivity fragmentActivity, com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener iLoginStateListener, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, (i & 2) != 0 ? null : iLoginStateListener);
    }

    public final void getPhone() {
        com.mihoyo.platform.account.sdk.Porte.INSTANCE.oneKeyLoginGetPhone(new com.mihoyo.platform.account.sdk.callback.IOneKeyLoginGetPhoneCallback() { // from class: com.mihoyo.platform.account.miyosummer.presenter.OneKeyGetPhonePresenter.getPhone.1
            @Override // com.mihoyo.platform.account.sdk.callback.IOneKeyLoginGetPhoneCallback
            public void onFailed(int i, @D60.l java.lang.String str) {
                kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                if (com.mihoyo.platform.account.miyosummer.view.config.SwitchManager.INSTANCE.hasSmsLogin()) {
                    com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
                    if (switchTabListener != null) {
                        switchTabListener.onPhonelogin();
                        return;
                    }
                    return;
                }
                com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener2 = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
                if (switchTabListener2 != null) {
                    switchTabListener2.onAccountLogin();
                }
            }

            @Override // com.mihoyo.platform.account.sdk.callback.IOneKeyLoginGetPhoneCallback
            public void onSuccess(@D60.l com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo oneKeyLoginInfo) {
                kotlin.jvm.internal.K.p(oneKeyLoginInfo, "phoneInfo");
                com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
                if (switchTabListener != null) {
                    switchTabListener.onOneKeyLogin(oneKeyLoginInfo);
                }
            }
        }, com.mihoyo.platform.account.miyosummer.config.OneKeyConfig.INSTANCE.getPhoneTimeout());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneKeyGetPhonePresenter(@D60.l androidx.fragment.app.FragmentActivity fragmentActivity, @D60.m com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener iLoginStateListener) {
        super(fragmentActivity, iLoginStateListener);
        kotlin.jvm.internal.K.p(fragmentActivity, "activity");
    }
}
