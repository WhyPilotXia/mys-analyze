package Lt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j {
    public static final java.lang.String a = "2.0.0";
    public static final java.lang.String b = "1.0.1";
    public static Lt.j c = new Lt.j();

    public class a implements java.lang.Runnable {
        public final /* synthetic */ java.lang.String a;
        public final /* synthetic */ java.lang.Object b;
        public final /* synthetic */ android.webkit.WebView c;

        /* renamed from: Lt.j$a$a, reason: collision with other inner class name */
        public class C0050a implements android.webkit.ValueCallback<java.lang.String> {
            public C0050a() {
            }

            @Override // android.webkit.ValueCallback
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onReceiveValue(java.lang.String str) {
                Lt.e.b("onReceiveValue:" + str);
            }
        }

        public a(java.lang.String str, java.lang.Object obj, android.webkit.WebView webView) {
            this.a = str;
            this.b = obj;
            this.c = webView;
        }

        @Override // java.lang.Runnable
        public void run() throws org.json.JSONException {
            try {
                java.lang.String string = new org.json.JSONObject(this.a).getString(Mt.a.b);
                org.json.JSONObject jSONObject = new org.json.JSONObject();
                jSONObject.put("retcode", 0);
                jSONObject.put("message", "");
                jSONObject.put("data", this.b);
                Lt.e.a("callback webViewLoad result content：" + jSONObject.toString());
                this.c.evaluateJavascript(string + "(" + jSONObject.toString() + ")", new Lt.j.a.C0050a());
            } catch (java.lang.Exception e) {
                Lt.e.c("webViewLoad error:" + e.getMessage());
            }
        }
    }

    public static Lt.j b() {
        return c;
    }

    public void a(java.lang.String str, android.webkit.WebView webView, android.app.Activity activity) {
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject();
            org.json.JSONArray jSONArray = new org.json.JSONArray();
            if (Lt.g.b().e() && new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse("alipays://platformapi/startApp")).resolveActivity(activity.getPackageManager()) != null) {
                jSONArray.put(Lt.f.a);
            }
            if (Lt.g.b().f() && com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(activity, Lt.g.b().c(), true).isWXAppInstalled()) {
                jSONArray.put(Lt.f.b);
            }
            jSONObject.put("platform", jSONArray);
            d(str, webView, activity, jSONObject);
        } catch (java.lang.Throwable th) {
            Lt.e.a("getInstallOrNot error:" + th.getMessage());
        }
    }

    public void c(java.lang.String str, android.webkit.WebView webView, android.app.Activity activity) throws org.json.JSONException {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        try {
            jSONObject.put("version", a);
        } catch (java.lang.Exception e) {
            Lt.e.a("getSDKVersion error：" + e.getMessage());
        }
        d(str, webView, activity, jSONObject);
    }

    public final void d(java.lang.String str, android.webkit.WebView webView, android.app.Activity activity, java.lang.Object obj) {
        if (activity == null || webView == null || android.text.TextUtils.isEmpty(str)) {
            Lt.e.c("webViewLoad param null");
        } else {
            activity.runOnUiThread(new Lt.j.a(str, obj, webView));
        }
    }
}
