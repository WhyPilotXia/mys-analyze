package com.mihoyo.platform.account.miyosummer.view.login;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class BindMobile {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.login.BindMobile INSTANCE = new com.mihoyo.platform.account.miyosummer.view.login.BindMobile();

    private BindMobile() {
    }

    public final void bindPhoneCoverPage(@D60.l final android.app.Activity activity, @D60.l final com.mihoyo.platform.account.sdk.callback.IBindCoverPageCallback iBindCoverPageCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(iBindCoverPageCallback, Mt.a.b);
        com.mihoyo.platform.account.sdk.Porte.INSTANCE.bindPhoneCoverPage(activity, new com.mihoyo.platform.account.sdk.callback.IBindCoverPageCallback() { // from class: com.mihoyo.platform.account.miyosummer.view.login.BindMobile.bindPhoneCoverPage.1
            @Override // com.mihoyo.platform.account.sdk.callback.IBindCoverPageCallback
            public void onCancel() {
                iBindCoverPageCallback.onCancel();
            }

            @Override // com.mihoyo.platform.account.sdk.callback.IBindCoverPageCallback
            public void onCreateActionTicketResult(int i) {
                iBindCoverPageCallback.onCreateActionTicketResult(i);
            }

            @Override // com.mihoyo.platform.account.sdk.callback.IBindCoverPageCallback
            public void onFailed(int i, @D60.l java.lang.String str) {
                kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                if (i != -3003) {
                    com.mihoyo.platform.account.miyosummer.utils.ToastUtils toastUtils = com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE;
                    java.lang.String str2 = toastUtils.toastMessage(java.lang.Integer.valueOf(i), str);
                    if (str2.length() == 0) {
                        str2 = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                    }
                    android.content.Context applicationContext = activity.getApplicationContext();
                    kotlin.jvm.internal.K.o(applicationContext, "activity.applicationContext");
                    toastUtils.showToast(applicationContext, str2);
                }
                iBindCoverPageCallback.onFailed(i, str);
            }

            @Override // com.mihoyo.platform.account.sdk.callback.IBindCoverPageCallback
            public void onSkip() {
                iBindCoverPageCallback.onSkip();
            }

            @Override // com.mihoyo.platform.account.sdk.callback.IBindCoverPageCallback
            public void onSuccess() {
                com.mihoyo.platform.account.miyosummer.utils.ToastUtils toastUtils = com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE;
                android.content.Context applicationContext = activity.getApplicationContext();
                kotlin.jvm.internal.K.o(applicationContext, "activity.applicationContext");
                toastUtils.showToast(applicationContext, com.mihoyo.platform.account.sdk.constant.Tips.BIND_PHONE_SUCCESS);
                iBindCoverPageCallback.onSuccess();
            }
        });
    }

    public final void startBindPhone(@D60.l final android.app.Activity activity, @D60.l java.lang.String str, @D60.l final com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback, @D60.m java.lang.String str2, @D60.m java.lang.String str3) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "actionType");
        kotlin.jvm.internal.K.p(iRiskVerifyCallback, Mt.a.b);
        com.mihoyo.platform.account.sdk.Porte.INSTANCE.bindPhone(activity, new com.mihoyo.platform.account.sdk.callback.IBindCallback() { // from class: com.mihoyo.platform.account.miyosummer.view.login.BindMobile.startBindPhone.1
            @Override // com.mihoyo.platform.account.sdk.callback.IBindCallback
            public void onCancel(int i) {
                iRiskVerifyCallback.onCancel(i);
            }

            @Override // com.mihoyo.platform.account.sdk.callback.IBindCallback
            public void onFailed(int i, @D60.l java.lang.String str4) {
                kotlin.jvm.internal.K.p(str4, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                if (i != -3003) {
                    com.mihoyo.platform.account.miyosummer.utils.ToastUtils toastUtils = com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE;
                    java.lang.String str5 = toastUtils.toastMessage(java.lang.Integer.valueOf(i), str4);
                    if (str5.length() == 0) {
                        str5 = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                    }
                    android.content.Context applicationContext = activity.getApplicationContext();
                    kotlin.jvm.internal.K.o(applicationContext, "activity.applicationContext");
                    toastUtils.showToast(applicationContext, str5);
                }
                iRiskVerifyCallback.onFailed(i, str4);
            }

            @Override // com.mihoyo.platform.account.sdk.callback.IBindCallback
            public void onSuccess() {
                com.mihoyo.platform.account.miyosummer.utils.ToastUtils toastUtils = com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE;
                android.content.Context applicationContext = activity.getApplicationContext();
                kotlin.jvm.internal.K.o(applicationContext, "activity.applicationContext");
                toastUtils.showToast(applicationContext, com.mihoyo.platform.account.sdk.constant.Tips.BIND_PHONE_SUCCESS);
                iRiskVerifyCallback.onSuccess();
            }
        }, str, str2, str3);
    }
}
