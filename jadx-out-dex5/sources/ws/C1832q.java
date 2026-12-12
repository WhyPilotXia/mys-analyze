package ws;

@x0.v(parameters = 0)
/* renamed from: ws.q, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1832q extends xs.AbstractC1873a {
    public static final int f = 8;

    @D60.l
    public final java.lang.String[] e = {"getCookieInfo", rs.C1539a.B};

    public static final Ky.N0 B(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean, kotlin.jvm.internal.k0.h hVar, ws.C1832q c1832q, yu.f fVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "it");
        jsCallbackBean.setRetcode(0);
        hVar.a = str;
        jsCallbackBean.getData().put("cookie_token", hVar.a);
        c1832q.g(fVar, jSParams.getCallback(), jsCallbackBean);
        try {
            c1832q.D("getCookieToken called by " + fVar.getUrl() + " , fetch success " + ((java.lang.String) hVar.a).length());
        } catch (java.lang.Exception unused) {
        }
        return Ky.N0.a;
    }

    public static final boolean C(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean, kotlin.jvm.internal.k0.h hVar, ws.C1832q c1832q, yu.f fVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams, int i, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        jsCallbackBean.setRetcode(i);
        jsCallbackBean.getData().put("cookie_token", hVar.a);
        c1832q.g(fVar, jSParams.getCallback(), jsCallbackBean);
        return false;
    }

    private final void D(java.lang.String str) {
        try {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("PORTE_LOGIN", str);
        } catch (java.lang.Exception unused) {
        }
    }

    public static final Ky.N0 x(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        return Ky.N0.a;
    }

    public static final Ky.N0 z(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        java.util.Map data = jsCallbackBean.getData();
        Qq.e eVar = Qq.e.a;
        data.put("ltoken", eVar.o());
        jsCallbackBean.getData().put("ltuid", eVar.B());
        jsCallbackBean.getData().put("login_ticket", eVar.s());
        return Ky.N0.a;
    }

    public final void A(final yu.f fVar, yu.h hVar, final com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        final com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean = new com.mihoyo.hyperion.web2.bean.JsCallbackBean(0, null, null, 7, null);
        final kotlin.jvm.internal.k0.h hVar2 = new kotlin.jvm.internal.k0.h();
        hVar2.a = "";
        try {
            if (Qq.e.a.k0()) {
                if (!jSParams.getOptPayload().getForceRefresh()) {
                    bg.c.a aVar = bg.c.a;
                    if (aVar.l()) {
                        jsCallbackBean.setRetcode(0);
                        hVar2.a = aVar.f();
                        jsCallbackBean.getData().put("cookie_token", hVar2.a);
                        g(fVar, jSParams.getCallback(), jsCallbackBean);
                        D("getCookieToken called by " + fVar.getUrl() + " , return local " + ((java.lang.String) hVar2.a).length());
                    }
                }
                bg.c.a.p(new kotlin.jvm.functions.Function1() { // from class: ws.m
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return ws.C1832q.B(jsCallbackBean, hVar2, this, fVar, jSParams, (java.lang.String) obj);
                    }
                }, new kotlin.jvm.functions.Function2() { // from class: ws.n
                    public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                        return java.lang.Boolean.valueOf(ws.C1832q.C(jsCallbackBean, hVar2, this, fVar, jSParams, ((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
                    }
                }, hVar.hostLifecycleOwner());
                return;
            }
            jsCallbackBean.setRetcode(-100);
            jsCallbackBean.getData().put("cookie_token", hVar2.a);
            g(fVar, jSParams.getCallback(), jsCallbackBean);
            D("getCookieToken called by " + fVar.getUrl() + " , not login");
        } catch (java.lang.Exception unused) {
        }
    }

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public boolean o() {
        return true;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        java.lang.String method = jSParams.getMethod();
        if (kotlin.jvm.internal.K.g(method, "getCookieInfo")) {
            w(fVar, jSParams);
        } else if (kotlin.jvm.internal.K.g(method, rs.C1539a.B)) {
            A(fVar, hVar, jSParams);
        }
    }

    public final void w(yu.f fVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        if (Qq.e.a.k0()) {
            xs.AbstractC1873a.i(this, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.p
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.C1832q.z((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
        } else {
            f(fVar, jSParams, zu.g.NO_LOGIN, new kotlin.jvm.functions.Function1() { // from class: ws.o
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.C1832q.x((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            });
        }
    }
}
