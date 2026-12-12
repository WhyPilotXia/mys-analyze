package com.mihoyo.platform.account.miyosummer.view.login;

@kotlin.jvm.internal.r0({"SMAP\nAccountListLoginFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccountListLoginFragment.kt\ncom/mihoyo/platform/account/miyosummer/view/login/AccountListLoginFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,368:1\n1#2:369\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class AccountListLoginFragment extends com.mihoyo.platform.account.miyosummer.view.login.BaseLoginFragment<com.mihoyo.platform.account.miyosummer.presenter.AccountListLoginPresenter> {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment.Companion Companion = new com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment.Companion(null);

    @D60.l
    private static final java.lang.String TAG = "AccountListLoginFragment";
    private static boolean inManageMode;
    private com.mihoyo.platform.account.miyosummer.view.login.AccountAdapter accountAdapt;
    private android.widget.ListView accountListView;
    private android.view.View addOtherAccountLayout;
    private android.widget.ImageView ivAdd;
    private android.widget.ImageView ivBack;
    private android.widget.TextView tvConfirm;
    private android.widget.TextView tvManager;
    private android.widget.TextView tvaccountListTips;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean getInManageMode() {
            return com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment.inManageMode;
        }

        @D60.l
        public final java.lang.String getTAG() {
            return com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment.TAG;
        }

        @kz.n
        @D60.l
        public final com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment newInstance() {
            return new com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment();
        }

        public final void setInManageMode(boolean z) {
            com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment.inManageMode = z;
        }

        private Companion() {
        }
    }

    private final void chooseOtherLogin() {
        com.mihoyo.platform.account.miyosummer.view.config.SwitchManager switchManager = com.mihoyo.platform.account.miyosummer.view.config.SwitchManager.INSTANCE;
        if (!switchManager.hasOneKeyLogin()) {
            if (switchManager.hasSmsLogin()) {
                com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
                if (switchTabListener != null) {
                    switchTabListener.onPhonelogin();
                    return;
                }
                return;
            }
            com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener2 = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
            if (switchTabListener2 != null) {
                switchTabListener2.onAccountLogin();
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo oneKeyLoginInfoObtainOneKeyLoginInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.obtainOneKeyLoginInfo();
        if (oneKeyLoginInfoObtainOneKeyLoginInfo == null) {
            showGetPhoneLoading();
            startGetPhone();
            return;
        }
        java.lang.String number = oneKeyLoginInfoObtainOneKeyLoginInfo.getNumber();
        if (number == null) {
            number = "";
        }
        if (!switchManager.isPhoneInAccountList(number)) {
            com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener3 = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
            if (switchTabListener3 != null) {
                switchTabListener3.onOneKeyLogin(oneKeyLoginInfoObtainOneKeyLoginInfo);
                return;
            }
            return;
        }
        if (switchManager.hasSmsLogin()) {
            com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener4 = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
            if (switchTabListener4 != null) {
                switchTabListener4.onPhonelogin();
                return;
            }
            return;
        }
        com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener5 = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
        if (switchTabListener5 != null) {
            switchTabListener5.onAccountLogin();
        }
    }

    private final void initViews(android.view.View view) {
        android.view.View viewFindViewById = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_list_tv_manager);
        kotlin.jvm.internal.K.o(viewFindViewById, "rootView.findViewById(R.….account_list_tv_manager)");
        this.tvManager = (android.widget.TextView) viewFindViewById;
        android.view.View viewFindViewById2 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_list_tv_confirm);
        kotlin.jvm.internal.K.o(viewFindViewById2, "rootView.findViewById(R.….account_list_tv_confirm)");
        this.tvConfirm = (android.widget.TextView) viewFindViewById2;
        android.view.View viewFindViewById3 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_list_iv_back);
        kotlin.jvm.internal.K.o(viewFindViewById3, "rootView.findViewById(R.id.account_list_iv_back)");
        this.ivBack = (android.widget.ImageView) viewFindViewById3;
        android.view.View viewFindViewById4 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_list_view);
        kotlin.jvm.internal.K.o(viewFindViewById4, "rootView.findViewById(R.id.account_list_view)");
        this.accountListView = (android.widget.ListView) viewFindViewById4;
        android.view.View viewFindViewById5 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_list_tv_tips);
        kotlin.jvm.internal.K.o(viewFindViewById5, "rootView.findViewById(R.id.account_list_tv_tips)");
        this.tvaccountListTips = (android.widget.TextView) viewFindViewById5;
        android.view.View viewFindViewById6 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_list_other_iv_add);
        kotlin.jvm.internal.K.o(viewFindViewById6, "rootView.findViewById(R.…ccount_list_other_iv_add)");
        this.ivAdd = (android.widget.ImageView) viewFindViewById6;
        android.view.View viewFindViewById7 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.porte_account_list_other);
        kotlin.jvm.internal.K.o(viewFindViewById7, "rootView.findViewById(R.…porte_account_list_other)");
        this.addOtherAccountLayout = viewFindViewById7;
    }

    @kz.n
    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment newInstance() {
        return Companion.newInstance();
    }

    private final void setupViews(android.content.Context context) {
        android.widget.ImageView imageView = this.ivBack;
        android.view.View view = null;
        if (imageView == null) {
            kotlin.jvm.internal.K.S("ivBack");
            imageView = null;
        }
        imageView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.c
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment.setupViews$lambda$2(this.a, view2);
            }
        });
        com.mihoyo.platform.account.sdk.Porte porte = com.mihoyo.platform.account.sdk.Porte.INSTANCE;
        if (porte.loginCurrentAccount() == null) {
            android.widget.TextView textView = this.tvManager;
            if (textView == null) {
                kotlin.jvm.internal.K.S("tvManager");
                textView = null;
            }
            textView.setVisibility(8);
        }
        java.util.List<com.mihoyo.platform.account.sdk.bean.Account> accountList$mys_release = com.mihoyo.platform.account.miyosummer.view.config.SwitchManager.INSTANCE.getAccountList$mys_release();
        if (accountList$mys_release.size() == 1) {
            java.lang.String aid = accountList$mys_release.get(0).getAid();
            com.mihoyo.platform.account.sdk.bean.Account accountLoginCurrentAccount = porte.loginCurrentAccount();
            if (kotlin.jvm.internal.K.g(aid, accountLoginCurrentAccount != null ? accountLoginCurrentAccount.getAid() : null)) {
                android.widget.TextView textView2 = this.tvManager;
                if (textView2 == null) {
                    kotlin.jvm.internal.K.S("tvManager");
                    textView2 = null;
                }
                textView2.setVisibility(8);
            }
        }
        android.widget.TextView textView3 = this.tvManager;
        if (textView3 == null) {
            kotlin.jvm.internal.K.S("tvManager");
            textView3 = null;
        }
        textView3.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.d
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment.setupViews$lambda$3(this.a, view2);
            }
        });
        android.widget.TextView textView4 = this.tvConfirm;
        if (textView4 == null) {
            kotlin.jvm.internal.K.S("tvConfirm");
            textView4 = null;
        }
        textView4.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.e
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment.setupViews$lambda$4(this.a, view2);
            }
        });
        android.view.View view2 = this.addOtherAccountLayout;
        if (view2 == null) {
            kotlin.jvm.internal.K.S("addOtherAccountLayout");
        } else {
            view = view2;
        }
        view.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.f
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view3) {
                com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment.setupViews$lambda$5(this.a, view3);
            }
        });
        showAccountListView(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment accountListLoginFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(accountListLoginFragment, "this$0");
        com.mihoyo.platform.account.miyosummer.report.MysReportUtils.INSTANCE.reportAccountListLogin(com.mihoyo.platform.account.miyosummer.constant.AccountListStage.CLOSE_ACCOUNT_LIST_VIEW.getStage(), Ny.o0.M(new Ky.V[]{Ky.r0.a("chosen_account_id", "")}));
        androidx.fragment.app.FragmentActivity activity = accountListLoginFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        com.mihoyo.platform.account.sdk.callback.ILoginCallback loginCallback$mys_release = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getLoginCallback$mys_release();
        if (loginCallback$mys_release != null) {
            loginCallback$mys_release.onClose(com.mihoyo.platform.account.sdk.constant.CloseReason.CLICK_CLOSE.getReason());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3(com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment accountListLoginFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(accountListLoginFragment, "this$0");
        com.mihoyo.platform.account.miyosummer.report.MysReportUtils.INSTANCE.reportAccountListLogin(com.mihoyo.platform.account.miyosummer.constant.AccountListStage.CLICK_MANAGE_ACCOUNT.getStage(), Ny.o0.M(new Ky.V[]{Ky.r0.a("chosen_account_id", "")}));
        inManageMode = true;
        android.widget.TextView textView = accountListLoginFragment.tvManager;
        android.view.View view2 = null;
        if (textView == null) {
            kotlin.jvm.internal.K.S("tvManager");
            textView = null;
        }
        textView.setVisibility(8);
        android.widget.TextView textView2 = accountListLoginFragment.tvConfirm;
        if (textView2 == null) {
            kotlin.jvm.internal.K.S("tvConfirm");
            textView2 = null;
        }
        textView2.setVisibility(0);
        android.widget.TextView textView3 = accountListLoginFragment.tvaccountListTips;
        if (textView3 == null) {
            kotlin.jvm.internal.K.S("tvaccountListTips");
            textView3 = null;
        }
        textView3.setText(com.mihoyo.platform.account.miyosummer.constant.Tips.MANAGE_ACCOUNT_LIST_TIPS);
        com.mihoyo.platform.account.miyosummer.view.login.AccountAdapter accountAdapter = accountListLoginFragment.accountAdapt;
        if (accountAdapter == null) {
            kotlin.jvm.internal.K.S("accountAdapt");
            accountAdapter = null;
        }
        accountAdapter.notifyDataSetChanged();
        android.view.View view3 = accountListLoginFragment.addOtherAccountLayout;
        if (view3 == null) {
            kotlin.jvm.internal.K.S("addOtherAccountLayout");
        } else {
            view2 = view3;
        }
        view2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4(com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment accountListLoginFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(accountListLoginFragment, "this$0");
        com.mihoyo.platform.account.miyosummer.report.MysReportUtils.INSTANCE.reportAccountListLogin(com.mihoyo.platform.account.miyosummer.constant.AccountListStage.CLICK_MANAGE_ACCOUNT_COMPLETE.getStage(), Ny.o0.M(new Ky.V[]{Ky.r0.a("chosen_account_id", "")}));
        inManageMode = false;
        android.widget.TextView textView = accountListLoginFragment.tvManager;
        android.view.View view2 = null;
        if (textView == null) {
            kotlin.jvm.internal.K.S("tvManager");
            textView = null;
        }
        textView.setVisibility(0);
        android.widget.TextView textView2 = accountListLoginFragment.tvConfirm;
        if (textView2 == null) {
            kotlin.jvm.internal.K.S("tvConfirm");
            textView2 = null;
        }
        textView2.setVisibility(8);
        android.widget.TextView textView3 = accountListLoginFragment.tvaccountListTips;
        if (textView3 == null) {
            kotlin.jvm.internal.K.S("tvaccountListTips");
            textView3 = null;
        }
        textView3.setText(com.mihoyo.platform.account.miyosummer.constant.Tips.SWITCH_ACCOUNT_LIST_TIPS);
        accountListLoginFragment.updateUI();
        android.view.View view3 = accountListLoginFragment.addOtherAccountLayout;
        if (view3 == null) {
            kotlin.jvm.internal.K.S("addOtherAccountLayout");
        } else {
            view2 = view3;
        }
        view2.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5(com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment accountListLoginFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(accountListLoginFragment, "this$0");
        com.mihoyo.platform.account.miyosummer.report.MysReportUtils.INSTANCE.reportAccountListLogin(com.mihoyo.platform.account.miyosummer.constant.AccountListStage.CLICK_ADD_ACCOUNT.getStage(), Ny.o0.M(new Ky.V[]{Ky.r0.a("chosen_account_id", "")}));
        accountListLoginFragment.chooseOtherLogin();
    }

    private final void showAccountListView(android.content.Context context) {
        java.util.List<com.mihoyo.platform.account.sdk.bean.Account> accountList$mys_release = com.mihoyo.platform.account.miyosummer.view.config.SwitchManager.INSTANCE.getAccountList$mys_release();
        if (accountList$mys_release.isEmpty()) {
            chooseOtherLogin();
            return;
        }
        this.accountAdapt = new com.mihoyo.platform.account.miyosummer.view.login.AccountAdapter(context, accountList$mys_release, getPresenter(), new com.mihoyo.platform.account.miyosummer.view.login.IPerformClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment.showAccountListView.1
            @Override // com.mihoyo.platform.account.miyosummer.view.login.IPerformClickListener
            public void performClick() {
                android.widget.TextView textView = com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment.this.tvConfirm;
                if (textView == null) {
                    kotlin.jvm.internal.K.S("tvConfirm");
                    textView = null;
                }
                textView.performClick();
            }
        });
        android.widget.ListView listView = this.accountListView;
        android.widget.ListView listView2 = null;
        if (listView == null) {
            kotlin.jvm.internal.K.S("accountListView");
            listView = null;
        }
        com.mihoyo.platform.account.miyosummer.view.login.AccountAdapter accountAdapter = this.accountAdapt;
        if (accountAdapter == null) {
            kotlin.jvm.internal.K.S("accountAdapt");
            accountAdapter = null;
        }
        listView.setAdapter((android.widget.ListAdapter) accountAdapter);
        android.widget.ListView listView3 = this.accountListView;
        if (listView3 == null) {
            kotlin.jvm.internal.K.S("accountListView");
        } else {
            listView2 = listView3;
        }
        listView2.setSelector(android.R.color.transparent);
    }

    private final void showGetPhoneLoading() {
        try {
            android.app.Activity activity = getActivity();
            if (activity != null) {
                com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog.Companion.show(activity);
            }
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    private final void startGetPhone() {
        com.mihoyo.platform.account.sdk.Porte.INSTANCE.oneKeyLoginGetPhone(new com.mihoyo.platform.account.sdk.callback.IOneKeyLoginGetPhoneCallback() { // from class: com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment.startGetPhone.1
            @Override // com.mihoyo.platform.account.sdk.callback.IOneKeyLoginGetPhoneCallback
            public void onFailed(int i, @D60.l java.lang.String str) {
                kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                if (com.mihoyo.platform.account.miyosummer.view.config.SwitchManager.INSTANCE.hasSmsLogin()) {
                    com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
                    if (switchTabListener != null) {
                        switchTabListener.onPhonelogin();
                        return;
                    }
                    return;
                }
                com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener2 = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
                if (switchTabListener2 != null) {
                    switchTabListener2.onAccountLogin();
                }
            }

            @Override // com.mihoyo.platform.account.sdk.callback.IOneKeyLoginGetPhoneCallback
            public void onSuccess(@D60.l com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo oneKeyLoginInfo) {
                kotlin.jvm.internal.K.p(oneKeyLoginInfo, "phoneInfo");
                com.mihoyo.platform.account.miyosummer.view.config.SwitchManager switchManager = com.mihoyo.platform.account.miyosummer.view.config.SwitchManager.INSTANCE;
                java.lang.String number = oneKeyLoginInfo.getNumber();
                if (number == null) {
                    number = "";
                }
                if (!switchManager.isPhoneInAccountList(number)) {
                    com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
                    if (switchTabListener != null) {
                        switchTabListener.onOneKeyLogin(oneKeyLoginInfo);
                        return;
                    }
                    return;
                }
                if (switchManager.hasSmsLogin()) {
                    com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener2 = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
                    if (switchTabListener2 != null) {
                        switchTabListener2.onPhonelogin();
                        return;
                    }
                    return;
                }
                com.mihoyo.platform.account.miyosummer.callback.ISwitchTabListener switchTabListener3 = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getSwitchTabListener();
                if (switchTabListener3 != null) {
                    switchTabListener3.onAccountLogin();
                }
            }
        }, com.mihoyo.platform.account.miyosummer.config.OneKeyConfig.INSTANCE.getPhoneTimeout());
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void updateUI() {
        java.util.List<com.mihoyo.platform.account.sdk.bean.Account> accountList$mys_release = com.mihoyo.platform.account.miyosummer.view.config.SwitchManager.INSTANCE.getAccountList$mys_release();
        com.mihoyo.platform.account.sdk.Porte porte = com.mihoyo.platform.account.sdk.Porte.INSTANCE;
        com.mihoyo.platform.account.miyosummer.view.login.AccountAdapter accountAdapter = null;
        if (porte.loginCurrentAccount() == null) {
            android.widget.TextView textView = this.tvManager;
            if (textView == null) {
                kotlin.jvm.internal.K.S("tvManager");
                textView = null;
            }
            textView.setVisibility(8);
        } else if (accountList$mys_release.size() == 1) {
            java.lang.String aid = accountList$mys_release.get(0).getAid();
            com.mihoyo.platform.account.sdk.bean.Account accountLoginCurrentAccount = porte.loginCurrentAccount();
            if (kotlin.jvm.internal.K.g(aid, accountLoginCurrentAccount != null ? accountLoginCurrentAccount.getAid() : null)) {
                android.widget.TextView textView2 = this.tvManager;
                if (textView2 == null) {
                    kotlin.jvm.internal.K.S("tvManager");
                    textView2 = null;
                }
                textView2.setVisibility(8);
            } else {
                android.widget.TextView textView3 = this.tvManager;
                if (textView3 == null) {
                    kotlin.jvm.internal.K.S("tvManager");
                    textView3 = null;
                }
                textView3.setVisibility(0);
            }
        }
        com.mihoyo.platform.account.miyosummer.view.login.AccountAdapter accountAdapter2 = this.accountAdapt;
        if (accountAdapter2 == null) {
            kotlin.jvm.internal.K.S("accountAdapt");
        } else {
            accountAdapter = accountAdapter2;
        }
        accountAdapter.notifyDataSetChanged();
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.login.BaseLoginFragment, com.mihoyo.platform.account.miyosummer.view.common.BaseFragment
    public void onCreate(@D60.m android.os.Bundle bundle) {
        com.mihoyo.platform.account.miyosummer.report.MysReportUtils.INSTANCE.reportAccountListLogin(com.mihoyo.platform.account.miyosummer.constant.AccountListStage.OPEN_ACCOUNT_LIST_VIEW.getStage(), Ny.o0.M(new Ky.V[]{Ky.r0.a("chosen_account_id", "")}));
        super.onCreate(bundle);
    }

    @D60.m
    public android.view.View onCreateView(@D60.l android.view.LayoutInflater layoutInflater, @D60.m android.view.ViewGroup viewGroup, @D60.m android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(layoutInflater, "inflater");
        android.view.View viewInflate = layoutInflater.inflate(com.mihoyo.platform.account.miyosummer.R.layout.porte_fragment_accountlist_login, viewGroup, false);
        kotlin.jvm.internal.K.o(viewInflate, "rootView");
        initViews(viewInflate);
        inManageMode = false;
        com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.setCurrentFragment(com.mihoyo.platform.account.miyosummer.constant.LoginFragments.ACCOUNT_LIST);
        android.content.Context context = getContext();
        if (context != null) {
            setupViews(context);
        }
        return viewInflate;
    }

    public void onDestroyView() {
        try {
            com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog.Companion.close();
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
        super.onDestroyView();
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.login.BaseLoginFragment
    public void setLoginTopImage() {
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.login.BaseLoginFragment
    @D60.m
    public com.mihoyo.platform.account.miyosummer.presenter.AccountListLoginPresenter getPresenter() {
        androidx.fragment.app.FragmentActivity baseActivity = getBaseActivity();
        com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener iLoginStateListener = null;
        if (baseActivity != null) {
            return new com.mihoyo.platform.account.miyosummer.presenter.AccountListLoginPresenter(baseActivity, iLoginStateListener, 2, iLoginStateListener);
        }
        return null;
    }
}
