package com.mihoyo.platform.account.miyosummer.dialog;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RiskDialog extends android.app.Dialog {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.dialog.RiskDialog.Companion Companion = new com.mihoyo.platform.account.miyosummer.dialog.RiskDialog.Companion(null);

    @D60.m
    private android.widget.LinearLayout layoutBtns;

    @D60.m
    private com.mihoyo.platform.account.sdk.ui.IPorteSelectDialogEventListener listener;

    @D60.m
    private android.widget.TextView tvCancelButton;

    @D60.m
    private android.widget.TextView tvFirstButton;

    @D60.m
    private android.widget.TextView tvMessage;

    @D60.m
    private android.widget.TextView tvSecondButton;

    @D60.m
    private android.widget.TextView tvTitle;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @kz.n
        public final void show(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.CharSequence charSequence, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l com.mihoyo.platform.account.sdk.ui.IPorteSelectDialogEventListener iPorteSelectDialogEventListener) {
            kotlin.jvm.internal.K.p(context, "context");
            kotlin.jvm.internal.K.p(str, "title");
            kotlin.jvm.internal.K.p(charSequence, "message");
            kotlin.jvm.internal.K.p(str2, "firstButtonText");
            kotlin.jvm.internal.K.p(str3, "secondButtonText");
            kotlin.jvm.internal.K.p(iPorteSelectDialogEventListener, "actionListener");
            com.mihoyo.platform.account.miyosummer.dialog.RiskDialog riskDialog = new com.mihoyo.platform.account.miyosummer.dialog.RiskDialog(context);
            riskDialog.show();
            riskDialog.setTitleText(str);
            riskDialog.setMessageText(charSequence);
            riskDialog.setFirstButtonText(str2);
            riskDialog.setSecondButtonText(str3);
            riskDialog.setCancelButtonText("取消");
            riskDialog.setActionListener(iPorteSelectDialogEventListener);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RiskDialog(@D60.l android.content.Context context) {
        super(context, com.mihoyo.platform.account.miyosummer.R.style.PorteRiskDialog);
        kotlin.jvm.internal.K.p(context, "context");
    }

    private final void initView() {
        android.view.ViewGroup.LayoutParams layoutParams;
        this.tvTitle = (android.widget.TextView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.dialog_risk_title);
        this.tvMessage = (android.widget.TextView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.dialog_risk_message);
        this.layoutBtns = (android.widget.LinearLayout) findViewById(com.mihoyo.platform.account.miyosummer.R.id.dialog_risk_layout_button);
        this.tvFirstButton = (android.widget.TextView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.dialog_risk_first_btn);
        this.tvSecondButton = (android.widget.TextView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.dialog_risk_second_btn);
        this.tvCancelButton = (android.widget.TextView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.dialog_risk_cancel_btn);
        android.widget.TextView textView = this.tvFirstButton;
        if (textView != null) {
            textView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.dialog.g
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.platform.account.miyosummer.dialog.RiskDialog.initView$lambda$1(this.a, view);
                }
            });
        }
        android.widget.TextView textView2 = this.tvSecondButton;
        if (textView2 != null) {
            textView2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.dialog.h
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.platform.account.miyosummer.dialog.RiskDialog.initView$lambda$2(this.a, view);
                }
            });
        }
        android.widget.TextView textView3 = this.tvCancelButton;
        if (textView3 != null) {
            textView3.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.dialog.i
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.platform.account.miyosummer.dialog.RiskDialog.initView$lambda$3(this.a, view);
                }
            });
        }
        android.widget.TextView textView4 = this.tvMessage;
        if (textView4 != null) {
            textView4.setGravity(17);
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
        layoutParams.height = porteScreenUtils.getDesignHeight(context2, 146);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(com.mihoyo.platform.account.miyosummer.dialog.RiskDialog riskDialog, android.view.View view) {
        kotlin.jvm.internal.K.p(riskDialog, "this$0");
        riskDialog.dismiss();
        com.mihoyo.platform.account.sdk.ui.IPorteSelectDialogEventListener iPorteSelectDialogEventListener = riskDialog.listener;
        if (iPorteSelectDialogEventListener != null) {
            iPorteSelectDialogEventListener.onFirstButtonClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(com.mihoyo.platform.account.miyosummer.dialog.RiskDialog riskDialog, android.view.View view) {
        kotlin.jvm.internal.K.p(riskDialog, "this$0");
        riskDialog.dismiss();
        com.mihoyo.platform.account.sdk.ui.IPorteSelectDialogEventListener iPorteSelectDialogEventListener = riskDialog.listener;
        if (iPorteSelectDialogEventListener != null) {
            iPorteSelectDialogEventListener.onSecondButtonClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(com.mihoyo.platform.account.miyosummer.dialog.RiskDialog riskDialog, android.view.View view) {
        kotlin.jvm.internal.K.p(riskDialog, "this$0");
        riskDialog.dismiss();
        com.mihoyo.platform.account.sdk.ui.IPorteSelectDialogEventListener iPorteSelectDialogEventListener = riskDialog.listener;
        if (iPorteSelectDialogEventListener != null) {
            iPorteSelectDialogEventListener.onCancelButtonClick();
        }
    }

    @kz.n
    public static final void show(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.CharSequence charSequence, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l com.mihoyo.platform.account.sdk.ui.IPorteSelectDialogEventListener iPorteSelectDialogEventListener) {
        Companion.show(context, str, charSequence, str2, str3, iPorteSelectDialogEventListener);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        com.mihoyo.platform.account.sdk.ui.IPorteSelectDialogEventListener iPorteSelectDialogEventListener = this.listener;
        if (iPorteSelectDialogEventListener != null) {
            iPorteSelectDialogEventListener.onCancelButtonClick();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(@D60.m android.os.Bundle bundle) {
        android.view.WindowManager.LayoutParams attributes;
        android.view.View decorView;
        super.onCreate(bundle);
        setCanceledOnTouchOutside(false);
        setContentView(com.mihoyo.platform.account.miyosummer.R.layout.porte_dialog_risk);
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

    public final void setActionListener(@D60.l com.mihoyo.platform.account.sdk.ui.IPorteSelectDialogEventListener iPorteSelectDialogEventListener) {
        kotlin.jvm.internal.K.p(iPorteSelectDialogEventListener, Mt.a.b);
        this.listener = iPorteSelectDialogEventListener;
    }

    public final void setCancelButtonText(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "text");
        android.widget.TextView textView = this.tvCancelButton;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    public final void setFirstButtonText(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "text");
        android.widget.TextView textView = this.tvFirstButton;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    public final void setMessageText(@D60.l java.lang.CharSequence charSequence) {
        kotlin.jvm.internal.K.p(charSequence, "text");
        android.widget.TextView textView = this.tvMessage;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }

    public final void setSecondButtonText(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "text");
        android.widget.TextView textView = this.tvSecondButton;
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
