package com.mihoyo.platform.account.miyosummer.view.auth;

@kotlin.jvm.internal.r0({"SMAP\nAuthLoginFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthLoginFragment.kt\ncom/mihoyo/platform/account/miyosummer/view/auth/AuthLoginFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1#2:213\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class AuthLoginFragment extends com.mihoyo.platform.account.miyosummer.view.common.BaseFragment {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginFragment.Companion Companion = new com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginFragment.Companion(null);

    @D60.l
    private static final java.lang.String TAG = "AuthLoginFragment";

    @D60.m
    private com.mihoyo.platform.account.sdk.bean.GameAuthInfo authInfo;
    private android.widget.Button btnLogin;

    @D60.m
    private final java.lang.String gameIconUrl;

    @D60.m
    private final java.lang.String gameName;
    private android.widget.LinearLayout ivClose;
    private android.widget.ImageView ivGameIcon;
    private android.widget.ImageView ivMYSIcon;

    @D60.m
    private com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginPresenter presenter;
    private android.widget.TextView tvCancel;
    private android.widget.TextView tvGameName;
    private android.widget.TextView tvMYSNickName;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final java.lang.String getTAG() {
            return com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginFragment.TAG;
        }

        @kz.n
        @D60.l
        public final com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginFragment newInstance(@D60.m java.lang.String str, @D60.m java.lang.String str2) {
            return new com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginFragment(str, str2);
        }

        private Companion() {
        }
    }

    public AuthLoginFragment(@D60.m java.lang.String str, @D60.m java.lang.String str2) {
        this.gameName = str;
        this.gameIconUrl = str2;
    }

    private final void initViews(android.view.View view) {
        android.view.View viewFindViewById = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.auth_login_lay_close);
        kotlin.jvm.internal.K.o(viewFindViewById, "rootView.findViewById(R.id.auth_login_lay_close)");
        this.ivClose = (android.widget.LinearLayout) viewFindViewById;
        android.view.View viewFindViewById2 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.auth_login_iv_game_icon);
        kotlin.jvm.internal.K.o(viewFindViewById2, "rootView.findViewById(R.….auth_login_iv_game_icon)");
        this.ivGameIcon = (android.widget.ImageView) viewFindViewById2;
        android.view.View viewFindViewById3 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.auth_login_tv_game_name);
        kotlin.jvm.internal.K.o(viewFindViewById3, "rootView.findViewById(R.….auth_login_tv_game_name)");
        this.tvGameName = (android.widget.TextView) viewFindViewById3;
        android.view.View viewFindViewById4 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.auth_login_iv_mys_icon);
        kotlin.jvm.internal.K.o(viewFindViewById4, "rootView.findViewById(R.id.auth_login_iv_mys_icon)");
        this.ivMYSIcon = (android.widget.ImageView) viewFindViewById4;
        android.view.View viewFindViewById5 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.auth_login_tv_mys_nickname);
        kotlin.jvm.internal.K.o(viewFindViewById5, "rootView.findViewById(R.…th_login_tv_mys_nickname)");
        this.tvMYSNickName = (android.widget.TextView) viewFindViewById5;
        android.view.View viewFindViewById6 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.auth_login_btn);
        kotlin.jvm.internal.K.o(viewFindViewById6, "rootView.findViewById(R.id.auth_login_btn)");
        this.btnLogin = (android.widget.Button) viewFindViewById6;
        android.view.View viewFindViewById7 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.auth_login_tv_cancel);
        kotlin.jvm.internal.K.o(viewFindViewById7, "rootView.findViewById(R.id.auth_login_tv_cancel)");
        this.tvCancel = (android.widget.TextView) viewFindViewById7;
    }

    @kz.n
    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginFragment newInstance(@D60.m java.lang.String str, @D60.m java.lang.String str2) {
        return Companion.newInstance(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAvatar(java.lang.String str) {
        try {
            android.content.Context baseActivity = getBaseActivity();
            if (baseActivity == null) {
                return;
            }
            com.bumptech.glide.m mVarM0 = com.bumptech.glide.c.H(baseActivity).E(str).T0(Mc.i.S0(new Dc.n())).z(com.mihoyo.platform.account.miyosummer.R.drawable.porte_auth_mys_icon).x(com.mihoyo.platform.account.miyosummer.R.drawable.porte_auth_mys_icon).w0(com.mihoyo.platform.account.miyosummer.R.drawable.porte_auth_mys_icon).M0(new com.mihoyo.platform.account.miyosummer.widgets.GlideCircleBorderTransform(com.mihoyo.platform.account.miyosummer.utils.PorteScreenUtils.INSTANCE.dp2px(baseActivity, 1.0f), d2.d.getColor(baseActivity, com.mihoyo.platform.account.miyosummer.R.color.line_gray)));
            android.widget.ImageView imageView = this.ivMYSIcon;
            if (imageView == null) {
                kotlin.jvm.internal.K.S("ivMYSIcon");
                imageView = null;
            }
            mVarM0.l1(imageView);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    private final void setGameInfo() {
        android.widget.TextView textView = this.tvGameName;
        android.widget.ImageView imageView = null;
        if (textView == null) {
            kotlin.jvm.internal.K.S("tvGameName");
            textView = null;
        }
        textView.setText(this.gameName);
        try {
            android.content.Context baseActivity = getBaseActivity();
            if (baseActivity == null) {
                return;
            }
            Mc.i iVarS0 = Mc.i.S0(new Dc.E((int) com.mihoyo.platform.account.miyosummer.utils.PorteScreenUtils.INSTANCE.dp2px(baseActivity, 4.0f)));
            kotlin.jvm.internal.K.o(iVarS0, "bitmapTransform(RoundedCorners(radius))");
            com.bumptech.glide.m mVarW0 = com.bumptech.glide.c.H(baseActivity).E(this.gameIconUrl).T0(iVarS0).z(com.mihoyo.platform.account.miyosummer.R.drawable.porte_auth_game_icon).x(com.mihoyo.platform.account.miyosummer.R.drawable.porte_auth_game_icon).w0(com.mihoyo.platform.account.miyosummer.R.drawable.porte_auth_game_icon);
            android.widget.ImageView imageView2 = this.ivGameIcon;
            if (imageView2 == null) {
                kotlin.jvm.internal.K.S("ivGameIcon");
            } else {
                imageView = imageView2;
            }
            mVarW0.l1(imageView);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    private final void setMYSInfo() {
        java.lang.String aid;
        java.lang.String mid;
        java.lang.String userProfile;
        java.lang.String nickName;
        java.lang.String tokenStr;
        com.mihoyo.platform.account.sdk.bean.Account accountLoginCurrentAccount = com.mihoyo.platform.account.sdk.Porte.INSTANCE.loginCurrentAccount();
        java.lang.String str = "";
        if (accountLoginCurrentAccount == null || (aid = accountLoginCurrentAccount.getAid()) == null) {
            aid = "";
        }
        if (accountLoginCurrentAccount == null || (mid = accountLoginCurrentAccount.getMid()) == null) {
            mid = "";
        }
        if (accountLoginCurrentAccount != null && (tokenStr = accountLoginCurrentAccount.getTokenStr()) != null) {
            str = tokenStr;
        }
        java.lang.String nickName2 = accountLoginCurrentAccount != null ? accountLoginCurrentAccount.getNickName() : null;
        if (nickName2 != null && nickName2.length() != 0) {
            java.lang.String userProfile2 = accountLoginCurrentAccount != null ? accountLoginCurrentAccount.getUserProfile() : null;
            if (userProfile2 != null && userProfile2.length() != 0) {
                if (accountLoginCurrentAccount != null && (nickName = accountLoginCurrentAccount.getNickName()) != null) {
                    setNickName(nickName);
                }
                if (accountLoginCurrentAccount == null || (userProfile = accountLoginCurrentAccount.getUserProfile()) == null) {
                    return;
                }
                setAvatar(userProfile);
                return;
            }
        }
        setNickName(aid);
        com.mihoyo.platform.account.miyosummer.PorteAuthManager.INSTANCE.getMYSIcon$mys_release(aid, mid, str, new com.mihoyo.platform.account.miyosummer.callback.IGetMYSIconCallback() { // from class: com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginFragment.setMYSInfo.3
            @Override // com.mihoyo.platform.account.miyosummer.callback.IGetMYSIconCallback
            public void onFinish(@D60.m java.lang.String str2, @D60.m java.lang.String str3) {
                if (str2 != null && str2.length() != 0) {
                    com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginFragment.this.setNickName(str2);
                }
                if (str3 == null || str3.length() == 0) {
                    return;
                }
                com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginFragment.this.setAvatar(str3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setNickName(java.lang.String str) {
        com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.Companion.setMysNickName$mys_release(str);
        android.widget.TextView textView = this.tvMYSNickName;
        if (textView == null) {
            kotlin.jvm.internal.K.S("tvMYSNickName");
            textView = null;
        }
        textView.setText(str);
    }

    private final void setupViews(android.content.Context context) {
        setGameInfo();
        setMYSInfo();
        android.widget.LinearLayout linearLayout = this.ivClose;
        android.widget.Button button = null;
        if (linearLayout == null) {
            kotlin.jvm.internal.K.S("ivClose");
            linearLayout = null;
        }
        linearLayout.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.auth.a
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginFragment.setupViews$lambda$2(this.a, view);
            }
        });
        android.widget.TextView textView = this.tvCancel;
        if (textView == null) {
            kotlin.jvm.internal.K.S("tvCancel");
            textView = null;
        }
        textView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.auth.b
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginFragment.setupViews$lambda$3(this.a, view);
            }
        });
        android.widget.Button button2 = this.btnLogin;
        if (button2 == null) {
            kotlin.jvm.internal.K.S("btnLogin");
        } else {
            button = button2;
        }
        button.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.auth.c
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginFragment.setupViews$lambda$5(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginFragment authLoginFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(authLoginFragment, "this$0");
        authLoginFragment.userClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3(com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginFragment authLoginFragment, android.view.View view) {
        java.lang.String appName;
        kotlin.jvm.internal.K.p(authLoginFragment, "this$0");
        com.mihoyo.platform.account.sdk.report.PorteUITracking porteUITracking = com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE;
        int stage = com.mihoyo.platform.account.sdk.constant.AuthLoginStage.CLICK_CANCEL_BTN.getStage();
        com.mihoyo.platform.account.sdk.bean.GameAuthInfo gameAuthInfo = authLoginFragment.authInfo;
        if (gameAuthInfo == null || (appName = gameAuthInfo.getAppName()) == null) {
            appName = "";
        }
        porteUITracking.reportAuthLogin(stage, Ny.o0.M(new Ky.V[]{Ky.r0.a("appName", appName)}));
        authLoginFragment.userClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5(com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginFragment authLoginFragment, android.view.View view) {
        java.lang.String appName;
        com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginPresenter authLoginPresenter;
        kotlin.jvm.internal.K.p(authLoginFragment, "this$0");
        com.mihoyo.platform.account.sdk.report.PorteUITracking porteUITracking = com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE;
        int stage = com.mihoyo.platform.account.sdk.constant.AuthLoginStage.CLICK_LOGIN_BTN.getStage();
        com.mihoyo.platform.account.sdk.bean.GameAuthInfo gameAuthInfo = authLoginFragment.authInfo;
        if (gameAuthInfo == null || (appName = gameAuthInfo.getAppName()) == null) {
            appName = "";
        }
        porteUITracking.reportAuthLogin(stage, Ny.o0.M(new Ky.V[]{Ky.r0.a("appName", appName)}));
        com.mihoyo.platform.account.sdk.bean.GameAuthInfo gameAuthInfo2 = authLoginFragment.authInfo;
        if (gameAuthInfo2 == null || (authLoginPresenter = authLoginFragment.presenter) == null) {
            return;
        }
        authLoginPresenter.login(gameAuthInfo2);
    }

    private final void userClose() {
        com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.Companion.authFinish$mys_release(com.mihoyo.platform.account.sdk.Porte.INSTANCE.loginCurrentAccount());
        android.app.Activity baseActivity = getBaseActivity();
        if (baseActivity == null) {
            return;
        }
        com.mihoyo.platform.account.miyosummer.PorteAuthManager.INSTANCE.backToGame$mys_release(baseActivity, -1, null, null);
    }

    @D60.m
    public android.view.View onCreateView(@D60.l android.view.LayoutInflater layoutInflater, @D60.m android.view.ViewGroup viewGroup, @D60.m android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(layoutInflater, "inflater");
        android.view.View viewInflate = layoutInflater.inflate(com.mihoyo.platform.account.miyosummer.R.layout.porte_fragment_auth_login, viewGroup, false);
        kotlin.jvm.internal.K.o(viewInflate, "rootView");
        initViews(viewInflate);
        androidx.fragment.app.FragmentActivity baseActivity = getBaseActivity();
        if (baseActivity != null) {
            this.presenter = new com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginPresenter(baseActivity, new com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener() { // from class: com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginFragment$onCreateView$1$1
                @Override // com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener
                public void onLoginEnd() {
                    android.widget.Button button = this.this$0.btnLogin;
                    if (button == null) {
                        kotlin.jvm.internal.K.S("btnLogin");
                        button = null;
                    }
                    button.setClickable(true);
                }

                @Override // com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener
                public void onLoginStart() {
                    android.widget.Button button = this.this$0.btnLogin;
                    if (button == null) {
                        kotlin.jvm.internal.K.S("btnLogin");
                        button = null;
                    }
                    button.setClickable(false);
                }
            });
            com.mihoyo.platform.utilities.JsonHelper jsonHelper = com.mihoyo.platform.utilities.JsonHelper.INSTANCE;
            android.content.Intent intent = baseActivity.getIntent();
            com.mihoyo.platform.account.sdk.bean.GameAuthInfo gameAuthInfo = (com.mihoyo.platform.account.sdk.bean.GameAuthInfo) jsonHelper.fromJSON(intent != null ? intent.getStringExtra("auth_info") : null, com.mihoyo.platform.account.sdk.bean.GameAuthInfo.class);
            this.authInfo = gameAuthInfo;
            if (gameAuthInfo != null) {
                gameAuthInfo.setAppName(this.gameName);
            }
        }
        android.content.Context context = getContext();
        if (context != null) {
            setupViews(context);
        }
        return viewInflate;
    }

    public void onDestroy() {
        com.mihoyo.platform.account.miyosummer.view.auth.AuthLoginPresenter authLoginPresenter = this.presenter;
        if (authLoginPresenter != null) {
            authLoginPresenter.onClose();
        }
        super.onDestroy();
    }

    public void onPause() {
        java.lang.String appName;
        com.mihoyo.platform.account.sdk.report.PorteUITracking porteUITracking = com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE;
        int stage = com.mihoyo.platform.account.sdk.constant.AuthLoginStage.CLOSE_AUTH_LOGIN_VIEW.getStage();
        com.mihoyo.platform.account.sdk.bean.GameAuthInfo gameAuthInfo = this.authInfo;
        if (gameAuthInfo == null || (appName = gameAuthInfo.getAppName()) == null) {
            appName = "";
        }
        porteUITracking.reportAuthLogin(stage, Ny.o0.M(new Ky.V[]{Ky.r0.a("appName", appName)}));
        super.onPause();
    }

    public void onResume() {
        java.lang.String appName;
        super.onResume();
        com.mihoyo.platform.account.sdk.report.PorteUITracking porteUITracking = com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE;
        int stage = com.mihoyo.platform.account.sdk.constant.AuthLoginStage.OPEN_AUTH_LOGIN_VIEW.getStage();
        com.mihoyo.platform.account.sdk.bean.GameAuthInfo gameAuthInfo = this.authInfo;
        if (gameAuthInfo == null || (appName = gameAuthInfo.getAppName()) == null) {
            appName = "";
        }
        porteUITracking.reportAuthLogin(stage, Ny.o0.M(new Ky.V[]{Ky.r0.a("appName", appName)}));
    }

    public AuthLoginFragment() {
        this("", "");
        com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("AuthLoginFragment reConstruct");
    }
}
