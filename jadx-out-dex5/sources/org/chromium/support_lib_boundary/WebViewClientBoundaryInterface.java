package org.chromium.support_lib_boundary;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface WebViewClientBoundaryInterface extends org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface {
    void onPageCommitVisible(android.webkit.WebView webView, java.lang.String str);

    void onReceivedError(android.webkit.WebView webView, android.webkit.WebResourceRequest webResourceRequest, java.lang.reflect.InvocationHandler invocationHandler);

    void onReceivedHttpError(android.webkit.WebView webView, android.webkit.WebResourceRequest webResourceRequest, android.webkit.WebResourceResponse webResourceResponse);

    void onSafeBrowsingHit(android.webkit.WebView webView, android.webkit.WebResourceRequest webResourceRequest, int i, java.lang.reflect.InvocationHandler invocationHandler);

    boolean shouldOverrideUrlLoading(android.webkit.WebView webView, android.webkit.WebResourceRequest webResourceRequest);
}
