package As;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a implements android.view.View.OnLongClickListener {

    @D60.l
    public static final As.a.C0000a b = new As.a.C0000a(null);
    public static final int c = 0;

    @D60.l
    public static final java.lang.String d = "long_click_is_save";

    @D60.l
    public static final java.lang.String e = "mhy_long_click_is_save";

    @D60.l
    public final kotlin.jvm.functions.Function1<java.lang.String, java.lang.Boolean> a;

    /* renamed from: As.a$a, reason: collision with other inner class name */
    public static final class C0000a {
        public /* synthetic */ C0000a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0000a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(@D60.l kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.Boolean> function1) {
        kotlin.jvm.internal.K.p(function1, "saveImageCallback");
        this.a = function1;
    }

    public final java.lang.String a(android.webkit.WebView webView) {
        android.webkit.WebView.HitTestResult hitTestResult = webView.getHitTestResult();
        kotlin.jvm.internal.K.o(hitTestResult, "getHitTestResult(...)");
        if (hitTestResult.getType() == 5 || hitTestResult.getType() == 8) {
            return hitTestResult.getExtra();
        }
        return null;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(@D60.m android.view.View view) {
        java.lang.String strA;
        if (view == null) {
            return false;
        }
        android.webkit.WebView webView = view instanceof android.webkit.WebView ? (android.webkit.WebView) view : null;
        if (webView == null || (strA = a(webView)) == null || !kotlin.jvm.internal.K.g(As.q.a.w(strA, e, d), "true")) {
            return false;
        }
        return ((java.lang.Boolean) this.a.invoke(strA)).booleanValue();
    }
}
