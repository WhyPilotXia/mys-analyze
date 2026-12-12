package com.mihoyo.platform.account.miyosummer.view.qr;

@kotlin.jvm.internal.r0({"SMAP\nPorteQRConfirmActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PorteQRConfirmActivity.kt\ncom/mihoyo/platform/account/miyosummer/view/qr/PorteQRConfirmActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,209:1\n1#2:210\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteQRConfirmActivity extends com.mihoyo.platform.account.miyosummer.view.common.PorteBaseActivity {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity.Companion Companion = new com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity.Companion(null);

    @D60.m
    @android.annotation.SuppressLint({"StaticFieldLeak"})
    private static androidx.appcompat.app.AppCompatActivity activity;

    @D60.m
    private static com.mihoyo.platform.account.sdk.callback.IQRLoginCallback qrCallback;
    private android.widget.Button btnLogin;
    private android.widget.LinearLayout ivBack;
    private android.widget.ImageView ivGameIcon;
    private final int msgIdConfirm = 102;

    @D60.m
    private com.mihoyo.platform.account.miyosummer.view.qr.QRLoginPresenter presenter;

    @D60.m
    private com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity scanResult;

    @D60.m
    private java.lang.String scanUrl;

    @D60.m
    private android.os.Handler timeHandler;
    private android.widget.TextView tvAccountName;
    private android.widget.TextView tvCancel;
    private android.widget.TextView tvRiskTip;
    private android.widget.TextView tvTips;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.m
        public final androidx.appcompat.app.AppCompatActivity getActivity() {
            return com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity.activity;
        }

        @D60.m
        public final com.mihoyo.platform.account.sdk.callback.IQRLoginCallback getCallback() {
            return com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity.qrCallback;
        }

        public final void open$mys_release(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity scanQRLoginEntity, @D60.m com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback) {
            kotlin.jvm.internal.K.p(context, "context");
            kotlin.jvm.internal.K.p(str, "url");
            kotlin.jvm.internal.K.p(scanQRLoginEntity, "scanResp");
            com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity.qrCallback = iQRLoginCallback;
            android.content.Intent intent = new android.content.Intent(context, (java.lang.Class<?>) com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity.class);
            intent.addFlags(x60.c.C);
            intent.putExtra("url", str);
            intent.putExtra("scan_result", com.mihoyo.platform.utilities.JsonHelper.INSTANCE.toJSONString(scanQRLoginEntity));
            context.startActivity(intent);
        }

        public final void setActivity$mys_release(@D60.m androidx.appcompat.app.AppCompatActivity appCompatActivity) {
            com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity.activity = appCompatActivity;
        }

        private Companion() {
        }
    }

    private final void close() {
        com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback = qrCallback;
        if (iQRLoginCallback != null) {
            iQRLoginCallback.onCancel(com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CANCEL_QR_CONFIRM);
        }
        finish();
    }

    private final void initViews() {
        android.view.View viewFindViewById = findViewById(com.mihoyo.platform.account.miyosummer.R.id.qr_login_lay_back);
        kotlin.jvm.internal.K.o(viewFindViewById, "findViewById(R.id.qr_login_lay_back)");
        this.ivBack = (android.widget.LinearLayout) viewFindViewById;
        android.view.View viewFindViewById2 = findViewById(com.mihoyo.platform.account.miyosummer.R.id.qr_login_iv_icon);
        kotlin.jvm.internal.K.o(viewFindViewById2, "findViewById(R.id.qr_login_iv_icon)");
        this.ivGameIcon = (android.widget.ImageView) viewFindViewById2;
        android.view.View viewFindViewById3 = findViewById(com.mihoyo.platform.account.miyosummer.R.id.qr_login_tv_tip);
        kotlin.jvm.internal.K.o(viewFindViewById3, "findViewById(R.id.qr_login_tv_tip)");
        this.tvTips = (android.widget.TextView) viewFindViewById3;
        android.view.View viewFindViewById4 = findViewById(com.mihoyo.platform.account.miyosummer.R.id.qr_login_tv_account);
        kotlin.jvm.internal.K.o(viewFindViewById4, "findViewById(R.id.qr_login_tv_account)");
        this.tvAccountName = (android.widget.TextView) viewFindViewById4;
        android.view.View viewFindViewById5 = findViewById(com.mihoyo.platform.account.miyosummer.R.id.qr_login_tv_risk);
        kotlin.jvm.internal.K.o(viewFindViewById5, "findViewById(R.id.qr_login_tv_risk)");
        this.tvRiskTip = (android.widget.TextView) viewFindViewById5;
        android.view.View viewFindViewById6 = findViewById(com.mihoyo.platform.account.miyosummer.R.id.qr_login_btn);
        kotlin.jvm.internal.K.o(viewFindViewById6, "findViewById(R.id.qr_login_btn)");
        this.btnLogin = (android.widget.Button) viewFindViewById6;
        android.view.View viewFindViewById7 = findViewById(com.mihoyo.platform.account.miyosummer.R.id.qr_login_tv_cancel);
        kotlin.jvm.internal.K.o(viewFindViewById7, "findViewById(R.id.qr_login_tv_cancel)");
        this.tvCancel = (android.widget.TextView) viewFindViewById7;
    }

    private final void setBtnTimer() {
        android.widget.Button button = this.btnLogin;
        if (button == null) {
            kotlin.jvm.internal.K.S("btnLogin");
            button = null;
        }
        button.setEnabled(false);
        button.setBackground(d2.d.getDrawable(button.getContext(), com.mihoyo.platform.account.miyosummer.R.drawable.porte_login_btn_disable));
        button.setTextColor(d2.d.getColor(button.getContext(), com.mihoyo.platform.account.miyosummer.R.color.text_disable));
        final kotlin.jvm.internal.k0.f fVar = new kotlin.jvm.internal.k0.f();
        fVar.a = 5;
        final java.lang.String str = "确认登录";
        android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper(), new android.os.Handler.Callback() { // from class: com.mihoyo.platform.account.miyosummer.view.qr.d
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(android.os.Message message) {
                return com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity.setBtnTimer$lambda$8(fVar, this, str, message);
            }
        });
        this.timeHandler = handler;
        android.os.Message messageObtain = android.os.Message.obtain();
        messageObtain.what = this.msgIdConfirm;
        handler.sendMessage(messageObtain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setBtnTimer$lambda$8(kotlin.jvm.internal.k0.f fVar, com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity porteQRConfirmActivity, java.lang.String str, android.os.Message message) {
        kotlin.jvm.internal.K.p(fVar, "$timeCount");
        kotlin.jvm.internal.K.p(porteQRConfirmActivity, "this$0");
        kotlin.jvm.internal.K.p(str, "$defaultText");
        kotlin.jvm.internal.K.p(message, "it");
        android.widget.Button button = null;
        if (fVar.a <= 0) {
            android.widget.Button button2 = porteQRConfirmActivity.btnLogin;
            if (button2 == null) {
                kotlin.jvm.internal.K.S("btnLogin");
            } else {
                button = button2;
            }
            button.setText(str);
            button.setEnabled(true);
            button.setBackground(d2.d.getDrawable(button.getContext(), com.mihoyo.platform.account.miyosummer.R.drawable.porte_login_btn_enable));
            button.setTextColor(d2.d.getColor(button.getContext(), com.mihoyo.platform.account.miyosummer.R.color.white));
            return false;
        }
        android.widget.Button button3 = porteQRConfirmActivity.btnLogin;
        if (button3 == null) {
            kotlin.jvm.internal.K.S("btnLogin");
        } else {
            button = button3;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(str);
        sb.append((char) 65288);
        int i = fVar.a;
        fVar.a = i - 1;
        sb.append(i);
        sb.append("s）");
        button.setText(sb.toString());
        android.os.Handler handler = porteQRConfirmActivity.timeHandler;
        if (handler == null) {
            return false;
        }
        android.os.Message messageObtain = android.os.Message.obtain();
        messageObtain.what = porteQRConfirmActivity.msgIdConfirm;
        handler.sendMessageDelayed(messageObtain, 1000L);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupViews() {
        java.lang.String riskNote;
        android.widget.LinearLayout linearLayout = this.ivBack;
        android.widget.Button button = null;
        if (linearLayout == null) {
            kotlin.jvm.internal.K.S("ivBack");
            linearLayout = null;
        }
        linearLayout.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.qr.a
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity.setupViews$lambda$0(this.a, view);
            }
        });
        android.widget.TextView textView = this.tvCancel;
        if (textView == null) {
            kotlin.jvm.internal.K.S("tvCancel");
            textView = null;
        }
        textView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.qr.b
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity.setupViews$lambda$2(this.a, view);
            }
        });
        android.widget.TextView textView2 = this.tvTips;
        if (textView2 == null) {
            kotlin.jvm.internal.K.S("tvTips");
            textView2 = null;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("将用以下账号登录");
        com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity scanQRLoginEntity = this.scanResult;
        sb.append(scanQRLoginEntity != null ? scanQRLoginEntity.getAppName() : null);
        textView2.setText(sb.toString());
        android.widget.TextView textView3 = this.tvAccountName;
        if (textView3 == null) {
            kotlin.jvm.internal.K.S("tvAccountName");
            textView3 = null;
        }
        com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity scanQRLoginEntity2 = this.scanResult;
        textView3.setText(scanQRLoginEntity2 != null ? scanQRLoginEntity2.getAccountName() : null);
        android.widget.TextView textView4 = this.tvRiskTip;
        if (textView4 == null) {
            kotlin.jvm.internal.K.S("tvRiskTip");
            textView4 = null;
        }
        com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity scanQRLoginEntity3 = this.scanResult;
        textView4.setText(scanQRLoginEntity3 != null ? scanQRLoginEntity3.getRiskNote() : null);
        try {
            com.bumptech.glide.n nVarH = com.bumptech.glide.c.H(this);
            com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity scanQRLoginEntity4 = this.scanResult;
            com.bumptech.glide.m mVarW0 = nVarH.E(scanQRLoginEntity4 != null ? scanQRLoginEntity4.getIconUrl() : null).T0(Mc.i.S0(new Dc.E((int) com.mihoyo.platform.account.miyosummer.utils.PorteScreenUtils.INSTANCE.dp2px(this, 16.0f)))).z(com.mihoyo.platform.account.miyosummer.R.drawable.porte_qr_default_icon).x(com.mihoyo.platform.account.miyosummer.R.drawable.porte_qr_default_icon).w0(com.mihoyo.platform.account.miyosummer.R.drawable.porte_qr_default_icon);
            android.widget.ImageView imageView = this.ivGameIcon;
            if (imageView == null) {
                kotlin.jvm.internal.K.S("ivGameIcon");
                imageView = null;
            }
            mVarW0.l1(imageView);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
        com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity scanQRLoginEntity5 = this.scanResult;
        if (scanQRLoginEntity5 != null && (riskNote = scanQRLoginEntity5.getRiskNote()) != null && riskNote.length() > 0) {
            setBtnTimer();
        }
        android.widget.Button button2 = this.btnLogin;
        if (button2 == null) {
            kotlin.jvm.internal.K.S("btnLogin");
        } else {
            button = button2;
        }
        button.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.view.qr.c
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity.setupViews$lambda$4(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$0(com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity porteQRConfirmActivity, android.view.View view) {
        kotlin.jvm.internal.K.p(porteQRConfirmActivity, "this$0");
        porteQRConfirmActivity.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity porteQRConfirmActivity, android.view.View view) {
        com.mihoyo.platform.account.miyosummer.view.qr.QRLoginPresenter qRLoginPresenter;
        kotlin.jvm.internal.K.p(porteQRConfirmActivity, "this$0");
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportQRLogin(com.mihoyo.platform.account.sdk.constant.QRLoginStage.CLICK_CANCEL_BTN.getStage());
        java.lang.String str = porteQRConfirmActivity.scanUrl;
        if (str != null && (qRLoginPresenter = porteQRConfirmActivity.presenter) != null) {
            qRLoginPresenter.cancelQRLogin(str);
        }
        porteQRConfirmActivity.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4(com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity porteQRConfirmActivity, android.view.View view) {
        com.mihoyo.platform.account.miyosummer.view.qr.QRLoginPresenter qRLoginPresenter;
        kotlin.jvm.internal.K.p(porteQRConfirmActivity, "this$0");
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportQRLogin(com.mihoyo.platform.account.sdk.constant.QRLoginStage.CLICK_LOGIN_BTN.getStage());
        java.lang.String str = porteQRConfirmActivity.scanUrl;
        if (str == null || (qRLoginPresenter = porteQRConfirmActivity.presenter) == null) {
            return;
        }
        qRLoginPresenter.confirmLogin(str);
    }

    public void onBackPressed() {
        close();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mihoyo.platform.account.miyosummer.view.common.PorteBaseActivity
    public void onCreate(@D60.m android.os.Bundle bundle) {
        super.onCreate(bundle);
        setContentView(com.mihoyo.platform.account.miyosummer.R.layout.porte_activity_qr_confirm);
        Companion.setActivity$mys_release(this);
        initViews();
        this.scanUrl = getIntent().getStringExtra("url");
        this.scanResult = (com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity) com.mihoyo.platform.utilities.JsonHelper.INSTANCE.fromJSON(getIntent().getStringExtra("scan_result"), com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity.class);
        setupViews();
        this.presenter = new com.mihoyo.platform.account.miyosummer.view.qr.QRLoginPresenter(this, new com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener() { // from class: com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity.onCreate.1
            @Override // com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener
            public void onLoginEnd() {
                android.widget.Button button = com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity.this.btnLogin;
                if (button == null) {
                    kotlin.jvm.internal.K.S("btnLogin");
                    button = null;
                }
                button.setClickable(true);
            }

            @Override // com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener
            public void onLoginStart() {
                android.widget.Button button = com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity.this.btnLogin;
                if (button == null) {
                    kotlin.jvm.internal.K.S("btnLogin");
                    button = null;
                }
                button.setClickable(false);
            }
        });
    }

    public void onDestroy() {
        android.os.Handler handler = this.timeHandler;
        if (handler != null) {
            handler.removeMessages(this.msgIdConfirm);
        }
        qrCallback = null;
        com.mihoyo.platform.account.miyosummer.view.qr.QRLoginPresenter qRLoginPresenter = this.presenter;
        if (qRLoginPresenter != null) {
            qRLoginPresenter.onClose();
        }
        this.presenter = null;
        Companion.setActivity$mys_release(null);
        super.onDestroy();
    }

    public void onPause() {
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportQRLogin(com.mihoyo.platform.account.sdk.constant.QRLoginStage.CLOSE_QR_CONFIRM_VIEW.getStage());
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
    }

    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportQRLogin(com.mihoyo.platform.account.sdk.constant.QRLoginStage.OPEN_QR_CONFIRM_VIEW.getStage());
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
