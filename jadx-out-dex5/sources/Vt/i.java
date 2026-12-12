package Vt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class i extends Vt.a {

    @D60.m
    public java.lang.ref.WeakReference<android.webkit.WebView> d;

    public i() {
        super(Ut.a.WECHAT_H5_PAY);
    }

    public static final void m(Vt.i iVar, android.app.Activity activity, Rt.d dVar, java.lang.String str) {
        kotlin.jvm.internal.K.p(iVar, "this$0");
        kotlin.jvm.internal.K.p(activity, "$activity");
        kotlin.jvm.internal.K.p(dVar, "$payResultCallback");
        kotlin.jvm.internal.K.p(str, "$payInfo");
        Wt.c cVar = Wt.c.a;
        java.lang.ref.WeakReference<android.webkit.WebView> weakReference = iVar.d;
        cVar.c(weakReference == null ? null : weakReference.get());
        android.webkit.WebView webViewA = cVar.a(activity);
        iVar.d = new java.lang.ref.WeakReference<>(webViewA);
        webViewA.setWebViewClient(new Wt.b(activity, webViewA, iVar, dVar));
        java.util.HashMap map = new java.util.HashMap();
        map.put(P30.p.P, Wt.c.b);
        iVar.i();
        webViewA.loadUrl(str, map);
    }

    @Override // Vt.a
    public void e(int i, @D60.l final android.app.Activity activity, @D60.l final java.lang.String str, @D60.l final Rt.d dVar) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "payInfo");
        kotlin.jvm.internal.K.p(dVar, "payResultCallback");
        h().d(kotlin.jvm.internal.K.C("startWeChatPayWithWeb ", str));
        if (str.length() == 0) {
            Rt.d.a.a(dVar, Tt.a.CUSTOM_DEFINED_TYPE.getValue(), "7800", "wx h5 pay failed webLoadUrl empty", null, 8, null);
        } else {
            activity.runOnUiThread(new java.lang.Runnable() { // from class: Vt.h
                @Override // java.lang.Runnable
                public final void run() {
                    Vt.i.m(this.a, activity, dVar, str);
                }
            });
        }
    }
}
