package Jt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a {
    public android.webkit.WebView a;
    public android.app.Activity b;
    public Jt.c c;

    public a(android.webkit.WebView webView, android.app.Activity activity, Jt.c cVar) {
        this.a = webView;
        this.b = activity;
        this.c = cVar;
    }

    public final java.lang.String a(java.lang.String str) {
        try {
            return new org.json.JSONObject(str).optString(Mt.a.b);
        } catch (java.lang.Exception e) {
            Lt.e.e("bridge get getCallback exception msg:" + e.getMessage());
            return null;
        }
    }

    public final java.lang.String b(java.lang.String str) {
        try {
            return new org.json.JSONObject(str).optString("data");
        } catch (java.lang.Exception e) {
            Lt.e.e("bridge get data exception msg:" + e.getMessage());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ec  */
    @android.webkit.JavascriptInterface
    @android.annotation.SuppressLint({"JavascriptInterface"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void postMessage(java.lang.String str) {
        char c;
        try {
            Lt.e.a("CashierBridge postMessage,message content:" + str);
            Lt.e.a("disPatchMessage,message content:" + str);
            Pt.b.o(this.a);
            Pt.b.n(this.b);
            java.lang.String strOptString = new org.json.JSONObject(str).optString("type");
            java.lang.String strB = b(str);
            java.lang.String strA = a(str);
            Mt.b.a.h(strOptString, str);
            switch (strOptString.hashCode()) {
                case -1876096006:
                    if (!strOptString.equals(Lt.f.g)) {
                        c = 65535;
                        break;
                    } else {
                        c = 6;
                        break;
                    }
                case -1717111068:
                    if (strOptString.equals(Lt.f.e)) {
                        c = 2;
                        break;
                    }
                    break;
                case -1483526804:
                    if (strOptString.equals(Lt.f.f)) {
                        c = 3;
                        break;
                    }
                    break;
                case -1069439707:
                    if (strOptString.equals(Lt.f.n)) {
                        c = 11;
                        break;
                    }
                    break;
                case -1043950169:
                    if (strOptString.equals(Lt.f.p)) {
                        c = '\r';
                        break;
                    }
                    break;
                case -550302866:
                    if (strOptString.equals(Lt.f.b)) {
                        c = 1;
                        break;
                    }
                    break;
                case -491085309:
                    if (strOptString.equals(Lt.f.a)) {
                        c = 0;
                        break;
                    }
                    break;
                case 16880071:
                    if (strOptString.equals(Lt.f.j)) {
                        c = '\t';
                        break;
                    }
                    break;
                case 119099330:
                    if (strOptString.equals(Lt.f.d)) {
                        c = 5;
                        break;
                    }
                    break;
                case 157993100:
                    if (strOptString.equals(Lt.f.h)) {
                        c = 7;
                        break;
                    }
                    break;
                case 278370698:
                    if (strOptString.equals(Lt.f.i)) {
                        c = '\b';
                        break;
                    }
                    break;
                case 702296497:
                    if (strOptString.equals(Lt.f.m)) {
                        c = '\n';
                        break;
                    }
                    break;
                case 1954843597:
                    if (strOptString.equals(Lt.f.c)) {
                        c = 4;
                        break;
                    }
                    break;
                case 2005621681:
                    if (strOptString.equals(Lt.f.o)) {
                        c = '\f';
                        break;
                    }
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    Pt.b.q(strB, this.b, strA);
                    break;
                case 1:
                    Pt.b.r(str, this.b, strA);
                    break;
                case 2:
                    Lt.j.b().c(str, this.a, this.b);
                    break;
                case 3:
                    Lt.j.b().a(str, this.a, this.b);
                    break;
                case 4:
                    Ot.a.c().e(str, this.a, this.b);
                    break;
                case 5:
                    Ot.a.c().f(str, this.a, this.b);
                    break;
                case 6:
                    this.c.a();
                    break;
                case 7:
                    this.c.c(str);
                    break;
                case '\b':
                    this.c.b();
                    break;
                case '\t':
                    Pt.b.t(strB, this.b, strA);
                    break;
                case '\n':
                    Pt.b.g(strB, this.a, this.b, strA);
                    break;
                case 11:
                    Pt.b.p(strB);
                    break;
                case '\f':
                    Pt.b.m(strB);
                    break;
                case '\r':
                    Pt.b.i(strA);
                    break;
                default:
                    Lt.e.a("CashierBridge postMessage,cant support type" + strOptString);
                    break;
            }
        } catch (java.lang.Exception e) {
            Lt.e.b("CashierBridge postMessage,json error:" + e.getMessage());
        }
    }
}
