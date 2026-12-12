package com.mihoyo.sdk.payplatform.cashier;

@android.annotation.SuppressLint({"ViewConstructor"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class ContentWebView extends android.widget.RelativeLayout {
    public android.webkit.WebView a;
    public android.widget.ImageView b;
    public android.widget.RelativeLayout c;
    public android.app.Activity d;
    public final java.lang.String e;

    public class a extends android.webkit.WebViewClient {
        public boolean a;

        public a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(android.webkit.WebView webView, java.lang.String str) {
            super.onPageFinished(webView, str);
            Lt.e.a("onPageFinished:" + str);
            com.mihoyo.sdk.payplatform.cashier.ContentWebView.this.b.clearAnimation();
            com.mihoyo.sdk.payplatform.cashier.ContentWebView contentWebView = com.mihoyo.sdk.payplatform.cashier.ContentWebView.this;
            contentWebView.removeView(contentWebView.c);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(android.webkit.WebView webView, java.lang.String str, android.graphics.Bitmap bitmap) {
            Lt.e.a("onPageStarted:" + str);
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(android.webkit.WebView webView, int i, java.lang.String str, java.lang.String str2) {
            super.onReceivedError(webView, i, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(android.webkit.WebView webView, android.webkit.SslErrorHandler sslErrorHandler, android.net.http.SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(android.webkit.WebView webView, java.lang.String str) {
            if (!android.text.TextUtils.isEmpty(str)) {
                Lt.e.a("shouldOverrideUrlLoading:" + str);
                if (!str.startsWith("http") && !str.startsWith("https")) {
                    return true;
                }
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    @android.annotation.SuppressLint({"ResourceAsColor", "AddJavascriptInterface"})
    public ContentWebView(android.app.Activity activity, Jt.c cVar, java.util.Map<java.lang.String, java.lang.String> map) throws java.io.UnsupportedEncodingException {
        super(activity);
        this.e = "mihoyo_pay_cashier_loading.png";
        this.d = activity;
        setLayoutParams(new android.view.ViewGroup.LayoutParams(-1, -1));
        android.graphics.drawable.ColorDrawable colorDrawable = new android.graphics.drawable.ColorDrawable(0);
        setBackground(colorDrawable);
        e(activity);
        this.a.setBackgroundColor(0);
        this.a.setBackground(colorDrawable);
        this.a.getBackground().setAlpha(0);
        this.a.setLayoutParams(new android.widget.RelativeLayout.LayoutParams(-1, -1));
        this.a.setWebViewClient(getWebViewClient());
        android.webkit.WebView webView = this.a;
        webView.addJavascriptInterface(new Jt.a(webView, activity, cVar), com.mihoyo.hyperion.web2.MiHoYoWebActivity.L0);
        addView(this.a);
        d();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(android.text.TextUtils.isEmpty(map.get("url")) ? "https://webstatic.mihoyo.com/payment/payment-shell/index.html" : map.get("url"));
        sb.append("?");
        sb.append("app_id");
        sb.append("=");
        sb.append(map.get("app_id"));
        sb.append(Y30.i.b);
        try {
            java.lang.String strEncode = java.net.URLEncoder.encode(map.get("order_info"), "UTF-8");
            sb.append("order");
            sb.append("=");
            sb.append(strEncode);
        } catch (java.io.UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        Lt.e.a("finalUrl:" + ((java.lang.Object) sb));
        this.a.loadUrl(sb.toString());
    }

    private android.webkit.WebViewClient getWebViewClient() {
        return new com.mihoyo.sdk.payplatform.cashier.ContentWebView.a();
    }

    public void c() throws org.json.JSONException {
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject();
            jSONObject.put("retcode", 0);
            jSONObject.put("message", "调用返回");
            Lt.e.a("callBackPress result content：" + jSONObject.toString());
            this.a.evaluateJavascript("MiHoYoBackPress(" + jSONObject + ")", null);
        } catch (java.lang.Exception e) {
            Lt.e.a("callback login result error：" + e.getMessage());
        }
    }

    public final void d() {
        android.graphics.drawable.Drawable drawableCreateFromResourceStream = null;
        try {
            drawableCreateFromResourceStream = android.graphics.drawable.Drawable.createFromResourceStream(getContext().getResources(), null, getContext().getAssets().open("mihoyo_pay_cashier_loading.png"), "mihoyo_pay_cashier_loading.png");
        } catch (java.lang.Exception e) {
            Lt.e.a("initLoadingImage error:" + e.getMessage());
        }
        if (drawableCreateFromResourceStream == null) {
            return;
        }
        android.util.DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        int iMin = (int) (java.lang.Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) * 0.16666667f);
        android.widget.RelativeLayout.LayoutParams layoutParams = new android.widget.RelativeLayout.LayoutParams(iMin, iMin);
        layoutParams.addRule(13);
        android.widget.RelativeLayout relativeLayout = new android.widget.RelativeLayout(getContext());
        this.c = relativeLayout;
        relativeLayout.setBackgroundColor(android.graphics.Color.parseColor("#FF000000"));
        this.c.setLayoutParams(layoutParams);
        android.widget.ImageView imageView = new android.widget.ImageView(getContext());
        this.b = imageView;
        imageView.setImageDrawable(drawableCreateFromResourceStream);
        android.widget.RelativeLayout.LayoutParams layoutParams2 = new android.widget.RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        this.b.setLayoutParams(layoutParams2);
        android.view.animation.RotateAnimation rotateAnimation = new android.view.animation.RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setDuration(1000L);
        rotateAnimation.setInterpolator(new android.view.animation.LinearInterpolator());
        this.b.setAnimation(rotateAnimation);
        this.c.addView(this.b);
        addView(this.c);
    }

    @android.annotation.SuppressLint({"SetJavaScriptEnabled"})
    public final void e(android.app.Activity activity) {
        android.webkit.WebView webView = new android.webkit.WebView(activity);
        this.a = webView;
        webView.setOverScrollMode(2);
        android.webkit.WebSettings settings = this.a.getSettings();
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
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setMixedContentMode(0);
    }
}
