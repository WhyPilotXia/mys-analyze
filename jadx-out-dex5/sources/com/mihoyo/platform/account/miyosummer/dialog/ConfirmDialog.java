package com.mihoyo.platform.account.miyosummer.dialog;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ConfirmDialog extends android.app.Dialog {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.dialog.ConfirmDialog.Companion Companion = new com.mihoyo.platform.account.miyosummer.dialog.ConfirmDialog.Companion(null);

    @D60.m
    private android.widget.LinearLayout layoutBtns;

    @D60.m
    private com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener listener;

    @D60.m
    private android.widget.TextView tvMessage;

    @D60.m
    private android.widget.TextView tvNegativeButton;

    @D60.m
    private android.widget.TextView tvPositiveButton;

    @D60.m
    private android.widget.TextView tvTitle;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @kz.n
        public final void show(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.CharSequence charSequence, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener iPorteDialogEventListener, boolean z) {
            kotlin.jvm.internal.K.p(context, "context");
            kotlin.jvm.internal.K.p(str, "title");
            kotlin.jvm.internal.K.p(charSequence, "message");
            kotlin.jvm.internal.K.p(str2, "negativeButtonText");
            kotlin.jvm.internal.K.p(str3, "positiveButtonText");
            kotlin.jvm.internal.K.p(iPorteDialogEventListener, "actionListener");
            com.mihoyo.platform.account.miyosummer.dialog.ConfirmDialog confirmDialog = new com.mihoyo.platform.account.miyosummer.dialog.ConfirmDialog(context);
            confirmDialog.show();
            confirmDialog.setTitleText(str);
            confirmDialog.setMessageText(charSequence);
            confirmDialog.setNegativeButtonText(str2);
            confirmDialog.setPositiveButtonText(str3);
            confirmDialog.setActionListener(iPorteDialogEventListener);
            if (z) {
                confirmDialog.setPositiveButtonColor();
            }
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfirmDialog(@D60.l android.content.Context context) {
        super(context, com.mihoyo.platform.account.miyosummer.R.style.PorteConfirmDialog);
        kotlin.jvm.internal.K.p(context, "context");
    }

    private final void initView() {
        android.view.ViewGroup.LayoutParams layoutParams;
        this.tvTitle = (android.widget.TextView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.dialog_confirm_title);
        this.tvMessage = (android.widget.TextView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.dialog_confirm_message);
        this.layoutBtns = (android.widget.LinearLayout) findViewById(com.mihoyo.platform.account.miyosummer.R.id.dialog_confirm_layout_button);
        this.tvNegativeButton = (android.widget.TextView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.dialog_confirm_negative_btn);
        this.tvPositiveButton = (android.widget.TextView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.dialog_confirm_positive_btn);
        android.widget.TextView textView = this.tvNegativeButton;
        if (textView != null) {
            textView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.dialog.a
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.platform.account.miyosummer.dialog.ConfirmDialog.initView$lambda$1(this.a, view);
                }
            });
        }
        android.widget.TextView textView2 = this.tvPositiveButton;
        if (textView2 != null) {
            textView2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.dialog.b
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.platform.account.miyosummer.dialog.ConfirmDialog.initView$lambda$2(this.a, view);
                }
            });
        }
        android.widget.TextView textView3 = this.tvMessage;
        if (textView3 != null) {
            textView3.setGravity(17);
        }
        android.widget.TextView textView4 = this.tvMessage;
        if (textView4 != null) {
            textView4.setHighlightColor(d2.d.getColor(getContext(), android.R.color.transparent));
        }
        android.widget.TextView textView5 = this.tvMessage;
        if (textView5 != null) {
            textView5.setMovementMethod(android.text.method.LinkMovementMethod.getInstance());
        }
        android.widget.LinearLayout linearLayout = this.layoutBtns;
        if (linearLayout == null || (layoutParams = linearLayout.getLayoutParams()) == null) {
            return;
        }
        com.mihoyo.platform.account.miyosummer.utils.PorteScreenUtils porteScreenUtils = com.mihoyo.platform.account.miyosummer.utils.PorteScreenUtils.INSTANCE;
        android.content.Context context = getContext();
        kotlin.jvm.internal.K.o(context, "context");
        layoutParams.width = porteScreenUtils.getDesignWidth(context, 285);
        android.content.Context context2 = getContext();
        kotlin.jvm.internal.K.o(context2, "context");
        layoutParams.height = porteScreenUtils.getDesignHeight(context2, 46);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(com.mihoyo.platform.account.miyosummer.dialog.ConfirmDialog confirmDialog, android.view.View view) {
        kotlin.jvm.internal.K.p(confirmDialog, "this$0");
        confirmDialog.dismiss();
        com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener iPorteDialogEventListener = confirmDialog.listener;
        if (iPorteDialogEventListener != null) {
            iPorteDialogEventListener.onNegativeButtonClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(com.mihoyo.platform.account.miyosummer.dialog.ConfirmDialog confirmDialog, android.view.View view) {
        kotlin.jvm.internal.K.p(confirmDialog, "this$0");
        confirmDialog.dismiss();
        com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener iPorteDialogEventListener = confirmDialog.listener;
        if (iPorteDialogEventListener != null) {
            iPorteDialogEventListener.onPositiveButtonClick();
        }
    }

    @kz.n
    public static final void show(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.CharSequence charSequence, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener iPorteDialogEventListener, boolean z) {
        Companion.show(context, str, charSequence, str2, str3, iPorteDialogEventListener, z);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener iPorteDialogEventListener = this.listener;
        if (iPorteDialogEventListener != null) {
            iPorteDialogEventListener.onNegativeButtonClick();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(@D60.m android.os.Bundle bundle) {
        android.view.WindowManager.LayoutParams attributes;
        android.view.View decorView;
        super.onCreate(bundle);
        setCanceledOnTouchOutside(false);
        setContentView(com.mihoyo.platform.account.miyosummer.R.layout.porte_dialog_confirm);
        android.view.Window window = getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            com.mihoyo.platform.account.miyosummer.utils.ViewUtilsKt.disablePorteForceDark(decorView);
        }
        android.view.Window window2 = getWindow();
        if (window2 != null) {
            window2.setGravity(17);
        }
        android.view.Window window3 = getWindow();
        if (window3 != null && (attributes = window3.getAttributes()) != null) {
            com.mihoyo.platform.account.miyosummer.utils.PorteScreenUtils porteScreenUtils = com.mihoyo.platform.account.miyosummer.utils.PorteScreenUtils.INSTANCE;
            android.content.Context context = getContext();
            kotlin.jvm.internal.K.o(context, "context");
            attributes.width = porteScreenUtils.getDesignWidth(context, 285);
        }
        initView();
    }

    public final void setActionListener(@D60.l com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener iPorteDialogEventListener) {
        kotlin.jvm.internal.K.p(iPorteDialogEventListener, Mt.a.b);
        this.listener = iPorteDialogEventListener;
    }

    public final void setMessageText(@D60.l java.lang.CharSequence charSequence) {
        kotlin.jvm.internal.K.p(charSequence, "text");
        android.widget.TextView textView = this.tvMessage;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }

    public final void setNegativeButtonText(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "text");
        android.widget.TextView textView = this.tvNegativeButton;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    public final void setPositiveButtonColor() {
        android.widget.TextView textView = this.tvPositiveButton;
        if (textView != null) {
            textView.setTextColor(d2.d.getColor(getContext(), com.mihoyo.platform.account.miyosummer.R.color.text_red));
        }
    }

    public final void setPositiveButtonText(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "text");
        android.widget.TextView textView = this.tvPositiveButton;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    public final void setTitleText(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "text");
        android.widget.TextView textView = this.tvTitle;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }
}
