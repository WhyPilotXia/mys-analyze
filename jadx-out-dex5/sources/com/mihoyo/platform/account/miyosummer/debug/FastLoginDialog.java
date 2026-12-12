package com.mihoyo.platform.account.miyosummer.debug;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class FastLoginDialog extends android.app.Dialog {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.debug.FastLoginDialog.Companion Companion = new com.mihoyo.platform.account.miyosummer.debug.FastLoginDialog.Companion(null);

    @D60.m
    private android.widget.Button btnLogin;

    @D60.m
    private android.widget.EditText editCms;

    @D60.m
    private final com.mihoyo.platform.account.miyosummer.debug.IFastLoginListener listener;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @kz.n
        public final void show(@D60.l android.content.Context context, @D60.l com.mihoyo.platform.account.miyosummer.debug.IFastLoginListener iFastLoginListener) {
            kotlin.jvm.internal.K.p(context, "context");
            kotlin.jvm.internal.K.p(iFastLoginListener, "listener");
            new com.mihoyo.platform.account.miyosummer.debug.FastLoginDialog(context, iFastLoginListener).show();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastLoginDialog(@D60.l android.content.Context context, @D60.m com.mihoyo.platform.account.miyosummer.debug.IFastLoginListener iFastLoginListener) {
        super(context, com.mihoyo.platform.account.miyosummer.R.style.PorteConfirmDialog);
        kotlin.jvm.internal.K.p(context, "context");
        this.listener = iFastLoginListener;
    }

    private final void initView() {
        this.editCms = (android.widget.EditText) findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_edit_cms);
        android.widget.Button button = (android.widget.Button) findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_login_btn_cms);
        this.btnLogin = button;
        if (button != null) {
            button.setOnClickListener(new android.view.View.OnClickListener() { // from class: Qs.a
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.platform.account.miyosummer.debug.FastLoginDialog.initView$lambda$0(this.a, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(com.mihoyo.platform.account.miyosummer.debug.FastLoginDialog fastLoginDialog, android.view.View view) {
        kotlin.jvm.internal.K.p(fastLoginDialog, "this$0");
        android.widget.EditText editText = fastLoginDialog.editCms;
        java.lang.String str = "cms_test" + java.lang.String.valueOf(editText != null ? editText.getText() : null) + "@mihoyo.com";
        com.mihoyo.platform.account.miyosummer.debug.IFastLoginListener iFastLoginListener = fastLoginDialog.listener;
        if (iFastLoginListener != null) {
            iFastLoginListener.onLogin(str, "qwe123");
        }
        fastLoginDialog.dismiss();
    }

    @kz.n
    public static final void show(@D60.l android.content.Context context, @D60.l com.mihoyo.platform.account.miyosummer.debug.IFastLoginListener iFastLoginListener) {
        Companion.show(context, iFastLoginListener);
    }

    @Override // android.app.Dialog
    public void onCreate(@D60.m android.os.Bundle bundle) {
        android.view.View decorView;
        super.onCreate(bundle);
        setCanceledOnTouchOutside(true);
        setContentView(com.mihoyo.platform.account.miyosummer.R.layout.porte_dialog_fast_login);
        android.view.Window window = getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            com.mihoyo.platform.account.miyosummer.utils.ViewUtilsKt.disablePorteForceDark(decorView);
        }
        initView();
    }
}
