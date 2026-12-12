package com.mihoyo.platform.account.miyosummer.view.auth;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class AuthErrorFragment extends com.mihoyo.platform.account.miyosummer.view.common.ErrorFragment {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.auth.AuthErrorFragment.Companion Companion = new com.mihoyo.platform.account.miyosummer.view.auth.AuthErrorFragment.Companion(null);

    @D60.l
    private static final java.lang.String TAG = "AuthErrorFragment";

    @D60.m
    private final java.lang.String errMsg;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final java.lang.String getTAG() {
            return com.mihoyo.platform.account.miyosummer.view.auth.AuthErrorFragment.TAG;
        }

        @kz.n
        @D60.l
        public final com.mihoyo.platform.account.miyosummer.view.auth.AuthErrorFragment newInstance(@D60.m java.lang.String str) {
            return new com.mihoyo.platform.account.miyosummer.view.auth.AuthErrorFragment(str);
        }

        private Companion() {
        }
    }

    public AuthErrorFragment(@D60.m java.lang.String str) {
        this.errMsg = str;
    }

    @kz.n
    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.auth.AuthErrorFragment newInstance(@D60.m java.lang.String str) {
        return Companion.newInstance(str);
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.common.ErrorFragment
    public void setupViews() {
        super.setupViews();
        getTvErrTitle().setText(com.mihoyo.platform.account.sdk.constant.Tips.AUTH_LOGIN);
        getTvErrMsg().setText(this.errMsg);
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.common.ErrorFragment
    public void userClose() {
        com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.Companion.authFinish$mys_release(com.mihoyo.platform.account.sdk.Porte.INSTANCE.loginCurrentAccount());
        android.app.Activity baseActivity = getBaseActivity();
        if (baseActivity == null) {
            return;
        }
        com.mihoyo.platform.account.miyosummer.PorteAuthManager.INSTANCE.backToGame$mys_release(baseActivity, -1, null, null);
    }

    public AuthErrorFragment() {
        this("");
        com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("AuthErrorFragment reConstruct");
    }
}
