package ws;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class z1 extends xs.AbstractC1873a {
    public static final int f = 8;

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.W};

    public interface a {
        @D60.l
        java.lang.String getWebSessionID();
    }

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        g(fVar, jSParams.getCallback(), s(fVar, hVar));
    }

    public final com.mihoyo.hyperion.web2.bean.JsCallbackBean s(yu.f fVar, yu.h hVar) {
        java.lang.String webSessionID;
        com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean = new com.mihoyo.hyperion.web2.bean.JsCallbackBean(0, null, null, 7, null);
        android.content.ComponentCallbacks2 componentCallbacks2HostActivity = hVar.hostActivity();
        if (fVar instanceof ws.z1.a) {
            jsCallbackBean.setRetcode(zu.g.SUCCESS.getCode());
            webSessionID = ((ws.z1.a) fVar).getWebSessionID();
        } else if (hVar instanceof ws.z1.a) {
            jsCallbackBean.setRetcode(zu.g.SUCCESS.getCode());
            webSessionID = ((ws.z1.a) hVar).getWebSessionID();
        } else if (componentCallbacks2HostActivity instanceof ws.z1.a) {
            jsCallbackBean.setRetcode(zu.g.SUCCESS.getCode());
            webSessionID = ((ws.z1.a) componentCallbacks2HostActivity).getWebSessionID();
        } else {
            jsCallbackBean.setRetcode(zu.g.ERROR.getCode());
            webSessionID = "";
        }
        jsCallbackBean.getData().put("sessionID", webSessionID);
        return jsCallbackBean;
    }
}
