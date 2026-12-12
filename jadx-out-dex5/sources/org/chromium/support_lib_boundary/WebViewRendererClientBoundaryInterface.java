package org.chromium.support_lib_boundary;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface WebViewRendererClientBoundaryInterface extends org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface {
    void onRendererResponsive(android.webkit.WebView webView, java.lang.reflect.InvocationHandler invocationHandler);

    void onRendererUnresponsive(android.webkit.WebView webView, java.lang.reflect.InvocationHandler invocationHandler);
}
