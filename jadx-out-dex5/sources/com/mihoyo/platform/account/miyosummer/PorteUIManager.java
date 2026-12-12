package com.mihoyo.platform.account.miyosummer;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteUIManager {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.PorteUIManager INSTANCE = new com.mihoyo.platform.account.miyosummer.PorteUIManager();

    @D60.m
    private static com.mihoyo.platform.account.miyosummer.IPorteLoginLifecycle loginLifecycleListener;

    private PorteUIManager() {
    }

    public static /* synthetic */ void openUserCenter$default(com.mihoyo.platform.account.miyosummer.PorteUIManager porteUIManager, android.app.Activity activity, com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback iUserCenterCallback, java.lang.String str, boolean z, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            str = "";
        }
        if ((i & 8) != 0) {
            z = false;
        }
        porteUIManager.openUserCenter(activity, iUserCenterCallback, str, z);
    }

    public static /* synthetic */ void startBindPhone$default(com.mihoyo.platform.account.miyosummer.PorteUIManager porteUIManager, android.app.Activity activity, java.lang.String str, com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback, java.lang.String str2, java.lang.String str3, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str = com.mihoyo.platform.account.sdk.constant.PorteConst.BIND_MOBILE;
        }
        porteUIManager.startBindPhone(activity, str, iRiskVerifyCallback, str2, str3);
    }

    public final void bindPhoneCoverPage(@D60.l android.app.Activity activity, @D60.l com.mihoyo.platform.account.sdk.callback.IBindCoverPageCallback iBindCoverPageCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(iBindCoverPageCallback, Mt.a.b);
        com.mihoyo.platform.account.miyosummer.view.login.BindMobile.INSTANCE.bindPhoneCoverPage(activity, iBindCoverPageCallback);
    }

    public final void closeLoginUI() {
        androidx.appcompat.app.AppCompatActivity activity = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getActivity();
        if (activity != null) {
            activity.finish();
        }
        com.mihoyo.platform.account.miyosummer.PorteAuthManager.INSTANCE.cleanAuthLoginCallback$mys_release();
    }

    public final void confirmQRLoginUI(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.m com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "url");
        com.mihoyo.platform.account.miyosummer.view.qr.QRLoginUtils.INSTANCE.confirmQRLoginUI(context, str, iQRLoginCallback);
    }

    @D60.m
    public final com.mihoyo.platform.account.miyosummer.IPorteLoginLifecycle getLoginLifecycleListener$mys_release() {
        return loginLifecycleListener;
    }

    public final void login(@D60.l android.content.Context context, boolean z, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        kotlin.jvm.internal.K.p(context, "context");
        if (com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext() != null) {
            com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.open$mys_release(context, iLoginCallback, z);
        } else if (iLoginCallback != null) {
            iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
        }
    }

    public final void openIdentityVerifyWeb(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "actionTicket");
        kotlin.jvm.internal.K.p(str2, "actionType");
        kotlin.jvm.internal.K.p(iRiskVerifyCallback, Mt.a.b);
        com.mihoyo.platform.account.sdk.Porte.INSTANCE.openIdentityVerifyWeb(activity, str, str2, iRiskVerifyCallback);
    }

    public final void openUserCenter(@D60.l android.app.Activity activity, @D60.m com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback iUserCenterCallback, @D60.m java.lang.String str, boolean z) {
        kotlin.jvm.internal.K.p(activity, "activity");
        com.mihoyo.platform.account.miyosummer.view.login.UserCenter.INSTANCE.openUserCenter(activity, iUserCenterCallback, str, z);
    }

    public final void registerLoginUILifeCycle(@D60.l com.mihoyo.platform.account.miyosummer.IPorteLoginLifecycle iPorteLoginLifecycle) {
        kotlin.jvm.internal.K.p(iPorteLoginLifecycle, "listener");
        loginLifecycleListener = iPorteLoginLifecycle;
    }

    public final void setCurrentUserAvatar(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "url");
        com.mihoyo.platform.account.sdk.Porte.INSTANCE.setCurrentUserAvatar(str);
    }

    public final void setCurrentUserNickname(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "nickname");
        com.mihoyo.platform.account.sdk.Porte.INSTANCE.setCurrentUserNickname(str);
    }

    public final void setLoginLifecycleListener$mys_release(@D60.m com.mihoyo.platform.account.miyosummer.IPorteLoginLifecycle iPorteLoginLifecycle) {
        loginLifecycleListener = iPorteLoginLifecycle;
    }

    public final void setLoginTopImage(int i) {
        com.mihoyo.platform.account.miyosummer.view.config.SwitchManager.INSTANCE.setTopBgResId(i);
    }

    public final void setMysAccountSwitchEnable(boolean z) {
        com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.setMysAccountSwitchEnable(z);
    }

    public final void startBindPhone(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.l com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback, @D60.m java.lang.String str2, @D60.m java.lang.String str3) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "actionType");
        kotlin.jvm.internal.K.p(iRiskVerifyCallback, Mt.a.b);
        com.mihoyo.platform.account.miyosummer.view.login.BindMobile.INSTANCE.startBindPhone(activity, str, iRiskVerifyCallback, str2, str3);
    }

    public final void switchToPhoneLogin() {
        com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener;
        com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion companion = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion;
        if (companion.getCurrentFragment() != com.mihoyo.platform.account.miyosummer.constant.LoginFragments.CAPTCHA_LOGIN || (switchTabListener = companion.getSwitchTabListener()) == null) {
            return;
        }
        switchTabListener.onPhonelogin();
    }

    public final void unRegisterLoginUILifeCycle() {
        loginLifecycleListener = null;
    }
}
