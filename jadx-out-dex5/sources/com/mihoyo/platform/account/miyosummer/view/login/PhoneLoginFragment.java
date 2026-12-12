package com.mihoyo.platform.account.miyosummer.view.login;

@kotlin.jvm.internal.r0({"SMAP\nPhoneLoginFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneLoginFragment.kt\ncom/mihoyo/platform/account/miyosummer/view/login/PhoneLoginFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,300:1\n1#2:301\n58#3:302\n71#3,10:303\n93#3,3:313\n*S KotlinDebug\n*F\n+ 1 PhoneLoginFragment.kt\ncom/mihoyo/platform/account/miyosummer/view/login/PhoneLoginFragment\n*L\n237#1:302\n237#1:303,10\n237#1:313,3\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PhoneLoginFragment extends com.mihoyo.platform.account.miyosummer.view.login.BaseLoginFragment<com.mihoyo.platform.account.miyosummer.presenter.PhoneLoginPresenter> {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.Companion Companion = new com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.Companion(null);

    @D60.l
    private static final java.lang.String TAG = "PhoneLoginFragment";

    @D60.l
    private static android.os.Bundle resumeData = new android.os.Bundle();

    @D60.m
    private android.widget.Button btnGetCaptcha;
    private com.google.android.material.textfield.TextInputEditText editPhoneNumber;

    @D60.m
    private android.widget.ImageView ivAgreeCheck;
    private android.widget.LinearLayout ivClear;
    private android.widget.ImageView ivClose;
    private android.widget.ImageView ivTopBg;
    private android.view.View linePhoneNumber;
    private android.view.View lineTab;
    private android.widget.TextView tvAccountLoginTab;
    private android.widget.TextView tvAgreement;
    private android.widget.TextView tvQuestion;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final java.lang.String getPhone() {
            java.lang.String string = getResumeData().getString(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, "");
            kotlin.jvm.internal.K.o(string, "resumeData.getString(ARG_PARAM_ACCOUNT, \"\")");
            return string;
        }

        @D60.l
        public final android.os.Bundle getResumeData() {
            return com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.resumeData;
        }

        @D60.l
        public final java.lang.String getTAG() {
            return com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.TAG;
        }

        @kz.n
        @D60.l
        public final com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment newInstance(@D60.l java.lang.String str, boolean z) {
            kotlin.jvm.internal.K.p(str, "phone");
            com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment phoneLoginFragment = new com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment();
            android.os.Bundle bundle = new android.os.Bundle();
            bundle.putString(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, str);
            bundle.putBoolean(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_AGREE, z);
            phoneLoginFragment.setArguments(bundle);
            return phoneLoginFragment;
        }

        public final void setResumeData(@D60.l android.os.Bundle bundle) {
            kotlin.jvm.internal.K.p(bundle, "<set-?>");
            com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.resumeData = bundle;
        }

        private Companion() {
        }

        @kz.n
        @D60.l
        public final com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment newInstance(@D60.l android.os.Bundle bundle) {
            kotlin.jvm.internal.K.p(bundle, "bundle");
            com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment phoneLoginFragment = new com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment();
            phoneLoginFragment.setArguments(bundle);
            return phoneLoginFragment;
        }

        @kz.n
        @D60.l
        public final com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment newInstance() {
            return new com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment();
        }
    }

    private final void clearEditFocus() {
        android.view.View view = this.editPhoneNumber;
        if (view == null) {
            kotlin.jvm.internal.K.S("editPhoneNumber");
            view = null;
        }
        view.clearFocus();
    }

    private final void disableGetCaptchaButton(android.content.Context context) {
        android.widget.Button button = this.btnGetCaptcha;
        if (button != null) {
            button.setEnabled(false);
            button.setBackground(d2.d.getDrawable(context, com.mihoyo.platform.account.miyosummer.R.drawable.porte_login_btn_disable));
            button.setTextColor(d2.d.getColor(context, com.mihoyo.platform.account.miyosummer.R.color.text_gray));
        }
    }

    private final void enableGetCaptchaButton(android.content.Context context) {
        android.widget.Button button = this.btnGetCaptcha;
        if (button != null) {
            button.setEnabled(true);
            button.setBackground(d2.d.getDrawable(context, com.mihoyo.platform.account.miyosummer.R.drawable.porte_login_btn_enable));
            button.setTextColor(d2.d.getColor(context, com.mihoyo.platform.account.miyosummer.R.color.white));
        }
    }

    private final void initViews(android.view.View view) {
        android.view.View viewFindViewById = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.phone_login_iv_close);
        kotlin.jvm.internal.K.o(viewFindViewById, "rootView.findViewById(R.id.phone_login_iv_close)");
        this.ivClose = (android.widget.ImageView) viewFindViewById;
        android.view.View viewFindViewById2 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.phone_login_iv_bg);
        kotlin.jvm.internal.K.o(viewFindViewById2, "rootView.findViewById(R.id.phone_login_iv_bg)");
        this.ivTopBg = (android.widget.ImageView) viewFindViewById2;
        android.view.View viewFindViewById3 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.phone_login_tv_account_tab);
        kotlin.jvm.internal.K.o(viewFindViewById3, "rootView.findViewById(R.…one_login_tv_account_tab)");
        this.tvAccountLoginTab = (android.widget.TextView) viewFindViewById3;
        this.btnGetCaptcha = (android.widget.Button) view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.phone_login_btn_captcha);
        com.google.android.material.textfield.TextInputEditText textInputEditTextFindViewById = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.phone_login_edit_number);
        kotlin.jvm.internal.K.o(textInputEditTextFindViewById, "rootView.findViewById(R.….phone_login_edit_number)");
        this.editPhoneNumber = textInputEditTextFindViewById;
        android.view.View viewFindViewById4 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.phone_login_line_edit);
        kotlin.jvm.internal.K.o(viewFindViewById4, "rootView.findViewById(R.id.phone_login_line_edit)");
        this.linePhoneNumber = viewFindViewById4;
        android.view.View viewFindViewById5 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.phone_login_btn_clear);
        kotlin.jvm.internal.K.o(viewFindViewById5, "rootView.findViewById(R.id.phone_login_btn_clear)");
        this.ivClear = (android.widget.LinearLayout) viewFindViewById5;
        this.ivAgreeCheck = (android.widget.ImageView) view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.phone_login_iv_agree_check);
        android.view.View viewFindViewById6 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.phone_login_tv_agreement);
        kotlin.jvm.internal.K.o(viewFindViewById6, "rootView.findViewById(R.…phone_login_tv_agreement)");
        this.tvAgreement = (android.widget.TextView) viewFindViewById6;
        android.view.View viewFindViewById7 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.phone_login_tv_question);
        kotlin.jvm.internal.K.o(viewFindViewById7, "rootView.findViewById(R.….phone_login_tv_question)");
        this.tvQuestion = (android.widget.TextView) viewFindViewById7;
        android.view.View viewFindViewById8 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.phone_line_tab);
        kotlin.jvm.internal.K.o(viewFindViewById8, "rootView.findViewById(R.id.phone_line_tab)");
        this.lineTab = viewFindViewById8;
        setLoginTopImage();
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
    public static final com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment newInstance() {
        return Companion.newInstance();
    }

    private final void setupAgreementView(android.content.Context context) {
        final android.widget.ImageView imageView = this.ivAgreeCheck;
        if (imageView != null) {
            imageView.setImageDrawable(com.mihoyo.platform.account.miyosummer.utils.DrawableUtils.INSTANCE.newSelectedDrawable(d2.d.getDrawable(context, com.mihoyo.platform.account.miyosummer.R.drawable.porte_uncheck), d2.d.getDrawable(context, com.mihoyo.platform.account.miyosummer.R.drawable.porte_checked)));
            imageView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.D
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.setupAgreementView$lambda$14$lambda$13(imageView, view);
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
        textView.setText(com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils.INSTANCE.getAgreementNoticeSpan(context));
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
    public static final void setupAgreementView$lambda$14$lambda$13(android.widget.ImageView imageView, android.view.View view) {
        kotlin.jvm.internal.K.p(imageView, "$this_apply");
        imageView.setSelected(!imageView.isSelected());
    }

    private final void setupClearIcon(android.content.Context context) {
        android.widget.LinearLayout linearLayout = this.ivClear;
        if (linearLayout == null) {
            kotlin.jvm.internal.K.S("ivClear");
            linearLayout = null;
        }
        linearLayout.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.C
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.setupClearIcon$lambda$12(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupClearIcon$lambda$12(com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment phoneLoginFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(phoneLoginFragment, "this$0");
        androidx.appcompat.widget.AppCompatEditText appCompatEditText = phoneLoginFragment.editPhoneNumber;
        if (appCompatEditText == null) {
            kotlin.jvm.internal.K.S("editPhoneNumber");
            appCompatEditText = null;
        }
        android.text.Editable text = appCompatEditText.getText();
        if (text != null) {
            text.clear();
        }
    }

    private final void setupEditView(final android.content.Context context) {
        android.widget.TextView textView = this.editPhoneNumber;
        android.widget.TextView textView2 = null;
        if (textView == null) {
            kotlin.jvm.internal.K.S("editPhoneNumber");
            textView = null;
        }
        textView.setFilters(new android.text.InputFilter[]{new android.text.InputFilter.LengthFilter(11)});
        android.widget.TextView textView3 = this.editPhoneNumber;
        if (textView3 == null) {
            kotlin.jvm.internal.K.S("editPhoneNumber");
            textView3 = null;
        }
        textView3.setText(getParamAccount());
        android.view.View view = this.editPhoneNumber;
        if (view == null) {
            kotlin.jvm.internal.K.S("editPhoneNumber");
            view = null;
        }
        view.setOnFocusChangeListener(new android.view.View.OnFocusChangeListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.H
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(android.view.View view2, boolean z) {
                com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.setupEditView$lambda$15(this.a, context, view2, z);
            }
        });
        android.widget.TextView textView4 = this.editPhoneNumber;
        if (textView4 == null) {
            kotlin.jvm.internal.K.S("editPhoneNumber");
        } else {
            textView2 = textView4;
        }
        textView2.addTextChangedListener(new android.text.TextWatcher() { // from class: com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment$setupEditView$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@D60.m android.text.Editable editable) {
                this.this$0.updateBtnStatus(context);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@D60.m java.lang.CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@D60.m java.lang.CharSequence charSequence, int i, int i2, int i3) {
            }
        });
        updateBtnStatus(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupEditView$lambda$15(com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment phoneLoginFragment, android.content.Context context, android.view.View view, boolean z) {
        kotlin.jvm.internal.K.p(phoneLoginFragment, "this$0");
        kotlin.jvm.internal.K.p(context, "$context");
        android.view.View view2 = null;
        if (!z) {
            android.view.View view3 = phoneLoginFragment.linePhoneNumber;
            if (view3 == null) {
                kotlin.jvm.internal.K.S("linePhoneNumber");
            } else {
                view2 = view3;
            }
            view2.setBackgroundColor(d2.d.getColor(context, com.mihoyo.platform.account.miyosummer.R.color.line_gray));
            return;
        }
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.CLICK_PHONE_EDIT.getStage());
        android.view.View view4 = phoneLoginFragment.linePhoneNumber;
        if (view4 == null) {
            kotlin.jvm.internal.K.S("linePhoneNumber");
        } else {
            view2 = view4;
        }
        view2.setBackgroundColor(d2.d.getColor(context, com.mihoyo.platform.account.miyosummer.R.color.mys_blue));
    }

    private final void setupGetCaptchaButton(final android.content.Context context) {
        disableGetCaptchaButton(context);
        android.widget.Button button = this.btnGetCaptcha;
        if (button != null) {
            button.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.B
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.setupGetCaptchaButton$lambda$11(this.a, context, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupGetCaptchaButton$lambda$11(com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment phoneLoginFragment, android.content.Context context, android.view.View view) {
        kotlin.jvm.internal.K.p(phoneLoginFragment, "this$0");
        kotlin.jvm.internal.K.p(context, "$context");
        phoneLoginFragment.clearEditFocus();
        if (!phoneLoginFragment.isAgreementChecked()) {
            phoneLoginFragment.showAgreementDialog(context);
            return;
        }
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.CLICK_CAPTCHA_BTN.getStage());
        com.mihoyo.platform.account.miyosummer.presenter.PhoneLoginPresenter presenter = phoneLoginFragment.getPresenter();
        if (presenter != null) {
            androidx.appcompat.widget.AppCompatEditText appCompatEditText = phoneLoginFragment.editPhoneNumber;
            androidx.appcompat.widget.AppCompatEditText appCompatEditText2 = null;
            if (appCompatEditText == null) {
                kotlin.jvm.internal.K.S("editPhoneNumber");
                appCompatEditText = null;
            }
            if (presenter.verifyPhoneNumber(java.lang.String.valueOf(appCompatEditText.getText()))) {
                android.os.Bundle bundle = resumeData;
                androidx.appcompat.widget.AppCompatEditText appCompatEditText3 = phoneLoginFragment.editPhoneNumber;
                if (appCompatEditText3 == null) {
                    kotlin.jvm.internal.K.S("editPhoneNumber");
                    appCompatEditText3 = null;
                }
                bundle.putString(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, java.lang.String.valueOf(appCompatEditText3.getText()));
                bundle.putString("password", "");
                bundle.putBoolean(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_AGREE, phoneLoginFragment.isAgreementChecked());
                com.mihoyo.platform.account.miyosummer.presenter.PhoneLoginPresenter presenter2 = phoneLoginFragment.getPresenter();
                if (presenter2 != null) {
                    androidx.appcompat.widget.AppCompatEditText appCompatEditText4 = phoneLoginFragment.editPhoneNumber;
                    if (appCompatEditText4 == null) {
                        kotlin.jvm.internal.K.S("editPhoneNumber");
                    } else {
                        appCompatEditText2 = appCompatEditText4;
                    }
                    presenter2.sendCaptcha(java.lang.String.valueOf(appCompatEditText2.getText()));
                }
            }
        }
    }

    private final void setupSwitchTap(android.content.Context context) {
        android.widget.TextView textView = this.tvAccountLoginTab;
        android.widget.TextView textView2 = null;
        if (textView == null) {
            kotlin.jvm.internal.K.S("tvAccountLoginTab");
            textView = null;
        }
        textView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.E
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.setupSwitchTap$lambda$9(this.a, view);
            }
        });
        if (com.mihoyo.platform.account.miyosummer.view.config.SwitchManager.INSTANCE.hasPwdLogin()) {
            return;
        }
        android.widget.TextView textView3 = this.tvAccountLoginTab;
        if (textView3 == null) {
            kotlin.jvm.internal.K.S("tvAccountLoginTab");
            textView3 = null;
        }
        textView3.setVisibility(8);
        android.view.View view = this.lineTab;
        if (view == null) {
            kotlin.jvm.internal.K.S("lineTab");
            view = null;
        }
        view.setVisibility(8);
        android.widget.TextView textView4 = this.tvQuestion;
        if (textView4 == null) {
            kotlin.jvm.internal.K.S("tvQuestion");
        } else {
            textView2 = textView4;
        }
        textView2.setGravity(17);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupSwitchTap$lambda$9(com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment phoneLoginFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(phoneLoginFragment, "this$0");
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.CLICK_PWD_LOGIN_TAB.getStage());
        android.os.Bundle bundle = resumeData;
        androidx.appcompat.widget.AppCompatEditText appCompatEditText = phoneLoginFragment.editPhoneNumber;
        if (appCompatEditText == null) {
            kotlin.jvm.internal.K.S("editPhoneNumber");
            appCompatEditText = null;
        }
        bundle.putString(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, java.lang.String.valueOf(appCompatEditText.getText()));
        bundle.putString("password", "");
        bundle.putBoolean(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_AGREE, phoneLoginFragment.isAgreementChecked());
        com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.Companion.getResumeData().putBoolean(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_AGREE, phoneLoginFragment.isAgreementChecked());
        com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
        if (switchTabListener != null) {
            switchTabListener.onAccountLogin();
        }
    }

    private final void setupViews(final android.content.Context context) {
        android.view.ViewGroup.LayoutParams layoutParams;
        android.widget.ImageView imageView = this.ivTopBg;
        android.widget.TextView textView = null;
        if (imageView == null) {
            kotlin.jvm.internal.K.S("ivTopBg");
            imageView = null;
        }
        android.view.ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        com.mihoyo.platform.account.miyosummer.utils.PorteScreenUtils porteScreenUtils = com.mihoyo.platform.account.miyosummer.utils.PorteScreenUtils.INSTANCE;
        int screenWidth = porteScreenUtils.getScreenWidth(context);
        layoutParams2.width = screenWidth;
        layoutParams2.height = (screenWidth * 188) / 375;
        android.widget.Button button = this.btnGetCaptcha;
        if (button != null && (layoutParams = button.getLayoutParams()) != null) {
            layoutParams.height = porteScreenUtils.getDesignHeight(context, 46);
        }
        android.widget.ImageView imageView2 = this.ivClose;
        if (imageView2 == null) {
            kotlin.jvm.internal.K.S("ivClose");
            imageView2 = null;
        }
        imageView2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.F
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.setupViews$lambda$4(this.a, view);
            }
        });
        android.widget.TextView textView2 = this.tvQuestion;
        if (textView2 == null) {
            kotlin.jvm.internal.K.S("tvQuestion");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.G
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.setupViews$lambda$6(context, this, view);
            }
        });
        setupSwitchTap(context);
        setupGetCaptchaButton(context);
        setupEditView(context);
        setupClearIcon(context);
        setupAgreementView(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4(com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment phoneLoginFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(phoneLoginFragment, "this$0");
        if (com.mihoyo.platform.account.miyosummer.view.config.SwitchManager.INSTANCE.hasAccountListLogin()) {
            com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
            if (switchTabListener != null) {
                switchTabListener.onAccountListLogin();
                return;
            }
            return;
        }
        androidx.fragment.app.FragmentActivity activity = phoneLoginFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        com.mihoyo.platform.account.sdk.callback.ILoginCallback loginCallback$mys_release = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getLoginCallback$mys_release();
        if (loginCallback$mys_release != null) {
            loginCallback$mys_release.onClose(com.mihoyo.platform.account.sdk.constant.CloseReason.CLICK_CLOSE.getReason());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$6(android.content.Context context, com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment phoneLoginFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(context, "$context");
        kotlin.jvm.internal.K.p(phoneLoginFragment, "this$0");
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.CLICK_QUESTION_TAB.getStage());
        android.os.Bundle bundle = resumeData;
        androidx.appcompat.widget.AppCompatEditText appCompatEditText = phoneLoginFragment.editPhoneNumber;
        if (appCompatEditText == null) {
            kotlin.jvm.internal.K.S("editPhoneNumber");
            appCompatEditText = null;
        }
        bundle.putString(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, java.lang.String.valueOf(appCompatEditText.getText()));
        bundle.putString("password", "");
        bundle.putBoolean(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_AGREE, phoneLoginFragment.isAgreementChecked());
        com.mihoyo.platform.account.miyosummer.view.login.HelpCenter.INSTANCE.openHelpCenterWeb(context);
    }

    private final void showAgreementDialog(android.content.Context context) {
        com.mihoyo.platform.account.miyosummer.dialog.ConfirmDialog.Companion.show(context, com.mihoyo.platform.account.sdk.constant.Tips.AGREEMENT_TITLE, com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils.INSTANCE.getAgreementDialogSpan(context), com.mihoyo.platform.account.sdk.constant.Tips.DISAGREE, com.mihoyo.platform.account.sdk.constant.Tips.AGREE, new com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.showAgreementDialog.1
            @Override // com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener
            public void onNegativeButtonClick() {
            }

            @Override // com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener
            public void onPositiveButtonClick() {
                android.widget.ImageView imageView = com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.this.ivAgreeCheck;
                if (imageView != null) {
                    imageView.setSelected(true);
                }
                android.widget.Button button = com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.this.btnGetCaptcha;
                if (button != null) {
                    button.performClick();
                }
            }
        }, (64 & 64) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateBtnStatus(android.content.Context context) {
        androidx.appcompat.widget.AppCompatEditText appCompatEditText = this.editPhoneNumber;
        android.widget.LinearLayout linearLayout = null;
        if (appCompatEditText == null) {
            kotlin.jvm.internal.K.S("editPhoneNumber");
            appCompatEditText = null;
        }
        android.text.Editable text = appCompatEditText.getText();
        if (text == null || text.length() == 0) {
            android.widget.LinearLayout linearLayout2 = this.ivClear;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.K.S("ivClear");
            } else {
                linearLayout = linearLayout2;
            }
            linearLayout.setVisibility(8);
            disableGetCaptchaButton(context);
            return;
        }
        android.widget.LinearLayout linearLayout3 = this.ivClear;
        if (linearLayout3 == null) {
            kotlin.jvm.internal.K.S("ivClear");
        } else {
            linearLayout = linearLayout3;
        }
        linearLayout.setVisibility(0);
        enableGetCaptchaButton(context);
    }

    @D60.m
    public android.view.View onCreateView(@D60.l android.view.LayoutInflater layoutInflater, @D60.m android.view.ViewGroup viewGroup, @D60.m android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(layoutInflater, "inflater");
        android.view.View viewInflate = layoutInflater.inflate(com.mihoyo.platform.account.miyosummer.R.layout.porte_fragment_phone_login, viewGroup, false);
        kotlin.jvm.internal.K.o(viewInflate, "rootView");
        initViews(viewInflate);
        com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.setCurrentFragment(com.mihoyo.platform.account.miyosummer.constant.LoginFragments.PHONE_LOGIN);
        android.content.Context context = getContext();
        if (context != null) {
            setupViews(context);
        }
        return viewInflate;
    }

    public void onPause() {
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.CLOSE_PHONE_LOGIN_VIEW.getStage());
        super.onPause();
    }

    public void onResume() {
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportSmsLogin(com.mihoyo.platform.account.sdk.constant.SmsLoginStage.OPEN_PHONE_LOGIN_VIEW.getStage());
        super.onResume();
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

    @kz.n
    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment newInstance(@D60.l android.os.Bundle bundle) {
        return Companion.newInstance(bundle);
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.login.BaseLoginFragment
    @D60.m
    public com.mihoyo.platform.account.miyosummer.presenter.PhoneLoginPresenter getPresenter() {
        androidx.fragment.app.FragmentActivity baseActivity = getBaseActivity();
        com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener iLoginStateListener = null;
        if (baseActivity != null) {
            return new com.mihoyo.platform.account.miyosummer.presenter.PhoneLoginPresenter(baseActivity, iLoginStateListener, 2, iLoginStateListener);
        }
        return null;
    }

    @kz.n
    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment newInstance(@D60.l java.lang.String str, boolean z) {
        return Companion.newInstance(str, z);
    }
}
