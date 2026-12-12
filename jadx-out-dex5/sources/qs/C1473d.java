package qs;

@x0.v(parameters = 0)
/* renamed from: qs.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1473d implements yu.f {
    public static final int b = 8;

    @D60.m
    public final yu.f a;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1473d() {
        yu.f fVar = null;
        this(fVar, 1, fVar);
    }

    public final void a() {
        android.webkit.WebView webViewB = b();
        if (webViewB != null) {
            webViewB.clearHistory();
        }
    }

    public void addJavascriptInterface(@D60.l java.lang.Object obj, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(obj, "obj");
        kotlin.jvm.internal.K.p(str, "interfaceName");
        yu.f fVar = this.a;
        if (fVar != null) {
            fVar.addJavascriptInterface(obj, str);
        }
    }

    public final android.webkit.WebView b() {
        android.webkit.WebView webView = this.a;
        if (webView instanceof android.webkit.WebView) {
            return webView;
        }
        android.view.View host = webView != null ? webView.getHost() : null;
        if (host instanceof android.webkit.WebView) {
            return (android.webkit.WebView) host;
        }
        return null;
    }

    @D60.l
    public final java.lang.String c() {
        java.lang.String originalUrl;
        android.webkit.WebView webViewB = b();
        return (webViewB == null || (originalUrl = webViewB.getOriginalUrl()) == null) ? "" : originalUrl;
    }

    public boolean canGoBack() {
        yu.f fVar = this.a;
        if (fVar != null) {
            return fVar.canGoBack();
        }
        return false;
    }

    public boolean canGoForward() {
        yu.f fVar = this.a;
        if (fVar != null) {
            return fVar.canGoForward();
        }
        return false;
    }

    @D60.m
    public final android.webkit.WebView d() {
        return b();
    }

    public void destroy() {
        yu.f fVar = this.a;
        if (fVar != null) {
            fVar.destroy();
        }
    }

    public void evaluateJavascript(@D60.l java.lang.String str, @D60.l kotlin.jvm.functions.Function1<? super java.lang.String, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(str, "js");
        kotlin.jvm.internal.K.p(function1, Mt.a.b);
        yu.f fVar = this.a;
        if (fVar != null) {
            fVar.evaluateJavascript(str, function1);
        }
    }

    @D60.l
    public android.view.View getHost() {
        android.view.View host;
        yu.f fVar = this.a;
        if (fVar == null || (host = fVar.getHost()) == null) {
            throw new java.lang.RuntimeException("Web host not found");
        }
        return host;
    }

    public boolean getScreenshot(@D60.l yu.i iVar) {
        kotlin.jvm.internal.K.p(iVar, Mt.a.b);
        yu.f fVar = this.a;
        if (fVar != null) {
            return fVar.getScreenshot(iVar);
        }
        return false;
    }

    @D60.m
    public java.lang.String getUrl() {
        android.webkit.WebView webViewB = b();
        if (webViewB != null) {
            return webViewB.getUrl();
        }
        return null;
    }

    public void goBack() {
        yu.f fVar = this.a;
        if (fVar != null) {
            fVar.goBack();
        }
    }

    public void goForward() {
        yu.f fVar = this.a;
        if (fVar != null) {
            fVar.goForward();
        }
    }

    public boolean isX5Web() {
        yu.f fVar = this.a;
        if (fVar != null) {
            return fVar.isX5Web();
        }
        return false;
    }

    public void loadUrl(@D60.l java.lang.String str, @D60.l java.util.Map<java.lang.String, java.lang.String> map) {
        kotlin.jvm.internal.K.p(str, "url");
        kotlin.jvm.internal.K.p(map, "headers");
        yu.f fVar = this.a;
        if (fVar != null) {
            fVar.loadUrl(str, map);
        }
    }

    public void reload() {
        yu.f fVar = this.a;
        if (fVar != null) {
            fVar.reload();
        }
    }

    public void setWebClientListener(@D60.l yu.e eVar) {
        kotlin.jvm.internal.K.p(eVar, "listener");
        qs.J0 j0 = new qs.J0(eVar);
        yu.f fVar = this.a;
        if (fVar != null) {
            fVar.setWebClientListener(j0);
        }
    }

    public C1473d(@D60.m yu.f fVar) {
        this.a = fVar;
    }

    public void loadUrl(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "url");
        java.util.Map mapI = mf.t.a.i();
        if (mapI != null) {
            yu.f fVar = this.a;
            if (fVar != null) {
                fVar.loadUrl(str, mapI);
                return;
            }
            return;
        }
        yu.f fVar2 = this.a;
        if (fVar2 != null) {
            fVar2.loadUrl(str);
        }
    }

    public /* synthetic */ C1473d(yu.f fVar, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : fVar);
    }
}
