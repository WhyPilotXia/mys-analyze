package com.mihoyo.platform.account.miyosummer.view.login;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class BaseLoginFragment<T extends com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter> extends com.mihoyo.platform.account.miyosummer.view.common.BaseFragment {

    @D60.m
    private java.lang.String paramAccount;

    @D60.m
    private java.lang.String paramPassword;

    @D60.m
    public final java.lang.String getParamAccount() {
        return this.paramAccount;
    }

    @D60.m
    public final java.lang.String getParamPassword() {
        return this.paramPassword;
    }

    @D60.m
    public abstract T getPresenter();

    @Override // com.mihoyo.platform.account.miyosummer.view.common.BaseFragment
    public void onCreate(@D60.m android.os.Bundle bundle) {
        super.onCreate(bundle);
        android.os.Bundle arguments = getArguments();
        if (arguments != null) {
            this.paramAccount = arguments.getString(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, "");
            this.paramPassword = arguments.getString("password", "");
        }
    }

    public void onDestroy() {
        com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter presenter = getPresenter();
        if (presenter != null) {
            presenter.onClose();
        }
        super.onDestroy();
    }

    public abstract void setLoginTopImage();

    public final void setParamAccount(@D60.m java.lang.String str) {
        this.paramAccount = str;
    }

    public final void setParamPassword(@D60.m java.lang.String str) {
        this.paramPassword = str;
    }
}
