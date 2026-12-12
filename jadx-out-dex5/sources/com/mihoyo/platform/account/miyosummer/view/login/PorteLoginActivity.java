package com.mihoyo.platform.account.miyosummer.view.login;

@kotlin.jvm.internal.r0({"SMAP\nPorteLoginActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PorteLoginActivity.kt\ncom/mihoyo/platform/account/miyosummer/view/login/PorteLoginActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,306:1\n1#2:307\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteLoginActivity extends com.mihoyo.platform.account.miyosummer.view.common.PorteBaseActivity {

    @D60.m
    @android.annotation.SuppressLint({"StaticFieldLeak"})
    private static androidx.appcompat.app.AppCompatActivity activity;

    @D60.m
    private static com.mihoyo.platform.account.miyosummer.constant.LoginFragments currentFragment;

    @D60.m
    private static com.mihoyo.platform.account.sdk.callback.ILoginCallback mysCallback;

    @D60.m
    private static kotlin.jvm.functions.Function0<Ky.N0> onStopAction;
    private static boolean openByAuth;

    @D60.m
    private static com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener;

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion Companion = new com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion(null);
    private static boolean autoClose = true;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void authCallLogin$mys_release(@D60.l android.content.Context context, @D60.m kotlin.jvm.functions.Function0<Ky.N0> function0) {
            kotlin.jvm.internal.K.p(context, "context");
            com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.openByAuth = true;
            com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.onStopAction = function0;
            android.content.Intent intent = new android.content.Intent(context, (java.lang.Class<?>) com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.class);
            intent.addFlags(x60.c.C);
            intent.addFlags(603979776);
            context.startActivity(intent);
        }

        public final void authOpenLogin$mys_release(@D60.l android.content.Context context, @D60.m kotlin.jvm.functions.Function0<Ky.N0> function0) {
            kotlin.jvm.internal.K.p(context, "context");
            com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.openByAuth = true;
            com.mihoyo.platform.account.miyosummer.utils.SPUtils.INSTANCE.setEnv(com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getEnv());
            com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.autoClose = true;
            com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.onStopAction = function0;
            android.content.Intent intent = new android.content.Intent(context, (java.lang.Class<?>) com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.class);
            intent.addFlags(x60.c.C);
            intent.addFlags(524288);
            intent.addFlags(8388608);
            intent.putExtra("open_type", "auth");
            context.startActivity(intent);
        }

        public final void close() {
            if (com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.autoClose) {
                androidx.appcompat.app.AppCompatActivity appCompatActivity = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.activity;
                if (appCompatActivity != null) {
                    appCompatActivity.finish();
                }
                com.mihoyo.platform.account.sdk.callback.ILoginCallback loginCallback$mys_release = getLoginCallback$mys_release();
                if (loginCallback$mys_release != null) {
                    loginCallback$mys_release.onClose(com.mihoyo.platform.account.sdk.constant.CloseReason.LOGIN_SUCCESS.getReason());
                }
            }
        }

        @D60.m
        public final androidx.appcompat.app.AppCompatActivity getActivity() {
            return com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.activity;
        }

        @D60.m
        public final com.mihoyo.platform.account.miyosummer.constant.LoginFragments getCurrentFragment() {
            return com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.currentFragment;
        }

        @D60.m
        public final com.mihoyo.platform.account.sdk.callback.ILoginCallback getLoginCallback$mys_release() {
            return com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.openByAuth ? com.mihoyo.platform.account.miyosummer.PorteAuthManager.INSTANCE.getAuthLoginCallback$mys_release() : getMysCallback$mys_release();
        }

        @D60.m
        public final com.mihoyo.platform.account.sdk.callback.ILoginCallback getMysCallback$mys_release() {
            return com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.mysCallback;
        }

        @D60.m
        public final com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener getSwitchTabListener() {
            return com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.switchTabListener;
        }

        public final void open$mys_release(@D60.l android.content.Context context, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, boolean z) {
            kotlin.jvm.internal.K.p(context, "context");
            com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.openByAuth = false;
            com.mihoyo.platform.account.miyosummer.utils.SPUtils.INSTANCE.setEnv(com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getEnv());
            com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.autoClose = z;
            com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.setAccountNumberLimit(3);
            setMysCallback$mys_release(iLoginCallback);
            android.content.Intent intent = new android.content.Intent(context, (java.lang.Class<?>) com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.class);
            intent.addFlags(x60.c.C);
            intent.addFlags(603979776);
            context.startActivity(intent);
        }

        public final void setActivity$mys_release(@D60.m androidx.appcompat.app.AppCompatActivity appCompatActivity) {
            com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion companion = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion;
            com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.activity = appCompatActivity;
        }

        public final void setCurrentFragment(@D60.m com.mihoyo.platform.account.miyosummer.constant.LoginFragments loginFragments) {
            com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.currentFragment = loginFragments;
        }

        public final void setMysCallback$mys_release(@D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.mysCallback = iLoginCallback;
        }

        public final void setSwitchTabListener(@D60.m com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener iSwitchTabListener) {
            com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.switchTabListener = iSwitchTabListener;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCustomTransAction(androidx.fragment.app.z zVar) {
        if (currentFragment == com.mihoyo.platform.account.miyosummer.constant.LoginFragments.ACCOUNT_LIST) {
            zVar.M(com.mihoyo.platform.account.miyosummer.R.anim.slide_in_right, com.mihoyo.platform.account.miyosummer.R.anim.slide_out_left);
        }
    }

    private final void showLaunchView() {
        com.mihoyo.platform.account.miyosummer.view.config.SwitchManager switchManager = com.mihoyo.platform.account.miyosummer.view.config.SwitchManager.INSTANCE;
        if (switchManager.hasAccountListLogin()) {
            androidx.fragment.app.z zVarQ = getSupportFragmentManager().q();
            int i = com.mihoyo.platform.account.miyosummer.R.id.container;
            com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment.Companion companion = com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment.Companion;
            zVarQ.D(i, companion.newInstance(), companion.getTAG());
            zVarQ.t();
            return;
        }
        if (!switchManager.hasOneKeyLogin()) {
            if (switchManager.hasSmsLogin()) {
                androidx.fragment.app.z zVarQ2 = getSupportFragmentManager().q();
                int i2 = com.mihoyo.platform.account.miyosummer.R.id.container;
                com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.Companion companion2 = com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.Companion;
                zVarQ2.D(i2, companion2.newInstance(), companion2.getTAG());
                zVarQ2.t();
                return;
            }
            androidx.fragment.app.z zVarQ3 = getSupportFragmentManager().q();
            int i3 = com.mihoyo.platform.account.miyosummer.R.id.container;
            com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.Companion companion3 = com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.Companion;
            zVarQ3.D(i3, companion3.newInstance(), companion3.getTAG());
            zVarQ3.t();
            return;
        }
        com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo oneKeyLoginInfoObtainOneKeyLoginInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.obtainOneKeyLoginInfo();
        if (oneKeyLoginInfoObtainOneKeyLoginInfo != null) {
            androidx.fragment.app.z zVarQ4 = getSupportFragmentManager().q();
            int i4 = com.mihoyo.platform.account.miyosummer.R.id.container;
            com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment.Companion companion4 = com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment.Companion;
            zVarQ4.D(i4, companion4.newInstance(oneKeyLoginInfoObtainOneKeyLoginInfo), companion4.getTAG());
            zVarQ4.t();
            return;
        }
        androidx.fragment.app.z zVarQ5 = getSupportFragmentManager().q();
        int i5 = com.mihoyo.platform.account.miyosummer.R.id.container;
        com.mihoyo.platform.account.miyosummer.view.login.OneKeyGetPhoneFragment.Companion companion5 = com.mihoyo.platform.account.miyosummer.view.login.OneKeyGetPhoneFragment.Companion;
        zVarQ5.D(i5, companion5.newInstance(), companion5.getTAG());
        zVarQ5.t();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i, int i2, @D60.m android.content.Intent intent) {
        android.net.Uri data;
        android.net.Uri[] uriArr;
        android.net.Uri photoURI;
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
        com.mihoyo.platform.account.sdk.Porte.INSTANCE.onActivityResult(this, i, i2);
        com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils fileChooserUtils = com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils.INSTANCE;
        if ((i == fileChooserUtils.getREQUEST_IMAGE_PICK() || i == fileChooserUtils.getREQUEST_VIDEO_PICK() || i == fileChooserUtils.getREQUEST_VIDEO_CAPTURE() || i == fileChooserUtils.getREQUEST_IMAGE_CAPTURE()) && fileChooserUtils.getMediaCallback() != null) {
            if (i == fileChooserUtils.getREQUEST_IMAGE_CAPTURE()) {
                uriArr = (i2 != -1 || (photoURI = fileChooserUtils.getPhotoURI()) == null) ? null : new android.net.Uri[]{photoURI};
            } else if (i2 == -1 && intent != null && (data = intent.getData()) != null) {
                uriArr = new android.net.Uri[]{data};
            }
            android.webkit.ValueCallback<android.net.Uri[]> mediaCallback = fileChooserUtils.getMediaCallback();
            if (mediaCallback != null) {
                mediaCallback.onReceiveValue(uriArr);
            }
            fileChooserUtils.setMediaCallback(null);
        }
    }

    public void onBackPressed() {
        if (Ny.S.Y1(Ny.H.O(new com.mihoyo.platform.account.miyosummer.constant.LoginFragments[]{com.mihoyo.platform.account.miyosummer.constant.LoginFragments.ONEKEY_LOGIN, com.mihoyo.platform.account.miyosummer.constant.LoginFragments.PASSWORD_LOGIN, com.mihoyo.platform.account.miyosummer.constant.LoginFragments.PHONE_LOGIN}), currentFragment) && com.mihoyo.platform.account.miyosummer.view.config.SwitchManager.INSTANCE.hasAccountListLogin()) {
            com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener iSwitchTabListener = switchTabListener;
            if (iSwitchTabListener != null) {
                iSwitchTabListener.onAccountListLogin();
                return;
            }
            return;
        }
        super/*androidx.activity.ComponentActivity*/.onBackPressed();
        com.mihoyo.platform.account.sdk.callback.ILoginCallback loginCallback$mys_release = Companion.getLoginCallback$mys_release();
        if (loginCallback$mys_release != null) {
            loginCallback$mys_release.onClose(com.mihoyo.platform.account.sdk.constant.CloseReason.CLICK_BACK.getReason());
        }
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.common.PorteBaseActivity
    public void onCreate(@D60.m android.os.Bundle bundle) {
        super.onCreate(bundle);
        setContentView(com.mihoyo.platform.account.miyosummer.R.layout.porte_activity_login);
        Companion.setActivity$mys_release(this);
        showLaunchView();
        com.mihoyo.platform.account.sdk.Porte porte = com.mihoyo.platform.account.sdk.Porte.INSTANCE;
        java.lang.String string = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.K.o(string, "randomUUID().toString()");
        porte.setLifeCycleId(string);
        com.mihoyo.platform.account.miyosummer.IPorteLoginLifecycle loginLifecycleListener$mys_release = com.mihoyo.platform.account.miyosummer.PorteUIManager.INSTANCE.getLoginLifecycleListener$mys_release();
        if (loginLifecycleListener$mys_release != null) {
            loginLifecycleListener$mys_release.onCreate();
        }
        switchTabListener = new com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.onCreate.1
            @Override // com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener
            public void onAccountListLogin() {
                androidx.fragment.app.z zVarQ = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.this.getSupportFragmentManager().q();
                int i = com.mihoyo.platform.account.miyosummer.R.id.container;
                com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment.Companion companion = com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment.Companion;
                zVarQ.D(i, companion.newInstance(), companion.getTAG());
                zVarQ.t();
            }

            @Override // com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener
            public void onAccountLogin() {
                androidx.fragment.app.z zVarQ = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.this.getSupportFragmentManager().q();
                com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity porteLoginActivity = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.this;
                kotlin.jvm.internal.K.o(zVarQ, "this");
                porteLoginActivity.setCustomTransAction(zVarQ);
                int i = com.mihoyo.platform.account.miyosummer.R.id.container;
                com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.Companion companion = com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.Companion;
                zVarQ.D(i, companion.newInstance(companion.getResumeData()), companion.getTAG());
                zVarQ.t();
            }

            @Override // com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener
            public void onGetCaptcha(@D60.l java.lang.String str, boolean z, int i) {
                kotlin.jvm.internal.K.p(str, "phone");
                androidx.fragment.app.z zVarQ = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.this.getSupportFragmentManager().q();
                int i2 = com.mihoyo.platform.account.miyosummer.R.id.container;
                com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment.Companion companion = com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment.Companion;
                zVarQ.D(i2, companion.newInstance(str, z, i), companion.getTAG());
                zVarQ.t();
            }

            @Override // com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener
            public void onGetPhoneInfo() {
                androidx.fragment.app.z zVarQ = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.this.getSupportFragmentManager().q();
                int i = com.mihoyo.platform.account.miyosummer.R.id.container;
                com.mihoyo.platform.account.miyosummer.view.login.OneKeyGetPhoneFragment.Companion companion = com.mihoyo.platform.account.miyosummer.view.login.OneKeyGetPhoneFragment.Companion;
                zVarQ.D(i, companion.newInstance(), companion.getTAG());
                zVarQ.t();
            }

            @Override // com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener
            public void onOneKeyLogin(@D60.l com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo oneKeyLoginInfo) {
                kotlin.jvm.internal.K.p(oneKeyLoginInfo, "phoneInfo");
                androidx.fragment.app.z zVarQ = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.this.getSupportFragmentManager().q();
                com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity porteLoginActivity = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.this;
                kotlin.jvm.internal.K.o(zVarQ, "this");
                porteLoginActivity.setCustomTransAction(zVarQ);
                int i = com.mihoyo.platform.account.miyosummer.R.id.container;
                com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment.Companion companion = com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment.Companion;
                zVarQ.D(i, companion.newInstance(oneKeyLoginInfo), companion.getTAG());
                zVarQ.t();
            }

            @Override // com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener
            public void onPhonelogin() {
                androidx.fragment.app.z zVarQ = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.this.getSupportFragmentManager().q();
                com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity porteLoginActivity = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.this;
                kotlin.jvm.internal.K.o(zVarQ, "this");
                porteLoginActivity.setCustomTransAction(zVarQ);
                int i = com.mihoyo.platform.account.miyosummer.R.id.container;
                com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.Companion companion = com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.Companion;
                zVarQ.D(i, companion.newInstance(companion.getResumeData()), companion.getTAG());
                zVarQ.t();
            }
        };
    }

    public void onDestroy() {
        super.onDestroy();
        switchTabListener = null;
        onStopAction = null;
        com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.Companion.getResumeData().clear();
        com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.Companion.getResumeData().clear();
        Companion.setActivity$mys_release(null);
        com.mihoyo.platform.account.miyosummer.IPorteLoginLifecycle loginLifecycleListener$mys_release = com.mihoyo.platform.account.miyosummer.PorteUIManager.INSTANCE.getLoginLifecycleListener$mys_release();
        if (loginLifecycleListener$mys_release != null) {
            loginLifecycleListener$mys_release.onDestory();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRequestPermissionsResult(int i, @D60.l java.lang.String[] strArr, @D60.l int[] iArr) {
        kotlin.jvm.internal.K.p(strArr, "permissions");
        kotlin.jvm.internal.K.p(iArr, "grantResults");
        super/*androidx.fragment.app.FragmentActivity*/.onRequestPermissionsResult(i, strArr, iArr);
        com.mihoyo.platform.account.sdk.Porte.INSTANCE.onRequestPermissionsResult(this, i, strArr, iArr);
    }

    public void onStop() {
        super.onStop();
        kotlin.jvm.functions.Function0<Ky.N0> function0 = onStopAction;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
