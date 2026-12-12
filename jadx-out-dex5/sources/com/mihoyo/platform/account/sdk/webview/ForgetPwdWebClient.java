package com.mihoyo.platform.account.sdk.webview;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class ForgetPwdWebClient extends com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient {
    public abstract void onSuccess(@D60.m java.lang.String str, @D60.m java.lang.String str2);

    @Override // com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(@D60.m android.webkit.WebView webView, @D60.m android.webkit.WebResourceRequest webResourceRequest) {
        java.lang.String strValueOf = java.lang.String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null);
        com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.d("shouldOverrideUrlLoading url :" + strValueOf);
        if (!android.text.TextUtils.isEmpty(strValueOf) && JA.K.J2(strValueOf, com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient.Companion.getURL_KEY(), false, 2, (java.lang.Object) null)) {
            android.net.Uri uri = android.net.Uri.parse(strValueOf);
            if (kotlin.jvm.internal.K.g(rs.C1539a.h, uri.getAuthority())) {
                onSuccess(uri.getQueryParameter(com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.COLUMN_USERNAME), uri.getQueryParameter("password"));
                return true;
            }
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient, android.webkit.WebViewClient
    @Ky.l(message = "Deprecated in Java")
    public boolean shouldOverrideUrlLoading(@D60.m android.webkit.WebView webView, @D60.m java.lang.String str) {
        com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.d("shouldOverrideUrlLoading url :" + str);
        if (str != null && str.length() != 0 && JA.K.J2(str, com.mihoyo.platform.account.sdk.webview.PorteBaseWebClient.Companion.getURL_KEY(), false, 2, (java.lang.Object) null)) {
            android.net.Uri uri = android.net.Uri.parse(str);
            if (kotlin.jvm.internal.K.g(rs.C1539a.h, uri.getAuthority())) {
                onSuccess(uri.getQueryParameter(com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.COLUMN_USERNAME), uri.getQueryParameter("password"));
                return true;
            }
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
