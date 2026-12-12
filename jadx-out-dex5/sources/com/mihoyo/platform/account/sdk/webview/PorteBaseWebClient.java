package com.mihoyo.platform.account.sdk.webview;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class PorteBaseWebClient extends android.webkit.WebViewClient {

    @D60.m
    private com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient.LoadUrlSubscriber subscriber;

    @D60.l
    public static final com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient.Companion Companion = new com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient.Companion(null);

    @D60.l
    private static final java.lang.String URL_KEY = "uniwebview://";

    @D60.l
    private static final java.lang.String SMS_KEY = "sms:";

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final java.lang.String getSMS_KEY() {
            return com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient.SMS_KEY;
        }

        @D60.l
        public final java.lang.String getURL_KEY() {
            return com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient.URL_KEY;
        }

        private Companion() {
        }
    }

    public interface LoadUrlSubscriber {
        void finish(@D60.m android.webkit.WebView webView, @D60.m java.lang.String str);

        void onError(@D60.m java.lang.String str);

        void onStart();

        void updateTitle(@D60.m java.lang.String str);
    }

    private final void sendSms(java.lang.String str, android.content.Context context) {
        try {
            android.content.Intent intent = new android.content.Intent("android.intent.action.SENDTO", android.net.Uri.parse(str));
            if (context != null) {
                context.startActivity(intent);
            }
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("porte", "send_sms", -1, str, Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, java.lang.String.valueOf(e.getMessage()))}));
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(@D60.m android.webkit.WebView webView, @D60.m java.lang.String str) {
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("webview", "page_finish", Ny.o0.M(new Ky.V[]{Ky.r0.a("url", str)}));
        com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient.LoadUrlSubscriber loadUrlSubscriber = this.subscriber;
        if (loadUrlSubscriber != null) {
            loadUrlSubscriber.finish(webView, str);
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(@D60.m android.webkit.WebView webView, @D60.m java.lang.String str, @D60.m android.graphics.Bitmap bitmap) {
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("webview", "page_start", Ny.o0.M(new Ky.V[]{Ky.r0.a("url", str)}));
        com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient.LoadUrlSubscriber loadUrlSubscriber = this.subscriber;
        if (loadUrlSubscriber != null) {
            loadUrlSubscriber.onStart();
        }
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(@D60.m android.webkit.WebView webView, @D60.m android.webkit.WebResourceRequest webResourceRequest, @D60.m android.webkit.WebResourceError webResourceError) {
        com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient.LoadUrlSubscriber loadUrlSubscriber = this.subscriber;
        if (loadUrlSubscriber != null) {
            loadUrlSubscriber.onError(java.lang.String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null));
            uri = Ky.N0.a;
        }
        if (uri == null) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }
    }

    public final void registerSubscriber(@D60.l com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient.LoadUrlSubscriber loadUrlSubscriber) {
        kotlin.jvm.internal.K.p(loadUrlSubscriber, "subscriber");
        this.subscriber = loadUrlSubscriber;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(@D60.m android.webkit.WebView webView, @D60.m android.webkit.WebResourceRequest webResourceRequest) {
        java.lang.String strValueOf = java.lang.String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null);
        if (!android.text.TextUtils.isEmpty(strValueOf)) {
            if (JA.K.J2(strValueOf, URL_KEY, false, 2, (java.lang.Object) null)) {
                android.net.Uri uri = android.net.Uri.parse(strValueOf);
                if (kotlin.jvm.internal.K.g("title", uri.getAuthority())) {
                    java.lang.String queryParameter = uri.getQueryParameter("title");
                    com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient.LoadUrlSubscriber loadUrlSubscriber = this.subscriber;
                    if (loadUrlSubscriber != null) {
                        loadUrlSubscriber.updateTitle(queryParameter);
                    }
                }
                return true;
            }
            if (JA.K.J2(strValueOf, SMS_KEY, false, 2, (java.lang.Object) null)) {
                sendSms(strValueOf, webView != null ? webView.getContext() : null);
                return true;
            }
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    @Ky.l(message = "Deprecated in Java")
    public void onReceivedError(@D60.m android.webkit.WebView webView, int i, @D60.m java.lang.String str, @D60.m java.lang.String str2) {
        Ky.N0 n0;
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("webview", "page_error", -1, str2 == null ? "" : str2, Ny.o0.M(new Ky.V[]{Ky.r0.a(Mt.a.e, java.lang.Integer.valueOf(i)), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, str)}));
        com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient.LoadUrlSubscriber loadUrlSubscriber = this.subscriber;
        if (loadUrlSubscriber != null) {
            loadUrlSubscriber.onError(str2);
            n0 = Ky.N0.a;
        } else {
            n0 = null;
        }
        if (n0 == null) {
            super.onReceivedError(webView, i, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    @Ky.l(message = "Deprecated in Java")
    public boolean shouldOverrideUrlLoading(@D60.m android.webkit.WebView webView, @D60.m java.lang.String str) {
        if (str != null && str.length() != 0) {
            if (JA.K.J2(str, URL_KEY, false, 2, (java.lang.Object) null)) {
                android.net.Uri uri = android.net.Uri.parse(str);
                if (kotlin.jvm.internal.K.g("title", uri.getAuthority())) {
                    java.lang.String queryParameter = uri.getQueryParameter("title");
                    com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient.LoadUrlSubscriber loadUrlSubscriber = this.subscriber;
                    if (loadUrlSubscriber != null) {
                        loadUrlSubscriber.updateTitle(queryParameter);
                    }
                }
                return true;
            }
            if (JA.K.J2(str, SMS_KEY, false, 2, (java.lang.Object) null)) {
                sendSms(str, webView != null ? webView.getContext() : null);
                return true;
            }
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
