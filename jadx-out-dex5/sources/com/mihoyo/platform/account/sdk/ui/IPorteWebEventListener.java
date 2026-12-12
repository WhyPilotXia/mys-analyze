package com.mihoyo.platform.account.sdk.ui;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface IPorteWebEventListener {
    @D60.l
    android.webkit.WebView getWebView(@D60.l android.content.Context context);

    @D60.l
    com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient getWebViewClient();

    void onBackButtonClick(@D60.l android.webkit.WebView webView, @D60.l kotlin.jvm.functions.Function0<Ky.N0> function0);

    void onCloseButtonClick();

    void onCreate(@D60.l android.content.Context context, @D60.m com.mihoyo.platform.account.sdk.webview.IWebJSCallback iWebJSCallback);

    void onDestroy(@D60.m com.mihoyo.platform.account.sdk.webview.IWebJSCallback iWebJSCallback);
}
