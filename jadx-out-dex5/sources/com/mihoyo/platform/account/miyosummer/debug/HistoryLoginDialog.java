package com.mihoyo.platform.account.miyosummer.debug;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HistoryLoginDialog extends android.app.Dialog {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.debug.HistoryLoginDialog.Companion Companion = new com.mihoyo.platform.account.miyosummer.debug.HistoryLoginDialog.Companion(null);

    @D60.m
    private android.widget.Button btnCancel;

    @D60.m
    private android.widget.ListView listAccount;

    @D60.m
    private final com.mihoyo.platform.account.miyosummer.debug.IHistoryLoginListener listener;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @kz.n
        public final void show(@D60.l android.content.Context context, @D60.l com.mihoyo.platform.account.miyosummer.debug.IHistoryLoginListener iHistoryLoginListener) {
            kotlin.jvm.internal.K.p(context, "context");
            kotlin.jvm.internal.K.p(iHistoryLoginListener, "listener");
            new com.mihoyo.platform.account.miyosummer.debug.HistoryLoginDialog(context, iHistoryLoginListener).show();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryLoginDialog(@D60.l android.content.Context context, @D60.m com.mihoyo.platform.account.miyosummer.debug.IHistoryLoginListener iHistoryLoginListener) {
        super(context, com.mihoyo.platform.account.miyosummer.R.style.BottomDialog);
        kotlin.jvm.internal.K.p(context, "context");
        this.listener = iHistoryLoginListener;
    }

    private final void initView() {
        this.listAccount = (android.widget.ListView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_list_history);
        android.widget.Button button = (android.widget.Button) findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_btn_history);
        this.btnCancel = button;
        if (button != null) {
            button.setOnClickListener(new android.view.View.OnClickListener() { // from class: Qs.b
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.platform.account.miyosummer.debug.HistoryLoginDialog.initView$lambda$0(this.a, view);
                }
            });
        }
        final java.util.List<java.lang.String> all = com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDao.INSTANCE.getAll();
        java.util.List<java.lang.String> list = all;
        if (list == null || list.isEmpty()) {
            return;
        }
        android.content.Context context = getContext();
        kotlin.jvm.internal.K.o(context, "context");
        com.mihoyo.platform.account.miyosummer.debug.HistoryLoginItemAdapter historyLoginItemAdapter = new com.mihoyo.platform.account.miyosummer.debug.HistoryLoginItemAdapter(context, com.mihoyo.platform.account.miyosummer.R.layout.porte_item_history_login, all);
        android.widget.ListView listView = this.listAccount;
        if (listView != null) {
            listView.setAdapter((android.widget.ListAdapter) historyLoginItemAdapter);
        }
        android.widget.ListView listView2 = this.listAccount;
        if (listView2 != null) {
            listView2.setOnItemClickListener(new android.widget.AdapterView.OnItemClickListener() { // from class: Qs.c
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(android.widget.AdapterView adapterView, android.view.View view, int i, long j) {
                    com.mihoyo.platform.account.miyosummer.debug.HistoryLoginDialog.initView$lambda$1(all, this, adapterView, view, i, j);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(com.mihoyo.platform.account.miyosummer.debug.HistoryLoginDialog historyLoginDialog, android.view.View view) {
        kotlin.jvm.internal.K.p(historyLoginDialog, "this$0");
        historyLoginDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(java.util.List list, com.mihoyo.platform.account.miyosummer.debug.HistoryLoginDialog historyLoginDialog, android.widget.AdapterView adapterView, android.view.View view, int i, long j) {
        kotlin.jvm.internal.K.p(historyLoginDialog, "this$0");
        java.lang.String str = (java.lang.String) list.get(i);
        java.lang.String strQuery = com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDao.INSTANCE.query(str);
        com.mihoyo.platform.account.miyosummer.debug.IHistoryLoginListener iHistoryLoginListener = historyLoginDialog.listener;
        if (iHistoryLoginListener != null) {
            iHistoryLoginListener.onLogin(str, strQuery);
        }
        historyLoginDialog.dismiss();
    }

    @kz.n
    public static final void show(@D60.l android.content.Context context, @D60.l com.mihoyo.platform.account.miyosummer.debug.IHistoryLoginListener iHistoryLoginListener) {
        Companion.show(context, iHistoryLoginListener);
    }

    @Override // android.app.Dialog
    public void onCreate(@D60.m android.os.Bundle bundle) {
        android.view.View decorView;
        super.onCreate(bundle);
        setCanceledOnTouchOutside(true);
        setContentView(com.mihoyo.platform.account.miyosummer.R.layout.porte_dialog_history_login);
        android.view.Window window = getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            com.mihoyo.platform.account.miyosummer.utils.ViewUtilsKt.disablePorteForceDark(decorView);
        }
        initView();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        android.view.Window window = getWindow();
        android.view.WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        if (attributes != null) {
            attributes.gravity = 80;
        }
        if (attributes != null) {
            attributes.width = -1;
        }
        if (attributes != null) {
            attributes.height = -2;
        }
        android.view.Window window2 = getWindow();
        if (window2 == null) {
            return;
        }
        window2.setAttributes(attributes);
    }
}
