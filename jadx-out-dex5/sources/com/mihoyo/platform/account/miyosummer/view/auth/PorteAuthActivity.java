package com.mihoyo.platform.account.miyosummer.view.auth;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteAuthActivity extends com.mihoyo.platform.account.miyosummer.view.common.PorteBaseActivity {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.Companion Companion = new com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.Companion(null);

    @D60.m
    @android.annotation.SuppressLint({"StaticFieldLeak"})
    private static androidx.appcompat.app.AppCompatActivity activity;
    private static boolean isFinish;
    private static boolean isStop;

    @D60.m
    private static com.mihoyo.platform.account.sdk.callback.ILoginCallback loginCallback;

    @D60.m
    private static java.lang.String mysNickName;

    @D60.m
    private static com.mihoyo.platform.account.miyosummer.view.auth.IAuthViewSwitchListener switchListener;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void authFinish$mys_release(@D60.m com.mihoyo.platform.account.sdk.bean.Account account) {
            com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.isFinish = true;
            com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback = com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.loginCallback;
            if (iLoginCallback != null) {
                iLoginCallback.onSuccess(account);
            }
        }

        @D60.m
        public final androidx.appcompat.app.AppCompatActivity getActivity() {
            return com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.activity;
        }

        @D60.m
        public final java.lang.String getMysNickName$mys_release() {
            return com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.mysNickName;
        }

        @D60.m
        public final com.mihoyo.platform.account.miyosummer.view.auth.IAuthViewSwitchListener getSwitchListener$mys_release() {
            return com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.switchListener;
        }

        public final boolean isAbandon() {
            return com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.isStop && !com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.isFinish;
        }

        public final void open$mys_release(@D60.l android.content.Context context, @D60.l com.mihoyo.platform.account.sdk.bean.GameAuthInfo gameAuthInfo, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
            kotlin.jvm.internal.K.p(context, "context");
            kotlin.jvm.internal.K.p(gameAuthInfo, "authInfo");
            com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.isFinish = false;
            com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.loginCallback = iLoginCallback;
            android.content.Intent intent = new android.content.Intent(context, (java.lang.Class<?>) com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.class);
            intent.addFlags(x60.c.C);
            intent.putExtra("auth_info", com.mihoyo.platform.utilities.JsonHelper.INSTANCE.toJSONString(gameAuthInfo));
            context.startActivity(intent);
        }

        public final void setActivity$mys_release(@D60.m androidx.appcompat.app.AppCompatActivity appCompatActivity) {
            com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.activity = appCompatActivity;
        }

        public final void setMysNickName$mys_release(@D60.m java.lang.String str) {
            com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.mysNickName = str;
        }

        private Companion() {
        }
    }

    private final void showLaunchView() {
        androidx.fragment.app.z zVarQ = getSupportFragmentManager().q();
        int i = com.mihoyo.platform.account.miyosummer.R.id.container;
        com.mihoyo.platform.account.miyosummer.view.auth.AuthLoadingFragment.Companion companion = com.mihoyo.platform.account.miyosummer.view.auth.AuthLoadingFragment.Companion;
        zVarQ.D(i, companion.newInstance(), companion.getTAG());
        zVarQ.t();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void userClose() {
        Companion.authFinish$mys_release(com.mihoyo.platform.account.sdk.Porte.INSTANCE.loginCurrentAccount());
        com.mihoyo.platform.account.miyosummer.PorteAuthManager.INSTANCE.backToGame$mys_release(this, -1, null, null);
    }

    public void onBackPressed() {
        userClose();
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.common.PorteBaseActivity
    public void onCreate(@D60.m android.os.Bundle bundle) {
        super.onCreate(bundle);
        setContentView(com.mihoyo.platform.account.miyosummer.R.layout.porte_activity_auth);
        Companion.setActivity$mys_release(this);
        showLaunchView();
        switchListener = new com.mihoyo.platform.account.miyosummer.view.auth.IAuthViewSwitchListener() { // from class: com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.onCreate.1
            @Override // com.mihoyo.platform.account.miyosummer.view.auth.IAuthViewSwitchListener
            public void onConfigError(@D60.m java.lang.String str) {
                androidx.fragment.app.z zVarQ = com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.this.getSupportFragmentManager().q();
                int i = com.mihoyo.platform.account.miyosummer.R.id.container;
                com.mihoyo.platform.account.miyosummer.view.auth.AuthErrorFragment.Companion companion = com.mihoyo.platform.account.miyosummer.view.auth.AuthErrorFragment.Companion;
                zVarQ.D(i, companion.newInstance(str), companion.getTAG());
                zVarQ.t();
            }

            @Override // com.mihoyo.platform.account.miyosummer.view.auth.IAuthViewSwitchListener
            public void onConfigReady(@D60.m java.lang.String str, @D60.m java.lang.String str2) {
                com.mihoyo.platform.account.sdk.bean.GameAuthInfo authInfo$mys_release = com.mihoyo.platform.account.miyosummer.PorteAuthManager.INSTANCE.getAuthInfo$mys_release();
                if (authInfo$mys_release != null) {
                    authInfo$mys_release.setAppName(str);
                }
                androidx.fragment.app.z zVarQ = com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.this.getSupportFragmentManager().q();
                int i = com.mihoyo.platform.account.miyosummer.R.id.container;
                com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginFragment.Companion companion = com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginFragment.Companion;
                zVarQ.D(i, companion.newInstance(str, str2), companion.getTAG());
                zVarQ.t();
            }
        };
    }

    public void onDestroy() {
        super.onDestroy();
        switchListener = null;
        Companion.setActivity$mys_release(null);
    }

    public void onStart() {
        isStop = false;
        super.onStart();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onStop() {
        super.onStop();
        isStop = true;
        if (com.mihoyo.platform.account.miyosummer.PorteAuthManager.INSTANCE.isAuthFlowFinished()) {
            try {
                finishAndRemoveTask();
            } catch (java.lang.Throwable unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mihoyo.platform.account.miyosummer.view.common.PorteBaseActivity
    public void setStatusBarColor() {
        android.view.Window window = getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
        }
        android.view.Window window2 = getWindow();
        if (window2 != null) {
            window2.setStatusBarColor(d2.d.getColor(this, com.mihoyo.platform.account.miyosummer.R.color.rect_gray));
        }
        android.view.Window window3 = getWindow();
        android.view.View decorView = window3 != null ? window3.getDecorView() : null;
        if (decorView == null) {
            return;
        }
        decorView.setSystemUiVisibility(8192);
    }
}
