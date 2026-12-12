package Jt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d {
    public android.webkit.WebView a;
    public android.app.Activity b;

    public d(android.webkit.WebView webView, android.app.Activity activity) {
        this.a = webView;
        this.b = activity;
    }

    @android.webkit.JavascriptInterface
    @android.annotation.SuppressLint({"JavascriptInterface"})
    public void postMessage(java.lang.String str) {
        Lt.f.d().a(str, this.a, this.b);
    }
}
