package Wt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class c {

    @D60.l
    public static final Wt.c a = new Wt.c();

    @D60.l
    public static final java.lang.String b = "https://mihoyo.com";

    @D60.l
    public final android.webkit.WebView a(@D60.m android.content.Context context) {
        kotlin.jvm.internal.K.m(context);
        return b(new android.webkit.WebView(context));
    }

    @android.annotation.SuppressLint({"SetJavaScriptEnabled"})
    public final <T extends android.webkit.WebView> T b(T t) {
        kotlin.jvm.internal.K.m(t);
        t.setOverScrollMode(2);
        android.webkit.WebSettings settings = t.getSettings();
        kotlin.jvm.internal.K.o(settings, "webView.settings");
        settings.setJavaScriptEnabled(true);
        settings.setBlockNetworkImage(false);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSaveFormData(true);
        settings.setSavePassword(true);
        android.webkit.CookieManager.getInstance().setAcceptCookie(true);
        settings.setSupportMultipleWindows(true);
        settings.setDatabaseEnabled(true);
        settings.setGeolocationEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setDomStorageEnabled(true);
        settings.setPluginState(android.webkit.WebSettings.PluginState.ON_DEMAND);
        settings.setCacheMode(-1);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setAllowFileAccessFromFileURLs(true);
        settings.setAllowUniversalAccessFromFileURLs(true);
        settings.setLayoutAlgorithm(android.webkit.WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setTextZoom(100);
        settings.setMixedContentMode(0);
        return t;
    }

    public final void c(@D60.m android.webkit.WebView webView) {
        if (webView != null) {
            webView.stopLoading();
            webView.removeAllViews();
            webView.clearCache(false);
            webView.destroy();
        }
    }
}
