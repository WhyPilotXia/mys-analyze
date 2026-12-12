package ys;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class j {

    @D60.l
    public static final ys.j.a c = new ys.j.a(null);
    public static final int d = 8;

    @D60.l
    public static final java.lang.String e = "webview_tti";

    @D60.l
    public final java.lang.String a = "WebMonitor";

    @D60.l
    public final java.util.HashSet<java.lang.String> b = new java.util.HashSet<>();

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @D60.l
    public final java.lang.String a() {
        return this.a;
    }

    public final double b(@D60.l org.json.JSONObject jSONObject, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(jSONObject, "jsonObject");
        kotlin.jvm.internal.K.p(str, "key");
        try {
            java.lang.Object objOpt = jSONObject.opt(str);
            return Re.P.U0(objOpt != null ? objOpt.toString() : null);
        } catch (java.lang.Exception unused) {
            return 0.0d;
        }
    }

    public final android.net.Uri c(java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return null;
        }
        return android.net.Uri.parse(str);
    }

    public final void d(@D60.l java.lang.String str, @D60.m java.lang.String str2) {
        ys.j jVar;
        ys.j jVar2 = this;
        java.lang.String str3 = str2;
        kotlin.jvm.internal.K.p(str, "timing");
        try {
            android.net.Uri uriC = jVar2.c(str3);
            if (uriC == null) {
                return;
            }
            if (kotlin.jvm.internal.K.g("file", uriC.getScheme())) {
                com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
                java.lang.String str4 = jVar2.a;
                if (str3 == null) {
                    str3 = "empty";
                }
                logUtils.d(str4, "url:" + str3 + ", scheme file");
                return;
            }
            java.lang.String string = uriC.buildUpon().clearQuery().fragment(null).build().toString();
            kotlin.jvm.internal.K.o(string, "toString(...)");
            if (str3 != null && str2.length() != 0 && string.length() != 0) {
                if (jVar2.b.contains(string)) {
                    com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(jVar2.a, "url:" + string + " has reported");
                    return;
                }
                org.json.JSONObject jSONObject = new org.json.JSONObject(str);
                double dB = jVar2.b(jSONObject, "domComplete");
                double dB2 = jVar2.b(jSONObject, "responseStart");
                double dB3 = jVar2.b(jSONObject, "requestStart");
                double dB4 = jVar2.b(jSONObject, "responseEnd");
                double dB5 = jVar2.b(jSONObject, "navigationStart");
                double dB6 = jVar2.b(jSONObject, "domainLookupStart");
                double dB7 = jVar2.b(jSONObject, "domainLookupEnd");
                double dB8 = jVar2.b(jSONObject, "connectEnd");
                double dB9 = jVar2.b(jSONObject, "connectStart");
                double dB10 = jVar2.b(jSONObject, "loadEventEnd");
                double dB11 = jVar2.b(jSONObject, "loadEventStart");
                double dB12 = jVar2.b(jSONObject, "domLoading");
                double dB13 = jVar2.b(jSONObject, "redirectEnd") - jVar2.b(jSONObject, "redirectStart");
                double d2 = dB7 - dB6;
                double d3 = dB8 - dB9;
                double d4 = dB2 - dB3;
                double d5 = dB4 - dB2;
                double d6 = dB - dB12;
                double d7 = dB10 - dB11;
                double d8 = dB10 - dB5;
                com.mihoyo.commlib.utils.LogUtils logUtils2 = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                try {
                    sb.append("totalCost: ");
                    sb.append(d8);
                    logUtils2.d(sb.toString());
                    if (dB10 > 0.0d) {
                        aq.a.e(e, Ny.o0.M(new Ky.V[]{Ky.r0.a("url", string), Ky.r0.a("hitCache", "false")}), Ny.o0.M(new Ky.V[]{Ky.r0.a("redirect", java.lang.Double.valueOf(dB13)), Ky.r0.a("dns", java.lang.Double.valueOf(d2)), Ky.r0.a("tcp", java.lang.Double.valueOf(d3)), Ky.r0.a("request", java.lang.Double.valueOf(d4)), Ky.r0.a("response", java.lang.Double.valueOf(d5)), Ky.r0.a("dom", java.lang.Double.valueOf(d6)), Ky.r0.a("dns", java.lang.Double.valueOf(d2)), Ky.r0.a("tcp", java.lang.Double.valueOf(d3)), Ky.r0.a("loadEvent", java.lang.Double.valueOf(d7)), Ky.r0.a("totalCost", java.lang.Double.valueOf(d8))}));
                        jVar = this;
                        jVar.b.add(string);
                    } else {
                        jVar = this;
                        logUtils2.d(jVar.a, "loadEventEnd为0");
                    }
                    logUtils2.d(jVar.a, b60.C0535b.h);
                    logUtils2.d(jVar.a, b60.C0535b.h);
                    return;
                } catch (java.lang.Throwable th) {
                    th = th;
                    jVar2 = this;
                    com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(jVar2.a, "trackStartTime error: " + th);
                    return;
                }
            }
            com.mihoyo.commlib.utils.LogUtils logUtils3 = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
            java.lang.String str5 = jVar2.a;
            if (str3 == null) {
                str3 = "empty";
            }
            logUtils3.i(str5, "url:" + str3 + ", baseUrl:" + string);
        } catch (java.lang.Throwable th2) {
            th = th2;
        }
    }
}
