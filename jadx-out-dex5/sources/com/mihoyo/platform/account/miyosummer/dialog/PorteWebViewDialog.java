package com.mihoyo.platform.account.miyosummer.dialog;

@kotlin.jvm.internal.r0({"SMAP\nPorteWebViewDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PorteWebViewDialog.kt\ncom/mihoyo/platform/account/miyosummer/dialog/PorteWebViewDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteWebViewDialog extends android.app.Dialog {

    @D60.m
    private android.widget.ImageView btnBack;

    @D60.m
    private android.widget.ImageView btnClose;

    @D60.m
    private android.widget.Button btnRefresh;

    @D60.m
    private android.widget.RelativeLayout errCoverView;

    @D60.l
    private com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener eventListener;
    private boolean isSuccess;

    @D60.m
    private android.widget.ImageView ivErrIcon;

    @D60.m
    private com.mihoyo.platform.account.sdk.webview.IWebJSCallback jsCloseCallback;

    @D60.m
    private android.widget.ImageView loadingIcon;

    @D60.m
    private android.widget.RelativeLayout loadingView;

    @D60.m
    private android.webkit.WebView mWebView;
    private boolean showLoading;

    @D60.m
    private android.widget.TextView tvErrMsg;

    @D60.m
    private android.widget.TextView tvErrTitle;

    @D60.m
    private android.widget.TextView tvTitle;

    @D60.l
    private java.lang.String webUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PorteWebViewDialog(@D60.l android.content.Context context, @D60.l java.lang.String str, boolean z, @D60.l com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener iPorteWebEventListener) {
        super(context, com.mihoyo.platform.account.miyosummer.R.style.PorteWebDialog);
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "webUrl");
        kotlin.jvm.internal.K.p(iPorteWebEventListener, "eventListener");
        this.webUrl = str;
        this.showLoading = z;
        this.eventListener = iPorteWebEventListener;
        this.isSuccess = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBackPressed$lambda$1(com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog porteWebViewDialog, java.lang.String str) {
        kotlin.jvm.internal.K.p(porteWebViewDialog, "this$0");
        if (kotlin.jvm.internal.K.g(str, "true")) {
            return;
        }
        android.webkit.WebView webView = porteWebViewDialog.mWebView;
        if (webView == null || !webView.canGoBack()) {
            porteWebViewDialog.dismiss();
            porteWebViewDialog.eventListener.onCloseButtonClick();
        } else {
            android.webkit.WebView webView2 = porteWebViewDialog.mWebView;
            if (webView2 != null) {
                webView2.goBack();
            }
        }
    }

    private final void setKeyBoard() {
        android.view.Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(18);
        }
    }

    private final void setStatusBar() {
        android.view.View decorView;
        android.view.Window window = getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
        }
        android.view.Window window2 = getWindow();
        if (window2 != null) {
            window2.setStatusBarColor(d2.d.getColor(getContext(), com.mihoyo.platform.account.miyosummer.R.color.rect_gray));
        }
        android.view.Window window3 = getWindow();
        if (window3 == null || (decorView = window3.getDecorView()) == null) {
            return;
        }
        decorView.setSystemUiVisibility(8192);
    }

    private final void setupViews() {
        this.btnBack = (android.widget.ImageView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_sdk_webview_back);
        this.btnClose = (android.widget.ImageView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_sdk_webview_close);
        this.tvTitle = (android.widget.TextView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_sdk_webview_title);
        this.loadingView = (android.widget.RelativeLayout) findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_sdk_webview_loading);
        this.loadingIcon = (android.widget.ImageView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_sdk_web_loading_icon);
        this.errCoverView = (android.widget.RelativeLayout) findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_sdk_webview_cover);
        this.btnRefresh = (android.widget.Button) findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_sdk_web_cover_btn);
        this.tvErrTitle = (android.widget.TextView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_sdk_web_cover_title);
        this.tvErrMsg = (android.widget.TextView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_sdk_web_cover_msg);
        this.ivErrIcon = (android.widget.ImageView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_sdk_web_cover_icon);
        this.mWebView = (android.webkit.WebView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.account_sdk_webview);
        android.widget.ImageView imageView = this.btnBack;
        if (imageView != null) {
            imageView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.dialog.c
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.setupViews$lambda$2(this.a, view);
                }
            });
        }
        android.widget.ImageView imageView2 = this.btnClose;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.dialog.d
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.setupViews$lambda$3(this.a, view);
                }
            });
        }
        android.widget.Button button = this.btnRefresh;
        if (button != null) {
            button.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.dialog.e
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.setupViews$lambda$4(this.a, view);
                }
            });
        }
        android.webkit.WebView webView = this.mWebView;
        if (webView == null) {
            return;
        }
        webView.setWebChromeClient(new android.webkit.WebChromeClient() { // from class: com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.setupViews.4
            @Override // android.webkit.WebChromeClient
            public boolean onCreateWindow(@D60.m android.webkit.WebView webView2, boolean z, boolean z2, @D60.m android.os.Message message) {
                android.os.Bundle data;
                android.os.Handler handler;
                java.lang.String string = null;
                android.os.Message messageObtainMessage = (webView2 == null || (handler = webView2.getHandler()) == null) ? null : handler.obtainMessage();
                if (webView2 != null) {
                    webView2.requestFocusNodeHref(messageObtainMessage);
                }
                if (messageObtainMessage != null && (data = messageObtainMessage.getData()) != null) {
                    string = data.getString("url");
                }
                if (string == null || string.length() == 0) {
                    return true;
                }
                com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper porteWebViewHelper = com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE;
                android.content.Context context = com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.getContext();
                kotlin.jvm.internal.K.o(context, "context");
                porteWebViewHelper.openMultiWebView(context, string);
                return true;
            }

            @Override // android.webkit.WebChromeClient
            @android.annotation.SuppressLint({"SetTextI18n"})
            public void onReceivedTitle(@D60.l android.webkit.WebView webView2, @D60.l java.lang.String str) {
                java.lang.String url;
                kotlin.jvm.internal.K.p(webView2, "view");
                kotlin.jvm.internal.K.p(str, "title");
                if (str.length() == 0 || JA.P.n3(str, ".com", false, 2, (java.lang.Object) null)) {
                    android.widget.TextView textView = com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.tvTitle;
                    if (textView != null) {
                        textView.setText("");
                    }
                } else if (JA.K.J2(str, "http", false, 2, (java.lang.Object) null) || (url = webView2.getUrl()) == null || JA.P.n3(url, str, false, 2, (java.lang.Object) null)) {
                    android.widget.TextView textView2 = com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.tvTitle;
                    if (textView2 != null) {
                        textView2.setText("");
                    }
                } else {
                    android.widget.TextView textView3 = com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.tvTitle;
                    if (textView3 != null) {
                        textView3.setText(str);
                    }
                }
                super.onReceivedTitle(webView2, str);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onShowFileChooser(@D60.m android.webkit.WebView webView2, @D60.m android.webkit.ValueCallback<android.net.Uri[]> valueCallback, @D60.l android.webkit.WebChromeClient.FileChooserParams fileChooserParams) {
                kotlin.jvm.internal.K.p(fileChooserParams, "fileChooserParams");
                com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils fileChooserUtils = com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils.INSTANCE;
                android.content.Context context = com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.getContext();
                kotlin.jvm.internal.K.o(context, "context");
                return fileChooserUtils.dealFileChooser(context, valueCallback, fileChooserParams);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog porteWebViewDialog, android.view.View view) {
        kotlin.jvm.internal.K.p(porteWebViewDialog, "this$0");
        porteWebViewDialog.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3(com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog porteWebViewDialog, android.view.View view) {
        kotlin.jvm.internal.K.p(porteWebViewDialog, "this$0");
        porteWebViewDialog.dismiss();
        porteWebViewDialog.eventListener.onCloseButtonClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4(com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog porteWebViewDialog, android.view.View view) {
        kotlin.jvm.internal.K.p(porteWebViewDialog, "this$0");
        android.webkit.WebView webView = porteWebViewDialog.mWebView;
        if (webView != null) {
            webView.reload();
        }
    }

    private final void startLoadingAnimation() {
        android.view.animation.RotateAnimation rotateAnimation = new android.view.animation.RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(500L);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setInterpolator(new android.view.animation.LinearInterpolator());
        rotateAnimation.setRepeatMode(1);
        rotateAnimation.setRepeatCount(-1);
        android.widget.ImageView imageView = this.loadingIcon;
        if (imageView != null) {
            imageView.startAnimation(rotateAnimation);
        }
    }

    public final void loadUrl(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "url");
        android.webkit.WebView webView = this.mWebView;
        if (webView != null) {
            webView.loadUrl(str);
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        java.lang.String backConfirmMethod = com.mihoyo.platform.account.sdk.webview.js.PorteJsBridge.Companion.getBackConfirmMethod();
        if (backConfirmMethod != null && backConfirmMethod.length() != 0) {
            java.lang.String str = backConfirmMethod + "()";
            android.webkit.WebView webView = this.mWebView;
            if (webView != null) {
                webView.evaluateJavascript(str, new android.webkit.ValueCallback() { // from class: com.mihoyo.platform.account.miyosummer.dialog.f
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(java.lang.Object obj) {
                        com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.onBackPressed$lambda$1(this.a, (java.lang.String) obj);
                    }
                });
                return;
            }
            return;
        }
        android.webkit.WebView webView2 = this.mWebView;
        if (webView2 == null || !webView2.canGoBack()) {
            dismiss();
            this.eventListener.onCloseButtonClick();
        } else {
            android.webkit.WebView webView3 = this.mWebView;
            if (webView3 != null) {
                webView3.goBack();
            }
        }
    }

    @Override // android.app.Dialog
    public void onCreate(@D60.m android.os.Bundle bundle) {
        android.view.View decorView;
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(com.mihoyo.platform.account.miyosummer.R.layout.porte_dialog_webview);
        android.view.Window window = getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            com.mihoyo.platform.account.miyosummer.utils.ViewUtilsKt.disablePorteForceDark(decorView);
        }
        setStatusBar();
        setKeyBoard();
        setupViews();
        this.jsCloseCallback = new com.mihoyo.platform.account.sdk.webview.IWebJSCallback() { // from class: com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.onCreate.1
            @Override // com.mihoyo.platform.account.sdk.webview.IWebJSCallback
            public void onClose(boolean z) {
                com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.dismiss();
                if (z) {
                    com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.eventListener.onCloseButtonClick();
                }
            }
        };
        com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener iPorteWebEventListener = this.eventListener;
        android.content.Context context = getContext();
        kotlin.jvm.internal.K.o(context, "context");
        iPorteWebEventListener.onCreate(context, this.jsCloseCallback);
        com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient webViewClient = this.eventListener.getWebViewClient();
        webViewClient.registerSubscriber(new com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient.LoadUrlSubscriber() { // from class: com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.onCreate.2
            @Override // com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient.LoadUrlSubscriber
            public void finish(@D60.m android.webkit.WebView webView, @D60.m java.lang.String str) {
                android.widget.RelativeLayout relativeLayout;
                if (webView == null || webView.getProgress() != 100) {
                    return;
                }
                if (webView.canGoBack()) {
                    android.widget.ImageView imageView = com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.btnClose;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                } else {
                    android.widget.ImageView imageView2 = com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.btnClose;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                }
                if (com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.showLoading && (relativeLayout = com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.loadingView) != null) {
                    relativeLayout.setVisibility(8);
                }
                if (com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.isSuccess) {
                    android.webkit.WebView webView2 = com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.mWebView;
                    if (webView2 != null) {
                        webView2.setVisibility(0);
                    }
                    android.widget.RelativeLayout relativeLayout2 = com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.errCoverView;
                    if (relativeLayout2 == null) {
                        return;
                    }
                    relativeLayout2.setVisibility(8);
                }
            }

            @Override // com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient.LoadUrlSubscriber
            public void onError(@D60.m java.lang.String str) {
                if (str == null || str.length() == 0 || !JA.K.J2(str, "http", false, 2, (java.lang.Object) null)) {
                    return;
                }
                com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.isSuccess = false;
                android.widget.RelativeLayout relativeLayout = com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.errCoverView;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                android.webkit.WebView webView = com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.mWebView;
                if (webView == null) {
                    return;
                }
                webView.setVisibility(8);
            }

            @Override // com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient.LoadUrlSubscriber
            public void onStart() {
                android.widget.RelativeLayout relativeLayout;
                com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.isSuccess = true;
                if (com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.showLoading && (relativeLayout = com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.loadingView) != null) {
                    relativeLayout.setVisibility(0);
                }
                android.widget.RelativeLayout relativeLayout2 = com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.errCoverView;
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(8);
                }
                android.webkit.WebView webView = com.mihoyo.platform.account.miyosummer.dialog.PorteWebViewDialog.this.mWebView;
                if (webView == null) {
                    return;
                }
                webView.setVisibility(8);
            }

            @Override // com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient.LoadUrlSubscriber
            public void updateTitle(@D60.m java.lang.String str) {
            }
        });
        android.webkit.WebView webView = this.mWebView;
        if (webView != null) {
            com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.initWebView(webView);
        }
        android.webkit.WebView webView2 = this.mWebView;
        if (webView2 != null) {
            webView2.setWebViewClient(webViewClient);
        }
        android.webkit.WebView webView3 = this.mWebView;
        if (webView3 != null) {
            webView3.loadUrl(this.webUrl);
        }
        if (this.showLoading) {
            startLoadingAnimation();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.eventListener.onDestroy(this.jsCloseCallback);
        super.onDetachedFromWindow();
    }
}
