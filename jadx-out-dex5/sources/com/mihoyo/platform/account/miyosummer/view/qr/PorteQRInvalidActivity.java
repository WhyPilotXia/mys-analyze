package com.mihoyo.platform.account.miyosummer.view.qr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteQRInvalidActivity extends com.mihoyo.platform.account.miyosummer.view.common.PorteBaseActivity {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.qr.PorteQRInvalidActivity.Companion Companion = new com.mihoyo.platform.account.miyosummer.view.qr.PorteQRInvalidActivity.Companion(null);

    @D60.m
    private static com.mihoyo.platform.account.sdk.callback.IQRLoginCallback qrCallback;
    private android.widget.Button btnReScan;
    private android.widget.LinearLayout ivBack;
    private android.widget.ImageView ivIcon;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void open(@D60.l android.content.Context context, @D60.m com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback) {
            kotlin.jvm.internal.K.p(context, "context");
            com.mihoyo.platform.account.miyosummer.view.qr.PorteQRInvalidActivity.qrCallback = iQRLoginCallback;
            android.content.Intent intent = new android.content.Intent(context, (java.lang.Class<?>) com.mihoyo.platform.account.miyosummer.view.qr.PorteQRInvalidActivity.class);
            intent.addFlags(x60.c.C);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void close() {
        com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback = qrCallback;
        if (iQRLoginCallback != null) {
            iQRLoginCallback.onCancel(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CANCEL_QR_INVALID);
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initViews() {
        android.view.View viewFindViewById = findViewById(com.mihoyo.platform.account.miyosummer.R.id.qr_invalid_lay_back);
        kotlin.jvm.internal.K.o(viewFindViewById, "findViewById(R.id.qr_invalid_lay_back)");
        this.ivBack = (android.widget.LinearLayout) viewFindViewById;
        android.view.View viewFindViewById2 = findViewById(com.mihoyo.platform.account.miyosummer.R.id.qr_invalid_icon);
        kotlin.jvm.internal.K.o(viewFindViewById2, "findViewById(R.id.qr_invalid_icon)");
        this.ivIcon = (android.widget.ImageView) viewFindViewById2;
        android.view.View viewFindViewById3 = findViewById(com.mihoyo.platform.account.miyosummer.R.id.qr_invalid_rescan_btn);
        kotlin.jvm.internal.K.o(viewFindViewById3, "findViewById(R.id.qr_invalid_rescan_btn)");
        this.btnReScan = (android.widget.Button) viewFindViewById3;
        try {
            int screenHeight = com.mihoyo.platform.account.miyosummer.utils.PorteScreenUtils.INSTANCE.getScreenHeight(this) / 3;
            android.widget.ImageView imageView = this.ivIcon;
            if (imageView == null) {
                kotlin.jvm.internal.K.S("ivIcon");
                imageView = null;
            }
            android.view.ViewGroup.MarginLayoutParams marginLayoutParams = (android.view.ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            if (marginLayoutParams == null) {
                return;
            }
            marginLayoutParams.topMargin = screenHeight;
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    private final void setupViews() {
        android.widget.LinearLayout linearLayout = this.ivBack;
        android.widget.Button button = null;
        if (linearLayout == null) {
            kotlin.jvm.internal.K.S("ivBack");
            linearLayout = null;
        }
        linearLayout.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.qr.e
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.qr.PorteQRInvalidActivity.setupViews$lambda$0(this.a, view);
            }
        });
        android.widget.Button button2 = this.btnReScan;
        if (button2 == null) {
            kotlin.jvm.internal.K.S("btnReScan");
        } else {
            button = button2;
        }
        button.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.qr.f
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.qr.PorteQRInvalidActivity.setupViews$lambda$1(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$0(com.mihoyo.platform.account.miyosummer.view.qr.PorteQRInvalidActivity porteQRInvalidActivity, android.view.View view) {
        kotlin.jvm.internal.K.p(porteQRInvalidActivity, "this$0");
        porteQRInvalidActivity.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(com.mihoyo.platform.account.miyosummer.view.qr.PorteQRInvalidActivity porteQRInvalidActivity, android.view.View view) {
        kotlin.jvm.internal.K.p(porteQRInvalidActivity, "this$0");
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportQRLogin(com.mihoyo.platform.account.sdk.constant.QRLoginStage.CLICK_RESCAN_BTN.getStage());
        porteQRInvalidActivity.close();
    }

    public void onBackPressed() {
        close();
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.common.PorteBaseActivity
    public void onCreate(@D60.m android.os.Bundle bundle) {
        super.onCreate(bundle);
        setContentView(com.mihoyo.platform.account.miyosummer.R.layout.porte_activity_qr_invalid);
        initViews();
        setupViews();
    }

    public void onDestroy() {
        qrCallback = null;
        super.onDestroy();
    }

    public void onPause() {
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportQRLogin(com.mihoyo.platform.account.sdk.constant.QRLoginStage.CLOSE_QR_INVALIED_VIEW.getStage());
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
    }

    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportQRLogin(com.mihoyo.platform.account.sdk.constant.QRLoginStage.OPEN_QR_INVALIED_VIEW.getStage());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mihoyo.platform.account.miyosummer.view.common.PorteBaseActivity
    public void setStatusBarColor() {
        android.view.Window window = getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
        }
        android.view.Window window2 = getWindow();
        if (window2 != null) {
            window2.setStatusBarColor(d2.d.getColor(this, com.mihoyo.platform.account.miyosummer.R.color.rect_gray));
        }
        android.view.Window window3 = getWindow();
        android.view.View decorView = window3 != null ? window3.getDecorView() : null;
        if (decorView == null) {
            return;
        }
        decorView.setSystemUiVisibility(8192);
    }
}
