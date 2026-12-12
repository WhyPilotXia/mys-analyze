package Lt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f {
    public static final java.lang.String a = "MiHoYoAlipay";
    public static final java.lang.String b = "MiHoYoWXpay";
    public static final java.lang.String c = "MiHoYoAliAuth";
    public static final java.lang.String d = "MiHoYoWXAuth";
    public static final java.lang.String e = "MiHoYoGetNativePayVersion";
    public static final java.lang.String f = "MiHoYoGetNativePayPlatforms";
    public static final java.lang.String g = "MiHoYoCloseWebView";
    public static final java.lang.String h = "MiHoYoPayResult";
    public static final java.lang.String i = "MiHoYoInterceptBackEvent";
    public static final java.lang.String j = "MiHoYoSdkPay";
    public static final java.lang.String k = "MiHoYoNativeResume";
    public static final java.lang.String l = "MiHoYoNativePause";
    public static final java.lang.String m = "MiHoYoGetStorageItem";
    public static final java.lang.String n = "MiHoYoSetStorageItem";
    public static final java.lang.String o = "MiHoYoRemoveStorageItem";
    public static final java.lang.String p = "life_callback_change";
    public static Lt.f q = new Lt.f();

    public static Lt.f d() {
        return q;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(java.lang.String str, android.webkit.WebView webView, android.app.Activity activity) {
        char c2;
        try {
            Lt.e.a("disPatchMessage,message content:" + str);
            Pt.b.o(webView);
            Pt.b.n(activity);
            java.lang.String strOptString = new org.json.JSONObject(str).optString("type");
            java.lang.String strC = c(str);
            java.lang.String strB = b(str);
            Mt.b.a.h(strOptString, str);
            switch (strOptString.hashCode()) {
                case -1717111068:
                    if (!strOptString.equals(e)) {
                        c2 = 65535;
                        break;
                    } else {
                        c2 = 2;
                        break;
                    }
                case -1483526804:
                    if (strOptString.equals(f)) {
                        c2 = 3;
                        break;
                    }
                    break;
                case -1069439707:
                    if (strOptString.equals(n)) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case -1043950169:
                    if (strOptString.equals(p)) {
                        c2 = '\n';
                        break;
                    }
                    break;
                case -550302866:
                    if (strOptString.equals(b)) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -491085309:
                    if (strOptString.equals(a)) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 16880071:
                    if (strOptString.equals(j)) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 119099330:
                    if (strOptString.equals(d)) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 702296497:
                    if (strOptString.equals(m)) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 1954843597:
                    if (strOptString.equals(c)) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 2005621681:
                    if (strOptString.equals(o)) {
                        c2 = '\t';
                        break;
                    }
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    try {
                        Pt.b.q(new org.json.JSONObject(strC).optString("orderStr"), activity, strB);
                        return;
                    } catch (java.lang.Exception e2) {
                        e2.printStackTrace();
                        return;
                    }
                case 1:
                    Pt.b.r(strC, activity, strB);
                    return;
                case 2:
                    Lt.j.b().c(str, webView, activity);
                    return;
                case 3:
                    Lt.j.b().a(str, webView, activity);
                    return;
                case 4:
                    Ot.a.c().e(str, webView, activity);
                    return;
                case 5:
                    Ot.a.c().f(str, webView, activity);
                    return;
                case 6:
                    Pt.b.t(strC, activity, strB);
                    return;
                case 7:
                    Pt.b.g(strC, webView, activity, strB);
                    return;
                case '\b':
                    Pt.b.p(strC);
                    return;
                case '\t':
                    Pt.b.m(strC);
                    return;
                case '\n':
                    Pt.b.i(strB);
                    return;
                default:
                    Lt.e.a("disPatchMessage,cant support type" + strOptString);
                    return;
            }
        } catch (java.lang.Exception e3) {
            Lt.e.b("disPatchMessage,json error:" + e3.getMessage());
        }
        Lt.e.b("disPatchMessage,json error:" + e3.getMessage());
    }

    public final java.lang.String b(java.lang.String str) {
        try {
            return new org.json.JSONObject(str).optString(Mt.a.b);
        } catch (java.lang.Exception e2) {
            Lt.e.e("bridge get getCallback exception msg:" + e2.getMessage());
            return null;
        }
    }

    public final java.lang.String c(java.lang.String str) {
        try {
            return new org.json.JSONObject(str).optString("data");
        } catch (java.lang.Exception e2) {
            Lt.e.e("bridge get data exception msg:" + e2.getMessage());
            return null;
        }
    }
}
