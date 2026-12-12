package qs;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class J0 implements yu.e {
    public static final int b = 8;

    @D60.m
    public final yu.e a;

    /* JADX WARN: Illegal instructions before constructor call */
    public J0() {
        yu.e eVar = null;
        this(eVar, 1, eVar);
    }

    public void onPageFinished(@D60.m java.lang.String str) {
        yu.e eVar = this.a;
        if (eVar != null) {
            eVar.onPageFinished(str);
        }
    }

    public void onPageStarted(@D60.m java.lang.String str) {
        yu.e eVar = this.a;
        if (eVar != null) {
            eVar.onPageStarted(str);
        }
    }

    public void onPermissionRequest(@D60.m android.webkit.PermissionRequest permissionRequest) {
    }

    public void onProgressChanged(int i) {
        yu.e eVar = this.a;
        if (eVar != null) {
            eVar.onProgressChanged(i);
        }
    }

    public void onReceivedError(@D60.m java.lang.String str) {
        yu.e eVar = this.a;
        if (eVar != null) {
            eVar.onReceivedError(str);
        }
    }

    public boolean onReceivedSslError(@D60.m android.webkit.WebView webView, @D60.m android.webkit.SslErrorHandler sslErrorHandler, @D60.m android.net.http.SslError sslError) {
        yu.e eVar = this.a;
        if (eVar != null) {
            return eVar.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
        return false;
    }

    public void onReceivedTitle(@D60.m java.lang.String str) {
        yu.e eVar = this.a;
        if (eVar != null) {
            eVar.onReceivedTitle(str);
        }
    }

    public boolean onRenderProcessGone(@D60.m android.webkit.WebView webView, @D60.m android.webkit.RenderProcessGoneDetail renderProcessGoneDetail) {
        yu.e eVar = this.a;
        if (eVar != null) {
            return eVar.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
        return false;
    }

    public void onScaleChanged(@D60.m android.webkit.WebView webView, float f, float f2) {
    }

    public boolean onShowFileChooser(@D60.m android.webkit.ValueCallback<android.net.Uri[]> valueCallback) {
        yu.e eVar = this.a;
        if (eVar != null) {
            return eVar.onShowFileChooser(valueCallback);
        }
        return false;
    }

    @D60.m
    public android.webkit.WebResourceResponse shouldInterceptRequest(@D60.m android.webkit.WebView webView, @D60.m android.webkit.WebResourceRequest webResourceRequest) {
        yu.e eVar = this.a;
        if (eVar != null) {
            return eVar.shouldInterceptRequest(webView, webResourceRequest);
        }
        return null;
    }

    public boolean shouldOverrideCallSuper() {
        return yu.e.a.a(this);
    }

    public boolean shouldOverrideUrlLoading(@D60.m java.lang.String str) {
        yu.e eVar = this.a;
        if (eVar != null) {
            return eVar.shouldOverrideUrlLoading(str);
        }
        return false;
    }

    public J0(@D60.m yu.e eVar) {
        this.a = eVar;
    }

    @D60.m
    public android.webkit.WebResourceResponse shouldInterceptRequest(@D60.m android.webkit.WebView webView, @D60.m java.lang.String str) {
        yu.e eVar = this.a;
        if (eVar != null) {
            return eVar.shouldInterceptRequest(webView, str);
        }
        return null;
    }

    public /* synthetic */ J0(yu.e eVar, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : eVar);
    }
}
