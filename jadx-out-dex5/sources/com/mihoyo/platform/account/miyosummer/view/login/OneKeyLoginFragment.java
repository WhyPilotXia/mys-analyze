package com.mihoyo.platform.account.miyosummer.view.login;

@kotlin.jvm.internal.r0({"SMAP\nOneKeyLoginFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneKeyLoginFragment.kt\ncom/mihoyo/platform/account/miyosummer/view/login/OneKeyLoginFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,215:1\n1#2:216\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class OneKeyLoginFragment extends com.mihoyo.platform.account.miyosummer.view.login.BaseLoginFragment<com.mihoyo.platform.account.miyosummer.presenter.OneKeyLoginPresenter> {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment.Companion Companion = new com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment.Companion(null);

    @D60.l
    private static final java.lang.String TAG = "OneKeyLoginFragment";
    private android.widget.Button btnLogin;

    @D60.m
    private android.widget.ImageView ivAgreeCheck;
    private android.widget.ImageView ivClose;
    private android.widget.ImageView ivLogo;

    @D60.l
    private final com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo phoneInfo;
    private android.widget.TextView tvAgreement;
    private android.widget.TextView tvOther;
    private android.widget.TextView tvPhone;
    private android.widget.TextView tvRemart;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final java.lang.String getTAG() {
            return com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment.TAG;
        }

        @kz.n
        @D60.l
        public final com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment newInstance(@D60.l com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo oneKeyLoginInfo) {
            kotlin.jvm.internal.K.p(oneKeyLoginInfo, "phoneInfo");
            return new com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment(oneKeyLoginInfo);
        }

        private Companion() {
        }
    }

    public OneKeyLoginFragment(@D60.l com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo oneKeyLoginInfo) {
        kotlin.jvm.internal.K.p(oneKeyLoginInfo, "phoneInfo");
        this.phoneInfo = oneKeyLoginInfo;
    }

    private final void initViews(android.view.View view) {
        android.view.View viewFindViewById = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.onekey_login_iv_close);
        kotlin.jvm.internal.K.o(viewFindViewById, "rootView.findViewById(R.id.onekey_login_iv_close)");
        this.ivClose = (android.widget.ImageView) viewFindViewById;
        android.view.View viewFindViewById2 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.onekey_login_iv_logo);
        kotlin.jvm.internal.K.o(viewFindViewById2, "rootView.findViewById(R.id.onekey_login_iv_logo)");
        this.ivLogo = (android.widget.ImageView) viewFindViewById2;
        android.view.View viewFindViewById3 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.onekey_login_tv_phone);
        kotlin.jvm.internal.K.o(viewFindViewById3, "rootView.findViewById(R.id.onekey_login_tv_phone)");
        this.tvPhone = (android.widget.TextView) viewFindViewById3;
        this.ivAgreeCheck = (android.widget.ImageView) view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.onekey_login_iv_agree_check);
        android.view.View viewFindViewById4 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.onekey_login_tv_agreement);
        kotlin.jvm.internal.K.o(viewFindViewById4, "rootView.findViewById(R.…nekey_login_tv_agreement)");
        this.tvAgreement = (android.widget.TextView) viewFindViewById4;
        android.view.View viewFindViewById5 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.onekey_login_tv_remark);
        kotlin.jvm.internal.K.o(viewFindViewById5, "rootView.findViewById(R.id.onekey_login_tv_remark)");
        this.tvRemart = (android.widget.TextView) viewFindViewById5;
        android.view.View viewFindViewById6 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.onekey_login_tv_other);
        kotlin.jvm.internal.K.o(viewFindViewById6, "rootView.findViewById(R.id.onekey_login_tv_other)");
        this.tvOther = (android.widget.TextView) viewFindViewById6;
        android.view.View viewFindViewById7 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.onekey_login_btn);
        kotlin.jvm.internal.K.o(viewFindViewById7, "rootView.findViewById(R.id.onekey_login_btn)");
        this.btnLogin = (android.widget.Button) viewFindViewById7;
    }

    private final boolean isAgreementChecked() {
        android.widget.ImageView imageView = this.ivAgreeCheck;
        if (imageView == null) {
            return false;
        }
        kotlin.jvm.internal.K.m(imageView);
        return imageView.isSelected();
    }

    @kz.n
    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment newInstance(@D60.l com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo oneKeyLoginInfo) {
        return Companion.newInstance(oneKeyLoginInfo);
    }

    private final void setupAgreementView(android.content.Context context) {
        final android.widget.ImageView imageView = this.ivAgreeCheck;
        if (imageView != null) {
            imageView.setImageDrawable(com.mihoyo.platform.account.miyosummer.utils.DrawableUtils.INSTANCE.newSelectedDrawable(d2.d.getDrawable(context, com.mihoyo.platform.account.miyosummer.R.drawable.porte_uncheck), d2.d.getDrawable(context, com.mihoyo.platform.account.miyosummer.R.drawable.porte_checked)));
            imageView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.z
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment.setupAgreementView$lambda$9$lambda$8(imageView, view);
                }
            });
            imageView.setSelected(false);
        }
        android.widget.TextView textView = this.tvAgreement;
        android.widget.TextView textView2 = null;
        if (textView == null) {
            kotlin.jvm.internal.K.S("tvAgreement");
            textView = null;
        }
        com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils agreementSpanUtils = com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils.INSTANCE;
        java.lang.String protocolName = this.phoneInfo.getProtocolName();
        if (protocolName == null) {
            protocolName = "";
        }
        java.lang.String protocolUrl = this.phoneInfo.getProtocolUrl();
        textView.setText(agreementSpanUtils.getOneKeyAgreementNoticeSpan(context, protocolName, protocolUrl != null ? protocolUrl : ""));
        android.widget.TextView textView3 = this.tvAgreement;
        if (textView3 == null) {
            kotlin.jvm.internal.K.S("tvAgreement");
            textView3 = null;
        }
        textView3.setHighlightColor(d2.d.getColor(context, android.R.color.transparent));
        android.widget.TextView textView4 = this.tvAgreement;
        if (textView4 == null) {
            kotlin.jvm.internal.K.S("tvAgreement");
        } else {
            textView2 = textView4;
        }
        textView2.setMovementMethod(android.text.method.LinkMovementMethod.getInstance());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupAgreementView$lambda$9$lambda$8(android.widget.ImageView imageView, android.view.View view) {
        kotlin.jvm.internal.K.p(imageView, "$this_apply");
        imageView.setSelected(!imageView.isSelected());
    }

    private final void setupLoginButton(final android.content.Context context) {
        android.widget.Button button = this.btnLogin;
        android.widget.Button button2 = null;
        if (button == null) {
            kotlin.jvm.internal.K.S("btnLogin");
            button = null;
        }
        button.setEnabled(true);
        android.widget.Button button3 = this.btnLogin;
        if (button3 == null) {
            kotlin.jvm.internal.K.S("btnLogin");
        } else {
            button2 = button3;
        }
        button2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.A
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment.setupLoginButton$lambda$7(this.a, context, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupLoginButton$lambda$7(com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment oneKeyLoginFragment, android.content.Context context, android.view.View view) {
        kotlin.jvm.internal.K.p(oneKeyLoginFragment, "this$0");
        kotlin.jvm.internal.K.p(context, "$context");
        if (!oneKeyLoginFragment.isAgreementChecked()) {
            oneKeyLoginFragment.showAgreementDialog(context);
            return;
        }
        com.mihoyo.platform.account.sdk.report.PorteUITracking.reportOneKeyLogin$default(com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE, com.mihoyo.platform.account.sdk.constant.OneKeyLoginStage.CLICK_LOGIN_BTN.getStage(), null, null, 6, null);
        com.mihoyo.platform.account.miyosummer.presenter.OneKeyLoginPresenter presenter = oneKeyLoginFragment.getPresenter();
        if (presenter != null) {
            presenter.login();
        }
    }

    @android.annotation.SuppressLint({"SetTextI18n"})
    private final void setupViews(android.content.Context context) {
        android.widget.Button button = this.btnLogin;
        android.widget.TextView textView = null;
        if (button == null) {
            kotlin.jvm.internal.K.S("btnLogin");
            button = null;
        }
        android.view.ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = com.mihoyo.platform.account.miyosummer.utils.PorteScreenUtils.INSTANCE.getDesignHeight(context, 46);
        }
        android.widget.ImageView imageView = this.ivClose;
        if (imageView == null) {
            kotlin.jvm.internal.K.S("ivClose");
            imageView = null;
        }
        imageView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.x
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment.setupViews$lambda$3(this.a, view);
            }
        });
        android.widget.TextView textView2 = this.tvOther;
        if (textView2 == null) {
            kotlin.jvm.internal.K.S("tvOther");
            textView2 = null;
        }
        textView2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.y
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment.setupViews$lambda$6(this.a, view);
            }
        });
        android.widget.TextView textView3 = this.tvPhone;
        if (textView3 == null) {
            kotlin.jvm.internal.K.S("tvPhone");
            textView3 = null;
        }
        textView3.setText(this.phoneInfo.getNumber());
        com.mihoyo.platform.account.sdk.utils.PorteTools porteTools = com.mihoyo.platform.account.sdk.utils.PorteTools.INSTANCE;
        java.lang.String telecom = this.phoneInfo.getTelecom();
        if (telecom == null) {
            telecom = "";
        }
        java.lang.String operatorName = porteTools.getOperatorName(telecom);
        if (operatorName.length() > 0) {
            android.widget.TextView textView4 = this.tvRemart;
            if (textView4 == null) {
                kotlin.jvm.internal.K.S("tvRemart");
            } else {
                textView = textView4;
            }
            textView.setText(operatorName + "提供本机号码认证服务");
        }
        setupAgreementView(context);
        setupLoginButton(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3(com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment oneKeyLoginFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(oneKeyLoginFragment, "this$0");
        if (com.mihoyo.platform.account.miyosummer.view.config.SwitchManager.INSTANCE.hasAccountListLogin()) {
            com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
            if (switchTabListener != null) {
                switchTabListener.onAccountListLogin();
                return;
            }
            return;
        }
        androidx.fragment.app.FragmentActivity activity = oneKeyLoginFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        com.mihoyo.platform.account.sdk.callback.ILoginCallback loginCallback$mys_release = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getLoginCallback$mys_release();
        if (loginCallback$mys_release != null) {
            loginCallback$mys_release.onClose(com.mihoyo.platform.account.sdk.constant.CloseReason.CLICK_CLOSE.getReason());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$6(com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment oneKeyLoginFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(oneKeyLoginFragment, "this$0");
        com.mihoyo.platform.account.sdk.report.PorteUITracking.reportOneKeyLogin$default(com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE, com.mihoyo.platform.account.sdk.constant.OneKeyLoginStage.CLICK_OTHER_TAB.getStage(), null, null, 6, null);
        if (com.mihoyo.platform.account.miyosummer.view.config.SwitchManager.INSTANCE.hasSmsLogin()) {
            com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.Companion.getResumeData().putBoolean(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_AGREE, oneKeyLoginFragment.isAgreementChecked());
            com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
            if (switchTabListener != null) {
                switchTabListener.onPhonelogin();
                return;
            }
            return;
        }
        com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.Companion.getResumeData().putBoolean(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_AGREE, oneKeyLoginFragment.isAgreementChecked());
        com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener2 = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
        if (switchTabListener2 != null) {
            switchTabListener2.onAccountLogin();
        }
    }

    private final void showAgreementDialog(android.content.Context context) {
        com.mihoyo.platform.account.miyosummer.dialog.ConfirmDialog.Companion companion = com.mihoyo.platform.account.miyosummer.dialog.ConfirmDialog.Companion;
        com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils agreementSpanUtils = com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils.INSTANCE;
        java.lang.String protocolName = this.phoneInfo.getProtocolName();
        if (protocolName == null) {
            protocolName = "";
        }
        java.lang.String protocolUrl = this.phoneInfo.getProtocolUrl();
        companion.show(context, com.mihoyo.platform.account.sdk.constant.Tips.AGREEMENT_TITLE, agreementSpanUtils.getOneKeyAgreementDialogSpan(context, protocolName, protocolUrl != null ? protocolUrl : ""), com.mihoyo.platform.account.sdk.constant.Tips.DISAGREE, com.mihoyo.platform.account.sdk.constant.Tips.AGREE, new com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment.showAgreementDialog.1
            @Override // com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener
            public void onNegativeButtonClick() {
            }

            @Override // com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener
            public void onPositiveButtonClick() {
                android.widget.ImageView imageView = com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment.this.ivAgreeCheck;
                if (imageView != null) {
                    imageView.setSelected(true);
                }
                android.widget.Button button = com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment.this.btnLogin;
                if (button == null) {
                    kotlin.jvm.internal.K.S("btnLogin");
                    button = null;
                }
                button.performClick();
            }
        }, (64 & 64) != 0 ? false : false);
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.login.BaseLoginFragment, com.mihoyo.platform.account.miyosummer.view.common.BaseFragment
    public void onCreate(@D60.m android.os.Bundle bundle) {
        super.onCreate(bundle);
        com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.setOnekeyLoginType(com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.INSTANCE.getOneKeyLoginType());
        com.mihoyo.platform.account.sdk.report.PorteUITracking.reportOneKeyLogin$default(com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE, com.mihoyo.platform.account.sdk.constant.OneKeyLoginStage.OPEN_ONEKEY_LOGIN_VIEW.getStage(), null, null, 6, null);
    }

    @D60.m
    public android.view.View onCreateView(@D60.l android.view.LayoutInflater layoutInflater, @D60.m android.view.ViewGroup viewGroup, @D60.m android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(layoutInflater, "inflater");
        android.view.View viewInflate = layoutInflater.inflate(com.mihoyo.platform.account.miyosummer.R.layout.porte_fragment_onekey_login, viewGroup, false);
        kotlin.jvm.internal.K.o(viewInflate, "rootView");
        initViews(viewInflate);
        com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.setCurrentFragment(com.mihoyo.platform.account.miyosummer.constant.LoginFragments.ONEKEY_LOGIN);
        android.content.Context context = getContext();
        if (context != null) {
            setupViews(context);
        }
        return viewInflate;
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.login.BaseLoginFragment
    public void onDestroy() {
        com.mihoyo.platform.account.sdk.report.PorteUITracking.reportOneKeyLogin$default(com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE, com.mihoyo.platform.account.sdk.constant.OneKeyLoginStage.CLOSE_ONEKEY_LOGIN_VIEW.getStage(), null, null, 6, null);
        super.onDestroy();
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.login.BaseLoginFragment
    public void setLoginTopImage() {
    }

    public OneKeyLoginFragment() {
        this(new com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo(null, null, null, null, null, 31, null));
        com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("OneKeyLoginFragment reConstruct");
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.login.BaseLoginFragment
    @D60.m
    public com.mihoyo.platform.account.miyosummer.presenter.OneKeyLoginPresenter getPresenter() {
        androidx.fragment.app.FragmentActivity baseActivity = getBaseActivity();
        if (baseActivity != null) {
            return new com.mihoyo.platform.account.miyosummer.presenter.OneKeyLoginPresenter(baseActivity, new com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.OneKeyLoginFragment$presenter$1$1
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
        }
        return null;
    }
}
