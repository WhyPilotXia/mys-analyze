package qs;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class H0 implements yu.e {
    public static final int a = 0;

    public void onPageFinished(@D60.m java.lang.String str) {
    }

    public void onPageStarted(@D60.m java.lang.String str) {
    }

    public void onPermissionRequest(@D60.m android.webkit.PermissionRequest permissionRequest) {
    }

    public void onProgressChanged(int i) {
    }

    public void onReceivedError(@D60.m java.lang.String str) {
    }

    public boolean onReceivedSslError(@D60.m android.webkit.WebView webView, @D60.m android.webkit.SslErrorHandler sslErrorHandler, @D60.m android.net.http.SslError sslError) {
        return false;
    }

    public void onReceivedTitle(@D60.m java.lang.String str) {
    }

    public boolean onRenderProcessGone(@D60.m android.webkit.WebView webView, @D60.m android.webkit.RenderProcessGoneDetail renderProcessGoneDetail) {
        return false;
    }

    public void onScaleChanged(@D60.m android.webkit.WebView webView, float f, float f2) {
    }

    public boolean onShowFileChooser(@D60.m android.webkit.ValueCallback<android.net.Uri[]> valueCallback) {
        return true;
    }

    @D60.m
    public android.webkit.WebResourceResponse shouldInterceptRequest(@D60.m android.webkit.WebView webView, @D60.m android.webkit.WebResourceRequest webResourceRequest) {
        return null;
    }

    public boolean shouldOverrideCallSuper() {
        return yu.e.a.a(this);
    }

    public boolean shouldOverrideUrlLoading(@D60.m java.lang.String str) {
        return false;
    }

    @D60.m
    public android.webkit.WebResourceResponse shouldInterceptRequest(@D60.m android.webkit.WebView webView, @D60.m java.lang.String str) {
        return null;
    }
}
