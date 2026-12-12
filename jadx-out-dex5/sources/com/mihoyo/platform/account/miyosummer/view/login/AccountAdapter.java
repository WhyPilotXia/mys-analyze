package com.mihoyo.platform.account.miyosummer.view.login;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class AccountAdapter extends android.widget.BaseAdapter {

    @D60.l
    private final java.util.List<com.mihoyo.platform.account.sdk.bean.Account> accountData;

    @D60.l
    private final android.content.Context context;

    @D60.l
    private final android.view.LayoutInflater inflater;

    @D60.m
    private final com.mihoyo.platform.account.miyosummer.view.login.IPerformClickListener performClickListener;

    @D60.m
    private final com.mihoyo.platform.account.miyosummer.presenter.AccountListLoginPresenter presenter;

    public AccountAdapter(@D60.l android.content.Context context, @D60.l java.util.List<com.mihoyo.platform.account.sdk.bean.Account> list, @D60.m com.mihoyo.platform.account.miyosummer.presenter.AccountListLoginPresenter accountListLoginPresenter, @D60.m com.mihoyo.platform.account.miyosummer.view.login.IPerformClickListener iPerformClickListener) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(list, "accountData");
        this.context = context;
        this.accountData = list;
        this.presenter = accountListLoginPresenter;
        this.performClickListener = iPerformClickListener;
        java.lang.Object systemService = context.getSystemService("layout_inflater");
        kotlin.jvm.internal.K.n(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        this.inflater = (android.view.LayoutInflater) systemService;
    }

    private final void deleteCurrentAccount(final com.mihoyo.platform.account.sdk.bean.Account account) {
        com.mihoyo.platform.account.miyosummer.dialog.ConfirmDialog.Companion.show(this.context, com.mihoyo.platform.account.miyosummer.constant.Tips.DELETE_ACCOUNT_HISTORY_TITLE, com.mihoyo.platform.account.miyosummer.constant.Tips.DELETE_ACCOUNT_HISTORY_TIP, "取消", com.mihoyo.platform.account.miyosummer.constant.Tips.DELETE, new com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.AccountAdapter.deleteCurrentAccount.1
            @Override // com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener
            public void onNegativeButtonClick() {
                com.mihoyo.platform.account.miyosummer.report.MysReportUtils mysReportUtils = com.mihoyo.platform.account.miyosummer.report.MysReportUtils.INSTANCE;
                int stage = com.mihoyo.platform.account.miyosummer.constant.AccountListStage.CLICK_DELETE_ACCOUNT_CANCEL.getStage();
                java.lang.String aid = account.getAid();
                if (aid == null) {
                    aid = "";
                }
                mysReportUtils.reportAccountListLogin(stage, Ny.o0.M(new Ky.V[]{Ky.r0.a("chosen_account_id", aid)}));
            }

            @Override // com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener
            public void onPositiveButtonClick() {
                com.mihoyo.platform.account.miyosummer.view.login.IPerformClickListener performClickListener;
                com.mihoyo.platform.account.miyosummer.report.MysReportUtils mysReportUtils = com.mihoyo.platform.account.miyosummer.report.MysReportUtils.INSTANCE;
                int stage = com.mihoyo.platform.account.miyosummer.constant.AccountListStage.CLICK_DELETE_ACCOUNT_CONFIRM.getStage();
                java.lang.String aid = account.getAid();
                if (aid == null) {
                    aid = "";
                }
                mysReportUtils.reportAccountListLogin(stage, Ny.o0.M(new Ky.V[]{Ky.r0.a("chosen_account_id", aid)}));
                this.getAccountData().remove(account);
                java.lang.String aid2 = account.getAid();
                if (aid2 != null) {
                    com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.deleteByAidMys(aid2);
                }
                this.notifyDataSetChanged();
                if (this.getAccountData().size() == 1) {
                    java.lang.String aid3 = this.getAccountData().get(0).getAid();
                    com.mihoyo.platform.account.sdk.bean.Account accountLoginCurrentAccount = com.mihoyo.platform.account.sdk.Porte.INSTANCE.loginCurrentAccount();
                    if (!kotlin.jvm.internal.K.g(aid3, accountLoginCurrentAccount != null ? accountLoginCurrentAccount.getAid() : null) || (performClickListener = this.getPerformClickListener()) == null) {
                        return;
                    }
                    performClickListener.performClick();
                }
            }
        }, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getView$lambda$0(com.mihoyo.platform.account.sdk.bean.Account account, com.mihoyo.platform.account.miyosummer.view.login.AccountAdapter accountAdapter, android.view.View view) {
        kotlin.jvm.internal.K.p(account, "$currentAccount");
        kotlin.jvm.internal.K.p(accountAdapter, "this$0");
        com.mihoyo.platform.account.miyosummer.report.MysReportUtils mysReportUtils = com.mihoyo.platform.account.miyosummer.report.MysReportUtils.INSTANCE;
        int stage = com.mihoyo.platform.account.miyosummer.constant.AccountListStage.CLICK_DELETE_ACCOUNT.getStage();
        java.lang.String aid = account.getAid();
        if (aid == null) {
            aid = "";
        }
        mysReportUtils.reportAccountListLogin(stage, Ny.o0.M(new Ky.V[]{Ky.r0.a("chosen_account_id", aid)}));
        accountAdapter.deleteCurrentAccount(account);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getView$lambda$1(com.mihoyo.platform.account.miyosummer.view.login.AccountAdapter accountAdapter, com.mihoyo.platform.account.sdk.bean.Account account, android.view.View view) {
        kotlin.jvm.internal.K.p(accountAdapter, "this$0");
        kotlin.jvm.internal.K.p(account, "$currentAccount");
        accountAdapter.switchAccount(account);
    }

    private final void switchAccount(com.mihoyo.platform.account.sdk.bean.Account account) {
        com.mihoyo.platform.account.miyosummer.report.MysReportUtils mysReportUtils = com.mihoyo.platform.account.miyosummer.report.MysReportUtils.INSTANCE;
        int stage = com.mihoyo.platform.account.miyosummer.constant.AccountListStage.CLICK_SWITCH_ACCOUNT.getStage();
        java.lang.String aid = account.getAid();
        if (aid == null) {
            aid = "";
        }
        mysReportUtils.reportAccountListLogin(stage, Ny.o0.M(new Ky.V[]{Ky.r0.a("chosen_account_id", aid)}));
        com.mihoyo.platform.account.miyosummer.presenter.AccountListLoginPresenter accountListLoginPresenter = this.presenter;
        if (accountListLoginPresenter != null) {
            accountListLoginPresenter.login(account);
        }
    }

    @D60.l
    public final java.util.List<com.mihoyo.platform.account.sdk.bean.Account> getAccountData() {
        return this.accountData;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.accountData.size();
    }

    @Override // android.widget.Adapter
    @D60.l
    public java.lang.Object getItem(int i) {
        return this.accountData.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @D60.m
    public final com.mihoyo.platform.account.miyosummer.view.login.IPerformClickListener getPerformClickListener() {
        return this.performClickListener;
    }

    @Override // android.widget.Adapter
    @D60.l
    public android.view.View getView(int i, @D60.m android.view.View view, @D60.m android.view.ViewGroup viewGroup) {
        java.lang.String nickName;
        if (view == null) {
            view = this.inflater.inflate(com.mihoyo.platform.account.miyosummer.R.layout.porte_item_account_list, viewGroup, false);
        }
        android.widget.ImageView imageView = (android.widget.ImageView) view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_list_item_iv_profile);
        android.widget.TextView textView = (android.widget.TextView) view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_list_item_tv_nickname);
        android.widget.ImageView imageView2 = (android.widget.ImageView) view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_list_item__iv_select);
        android.widget.TextView textView2 = (android.widget.TextView) view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_list_item_tv_delete);
        android.view.View viewFindViewById = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_list_item_divide);
        final com.mihoyo.platform.account.sdk.bean.Account account = this.accountData.get(i);
        java.lang.String nickName2 = account.getNickName();
        if (nickName2 == null || nickName2.length() == 0) {
            nickName = "user_" + account.getAid();
        } else {
            nickName = account.getNickName();
        }
        textView.setText(nickName);
        Mc.i iVarS0 = Mc.i.S0(new Dc.n());
        kotlin.jvm.internal.K.o(iVarS0, "bitmapTransform(CircleCrop())");
        com.bumptech.glide.c.E(this.context).E(account.getUserProfile()).T0(iVarS0).z(com.mihoyo.platform.account.miyosummer.R.drawable.porte_auth_mys_icon).x(com.mihoyo.platform.account.miyosummer.R.drawable.porte_auth_mys_icon).w0(com.mihoyo.platform.account.miyosummer.R.drawable.porte_auth_mys_icon).l1(imageView);
        if (com.mihoyo.platform.account.miyosummer.view.login.AccountListLoginFragment.Companion.getInManageMode()) {
            if (i == this.accountData.size() - 1) {
                viewFindViewById.setVisibility(8);
            }
            view.setClickable(false);
            com.mihoyo.platform.account.sdk.bean.Account accountLoginCurrentAccount = com.mihoyo.platform.account.sdk.Porte.INSTANCE.loginCurrentAccount();
            if (kotlin.jvm.internal.K.g(accountLoginCurrentAccount != null ? accountLoginCurrentAccount.getAid() : null, account.getAid())) {
                textView2.setVisibility(8);
                imageView2.setVisibility(0);
                view.setAlpha(0.4f);
            } else {
                textView2.setVisibility(0);
                imageView2.setVisibility(8);
                view.setAlpha(1.0f);
                textView2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(android.view.View view2) {
                        com.mihoyo.platform.account.miyosummer.view.login.AccountAdapter.getView$lambda$0(account, this, view2);
                    }
                });
            }
        } else {
            viewFindViewById.setVisibility(0);
            textView2.setVisibility(8);
            view.setAlpha(1.0f);
            com.mihoyo.platform.account.sdk.bean.Account accountLoginCurrentAccount2 = com.mihoyo.platform.account.sdk.Porte.INSTANCE.loginCurrentAccount();
            if (kotlin.jvm.internal.K.g(accountLoginCurrentAccount2 != null ? accountLoginCurrentAccount2.getAid() : null, account.getAid())) {
                imageView2.setVisibility(0);
                view.setClickable(false);
            } else {
                imageView2.setVisibility(8);
                view.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.login.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(android.view.View view2) {
                        com.mihoyo.platform.account.miyosummer.view.login.AccountAdapter.getView$lambda$1(this.a, account, view2);
                    }
                });
            }
        }
        kotlin.jvm.internal.K.o(view, "itemView");
        return view;
    }
}
