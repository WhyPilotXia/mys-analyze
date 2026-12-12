package com.mihoyo.platform.account.miyosummer.view.login;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HelpCenter {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.login.HelpCenter INSTANCE = new com.mihoyo.platform.account.miyosummer.view.login.HelpCenter();

    private HelpCenter() {
    }

    public final void openHelpCenterWeb(@D60.l final android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.openHelpCenterWeb(context, new com.mihoyo.platform.account.sdk.callback.IOpenHelpCenterCallback() { // from class: com.mihoyo.platform.account.miyosummer.view.login.HelpCenter.openHelpCenterWeb.1
            @Override // com.mihoyo.platform.account.sdk.callback.IOpenHelpCenterCallback
            public void onClosed() {
            }

            @Override // com.mihoyo.platform.account.sdk.callback.IOpenHelpCenterCallback
            public void onFindPasswordSuccess(@D60.m java.lang.String str) {
                if (str == null || str.length() == 0) {
                    return;
                }
                android.os.Bundle resumeData = com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.Companion.getResumeData();
                resumeData.putString(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, str);
                resumeData.putString("password", "");
                com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
                if (switchTabListener != null) {
                    switchTabListener.onAccountLogin();
                }
                com.mihoyo.platform.account.miyosummer.utils.ToastUtils toastUtils = com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE;
                android.content.Context applicationContext = context.getApplicationContext();
                kotlin.jvm.internal.K.o(applicationContext, "context.applicationContext");
                toastUtils.showToast(applicationContext, com.mihoyo.platform.account.sdk.constant.Tips.LOGIN_CHANGE_PWD_SUCCEED);
            }
        });
    }
}
