package ys;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nWebMonitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebMonitor.kt\ncom/mihoyo/hyperion/web2/monitor/WebMonitor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,282:1\n1869#2,2:283\n1#3:285\n*S KotlinDebug\n*F\n+ 1 WebMonitor.kt\ncom/mihoyo/hyperion/web2/monitor/WebMonitor\n*L\n104#1:283,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class i {
    public static final int g = 8;

    @D60.l
    public final yu.f a;

    @D60.l
    public final java.lang.String b;

    @D60.l
    public final java.util.List<ys.InterfaceC1907a> c;

    @D60.l
    public final java.util.List<ys.InterfaceC1907a> d;
    public boolean e;

    @D60.l
    public final java.util.HashSet<java.lang.String> f;

    public final class a extends xs.AbstractC1873a {

        @D60.l
        public final java.lang.String[] e = {rs.C1539a.Z, rs.C1539a.a0};

        public a() {
        }

        @D60.l
        public java.lang.String[] b() {
            return this.e;
        }

        @Override // xs.AbstractC1873a
        public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
            java.lang.String title;
            kotlin.jvm.internal.K.p(fVar, "webView");
            kotlin.jvm.internal.K.p(hVar, "host");
            kotlin.jvm.internal.K.p(jSParams, ht.c.e);
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("WebVitalsMethodImpl invoke " + jSParams.getMethod());
            java.lang.String strHostUrl = hVar.hostUrl();
            java.lang.String method = jSParams.getMethod();
            if (kotlin.jvm.internal.K.g(method, rs.C1539a.Z)) {
                com.mihoyo.hyperion.web2.bean.Payload payload = (com.mihoyo.hyperion.web2.bean.Payload) jSParams.getPayload();
                if (payload == null || (title = payload.getTitle()) == null) {
                    title = org.slf4j.helpers.i.c;
                }
                double dOptDouble = new org.json.JSONObject(title).optDouble("FCP");
                ys.InterfaceC1907a interfaceC1907aH = ys.i.this.h(strHostUrl);
                if (interfaceC1907aH != null) {
                    interfaceC1907aH.n(dOptDouble);
                    return;
                }
                return;
            }
            if (kotlin.jvm.internal.K.g(method, rs.C1539a.a0)) {
                com.mihoyo.hyperion.web2.bean.Payload payload2 = (com.mihoyo.hyperion.web2.bean.Payload) jSParams.getPayload();
                java.lang.Long lValueOf = payload2 != null ? java.lang.Long.valueOf(payload2.getWebTTITimestamp()) : null;
                com.mihoyo.hyperion.web2.bean.Payload payload3 = (com.mihoyo.hyperion.web2.bean.Payload) jSParams.getPayload();
                java.lang.Boolean boolValueOf = payload3 != null ? java.lang.Boolean.valueOf(payload3.getWebTTIIsSuccess()) : null;
                ys.InterfaceC1907a interfaceC1907aH2 = ys.i.this.h(strHostUrl);
                if (interfaceC1907aH2 != null) {
                    interfaceC1907aH2.s(lValueOf != null ? lValueOf.longValue() : 0L, boolValueOf != null ? boolValueOf.booleanValue() : false);
                }
            }
        }
    }

    public static final class b implements ys.InterfaceC1907a.b {
        public b() {
        }

        @Override // ys.InterfaceC1907a.b
        public ys.InterfaceC1907a.c a(ys.InterfaceC1907a interfaceC1907a) {
            kotlin.jvm.internal.K.p(interfaceC1907a, "state");
            int iIndexOf = ys.i.this.c.indexOf(interfaceC1907a);
            if (iIndexOf == 0) {
                return new ys.InterfaceC1907a.c(iIndexOf, "");
            }
            if (iIndexOf > 0) {
                return new ys.InterfaceC1907a.c(iIndexOf, ((ys.InterfaceC1907a) ys.i.this.c.get(iIndexOf - 1)).u());
            }
            return null;
        }

        @Override // ys.InterfaceC1907a.b
        public void b(ys.InterfaceC1907a interfaceC1907a) {
            kotlin.jvm.internal.K.p(interfaceC1907a, "state");
            ys.i iVar = ys.i.this;
            synchronized (iVar) {
                iVar.d.add(interfaceC1907a);
            }
        }
    }

    public i(@D60.l yu.f fVar) {
        kotlin.jvm.internal.K.p(fVar, "iWebView");
        this.a = fVar;
        this.b = "WebMonitor";
        this.c = new java.util.ArrayList();
        this.d = new java.util.ArrayList();
        this.f = new java.util.HashSet<>();
    }

    public static final Ky.N0 l(ys.i iVar, java.lang.String str, java.lang.String str2) {
        ys.InterfaceC1907a interfaceC1907aH;
        kotlin.jvm.internal.K.p(str2, "value");
        if (iVar.u(str2, str) && (interfaceC1907aH = iVar.h(str)) != null) {
            interfaceC1907aH.q();
        }
        return Ky.N0.a;
    }

    public static /* synthetic */ void n(ys.i iVar, java.lang.String str, Hu.t tVar, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            tVar = null;
        }
        iVar.m(str, tVar);
    }

    public static final Ky.N0 o(java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "it");
        return Ky.N0.a;
    }

    public final java.lang.String f(java.lang.String str) {
        java.lang.String string = android.net.Uri.parse(str).buildUpon().clearQuery().fragment(null).build().toString();
        kotlin.jvm.internal.K.o(string, "toString(...)");
        return string;
    }

    public final double g(@D60.l org.json.JSONObject jSONObject, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(jSONObject, "jsonObject");
        kotlin.jvm.internal.K.p(str, "key");
        try {
            java.lang.Object objOpt = jSONObject.opt(str);
            return Re.P.U0(objOpt != null ? objOpt.toString() : null);
        } catch (java.lang.Exception unused) {
            return 0.0d;
        }
    }

    public final ys.InterfaceC1907a h(java.lang.String str) {
        java.lang.Object next;
        synchronized (this) {
            java.lang.Object obj = null;
            if (str != null) {
                try {
                    if (!JA.P.O3(str)) {
                        java.lang.String strF = f(str);
                        java.util.Iterator<T> it = this.d.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            if (kotlin.jvm.internal.K.g(((ys.InterfaceC1907a) next).u(), strF)) {
                                break;
                            }
                        }
                        if (((ys.InterfaceC1907a) next) != null) {
                            return null;
                        }
                        java.util.Iterator<T> it2 = this.c.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            java.lang.Object next2 = it2.next();
                            if (kotlin.jvm.internal.K.g(((ys.InterfaceC1907a) next2).u(), strF)) {
                                obj = next2;
                                break;
                            }
                        }
                        ys.InterfaceC1907a interfaceC1907a = (ys.InterfaceC1907a) obj;
                        if (interfaceC1907a != null) {
                            return interfaceC1907a;
                        }
                        ys.f fVarA = ys.InterfaceC1907a.a.a(str, strF, new ys.i.b());
                        this.c.add(fVarA);
                        return fVarA;
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            return null;
        }
    }

    public final boolean i(java.lang.String str) {
        java.lang.Object obj;
        java.lang.Object next;
        java.lang.String strF = f(str);
        java.util.Iterator<T> it = this.d.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.K.g(((ys.InterfaceC1907a) next).u(), strF)) {
                break;
            }
        }
        if (next == null) {
            java.util.Iterator<T> it2 = this.c.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                java.lang.Object next2 = it2.next();
                if (kotlin.jvm.internal.K.g(((ys.InterfaceC1907a) next2).u(), strF)) {
                    obj = next2;
                    break;
                }
            }
            if (obj == null) {
                return false;
            }
        }
        return true;
    }

    public final void j() {
        java.util.Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            ((ys.InterfaceC1907a) it.next()).l();
        }
    }

    public final void k(@D60.m final java.lang.String str) {
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("onPageFinish " + str);
        this.a.evaluateJavascript("javascript:window.performance.timing.toJSON()", new kotlin.jvm.functions.Function1() { // from class: ys.g
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ys.i.l(this.a, str, (java.lang.String) obj);
            }
        });
    }

    public final void m(@D60.l java.lang.String str, @D60.m Hu.t tVar) {
        ys.InterfaceC1907a interfaceC1907aH;
        kotlin.jvm.internal.K.p(str, "url");
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("onPageStart " + str);
        ys.InterfaceC1907a interfaceC1907aH2 = h(str);
        if (interfaceC1907aH2 != null) {
            interfaceC1907aH2.w(tVar != null ? tVar.l() : false);
        }
        this.a.evaluateJavascript(com.mihoyo.commlib.utils.b.a.h(Re.p.b(), "web_vitals.js"), new kotlin.jvm.functions.Function1() { // from class: ys.h
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ys.i.o((java.lang.String) obj);
            }
        });
        if (tVar == null || (interfaceC1907aH = h(str)) == null) {
            return;
        }
        interfaceC1907aH.y(tVar);
    }

    public final void p(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3) {
        kotlin.jvm.internal.K.p(str, "url");
        kotlin.jvm.internal.K.p(str2, "errorCode");
        kotlin.jvm.internal.K.p(str3, "errorMsg");
        ys.InterfaceC1907a interfaceC1907aH = h(str);
        if (interfaceC1907aH != null) {
            interfaceC1907aH.r(str2, str3);
        }
    }

    public final void q(@D60.l java.lang.String str, @D60.m zu.b bVar, boolean z) {
        zu.d.a aVarF;
        kotlin.jvm.internal.K.p(str, "url");
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("onWebViewCreateEnd " + str);
        this.e = z;
        ys.InterfaceC1907a interfaceC1907aH = h(str);
        if (interfaceC1907aH != null) {
            interfaceC1907aH.m(z);
        }
        if (bVar == null || (aVarF = bVar.f()) == null) {
            return;
        }
        aVarF.b(new ys.i.a());
    }

    public final void r(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "url");
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("onWebViewCreateStart " + str);
        ys.InterfaceC1907a interfaceC1907aH = h(str);
        if (interfaceC1907aH != null) {
            interfaceC1907aH.x();
        }
    }

    public final android.net.Uri s(java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return null;
        }
        return android.net.Uri.parse(str);
    }

    public final void t(@D60.l java.lang.String str) {
        ys.InterfaceC1907a interfaceC1907aH;
        kotlin.jvm.internal.K.p(str, "newUrl");
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("shouldOverrideUrlLoading " + str);
        if (i(str) || (interfaceC1907aH = h(str)) == null) {
            return;
        }
        interfaceC1907aH.A(this.e);
    }

    public final boolean u(@D60.l java.lang.String str, @D60.m java.lang.String str2) {
        android.net.Uri uriS;
        com.mihoyo.commlib.utils.LogUtils logUtils;
        ys.i iVar = this;
        java.lang.String str3 = str2;
        kotlin.jvm.internal.K.p(str, "timing");
        try {
            uriS = iVar.s(str3);
        } catch (java.lang.Throwable th) {
            th = th;
        }
        if (uriS == null) {
            return false;
        }
        if (kotlin.jvm.internal.K.g("file", uriS.getScheme())) {
            com.mihoyo.commlib.utils.LogUtils logUtils2 = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
            java.lang.String str4 = iVar.b;
            if (str3 == null) {
                str3 = "empty";
            }
            logUtils2.d(str4, "url:" + str3 + ", scheme file");
            return false;
        }
        java.lang.String string = uriS.buildUpon().clearQuery().fragment(null).build().toString();
        kotlin.jvm.internal.K.o(string, "toString(...)");
        if (str3 != null && str2.length() != 0 && string.length() != 0) {
            if (iVar.f.contains(string)) {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(iVar.b, "url:" + string + " has reported");
                return false;
            }
            org.json.JSONObject jSONObject = new org.json.JSONObject(str);
            double dG = iVar.g(jSONObject, "domComplete");
            double dG2 = iVar.g(jSONObject, "responseStart");
            double dG3 = iVar.g(jSONObject, "requestStart");
            double dG4 = iVar.g(jSONObject, "responseEnd");
            double dG5 = iVar.g(jSONObject, "navigationStart");
            double dG6 = iVar.g(jSONObject, "domainLookupStart");
            double dG7 = iVar.g(jSONObject, "domainLookupEnd");
            double dG8 = iVar.g(jSONObject, "connectEnd");
            double dG9 = iVar.g(jSONObject, "connectStart");
            double dG10 = iVar.g(jSONObject, "loadEventEnd");
            double dG11 = iVar.g(jSONObject, "loadEventStart");
            double dG12 = iVar.g(jSONObject, "domLoading");
            double dG13 = iVar.g(jSONObject, "redirectEnd") - iVar.g(jSONObject, "redirectStart");
            double d = dG7 - dG6;
            double d2 = dG8 - dG9;
            double d3 = dG2 - dG3;
            double d4 = dG4 - dG2;
            double d5 = dG - dG12;
            double d6 = dG10 - dG11;
            double d7 = dG10 - dG5;
            try {
                logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
                logUtils.d("totalCost: " + d7);
            } catch (java.lang.Throwable th2) {
                th = th2;
                iVar = this;
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(iVar.b, "trackStartTime error: " + th);
                return false;
            }
            if (dG10 <= 0.0d) {
                logUtils.d(this.b, "loadEventEnd为0");
                return false;
            }
            java.util.HashMap mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("redirect", java.lang.Double.valueOf(dG13)), Ky.r0.a("dns", java.lang.Double.valueOf(d)), Ky.r0.a("tcp", java.lang.Double.valueOf(d2)), Ky.r0.a("request", java.lang.Double.valueOf(d3)), Ky.r0.a("response", java.lang.Double.valueOf(d4)), Ky.r0.a("dom", java.lang.Double.valueOf(d5)), Ky.r0.a("dns", java.lang.Double.valueOf(d)), Ky.r0.a("tcp", java.lang.Double.valueOf(d2)), Ky.r0.a("loadEvent", java.lang.Double.valueOf(d6)), Ky.r0.a("performanceTotalCost", java.lang.Double.valueOf(d7))});
            ys.InterfaceC1907a interfaceC1907aH = h(str2);
            if (interfaceC1907aH != null) {
                interfaceC1907aH.t(mapM, dG10);
            }
            this.f.add(string);
            return true;
        }
        com.mihoyo.commlib.utils.LogUtils logUtils3 = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
        java.lang.String str5 = iVar.b;
        if (str3 == null) {
            str3 = "empty";
        }
        logUtils3.i(str5, "url:" + str3 + ", baseUrl:" + string);
        return false;
    }
}
