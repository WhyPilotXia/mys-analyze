package ws;

@kotlin.jvm.internal.r0({"SMAP\nCookieTokenMethodImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CookieTokenMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/CookieTokenMethodImpl\n+ 2 RetrofitClient.kt\ncom/mihoyo/hyperion/net/RetrofitClient\n*L\n1#1,176:1\n161#2:177\n*S KotlinDebug\n*F\n+ 1 CookieTokenMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/CookieTokenMethodImpl\n*L\n163#1:177\n*E\n"})
/* renamed from: ws.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1822l extends xs.AbstractC1873a {

    @D60.l
    public final java.lang.String[] e = {"getActionTicket", rs.C1539a.G, rs.C1539a.O};

    public static final Ky.N0 E(ws.C1822l c1822l, yu.f fVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams, com.mihoyo.hyperion.biz.login.bean.ActionTicketBean actionTicketBean) {
        kotlin.jvm.internal.K.p(actionTicketBean, "actionTicketBean");
        java.lang.String callback = jSParams.getCallback();
        java.lang.String json = Me.e.b().toJson(actionTicketBean);
        kotlin.jvm.internal.K.o(json, "toJson(...)");
        c1822l.h(fVar, callback, json);
        return Ky.N0.a;
    }

    public static final Ky.N0 F(ws.C1822l c1822l, yu.f fVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams, final java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        xs.AbstractC1873a.i(c1822l, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.b
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.C1822l.G(str, (com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
            }
        }, 4, null);
        return Ky.N0.a;
    }

    public static final Ky.N0 G(java.lang.String str, com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.setRetcode(zu.g.ERROR.getCode());
        jsCallbackBean.setMessage(str);
        return Ky.N0.a;
    }

    public static final Ky.N0 H(ws.C1822l c1822l, yu.f fVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams, com.mihoyo.hyperion.login.bean.GameAuthKeyBean gameAuthKeyBean) {
        kotlin.jvm.internal.K.p(gameAuthKeyBean, "authKeyBean");
        c1822l.h(fVar, jSParams.getCallback(), gameAuthKeyBean.toWebBridgeJson());
        return Ky.N0.a;
    }

    public static final Ky.N0 I(ws.C1822l c1822l, yu.f fVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams, com.mihoyo.hyperion.login.bean.GameAuthKeyBean gameAuthKeyBean) {
        kotlin.jvm.internal.K.p(gameAuthKeyBean, "authKeyBean");
        c1822l.h(fVar, jSParams.getCallback(), gameAuthKeyBean.toWebBridgeJson());
        return Ky.N0.a;
    }

    public static final boolean K(yu.h hVar, kotlin.jvm.functions.Function1 function1, ws.C1822l c1822l, int i, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        if (i == -100) {
            com.mihoyo.hyperion.home.BaseHomeActivity.a.i(com.mihoyo.hyperion.home.BaseHomeActivity.e, (android.content.Intent) null, false, 3, (java.lang.Object) null);
            android.app.Activity activityHostActivity = hVar.hostActivity();
            if (activityHostActivity != null) {
                c1822l.R(activityHostActivity);
            }
        } else {
            function1.invoke(str);
        }
        return false;
    }

    public static final Ky.N0 M(kotlin.jvm.functions.Function1 function1, com.mihoyo.hyperion.net.model.bean.CommonResponseInfo commonResponseInfo) {
        kotlin.jvm.internal.K.p(commonResponseInfo, "it");
        function1.invoke(commonResponseInfo.getData());
        return Ky.N0.a;
    }

    public static final boolean N(yu.h hVar, ws.C1822l c1822l, int i, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<unused var>");
        if (i == -100) {
            com.mihoyo.hyperion.home.BaseHomeActivity.a.i(com.mihoyo.hyperion.home.BaseHomeActivity.e, (android.content.Intent) null, false, 3, (java.lang.Object) null);
            android.app.Activity activityHostActivity = hVar.hostActivity();
            if (activityHostActivity != null) {
                c1822l.R(activityHostActivity);
            }
        }
        return false;
    }

    public static final boolean P(yu.h hVar, ws.C1822l c1822l, int i, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<unused var>");
        if (i == -100) {
            com.mihoyo.hyperion.home.BaseHomeActivity.a.i(com.mihoyo.hyperion.home.BaseHomeActivity.e, (android.content.Intent) null, false, 3, (java.lang.Object) null);
            android.app.Activity activityHostActivity = hVar.hostActivity();
            if (activityHostActivity != null) {
                c1822l.R(activityHostActivity);
            }
        }
        return false;
    }

    public static final Ky.N0 Q(kotlin.jvm.functions.Function1 function1, com.mihoyo.hyperion.net.model.bean.CommonResponseInfo commonResponseInfo) {
        kotlin.jvm.internal.K.p(commonResponseInfo, "it");
        function1.invoke(commonResponseInfo.getData());
        return Ky.N0.a;
    }

    public final bn.c D() {
        return (bn.c) bn.A.a.n(bn.c.class);
    }

    public final void J(java.lang.String str, java.lang.String str2, final yu.h hVar, kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.biz.login.bean.ActionTicketBean, Ky.N0> function1, final kotlin.jvm.functions.Function1<? super java.lang.String, Ky.N0> function12) {
        Fs.k.f(bn.r.j(D().a(str, str2), function1, new kotlin.jvm.functions.Function2() { // from class: ws.i
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return java.lang.Boolean.valueOf(ws.C1822l.K(hVar, function12, this, ((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
            }
        }, (kotlin.jvm.functions.Function0) null, 4, (java.lang.Object) null), hVar.hostLifecycleOwner());
    }

    public final void L(java.lang.String str, java.lang.String str2, final yu.h hVar, final kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.login.bean.GameAuthKeyBean, Ky.N0> function1) {
        Fs.k.f(bn.r.j(D().P(new com.mihoyo.hyperion.model.bean.vo.GameAuthKeyRequestVoBean(str, str2, (java.lang.String) null, 0, 12, (kotlin.jvm.internal.DefaultConstructorMarker) null)), new kotlin.jvm.functions.Function1() { // from class: ws.c
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.C1822l.M(function1, (com.mihoyo.hyperion.net.model.bean.CommonResponseInfo) obj);
            }
        }, new kotlin.jvm.functions.Function2() { // from class: ws.d
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return java.lang.Boolean.valueOf(ws.C1822l.N(hVar, this, ((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
            }
        }, (kotlin.jvm.functions.Function0) null, 4, (java.lang.Object) null), hVar.hostLifecycleOwner());
    }

    public final void O(java.lang.String str, java.lang.String str2, int i, java.lang.String str3, final yu.h hVar, final kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.login.bean.GameAuthKeyBean, Ky.N0> function1) {
        Fs.k.f(bn.r.j(D().t(new com.mihoyo.hyperion.model.bean.vo.GameAuthKeyRequestVoBean(str, str3, str2, i)), new kotlin.jvm.functions.Function1() { // from class: ws.j
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.C1822l.Q(function1, (com.mihoyo.hyperion.net.model.bean.CommonResponseInfo) obj);
            }
        }, new kotlin.jvm.functions.Function2() { // from class: ws.k
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return java.lang.Boolean.valueOf(ws.C1822l.P(hVar, this, ((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
            }
        }, (kotlin.jvm.functions.Function0) null, 4, (java.lang.Object) null), hVar.hostLifecycleOwner());
    }

    public final void R(android.content.Context context) {
        Xf.j jVar = Xf.j.a;
        if (!(context instanceof android.app.Activity)) {
            context = Re.p.b();
        }
        Xf.j.i(jVar, context, false, (kotlin.jvm.functions.Function0) null, 6, (java.lang.Object) null);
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
    public boolean q() {
        return true;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l final yu.f fVar, @D60.l yu.h hVar, @D60.l final com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        com.mihoyo.hyperion.web2.bean.Payload optPayload = jSParams.getOptPayload();
        java.lang.String method = jSParams.getMethod();
        int iHashCode = method.hashCode();
        if (iHashCode == -1914980954) {
            if (method.equals(rs.C1539a.O)) {
                L(optPayload.getGame_biz(), optPayload.getAuth_appid(), hVar, new kotlin.jvm.functions.Function1() { // from class: ws.h
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return ws.C1822l.I(this.a, fVar, jSParams, (com.mihoyo.hyperion.login.bean.GameAuthKeyBean) obj);
                    }
                });
            }
        } else if (iHashCode == -1476610521) {
            if (method.equals(rs.C1539a.G)) {
                O(optPayload.getGame_biz(), optPayload.getRegion(), optPayload.getGame_uid(), optPayload.getAuth_appid(), hVar, new kotlin.jvm.functions.Function1() { // from class: ws.g
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return ws.C1822l.H(this.a, fVar, jSParams, (com.mihoyo.hyperion.login.bean.GameAuthKeyBean) obj);
                    }
                });
            }
        } else if (iHashCode == -1142331560 && method.equals("getActionTicket")) {
            J(Qq.e.a.B(), optPayload.getAction_type(), hVar, new kotlin.jvm.functions.Function1() { // from class: ws.e
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.C1822l.E(this.a, fVar, jSParams, (com.mihoyo.hyperion.biz.login.bean.ActionTicketBean) obj);
                }
            }, new kotlin.jvm.functions.Function1() { // from class: ws.f
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.C1822l.F(this.a, fVar, jSParams, (java.lang.String) obj);
                }
            });
        }
    }
}
