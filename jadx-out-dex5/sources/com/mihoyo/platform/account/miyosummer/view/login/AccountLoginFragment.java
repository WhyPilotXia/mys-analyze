package com.mihoyo.platform.account.miyosummer.view.login;

@kotlin.jvm.internal.r0({"SMAP\nAccountLoginFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccountLoginFragment.kt\ncom/mihoyo/platform/account/miyosummer/view/login/AccountLoginFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,425:1\n1#2:426\n58#3:427\n71#3,10:428\n93#3,3:438\n58#3:441\n71#3,10:442\n93#3,3:452\n*S KotlinDebug\n*F\n+ 1 AccountLoginFragment.kt\ncom/mihoyo/platform/account/miyosummer/view/login/AccountLoginFragment\n*L\n251#1:427\n251#1:428,10\n251#1:438,3\n255#1:441\n255#1:442,10\n255#1:452,3\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class AccountLoginFragment extends com.mihoyo.platform.account.miyosummer.view.login.BaseLoginFragment<com.mihoyo.platform.account.miyosummer.presenter.AccountLoginPresenter> {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.Companion Companion = new com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.Companion(null);

    @D60.l
    private static final java.lang.String TAG = "AccountLoginFragment";

    @D60.l
    private static android.os.Bundle resumeData = new android.os.Bundle();

    @D60.m
    private android.widget.Button btnLogin;
    private com.google.android.material.textfield.TextInputEditText editAccount;
    private com.google.android.material.textfield.TextInputEditText editPassword;

    @D60.m
    private android.widget.ImageView ivAgreeCheck;
    private android.widget.LinearLayout ivClearAccount;
    private android.widget.LinearLayout ivClearPassword;
    private android.widget.ImageView ivClose;
    private android.widget.ImageView ivHide;
    private android.widget.ImageView ivTopBg;
    private android.view.View lineAccount;
    private android.view.View linePassword;
    private android.view.View lineTab;
    private android.widget.TextView tvAgreement;

    @D60.m
    private android.widget.TextView tvFastLogin;

    @D60.m
    private android.widget.TextView tvHistoryLogin;
    private android.widget.TextView tvPhoneLoginTab;
    private android.widget.TextView tvQuestion;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final android.os.Bundle getResumeData() {
            return com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.resumeData;
        }

        @D60.l
        public final java.lang.String getTAG() {
            return com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.TAG;
        }

        @kz.n
        @D60.l
        public final com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment newInstance(@D60.l java.lang.String str, @D60.l java.lang.String str2, boolean z) {
            kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT);
            kotlin.jvm.internal.K.p(str2, "password");
            com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment accountLoginFragment = new com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment();
            android.os.Bundle bundle = new android.os.Bundle();
            bundle.putString(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, str);
            bundle.putString("password", str2);
            bundle.putBoolean(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_AGREE, z);
            accountLoginFragment.setArguments(bundle);
            return accountLoginFragment;
        }

        public final void setResumeData(@D60.l android.os.Bundle bundle) {
            kotlin.jvm.internal.K.p(bundle, "<set-?>");
            com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.resumeData = bundle;
        }

        private Companion() {
        }

        @kz.n
        @D60.l
        public final com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment newInstance(@D60.l android.os.Bundle bundle) {
            kotlin.jvm.internal.K.p(bundle, "bundle");
            com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment accountLoginFragment = new com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment();
            accountLoginFragment.setArguments(bundle);
            return accountLoginFragment;
        }

        @kz.n
        @D60.l
        public final com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment newInstance() {
            return new com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment();
        }
    }

    private final void clearEditFocus() {
        android.view.View view = this.editAccount;
        android.view.View view2 = null;
        if (view == null) {
            kotlin.jvm.internal.K.S("editAccount");
            view = null;
        }
        view.clearFocus();
        android.view.View view3 = this.editPassword;
        if (view3 == null) {
            kotlin.jvm.internal.K.S("editPassword");
        } else {
            view2 = view3;
        }
        view2.clearFocus();
    }

    private final void disableLoginButton(android.content.Context context) {
        android.widget.Button button = this.btnLogin;
        if (button != null) {
            button.setEnabled(false);
            button.setBackground(d2.d.getDrawable(context, com.mihoyo.platform.account.miyosummer.R.drawable.porte_login_btn_disable));
            button.setTextColor(d2.d.getColor(context, com.mihoyo.platform.account.miyosummer.R.color.text_gray));
        }
    }

    private final void enableLoginButton(android.content.Context context) {
        android.widget.Button button = this.btnLogin;
        if (button != null) {
            button.setEnabled(true);
            button.setBackground(d2.d.getDrawable(context, com.mihoyo.platform.account.miyosummer.R.drawable.porte_login_btn_enable));
            button.setTextColor(d2.d.getColor(context, com.mihoyo.platform.account.miyosummer.R.color.white));
        }
    }

    private final void initViews(android.view.View view) {
        android.view.View viewFindViewById = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_iv_close);
        kotlin.jvm.internal.K.o(viewFindViewById, "rootView.findViewById(R.id.account_login_iv_close)");
        this.ivClose = (android.widget.ImageView) viewFindViewById;
        android.view.View viewFindViewById2 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_iv_bg);
        kotlin.jvm.internal.K.o(viewFindViewById2, "rootView.findViewById(R.id.account_login_iv_bg)");
        this.ivTopBg = (android.widget.ImageView) viewFindViewById2;
        com.google.android.material.textfield.TextInputEditText textInputEditTextFindViewById = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_edit_account);
        kotlin.jvm.internal.K.o(textInputEditTextFindViewById, "rootView.findViewById(R.…count_login_edit_account)");
        this.editAccount = textInputEditTextFindViewById;
        com.google.android.material.textfield.TextInputEditText textInputEditTextFindViewById2 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_edit_password);
        kotlin.jvm.internal.K.o(textInputEditTextFindViewById2, "rootView.findViewById(R.…ount_login_edit_password)");
        this.editPassword = textInputEditTextFindViewById2;
        android.view.View viewFindViewById3 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_line_account);
        kotlin.jvm.internal.K.o(viewFindViewById3, "rootView.findViewById(R.…count_login_line_account)");
        this.lineAccount = viewFindViewById3;
        android.view.View viewFindViewById4 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_line_password);
        kotlin.jvm.internal.K.o(viewFindViewById4, "rootView.findViewById(R.…ount_login_line_password)");
        this.linePassword = viewFindViewById4;
        android.view.View viewFindViewById5 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_iv_hide);
        kotlin.jvm.internal.K.o(viewFindViewById5, "rootView.findViewById(R.id.account_login_iv_hide)");
        this.ivHide = (android.widget.ImageView) viewFindViewById5;
        android.view.View viewFindViewById6 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_btn_clear_password);
        kotlin.jvm.internal.K.o(viewFindViewById6, "rootView.findViewById(R.…login_btn_clear_password)");
        this.ivClearPassword = (android.widget.LinearLayout) viewFindViewById6;
        android.view.View viewFindViewById7 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_btn_clear_account);
        kotlin.jvm.internal.K.o(viewFindViewById7, "rootView.findViewById(R.…_login_btn_clear_account)");
        this.ivClearAccount = (android.widget.LinearLayout) viewFindViewById7;
        this.ivAgreeCheck = (android.widget.ImageView) view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_iv_agree_check);
        android.view.View viewFindViewById8 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_tv_agreement);
        kotlin.jvm.internal.K.o(viewFindViewById8, "rootView.findViewById(R.…count_login_tv_agreement)");
        this.tvAgreement = (android.widget.TextView) viewFindViewById8;
        this.btnLogin = (android.widget.Button) view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_btn_login);
        android.view.View viewFindViewById9 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_tv_phone_tab);
        kotlin.jvm.internal.K.o(viewFindViewById9, "rootView.findViewById(R.…count_login_tv_phone_tab)");
        this.tvPhoneLoginTab = (android.widget.TextView) viewFindViewById9;
        android.view.View viewFindViewById10 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_tv_question);
        kotlin.jvm.internal.K.o(viewFindViewById10, "rootView.findViewById(R.…ccount_login_tv_question)");
        this.tvQuestion = (android.widget.TextView) viewFindViewById10;
        android.view.View viewFindViewById11 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_line_tab);
        kotlin.jvm.internal.K.o(viewFindViewById11, "rootView.findViewById(R.id.account_line_tab)");
        this.lineTab = viewFindViewById11;
        setLoginTopImage();
        if (com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getDebugEnable()) {
            this.tvFastLogin = (android.widget.TextView) view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_tv_fast_login);
            this.tvHistoryLogin = (android.widget.TextView) view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_tv_history_login);
        }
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
    public static final com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment newInstance() {
        return Companion.newInstance();
    }

    private final void setupAgreementView(android.content.Context context) {
        final android.widget.ImageView imageView = this.ivAgreeCheck;
        if (imageView != null) {
            imageView.setImageDrawable(com.mihoyo.platform.account.miyosummer.utils.DrawableUtils.INSTANCE.newSelectedDrawable(d2.d.getDrawable(context, com.mihoyo.platform.account.miyosummer.R.drawable.porte_uncheck), d2.d.getDrawable(context, com.mihoyo.platform.account.miyosummer.R.drawable.porte_checked)));
            imageView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.q
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.setupAgreementView$lambda$20$lambda$19(imageView, view);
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
    public static final void setupAgreementView$lambda$20$lambda$19(android.widget.ImageView imageView, android.view.View view) {
        kotlin.jvm.internal.K.p(imageView, "$this_apply");
        imageView.setSelected(!imageView.isSelected());
    }

    private final void setupClearIcon(android.content.Context context) {
        android.widget.LinearLayout linearLayout = this.ivClearPassword;
        android.widget.LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            kotlin.jvm.internal.K.S("ivClearPassword");
            linearLayout = null;
        }
        linearLayout.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.k
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.setupClearIcon$lambda$17(this.a, view);
            }
        });
        android.widget.LinearLayout linearLayout3 = this.ivClearAccount;
        if (linearLayout3 == null) {
            kotlin.jvm.internal.K.S("ivClearAccount");
        } else {
            linearLayout2 = linearLayout3;
        }
        linearLayout2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.l
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.setupClearIcon$lambda$18(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupClearIcon$lambda$17(com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment accountLoginFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(accountLoginFragment, "this$0");
        androidx.appcompat.widget.AppCompatEditText appCompatEditText = accountLoginFragment.editPassword;
        if (appCompatEditText == null) {
            kotlin.jvm.internal.K.S("editPassword");
            appCompatEditText = null;
        }
        android.text.Editable text = appCompatEditText.getText();
        if (text != null) {
            text.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupClearIcon$lambda$18(com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment accountLoginFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(accountLoginFragment, "this$0");
        androidx.appcompat.widget.AppCompatEditText appCompatEditText = accountLoginFragment.editAccount;
        if (appCompatEditText == null) {
            kotlin.jvm.internal.K.S("editAccount");
            appCompatEditText = null;
        }
        android.text.Editable text = appCompatEditText.getText();
        if (text != null) {
            text.clear();
        }
        com.mihoyo.platform.account.miyosummer.utils.SPUtils.INSTANCE.clearUserName();
    }

    private final void setupEditView(final android.content.Context context) {
        android.widget.TextView textView = this.editAccount;
        android.widget.TextView textView2 = null;
        if (textView == null) {
            kotlin.jvm.internal.K.S("editAccount");
            textView = null;
        }
        textView.setFilters(new android.text.InputFilter[]{new android.text.InputFilter.LengthFilter(39)});
        android.widget.TextView textView3 = this.editPassword;
        if (textView3 == null) {
            kotlin.jvm.internal.K.S("editPassword");
            textView3 = null;
        }
        textView3.setFilters(new android.text.InputFilter[]{new android.text.InputFilter.LengthFilter(39)});
        java.lang.String paramAccount = getParamAccount();
        if (paramAccount == null || paramAccount.length() <= 0) {
            java.lang.String userName = com.mihoyo.platform.account.miyosummer.utils.SPUtils.INSTANCE.getUserName();
            if (userName != null && userName.length() > 0) {
                android.widget.TextView textView4 = this.editAccount;
                if (textView4 == null) {
                    kotlin.jvm.internal.K.S("editAccount");
                    textView4 = null;
                }
                textView4.setText(userName);
            }
        } else {
            android.widget.TextView textView5 = this.editAccount;
            if (textView5 == null) {
                kotlin.jvm.internal.K.S("editAccount");
                textView5 = null;
            }
            textView5.setText(getParamAccount());
            android.widget.TextView textView6 = this.editPassword;
            if (textView6 == null) {
                kotlin.jvm.internal.K.S("editPassword");
                textView6 = null;
            }
            textView6.setText(getParamPassword());
        }
        android.view.View view = this.editAccount;
        if (view == null) {
            kotlin.jvm.internal.K.S("editAccount");
            view = null;
        }
        view.setOnFocusChangeListener(new android.view.View.OnFocusChangeListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.g
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(android.view.View view2, boolean z) {
                com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.setupEditView$lambda$10(this.a, context, view2, z);
            }
        });
        android.view.View view2 = this.editPassword;
        if (view2 == null) {
            kotlin.jvm.internal.K.S("editPassword");
            view2 = null;
        }
        view2.setOnFocusChangeListener(new android.view.View.OnFocusChangeListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.j
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(android.view.View view3, boolean z) {
                com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.setupEditView$lambda$11(this.a, context, view3, z);
            }
        });
        android.widget.TextView textView7 = this.editAccount;
        if (textView7 == null) {
            kotlin.jvm.internal.K.S("editAccount");
            textView7 = null;
        }
        textView7.addTextChangedListener(new android.text.TextWatcher() { // from class: com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment$setupEditView$$inlined$doAfterTextChanged$1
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
        android.widget.TextView textView8 = this.editPassword;
        if (textView8 == null) {
            kotlin.jvm.internal.K.S("editPassword");
        } else {
            textView2 = textView8;
        }
        textView2.addTextChangedListener(new android.text.TextWatcher() { // from class: com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment$setupEditView$$inlined$doAfterTextChanged$2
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
    public static final void setupEditView$lambda$10(com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment accountLoginFragment, android.content.Context context, android.view.View view, boolean z) {
        kotlin.jvm.internal.K.p(accountLoginFragment, "this$0");
        kotlin.jvm.internal.K.p(context, "$context");
        android.view.View view2 = null;
        if (!z) {
            android.view.View view3 = accountLoginFragment.lineAccount;
            if (view3 == null) {
                kotlin.jvm.internal.K.S("lineAccount");
            } else {
                view2 = view3;
            }
            view2.setBackgroundColor(d2.d.getColor(context, com.mihoyo.platform.account.miyosummer.R.color.line_gray));
            return;
        }
        android.view.View view4 = accountLoginFragment.lineAccount;
        if (view4 == null) {
            kotlin.jvm.internal.K.S("lineAccount");
        } else {
            view2 = view4;
        }
        view2.setBackgroundColor(d2.d.getColor(context, com.mihoyo.platform.account.miyosummer.R.color.mys_blue));
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportPwdLogin(com.mihoyo.platform.account.sdk.constant.PwdLoginStage.CLICK_ACCOUNT_EDIT.getStage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupEditView$lambda$11(com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment accountLoginFragment, android.content.Context context, android.view.View view, boolean z) {
        kotlin.jvm.internal.K.p(accountLoginFragment, "this$0");
        kotlin.jvm.internal.K.p(context, "$context");
        android.view.View view2 = null;
        if (!z) {
            android.view.View view3 = accountLoginFragment.linePassword;
            if (view3 == null) {
                kotlin.jvm.internal.K.S("linePassword");
            } else {
                view2 = view3;
            }
            view2.setBackgroundColor(d2.d.getColor(context, com.mihoyo.platform.account.miyosummer.R.color.line_gray));
            return;
        }
        android.view.View view4 = accountLoginFragment.linePassword;
        if (view4 == null) {
            kotlin.jvm.internal.K.S("linePassword");
        } else {
            view2 = view4;
        }
        view2.setBackgroundColor(d2.d.getColor(context, com.mihoyo.platform.account.miyosummer.R.color.mys_blue));
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportPwdLogin(com.mihoyo.platform.account.sdk.constant.PwdLoginStage.CLICK_PWD_EDIT.getStage());
    }

    private final void setupFastLoginView(final android.content.Context context) {
        com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDao.INSTANCE.init();
        android.widget.TextView textView = this.tvFastLogin;
        if (textView != null) {
            textView.setVisibility(0);
        }
        android.widget.TextView textView2 = this.tvHistoryLogin;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        android.widget.TextView textView3 = this.tvFastLogin;
        if (textView3 != null) {
            textView3.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.o
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.setupFastLoginView$lambda$24(context, this, view);
                }
            });
        }
        android.widget.TextView textView4 = this.tvHistoryLogin;
        if (textView4 != null) {
            textView4.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.p
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.setupFastLoginView$lambda$25(context, this, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupFastLoginView$lambda$24(android.content.Context context, final com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment accountLoginFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(context, "$context");
        kotlin.jvm.internal.K.p(accountLoginFragment, "this$0");
        com.mihoyo.platform.account.miyosummer.debug.FastLoginDialog.Companion.show(context, new com.mihoyo.platform.account.miyosummer.debug.IFastLoginListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment$setupFastLoginView$1$1
            @Override // com.mihoyo.platform.account.miyosummer.debug.IFastLoginListener
            public void onLogin(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
                kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.COLUMN_USERNAME);
                kotlin.jvm.internal.K.p(str2, "password");
                android.widget.TextView textView = this.this$0.editAccount;
                android.widget.TextView textView2 = null;
                if (textView == null) {
                    kotlin.jvm.internal.K.S("editAccount");
                    textView = null;
                }
                textView.setText(str);
                android.widget.TextView textView3 = this.this$0.editPassword;
                if (textView3 == null) {
                    kotlin.jvm.internal.K.S("editPassword");
                } else {
                    textView2 = textView3;
                }
                textView2.setText(str2);
                com.mihoyo.platform.account.miyosummer.presenter.AccountLoginPresenter presenter = this.this$0.getPresenter();
                if (presenter != null) {
                    presenter.login(str, str2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupFastLoginView$lambda$25(android.content.Context context, final com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment accountLoginFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(context, "$context");
        kotlin.jvm.internal.K.p(accountLoginFragment, "this$0");
        com.mihoyo.platform.account.miyosummer.debug.HistoryLoginDialog.Companion.show(context, new com.mihoyo.platform.account.miyosummer.debug.IHistoryLoginListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment$setupFastLoginView$2$1
            @Override // com.mihoyo.platform.account.miyosummer.debug.IHistoryLoginListener
            public void onLogin(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
                kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.COLUMN_USERNAME);
                kotlin.jvm.internal.K.p(str2, "password");
                android.widget.TextView textView = this.this$0.editAccount;
                android.widget.TextView textView2 = null;
                if (textView == null) {
                    kotlin.jvm.internal.K.S("editAccount");
                    textView = null;
                }
                textView.setText(str);
                android.widget.TextView textView3 = this.this$0.editPassword;
                if (textView3 == null) {
                    kotlin.jvm.internal.K.S("editPassword");
                } else {
                    textView2 = textView3;
                }
                textView2.setText(str2);
                com.mihoyo.platform.account.miyosummer.presenter.AccountLoginPresenter presenter = this.this$0.getPresenter();
                if (presenter != null) {
                    presenter.login(str, str2);
                }
            }
        });
    }

    private final void setupHideIcon(android.content.Context context) {
        final android.widget.ImageView imageView = this.ivHide;
        if (imageView == null) {
            kotlin.jvm.internal.K.S("ivHide");
            imageView = null;
        }
        imageView.setImageDrawable(com.mihoyo.platform.account.miyosummer.utils.DrawableUtils.INSTANCE.newSelectedDrawable(d2.d.getDrawable(context, com.mihoyo.platform.account.miyosummer.R.drawable.porte_hide), d2.d.getDrawable(context, com.mihoyo.platform.account.miyosummer.R.drawable.porte_no_hide)));
        imageView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.m
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.setupHideIcon$lambda$16$lambda$15(imageView, this, view);
            }
        });
        imageView.setSelected(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupHideIcon$lambda$16$lambda$15(android.widget.ImageView imageView, com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment accountLoginFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(imageView, "$this_apply");
        kotlin.jvm.internal.K.p(accountLoginFragment, "this$0");
        imageView.setSelected(!imageView.isSelected());
        android.widget.TextView textView = accountLoginFragment.editPassword;
        android.widget.EditText editText = null;
        if (textView == null) {
            kotlin.jvm.internal.K.S("editPassword");
            textView = null;
        }
        textView.setInputType(imageView.isSelected() ? 144 : M60.a.l);
        androidx.appcompat.widget.AppCompatEditText appCompatEditText = accountLoginFragment.editPassword;
        if (appCompatEditText == null) {
            kotlin.jvm.internal.K.S("editPassword");
            appCompatEditText = null;
        }
        android.text.Editable text = appCompatEditText.getText();
        if (text != null) {
            android.widget.EditText editText2 = accountLoginFragment.editPassword;
            if (editText2 == null) {
                kotlin.jvm.internal.K.S("editPassword");
            } else {
                editText = editText2;
            }
            editText.setSelection(text.length());
        }
    }

    private final void setupLoginButton(final android.content.Context context) {
        disableLoginButton(context);
        android.widget.Button button = this.btnLogin;
        if (button != null) {
            button.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.r
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.setupLoginButton$lambda$21(this.a, context, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupLoginButton$lambda$21(com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment accountLoginFragment, android.content.Context context, android.view.View view) {
        kotlin.jvm.internal.K.p(accountLoginFragment, "this$0");
        kotlin.jvm.internal.K.p(context, "$context");
        accountLoginFragment.clearEditFocus();
        if (!accountLoginFragment.isAgreementChecked()) {
            accountLoginFragment.showAgreementDialog(context);
            return;
        }
        android.widget.Button button = accountLoginFragment.btnLogin;
        if (button != null) {
            button.setClickable(false);
        }
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportPwdLogin(com.mihoyo.platform.account.sdk.constant.PwdLoginStage.CLICK_LOGIN_BTN.getStage());
        com.mihoyo.platform.account.miyosummer.presenter.AccountLoginPresenter presenter = accountLoginFragment.getPresenter();
        if (presenter != null) {
            androidx.appcompat.widget.AppCompatEditText appCompatEditText = accountLoginFragment.editAccount;
            androidx.appcompat.widget.AppCompatEditText appCompatEditText2 = null;
            if (appCompatEditText == null) {
                kotlin.jvm.internal.K.S("editAccount");
                appCompatEditText = null;
            }
            java.lang.String strValueOf = java.lang.String.valueOf(appCompatEditText.getText());
            androidx.appcompat.widget.AppCompatEditText appCompatEditText3 = accountLoginFragment.editPassword;
            if (appCompatEditText3 == null) {
                kotlin.jvm.internal.K.S("editPassword");
            } else {
                appCompatEditText2 = appCompatEditText3;
            }
            presenter.login(strValueOf, java.lang.String.valueOf(appCompatEditText2.getText()));
        }
    }

    private final void setupSwitchTap(android.content.Context context) {
        android.widget.TextView textView = this.tvPhoneLoginTab;
        android.widget.TextView textView2 = null;
        if (textView == null) {
            kotlin.jvm.internal.K.S("tvPhoneLoginTab");
            textView = null;
        }
        textView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.n
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.setupSwitchTap$lambda$9(this.a, view);
            }
        });
        if (com.mihoyo.platform.account.miyosummer.view.config.SwitchManager.INSTANCE.hasSmsLogin()) {
            return;
        }
        android.widget.TextView textView3 = this.tvPhoneLoginTab;
        if (textView3 == null) {
            kotlin.jvm.internal.K.S("tvPhoneLoginTab");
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
    public static final void setupSwitchTap$lambda$9(com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment accountLoginFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(accountLoginFragment, "this$0");
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportPwdLogin(com.mihoyo.platform.account.sdk.constant.PwdLoginStage.CLICK_PHONE_LOGIN_TAB.getStage());
        android.os.Bundle bundle = resumeData;
        androidx.appcompat.widget.AppCompatEditText appCompatEditText = accountLoginFragment.editAccount;
        androidx.appcompat.widget.AppCompatEditText appCompatEditText2 = null;
        if (appCompatEditText == null) {
            kotlin.jvm.internal.K.S("editAccount");
            appCompatEditText = null;
        }
        bundle.putString(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, java.lang.String.valueOf(appCompatEditText.getText()));
        androidx.appcompat.widget.AppCompatEditText appCompatEditText3 = accountLoginFragment.editPassword;
        if (appCompatEditText3 == null) {
            kotlin.jvm.internal.K.S("editPassword");
        } else {
            appCompatEditText2 = appCompatEditText3;
        }
        bundle.putString("password", java.lang.String.valueOf(appCompatEditText2.getText()));
        bundle.putBoolean(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_AGREE, accountLoginFragment.isAgreementChecked());
        com.mihoyo.platform.account.miyosummer.view.login.PhoneLoginFragment.Companion.getResumeData().putBoolean(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_AGREE, accountLoginFragment.isAgreementChecked());
        com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
        if (switchTabListener != null) {
            switchTabListener.onPhonelogin();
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
        android.widget.Button button = this.btnLogin;
        if (button != null && (layoutParams = button.getLayoutParams()) != null) {
            layoutParams.height = porteScreenUtils.getDesignHeight(context, 46);
        }
        android.widget.ImageView imageView2 = this.ivClose;
        if (imageView2 == null) {
            kotlin.jvm.internal.K.S("ivClose");
            imageView2 = null;
        }
        imageView2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.h
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.setupViews$lambda$4(this.a, view);
            }
        });
        android.widget.TextView textView2 = this.tvQuestion;
        if (textView2 == null) {
            kotlin.jvm.internal.K.S("tvQuestion");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.i
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.setupViews$lambda$6(context, this, view);
            }
        });
        setupSwitchTap(context);
        setupLoginButton(context);
        setupEditView(context);
        setupHideIcon(context);
        setupClearIcon(context);
        setupAgreementView(context);
        if (com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getDebugEnable()) {
            setupFastLoginView(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4(com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment accountLoginFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(accountLoginFragment, "this$0");
        if (com.mihoyo.platform.account.miyosummer.view.config.SwitchManager.INSTANCE.hasAccountListLogin()) {
            com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
            if (switchTabListener != null) {
                switchTabListener.onAccountListLogin();
                return;
            }
            return;
        }
        androidx.fragment.app.FragmentActivity activity = accountLoginFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        com.mihoyo.platform.account.sdk.callback.ILoginCallback loginCallback$mys_release = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getLoginCallback$mys_release();
        if (loginCallback$mys_release != null) {
            loginCallback$mys_release.onClose(com.mihoyo.platform.account.sdk.constant.CloseReason.CLICK_CLOSE.getReason());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$6(android.content.Context context, com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment accountLoginFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(context, "$context");
        kotlin.jvm.internal.K.p(accountLoginFragment, "this$0");
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportPwdLogin(com.mihoyo.platform.account.sdk.constant.PwdLoginStage.CLICK_QUESTION_TAB.getStage());
        android.os.Bundle bundle = resumeData;
        androidx.appcompat.widget.AppCompatEditText appCompatEditText = accountLoginFragment.editAccount;
        androidx.appcompat.widget.AppCompatEditText appCompatEditText2 = null;
        if (appCompatEditText == null) {
            kotlin.jvm.internal.K.S("editAccount");
            appCompatEditText = null;
        }
        bundle.putString(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, java.lang.String.valueOf(appCompatEditText.getText()));
        androidx.appcompat.widget.AppCompatEditText appCompatEditText3 = accountLoginFragment.editPassword;
        if (appCompatEditText3 == null) {
            kotlin.jvm.internal.K.S("editPassword");
        } else {
            appCompatEditText2 = appCompatEditText3;
        }
        bundle.putString("password", java.lang.String.valueOf(appCompatEditText2.getText()));
        bundle.putBoolean(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_AGREE, accountLoginFragment.isAgreementChecked());
        com.mihoyo.platform.account.miyosummer.view.login.HelpCenter.INSTANCE.openHelpCenterWeb(context);
    }

    private final void showAgreementDialog(android.content.Context context) {
        com.mihoyo.platform.account.miyosummer.dialog.ConfirmDialog.Companion.show(context, com.mihoyo.platform.account.sdk.constant.Tips.AGREEMENT_TITLE, com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils.INSTANCE.getAgreementDialogSpan(context), com.mihoyo.platform.account.sdk.constant.Tips.DISAGREE, com.mihoyo.platform.account.sdk.constant.Tips.AGREE, new com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.showAgreementDialog.1
            @Override // com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener
            public void onNegativeButtonClick() {
            }

            @Override // com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener
            public void onPositiveButtonClick() {
                android.widget.ImageView imageView = com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.this.ivAgreeCheck;
                if (imageView != null) {
                    imageView.setSelected(true);
                }
                android.widget.Button button = com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment.this.btnLogin;
                if (button != null) {
                    button.performClick();
                }
            }
        }, (64 & 64) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateBtnStatus(android.content.Context context) {
        androidx.appcompat.widget.AppCompatEditText appCompatEditText = this.editAccount;
        androidx.appcompat.widget.AppCompatEditText appCompatEditText2 = null;
        if (appCompatEditText == null) {
            kotlin.jvm.internal.K.S("editAccount");
            appCompatEditText = null;
        }
        android.text.Editable text = appCompatEditText.getText();
        if (text == null || text.length() == 0) {
            android.widget.LinearLayout linearLayout = this.ivClearAccount;
            if (linearLayout == null) {
                kotlin.jvm.internal.K.S("ivClearAccount");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
        } else {
            android.widget.LinearLayout linearLayout2 = this.ivClearAccount;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.K.S("ivClearAccount");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(0);
        }
        androidx.appcompat.widget.AppCompatEditText appCompatEditText3 = this.editPassword;
        if (appCompatEditText3 == null) {
            kotlin.jvm.internal.K.S("editPassword");
            appCompatEditText3 = null;
        }
        android.text.Editable text2 = appCompatEditText3.getText();
        if (text2 == null || text2.length() == 0) {
            android.widget.LinearLayout linearLayout3 = this.ivClearPassword;
            if (linearLayout3 == null) {
                kotlin.jvm.internal.K.S("ivClearPassword");
                linearLayout3 = null;
            }
            linearLayout3.setVisibility(8);
        } else {
            android.widget.LinearLayout linearLayout4 = this.ivClearPassword;
            if (linearLayout4 == null) {
                kotlin.jvm.internal.K.S("ivClearPassword");
                linearLayout4 = null;
            }
            linearLayout4.setVisibility(0);
        }
        androidx.appcompat.widget.AppCompatEditText appCompatEditText4 = this.editAccount;
        if (appCompatEditText4 == null) {
            kotlin.jvm.internal.K.S("editAccount");
            appCompatEditText4 = null;
        }
        android.text.Editable text3 = appCompatEditText4.getText();
        boolean z = !(text3 == null || text3.length() == 0);
        androidx.appcompat.widget.AppCompatEditText appCompatEditText5 = this.editPassword;
        if (appCompatEditText5 == null) {
            kotlin.jvm.internal.K.S("editPassword");
        } else {
            appCompatEditText2 = appCompatEditText5;
        }
        android.text.Editable text4 = appCompatEditText2.getText();
        if (z && (true ^ (text4 == null || text4.length() == 0))) {
            enableLoginButton(context);
        } else {
            disableLoginButton(context);
        }
    }

    @D60.m
    public android.view.View onCreateView(@D60.l android.view.LayoutInflater layoutInflater, @D60.m android.view.ViewGroup viewGroup, @D60.m android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(layoutInflater, "inflater");
        android.view.View viewInflate = layoutInflater.inflate(com.mihoyo.platform.account.miyosummer.R.layout.porte_fragment_account_login, viewGroup, false);
        kotlin.jvm.internal.K.o(viewInflate, "rootView");
        initViews(viewInflate);
        com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.setCurrentFragment(com.mihoyo.platform.account.miyosummer.constant.LoginFragments.PASSWORD_LOGIN);
        android.content.Context context = getContext();
        if (context != null) {
            setupViews(context);
        }
        return viewInflate;
    }

    public void onPause() {
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportPwdLogin(com.mihoyo.platform.account.sdk.constant.PwdLoginStage.CLOSE_PWD_LOGIN_VIEW.getStage());
        super.onPause();
    }

    public void onResume() {
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportPwdLogin(com.mihoyo.platform.account.sdk.constant.PwdLoginStage.OPEN_PWD_LOGIN_VIEW.getStage());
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
    public static final com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment newInstance(@D60.l android.os.Bundle bundle) {
        return Companion.newInstance(bundle);
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.login.BaseLoginFragment
    @D60.m
    public com.mihoyo.platform.account.miyosummer.presenter.AccountLoginPresenter getPresenter() {
        androidx.fragment.app.FragmentActivity baseActivity = getBaseActivity();
        if (baseActivity != null) {
            return new com.mihoyo.platform.account.miyosummer.presenter.AccountLoginPresenter(baseActivity, new com.mihoyo.platform.account.miyosummer.presenter.IAccountLoginStateListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment$presenter$1$1
                @Override // com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener
                public void onLoginEnd() {
                    android.widget.Button button = this.this$0.btnLogin;
                    if (button == null) {
                        return;
                    }
                    button.setClickable(true);
                }

                @Override // com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener
                public void onLoginStart() {
                    android.widget.Button button = this.this$0.btnLogin;
                    if (button == null) {
                        return;
                    }
                    button.setClickable(false);
                }

                @Override // com.mihoyo.platform.account.miyosummer.presenter.IAccountLoginStateListener
                public void onResetPassword(@D60.m java.lang.String str) {
                    android.widget.TextView textView = this.this$0.editAccount;
                    android.widget.TextView textView2 = null;
                    if (textView == null) {
                        kotlin.jvm.internal.K.S("editAccount");
                        textView = null;
                    }
                    if (str == null) {
                        str = "";
                    }
                    textView.setText(str);
                    android.widget.TextView textView3 = this.this$0.editPassword;
                    if (textView3 == null) {
                        kotlin.jvm.internal.K.S("editPassword");
                    } else {
                        textView2 = textView3;
                    }
                    textView2.setText("");
                }
            });
        }
        return null;
    }

    @kz.n
    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.login.AccountLoginFragment newInstance(@D60.l java.lang.String str, @D60.l java.lang.String str2, boolean z) {
        return Companion.newInstance(str, str2, z);
    }
}
