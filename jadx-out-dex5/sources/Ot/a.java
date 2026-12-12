package Ot;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a {
    public static Ot.a d = new Ot.a();
    public java.lang.ref.WeakReference<android.webkit.WebView> a;
    public java.lang.ref.WeakReference<android.app.Activity> b;
    public java.lang.String c;

    /* renamed from: Ot.a$a, reason: collision with other inner class name */
    public class RunnableC0056a implements java.lang.Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ java.lang.String b;
        public final /* synthetic */ org.json.JSONObject c;

        public RunnableC0056a(int i, java.lang.String str, org.json.JSONObject jSONObject) {
            this.a = i;
            this.b = str;
            this.c = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() throws org.json.JSONException {
            try {
                org.json.JSONObject jSONObject = new org.json.JSONObject();
                jSONObject.put("retcode", this.a);
                jSONObject.put("message", this.b);
                org.json.JSONObject jSONObject2 = this.c;
                if (jSONObject2 != null) {
                    jSONObject.put("data", jSONObject2);
                }
                Lt.e.a("callback login result content：" + jSONObject.toString());
                java.lang.String string = new org.json.JSONObject(Ot.a.this.c).getString(Mt.a.b);
                ((android.webkit.WebView) Ot.a.this.a.get()).evaluateJavascript(string + "(" + jSONObject + ")", null);
            } catch (java.lang.Exception e) {
                Lt.e.a("callback login result error：" + e.getMessage());
            }
        }
    }

    public static Ot.a c() {
        return d;
    }

    public void d(int i, java.lang.String str, org.json.JSONObject jSONObject) {
        if (android.text.TextUtils.isEmpty(this.c)) {
            Lt.e.c("callback login result scriptParam null");
            return;
        }
        java.lang.ref.WeakReference<android.webkit.WebView> weakReference = this.a;
        if (weakReference == null || weakReference.get() == null) {
            Lt.e.c("callback login result webView null");
            return;
        }
        java.lang.ref.WeakReference<android.app.Activity> weakReference2 = this.b;
        if (weakReference2 == null || weakReference2.get() == null) {
            Lt.e.c("callback login result activity null");
        } else {
            this.b.get().runOnUiThread(new Ot.a.RunnableC0056a(i, str, jSONObject));
        }
    }

    public void e(java.lang.String str, android.webkit.WebView webView, android.app.Activity activity) {
        this.c = str;
        this.a = new java.lang.ref.WeakReference<>(webView);
        this.b = new java.lang.ref.WeakReference<>(activity);
        if (Lt.g.b().e()) {
            new Kt.a().a(str, activity);
        } else {
            c().d(-1, "alipay not  dependencies", null);
        }
    }

    public void f(java.lang.String str, android.webkit.WebView webView, android.app.Activity activity) {
        this.c = str;
        this.a = new java.lang.ref.WeakReference<>(webView);
        this.b = new java.lang.ref.WeakReference<>(activity);
        if (Lt.g.b().f()) {
            new Kt.d().a(str, activity);
        } else {
            c().d(-1, "wx not  dependencies", null);
        }
    }
}
