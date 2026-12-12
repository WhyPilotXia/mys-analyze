package It;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {

    @android.annotation.SuppressLint({"StaticFieldLeak"})
    public static final It.c c = new It.c();
    public android.content.Context a = null;
    public It.b b = null;

    public static It.c d() {
        return c;
    }

    public void a(android.webkit.WebView webView, android.app.Activity activity) throws org.json.JSONException {
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject();
            jSONObject.put("type", Lt.f.p);
            jSONObject.put(Mt.a.b, Lt.f.k);
            Lt.f.d().a(jSONObject.toString(), webView, activity);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    public void b(java.lang.String str, android.webkit.WebView webView, android.app.Activity activity) {
        Lt.f.d().a(str, webView, activity);
    }

    public android.content.Context c() {
        return this.a;
    }

    public It.b e() {
        return this.b;
    }

    public void f(android.content.Context context, It.b bVar) throws java.lang.ClassNotFoundException {
        h(context, null, bVar);
    }

    public void g(android.content.Context context, java.util.List<android.util.Pair<java.lang.String, java.util.Map<java.lang.String, java.lang.String>>> list) throws java.lang.ClassNotFoundException {
        h(context, list, null);
    }

    public void h(android.content.Context context, java.util.List<android.util.Pair<java.lang.String, java.util.Map<java.lang.String, java.lang.String>>> list, It.b bVar) throws java.lang.ClassNotFoundException {
        this.b = bVar;
        this.a = context;
        if (list != null) {
            for (android.util.Pair<java.lang.String, java.util.Map<java.lang.String, java.lang.String>> pair : list) {
                if (pair != null) {
                    i((java.lang.String) pair.first, (java.util.Map) pair.second);
                }
            }
        }
    }

    public void i(java.lang.String str, java.util.Map<java.lang.String, java.lang.String> map) throws java.lang.ClassNotFoundException {
        Lt.g.b().d(str, map);
    }

    public void j(android.app.Activity activity, java.util.Map<java.lang.String, java.lang.String> map, Jt.e eVar) {
        Jt.b.a().b(activity, map, eVar);
    }
}
