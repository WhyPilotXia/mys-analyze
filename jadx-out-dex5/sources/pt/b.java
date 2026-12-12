package Pt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {

    @D60.m
    public static java.lang.ref.WeakReference<android.webkit.WebView> b;

    @D60.m
    public static java.lang.ref.WeakReference<android.app.Activity> c;

    @D60.m
    public static Rt.b d;

    @D60.l
    public static final Pt.b a = new Pt.b();

    @D60.l
    public static final java.util.concurrent.atomic.AtomicBoolean e = new java.util.concurrent.atomic.AtomicBoolean(false);

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Nt.b.values().length];
            iArr[Nt.b.ALI_ALIPAY.ordinal()] = 1;
            iArr[Nt.b.ALI_PCREDIT.ordinal()] = 2;
            iArr[Nt.b.WECHAT_WECHAT.ordinal()] = 3;
            a = iArr;
        }
    }

    /* renamed from: Pt.b$b, reason: collision with other inner class name */
    public static final class C0057b implements Rt.d {
        public final /* synthetic */ java.lang.String a;

        public C0057b(java.lang.String str) {
            this.a = str;
        }

        @Override // Rt.d
        public void a(@D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4) throws org.json.JSONException {
            kotlin.jvm.internal.K.p(str, "type");
            Pt.b bVar = Pt.b.a;
            java.lang.String str5 = str2 == null ? "" : str2;
            java.lang.String str6 = str3 == null ? "" : str3;
            Lt.a.C0049a c0049a = Lt.a.Companion;
            if (str2 == null) {
                str2 = "";
            }
            java.lang.String strC = bVar.c(str, str5, str6, c0049a.a(str2));
            bVar.j(-1, str3, null, this.a, strC);
            Mt.b.a.e(Mt.d.b, strC);
        }

        @Override // Rt.d
        public void onCancel(@D60.m java.lang.String str, @D60.m java.lang.String str2) {
            Pt.b.a.j(-2, str, null, this.a, str2);
            Mt.b.a.d(Mt.d.b, str);
        }

        @Override // Rt.d
        public void onSuccess(@D60.m java.lang.String str, @D60.m java.lang.String str2) {
            Pt.b.a.j(0, str, null, this.a, str2);
            Mt.b.a.g(Mt.d.b, str);
        }
    }

    public static final class c implements Rt.d {
        public final /* synthetic */ java.lang.String a;

        public c(java.lang.String str) {
            this.a = str;
        }

        @Override // Rt.d
        public void a(@D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4) throws org.json.JSONException {
            kotlin.jvm.internal.K.p(str, "type");
            Pt.b bVar = Pt.b.a;
            java.lang.String str5 = str2 == null ? "" : str2;
            java.lang.String str6 = str3 == null ? "" : str3;
            Lt.l.a aVar = Lt.l.Companion;
            if (str2 == null) {
                str2 = "";
            }
            java.lang.String strC = bVar.c(str, str5, str6, aVar.a(str2));
            bVar.j(-1, str3, null, this.a, strC);
            Mt.b.a.e(Mt.d.d, strC);
        }

        @Override // Rt.d
        public void onCancel(@D60.m java.lang.String str, @D60.m java.lang.String str2) {
            Pt.b.a.j(-2, str, null, this.a, str2);
            Mt.b.a.d(Mt.d.d, str);
        }

        @Override // Rt.d
        public void onSuccess(@D60.m java.lang.String str, @D60.m java.lang.String str2) {
            Pt.b.a.j(0, str, null, this.a, str2);
            Mt.b.a.g(Mt.d.d, str);
        }
    }

    public static final class d implements Rt.d {
        public final /* synthetic */ java.lang.String a;

        public d(java.lang.String str) {
            this.a = str;
        }

        @Override // Rt.d
        public void a(@D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4) throws org.json.JSONException {
            kotlin.jvm.internal.K.p(str, "type");
            Pt.b bVar = Pt.b.a;
            java.lang.String str5 = str2 == null ? "" : str2;
            java.lang.String str6 = str3 == null ? "" : str3;
            Lt.k.a aVar = Lt.k.Companion;
            if (str2 == null) {
                str2 = "";
            }
            java.lang.String strC = bVar.c(str, str5, str6, aVar.a(str2));
            bVar.j(-1, str3, null, this.a, strC);
            Mt.b.a.e(Mt.d.c, strC);
        }

        @Override // Rt.d
        public void onCancel(@D60.m java.lang.String str, @D60.m java.lang.String str2) {
        }

        @Override // Rt.d
        public void onSuccess(@D60.m java.lang.String str, @D60.m java.lang.String str2) {
        }
    }

    public static /* synthetic */ java.lang.String d(Pt.b bVar, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i, java.lang.Object obj) {
        if ((i & 8) != 0) {
            str4 = "";
        }
        return bVar.c(str, str2, str3, str4);
    }

    @kz.n
    public static final Rt.b e() throws org.json.JSONException {
        if (d == null && e.compareAndSet(false, true) && It.c.d().c() != null) {
            Qt.c.a aVar = Qt.c.e;
            android.content.Context contextC = It.c.d().c();
            kotlin.jvm.internal.K.o(contextC, "getInstance().context");
            Qt.c cVarA = aVar.a(contextC);
            cVarA.c(new Lt.i());
            if (Lt.g.b().e()) {
                cVarA.a(new com.mihoyo.sdk.thirdpay.bean.PayChannelBean(Ut.a.ALI_APP_PAY, null), false);
            }
            java.lang.String strC = Lt.g.b().c();
            if (Lt.g.b().f() && !android.text.TextUtils.isEmpty(strC)) {
                try {
                    org.json.JSONObject jSONObject = new org.json.JSONObject();
                    jSONObject.put("appId", strC);
                    cVarA.a(new com.mihoyo.sdk.thirdpay.bean.PayChannelBean(Ut.a.WECHAT_APP_PAY, jSONObject.toString()), false);
                } catch (java.lang.Exception e2) {
                    e2.printStackTrace();
                }
            }
            cVarA.a(new com.mihoyo.sdk.thirdpay.bean.PayChannelBean(Ut.a.WECHAT_H5_PAY, null), false);
            d = cVarA.d();
        }
        return d;
    }

    @kz.n
    public static final void g(@D60.m java.lang.String str, @D60.m android.webkit.WebView webView, @D60.m android.app.Activity activity, @D60.m java.lang.String str2) {
        b = new java.lang.ref.WeakReference<>(webView);
        c = new java.lang.ref.WeakReference<>(activity);
        a.j(0, "get storage item success", null, str2, Lt.d.a.a(str));
    }

    @kz.n
    public static final void i(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, Mt.a.b);
        a.j(0, null, null, str, null);
    }

    public static /* synthetic */ void k(Pt.b bVar, int i, java.lang.String str, org.json.JSONObject jSONObject, java.lang.String str2, java.lang.String str3, int i2, java.lang.Object obj) {
        if ((i2 & 16) != 0) {
            str3 = null;
        }
        bVar.j(i, str, jSONObject, str2, str3);
    }

    public static final void l(int i, java.lang.String str, java.lang.String str2, org.json.JSONObject jSONObject, java.lang.String str3, java.lang.ref.WeakReference weakReference) throws org.json.JSONException {
        try {
            org.json.JSONObject jSONObject2 = new org.json.JSONObject();
            jSONObject2.put("retcode", i);
            if (str != null) {
                jSONObject2.put("message", str);
            }
            if (str2 != null) {
                jSONObject2.put("data", str2);
            }
            if (jSONObject != null) {
                jSONObject2.put("data", jSONObject);
            }
            Lt.e.a(kotlin.jvm.internal.K.C("callback pay result content：", jSONObject2));
            java.lang.String str4 = "if (typeof " + ((java.lang.Object) str3) + " !== 'undefined' && " + ((java.lang.Object) str3) + " !== null) { " + ((java.lang.Object) str3) + '(' + jSONObject2 + "); } else { console.warn('Callback function " + ((java.lang.Object) str3) + " is not defined or null.'); }";
            android.webkit.WebView webView = (android.webkit.WebView) weakReference.get();
            if (webView == null) {
                return;
            }
            webView.evaluateJavascript(str4, null);
        } catch (java.lang.Exception e2) {
            Lt.e.a(kotlin.jvm.internal.K.C("callback pay result error：", e2.getMessage()));
        }
    }

    @kz.n
    public static final void m(@D60.m java.lang.String str) {
        Lt.d.a.b(str);
    }

    @kz.n
    public static final void n(@D60.m android.app.Activity activity) {
        c = activity != null ? new java.lang.ref.WeakReference<>(activity) : null;
    }

    @kz.n
    public static final void o(@D60.m android.webkit.WebView webView) {
        b = webView != null ? new java.lang.ref.WeakReference<>(webView) : null;
    }

    @kz.n
    public static final void p(@D60.m java.lang.String str) {
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject(str);
            Lt.d.a.c(jSONObject.optString("key"), jSONObject.optString("value"));
        } catch (org.json.JSONException e2) {
            Lt.e.e(kotlin.jvm.internal.K.C("setStorageItem exception:", e2.getMessage()));
        }
    }

    @kz.n
    public static final void q(@D60.m java.lang.String str, @D60.m android.app.Activity activity, @D60.m java.lang.String str2) throws org.json.JSONException {
        Mt.b bVar = Mt.b.a;
        bVar.i(Mt.d.b, str);
        Rt.b bVarE = e();
        if (bVarE == null) {
            k(a, -1, "pay not init", null, str2, null, 16, null);
            bVar.e(Mt.d.b, "pay not init");
            return;
        }
        if (str == null) {
            k(a, -1, "payInfo is null", null, str2, null, 16, null);
            bVar.e(Mt.d.b, "payInfo is null");
        } else if (activity == null) {
            k(a, -1, "activity is null", null, str2, null, 16, null);
            bVar.e(Mt.d.b, "activity is null");
        } else {
            if (!Lt.g.b().e()) {
                k(a, -1, "alipay not dependencies", null, str2, null, 16, null);
                bVar.e(Mt.d.b, "alipay not dependencies");
            }
            bVarE.b(Ut.a.ALI_APP_PAY, activity, str, null, new Pt.b.C0057b(str2));
        }
    }

    @kz.n
    public static final void r(@D60.m java.lang.String str, @D60.m android.app.Activity activity, @D60.m java.lang.String str2) throws org.json.JSONException {
        Mt.b bVar = Mt.b.a;
        bVar.i(Mt.d.d, str);
        Rt.b bVarE = e();
        if (bVarE == null) {
            k(a, -1, "pay not init", null, str2, null, 16, null);
            bVar.e(Mt.d.d, "pay not init");
            return;
        }
        if (!Lt.g.b().f()) {
            k(a, -1, "wechat not dependencies", null, str2, null, 16, null);
            bVar.e(Mt.d.d, "wechat not dependencies");
            return;
        }
        if (str == null) {
            k(a, -1, "payInfo is null", null, str2, null, 16, null);
            bVar.e(Mt.d.d, "payInfo is null");
        } else {
            if (activity == null) {
                k(a, -1, "activity is null", null, str2, null, 16, null);
                bVar.e(Mt.d.d, "activity is null");
                return;
            }
            Pt.b bVar2 = a;
            if (bVar2.h(activity)) {
                bVarE.b(Ut.a.WECHAT_APP_PAY, activity, str, null, new Pt.b.c(str2));
            } else {
                k(bVar2, -3, "wx not install", null, str2, null, 16, null);
                bVar.e(Mt.d.c, "wx not install");
            }
        }
    }

    @kz.n
    public static final void s(@D60.m java.lang.String str, @D60.m android.app.Activity activity, @D60.m java.lang.String str2) throws org.json.JSONException {
        Mt.b bVar = Mt.b.a;
        bVar.i(Mt.d.c, str);
        Rt.b bVarE = e();
        if (bVarE == null) {
            k(a, -1, "pay not init", null, str2, null, 16, null);
            bVar.e(Mt.d.c, "pay not init");
            return;
        }
        if (activity == null) {
            k(a, -1, "activity is null", null, str2, null, 16, null);
            bVar.e(Mt.d.c, "activity is null");
        } else {
            if (str == null) {
                k(a, -1, "message is null", null, str2, null, 16, null);
                bVar.e(Mt.d.c, "message is null");
                return;
            }
            Pt.b bVar2 = a;
            if (bVar2.h(activity)) {
                bVarE.b(Ut.a.WECHAT_H5_PAY, activity, str, null, new Pt.b.d(str2));
            } else {
                k(bVar2, -3, "wx not install", null, str2, null, 16, null);
                bVar.e(Mt.d.c, "wx not install");
            }
        }
    }

    @kz.n
    public static final void t(@D60.m java.lang.String str, @D60.m android.app.Activity activity, @D60.m java.lang.String str2) {
        Lt.e.a(kotlin.jvm.internal.K.C("startSDKPay data = ", str));
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject(str);
            java.lang.String strOptString = jSONObject.optString("pay_plat");
            java.lang.String strOptString2 = jSONObject.optString("pay_type");
            java.lang.String strOptString3 = jSONObject.optString(ht.c.e);
            java.lang.String strOptString4 = jSONObject.optString("url");
            java.lang.String strOptString5 = jSONObject.optString("pay_ability");
            Nt.b bVarF = a.f(strOptString, strOptString2);
            int i = bVarF == null ? -1 : Pt.b.a.a[bVarF.ordinal()];
            if (i == 1 || i == 2) {
                q(strOptString3, activity, str2);
                return;
            }
            if (i != 3) {
                Lt.e.e("startSDKPay unsupported channel");
                return;
            }
            kotlin.jvm.internal.K.o(strOptString4, "wechatUrl");
            if (strOptString4.length() <= 0 || !kotlin.jvm.internal.K.g(strOptString5, Nt.a.H5_PAY.getValue())) {
                r(strOptString3, activity, str2);
            } else {
                s(strOptString4, activity, str2);
            }
        } catch (org.json.JSONException e2) {
            Lt.e.e(kotlin.jvm.internal.K.C("startSDKPay json error:", e2.getMessage()));
        }
    }

    public final java.lang.String c(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) throws org.json.JSONException {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        jSONObject.put("type", str);
        jSONObject.put(Lt.c.c, str2);
        jSONObject.put(Lt.c.d, str3);
        jSONObject.put(Lt.c.e, str4);
        java.lang.String string = jSONObject.toString();
        kotlin.jvm.internal.K.o(string, "JSONObject().apply {\n   …ice)\n        }.toString()");
        return string;
    }

    public final Nt.b f(java.lang.String str, java.lang.String str2) {
        Lt.e.d("getPayMethod " + ((java.lang.Object) str) + " | " + ((java.lang.Object) str2));
        if (kotlin.jvm.internal.K.g(str, Nt.c.ALIPAY.getValue())) {
            if (kotlin.jvm.internal.K.g(str2, Nt.d.ALIPAY.getValue())) {
                return Nt.b.ALI_ALIPAY;
            }
            if (kotlin.jvm.internal.K.g(str2, Nt.d.PCREDIT.getValue())) {
                return Nt.b.ALI_PCREDIT;
            }
            return null;
        }
        if (kotlin.jvm.internal.K.g(str, Nt.c.WECHAT.getValue())) {
            if (kotlin.jvm.internal.K.g(str2, Nt.d.WECHAT.getValue())) {
                return Nt.b.WECHAT_WECHAT;
            }
            return null;
        }
        if (!kotlin.jvm.internal.K.g(str, Nt.c.CBINAUMS.getValue())) {
            return null;
        }
        if (kotlin.jvm.internal.K.g(str2, Nt.d.WECHAT.getValue())) {
            return Nt.b.UMS_WECHAT;
        }
        if (kotlin.jvm.internal.K.g(str2, Nt.d.ALIPAY.getValue())) {
            return Nt.b.UMS_ALIPAY;
        }
        if (kotlin.jvm.internal.K.g(str2, Nt.d.UNIONPAU.getValue())) {
            return Nt.b.UMS_UNIONPAY;
        }
        return null;
    }

    public final boolean h(android.app.Activity activity) {
        if (android.text.TextUtils.isEmpty(Lt.g.b().c())) {
            return true;
        }
        com.tencent.mm.opensdk.openapi.IWXAPI iwxapiCreateWXAPI = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(activity, Lt.g.b().c());
        iwxapiCreateWXAPI.registerApp(Lt.g.b().c());
        return iwxapiCreateWXAPI.isWXAppInstalled();
    }

    public final void j(final int i, @D60.m final java.lang.String str, @D60.m final org.json.JSONObject jSONObject, @D60.m final java.lang.String str2, @D60.m final java.lang.String str3) {
        java.lang.String string;
        Mt.b bVar = Mt.b.a;
        java.lang.Integer numValueOf = java.lang.Integer.valueOf(i);
        if (jSONObject == null || (string = jSONObject.toString()) == null) {
            string = "";
        }
        bVar.c(numValueOf, str, string, str2, str3);
        if (str2 == null || str2.length() == 0) {
            return;
        }
        final java.lang.ref.WeakReference<android.webkit.WebView> weakReference = b;
        if ((weakReference == null ? null : weakReference.get()) == null) {
            Lt.e.c("callback pay result webView null");
            return;
        }
        java.lang.ref.WeakReference<android.app.Activity> weakReference2 = c;
        if ((weakReference2 != null ? weakReference2.get() : null) == null) {
            Lt.e.c("callback pay result activity null");
            return;
        }
        android.app.Activity activity = weakReference2.get();
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new java.lang.Runnable() { // from class: Pt.a
            @Override // java.lang.Runnable
            public final void run() throws org.json.JSONException {
                Pt.b.l(i, str, str3, jSONObject, str2, weakReference);
            }
        });
    }
}
