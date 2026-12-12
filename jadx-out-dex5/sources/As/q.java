package As;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nWebUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebUtils.kt\ncom/mihoyo/hyperion/web2/util/WebUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,317:1\n13472#2,2:318\n*S KotlinDebug\n*F\n+ 1 WebUtils.kt\ncom/mihoyo/hyperion/web2/util/WebUtils\n*L\n135#1:318,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class q {

    @D60.l
    public static final As.q a = new As.q();

    @D60.l
    public static final kotlin.Lazy b = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: As.i
        public final java.lang.Object invoke() {
            return As.q.j();
        }
    });
    public static final int c = 8;

    public interface a {
        void a(@D60.l java.lang.String str);

        void b(@D60.l android.graphics.Bitmap bitmap);
    }

    public static final class b implements java.lang.Runnable {
        public boolean a;
        public final /* synthetic */ java.lang.String[] b;
        public final /* synthetic */ java.util.List<java.lang.String> c;
        public final /* synthetic */ android.webkit.CookieManager d;
        public final /* synthetic */ java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.String>> e;

        public b(java.lang.String[] strArr, java.util.List<java.lang.String> list, android.webkit.CookieManager cookieManager, java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.String>> map) {
            this.b = strArr;
            this.c = list;
            this.d = cookieManager;
            this.e = map;
        }

        public final boolean c() {
            return this.a;
        }

        public final void d(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a) {
                return;
            }
            As.q qVar = As.q.a;
            java.lang.String[] strArr = this.b;
            java.util.List<java.lang.String> list = this.c;
            android.webkit.CookieManager cookieManager = this.d;
            kotlin.jvm.internal.K.m(cookieManager);
            qVar.F(strArr, list, cookieManager, this.e);
            this.a = true;
        }
    }

    public static final void B(java.lang.Boolean bool) {
        try {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(Re.a0.PORTE_LOGIN, "removeAllCookies, isSuccess: " + bool);
        } catch (java.lang.Throwable unused) {
        }
    }

    public static final void E(android.os.Handler handler, As.q.b bVar, java.lang.String[] strArr, java.util.List list, android.webkit.CookieManager cookieManager, java.util.HashMap map, java.lang.Boolean bool) {
        handler.removeCallbacks(bVar);
        if (bVar.c()) {
            return;
        }
        bVar.d(true);
        As.q qVar = a;
        kotlin.jvm.internal.K.m(cookieManager);
        qVar.F(strArr, list, cookieManager, map);
    }

    public static final void G(java.lang.String str, java.lang.Boolean bool) {
        try {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(Re.a0.PORTE_LOGIN, "reset synCookie 1: " + str + ", isSuccess: " + bool);
        } catch (java.lang.Throwable unused) {
        }
    }

    public static final void H(java.lang.String str, java.lang.Boolean bool) {
        try {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(Re.a0.PORTE_LOGIN, "reset synReserveCookie 2: " + str + " , isSuccess: " + bool);
        } catch (java.lang.Throwable unused) {
        }
    }

    public static final JA.v j() {
        return new JA.v("^[A-Za-z0-9_-]+$");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void p(As.q qVar, yu.f fVar, java.lang.String str, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: As.j
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return As.q.q((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj2);
                }
            };
        }
        qVar.o(fVar, str, function1);
    }

    public static final Ky.N0 q(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "<this>");
        return Ky.N0.a;
    }

    public static final void s(java.lang.String str, yu.f fVar, java.lang.String str2, java.lang.String str3) {
        if (!JA.P.O3(str)) {
            fVar.evaluateJavascript(str3, new kotlin.jvm.functions.Function1() { // from class: As.p
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return As.q.u((java.lang.String) obj);
                }
            });
            return;
        }
        fVar.evaluateJavascript("javascript:mhyWebBridge(\"" + str2 + "\")", new kotlin.jvm.functions.Function1() { // from class: As.o
            public final java.lang.Object invoke(java.lang.Object obj) {
                return As.q.t((java.lang.String) obj);
            }
        });
    }

    public static final Ky.N0 t(java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "it");
        return Ky.N0.a;
    }

    public static final Ky.N0 u(java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "it");
        return Ky.N0.a;
    }

    public final void A() {
        android.webkit.CookieManager.getInstance().removeAllCookies(new android.webkit.ValueCallback() { // from class: As.n
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(java.lang.Object obj) {
                As.q.B((java.lang.Boolean) obj);
            }
        });
    }

    @D60.l
    public final java.lang.String C(@D60.l java.lang.String str) {
        java.lang.String strT5;
        kotlin.jvm.internal.K.p(str, "input");
        try {
            int iI3 = JA.P.I3(str, '=', 0, false, 6, (java.lang.Object) null);
            if (iI3 == -1) {
                return str;
            }
            java.lang.String strSubstring = str.substring(0, iI3 + 1);
            kotlin.jvm.internal.K.o(strSubstring, "substring(...)");
            try {
                java.lang.String strSubstring2 = str.substring(iI3);
                kotlin.jvm.internal.K.o(strSubstring2, "substring(...)");
                strT5 = JA.P.T5(strSubstring2, v40.C1658g.b, (java.lang.String) null, 2, (java.lang.Object) null);
                if (JA.P.O3(strT5)) {
                    strT5 = "null";
                } else if (strT5.length() > 5) {
                    strT5 = strT5.substring(0, 5);
                    kotlin.jvm.internal.K.o(strT5, "substring(...)");
                }
            } catch (java.lang.Throwable unused) {
                strT5 = "handle error";
            }
            java.lang.String strSubstring3 = str.substring(iI3);
            kotlin.jvm.internal.K.o(strSubstring3, "substring(...)");
            return strSubstring + strT5 + JA.P.L5(strSubstring3, v40.C1658g.b, (java.lang.String) null, 2, (java.lang.Object) null);
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
            return "error: " + th;
        }
    }

    public final void D(@D60.l final java.util.List<java.lang.String> list, @D60.l final java.lang.String[] strArr) {
        java.lang.String str;
        kotlin.jvm.internal.K.p(list, "v2Cookies");
        kotlin.jvm.internal.K.p(strArr, "domains");
        try {
            final android.webkit.CookieManager cookieManager = android.webkit.CookieManager.getInstance();
            final java.util.HashMap map = new java.util.HashMap();
            for (java.lang.String str2 : strArr) {
                if (JA.K.J2(str2, ".", false, 2, (java.lang.Object) null)) {
                    java.lang.String strSubstring = str2.substring(1);
                    kotlin.jvm.internal.K.o(strSubstring, "substring(...)");
                    str = "https://" + strSubstring;
                } else {
                    str = "https://" + str2;
                }
                java.util.ArrayList arrayList = new java.util.ArrayList();
                java.lang.String cookie = cookieManager.getCookie(str);
                if (cookie != null) {
                    java.util.Iterator it = JA.P.o5(cookie, new java.lang.String[]{";"}, false, 0, 6, (java.lang.Object) null).iterator();
                    while (it.hasNext()) {
                        java.lang.String string = JA.P.b6((java.lang.String) it.next()).toString();
                        java.lang.String str3 = (java.lang.String) JA.P.o5(string, new java.lang.String[]{"="}, false, 0, 6, (java.lang.Object) null).get(0);
                        java.util.Iterator<java.lang.String> it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                kotlin.jvm.internal.t0 t0Var = kotlin.jvm.internal.t0.a;
                                java.lang.String str4 = java.lang.String.format("%s;", java.util.Arrays.copyOf(new java.lang.Object[]{string}, 1));
                                kotlin.jvm.internal.K.o(str4, "format(...)");
                                arrayList.add(str4);
                                break;
                            }
                            if (JA.K.J2(it2.next(), str3, false, 2, (java.lang.Object) null)) {
                                break;
                            }
                        }
                    }
                }
                map.put(str2, arrayList);
            }
            final android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper());
            final As.q.b bVar = new As.q.b(strArr, list, cookieManager, map);
            handler.postDelayed(bVar, 500L);
            cookieManager.removeAllCookies(new android.webkit.ValueCallback() { // from class: As.k
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(java.lang.Object obj) {
                    As.q.E(handler, bVar, strArr, list, cookieManager, map, (java.lang.Boolean) obj);
                }
            });
        } catch (java.lang.Exception e) {
            eu.c.d.e("syncCookie", e);
        }
    }

    public final void F(java.lang.String[] strArr, java.util.List<java.lang.String> list, android.webkit.CookieManager cookieManager, java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.String>> map) {
        for (final java.lang.String str : strArr) {
            java.util.Iterator<java.lang.String> it = list.iterator();
            while (it.hasNext()) {
                cookieManager.setCookie(str, it.next(), new android.webkit.ValueCallback() { // from class: As.l
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(java.lang.Object obj) {
                        As.q.G(str, (java.lang.Boolean) obj);
                    }
                });
            }
            java.util.ArrayList<java.lang.String> arrayList = map.get(str);
            if (arrayList != null && !arrayList.isEmpty()) {
                java.util.Iterator<java.lang.String> it2 = arrayList.iterator();
                kotlin.jvm.internal.K.o(it2, "iterator(...)");
                while (it2.hasNext()) {
                    java.lang.String next = it2.next();
                    kotlin.jvm.internal.K.o(next, "next(...)");
                    cookieManager.setCookie(str, next, new android.webkit.ValueCallback() { // from class: As.m
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(java.lang.Object obj) {
                            As.q.H(str, (java.lang.Boolean) obj);
                        }
                    });
                }
            }
        }
        cookieManager.flush();
    }

    public final void l(@D60.l yu.f fVar, @D60.l java.lang.String str, @D60.l kotlin.jvm.functions.Function1<? super org.json.JSONObject, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(fVar, "<this>");
        kotlin.jvm.internal.K.p(str, "method");
        kotlin.jvm.internal.K.p(function1, "info");
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        function1.invoke(jSONObject);
        java.lang.String string = jSONObject.toString();
        kotlin.jvm.internal.K.o(string, "toString(...)");
        n(fVar, str, string);
    }

    public final void m(@D60.l yu.f fVar, @D60.l java.lang.String str, @D60.l com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(fVar, "<this>");
        kotlin.jvm.internal.K.p(str, "method");
        kotlin.jvm.internal.K.p(jsCallbackBean, "info");
        n(fVar, str, jsCallbackBean.toJson());
    }

    public final void n(@D60.l yu.f fVar, @D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(fVar, "<this>");
        kotlin.jvm.internal.K.p(str, "method");
        kotlin.jvm.internal.K.p(str2, "info");
        r(fVar, str, str2);
    }

    public final void o(@D60.l yu.f fVar, @D60.l java.lang.String str, @D60.l kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.web2.bean.JsCallbackBean, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(fVar, "<this>");
        kotlin.jvm.internal.K.p(str, "method");
        kotlin.jvm.internal.K.p(function1, "info");
        com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean = new com.mihoyo.hyperion.web2.bean.JsCallbackBean(0, null, null, 7, null);
        function1.invoke(jsCallbackBean);
        m(fVar, str, jsCallbackBean);
    }

    public final void r(final yu.f fVar, final java.lang.String str, final java.lang.String str2) {
        if (com.mihoyo.hyperion.manager.AppConfig.get().isCheckBridgeCallbackName() && !z(str)) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.e("web-bridge", "callbackWebMethod methodName is invalid : " + str);
            return;
        }
        final java.lang.String str3 = "javascript:mhyWebBridge(\"" + str + "\"," + str2 + ")";
        android.util.Log.d("web-bridge", "native call web:\n" + str + b60.C0535b.h + str2);
        fVar.getHost().post(new java.lang.Runnable() { // from class: As.h
            @Override // java.lang.Runnable
            public final void run() {
                As.q.s(str2, fVar, str, str3);
            }
        });
    }

    public final void v(@D60.l yu.f fVar, @D60.l As.q.a aVar) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(aVar, "saveImgListener");
        android.view.View host = fVar.getHost();
        host.measure(android.view.View.MeasureSpec.makeMeasureSpec(0, 0), android.view.View.MeasureSpec.makeMeasureSpec(0, 0));
        com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
        logUtils.d("webview", "width:" + host.getMeasuredWidth() + org.eclipse.jgit.transport.M.c + host.getWidth() + " height:" + host.getMeasuredHeight() + org.eclipse.jgit.transport.M.c + host.getHeight());
        host.setDrawingCacheEnabled(true);
        host.buildDrawingCache();
        android.graphics.Bitmap bitmapCreateBitmap = android.graphics.Bitmap.createBitmap(host.getMeasuredWidth(), host.getMeasuredHeight(), android.graphics.Bitmap.Config.ARGB_8888);
        kotlin.jvm.internal.K.o(bitmapCreateBitmap, "createBitmap(...)");
        android.graphics.Canvas canvas = new android.graphics.Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, (float) host.getMeasuredHeight(), new android.graphics.Paint());
        host.draw(canvas);
        logUtils.d("webview", "captureWebViewLollipop bitmap:" + bitmapCreateBitmap);
        aVar.b(bitmapCreateBitmap);
    }

    @D60.m
    public final java.lang.String w(@D60.l java.lang.String str, @D60.l java.lang.String... strArr) {
        java.lang.String queryParameter;
        kotlin.jvm.internal.K.p(str, "url");
        kotlin.jvm.internal.K.p(strArr, "key");
        if (str.length() == 0 || strArr.length == 0) {
            return null;
        }
        android.net.Uri uri = android.net.Uri.parse(str);
        for (java.lang.String str2 : strArr) {
            try {
                queryParameter = uri.getQueryParameter(str2);
            } catch (java.lang.Throwable th) {
                th.printStackTrace();
            }
            if (queryParameter != null && queryParameter.length() > 0) {
                return queryParameter;
            }
        }
        return null;
    }

    public final JA.v x() {
        return (JA.v) b.getValue();
    }

    public final boolean y(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "url1");
        kotlin.jvm.internal.K.p(str2, "url2");
        android.net.Uri uri = android.net.Uri.parse(str);
        android.net.Uri uri2 = android.net.Uri.parse(str2);
        return kotlin.jvm.internal.K.g(uri.getScheme(), uri2.getScheme()) && kotlin.jvm.internal.K.g(uri.getEncodedAuthority(), uri2.getEncodedAuthority()) && kotlin.jvm.internal.K.g(uri.getEncodedPath(), uri2.getEncodedPath());
    }

    public final boolean z(java.lang.String str) {
        try {
            return x().m(str);
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
            return true;
        }
    }
}
