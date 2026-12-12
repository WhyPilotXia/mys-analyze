package ws;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class j1 extends xs.AbstractC1873a {

    @D60.l
    public static final ws.j1.a f = new ws.j1.a(null);

    @D60.l
    public static final java.lang.String g = "common_realperson";

    @D60.l
    public static final java.lang.String h = "bbs_withdrawal";

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.R};

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public static final class b implements com.mihoyo.platform.account.sdk.login.realperson.IPorteRealPersonCallback {
        public final /* synthetic */ yu.f b;
        public final /* synthetic */ com.mihoyo.hyperion.web2.bean.JSParams c;

        public b(yu.f fVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
            this.b = fVar;
            this.c = jSParams;
        }

        public static final Ky.N0 e(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
            kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
            jsCallbackBean.setRetcode(0);
            jsCallbackBean.getData().put("isSuccess", java.lang.Boolean.FALSE);
            jsCallbackBean.getData().put("errorCode", -2);
            jsCallbackBean.getData().put("errorMessage", "关闭实人页面");
            return Ky.N0.a;
        }

        public static final Ky.N0 f(int i, java.lang.String str, com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
            kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
            jsCallbackBean.setRetcode(0);
            jsCallbackBean.getData().put("isSuccess", java.lang.Boolean.FALSE);
            jsCallbackBean.getData().put("errorCode", java.lang.Integer.valueOf(i));
            jsCallbackBean.getData().put("errorMessage", str);
            return Ky.N0.a;
        }

        public static final Ky.N0 g(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
            kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
            jsCallbackBean.setRetcode(0);
            jsCallbackBean.getData().put("isSuccess", java.lang.Boolean.FALSE);
            jsCallbackBean.getData().put("errorCode", -3);
            jsCallbackBean.getData().put("errorMessage", "跳过");
            return Ky.N0.a;
        }

        public static final Ky.N0 h(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
            kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
            jsCallbackBean.getData().put("isSuccess", java.lang.Boolean.TRUE);
            return Ky.N0.a;
        }

        @Override // com.mihoyo.platform.account.sdk.login.realperson.IPorteRealPersonCallback
        public void onFailed(final int i, final java.lang.String str) {
            kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
            if (i == -20041) {
                xs.AbstractC1873a.i(ws.j1.this, this.b, this.c, null, new kotlin.jvm.functions.Function1() { // from class: ws.l1
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return ws.j1.b.e((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                    }
                }, 4, null);
            } else {
                xs.AbstractC1873a.i(ws.j1.this, this.b, this.c, null, new kotlin.jvm.functions.Function1() { // from class: ws.m1
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return ws.j1.b.f(i, str, (com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                    }
                }, 4, null);
            }
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("StartRpVerifyV2MethodImpl", "fail , code=" + i + ", msg=" + str);
        }

        @Override // com.mihoyo.platform.account.sdk.login.realperson.IPorteRealPersonCallback
        public void onSkip() {
            xs.AbstractC1873a.i(ws.j1.this, this.b, this.c, null, new kotlin.jvm.functions.Function1() { // from class: ws.k1
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.j1.b.g((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("StartRpVerifyV2MethodImpl", "onSkip");
        }

        @Override // com.mihoyo.platform.account.sdk.login.realperson.IPorteRealPersonCallback
        public void onSuccess(java.lang.String str, java.lang.String str2) {
            xs.AbstractC1873a.i(ws.j1.this, this.b, this.c, null, new kotlin.jvm.functions.Function1() { // from class: ws.n1
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.j1.b.h((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("StartRpVerifyV2MethodImpl", Mt.f.b);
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
    public boolean q() {
        return true;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        com.mihoyo.hyperion.web2.bean.Payload payload;
        java.lang.String sceneType;
        com.mihoyo.hyperion.web2.bean.Payload payload2;
        java.lang.String actionType;
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        androidx.appcompat.app.AppCompatActivity appCompatActivityHostActivity = hVar.hostActivity();
        androidx.appcompat.app.AppCompatActivity appCompatActivity = appCompatActivityHostActivity instanceof androidx.appcompat.app.AppCompatActivity ? appCompatActivityHostActivity : null;
        if (appCompatActivity == null) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("StartRpVerifyV2MethodImpl", "activity is null return");
            return;
        }
        com.mihoyo.hyperion.web2.bean.Payload payload3 = (com.mihoyo.hyperion.web2.bean.Payload) jSParams.getPayload();
        java.lang.String actionType2 = payload3 != null ? payload3.getActionType() : null;
        java.lang.String str = "common_realperson";
        if (actionType2 != null && !JA.P.O3(actionType2) && (payload2 = (com.mihoyo.hyperion.web2.bean.Payload) jSParams.getPayload()) != null && (actionType = payload2.getActionType()) != null) {
            str = actionType;
        }
        com.mihoyo.hyperion.web2.bean.Payload payload4 = (com.mihoyo.hyperion.web2.bean.Payload) jSParams.getPayload();
        java.lang.String sceneType2 = payload4 != null ? payload4.getSceneType() : null;
        java.lang.String str2 = "bbs_withdrawal";
        if (sceneType2 != null && !JA.P.O3(sceneType2) && (payload = (com.mihoyo.hyperion.web2.bean.Payload) jSParams.getPayload()) != null && (sceneType = payload.getSceneType()) != null) {
            str2 = sceneType;
        }
        Of.o.a.m(appCompatActivity, str, str2, new ws.j1.b(fVar, jSParams));
    }
}
