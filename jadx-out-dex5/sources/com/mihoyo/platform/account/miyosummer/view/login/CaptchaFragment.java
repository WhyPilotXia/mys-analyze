package com.mihoyo.platform.account.miyosummer.view.login;

@kotlin.jvm.internal.r0({"SMAP\nCaptchaFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptchaFragment.kt\ncom/mihoyo/platform/account/miyosummer/view/login/CaptchaFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n1#2:248\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CaptchaFragment extends com.mihoyo.platform.account.miyosummer.view.login.BaseLoginFragment<com.mihoyo.platform.account.miyosummer.presenter.CaptchaPresenter> {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment.Companion Companion = new com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment.Companion(null);

    @D60.l
    private static final java.lang.String TAG = "CaptchaFragment";

    @D60.m
    private android.widget.TextView btnSendCaptcha;

    @D60.m
    private com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView editCode;
    private android.widget.ImageView ivBack;
    private android.widget.ImageView ivTopBg;
    private final int msgFlag = 101;

    @D60.l
    private java.lang.String phoneNumber = "";
    private android.os.Handler timeHandler;
    private android.widget.TextView tvNotice;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final java.lang.String getTAG() {
            return com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment.TAG;
        }

        @kz.n
        @D60.l
        public final com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment newInstance(@D60.l java.lang.String str, boolean z, int i) {
            kotlin.jvm.internal.K.p(str, "phone");
            com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment captchaFragment = new com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment();
            android.os.Bundle bundle = new android.os.Bundle();
            bundle.putString(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, str);
            bundle.putBoolean(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_CAPTCHA_IS_NEW, z);
            bundle.putInt(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_CAPTCHA_COUNT, i);
            captchaFragment.setArguments(bundle);
            return captchaFragment;
        }

        private Companion() {
        }
    }

    /* renamed from: com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment$setupEditView$1, reason: invalid class name */
    public static final class AnonymousClass1 implements com.mihoyo.platform.account.miyosummer.widgets.ICodeChangeListener {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCodeChange$lambda$0(com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment captchaFragment, java.lang.String str) {
            kotlin.jvm.internal.K.p(captchaFragment, "this$0");
            com.mihoyo.platform.account.miyosummer.presenter.CaptchaPresenter presenter = captchaFragment.getPresenter();
            if (presenter != null) {
                presenter.login(captchaFragment.phoneNumber, str);
            }
        }

        @Override // com.mihoyo.platform.account.miyosummer.widgets.ICodeChangeListener
        public void onClick() {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.CLICK_CAPTCHA_EDIT.getStage());
        }

        @Override // com.mihoyo.platform.account.miyosummer.widgets.ICodeChangeListener
        public void onCodeChange(@D60.m final java.lang.String str) {
            if (str == null || str.length() != 6) {
                return;
            }
            com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment.this.hideKeyboard();
            android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper());
            final com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment captchaFragment = com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment.this;
            handler.postDelayed(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.miyosummer.view.login.w
                @Override // java.lang.Runnable
                public final void run() {
                    com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment.AnonymousClass1.onCodeChange$lambda$0(captchaFragment, str);
                }
            }, 100L);
        }
    }

    private final void disableSendCaptcha(android.content.Context context) {
        android.widget.TextView textView = this.btnSendCaptcha;
        if (textView != null) {
            textView.setTextColor(d2.d.getColor(context, com.mihoyo.platform.account.miyosummer.R.color.text_gray));
        }
        android.widget.TextView textView2 = this.btnSendCaptcha;
        if (textView2 == null) {
            return;
        }
        textView2.setEnabled(false);
    }

    private final void enableSendCaptcha(android.content.Context context) {
        android.widget.TextView textView = this.btnSendCaptcha;
        if (textView != null) {
            textView.setText("获取验证码");
        }
        android.widget.TextView textView2 = this.btnSendCaptcha;
        if (textView2 != null) {
            textView2.setTextColor(d2.d.getColor(context, com.mihoyo.platform.account.miyosummer.R.color.mys_blue));
        }
        android.widget.TextView textView3 = this.btnSendCaptcha;
        if (textView3 == null) {
            return;
        }
        textView3.setEnabled(true);
    }

    private final void initViews(android.view.View view) {
        android.view.View viewFindViewById = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.captcha_iv_back);
        kotlin.jvm.internal.K.o(viewFindViewById, "rootView.findViewById(R.id.captcha_iv_back)");
        this.ivBack = (android.widget.ImageView) viewFindViewById;
        android.view.View viewFindViewById2 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.captcha_iv_bg);
        kotlin.jvm.internal.K.o(viewFindViewById2, "rootView.findViewById(R.id.captcha_iv_bg)");
        this.ivTopBg = (android.widget.ImageView) viewFindViewById2;
        this.editCode = (com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView) view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.captcha_edit_view);
        android.view.View viewFindViewById3 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.captcha_tv_note);
        kotlin.jvm.internal.K.o(viewFindViewById3, "rootView.findViewById(R.id.captcha_tv_note)");
        this.tvNotice = (android.widget.TextView) viewFindViewById3;
        this.btnSendCaptcha = (android.widget.TextView) view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.captcha_tv_send);
        setLoginTopImage();
    }

    @kz.n
    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment newInstance(@D60.l java.lang.String str, boolean z, int i) {
        return Companion.newInstance(str, z, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onResume$lambda$3(com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment captchaFragment, android.view.View view, int i, android.view.KeyEvent keyEvent) {
        kotlin.jvm.internal.K.p(captchaFragment, "this$0");
        if (!(keyEvent.getAction() == 0) || !(i == 4)) {
            return false;
        }
        android.content.Context context = captchaFragment.getContext();
        if (context != null) {
            captchaFragment.showConfirmDialog(context);
        }
        return true;
    }

    private final void setupEditView(android.content.Context context) {
        com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView verificationCodeView = this.editCode;
        if (verificationCodeView != null) {
            verificationCodeView.setOnCodeChangeListener(new com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment.AnonymousClass1());
        }
    }

    @android.annotation.SuppressLint({"SetTextI18n"})
    private final void setupNoticeView(android.content.Context context) {
        java.lang.String asteriskPhone = com.mihoyo.platform.account.sdk.utils.PorteTools.INSTANCE.getAsteriskPhone(this.phoneNumber);
        android.widget.TextView textView = this.tvNotice;
        if (textView == null) {
            kotlin.jvm.internal.K.S("tvNotice");
            textView = null;
        }
        textView.setText("已发送至 " + asteriskPhone);
    }

    private final void setupSendCaptchaView(android.content.Context context) {
        android.widget.TextView textView = this.btnSendCaptcha;
        if (textView != null) {
            textView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.t
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment.setupSendCaptchaView$lambda$6(this.a, view);
                }
            });
        }
        android.os.Bundle arguments = getArguments();
        boolean z = arguments != null ? arguments.getBoolean(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_CAPTCHA_IS_NEW) : true;
        android.os.Bundle arguments2 = getArguments();
        startTimer(context, z, arguments2 != null ? arguments2.getInt(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_CAPTCHA_COUNT) : 60);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupSendCaptchaView$lambda$6(com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment captchaFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(captchaFragment, "this$0");
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.CLICK_SEND_CAPTCHA.getStage());
        com.mihoyo.platform.account.miyosummer.presenter.CaptchaPresenter presenter = captchaFragment.getPresenter();
        if (presenter != null) {
            presenter.sendCaptcha(captchaFragment.phoneNumber);
        }
    }

    private final void setupViews(final android.content.Context context) {
        android.widget.ImageView imageView = this.ivTopBg;
        android.widget.ImageView imageView2 = null;
        if (imageView == null) {
            kotlin.jvm.internal.K.S("ivTopBg");
            imageView = null;
        }
        android.view.ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int screenWidth = com.mihoyo.platform.account.miyosummer.utils.PorteScreenUtils.INSTANCE.getScreenWidth(context);
        layoutParams.width = screenWidth;
        layoutParams.height = (screenWidth * 188) / 375;
        android.widget.ImageView imageView3 = this.ivBack;
        if (imageView3 == null) {
            kotlin.jvm.internal.K.S("ivBack");
        } else {
            imageView2 = imageView3;
        }
        imageView2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.v
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment.setupViews$lambda$5(this.a, context, view);
            }
        });
        setupNoticeView(context);
        setupEditView(context);
        setupSendCaptchaView(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5(com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment captchaFragment, android.content.Context context, android.view.View view) {
        kotlin.jvm.internal.K.p(captchaFragment, "this$0");
        kotlin.jvm.internal.K.p(context, "$context");
        captchaFragment.showConfirmDialog(context);
    }

    private final void showConfirmDialog(android.content.Context context) {
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.OPEN_LOGIN_EXIT_VIEW.getStage());
        com.mihoyo.platform.account.miyosummer.dialog.ConfirmDialog.Companion.show(context, com.mihoyo.platform.account.sdk.constant.Tips.EXIT_DIALOG_TITLE, com.mihoyo.platform.account.sdk.constant.Tips.EXIT_DIALOG_MESSAGE, "取消", com.mihoyo.platform.account.sdk.constant.Tips.CONFIRM, new com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment.showConfirmDialog.1
            @Override // com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener
            public void onNegativeButtonClick() {
                com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.CLICK_LOGIN_EXIT_CANCEL.getStage());
            }

            @Override // com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener
            public void onPositiveButtonClick() {
                com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.CLICK_LOGIN_EXIT_CONFIRM.getStage());
                com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
                if (switchTabListener != null) {
                    switchTabListener.onPhonelogin();
                }
            }
        }, (64 & 64) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @android.annotation.SuppressLint({"SetTextI18n"})
    public final void startTimer(final android.content.Context context, boolean z, int i) {
        if (!z) {
            com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE.showToast(context, com.mihoyo.platform.account.sdk.constant.Tips.CAPTCHA_IS_SEND);
        }
        final kotlin.jvm.internal.k0.f fVar = new kotlin.jvm.internal.k0.f();
        fVar.a = i;
        android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper(), new android.os.Handler.Callback() { // from class: com.mihoyo.platform.account.miyosummer.view.login.u
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(android.os.Message message) {
                return com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment.startTimer$lambda$8(fVar, this, context, message);
            }
        });
        this.timeHandler = handler;
        android.os.Message messageObtain = android.os.Message.obtain();
        messageObtain.what = this.msgFlag;
        handler.sendMessage(messageObtain);
        disableSendCaptcha(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean startTimer$lambda$8(kotlin.jvm.internal.k0.f fVar, com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment captchaFragment, android.content.Context context, android.os.Message message) {
        kotlin.jvm.internal.K.p(fVar, "$time");
        kotlin.jvm.internal.K.p(captchaFragment, "this$0");
        kotlin.jvm.internal.K.p(context, "$context");
        kotlin.jvm.internal.K.p(message, "it");
        if (fVar.a <= 0) {
            captchaFragment.enableSendCaptcha(context);
            return false;
        }
        android.widget.TextView textView = captchaFragment.btnSendCaptcha;
        if (textView != null) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("重新发送（");
            int i = fVar.a;
            fVar.a = i - 1;
            sb.append(i);
            sb.append("s）");
            textView.setText(sb.toString());
        }
        android.os.Handler handler = captchaFragment.timeHandler;
        if (handler == null) {
            kotlin.jvm.internal.K.S("timeHandler");
            handler = null;
        }
        android.os.Message messageObtain = android.os.Message.obtain();
        messageObtain.what = captchaFragment.msgFlag;
        handler.sendMessageDelayed(messageObtain, 1000L);
        return false;
    }

    public final void hideKeyboard() {
        android.view.Window window;
        android.view.View decorView;
        try {
            androidx.fragment.app.FragmentActivity activity = getActivity();
            android.os.IBinder windowToken = null;
            android.view.inputmethod.InputMethodManager inputMethodManager = (android.view.inputmethod.InputMethodManager) (activity != null ? activity.getSystemService("input_method") : null);
            if (inputMethodManager != null) {
                androidx.fragment.app.FragmentActivity activity2 = getActivity();
                if (activity2 != null && (window = activity2.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                    windowToken = decorView.getWindowToken();
                }
                inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
            }
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    @D60.m
    public android.view.View onCreateView(@D60.l android.view.LayoutInflater layoutInflater, @D60.m android.view.ViewGroup viewGroup, @D60.m android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(layoutInflater, "inflater");
        android.view.View viewInflate = layoutInflater.inflate(com.mihoyo.platform.account.miyosummer.R.layout.porte_fragment_captcha, viewGroup, false);
        kotlin.jvm.internal.K.o(viewInflate, "rootView");
        initViews(viewInflate);
        com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.setCurrentFragment(com.mihoyo.platform.account.miyosummer.constant.LoginFragments.CAPTCHA_LOGIN);
        java.lang.String paramAccount = getParamAccount();
        if (paramAccount == null) {
            paramAccount = "";
        }
        this.phoneNumber = paramAccount;
        android.content.Context context = getContext();
        if (context != null) {
            setupViews(context);
        }
        return viewInflate;
    }

    public void onDestroyView() {
        super.onDestroyView();
        android.os.Handler handler = this.timeHandler;
        if (handler == null) {
            kotlin.jvm.internal.K.S("timeHandler");
            handler = null;
        }
        handler.removeMessages(this.msgFlag);
    }

    public void onPause() {
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.CLOSE_CAPTCHA_VIEW.getStage());
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.OPEN_CAPTCHA_VIEW.getStage());
        android.view.View view = getView();
        if (view != null) {
            view.setFocusableInTouchMode(true);
        }
        android.view.View view2 = getView();
        if (view2 != null) {
            view2.requestFocus();
        }
        android.view.View view3 = getView();
        if (view3 != null) {
            view3.setOnKeyListener(new android.view.View.OnKeyListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.s
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(android.view.View view4, int i, android.view.KeyEvent keyEvent) {
                    return com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment.onResume$lambda$3(this.a, view4, i, keyEvent);
                }
            });
        }
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.login.BaseLoginFragment
    public void setLoginTopImage() {
        java.lang.Integer topBgResId = com.mihoyo.platform.account.miyosummer.view.config.SwitchManager.INSTANCE.getTopBgResId();
        if (topBgResId != null) {
            int iIntValue = topBgResId.intValue();
            try {
                android.widget.ImageView imageView = this.ivTopBg;
                if (imageView == null) {
                    kotlin.jvm.internal.K.S("ivTopBg");
                    imageView = null;
                }
                imageView.setImageResource(iIntValue);
            } catch (java.lang.Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.login.BaseLoginFragment
    @D60.m
    public com.mihoyo.platform.account.miyosummer.presenter.CaptchaPresenter getPresenter() {
        androidx.fragment.app.FragmentActivity baseActivity = getBaseActivity();
        if (baseActivity != null) {
            return new com.mihoyo.platform.account.miyosummer.presenter.CaptchaPresenter(baseActivity, new com.mihoyo.platform.account.miyosummer.presenter.ICaptchaLoginStateListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.CaptchaFragment$presenter$1$1
                @Override // com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener
                public void onLoginEnd() {
                    com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView verificationCodeView = this.this$0.editCode;
                    if (verificationCodeView != null) {
                        verificationCodeView.clearText();
                    }
                }

                @Override // com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener
                public void onLoginStart() {
                    com.mihoyo.platform.account.miyosummer.presenter.ICaptchaLoginStateListener.DefaultImpls.onLoginStart(this);
                }

                @Override // com.mihoyo.platform.account.miyosummer.presenter.ICaptchaLoginStateListener
                public void onSendCaptchaSucceed(boolean z, int i) {
                    android.content.Context context = this.this$0.getContext();
                    if (context != null) {
                        this.this$0.startTimer(context, z, i);
                    }
                }
            });
        }
        return null;
    }
}
