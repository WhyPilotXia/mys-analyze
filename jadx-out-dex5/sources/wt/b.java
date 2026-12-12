package Wt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b extends android.webkit.WebViewClient {

    @D60.l
    public final android.app.Activity a;

    @D60.l
    public final android.webkit.WebView b;

    @D60.l
    public final Vt.i c;

    @D60.l
    public final Rt.d d;
    public boolean e;

    @D60.m
    public cy.c f;
    public final long g;

    public b(@D60.l android.app.Activity activity, @D60.l android.webkit.WebView webView, @D60.l Vt.i iVar, @D60.l Rt.d dVar) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(webView, "webView");
        kotlin.jvm.internal.K.p(iVar, "thirdPay");
        kotlin.jvm.internal.K.p(dVar, "payResultCallback");
        this.a = activity;
        this.b = webView;
        this.c = iVar;
        this.d = dVar;
        this.e = true;
        this.g = 8L;
        this.f = Wx.B.P6(8L, java.util.concurrent.TimeUnit.SECONDS).b4(Zx.a.c()).E5(new fy.g() { // from class: Wt.a
            public final void accept(java.lang.Object obj) {
                Wt.b.b(this.a, (java.lang.Long) obj);
            }
        });
    }

    public static final void b(Wt.b bVar, java.lang.Long l) {
        kotlin.jvm.internal.K.p(bVar, "this$0");
        bVar.c.h().f("wechat pay webview load url over limit");
        Rt.d.a.a(bVar.d, Tt.a.CUSTOM_DEFINED_TYPE.getValue(), "7903", "wechat pay webview load url over limit", null, 8, null);
        Wt.c.a.c(bVar.b);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(@D60.m android.webkit.WebView webView, int i, @D60.m java.lang.String str, @D60.m java.lang.String str2) {
        Rt.d.a.a(this.d, Tt.a.CUSTOM_DEFINED_TYPE.getValue(), "7902", "wx h5 pay webview load receiver error,errorCode:" + i + "|description:" + ((java.lang.Object) str) + "|failingUrl:" + ((java.lang.Object) str2), null, 8, null);
        cy.c cVar = this.f;
        if (cVar != null) {
            cVar.dispose();
        }
        Wt.c.a.c(webView);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(@D60.m android.webkit.WebView webView, @D60.m java.lang.String str) throws java.io.UnsupportedEncodingException {
        java.lang.String strDecode;
        java.lang.String message;
        if (!android.text.TextUtils.isEmpty(str)) {
            try {
                strDecode = java.net.URLDecoder.decode(str, "utf-8");
            } catch (java.io.UnsupportedEncodingException e) {
                this.c.h().c("WXPayWebClient URL decode exception", e);
                e.printStackTrace();
                strDecode = str;
            }
            this.c.h().d(kotlin.jvm.internal.K.C("WXPayWebClient decode URL is:", strDecode));
            if (strDecode != null && JA.K.J2(strDecode, "weixin://", false, 2, (java.lang.Object) null)) {
                try {
                    this.a.startActivity(new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(str)));
                    this.c.j();
                    cy.c cVar = this.f;
                    if (cVar != null) {
                        cVar.dispose();
                    }
                } catch (java.lang.Throwable th) {
                    if ((th instanceof java.lang.SecurityException) && (message = th.getMessage()) != null && JA.P.n3(message, "query intent activities", false, 2, (java.lang.Object) null)) {
                        Rt.d.a.a(this.d, Tt.a.CUSTOM_DEFINED_TYPE.getValue(), "7904", kotlin.jvm.internal.K.C("wx h5 pay start activity error maybe wx not install,message:", th.getMessage()), null, 8, null);
                    } else {
                        Rt.d.a.a(this.d, Tt.a.CUSTOM_DEFINED_TYPE.getValue(), "7901", kotlin.jvm.internal.K.C("wx h5 pay start activity error maybe wx not install,message:", th.getMessage()), null, 8, null);
                    }
                    cy.c cVar2 = this.f;
                    if (cVar2 != null) {
                        cVar2.dispose();
                    }
                }
                return true;
            }
            if (strDecode != null && JA.P.n3(strDecode, "wx.tenpay.com", false, 2, (java.lang.Object) null)) {
                java.lang.String str2 = android.os.Build.VERSION.RELEASE;
                if (!kotlin.jvm.internal.K.g("4.4.3", str2) && !kotlin.jvm.internal.K.g("4.4.4", str2)) {
                    this.c.h().a("WXPayWebClient setRefer https://mihoyo.com");
                    java.util.HashMap map = new java.util.HashMap();
                    map.put(P30.p.P, Wt.c.b);
                    if (webView != null) {
                        kotlin.jvm.internal.K.m(str);
                        webView.loadUrl(str, map);
                    }
                    return true;
                }
                if (this.e) {
                    if (webView != null) {
                        webView.loadDataWithBaseURL(Wt.c.b, "<script>window.location.href=\"" + ((java.lang.Object) str) + "\";</script>", "text/html", "utf-8", null);
                    }
                    this.e = false;
                }
                return false;
            }
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
