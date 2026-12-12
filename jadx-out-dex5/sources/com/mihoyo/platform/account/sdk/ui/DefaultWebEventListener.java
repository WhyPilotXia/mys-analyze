package com.mihoyo.platform.account.sdk.ui;

@kotlin.jvm.internal.r0({"SMAP\nDefaultWebEventListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultWebEventListener.kt\ncom/mihoyo/platform/account/sdk/ui/DefaultWebEventListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class DefaultWebEventListener implements com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener {
    private final boolean multiple;

    public DefaultWebEventListener() {
        this(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBackButtonClick$lambda$2(android.webkit.WebView webView, kotlin.jvm.functions.Function0 function0, java.lang.String str, java.lang.String str2) {
        kotlin.jvm.internal.K.p(webView, "$webView");
        kotlin.jvm.internal.K.p(function0, "$backInvoke");
        kotlin.jvm.internal.K.p(str, "$jsMethod");
        if (!kotlin.jvm.internal.K.g(str2, "true")) {
            if (webView.canGoBack()) {
                webView.goBack();
            } else {
                function0.invoke();
            }
        }
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils porteH5logUtils = com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE;
        Ky.V vA = Ky.r0.a("method", str);
        if (str2 == null) {
            str2 = "";
        }
        porteH5logUtils.report("webview", "evaluate_js", Ny.o0.M(new Ky.V[]{vA, Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, str2)}));
    }

    @Override // com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
    @D60.l
    public android.webkit.WebView getWebView(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        return com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.initWebView(new android.webkit.WebView(context));
    }

    @Override // com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
    @D60.l
    public com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient getWebViewClient() {
        return new com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient();
    }

    @Override // com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
    public void onBackButtonClick(@D60.l final android.webkit.WebView webView, @D60.l final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(webView, "webView");
        kotlin.jvm.internal.K.p(function0, "backInvoke");
        java.lang.String backConfirmMethod = com.mihoyo.platform.account.sdk.webview.js.PorteJsBridge.Companion.getBackConfirmMethod();
        if (backConfirmMethod == null || backConfirmMethod.length() == 0) {
            if (webView.canGoBack()) {
                webView.goBack();
                return;
            } else {
                function0.invoke();
                return;
            }
        }
        final java.lang.String str = backConfirmMethod + "()";
        webView.evaluateJavascript(str, new android.webkit.ValueCallback() { // from class: Ts.a
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(java.lang.Object obj) {
                com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener.onBackButtonClick$lambda$2(webView, function0, str, (java.lang.String) obj);
            }
        });
    }

    @Override // com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
    public void onCloseButtonClick() {
        if (!this.multiple) {
            com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.unRegisterJSBridge$passport_sdk_release();
        }
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.report$default(com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE, "webview", "web_close", null, 4, null);
    }

    @Override // com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
    public void onCreate(@D60.l android.content.Context context, @D60.m com.mihoyo.platform.account.sdk.webview.IWebJSCallback iWebJSCallback) {
        kotlin.jvm.internal.K.p(context, "context");
        if (!this.multiple) {
            com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.registerJSBridge$passport_sdk_release(context);
        }
        if (iWebJSCallback != null) {
            com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.registerJSCloseCallback$passport_sdk_release(iWebJSCallback);
        }
    }

    @Override // com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
    public void onDestroy(@D60.m com.mihoyo.platform.account.sdk.webview.IWebJSCallback iWebJSCallback) {
        if (iWebJSCallback != null) {
            com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.unRegisterJSCloseCallback$passport_sdk_release(iWebJSCallback);
        }
    }

    public DefaultWebEventListener(boolean z) {
        this.multiple = z;
    }

    public /* synthetic */ DefaultWebEventListener(boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
